// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

public final class Math {

    public static final double PI = java.lang.Math.PI;
    public static final double E = java.lang.Math.E;
    public static final double PI_TIMES_2 = PI * 2.0;
    public static final float PI_f = (float) java.lang.Math.PI;
    public static final float PI_TIMES_2_f = PI_f * 2.0f;
    public static final double PI_OVER_2 = PI * 0.5;
    public static final float PI_OVER_2_f = (float) (PI * 0.5);
    public static final double PI_OVER_4 = PI * 0.25;
    public static final float PI_OVER_4_f = (float) (PI * 0.25);
    public static final double ONE_OVER_PI = 1.0 / PI;
    public static final float ONE_OVER_PI_f = (float) (1.0 / PI);

    /*
     * The setters and the Cfg snapshot synchronize on Math.class. A concurrent setter either
     * updates the snapshot in time or sees mathInitialized and throws.
     */
    private static volatile Boolean fastmathOverride;
    private static volatile Boolean sinLookupOverride;
    private static volatile Integer sinLookupBitsOverride;
    private static volatile Boolean useFmaOverride;
    private static volatile Boolean strictMathOverride;
    private static volatile boolean mathInitialized;

    /** Default sin/cos lookup-table bit width (16384 entries). */
    private static final int DEFAULT_SIN_LOOKUP_BITS = 14;
    /**
     * The cosine lookup shifts the sine index by a quarter period. That requires at least four
     * entries. A two-entry table would contain only sin(0) and sin(pi).
     */
    private static final int MIN_SIN_LOOKUP_BITS = 2;
    /** Largest accepted sin/cos lookup-table bit width (16M entries, 64 MiB). */
    private static final int MAX_SIN_LOOKUP_BITS = 24;

    /**
     * Enable fast approximations for {@code atan2} and, with {@link #setSinLookup}, sine and
     * cosine. This overrides {@code joml.fastmath} (default {@code false}).
     * <p>
     * The polynomial approximation to {@code atan2} has an error of up to 1.51e-4 radians. This
     * also affects Euler angles, {@code angleBetween} and quaternion angles. Without the lookup
     * table, sine and cosine keep their usual inline implementations even in strict mode.
     * <p>
     * Call this before the first operation that reads the settings. A concurrent call either
     * takes effect or throws {@link IllegalStateException}. Later calls always throw.
     * <p>
     * Valid input: any value.
     */
    public static void setFastmath(boolean value) {
        synchronized (Math.class) {
            requireNotInitialized();
            fastmathOverride = Boolean.valueOf(value);
        }
    }

    /**
     * Enable linear interpolation in the sine and cosine lookup table. This requires
     * {@link #setFastmath} and overrides {@code joml.sinLookup} (default {@code false}). Call
     * this before the first operation that reads the settings. Later calls throw
     * {@link IllegalStateException}.
     * <p>
     * Valid input: any value.
     */
    public static void setSinLookup(boolean value) {
        synchronized (Math.class) {
            requireNotInitialized();
            sinLookupOverride = Boolean.valueOf(value);
        }
    }

    /**
     * Set the size of the sine and cosine table, overriding {@code joml.sinLookup.bits}. The
     * table has {@code 2^bits} entries plus one guard entry. Each extra bit doubles the memory
     * and halves the interpolation step. The default is 14 bits (16,384 entries). The range is 2
     * to 24 bits (4 to 16 million entries, up to 64 MiB).
     * <p>
     * Valid input: {@code bits} must lie in {@code [2, 24]}.
     *
     * @param bits the table bit width, in {@code [2, 24]}
     * @throws IllegalArgumentException if {@code bits} is outside {@code [2, 24]}
     * @throws IllegalStateException if the flags have already been frozen
     */
    public static void setSinLookupBits(int bits) {
        if (bits < MIN_SIN_LOOKUP_BITS || bits > MAX_SIN_LOOKUP_BITS)
            throw new IllegalArgumentException("sinLookupBits must be in [" + MIN_SIN_LOOKUP_BITS + ", "
                    + MAX_SIN_LOOKUP_BITS + "], got " + bits);
        synchronized (Math.class) {
            requireNotInitialized();
            sinLookupBitsOverride = Integer.valueOf(bits);
        }
    }

    /**
     * Choose how {@link #fma(float, float, float)} and {@link #fma(double, double, double)}
     * evaluate {@code a * b + c}. Fused multiply-add rounds once. Separate multiplication and
     * addition round twice. This overrides {@code joml.useFma} (default {@code true}).
     * <p>
     * Disable FMA when the CPU or VM lacks hardware support. This includes older x86 processors
     * and HotSpot with {@code -XX:-UseFMA}. Software emulation can be expensive. In one benchmark
     * a 4x4 matrix product took 56–95 microseconds with emulation and 8 ns with separate
     * operations.
     * <p>
     * Call this before the first operation that reads the settings. Later calls throw
     * {@link IllegalStateException}.
     * <p>
     * Valid input: any value.
     */
    public static void setUseFma(boolean value) {
        synchronized (Math.class) {
            requireNotInitialized();
            useFmaOverride = Boolean.valueOf(value);
        }
    }

    /**
     * Whether {@code fma} uses the fused {@code java.lang.Math.fma}. Querying it
     * freezes the flags (see {@link #setUseFma}).
     * <p>
     * Valid input: no input required.
     *
     * @return the resolved {@code useFma} flag
     */
    public static boolean useFma() { return Cfg.USE_FMA; }

    /**
     * Use {@link StrictMath} for reproducible transcendental functions across JVMs. The default
     * is {@code false}. This setting overrides {@code joml.strictMath}. Call this before the
     * first operation that reads the settings. Later calls throw {@link IllegalStateException}.
     * <p>
     * Platform intrinsics in {@link java.lang.Math} can differ by a few ulps. Strict mode uses
     * reproducible implementations of trigonometric, hyperbolic, exponential, logarithmic, power
     * and cube root functions. {@link #hypot(double, double)} always computes the square root of
     * the sum of squares.
     * <p>
     * {@link #setFastmath} still takes precedence for sine, cosine and {@code atan2}. Their
     * approximations use reproducible arithmetic. Strict mode builds the optional lookup table
     * with {@code StrictMath.sin}.
     * <p>
     * Strict mode also controls vector operations.
     * <ul>
     * <li>Dot products, lengths and normalizations add lanes in order. Otherwise the JIT can
     * change the order and alter the last few bits.</li>
     * <li>Double-precision kernels use scalar arithmetic on all CPUs. Without strict mode, CPUs
     * with 256-bit vectors can use four double lanes, while 128-bit CPUs use scalar code.</li>
     * <li>Batched {@code lerp} uses the same arithmetic as a single call, so the batch size and
     * vector width cannot change which operations use FMA.</li>
     * </ul>
     * <p>
     * For identical results across machines, use strict floating-point semantics (standard since
     * Java 17) and match {@code joml.useFma}, {@code joml.fastmath}, {@code joml.sinLookup} and
     * {@code joml.sinLookup.bits}.
     * Check {@code Joml.VECTOR_API} too. Vector and scalar implementations can sum products in
     * different orders even in strict mode. Tests found differences in about 40 of 3,600
     * {@code float[]} methods and a similar number of {@code MemorySegment} methods, mostly in
     * {@code Float3x4Ops} and {@code Float4x4Ops}.
     * <p>
     * Valid input: any value.
     */
    public static void setStrictMath(boolean value) {
        synchronized (Math.class) {
            requireNotInitialized();
            strictMathOverride = Boolean.valueOf(value);
        }
    }

    /**
     * Whether the transcendental methods delegate to {@link StrictMath}. Querying it
     * freezes the flags (see {@link #setStrictMath}).
     * <p>
     * Valid input: no input required.
     *
     * @return the resolved {@code strictMath} flag
     */
    public static boolean strictMath() { return Cfg.STRICT_MATH; }

    /** Caller must hold the {@code Math.class} monitor. */
    private static void requireNotInitialized() {
        if (mathInitialized) throw new IllegalStateException(alreadyInitializedMessage());
    }

    private static String alreadyInitializedMessage() {
        return "Math config setters must be called before the first use of a flag-gated "
             + "method (any transcendental such as sin/cos/tan/atan2/exp/log/pow, "
             + "or fma - including through the *Ops classes, whose kernels call "
             + "these and whose SIMD flavour snapshots useFma() in SimdSupport): "
             + "org.joml2.Math has already snapshotted its flags and they are frozen for "
             + "the rest of this JVM run.";
    }

    /**
     * Read a boolean system property, ignoring case and surrounding whitespace. An empty value
     * enables the flag. Missing or invalid values keep the default. Warn on {@code System.err}
     * for an invalid value.
     */
    private static boolean flagProperty(String name, boolean dflt) {
        String v = System.getProperty(name);
        if (v == null) return dflt;
        String t = v.trim();
        if (t.isEmpty() || t.equalsIgnoreCase("true")) return true;
        if (t.equalsIgnoreCase("false")) return false;
        System.err.println("[org.joml2] unrecognised -D" + name + "=" + v
                + " (expected true or false); using the default " + dflt);
        return dflt;
    }

    /**
     * Read {@code joml.sinLookup.bits} as an integer from 2 to 24, ignoring surrounding
     * whitespace. Use 14 if missing or invalid and warn on {@code System.err} for invalid values.
     */
    private static int sinLookupBitsProperty() {
        String v = System.getProperty("joml.sinLookup.bits");
        if (v == null) return DEFAULT_SIN_LOOKUP_BITS;
        try {
            int bits = Integer.parseInt(v.trim());
            if (bits >= MIN_SIN_LOOKUP_BITS && bits <= MAX_SIN_LOOKUP_BITS) return bits;
        } catch (NumberFormatException e) {
            // reported below
        }
        System.err.println("[org.joml2] unrecognised -Djoml.sinLookup.bits=" + v
                + " (expected an integer in [" + MIN_SIN_LOOKUP_BITS + ", " + MAX_SIN_LOOKUP_BITS
                + "]); using the default " + DEFAULT_SIN_LOOKUP_BITS);
        return DEFAULT_SIN_LOOKUP_BITS;
    }

    private static final class Cfg {
        static final boolean FASTMATH;
        static final boolean SIN_LOOKUP;
        static final boolean USE_FMA;
        static final boolean STRICT_MATH;
        static final int SIN_LOOKUP_BITS;
        static final int lookupTableSize;
        static final int lookupTableSizeMinus1;
        /** The cosine's index shift: a quarter period, a whole number of entries. */
        static final int lookupQuarter;
        /**
         * Compute entries per radian and the index in double precision. Using float for both
         * caused a drift of 7e-8 |x|, reaching 0.029 at the cutoff.
         */
        static final double lookupSizeOverPi2;
        static final float[] sinTable;
        /**
         * Above this magnitude the table index can overflow an int. Use the precise functions for
         * larger arguments, including infinities, whose sine and cosine are NaN.
         */
        static final double FAST_SIN_MAX_ARG;

        static {
            boolean fastmath, sinLookup, useFma, strictMath;
            int sinLookupBits;
            // Share the setters' lock so a change either takes effect here or throws
            // IllegalStateException once mathInitialized is set.
            synchronized (Math.class) {
                Boolean fOv = fastmathOverride;
                fastmath = fOv != null ? fOv.booleanValue() : flagProperty("joml.fastmath", false);
                Boolean lOv = sinLookupOverride;
                sinLookup = lOv != null ? lOv.booleanValue() : flagProperty("joml.sinLookup", false);
                Boolean uOv = useFmaOverride;
                useFma = uOv != null ? uOv.booleanValue() : flagProperty("joml.useFma", true);
                Boolean sOv = strictMathOverride;
                strictMath = sOv != null ? sOv.booleanValue() : flagProperty("joml.strictMath", false);
                Integer bOv = sinLookupBitsOverride;
                sinLookupBits = bOv != null ? bOv.intValue() : sinLookupBitsProperty();
                mathInitialized = true;
            }
            FASTMATH = fastmath;
            SIN_LOOKUP = sinLookup;
            USE_FMA = useFma;
            STRICT_MATH = strictMath;
            SIN_LOOKUP_BITS = sinLookupBits;
            lookupTableSize = 1 << SIN_LOOKUP_BITS;
            lookupTableSizeMinus1 = lookupTableSize - 1;
            lookupQuarter = lookupTableSize >> 2;
            lookupSizeOverPi2 = lookupTableSize / PI_TIMES_2;
            FAST_SIN_MAX_ARG = SIN_LOOKUP ? java.lang.Math.min(0x1p24, 0x1p30 / lookupSizeOverPi2) : 0x1p24;
            if (FASTMATH && SIN_LOOKUP) {
                double step = PI_TIMES_2 / lookupTableSize;
                sinTable = new float[lookupTableSize + 1];
                for (int i = 0; i < lookupTableSize; i++) {
                    sinTable[i] = STRICT_MATH
                            ? (float) java.lang.StrictMath.sin(i * step)
                            : (float) java.lang.Math.sin(i * step);
                }
                // The guard entry is the wrap to table[0], exactly: sin(2pi_f) was 1.75e-7, which a
                // tiny negative argument (interpolating toward it) returned.
                sinTable[lookupTableSize] = sinTable[0];
            } else {
                sinTable = null;
            }
        }
    }


    private Math() {}

    /**
     * Return the sine of {@code rad} radians.
     * <p>
     * For all floats up to {@code 2^24} radians, the measured error was at most 0.5005 ulp. About
     * one result in 140,000 rounded the other way, within a relative distance of 3e-11 from a
     * rounding boundary.
     * <p>
     * The inline calculation uses double precision (see {@link #cos(float)}). Larger arguments
     * use {@code java.lang.Math.sin}. Strict mode uses {@code StrictMath.sin} unless
     * {@link #setFastmath} enables the inline approximation or lookup table. For paired
     * double-precision calls, see {@link #sinWithCos(double)}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float sin(float rad) {
        // Below 2^-12 the sine rounds to the input. Preserve subnormals and negative zero here
        // too, since table interpolation loses both. Keep the lookup inline to save one level of
        // C2 inlining.
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(rad) <= Cfg.FAST_SIN_MAX_ARG) {
            if (java.lang.Math.abs(rad) < 0x1p-12f) return rad;
            double index = rad * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = (int) floor & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if ((Cfg.FASTMATH || !Cfg.STRICT_MATH) && java.lang.Math.abs(rad) <= 0x1p24f) {
            if (java.lang.Math.abs(rad) < 0x1p-12f) return rad;
            double k = java.lang.Math.rint(rad * TAB_INV_STEP);
            int i = (int) k & 63;
            // Choose FMA once per function. Calling the wrapper for each multiply-add would cost
            // C2 an extra level and 5–11 calls to inline.
            if (Cfg.USE_FMA) {
                double r = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, rad)), t = r * r;
                return (float) java.lang.Math.fma(TAB_SIN[i], java.lang.Math.fma(t, java.lang.Math.fma(t, 1.0 / 24, -0.5), 1.0), TAB_COS[i] * java.lang.Math.fma(r * t, java.lang.Math.fma(t, 1.0 / 120, -1.0 / 6), r));
            }
            double r = ((rad - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = r * r;
            return (float) (TAB_SIN[i] * (t * (t * (1.0 / 24) + (-0.5)) + 1.0) + (TAB_COS[i] * ((r * t) * (t * (1.0 / 120) + (-1.0 / 6)) + r)));
        }
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.sin(rad);
        return (float) java.lang.Math.sin(rad);
    }
    /**
     * Return the sine of {@code rad} radians. See {@link #setFastmath} for the approximation.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double sin(double rad) {
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(rad) <= Cfg.FAST_SIN_MAX_ARG) {
            if (java.lang.Math.abs(rad) < 0x1p-12) return rad; // see sin(float)
            double index = rad * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = (int) floor & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.sin(rad);
        return java.lang.Math.sin(rad);
    }

    // Shift the table index by exactly a quarter period. Adding PI_OVER_2_f to rad introduced up
    // to half an ulp of error in the angle (0.46 at 1.6e7).
    /**
     * Return the cosine of {@code rad} radians.
     * <p>
     * The measured error was at most 0.5005 ulp, as for {@link #sin(float)}. Up to {@code 2^24}
     * radians, both functions reduce the angle to {@code k pi/32 + r} with {@code |r| <= pi/64}.
     * They use table values at {@code k pi/32}, short polynomials in {@code r} and the angle
     * addition formulas. Only the final fused multiply-add differs. Sharing the work sped up
     * rotations by 13–57% in benchmarks.
     * <p>
     * Larger arguments use {@code java.lang.Math.cos}. See {@link #sin(float)} for the effects of
     * strict mode and fast math.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float cos(float rad) {
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(rad) <= Cfg.FAST_SIN_MAX_ARG) {
            double index = rad * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = ((int) floor + Cfg.lookupQuarter) & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if ((Cfg.FASTMATH || !Cfg.STRICT_MATH) && java.lang.Math.abs(rad) <= 0x1p24f) {
            double k = java.lang.Math.rint(rad * TAB_INV_STEP);
            int i = (int) k & 63;
            if (Cfg.USE_FMA) {
                double r = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, rad)), t = r * r;
                return (float) java.lang.Math.fma(TAB_COS[i], java.lang.Math.fma(t, java.lang.Math.fma(t, 1.0 / 24, -0.5), 1.0), -(TAB_SIN[i] * java.lang.Math.fma(r * t, java.lang.Math.fma(t, 1.0 / 120, -1.0 / 6), r)));
            }
            double r = ((rad - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = r * r;
            return (float) (TAB_COS[i] * (t * (t * (1.0 / 24) + (-0.5)) + 1.0) + (-(TAB_SIN[i] * ((r * t) * (t * (1.0 / 120) + (-1.0 / 6)) + r))));
        }
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.cos(rad);
        return (float) java.lang.Math.cos(rad);
    }

    // Reduce the angle by k pi/32 without losing digits. With FMA, take away k TAB_STEP (pi/32
    // in 53 bits), then k TAB_STEP_REST. A float angle above 2^-33 and k TAB_STEP are multiples of
    // 2^-56, so their difference of at most pi/64 is exact (below that, k is 0). Without FMA,
    // Cody-Waite reduction splits pi/32 into three parts. The 25-bit HI and MID keep products with
    // k < 2^28 exact. For |r| <= pi/64, the fifth-degree sine and fourth-degree cosine
    // polynomials omit at most 2.7e-12 relative and 1.9e-11 absolute, respectively. Exact table
    // entries at 0 and ±1 keep small results as accurate as r. C2 shares the reduction and table
    // reads.
    private static final double TAB_INV_STEP = 10.185916357881302;
    private static final double TAB_STEP = PI / 32, TAB_STEP_REST = 0x1.1a62633145c07p-58;
    private static final double TAB_STEP_HI = 0.09817476943135262;
    private static final double TAB_STEP_MID = 9.93328419518491e-10;
    private static final double TAB_STEP_LO = 3.827021247335479e-18;
    private static final double[] TAB_SIN = new double[64], TAB_COS = new double[64];
    static {
        // Correctly rounded sin(j pi/32) for j = 0..16. Computing the table from rounded angles
        // with Math.sin missed by one ulp in six entries on AArch64. Fixed values keep fast math
        // reproducible.
        double[] q = {0.0, 0x1.917a6bc29b42cp-4, 0x1.8f8b83c69a60bp-3, 0x1.294062ed59f06p-2,
            0x1.87de2a6aea963p-2, 0x1.e2b5d3806f63bp-2, 0x1.1c73b39ae68c8p-1, 0x1.44cf325091dd6p-1,
            0x1.6a09e667f3bcdp-1, 0x1.8bc806b151741p-1, 0x1.a9b66290ea1a3p-1, 0x1.c38b2f180bdb1p-1,
            0x1.d906bcf328d46p-1, 0x1.e9f4156c62ddap-1, 0x1.f6297cff75cb0p-1, 0x1.fd88da3d12526p-1, 1.0};
        for (int k = 0; k < 64; k++) {
            int j = k & 15;
            double a = q[j], b = q[16 - j];
            switch (k >> 4) {
                case 0: TAB_SIN[k] = a; TAB_COS[k] = b; break;
                case 1: TAB_SIN[k] = b; TAB_COS[k] = 0.0 - a; break;
                case 2: TAB_SIN[k] = 0.0 - a; TAB_COS[k] = 0.0 - b; break;
                default: TAB_SIN[k] = 0.0 - b; TAB_COS[k] = a;
            }
        }
    }

    /**
     * Return the cosine of {@code rad} radians. See {@link #setFastmath} for the approximation.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double cos(double rad) {
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(rad) <= Cfg.FAST_SIN_MAX_ARG) {
            double index = rad * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = ((int) floor + Cfg.lookupQuarter) & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.cos(rad);
        return java.lang.Math.cos(rad);
    }

    /**
     * Return the sine of {@code angle} when the same calculation also needs
     * {@link #cosWithSin(float)}. For floats this is equivalent to {@link #sin(float)}.
     * <p>
     * The generator pairs sine and cosine in rotations, quaternion and dual quaternion operations
     * such as {@code exp}, {@code pow}, {@code sclerp} and {@code integrate}, vector
     * {@code slerp}, random directions and rotations, {@code arcball} and oblique and axonometric
     * projections. See {@link #cosWithSin(double)} for the double-precision algorithm.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the sine of {@code angle}
     */
    public static float sinWithCos(float angle) {
        // (sin(float) written out again: a call level less)
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(angle) <= Cfg.FAST_SIN_MAX_ARG) {
            if (java.lang.Math.abs(angle) < 0x1p-12f) return angle;
            double index = angle * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = (int) floor & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if ((Cfg.FASTMATH || !Cfg.STRICT_MATH) && java.lang.Math.abs(angle) <= 0x1p24f) {
            if (java.lang.Math.abs(angle) < 0x1p-12f) return angle;
            double k = java.lang.Math.rint(angle * TAB_INV_STEP);
            int i = (int) k & 63;
            if (Cfg.USE_FMA) {
                double r = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, angle)), t = r * r;
                return (float) java.lang.Math.fma(TAB_SIN[i], java.lang.Math.fma(t, java.lang.Math.fma(t, 1.0 / 24, -0.5), 1.0), TAB_COS[i] * java.lang.Math.fma(r * t, java.lang.Math.fma(t, 1.0 / 120, -1.0 / 6), r));
            }
            double r = ((angle - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = r * r;
            return (float) (TAB_SIN[i] * (t * (t * (1.0 / 24) + (-0.5)) + 1.0) + (TAB_COS[i] * ((r * t) * (t * (1.0 / 120) + (-1.0 / 6)) + r)));
        }
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.sin(angle);
        return (float) java.lang.Math.sin(angle);
    }
    /**
     * Return the cosine of {@code angle} alongside {@link #sinWithCos(float)}. This is equivalent
     * to {@link #cos(float)}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the cosine of {@code angle}
     */
    public static float cosWithSin(float angle) {
        // (cos(float) written out again: a call level less)
        if (Cfg.FASTMATH && Cfg.SIN_LOOKUP && java.lang.Math.abs(angle) <= Cfg.FAST_SIN_MAX_ARG) {
            double index = angle * Cfg.lookupSizeOverPi2, floor = java.lang.Math.floor(index);
            int i = ((int) floor + Cfg.lookupQuarter) & Cfg.lookupTableSizeMinus1;
            float sin1 = Cfg.sinTable[i];
            return sin1 + (Cfg.sinTable[i + 1] - sin1) * (float) (index - floor);
        }
        if ((Cfg.FASTMATH || !Cfg.STRICT_MATH) && java.lang.Math.abs(angle) <= 0x1p24f) {
            double k = java.lang.Math.rint(angle * TAB_INV_STEP);
            int i = (int) k & 63;
            if (Cfg.USE_FMA) {
                double r = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, angle)), t = r * r;
                return (float) java.lang.Math.fma(TAB_COS[i], java.lang.Math.fma(t, java.lang.Math.fma(t, 1.0 / 24, -0.5), 1.0), -(TAB_SIN[i] * java.lang.Math.fma(r * t, java.lang.Math.fma(t, 1.0 / 120, -1.0 / 6), r)));
            }
            double r = ((angle - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = r * r;
            return (float) (TAB_COS[i] * (t * (t * (1.0 / 24) + (-0.5)) + 1.0) + (-(TAB_SIN[i] * ((r * t) * (t * (1.0 / 120) + (-1.0 / 6)) + r))));
        }
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.cos(angle);
        return (float) java.lang.Math.cos(angle);
    }
    /**
     * Return the sine of {@code angle} alongside {@link #cosWithSin(double)}. The paired
     * calculation has a measured error of at most 0.752 ulp.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the sine of {@code angle}
     */
    public static double sinWithCos(double angle) {
        // Keep the common case inline. The fallback handles larger angles and special settings.
        if (!(Cfg.FASTMATH && Cfg.SIN_LOOKUP) && Cfg.USE_FMA && (Cfg.FASTMATH || !Cfg.STRICT_MATH)
                && java.lang.Math.abs(angle) <= 0x1p10) {
            // Below 2^-26 the sine rounds to the input, including subnormals and negative zero.
            if (java.lang.Math.abs(angle) < 0x1p-26) return angle;
            double k = java.lang.Math.rint(angle * DTAB_INV_STEP);
            double u = java.lang.Math.fma(-k, DTAB_P1, angle), rh = java.lang.Math.fma(-k, DTAB_P2, u);
            double rl = java.lang.Math.fma(-k, DTAB_P3, java.lang.Math.fma(-k, DTAB_P2, u - rh)), t = rh * rh;
            int i = (int) k & 127;
            double sh = DTAB_SIN[i], ch = DTAB_COS[i];
            return sh + java.lang.Math.fma(ch, rh, java.lang.Math.fma(ch * rh * t, java.lang.Math.fma(t, java.lang.Math.fma(t, S7, S5), S3), java.lang.Math.fma(sh * t, java.lang.Math.fma(t, java.lang.Math.fma(t, C6, C4), -0.5), java.lang.Math.fma(ch, rl, java.lang.Math.fma(DTAB_COS_LO[i], rh, DTAB_SIN_LO[i])))));
        }
        return sin(angle);
    }
    /**
     * Return the cosine of {@code angle} alongside {@link #sinWithCos(double)}.
     * <p>
     * With FMA enabled, the pair shares a reduction to {@code k pi/64 + r} for angles up to
     * {@code 2^10} radians. A three-part representation of {@code pi/64} keeps the reduction
     * exact near multiples of a right angle. The calculation combines two-double table entries
     * with polynomials for {@code |r| <= pi/128}.
     * <p>
     * Across 3.3 million inputs weighted toward the least accurate table entries, the maximum
     * error was 0.752 ulp. About one result in 80 rounded incorrectly. For
     * {@code java.lang.Math.cos} the figures were 1.010 ulp and one in 20. Rotation benchmarks
     * ran 5–51% faster than computing the sine and deriving the cosine from
     * {@code sqrt(1 - sin^2)}, which loses precision near zero cosine.
     * <p>
     * Larger angles, disabled FMA, strict mode without fast math, and the fast lookup table all
     * use {@link #cos(double)}. Use that method directly if you need only the cosine.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the cosine of {@code angle}
     */
    public static double cosWithSin(double angle) {
        if (!(Cfg.FASTMATH && Cfg.SIN_LOOKUP) && Cfg.USE_FMA && (Cfg.FASTMATH || !Cfg.STRICT_MATH)
                && java.lang.Math.abs(angle) <= 0x1p10) {
            double k = java.lang.Math.rint(angle * DTAB_INV_STEP);
            double u = java.lang.Math.fma(-k, DTAB_P1, angle), rh = java.lang.Math.fma(-k, DTAB_P2, u);
            double rl = java.lang.Math.fma(-k, DTAB_P3, java.lang.Math.fma(-k, DTAB_P2, u - rh)), t = rh * rh;
            int i = (int) k & 127;
            double sh = DTAB_SIN[i], ch = DTAB_COS[i];
            return ch + java.lang.Math.fma(-sh, rh, java.lang.Math.fma(-sh * rh * t, java.lang.Math.fma(t, java.lang.Math.fma(t, S7, S5), S3), java.lang.Math.fma(ch * t, java.lang.Math.fma(t, java.lang.Math.fma(t, C6, C4), -0.5), java.lang.Math.fma(-sh, rl, java.lang.Math.fma(-DTAB_SIN_LO[i], rh, DTAB_COS_LO[i])))));
        }
        return cos(angle);
    }

    // For |x| <= 2^10, split pi/64 into P1, P2 and P3 and keep the remainder as rh + rl. FMA
    // gives x - k P1 exactly. The 25-bit P2 keeps k P2 short, so that a second FMA with it gives
    // the exact rounding error of rh, as Fast2Sum does. The third term leaves less than 2^-140.
    // For |r| <= pi/128, degree 7 for sine and 6 for cosine leave at most 4e-19. Without FMA,
    // Dekker splits and a longer reduction cost more than the standard functions.
    private static final double DTAB_INV_STEP = 0x1.45f306dc9c883p+4;
    private static final double DTAB_P1 = 0x1.921fb54442d18p-5, DTAB_P2 = 0x1.1a62630000000p-59, DTAB_P3 = 0x1.8a2e03707344ap-86;
    private static final double[] DTAB_SIN = new double[128], DTAB_SIN_LO = new double[128], DTAB_COS = new double[128], DTAB_COS_LO = new double[128];
    static {
        // Correctly rounded sin(j pi/64) for j = 0..32, followed by the residuals.
        double[] q = {0.0, 0x1.91f65f10dd814p-5, 0x1.917a6bc29b42cp-4, 0x1.2c8106e8e613ap-3, 0x1.8f8b83c69a60bp-3, 0x1.f19f97b215f1bp-3, 0x1.294062ed59f06p-2, 0x1.58f9a75ab1fddp-2, 0x1.87de2a6aea963p-2, 0x1.b5d1009e15cc0p-2, 0x1.e2b5d3806f63bp-2, 0x1.073879922ffeep-1, 0x1.1c73b39ae68c8p-1, 0x1.30ff7fce17035p-1, 0x1.44cf325091dd6p-1, 0x1.57d69348ceca0p-1, 0x1.6a09e667f3bcdp-1, 0x1.7b5df226aafafp-1, 0x1.8bc806b151741p-1, 0x1.9b3e047f38741p-1, 0x1.a9b66290ea1a3p-1, 0x1.b728345196e3ep-1, 0x1.c38b2f180bdb1p-1, 0x1.ced7af43cc773p-1, 0x1.d906bcf328d46p-1, 0x1.e212104f686e5p-1, 0x1.e9f4156c62ddap-1, 0x1.f0a7efb9230d7p-1, 0x1.f6297cff75cb0p-1, 0x1.fa7557f08a517p-1, 0x1.fd88da3d12526p-1, 0x1.ff621e3796d7ep-1, 0x1.0000000000000p+0};
        double[] ql = {0.0, -0x1.912bd0d569a90p-61, -0x1.e2718d26ed688p-60, 0x1.13000a89a11e0p-58, -0x1.26d19b9ff8d82p-57, -0x1.42deef11da2c4p-57, -0x1.5d28da2c4612dp-56, -0x1.efdc0d58cf620p-62, -0x1.72cedd3d5a610p-57, 0x1.5b362cb974183p-57, 0x1.e0d891d3c6841p-58, -0x1.a5a014347406cp-55, 0x1.b25dd267f6600p-55, -0x1.efcc626f74a6fp-57, 0x1.8076a2cfdc6b3p-57, -0x1.75720992bfbb2p-55, -0x1.bdd3413b26456p-55, -0x1.0f537acdf0ad7p-56, -0x1.2c5e12ed1336dp-55, -0x1.30ee286712474p-55, 0x1.9f630e8b6dac8p-60, -0x1.bc69f324e6d61p-55, -0x1.6e0b1757c8d07p-56, -0x1.e7b6bb5ab58aep-58, 0x1.457e610231ac2p-56, -0x1.014c76c126527p-55, 0x1.760b1e2e3f81ep-55, 0x1.52c7adc6b4989p-56, 0x1.562172a361fd3p-56, -0x1.7a0a8ca13571fp-55, -0x1.87df6378811c7p-55, -0x1.c57bc2e24aa15p-57, 0.0};
        for (int k = 0; k < 128; k++) {
            int j = k & 31;
            double a = q[j], al = ql[j], b = q[32 - j], bl = ql[32 - j];
            switch (k >> 5) {
                case 0: DTAB_SIN[k] = a; DTAB_SIN_LO[k] = al; DTAB_COS[k] = b; DTAB_COS_LO[k] = bl; break;
                case 1: DTAB_SIN[k] = b; DTAB_SIN_LO[k] = bl; DTAB_COS[k] = 0.0 - a; DTAB_COS_LO[k] = 0.0 - al; break;
                case 2: DTAB_SIN[k] = 0.0 - a; DTAB_SIN_LO[k] = 0.0 - al; DTAB_COS[k] = 0.0 - b; DTAB_COS_LO[k] = 0.0 - bl; break;
                default: DTAB_SIN[k] = 0.0 - b; DTAB_SIN_LO[k] = 0.0 - bl; DTAB_COS[k] = a; DTAB_COS_LO[k] = al;
            }
        }
    }
    private static final double S3 = -1.0 / 6, S5 = 1.0 / 120, S7 = -1.0 / 5040, C4 = 1.0 / 24, C6 = -1.0 / 720;



    /**
     * The tangent of the angle {@code r} (radians).
     * <p>
     * Reduce the angle to {@code k pi/32 + d} as {@link #cos(float)} does. The table entries and
     * the tangent of {@code d}, a polynomial, give the result with one division. For all floats
     * up to {@code 2^24} radians, the error stayed within 0.50001 ulp. About one result in 17
     * million rounded incorrectly. Larger arguments use {@code java.lang.Math.tan}. Strict mode
     * uses {@code StrictMath.tan}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float tan(float r) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.tan(r);
        // (below 2^-12 the tangent rounds to the angle itself, -0 and the subnormals included)
        if (java.lang.Math.abs(r) <= 0x1p24f) {
            if (java.lang.Math.abs(r) < 0x1p-12f) return r;
            // tan(k pi/32 + d) = (S + C q) / (C - S q) with q = tan(d), the reduction of sin(float).
            // The polynomial of degree 7 omits at most 7.4e-13 of q.
            double k = java.lang.Math.rint(r * TAB_INV_STEP);
            int i = (int) k & 63;
            if (Cfg.USE_FMA) {
                double d = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, r)), t = d * d;
                double q = java.lang.Math.fma(d * t, java.lang.Math.fma(t, java.lang.Math.fma(t, 17.0 / 315, 2.0 / 15), 1.0 / 3), d);
                return (float) (java.lang.Math.fma(TAB_COS[i], q, TAB_SIN[i]) / java.lang.Math.fma(-TAB_SIN[i], q, TAB_COS[i]));
            }
            double d = ((r - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = d * d;
            double q = (d * t) * (t * (t * (17.0 / 315) + 2.0 / 15) + 1.0 / 3) + d;
            return (float) ((TAB_COS[i] * q + TAB_SIN[i]) / (TAB_COS[i] - TAB_SIN[i] * q));
        }
        return (float) java.lang.Math.tan(r);
    }
    /**
     * The tangent of the angle {@code r} (radians).
     * <p>
     * With {@code joml.useFma}, angles up to {@code 2^10} are reduced to {@code k pi/64 + d} as in
     * {@link #sinWithCos(double)}: within 0.52 ulp. Larger angles use {@code java.lang.Math.tan} and
     * strict mode {@code StrictMath.tan}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double tan(double r) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.tan(r);
        if (Cfg.USE_FMA && java.lang.Math.abs(r) <= 0x1p10) {
            // Below 2^-28 the tangent rounds to the angle, -0 and the subnormal numbers included.
            if (java.lang.Math.abs(r) < 0x1p-28) return r;
            double k = java.lang.Math.rint(r * DTAB_INV_STEP);
            double u = java.lang.Math.fma(-k, DTAB_P1, r), rh = java.lang.Math.fma(-k, DTAB_P2, u);
            return tanOfSum((int) k & 127, rh, java.lang.Math.fma(-k, DTAB_P3, java.lang.Math.fma(-k, DTAB_P2, u - rh)));
        }
        return java.lang.Math.tan(r);
    }
    // tan(j pi/64 + rh + rl) = (S + C q) / (C - S q) with q = tan(rh + rl). The numerator, the
    // denominator and q are sums of a large and a small part, so that the quotient has to be corrected
    // only once. For |rh| <= pi/128 the polynomial of degree 9 omits at most 2^-60 of q.
    private static double tanOfSum(int j, double rh, double rl) {
        double t = rh * rh, p = java.lang.Math.fma(t * t, java.lang.Math.fma(t, 62.0 / 2835, 17.0 / 315), java.lang.Math.fma(t, 2.0 / 15, 1.0 / 3));
        double z = java.lang.Math.fma(rh * t, p, rl);
        double q = rh + z, ql = rh - q + z, s = DTAB_SIN[j], c = DTAB_COS[j];
        double n = java.lang.Math.fma(c, q, s), d = java.lang.Math.fma(-s, q, c), v = 1.0 / d, w = n * v;
        double nl = java.lang.Math.fma(c, q, s - n) + java.lang.Math.fma(c, ql, java.lang.Math.fma(DTAB_COS_LO[j], q, DTAB_SIN_LO[j]));
        double dl = java.lang.Math.fma(-s, q, c - d) + java.lang.Math.fma(-s, ql, java.lang.Math.fma(-DTAB_SIN_LO[j], q, DTAB_COS_LO[j]));
        return java.lang.Math.fma(java.lang.Math.fma(-w, d, n) + java.lang.Math.fma(-w, dl, nl), v, w);
    }

    /**
     * The cotangent of the angle {@code r} (radians), {@code 1 / tan(r)}: {@code +-infinity} at
     * {@code +-0}.
     * <p>
     * The quotient of {@link #tan(float)} the other way round saves one division and one rounding
     * step compared with {@code 1.0f / tan(r)}. For all floats up to {@code 2^24} radians, the
     * error stayed within 0.50001 ulp, with one rounding error in about 19 million results. The
     * reciprocal had errors up to 1.5 ulps, with one in 16 rounded incorrectly. Larger arguments
     * and strict mode use the reciprocal of the standard double-precision tangent.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float cot(float r) {
        if (Cfg.STRICT_MATH) return (float) (1.0 / java.lang.StrictMath.tan(r));
        // (not at zero: the reduction loses the sign of -0, and the pole has that sign)
        float a = java.lang.Math.abs(r);
        if (a <= 0x1p24f && a != 0.0f) {
            // the numerator and the denominator of tan(float)
            double k = java.lang.Math.rint(r * TAB_INV_STEP);
            int i = (int) k & 63;
            if (Cfg.USE_FMA) {
                double d = java.lang.Math.fma(-k, TAB_STEP_REST, java.lang.Math.fma(-k, TAB_STEP, r)), t = d * d;
                double q = java.lang.Math.fma(d * t, java.lang.Math.fma(t, java.lang.Math.fma(t, 17.0 / 315, 2.0 / 15), 1.0 / 3), d);
                return (float) (java.lang.Math.fma(-TAB_SIN[i], q, TAB_COS[i]) / java.lang.Math.fma(TAB_COS[i], q, TAB_SIN[i]));
            }
            double d = ((r - k * TAB_STEP_HI) - k * TAB_STEP_MID) - k * TAB_STEP_LO, t = d * d;
            double q = (d * t) * (t * (t * (17.0 / 315) + 2.0 / 15) + 1.0 / 3) + d;
            return (float) ((TAB_COS[i] - TAB_SIN[i] * q) / (TAB_COS[i] * q + TAB_SIN[i]));
        }
        return (float) (1.0 / java.lang.Math.tan(r));
    }
    /**
     * The cotangent of the angle {@code r} (radians), {@code 1 / tan(r)}: {@code +-infinity} at
     * {@code +-0}.
     * <p>
     * With {@code joml.useFma}, angles up to {@code 2^10} use the tangent of {@code pi/2 - r}, computed
     * as in {@link #tan(double)}: within 0.54 ulp, where {@code 1 / tan(r)} can be 1.5 ulps off. Larger
     * angles and strict mode use the reciprocal of the standard tangent.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double cot(double r) {
        if (Cfg.STRICT_MATH) return 1.0 / java.lang.StrictMath.tan(r);
        if (Cfg.USE_FMA && java.lang.Math.abs(r) <= 0x1p10) {
            if (java.lang.Math.abs(r) < 0x1p-28) return 1.0 / r;
            double k = java.lang.Math.rint(r * DTAB_INV_STEP);
            double u = java.lang.Math.fma(-k, DTAB_P1, r), rh = java.lang.Math.fma(-k, DTAB_P2, u);
            return tanOfSum(32 - (int) k & 127, -rh, java.lang.Math.fma(k, DTAB_P3, java.lang.Math.fma(k, DTAB_P2, rh - u)));
        }
        return 1.0 / java.lang.Math.tan(r);
    }

    /**
     * The hyperbolic sine of {@code x}.
     * <p>
     * Computed in double from {@code e^x} as in {@link #exp(float)}: within 0.5001 ulp for every
     * float. Strict mode uses {@code StrictMath.sinh}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float sinh(float x) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.sinh(x);
        // t = 2^(k/32) and p = e^r - 1 as in exp(float). d = e^x - 1 = t p + (t - 1) keeps its digits
        // near zero, and e^x - e^-x = d + d / e^x.
        if (x == 0.0f) return x;   // -0 gives -0
        if (!(java.lang.Math.abs(x) < 104f)) return (float) java.lang.Math.sinh(x);
        double k = java.lang.Math.rint(x * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, x)), q = r * r;
            double p = java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r);
            double d = java.lang.Math.fma(t, p, t - 1.0);
            return (float) (0.5 * (d + d / java.lang.Math.fma(t, p, t)));
        }
        double r = (x - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        double p = q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r;
        double d = t * p + (t - 1.0);
        return (float) (0.5 * (d + d / (t * p + t)));
    }
    /**
     * The hyperbolic sine of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double sinh(double x) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.sinh(x);
        return java.lang.Math.sinh(x);
    }
    /**
     * The hyperbolic cosine of {@code x}.
     * <p>
     * Computed in double from {@code e^x} as in {@link #exp(float)}: within 0.5001 ulp for every
     * float. Strict mode uses {@code StrictMath.cosh}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float cosh(float x) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.cosh(x);
        if (!(java.lang.Math.abs(x) < 104f)) return (float) java.lang.Math.cosh(x);
        // e^x as in exp(float)
        double k = java.lang.Math.rint(x * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, x)), q = r * r;
            double p = java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r);
            double e = java.lang.Math.fma(t, p, t);
            return (float) (0.5 * (e + 1.0 / e));
        }
        double r = (x - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        double p = q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r;
        double e = t * p + t;
        return (float) (0.5 * (e + 1.0 / e));
    }
    /**
     * The hyperbolic cosine of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double cosh(double x) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.cosh(x);
        return java.lang.Math.cosh(x);
    }
    /**
     * The hyperbolic tangent of {@code x}.
     * <p>
     * Computed in double from {@code e^2x} as in {@link #exp(float)}: within 0.5001 ulp for every
     * float. Strict mode uses {@code StrictMath.tanh}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float tanh(float x) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.tanh(x);
        // (e^2x - 1) / (e^2x + 1) = d / (d + 2), where d = e^2x - 1 as in expm1(float) keeps its
        // digits near zero. Beyond +-10 the result is +-1.
        if (x == 0.0f) return x;   // -0 gives -0
        if (!(java.lang.Math.abs(x) < 10f)) return (float) java.lang.Math.tanh(x);
        float a = x + x;
        double k = java.lang.Math.rint(a * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, a)), q = r * r;
            double p = java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r);
            double d = java.lang.Math.fma(t, p, t - 1.0);
            return (float) (d / (d + 2.0));
        }
        double r = (a - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        double p = q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r;
        double d = t * p + (t - 1.0);
        return (float) (d / (d + 2.0));
    }
    /**
     * The hyperbolic tangent of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double tanh(double x) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.tanh(x);
        return java.lang.Math.tanh(x);
    }

    /**
     * The arc sine of {@code r}, as {@code java.lang.Math.asin}.
     * <p>
     * The maximum error over all floats in {@code [-1, 1]} was 0.5008 ulp. About one result in
     * 750,000 rounded incorrectly. Testing every adjacent pair confirmed semi-monotonicity. The
     * calculation uses double precision, reduces the angle to the nearest multiple of
     * {@code pi/8} and evaluates an odd polynomial through degree 11. Strict mode uses
     * {@code StrictMath.asin}.
     * <p>
     * Valid input: {@code r} must lie in {@code [-1, 1]}.
     */
    public static float asin(float r) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.asin(r);
        // (written out here and in acos, not in helpers: a call level less for C2's MaxInlineLevel)
        double a = java.lang.Math.abs((double) r);
        int k = (a > 0x1.8f8b83c69a60bp-3 ? 1 : 0) + (a > 0x1.1c73b39ae68c8p-1 ? 1 : 0)
                + (a > 0x1.a9b66290ea1a3p-1 ? 1 : 0) + (a > 0x1.f6297cff75cb0p-1 ? 1 : 0);
        if (Cfg.USE_FMA) {
            double x = java.lang.Math.fma(a, TAB_COS[4 * k], -java.lang.Math.sqrt(java.lang.Math.fma(-a, a, 1.0)) * TAB_SIN[4 * k]), t = x * x;
            return (float) java.lang.Math.copySign(java.lang.Math.fma(k, PI_OVER_8, java.lang.Math.fma(x * t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 63.0 / 2816, 35.0 / 1152), 5.0 / 112), 3.0 / 40), 1.0 / 6), x)), r);
        }
        double x = (a * TAB_COS[4 * k] + (-java.lang.Math.sqrt(1 - a * a) * TAB_SIN[4 * k])), t = x * x;
        return (float) java.lang.Math.copySign((k * PI_OVER_8 + ((x * t) * (t * (t * (t * (t * (63.0 / 2816) + (35.0 / 1152)) + (5.0 / 112)) + (3.0 / 40)) + (1.0 / 6)) + x)), r);
    }

    // Reduce asin(|r|) to k pi/8 + asin(x) using the angle difference formula. Count the
    // thresholds sin((2j + 1) pi/16) below |r| for j = 0..3 to find k. This keeps |x| <=
    // sin(pi/16), where the degree-11 polynomial has relative error below 3e-10. The table gives
    // exact 0 and 1 at k = 4. The square of a float is exact in double, so 1 - r^2 rounds once and
    // is accurate next to 1.
    private static final double PI_OVER_8 = PI * 0.125;
    /**
     * The arc sine of {@code r}, as {@code java.lang.Math.asin}.
     * <p>
     * In 3.2 million tests concentrated near 0, 1/2 and 1, the maximum error was 0.62 ulp. About
     * one result in 80 rounded incorrectly, compared with 0.88 ulp and one in 17 for
     * {@code java.lang.Math.asin}. Tests of ten million adjacent pairs confirmed
     * semi-monotonicity.
     * <p>
     * With FMA, use {@code r + r z P(z)} for {@code |r| <= 1/2}, where {@code z = r^2}. For
     * larger magnitudes use {@code pi/2 - 2 asin(s)} with {@code s = sqrt(z)} and
     * {@code z = (1 - |r|)/2}, then restore the sign. Both branches use the same degree-12
     * minimax polynomial. The residual {@code z - s^2} corrects the square-root rounding error,
     * and Fast2Sum preserves {@code pi/2 - 2s}. Without FMA use {@code java.lang.Math.asin}.
     * Strict mode uses {@code StrictMath.asin}.
     * <p>
     * Valid input: {@code r} must lie in {@code [-1, 1]}.
     */
    public static double asin(double r) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.asin(r);
        if (Cfg.USE_FMA) {
            // Keep this inline in asin, acos and their clamped versions. Double.MIN_VALUE avoids
            // dividing by zero at r = ±1, where the residual is zero. It leaves 2s unchanged
            // elsewhere.
            double a = java.lang.Math.abs(r), z, s;
            if (a <= 0.5) { z = a * a; s = a; } else { z = (1 - a) * 0.5; s = java.lang.Math.sqrt(z); }
            double q = s * z, pz = java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, 0x1.1134e574c04eep-5, -0x1.6afba0e38dc1ep-6),
                    0x1.71092e6147661p-6), 0x1.b9de38e5b794dp-9), 0x1.64257aa3bec87p-7), 0x1.75014bb614622p-7),
                    0x1.ca2f97570c1c7p-7), 0x1.1c4946fc7ff72p-6), 0x1.6e8be829f8291p-6), 0x1.f1c71a423ab66p-6),
                    0x1.6db6db72e978dp-5), 0x1.333333332cfbap-4), 0x1.555555555557fp-3);
            if (a <= 0.5) return java.lang.Math.copySign(java.lang.Math.fma(q, pz, a), r);
            double h = java.lang.Math.fma(-2, s, PI_OVER_2);
            return java.lang.Math.copySign(h + java.lang.Math.fma(-2, java.lang.Math.fma(q, pz,
                    java.lang.Math.fma(-s, s, z) / java.lang.Math.fma(s, 2, Double.MIN_VALUE)),
                    java.lang.Math.fma(-2, s, PI_OVER_2 - h) + PI_LO * 0.5), r);
        }
        return java.lang.Math.asin(r);
    }

    /**
     * The arc sine of {@code r}, with {@code r} clamped to {@code [-1, 1]} first.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float safeAsin(float r) {
        // (asin(float) written out: a call level less)
        if (r <= -1.0f) return -PI_OVER_2_f;
        if (r >= 1.0f) return PI_OVER_2_f;
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.asin(r);
        double a = java.lang.Math.abs((double) r);
        int k = (a > 0x1.8f8b83c69a60bp-3 ? 1 : 0) + (a > 0x1.1c73b39ae68c8p-1 ? 1 : 0)
                + (a > 0x1.a9b66290ea1a3p-1 ? 1 : 0) + (a > 0x1.f6297cff75cb0p-1 ? 1 : 0);
        if (Cfg.USE_FMA) {
            double x = java.lang.Math.fma(a, TAB_COS[4 * k], -java.lang.Math.sqrt(java.lang.Math.fma(-a, a, 1.0)) * TAB_SIN[4 * k]), t = x * x;
            return (float) java.lang.Math.copySign(java.lang.Math.fma(k, PI_OVER_8, java.lang.Math.fma(x * t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 63.0 / 2816, 35.0 / 1152), 5.0 / 112), 3.0 / 40), 1.0 / 6), x)), r);
        }
        double x = (a * TAB_COS[4 * k] + (-java.lang.Math.sqrt(1 - a * a) * TAB_SIN[4 * k])), t = x * x;
        return (float) java.lang.Math.copySign((k * PI_OVER_8 + ((x * t) * (t * (t * (t * (t * (63.0 / 2816) + (35.0 / 1152)) + (5.0 / 112)) + (3.0 / 40)) + (1.0 / 6)) + x)), r);
    }
    /**
     * The arc sine of {@code r}, with {@code r} clamped to {@code [-1, 1]} first.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double safeAsin(double r) {
        // (asin(double) written out: a call level less)
        if (r <= -1.0) return -PI_OVER_2;
        if (r >= 1.0) return PI_OVER_2;
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.asin(r);
        if (Cfg.USE_FMA) {
            double a = java.lang.Math.abs(r), z, s;
            if (a <= 0.5) { z = a * a; s = a; } else { z = (1 - a) * 0.5; s = java.lang.Math.sqrt(z); }
            double q = s * z, pz = java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, 0x1.1134e574c04eep-5, -0x1.6afba0e38dc1ep-6),
                    0x1.71092e6147661p-6), 0x1.b9de38e5b794dp-9), 0x1.64257aa3bec87p-7), 0x1.75014bb614622p-7),
                    0x1.ca2f97570c1c7p-7), 0x1.1c4946fc7ff72p-6), 0x1.6e8be829f8291p-6), 0x1.f1c71a423ab66p-6),
                    0x1.6db6db72e978dp-5), 0x1.333333332cfbap-4), 0x1.555555555557fp-3);
            if (a <= 0.5) return java.lang.Math.copySign(java.lang.Math.fma(q, pz, a), r);
            double h = java.lang.Math.fma(-2, s, PI_OVER_2);
            return java.lang.Math.copySign(h + java.lang.Math.fma(-2, java.lang.Math.fma(q, pz,
                    java.lang.Math.fma(-s, s, z) / java.lang.Math.fma(s, 2, Double.MIN_VALUE)),
                    java.lang.Math.fma(-2, s, PI_OVER_2 - h) + PI_LO * 0.5), r);
        }
        return java.lang.Math.asin(r);
    }

    /**
     * The arc cosine of {@code r}, as {@code java.lang.Math.acos}.
     * <p>
     * The maximum error over all floats in {@code [-1, 1]} was 0.5007 ulp. About one result in
     * four million rounded incorrectly. Testing every adjacent pair confirmed semi-monotonicity.
     * The reduction from {@link #asin(float)} gives {@code (4 - k) pi/8 - asin(x)} for
     * nonnegative inputs and {@code (4 + k) pi/8 + asin(x)} otherwise. Near 1, {@code k = 4}, so
     * the small angle survives cancellation. Strict mode uses {@code StrictMath.acos}.
     * <p>
     * Valid input: {@code r} must lie in {@code [-1, 1]}.
     */
    public static float acos(float r) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.acos(r);
        double a = java.lang.Math.abs((double) r), sr = java.lang.Math.copySign(1.0, r);
        int k = (a > 0x1.8f8b83c69a60bp-3 ? 1 : 0) + (a > 0x1.1c73b39ae68c8p-1 ? 1 : 0)
                + (a > 0x1.a9b66290ea1a3p-1 ? 1 : 0) + (a > 0x1.f6297cff75cb0p-1 ? 1 : 0);
        if (Cfg.USE_FMA) {
            double x = java.lang.Math.fma(a, TAB_COS[4 * k], -java.lang.Math.sqrt(java.lang.Math.fma(-a, a, 1.0)) * TAB_SIN[4 * k]), t = x * x;
            return (float) java.lang.Math.fma(4 - sr * k, PI_OVER_8, -sr * java.lang.Math.fma(x * t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 63.0 / 2816, 35.0 / 1152), 5.0 / 112), 3.0 / 40), 1.0 / 6), x));
        }
        double x = (a * TAB_COS[4 * k] + (-java.lang.Math.sqrt(1 - a * a) * TAB_SIN[4 * k])), t = x * x;
        return (float) ((4 - sr * k) * PI_OVER_8 + (-sr * ((x * t) * (t * (t * (t * (t * (63.0 / 2816) + (35.0 / 1152)) + (5.0 / 112)) + (3.0 / 40)) + (1.0 / 6)) + x)));
    }
    /**
     * The arc cosine of {@code r}, as {@code java.lang.Math.acos}.
     * <p>
     * On the inputs tested for {@link #asin(double)}, the maximum error was 0.60 ulp, with about
     * one incorrect rounding in 160 results. For {@code java.lang.Math.acos} the figures were
     * 0.90 ulp and one in 13. Ten million adjacent pairs confirmed semi-monotonicity. With FMA,
     * use {@code pi/2 - asin(r)} for {@code |r| <= 1/2}, preserving the leading difference with
     * Fast2Sum. Outside this interval, use {@code 2 asin(s)} or {@code pi - 2 asin(s)}. Without
     * FMA use {@code java.lang.Math.acos}. Strict mode uses {@code StrictMath.acos}.
     * <p>
     * Valid input: {@code r} must lie in {@code [-1, 1]}.
     */
    public static double acos(double r) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.acos(r);
        if (Cfg.USE_FMA) {
            // (written out, as asin(double): b = +-2 and c = 0 or pi for the sides of 1/2 and -1/2)
            double a = java.lang.Math.abs(r), z, s;
            if (a <= 0.5) { z = r * r; s = r; } else { z = (1 - a) * 0.5; s = java.lang.Math.sqrt(z); }
            double q = s * z, pz = java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, 0x1.1134e574c04eep-5, -0x1.6afba0e38dc1ep-6),
                    0x1.71092e6147661p-6), 0x1.b9de38e5b794dp-9), 0x1.64257aa3bec87p-7), 0x1.75014bb614622p-7),
                    0x1.ca2f97570c1c7p-7), 0x1.1c4946fc7ff72p-6), 0x1.6e8be829f8291p-6), 0x1.f1c71a423ab66p-6),
                    0x1.6db6db72e978dp-5), 0x1.333333332cfbap-4), 0x1.555555555557fp-3);
            if (a <= 0.5) {
                double h = PI_OVER_2 - r;
                return h + ((PI_OVER_2 - h) - r - java.lang.Math.fma(q, pz, -PI_LO * 0.5));
            }
            double b = java.lang.Math.copySign(2.0, r), c = (2 - b) * PI_OVER_4, h = java.lang.Math.fma(b, s, c);
            return h + java.lang.Math.fma(b, java.lang.Math.fma(q, pz,
                    java.lang.Math.fma(-s, s, z) / java.lang.Math.fma(s, 2, Double.MIN_VALUE)),
                    java.lang.Math.fma(b, s, c - h) + (2 - b) * (PI_LO * 0.25));
        }
        return java.lang.Math.acos(r);
    }

    /**
     * The arc cosine of {@code v}, with {@code v} clamped to {@code [-1, 1]} first.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float safeAcos(float v) {
        // (acos(float) written out: a call level less)
        if (v < -1.0f) return PI_f;
        if (v > 1.0f) return 0.0f;
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.acos(v);
        double a = java.lang.Math.abs((double) v), sr = java.lang.Math.copySign(1.0, v);
        int k = (a > 0x1.8f8b83c69a60bp-3 ? 1 : 0) + (a > 0x1.1c73b39ae68c8p-1 ? 1 : 0)
                + (a > 0x1.a9b66290ea1a3p-1 ? 1 : 0) + (a > 0x1.f6297cff75cb0p-1 ? 1 : 0);
        if (Cfg.USE_FMA) {
            double x = java.lang.Math.fma(a, TAB_COS[4 * k], -java.lang.Math.sqrt(java.lang.Math.fma(-a, a, 1.0)) * TAB_SIN[4 * k]), t = x * x;
            return (float) java.lang.Math.fma(4 - sr * k, PI_OVER_8, -sr * java.lang.Math.fma(x * t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 63.0 / 2816, 35.0 / 1152), 5.0 / 112), 3.0 / 40), 1.0 / 6), x));
        }
        double x = (a * TAB_COS[4 * k] + (-java.lang.Math.sqrt(1 - a * a) * TAB_SIN[4 * k])), t = x * x;
        return (float) ((4 - sr * k) * PI_OVER_8 + (-sr * ((x * t) * (t * (t * (t * (t * (63.0 / 2816) + (35.0 / 1152)) + (5.0 / 112)) + (3.0 / 40)) + (1.0 / 6)) + x)));
    }
    /**
     * The arc cosine of {@code v}, with {@code v} clamped to {@code [-1, 1]} first.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double safeAcos(double v) {
        // (acos(double) written out: a call level less)
        if (v < -1.0) return PI;
        if (v > 1.0) return 0.0;
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.acos(v);
        if (Cfg.USE_FMA) {
            double a = java.lang.Math.abs(v), z, s;
            if (a <= 0.5) { z = v * v; s = v; } else { z = (1 - a) * 0.5; s = java.lang.Math.sqrt(z); }
            double q = s * z, pz = java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z,
                    java.lang.Math.fma(z, java.lang.Math.fma(z, java.lang.Math.fma(z, 0x1.1134e574c04eep-5, -0x1.6afba0e38dc1ep-6),
                    0x1.71092e6147661p-6), 0x1.b9de38e5b794dp-9), 0x1.64257aa3bec87p-7), 0x1.75014bb614622p-7),
                    0x1.ca2f97570c1c7p-7), 0x1.1c4946fc7ff72p-6), 0x1.6e8be829f8291p-6), 0x1.f1c71a423ab66p-6),
                    0x1.6db6db72e978dp-5), 0x1.333333332cfbap-4), 0x1.555555555557fp-3);
            if (a <= 0.5) {
                double h = PI_OVER_2 - v;
                return h + ((PI_OVER_2 - h) - v - java.lang.Math.fma(q, pz, -PI_LO * 0.5));
            }
            double b = java.lang.Math.copySign(2.0, v), c = (2 - b) * PI_OVER_4, h = java.lang.Math.fma(b, s, c);
            return h + java.lang.Math.fma(b, java.lang.Math.fma(q, pz,
                    java.lang.Math.fma(-s, s, z) / java.lang.Math.fma(s, 2, Double.MIN_VALUE)),
                    java.lang.Math.fma(b, s, c - h) + (2 - b) * (PI_LO * 0.25));
        }
        return java.lang.Math.acos(v);
    }

    /**
     * The arc tangent of {@code r}.
     * <p>
     * Reduce the angle to the nearest multiple of {@code pi/8} and add a polynomial for the rest,
     * with one division. For all floats the error stayed within 0.50001 ulp. Strict mode uses
     * {@code StrictMath.atan}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float atan(float r) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.atan(r);
        // atan(|r|) = k pi/8 + atan(d), d = (|r| c - s) / (|r| s + c), where s and c are the sine and
        // the cosine of k pi/8. The thresholds tan((2j + 1) pi/16) below |r| for j = 0..3 count k, so
        // that |d| <= tan(pi/16). There the polynomial has a relative error of 5.2e-13. An infinite r
        // would give infinity * 0 with c = 0 at k = 4. 2^100 has the same arc tangent in double.
        double a = java.lang.Math.abs((double) r);
        if (a > 0x1p100) a = 0x1p100;
        int k = (a > 0x1.975f5e0553158p-3 ? 1 : 0) + (a > 0x1.561b82ab7f990p-1 ? 1 : 0)
                + (a > 0x1.7f218e25a7461p+0 ? 1 : 0) + (a > 0x1.41bfee2424771p+2 ? 1 : 0);
        double s = TAB_SIN[4 * k], c = TAB_COS[4 * k];
        if (Cfg.USE_FMA) {
            double d = java.lang.Math.fma(a, c, -s) / java.lang.Math.fma(a, s, c), t = d * d;
            return (float) java.lang.Math.copySign(java.lang.Math.fma(k, PI_OVER_8, java.lang.Math.fma(d * t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, A11, A9), A7), A5), A3), d)), r);
        }
        double d = (a * c - s) / (a * s + c), t = d * d;
        return (float) java.lang.Math.copySign(k * PI_OVER_8 + ((d * t) * (t * (t * (t * (t * A11 + A9) + A7) + A5) + A3) + d), r);
    }

    // (atan(d) - d) / d^3 as a polynomial in d^2 for |d| <= tan(pi/16)
    private static final double A3 = -0x1.555555551a751p-2, A5 = 0x1.99999753ef3d0p-3, A7 = -0x1.24907c14efa03p-3,
            A9 = 0x1.c61b81add7140p-4, A11 = -0x1.56db28f230222p-4;
    /**
     * The arc tangent of {@code r}.
     * <p>
     * With FMA, uses {@code atan2(r, 1)} with the accuracy of {@link #atan2(double, double)}.
     * Without FMA, uses {@code java.lang.Math.atan}. Strict mode uses {@code StrictMath.atan}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double atan(double r) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.atan(r);
        if (Cfg.USE_FMA) {
            // atan2(r, 1) of atan2(double, double), written out with x = 1 (a call level less):
            // signum(x) = 1, so g = signum(1 - |r|) and q = (1 - g)/4. This is 0, 1/4 or 1/2, which
            // makes q PI exact.
            double ay = java.lang.Math.abs(r);
            double mn = java.lang.Math.min(1.0, ay), mx = java.lang.Math.max(1.0, ay);
            if (mx == Double.POSITIVE_INFINITY) return java.lang.Math.atan2(r, 1.0);
            int j = (int) (mn / mx * 64 + 0.5);
            double c = j * 0x1p-6;
            double d = java.lang.Math.fma(-c, mx, mn) / java.lang.Math.fma(c, mn, mx), t = d * d;
            double g = java.lang.Math.signum(1.0 - ay), q = (1 - g) * 0.25;
            double qh = q * PI, ql = q * PI_LO;
            double h = java.lang.Math.fma(g, DTAB_ATAN[j], qh), e = java.lang.Math.fma(g, DTAB_ATAN[j], qh - h);
            double h2 = java.lang.Math.fma(g, d, h), e2 = java.lang.Math.fma(g, d, h - h2);
            return java.lang.Math.copySign(h2 + java.lang.Math.fma(g, java.lang.Math.fma(d * t, java.lang.Math.fma(t, java.lang.Math.fma(t, -1.0 / 7, 0.2), -1.0 / 3), DTAB_ATAN_LO[j]), e + e2 + ql), r);
        }
        return java.lang.Math.atan(r);
    }

    /**
     * Approximate atan on [0, 1] with the odd polynomial a (1 + c3 a^2 + c5 a^4 + c7 a^6) from
     * https://math.stackexchange.com/questions/1098487/atan2-faster-approximation/1105038#answer-1105038.
     * The original coefficients caused a 4e-4 jump at |y| = |x|. This minimax fit keeps the slope
     * at 1 at the origin and limits absolute error to 1.51e-4. Keep the evaluation order so both
     * octants give exactly pi/4 on the diagonal in both precisions.
     */
    private static double fastAtan2(double y, double x) {
        double ax = x >= 0.0 ? x : -x;
        double ay = y >= 0.0 ? y : -y;
        // Match java.lang.Math.atan2 for signed zeros. The sign of x selects 0 or pi, and y
        // supplies the sign of the result.
        if (ax == 0.0 && ay == 0.0)
            return java.lang.Math.copySign(Double.doubleToRawLongBits(x) < 0 ? PI : 0.0, y);
        // Use a ratio of 1 on the diagonal, even for two infinities. Dividing them would give
        // NaN. NaN inputs still propagate through the division.
        double a = ay > ax ? ax / ay : ay == ax ? 1.0 : ay / ax;
        double s = a * a;
        double r = ((((-0.04233020945105401 * s) + 0.1534299488420681) * s) - 0.3257015759935658) * s * a + a;
        if (ay > ax) r = PI_OVER_2 - r;
        if (x < 0.0) r = PI - r;
        // copySign keeps -0.0 negative: atan2(-0.0, -1) is -pi, like java.lang.Math.
        return java.lang.Math.copySign(r, y);
    }

    private static float fastAtan2(float y, float x) {
        float ax = x >= 0.0f ? x : -x;
        float ay = y >= 0.0f ? y : -y;
        if (ax == 0.0f && ay == 0.0f)
            return java.lang.Math.copySign(Float.floatToRawIntBits(x) < 0 ? PI_f : 0.0f, y);
        float a = ay > ax ? ax / ay : ay == ax ? 1.0f : ay / ax;
        float s = a * a;
        float r = ((((-0.0423302092f * s) + 0.153429955f) * s) - 0.325701565f) * s * a + a;
        if (ay > ax) r = PI_OVER_2_f - r;
        if (x < 0.0f) r = PI_f - r;
        return java.lang.Math.copySign(r, y);
    }

    /**
     * Return the angle of {@code (x, y)} in radians. See {@link #setFastmath} for the
     * approximation.
     * <p>
     * Across 40 million pairs, eight results rounded incorrectly. All stayed within 0.5001 ulp.
     * Signed zeros and axes give exact results. The calculation reduces the ratio of the smaller
     * magnitude to the larger to a table value {@code atan(j/32)} and a polynomial correction. It
     * restores the octant without branching. Strict mode uses {@code StrictMath.atan2}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float atan2(float y, float x) {
        if (Cfg.FASTMATH) return fastAtan2(y, x);
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.atan2(y, x);
        // (both zero: the special cases of atan2, the quotient below would be 0/0)
        if (x == 0.0f && y == 0.0f) return (float) java.lang.Math.atan2(y, x);
        // Use double precision so rounding z costs at most about 1e-16 in d. For j = 0, d = z.
        // Otherwise this error is far below a float ulp of atan(j/32). The omitted d^7/7 is at
        // most 1.3e-13 of d. The signs of |x| - |y| and x select the octant. Restore the sign of
        // y last. Either input can be infinite after scaling.
        double ax = java.lang.Math.abs((double) x), ay = java.lang.Math.abs((double) y);
        double z = java.lang.Math.min(ax, ay) / java.lang.Math.max(ax, ay);
        int j = (int) (z * 32 + 0.5);
        double c = j * 0.03125;
        double s = java.lang.Math.signum(ax - ay), sx = java.lang.Math.signum((double) x);
        // Choose FMA once to avoid another call at each multiply-add.
        if (Cfg.USE_FMA) {
            double d = (z - c) / java.lang.Math.fma(z, c, 1.0), t = d * d;
            double a = DTAB_ATAN[2 * j] + java.lang.Math.fma(d * t, java.lang.Math.fma(t, 0.2, -1.0 / 3), d);
            double r = java.lang.Math.fma(s, a, (1 - s) * (PI_OVER_2 / 2));
            return (float) java.lang.Math.copySign(java.lang.Math.fma(sx, r, (1 - sx) * PI_OVER_2), (double) y);
        }
        double d = (z - c) / (z * c + 1.0), t = d * d;
        double a = DTAB_ATAN[2 * j] + ((d * t) * (t * 0.2 + (-1.0 / 3)) + d);
        double r = (s * a + ((1 - s) * (PI_OVER_2 / 2)));
        return (float) java.lang.Math.copySign((sx * r + ((1 - sx) * PI_OVER_2)), (double) y);
    }

    /**
     * Return the angle of {@code (x, y)} in radians. See {@link #setFastmath} for the
     * approximation.
     * <p>
     * Across 3.6 million input pairs, the error stayed within 1.38 ulp except near {@code 2^-7}
     * radians. About one result in 100 rounded incorrectly. For {@code java.lang.Math.atan2} the
     * figures were 1.46 ulp and one in six.
     * <p>
     * For positive {@code x} and {@code |y| / x} up to 0.03% above {@code 1/128}, allow 1.7 ulp.
     * Just below {@code 2^-7} radians the ulp halves. For ratios up to 0.002% above
     * {@code 1/128}, allow 2.1 ulp. Tests of 200 million inputs there found a maximum of 2.011
     * ulp.
     * <p>
     * With FMA, the calculation combines a split table entry {@code atan(j/64)} with a polynomial
     * correction and restores the octant without branching. Without FMA, it uses
     * {@code java.lang.Math.atan2}. Strict mode uses {@code StrictMath.atan2}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double atan2(double y, double x) {
        if (Cfg.FASTMATH) return fastAtan2(y, x);
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.atan2(y, x);
        if (Cfg.USE_FMA) {
            // For z = min/max and c = round(64 z)/64, atan(z) = atan(c) + atan(d), where d = (min
            // - c max)/(max + c min). FMA keeps the numerator accurate. Since |d| <= 1/128,
            // truncating atan(d) after d^7 leaves less than 4e-20. Two Fast2Sums preserve q pi +
            // g atan(c) + g d. Near z = 1/128, d is about as large as the result, so its rounding
            // error matters. Share the Math.atan2 fallback for zero and infinite inputs to stay
            // within C2's 325-byte inlining limit.
            double ax = java.lang.Math.abs(x), ay = java.lang.Math.abs(y);
            double mn = java.lang.Math.min(ax, ay), mx = java.lang.Math.max(ax, ay);
            if (mx != 0.0 && mx != Double.POSITIVE_INFINITY) {
                int j = (int) (mn / mx * 64 + 0.5);
                double c = j * 0x1p-6;
                double d = java.lang.Math.fma(-c, mx, mn) / java.lang.Math.fma(c, mn, mx), t = d * d;
                double s = java.lang.Math.signum(ax - ay), sx = java.lang.Math.signum(x), g = sx * s;
                double q = sx * (1 - s) * 0.25 + (1 - sx) * 0.5;
                double qh = q * PI, ql = java.lang.Math.fma(q, PI, -qh) + q * PI_LO;
                double h = java.lang.Math.fma(g, DTAB_ATAN[j], qh), e = java.lang.Math.fma(g, DTAB_ATAN[j], qh - h);
                double h2 = java.lang.Math.fma(g, d, h), e2 = java.lang.Math.fma(g, d, h - h2);
                return java.lang.Math.copySign(h2 + java.lang.Math.fma(g, java.lang.Math.fma(d * t, java.lang.Math.fma(t, java.lang.Math.fma(t, -1.0 / 7, 0.2), -1.0 / 3), DTAB_ATAN_LO[j]), e + e2 + ql), y);
            }
        }
        return java.lang.Math.atan2(y, x);
    }

    // Rounded values of atan(j/64) for j = 0..64 and their residuals. The float atan2 uses the
    // even entries for atan(j/32).
    private static final double[] DTAB_ATAN = {
        0.0, 0x1.fff555bbb729bp-7, 0x1.ffd55bba97625p-6, 0x1.7fb818430da2ap-5,
        0x1.ff55bb72cfdeap-5, 0x1.3f59f0e7c559dp-4, 0x1.7ee182602f10fp-4, 0x1.be39ebe6f07c3p-4,
        0x1.fd5ba9aac2f6ep-4, 0x1.1e1fafb043727p-3, 0x1.3d6eee8c6626cp-3, 0x1.5c9811e3ec26ap-3,
        0x1.7b97b4bce5b02p-3, 0x1.9a6a8e96c8626p-3, 0x1.b90d7529260a2p-3, 0x1.d77d5df205736p-3,
        0x1.f5b75f92c80ddp-3, 0x1.09dc597d86362p-2, 0x1.18bf5a30bf178p-2, 0x1.278372057ef46p-2,
        0x1.362773707ebccp-2, 0x1.44aa436c2af0ap-2, 0x1.530ad9951cd4ap-2, 0x1.614840309cfe2p-2,
        0x1.6f61941e4def1p-2, 0x1.7d5604b63b3f7p-2, 0x1.8b24d394a1b25p-2, 0x1.98cd5454d6b18p-2,
        0x1.a64eec3cc23fdp-2, 0x1.b3a911da65c6cp-2, 0x1.c0db4c94ec9f0p-2, 0x1.cde53432c1351p-2,
        0x1.dac670561bb4fp-2, 0x1.e77eb7f175a34p-2, 0x1.f40dd0b541418p-2, 0x1.0039c73c1a40cp-1,
        0x1.0657e94db30d0p-1, 0x1.0c6145b5b43dap-1, 0x1.1255d9bfbd2a9p-1, 0x1.1835a88be7c13p-1,
        0x1.1e00babdefeb4p-1, 0x1.23b71e2cc9e6ap-1, 0x1.2958e59308e31p-1, 0x1.2ee628406cbcap-1,
        0x1.345f01cce37bbp-1, 0x1.39c391cd4171ap-1, 0x1.3f13fb89e96f4p-1, 0x1.445065b795b56p-1,
        0x1.4978fa3269ee1p-1, 0x1.4e8de5bb6ec04p-1, 0x1.538f57b89061fp-1, 0x1.587d81f732fbbp-1,
        0x1.5d58987169b18p-1, 0x1.6220d115d7b8ep-1, 0x1.66d663923e087p-1, 0x1.6b798920b3d99p-1,
        0x1.700a7c5784634p-1, 0x1.748978fba8e0fp-1, 0x1.78f6bbd5d315ep-1, 0x1.7d528289fa093p-1,
        0x1.819d0b7158a4dp-1, 0x1.85d69576cc2c5p-1, 0x1.89ff5ff57f1f8p-1, 0x1.8e17aa99cc05ep-1,
        0x1.921fb54442d18p-1};
    private static final double[] DTAB_ATAN_LO = {
        0.0, -0x1.220c39d4dff50p-61, -0x1.5ec431444912cp-60, -0x1.86ef8f794f105p-63,
        -0x1.c934d86d23f1dp-60, 0x1.ac4ce285df847p-58, -0x1.cfb654c0c3d98p-58,
        0x1.f7b8f29a05987p-58, -0x1.cd37686760c17p-59, -0x1.b485914dacf8cp-59,
        0x1.61a3b0ce9281bp-57, -0x1.054ab2c010f3dp-58, 0x1.347b0b4f881cap-58,
        0x1.cf601e7b4348ep-59, 0x1.17b10d2e0e5abp-61, 0x1.c648d1534597ep-57, 0x1.8ab6e3cf7afbdp-57,
        0x1.62e47390cb865p-56, 0x1.30ca4748b1bf9p-57, -0x1.077cdd36dfc81p-56,
        -0x1.963a544b672d8p-57, -0x1.5d5e43c55b3bap-56, -0x1.2566480884082p-57,
        -0x1.a725715711f00p-56, -0x1.c63aae6f6e918p-56, 0x1.69c885c2b249ap-56,
        0x1.b6d0ba3748fa8p-56, 0x1.9e6c988fd0a77p-56, -0x1.24dec1b50b7ffp-56,
        0x1.ae187b1ca5040p-56, -0x1.cc1ce70934c34p-56, -0x1.a2cfa4418f1adp-56,
        0x1.a2b7f222f65e2p-56, 0x1.0e53dc1bf3435p-56, -0x1.a3992dc382a23p-57,
        -0x1.b32c949c9d593p-55, -0x1.d5b495f6349e6p-56, 0x1.974fa13b5404fp-58,
        -0x1.2bdaee1c0ee35p-58, 0x1.c621cec00c301p-55, -0x1.928df287a668fp-58,
        0x1.c421c9f38224ep-57, -0x1.09e73b0c6c087p-56, 0x1.c5d5e9ff0cf8dp-55,
        0x1.1021137c71102p-55, -0x1.2304331d8bf46p-55, 0x1.ecf8b492644f0p-56,
        -0x1.f76d0163f79c8p-56, 0x1.2419a87f2a458p-56, 0x1.4a33dbeb3796cp-55,
        -0x1.1bb74abda520cp-55, -0x1.5e5c9d8c5a950p-56, 0x1.0028e4bc5e7cap-57,
        -0x1.2b785350ee8c1p-57, -0x1.6ea6febe8bbbap-56, -0x1.a80386188c50ep-55,
        -0x1.8c34d25aadef6p-56, 0x1.7b2a6165884a1p-59, 0x1.406a089803740p-55,
        0x1.560821e2f3aa9p-55, -0x1.bf76229d3b917p-56, 0x1.6b66e7fc8b8c3p-57,
        -0x1.55b9a5e177a1bp-55, -0x1.ec182ab042f61p-56, 0x1.1a62633145c07p-55};
    private static final double PI_LO = 0x1.1a62633145c07p-53;

    /**
     * The square root of {@code r}.
     * <p>
     * Valid input: {@code r} must not be negative.
     */
    public static float sqrt(float r) { return (float) java.lang.Math.sqrt(r); }
    /**
     * The square root of {@code r}.
     * <p>
     * Valid input: {@code r} must not be negative.
     */
    public static double sqrt(double r) { return java.lang.Math.sqrt(r); }

    /**
     * The reciprocal square root {@code 1 / sqrt(r)}.
     * <p>
     * Valid input: {@code r} must be positive.
     */
    public static float invsqrt(float r) { return 1.0f / (float) java.lang.Math.sqrt(r); }
    /**
     * The reciprocal square root {@code 1 / sqrt(r)}.
     * <p>
     * Valid input: {@code r} must be positive.
     */
    public static double invsqrt(double r) { return 1.0 / java.lang.Math.sqrt(r); }

    /**
     * {@code a} raised to the power {@code b}, as {@code java.lang.Math.pow}.
     * <p>
     * Powers of 2 with exponents between -1010 and 1010 use the table of {@link #exp(double)}: within
     * 0.54 ulp, and exact for a whole {@code b}. Strict mode uses {@code StrictMath.pow}.
     * <p>
     * Valid input: {@code a} must not be negative.
     */
    public static double pow(double a, double b) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.pow(a, b);
        // The rest b - k/32 is exact. The first test costs nothing where the base is a constant, as in exp2.
        if (a == 2.0 && java.lang.Math.abs(b) < 1010.0) {
            double x = b * 32.0, k = java.lang.Math.rint(x);
            return timesRootOfTwo((x - k) * (LN_2 / 32), (int) k);
        }
        return java.lang.Math.pow(a, b);
    }
    /**
     * Euler's number raised to the power {@code a}.
     * <p>
     * Split {@code a} into {@code k ln 2 / 32 + r}, look up {@code 2^(k/32)} and evaluate a short
     * polynomial for {@code e^r}: within 0.54 ulp for {@code a} between -700 and 700. Outside, the
     * result is that of {@code java.lang.Math.exp}. Strict mode uses {@code StrictMath.exp}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double exp(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.exp(a);
        if (!(java.lang.Math.abs(a) < 700.0)) return java.lang.Math.exp(a);
        double k = java.lang.Math.rint(a * (32 * INV_LN_2));
        double r = Cfg.USE_FMA ? java.lang.Math.fma(-k, LN_2_LO_D, java.lang.Math.fma(-k, LN_2_HI_D, a)) : (a - k * LN_2_HI_D) - k * LN_2_LO_D;
        return timesRootOfTwo(r, (int) k);
    }
    // e^r 2^(i/32) for |r| <= ln 2 / 64. The polynomial of degree 6 is within 1e-19 of e^r - 1: E3D and
    // E5D take up most of the next term. The callers keep the result above 2^-1011, because without fma
    // the product with the smaller part would lose its last bits next to the subnormal numbers.
    private static double timesRootOfTwo(double r, int i) {
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52)), lo = TAB_EXP_LO[i & 31], q = r * r;
        if (Cfg.USE_FMA)
            return java.lang.Math.fma(t, java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(q, 1.0 / 720, java.lang.Math.fma(r, E5D, 1.0 / 24)), java.lang.Math.fma(r, E3D, 0.5)), r) + lo, t);
        return t * (q * (q * (q * (1.0 / 720) + (r * E5D + 1.0 / 24)) + (r * E3D + 0.5)) + r + lo) + t;
    }

    /**
     * {@code a * b + c}, fused into one rounding unless {@code joml.useFma} is off (see {@link
     * #setUseFma}).
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float fma(float a, float b, float c) {
        if (Cfg.USE_FMA) return java.lang.Math.fma(a, b, c);
        return a * b + c;
    }
    /**
     * {@code a * b + c}, fused into one rounding unless {@code joml.useFma} is off (see {@link
     * #setUseFma}).
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double fma(double a, double b, double c) {
        if (Cfg.USE_FMA) return java.lang.Math.fma(a, b, c);
        return a * b + c;
    }

    /**
     * The natural logarithm of {@code a}.
     * <p>
     * Split {@code a} into {@code 2^e m}, look up a reciprocal {@code c} of {@code m} and its
     * logarithm and evaluate a short polynomial for {@code ln(m c)} in double. The measured error is
     * at most 0.50001 ulp. Strict mode uses {@code StrictMath.log}.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static float log(float a) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.log(a);
        // The bits less those of 0.70703125 hold e above bit 52 and the interval of m below.
        // m c - 1 is exact and at most 1/64. The polynomial of degree 6 is within 4.2e-15 of ln(m c),
        // which is at most 3.3e-13 of the result.
        if (!(a > 0f && a <= Float.MAX_VALUE)) return (float) java.lang.Math.log(a);
        long b = Double.doubleToRawLongBits(a), d = b - TAB_LOG_MIN;
        int i = (int) (d >> 46) & 62;
        double m = Double.longBitsToDouble(b - (d & 0xfff0000000000000L)), e = d >> 52;
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(m, TAB_LOG[i], -1.0), t = r * r;
            double l = TAB_LOG[i + 1] + java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, L6, java.lang.Math.fma(r, L5, L4)), java.lang.Math.fma(r, L3, -0.5)), r);
            return (float) java.lang.Math.fma(e, LN_2, l);
        }
        double r = m * TAB_LOG[i] - 1.0, t = r * r;
        double l = TAB_LOG[i + 1] + (t * (t * (t * L6 + (r * L5 + L4)) + (r * L3 - 0.5)) + r);
        return (float) (e * LN_2 + l);
    }
    /**
     * The natural logarithm of {@code a}.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static double log(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.log(a);
        return java.lang.Math.log(a);
    }
    /**
     * The base-10 logarithm of {@code a}.
     * <p>
     * The logarithm of {@link #log(float)} in double times {@code 1 / ln 10}. Every power of ten that
     * is a float has its exact result. The measured error is at most 0.50001 ulp.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static float log10(float a) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.log10(a);
        // log(float) divided by ln 10 before the rounding
        if (!(a > 0f && a <= Float.MAX_VALUE)) return (float) java.lang.Math.log(a);
        long b = Double.doubleToRawLongBits(a), d = b - TAB_LOG_MIN;
        int i = (int) (d >> 46) & 62;
        double m = Double.longBitsToDouble(b - (d & 0xfff0000000000000L)), e = d >> 52;
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(m, TAB_LOG[i], -1.0), t = r * r;
            double l = TAB_LOG[i + 1] + java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, L6, java.lang.Math.fma(r, L5, L4)), java.lang.Math.fma(r, L3, -0.5)), r);
            return (float) (java.lang.Math.fma(e, LN_2, l) * INV_LN_10);
        }
        double r = m * TAB_LOG[i] - 1.0, t = r * r;
        double l = TAB_LOG[i + 1] + (t * (t * (t * L6 + (r * L5 + L4)) + (r * L3 - 0.5)) + r);
        return (float) ((e * LN_2 + l) * INV_LN_10);
    }
    /**
     * The base-10 logarithm of {@code a}.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static double log10(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.log10(a);
        return java.lang.Math.log10(a);
    }
    /**
     * Return the base-2 logarithm. Powers of two give exact results. Add the exponent to
     * {@code log(m) / ln 2}, keeping {@code m} between {@code sqrt(2)/2} and {@code sqrt(2)} to
     * avoid cancellation near 1. Special values follow {@link #log(double)}.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static double log2(double a) {
        if (!(a > 0) || a == Double.POSITIVE_INFINITY) return Cfg.STRICT_MATH ? java.lang.StrictMath.log(a) : java.lang.Math.log(a);
        int shift = 0;
        if (a < Double.MIN_NORMAL) { // subnormal: normalize first
            a *= 0x1p54;
            shift = 54;
        }
        long bits = Double.doubleToRawLongBits(a);
        int e = (int) ((bits - ABOVE_SQRT_HALF) >> 52);
        double m = Double.longBitsToDouble(bits - ((long) e << 52));
        return (e - shift) + (Cfg.STRICT_MATH ? java.lang.StrictMath.log(m) : java.lang.Math.log(m)) * INV_LN_2;
    }
    /**
     * The base-2 logarithm, exact for every power of two.
     * <p>
     * The exponent plus the logarithm of the significand from {@link #log(float)}. The measured error
     * is at most 0.50001 ulp.
     * <p>
     * Valid input: {@code a} must be positive.
     */
    public static float log2(float a) {
        if (Cfg.STRICT_MATH) return (float) (java.lang.StrictMath.log(a) * INV_LN_2);
        // log(float) divided by ln 2, so that e stays whole
        if (!(a > 0f && a <= Float.MAX_VALUE)) return (float) java.lang.Math.log(a);
        long b = Double.doubleToRawLongBits(a), d = b - TAB_LOG_MIN;
        int i = (int) (d >> 46) & 62;
        double m = Double.longBitsToDouble(b - (d & 0xfff0000000000000L)), e = d >> 52;
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(m, TAB_LOG[i], -1.0), t = r * r;
            double l = TAB_LOG[i + 1] + java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, L6, java.lang.Math.fma(r, L5, L4)), java.lang.Math.fma(r, L3, -0.5)), r);
            return (float) java.lang.Math.fma(l, INV_LN_2, e);
        }
        double r = m * TAB_LOG[i] - 1.0, t = r * r;
        double l = TAB_LOG[i + 1] + (t * (t * (t * L6 + (r * L5 + L4)) + (r * L3 - 0.5)) + r);
        return (float) (l * INV_LN_2 + e);
    }

    // [0.70703125, 1.4140625) in 32 intervals for log(float). Each has a reciprocal c of its middle in
    // 24 bits, so that c times a float is exact, and -ln c. The interval around 1 has c = 1, which
    // keeps the digits of a logarithm near zero.
    private static final long TAB_LOG_MIN = 0x3fe6a00000000000L;
    private static final double[] TAB_LOG = new double[64];
    static {
        for (int j = 0; j < 32; j++) {
            double lo = Double.longBitsToDouble(TAB_LOG_MIN + ((long) j << 47)), hi = Double.longBitsToDouble(TAB_LOG_MIN + ((j + 1L) << 47));
            double c = lo <= 1 && 1 < hi ? 1 : (float) (2 / (lo + hi));
            TAB_LOG[2 * j] = c;
            TAB_LOG[2 * j + 1] = 0.0 - java.lang.StrictMath.log(c);
        }
    }
    private static final double L3 = 0x1.555555430b4d3p-2, L4 = -0x1.ffffffdffe665p-3, L5 = 0x1.99abe385510f2p-3, L6 = -0x1.556556089088ep-3;
    private static final double LN_2 = 0.6931471805599453;
    private static final double INV_LN_2 = 1.4426950408889634;
    private static final double INV_LN_10 = 0.4342944819032518;
    // The bits of the first double above sqrt(2)/2. Subtracted from the bits of a positive normal
    // double 2^e m with m from there up to sqrt(2), they leave e in the exponent field.
    private static final long ABOVE_SQRT_HALF = 0x3fe6a09e667f3bceL;
    /**
     * The natural logarithm of {@code 1 + a}, accurate for small {@code a}.
     * <p>
     * Computed in double as {@link #log(float)}: within 0.5001 ulp for every float. Strict mode uses
     * {@code StrictMath.log1p}.
     * <p>
     * Valid input: {@code a} must lie in {@code (-1, Infinity)}.
     */
    public static float log1p(float a) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.log1p(a);
        // From 2^-28 on, 1 + a is exact or a is so large that the rounding does not count. The rest is
        // log(float) with more digits in m.
        if (java.lang.Math.abs(a) < 0x1p-28f) return a;
        if (!(a > -1f && a <= Float.MAX_VALUE)) return (float) java.lang.Math.log1p(a);
        long b = Double.doubleToRawLongBits(1.0 + a), d = b - TAB_LOG_MIN;
        int i = (int) (d >> 46) & 62;
        double m = Double.longBitsToDouble(b - (d & 0xfff0000000000000L)), e = d >> 52;
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(m, TAB_LOG[i], -1.0), t = r * r;
            double l = TAB_LOG[i + 1] + java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, L6, java.lang.Math.fma(r, L5, L4)), java.lang.Math.fma(r, L3, -0.5)), r);
            return (float) java.lang.Math.fma(e, LN_2, l);
        }
        double r = m * TAB_LOG[i] - 1.0, t = r * r;
        double l = TAB_LOG[i + 1] + (t * (t * (t * L6 + (r * L5 + L4)) + (r * L3 - 0.5)) + r);
        return (float) (e * LN_2 + l);
    }
    /**
     * The natural logarithm of {@code 1 + a}, accurate for small {@code a}.
     * <p>
     * Valid input: {@code a} must lie in {@code (-1, Infinity)}.
     */
    public static double log1p(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.log1p(a);
        return java.lang.Math.log1p(a);
    }
    /**
     * {@code e^a - 1}, accurate for small {@code a}.
     * <p>
     * Computed in double as {@link #exp(float)}: within 0.5001 ulp for every float. Strict mode uses
     * {@code StrictMath.expm1}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float expm1(float a) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.expm1(a);
        // t = 2^(k/32) and p = e^r - 1 as in exp(float). t - 1 is exact where the result is small.
        if (a == 0.0f) return a;   // -0 gives -0
        if (!(java.lang.Math.abs(a) < 104f)) return (float) java.lang.Math.expm1(a);
        double k = java.lang.Math.rint(a * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, a)), q = r * r;
            double p = java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r);
            return (float) java.lang.Math.fma(t, p, t - 1.0);
        }
        double r = (a - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        double p = q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r;
        return (float) (t * p + (t - 1.0));
    }
    /**
     * {@code e^a - 1}, accurate for small {@code a}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double expm1(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.expm1(a);
        return java.lang.Math.expm1(a);
    }
    // Valid inputs keep the sum of squares in range. Double precision also represents each
    // squared float exactly, leaving only a possible double rounding at the end. Plain IEEE
    // operations give the same result everywhere. For 256 calls, this took 140 ns versus 826 ns
    // (float) and 679 ns (double) for Math.hypot.
    /**
     * {@code sqrt(x * x + y * y)}, computed in double.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float hypot(float x, float y) {
        double dx = x, dy = y;
        return (float) java.lang.Math.sqrt(dx * dx + dy * dy);
    }
    /**
     * {@code sqrt(x * x + y * y)}, the sum of squares fused (see {@link #setUseFma}).
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double hypot(double x, double y) { return java.lang.Math.sqrt(Cfg.USE_FMA ? java.lang.Math.fma(x, x, y * y) : x * x + y * y); }
    /**
     * The cube root of {@code a}.
     * <p>
     * All floats have the result of {@code (float) StrictMath.cbrt(a)}, with strict math or
     * without. Two steps of Halley's method in double take two divisions, where the standard
     * functions take five.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float cbrt(float a) {
        double x = a;
        if (x == 0 || !(java.lang.Math.abs(x) <= Float.MAX_VALUE)) return a;
        // A third of the bits, exponent and significand as one number, gives the root to 5 bits.
        // Each step triples them. No float is a subnormal double.
        long bits = Double.doubleToRawLongBits(x);
        double r = Double.longBitsToDouble((bits & Long.MIN_VALUE) | ((bits & Long.MAX_VALUE) / 3 + 0x2a9f7893782da1ceL));
        double c = r * r * r;
        r = r * (x + x + c) / (x + c + c);
        c = r * r * r;
        return (float) (r * (x + x + c) / (x + c + c));
    }
    /**
     * The cube root of {@code a}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double cbrt(double a) {
        if (Cfg.STRICT_MATH) return java.lang.StrictMath.cbrt(a);
        return java.lang.Math.cbrt(a);
    }
    /**
     * {@code a} raised to the power {@code b}.
     * <p>
     * Computed in double as {@code e^(b ln a)} with the tables of {@link #log(float)} and
     * {@link #exp(float)}: within 0.5001 ulp. Strict mode uses {@code StrictMath.pow}.
     * <p>
     * Valid input: {@code a} must not be negative.
     */
    public static float pow(float a, float b) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.pow(a, b);
        // 2^b as in exp(float), with the exact rest r = b - k/32: a whole b gives the exact power of
        // two. The test costs nothing where the base is a constant, as in exp2.
        if (a == 2f && java.lang.Math.abs(b) < 152f) {
            double x = b * 32.0, k = java.lang.Math.rint(x), r = (x - k) * (LN_2 / 32), q = r * r;
            int i = (int) k;
            double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
            if (Cfg.USE_FMA) return (float) java.lang.Math.fma(t, java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r), t);
            return (float) (t * (q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r) + t);
        }
        // The exponents 2 and 0.5 stay with java.lang.Math: where they are constants, the compiler makes
        // a product or a root of them, and a square that lies between two floats keeps its rounding.
        if (a > 0f && a <= Float.MAX_VALUE && b != 2f && b != 0.5f) {
            double y = b * ln(a);
            if (java.lang.Math.abs(y) < 104.0) return powerOfE(y);
        }
        return (float) java.lang.Math.pow(a, b);
    }
    // The logarithm of a positive finite float as in log(float), but with a polynomial of degree 8.
    // It is within 1.5e-19 of ln(m c), so that a product with a large exponent keeps enough digits.
    private static double ln(float a) {
        long b = Double.doubleToRawLongBits(a), d = b - TAB_LOG_MIN;
        int i = (int) (d >> 46) & 62;
        double m = Double.longBitsToDouble(b - (d & 0xfff0000000000000L)), e = d >> 52;
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(m, TAB_LOG[i], -1.0), t = r * r;
            double l = java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, P8, java.lang.Math.fma(r, P7, P6)), java.lang.Math.fma(r, P5, P4)), java.lang.Math.fma(r, P3, -0.5)), r);
            return java.lang.Math.fma(e, LN_2, TAB_LOG[i + 1] + l);
        }
        double r = m * TAB_LOG[i] - 1.0, t = r * r;
        double l = t * (t * (t * (t * P8 + (r * P7 + P6)) + (r * P5 + P4)) + (r * P3 - 0.5)) + r;
        return e * LN_2 + (TAB_LOG[i + 1] + l);
    }
    private static final double P3 = 0x1.555555555591cp-2, P4 = -0x1.0000000000366p-2, P5 = 0x1.999999145d0cap-3, P6 = -0x1.555554dd6b786p-3, P7 = 0x1.24a80d86c027fp-3, P8 = -0x1.0013972a9cbc6p-3;
    // exp(float) for an argument in double between -104 and 104
    private static float powerOfE(double y) {
        double k = java.lang.Math.rint(y * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, y)), q = r * r;
            return (float) java.lang.Math.fma(t, java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r), t);
        }
        double r = (y - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        return (float) (t * (q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r) + t);
    }
    /**
     * Euler's number raised to the power {@code a}.
     * <p>
     * Split {@code a} into {@code k ln 2 / 32 + r}, look up {@code 2^(k/32)} and evaluate a short
     * polynomial for {@code e^r} in double. The result is the nearest float for all but one argument,
     * where it is an almost exact tie. Strict mode uses {@code StrictMath.exp}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float exp(float a) {
        if (Cfg.STRICT_MATH) return (float) java.lang.StrictMath.exp(a);
        // Beyond +-104 the result is infinity or zero.
        if (!(java.lang.Math.abs(a) < 104f)) return (float) java.lang.Math.exp(a);
        double k = java.lang.Math.rint(a * (32 * INV_LN_2));
        int i = (int) k;
        double t = Double.longBitsToDouble(TAB_EXP[i & 31] + ((long) (i >> 5) << 52));
        if (Cfg.USE_FMA) {
            double r = java.lang.Math.fma(-k, LN_2_LO, java.lang.Math.fma(-k, LN_2_HI, a)), q = r * r;
            return (float) java.lang.Math.fma(t, java.lang.Math.fma(q, java.lang.Math.fma(q, java.lang.Math.fma(r, E5, E4), java.lang.Math.fma(r, 1.0 / 6, 0.5)), r), t);
        }
        double r = (a - k * LN_2_HI) - k * LN_2_LO, q = r * r;
        return (float) (t * (q * (q * (r * E5 + E4) + (r * (1.0 / 6) + 0.5)) + r) + t);
    }

    // The bits of 2^(j/32) for j = 0..31. Adding floor(k / 32) to the exponent field multiplies by
    // that power of two. ln 2 / 32 = HI + LO, where HI has 40 bits, so that k HI is exact. For
    // |r| <= ln 2 / 64 the polynomial of degree 5 is within 2.4e-16 of e^r.
    private static final long[] TAB_EXP = new long[32];
    private static final double LN_2_HI = 0x1.62e42fefa4p-6, LN_2_LO = -0x1.8432a1b0e2634p-48;
    private static final double E4 = 0x1.5555a39f34445p-5, E5 = 0x1.11113dcd8f3c6p-7;
    static {
        for (int j = 0; j < 32; j++)
            TAB_EXP[j] = Double.doubleToRawLongBits(java.lang.StrictMath.pow(2, j / 32.0));
    }
    // 2^(j/32) = t (1 + lo) for the number t in TAB_EXP, for the exponentials in double.
    private static final double[] TAB_EXP_LO = {
            0, 0x1.cd2524p-55, 0x1.79aa66p-54, -0x1.556522p-54,
            -0x1.01b15ep-55, 0x1.aecf74p-54, 0x1.68efdep-54, 0x1.2f7e16p-55,
            0x1.34d754p-55, -0x1.24aedcp-54, 0x1.59f48ap-55, 0x1.363ed6p-59,
            0x1.690cecp-56, -0x1.8dec6cp-56, 0x1.063e1ep-54, -0x1.c33c54p-55,
            -0x1.3b3efcp-54, -0x1.81f648p-56, -0x1.b32dccp-56, 0x1.6fe9fcp-54,
            -0x1.aa41dcp-54, -0x1.da9b88p-58, 0x1.1affc2p-56, 0x1.5277cap-54,
            -0x1.800c04p-54, -0x1.8d6f44p-57, 0x1.36eae4p-56, 0x1.76b2c6p-57,
            0x1.4a385ap-56, -0x1.2d521p-55, -0x1.ff7128p-55, 0x1.a64a94p-55
    };
    // ln 2 / 32 again: k has up to 15 bits in double, so that HI may have only 37.
    private static final double LN_2_HI_D = 0x1.62e42fefap-6, LN_2_LO_D = 0x1.cf79abc9e3b3ap-45;
    private static final double E3D = 0x1.5555555540527p-3, E5D = 0x1.11116887cccb6p-7;
    /**
     * The size of a unit in the last place of the argument, as {@code java.lang.Math.ulp}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float ulp(float f) {
        // The number with the other last bit has the same exponent, so the difference is exact.
        f = java.lang.Math.abs(f);
        return f <= Float.MAX_VALUE ? java.lang.Math.abs(Float.intBitsToFloat(Float.floatToRawIntBits(f) ^ 1) - f) : f;
    }
    /**
     * The size of a unit in the last place of the argument, as {@code java.lang.Math.ulp}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double ulp(double d) {
        // as ulp(float)
        d = java.lang.Math.abs(d);
        return d <= Double.MAX_VALUE ? java.lang.Math.abs(Double.longBitsToDouble(Double.doubleToRawLongBits(d) ^ 1L) - d) : d;
    }
    /**
     * The adjacent floating-point value towards positive infinity.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float nextUp(float f) {
        if (!(f < Float.POSITIVE_INFINITY)) return f;
        f += 0.0f;
        return Float.intBitsToFloat(Float.floatToRawIntBits(f) + (f >= 0.0f ? +1 : -1));
    }
    /**
     * The adjacent floating-point value towards positive infinity.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double nextUp(double d) {
        if (!(d < Double.POSITIVE_INFINITY)) return d;
        d += 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d) + (d >= 0.0d ? +1L : -1L));
    }
    /**
     * The adjacent floating-point value towards negative infinity.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float nextDown(float f) {
        if (!(f > Float.NEGATIVE_INFINITY)) return f;
        if (f == 0.0f) return -Float.MIN_VALUE;
        return Float.intBitsToFloat(Float.floatToRawIntBits(f) + (f > 0.0f ? -1 : +1));
    }
    /**
     * The adjacent floating-point value towards negative infinity.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double nextDown(double d) {
        if (!(d > Double.NEGATIVE_INFINITY)) return d;
        if (d == 0.0d) return -Double.MIN_VALUE;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d) + (d > 0.0d ? -1L : +1L));
    }
    /**
     * {@code magnitude} with the sign bit of {@code sign}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float copySign(float magnitude, float sign) {
        return Float.intBitsToFloat((Float.floatToRawIntBits(sign) & 0x80000000)
                | (Float.floatToRawIntBits(magnitude) & 0x7fffffff));
    }
    /**
     * {@code magnitude} with the sign bit of {@code sign}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double copySign(double magnitude, double sign) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(sign) & 0x8000000000000000L)
                | (Double.doubleToRawLongBits(magnitude) & 0x7fffffffffffffffL));
    }

    /**
     * The absolute value of the argument, as {@code java.lang.Math.abs}.
     * <p>
     * Valid input: any value.
     */
    public static int abs(int r) { return java.lang.Math.abs(r); }
    /**
     * The absolute value of the argument, as {@code java.lang.Math.abs}.
     * <p>
     * Valid input: any value.
     */
    public static long abs(long r) { return java.lang.Math.abs(r); }
    /**
     * The absolute value of the argument, as {@code java.lang.Math.abs}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float abs(float r) { return java.lang.Math.abs(r); }
    /**
     * The absolute value of the argument, as {@code java.lang.Math.abs}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double abs(double r) { return java.lang.Math.abs(r); }

    /**
     * The larger of the two values, as {@code java.lang.Math.max}.
     * <p>
     * Valid input: any value.
     */
    public static int max(int x, int y) { return java.lang.Math.max(x, y); }
    /**
     * The smaller of the two values, as {@code java.lang.Math.min}.
     * <p>
     * Valid input: any value.
     */
    public static int min(int x, int y) { return java.lang.Math.min(x, y); }
    /**
     * The larger of the two values, as {@code java.lang.Math.max}.
     * <p>
     * Valid input: any value.
     */
    public static long max(long x, long y) { return java.lang.Math.max(x, y); }
    /**
     * The smaller of the two values, as {@code java.lang.Math.min}.
     * <p>
     * Valid input: any value.
     */
    public static long min(long x, long y) { return java.lang.Math.min(x, y); }
    // Valid inputs exclude NaN and either sign of zero is acceptable. A comparison avoids the
    // extra instructions C2 emits on x86 for Math.min and Math.max to handle both cases. In JMH,
    // 256 sets of eight values took 670 ns in a predictable order and 1019 ns in random order,
    // down from 3194 ns. The Vector API keeps Java's NaN and signed-zero behavior.
    /**
     * Return the larger value. Ties, including signed zeros, return {@code a}. If either operand
     * is NaN, the comparison returns {@code b}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float max(float a, float b) { return a >= b ? a : b; }
    /**
     * Return the smaller value. Ties, including signed zeros, return {@code a}. If either operand
     * is NaN, the comparison returns {@code b}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float min(float a, float b) { return a <= b ? a : b; }
    /**
     * Return the larger value. Ties, including signed zeros, return {@code a}. If either operand
     * is NaN, the comparison returns {@code b}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double max(double a, double b) { return a >= b ? a : b; }
    /**
     * Return the smaller value. Ties, including signed zeros, return {@code a}. If either operand
     * is NaN, the comparison returns {@code b}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double min(double a, double b) { return a <= b ? a : b; }

    /**
     * {@code v} clamped to {@code [lo, hi]}.
     * <p>
     * Valid input: {@code lo} must not exceed {@code hi}.
     */
    public static int clamp(int v, int lo, int hi) { return java.lang.Math.min(java.lang.Math.max(v, lo), hi); }
    /**
     * {@code v} clamped to {@code [lo, hi]}.
     * <p>
     * Valid input: {@code lo} must not exceed {@code hi}.
     */
    public static long clamp(long v, long lo, long hi) { return java.lang.Math.min(java.lang.Math.max(v, lo), hi); }
    /**
     * {@code v} clamped to {@code [lo, hi]}, by comparisons (see {@link #min(float, float)}): a NaN
     * {@code v} gives NaN.
     * <p>
     * Valid input: {@code lo} must not exceed {@code hi}.
     */
    public static float clamp(float v, float lo, float hi) { return v < lo ? lo : v > hi ? hi : v; }
    /**
     * {@code v} clamped to {@code [lo, hi]}, by comparisons (see {@link #min(float, float)}): a NaN
     * {@code v} gives NaN.
     * <p>
     * Valid input: {@code lo} must not exceed {@code hi}.
     */
    public static double clamp(double v, double lo, double hi) { return v < lo ? lo : v > hi ? hi : v; }

    /**
     * The largest integral value not above {@code v}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double floor(double v) { return java.lang.Math.floor(v); }
    /**
     * The largest integral value not above {@code v}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float floor(float v) { return (float) java.lang.Math.floor(v); }
    /**
     * The smallest integral value not below {@code v}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double ceil(double v) { return java.lang.Math.ceil(v); }
    /**
     * The smallest integral value not below {@code v}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float ceil(float v) { return (float) java.lang.Math.ceil(v); }

    // Java promotes byte and short operands to int. Keep the quotient as an int so MIN / -1 gives
    // 128 or 32768 for wider destinations. ExprCompiler.compileMathCall narrows it only when
    // storing to a byte or short. This keeps the JDK 9 implementations consistent with JDK 22.
    /**
     * The quotient {@code x / y} rounded towards negative infinity, as {@code java.lang.Math.floorDiv}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   floorDiv(int x, int y)     { return java.lang.Math.floorDiv(x, y); }
    /**
     * The quotient {@code x / y} rounded towards negative infinity, as {@code java.lang.Math.floorDiv}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static long  floorDiv(long x, long y)   { return java.lang.Math.floorDiv(x, y); }
    /**
     * The quotient {@code x / y} rounded towards negative infinity, as {@code java.lang.Math.floorDiv}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   floorDiv(short x, short y) { return java.lang.Math.floorDiv(x, y); }
    /**
     * The quotient {@code x / y} rounded towards negative infinity, as {@code java.lang.Math.floorDiv}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   floorDiv(byte x, byte y)   { return java.lang.Math.floorDiv(x, y); }

    /**
     * The quotient {@code x / y} rounded towards positive infinity.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   ceilDiv(int x, int y)      { int q = x / y;  return ((x ^ y) >= 0 && q * y != x) ? q + 1 : q; }
    /**
     * The quotient {@code x / y} rounded towards positive infinity.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static long  ceilDiv(long x, long y)    { long q = x / y; return ((x ^ y) >= 0 && q * y != x) ? q + 1 : q; }
    /**
     * The quotient {@code x / y} rounded towards positive infinity.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   ceilDiv(short x, short y)  { int q = x / y; return ((x ^ y) >= 0 && q * y != x) ? q + 1 : q; }
    /**
     * The quotient {@code x / y} rounded towards positive infinity.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   ceilDiv(byte x, byte y)    { int q = x / y; return ((x ^ y) >= 0 && q * y != x) ? q + 1 : q; }

    // The modulus results always fit the lane (|r| < |y|, and MIN mod -1 is 0),
    // so these keep returning the lane type.
    /**
     * The remainder of {@link #floorDiv}: {@code x - floorDiv(x, y) * y}, with the sign of {@code y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   floorMod(int x, int y)     { return java.lang.Math.floorMod(x, y); }
    /**
     * The remainder of {@link #floorDiv}: {@code x - floorDiv(x, y) * y}, with the sign of {@code y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static long  floorMod(long x, long y)   { return java.lang.Math.floorMod(x, y); }
    /**
     * The remainder of {@link #floorDiv}: {@code x - floorDiv(x, y) * y}, with the sign of {@code y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static short floorMod(short x, short y) { return (short) java.lang.Math.floorMod(x, y); }
    /**
     * The remainder of {@link #floorDiv}: {@code x - floorDiv(x, y) * y}, with the sign of {@code y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static byte  floorMod(byte x, byte y)   { return (byte) java.lang.Math.floorMod(x, y); }

    // x % y is the answer unless x / y is positive and not whole: ceilDiv is then one more than the
    // truncated quotient.
    /**
     * The remainder of {@link #ceilDiv}: {@code x - ceilDiv(x, y) * y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static int   ceilMod(int x, int y)      { int r = x % y;  return ((x ^ y) >= 0 && r != 0) ? r - y : r; }
    /**
     * The remainder of {@link #ceilDiv}: {@code x - ceilDiv(x, y) * y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static long  ceilMod(long x, long y)    { long r = x % y; return ((x ^ y) >= 0 && r != 0) ? r - y : r; }
    /**
     * The remainder of {@link #ceilDiv}: {@code x - ceilDiv(x, y) * y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static short ceilMod(short x, short y)  { int r = x % y; return (short) (((x ^ y) >= 0 && r != 0) ? r - y : r); }
    /**
     * The remainder of {@link #ceilDiv}: {@code x - ceilDiv(x, y) * y}.
     * <p>
     * Valid input: {@code y} must be non-zero.
     */
    public static byte  ceilMod(byte x, byte y)    { int r = x % y; return (byte) (((x ^ y) >= 0 && r != 0) ? r - y : r); }

    /**
     * The number of one bits of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   bitCount(int x)    { return Integer.bitCount(x); }
    /**
     * The number of one bits of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  bitCount(long x)   { return Long.bitCount(x); }
    /**
     * The number of one bits of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short bitCount(short x)  { return (short) Integer.bitCount(x & 0xFFFF); }
    /**
     * The number of one bits of {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  bitCount(byte x)   { return (byte) Integer.bitCount(x & 0xFF); }

    /**
     * Count the leading zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   numberOfLeadingZeros(int x)    { return Integer.numberOfLeadingZeros(x); }
    /**
     * Count the leading zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  numberOfLeadingZeros(long x)   { return Long.numberOfLeadingZeros(x); }
    /**
     * Count the leading zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short numberOfLeadingZeros(short x)  { return (short) (Integer.numberOfLeadingZeros(x & 0xFFFF) - 16); }
    /**
     * Count the leading zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  numberOfLeadingZeros(byte x)   { return (byte) (Integer.numberOfLeadingZeros(x & 0xFF) - 24); }

    /**
     * Count the trailing zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   numberOfTrailingZeros(int x)   { return Integer.numberOfTrailingZeros(x); }
    /**
     * Count the trailing zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  numberOfTrailingZeros(long x)  { return Long.numberOfTrailingZeros(x); }
    /**
     * Count the trailing zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short numberOfTrailingZeros(short x) { return (short) Integer.numberOfTrailingZeros(x | 0x10000); }
    /**
     * Count the trailing zero bits in {@code x}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  numberOfTrailingZeros(byte x)  { return (byte) Integer.numberOfTrailingZeros(x | 0x100); }

    /**
     * {@code x} with its bits in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   reverseBits(int x)   { return Integer.reverse(x); }
    /**
     * {@code x} with its bits in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  reverseBits(long x)  { return Long.reverse(x); }
    /**
     * {@code x} with its bits in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short reverseBits(short x) { return (short) (Integer.reverse(x) >>> 16); }
    /**
     * {@code x} with its bits in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  reverseBits(byte x)  { return (byte) (Integer.reverse(x) >>> 24); }

    /**
     * {@code x} with its bytes in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   reverseBytes(int x)   { return Integer.reverseBytes(x); }
    /**
     * {@code x} with its bytes in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  reverseBytes(long x)  { return Long.reverseBytes(x); }
    /**
     * {@code x} with its bytes in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short reverseBytes(short x) { return Short.reverseBytes(x); }
    /**
     * {@code x} with its bytes in reverse order.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  reverseBytes(byte x)  { return x; }  // identity for 8-bit lanes

    /**
     * {@code x} rotated left by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   rotateLeft(int x, int distance)     { return Integer.rotateLeft(x, distance); }
    /**
     * {@code x} rotated left by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  rotateLeft(long x, long distance)   { return Long.rotateLeft(x, (int) distance); }
    /**
     * {@code x} rotated left by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short rotateLeft(short x, short distance) { int v = x & 0xFFFF, d = distance & 15; return (short) (v << d | v >>> (16 - d)); }
    /**
     * {@code x} rotated left by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  rotateLeft(byte x, byte distance)   { int v = x & 0xFF, d = distance & 7; return (byte) (v << d | v >>> (8 - d)); }

    /**
     * {@code x} rotated right by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int   rotateRight(int x, int distance)     { return Integer.rotateRight(x, distance); }
    /**
     * {@code x} rotated right by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long  rotateRight(long x, long distance)   { return Long.rotateRight(x, (int) distance); }
    /**
     * {@code x} rotated right by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short rotateRight(short x, short distance) { int v = x & 0xFFFF, d = distance & 15; return (short) (v >>> d | v << (16 - d)); }
    /**
     * {@code x} rotated right by {@code distance} bits.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte  rotateRight(byte x, byte distance)   { int v = x & 0xFF, d = distance & 7; return (byte) (v >>> d | v << (8 - d)); }

    /**
     * The integral value closest to {@code v}, ties to even.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double rint(double v) { return java.lang.Math.rint(v); }
    /**
     * The integral value closest to {@code v}, ties to even.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float rint(float v) { return (float) java.lang.Math.rint(v); }
    /**
     * {@code v} rounded to the closest integer, ties towards positive infinity, as {@code
     * java.lang.Math.round}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static long round(double v) { return java.lang.Math.round(v); }
    /**
     * {@code v} rounded to the closest integer, ties towards positive infinity, as {@code
     * java.lang.Math.round}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int round(float v) { return java.lang.Math.round(v); }

    /**
     * {@code v} rounded to the closest integer, ties to even.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfEven(float v) { return (int) java.lang.Math.rint(v); }
    /**
     * {@code v} rounded to the closest integer, ties to even.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfEven(double v) { return (int) java.lang.Math.rint(v); }

    // The cast drops the fraction of v + 1/2, so ties go away from zero. The number before 1/2 is
    // added instead, because a sum below the next integer must not be rounded up to it, as
    // 0.49999999999999994 + 0.5 is. A tie still reaches the integer: the sum is next to it or, for
    // 0.5, half way between it and the number before it, and is rounded to the integer.
    private static final float BELOW_HALF_F = 0.49999997f;
    private static final double BELOW_HALF = 0.49999999999999994;

    /**
     * {@code v} rounded to the closest integer, ties away from zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfUp(float v) { return (int) (v + java.lang.Math.copySign(BELOW_HALF_F, v)); }
    /**
     * {@code v} rounded to the closest integer, ties away from zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfUp(double v) { return (int) (v + java.lang.Math.copySign(BELOW_HALF, v)); }
    /**
     * {@code v} rounded to the closest integer, ties towards zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfDown(float v) {
        // The factor takes a tie closer to zero. A float beyond a tie is too far away to reach it.
        return (int) java.lang.Math.rint(v * 0.9999999999999999);
    }
    /**
     * {@code v} rounded to the closest integer, ties towards zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundHalfDown(double v) {
        // The sums are exact for |v| from 1/4 to 2^52. Below that both forms give 0, above it an
        // end of int's range.
        return v > 0 ? (int) java.lang.Math.ceil(v - 0.5) : (int) java.lang.Math.floor(v + 0.5);
    }

    /**
     * {@code v} rounded to the closest long, ties to even.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static long roundLongHalfEven(double v) { return (long) java.lang.Math.rint(v); }
    /**
     * {@code v} rounded to the closest long, ties away from zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static long roundLongHalfUp(double v) { return (long) (v + java.lang.Math.copySign(BELOW_HALF, v)); }
    /**
     * {@code v} rounded to the closest long, ties towards zero.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static long roundLongHalfDown(double v) {
        // The difference is exact. At a tie the cast drops the half of v itself.
        double r = java.lang.Math.rint(v);
        return (long) (java.lang.Math.abs(v - r) == 0.5 ? v : r);
    }

    /**
     * {@code v} rounded to an integer by {@code mode}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundUsing(float v, RoundingMode mode) {
        switch (mode) {
            case TRUNCATE: return (int) v;
            case FLOOR:    return (int) java.lang.Math.floor(v);
            case CEILING:  return (int) java.lang.Math.ceil(v);
            case HALF_TOWARD_POSITIVE_INFINITY: return java.lang.Math.round(v);
            case HALF_AWAY_FROM_ZERO: return roundHalfUp(v);
            case HALF_EVEN: return (int) java.lang.Math.rint(v);
            default: throw new UnsupportedOperationException();
        }
    }
    /**
     * {@code v} rounded to an integer by {@code mode}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static int roundUsing(double v, RoundingMode mode) {
        switch (mode) {
            case TRUNCATE: return (int) v;
            case FLOOR:    return (int) java.lang.Math.floor(v);
            case CEILING:  return (int) java.lang.Math.ceil(v);
            case HALF_TOWARD_POSITIVE_INFINITY: {
                // Clamp before narrowing, as the other rounding modes do. Casting the long
                // directly would turn 3e9 into -1294967296. NaN still maps to zero.
                long r = java.lang.Math.round(v);
                return r >= Integer.MAX_VALUE ? Integer.MAX_VALUE : r <= Integer.MIN_VALUE ? Integer.MIN_VALUE : (int) r;
            }
            case HALF_AWAY_FROM_ZERO: return roundHalfUp(v);
            case HALF_EVEN: return (int) java.lang.Math.rint(v);
            default: throw new UnsupportedOperationException();
        }
    }
    /**
     * {@code v} rounded to a long by {@code mode}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static long roundLongUsing(double v, RoundingMode mode) {
        switch (mode) {
            case TRUNCATE: return (long) v;
            case FLOOR:    return (long) java.lang.Math.floor(v);
            case CEILING:  return (long) java.lang.Math.ceil(v);
            case HALF_TOWARD_POSITIVE_INFINITY: return java.lang.Math.round(v);
            case HALF_AWAY_FROM_ZERO: return roundLongHalfUp(v);
            case HALF_EVEN: return (long) java.lang.Math.rint(v);
            default: throw new UnsupportedOperationException();
        }
    }

    /**
     * The sign of {@code v}: {@code -1}, {@code 0} or {@code 1}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static double signum(double v) { return java.lang.Math.signum(v); }
    /**
     * The sign of {@code v}: {@code -1}, {@code 0} or {@code 1}.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static float signum(float v) { return java.lang.Math.signum(v); }
    /**
     * The sign of {@code v}: {@code -1}, {@code 0} or {@code 1}.
     * <p>
     * Valid input: any value.
     */
    public static int signum(int v) { return (v >> 31) | (-v >>> 31); }
    /**
     * The sign of {@code v}: {@code -1}, {@code 0} or {@code 1}.
     * <p>
     * Valid input: any value.
     */
    public static int signum(long v) { return (int) ((v >> 63) | (-v >>> 63)); }

    /**
     * Whether the argument is neither NaN nor infinite.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static boolean isFinite(double d) { return java.lang.Math.abs(d) <= Double.MAX_VALUE; }
    /**
     * Whether the argument is neither NaN nor infinite.
     * <p>
     * Valid input: any value, including NaN and infinities.
     */
    public static boolean isFinite(float f) { return java.lang.Math.abs(f) <= Float.MAX_VALUE; }

    /**
     * {@code angles} converted from degrees to radians.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float toRadians(float angles) { return (float) java.lang.Math.toRadians(angles); }
    /**
     * {@code angles} converted from degrees to radians.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double toRadians(double angles) { return java.lang.Math.toRadians(angles); }
    /**
     * {@code angles} converted from radians to degrees.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float toDegrees(float angles) { return (float) java.lang.Math.toDegrees(angles); }
    /**
     * {@code angles} converted from radians to degrees.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double toDegrees(double angles) { return java.lang.Math.toDegrees(angles); }

    /**
     * A pseudo-random value in {@code [0, 1)}, as {@code java.lang.Math.random}.
     * <p>
     * Valid input: no input required.
     */
    public static double random() { return java.lang.Math.random(); }

    /**
     * Interpolate from {@code a} to {@code b} using {@code a + (b - a) * t}. This is monotonic in
     * {@code t} and exact at zero. At one, rounding {@code b - a} can change the result when
     * {@code |a|} is much larger than {@code |b|}. For example, {@code lerp(1e8f, 1f, 1f)}
     * returns zero. The alternative {@code a * (1 - t) + b * t} preserves both endpoints but can
     * lose monotonicity.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param a the value at {@code t = 0}
     * @param b the value at {@code t = 1}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the interpolated value
     */
    public static float lerp(float a, float b, float t) { return a + (b - a) * t; }

    /**
     * Linearly interpolate from {@code a} to {@code b}; see {@link #lerp(float, float, float)}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param a the value at {@code t = 0}
     * @param b the value at {@code t = 1}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the interpolated value
     */
    public static double lerp(double a, double b, double t) { return a + (b - a) * t; }

    /**
     * Bilinear interpolation of the four corner values {@code q00..q11} at {@code (tx, ty)}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float biLerp(float q00, float q10, float q01, float q11, float tx, float ty) {
        float x1 = q00 + (q10 - q00) * tx;
        float x2 = q01 + (q11 - q01) * tx;
        return x1 + (x2 - x1) * ty;
    }
    /**
     * Bilinear interpolation of the four corner values {@code q00..q11} at {@code (tx, ty)}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double biLerp(double q00, double q10, double q01, double q11, double tx, double ty) {
        double x1 = q00 + (q10 - q00) * tx;
        double x2 = q01 + (q11 - q01) * tx;
        return x1 + (x2 - x1) * ty;
    }

    /**
     * Trilinear interpolation of the eight corner values {@code q000..q111} at {@code (tx, ty,
     * tz)}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float triLerp(float q000, float q100, float q010, float q110,
                                float q001, float q101, float q011, float q111,
                                float tx, float ty, float tz) {
        float x00 = q000 + (q100 - q000) * tx;
        float x10 = q010 + (q110 - q010) * tx;
        float x01 = q001 + (q101 - q001) * tx;
        float x11 = q011 + (q111 - q011) * tx;
        float y0 = x00 + (x10 - x00) * ty;
        float y1 = x01 + (x11 - x01) * ty;
        return y0 + (y1 - y0) * tz;
    }
    /**
     * Trilinear interpolation of the eight corner values {@code q000..q111} at {@code (tx, ty,
     * tz)}.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double triLerp(double q000, double q100, double q010, double q110,
                                 double q001, double q101, double q011, double q111,
                                 double tx, double ty, double tz) {
        double x00 = q000 + (q100 - q000) * tx;
        double x10 = q010 + (q110 - q010) * tx;
        double x01 = q001 + (q101 - q001) * tx;
        double x11 = q011 + (q111 - q011) * tx;
        double y0 = x00 + (x10 - x00) * ty;
        double y1 = x01 + (x11 - x01) * ty;
        return y0 + (y1 - y0) * tz;
    }

    /**
     * Return {@code (v - a) / (b - a)}, the factor {@code t} for which {@code lerp(a, b, t)}
     * equals {@code v}.
     * <p>
     * Valid input: {@code a} and {@code b} must differ.
     */
    public static float inverseLerp(float a, float b, float v) { return (v - a) / (b - a); }
    /**
     * Return {@code (v - a) / (b - a)}, the factor {@code t} for which {@code lerp(a, b, t)}
     * equals {@code v}.
     * <p>
     * Valid input: {@code a} and {@code b} must differ.
     */
    public static double inverseLerp(double a, double b, double v) { return (v - a) / (b - a); }

    /**
     * Map {@code v} linearly from the range {@code [inMin, inMax]} to {@code [outMin, outMax]}.
     * <p>
     * Valid input: {@code inMin} and {@code inMax} must differ.
     */
    public static float mapLinear(float v, float inMin, float inMax, float outMin, float outMax) {
        // Measure from the nearer endpoint. Adding the whole span to outMin can
        // lose outMax entirely, even when mapping a range onto itself.
        float a = v - inMin, b = v - inMax;
        return java.lang.Math.abs(a) <= java.lang.Math.abs(b)
                ? outMin + a * (outMax - outMin) / (inMax - inMin)
                : outMax + b * (outMax - outMin) / (inMax - inMin);
    }
    /**
     * Map {@code v} linearly from the range {@code [inMin, inMax]} to {@code [outMin, outMax]}.
     * <p>
     * Valid input: {@code inMin} and {@code inMax} must differ.
     */
    public static double mapLinear(double v, double inMin, double inMax, double outMin, double outMax) {
        double a = v - inMin, b = v - inMax;
        return java.lang.Math.abs(a) <= java.lang.Math.abs(b)
                ? outMin + a * (outMax - outMin) / (inMax - inMin)
                : outMax + b * (outMax - outMin) / (inMax - inMin);
    }

    /**
     * Interpolate from 0 to 1 with GLSL's cubic {@code smoothstep}. For
     * {@code t = clamp((x - edge0) / (edge1 - edge0), 0, 1)}, return {@code t * t * (3 - 2 * t)}.
     * <p>
     * Result range: {@code [0, 1]}.
     * <p>
     * Valid input: {@code edge0} and {@code edge1} must differ.
     */
    public static float smoothstep(float edge0, float edge1, float x) {
        float u = (x - edge0) / (edge1 - edge0), t = u < 0f ? 0f : u > 1f ? 1f : u;
        return t * t * (3f - 2f * t);
    }
    /**
     * Interpolate from 0 to 1 with GLSL's cubic {@code smoothstep}. For
     * {@code t = clamp((x - edge0) / (edge1 - edge0), 0, 1)}, return {@code t * t * (3 - 2 * t)}.
     * <p>
     * Result range: {@code [0, 1]}.
     * <p>
     * Valid input: {@code edge0} and {@code edge1} must differ.
     */
    public static double smoothstep(double edge0, double edge1, double x) {
        double u = (x - edge0) / (edge1 - edge0), t = u < 0.0 ? 0.0 : u > 1.0 ? 1.0 : u;
        return t * t * (3.0 - 2.0 * t);
    }

    /**
     * Interpolate from 0 to 1 with Ken Perlin's quintic smootherstep. For
     * {@code t = clamp((x - edge0) / (edge1 - edge0), 0, 1)}, return
     * {@code t * t * t * (t * (6 * t - 15) + 10)}.
     * <p>
     * Result range: {@code [0, 1]}.
     * <p>
     * Valid input: {@code edge0} and {@code edge1} must differ.
     */
    public static float smootherstep(float edge0, float edge1, float x) {
        float u = (x - edge0) / (edge1 - edge0);
        if (u <= 0f) return 0f;
        if (u >= 1f) return 1f;
        // S(1-t) = 1-S(t). Evaluating the quintic near 1 can overshoot 1.
        float t = u > 0.5f ? 1f - u : u;
        float s = t * t * t * (t * (t * 6f - 15f) + 10f);
        return u > 0.5f ? 1f - s : s;
    }
    /**
     * Interpolate from 0 to 1 with Ken Perlin's quintic smootherstep. For
     * {@code t = clamp((x - edge0) / (edge1 - edge0), 0, 1)}, return
     * {@code t * t * t * (t * (6 * t - 15) + 10)}.
     * <p>
     * Result range: {@code [0, 1]}.
     * <p>
     * Valid input: {@code edge0} and {@code edge1} must differ.
     */
    public static double smootherstep(double edge0, double edge1, double x) {
        double u = (x - edge0) / (edge1 - edge0);
        if (u <= 0.0) return 0.0;
        if (u >= 1.0) return 1.0;
        double t = u > 0.5 ? 1.0 - u : u;
        double s = t * t * t * (t * (t * 6.0 - 15.0) + 10.0);
        return u > 0.5 ? 1.0 - s : s;
    }

    /**
     * {@code deg} converted from degrees to radians.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float degToRad(float deg) { return deg * (PI_f / 180f); }
    /**
     * {@code deg} converted from degrees to radians.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double degToRad(double deg) { return deg * (PI / 180.0); }
    /**
     * {@code rad} converted from radians to degrees.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static float radToDeg(float rad) { return rad * (180f / PI_f); }
    /**
     * {@code rad} converted from radians to degrees.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static double radToDeg(double rad) { return rad * (180.0 / PI); }

    /**
     * Wrap {@code t} into {@code [0, length)} for positive {@code length}. The floored remainder
     * rounds at most once. For a small negative input it can round up to {@code length}, which
     * wraps to zero. NaN propagates.
     * <p>
     * With FMA, compute {@code t - floor(t / length) * length} in one rounding. Correct the
     * result if the quotient rounded up to an integer. When the quotient exceeds the
     * significand's precision or FMA is off, use Java's exact {@code %} to avoid losing the
     * remainder.
     * <p>
     * Valid input: {@code length} must be positive.
     */
    public static float repeat(float t, float length) {
        float q = (float) java.lang.Math.floor(t / length);
        if (Cfg.USE_FMA && java.lang.Math.abs(q) < 0x1p24f && length <= Float.MAX_VALUE) {
            float r = java.lang.Math.fma(-length, q, t);
            if (r < 0f) r = java.lang.Math.fma(-length, q - 1.0f, t);
            return r >= length ? 0f : r;
        }
        float r = t % length;
        if (r < 0f) r += length;
        return r >= length ? 0f : r;
    }
    /**
     * {@code t} wrapped into {@code [0, length)}; see {@link #repeat(float, float)}.
     * <p>
     * Valid input: {@code length} must be positive.
     */
    public static double repeat(double t, double length) {
        double q = java.lang.Math.floor(t / length);
        if (Cfg.USE_FMA && java.lang.Math.abs(q) < 0x1p53 && length <= Double.MAX_VALUE) {
            double r = java.lang.Math.fma(-length, q, t);
            if (r < 0.0) r = java.lang.Math.fma(-length, q - 1.0, t);
            return r >= length ? 0.0 : r;
        }
        double r = t % length;
        if (r < 0.0) r += length;
        return r >= length ? 0.0 : r;
    }
    /**
     * Alternate between zero and {@code length} with period {@code 2 * length}. This folds
     * {@link #repeat(float, float) repeat(t, 2 * length)} at {@code length}.
     * <p>
     * Valid input: {@code length} must be positive.
     */
    public static float pingpong(float t, float length) {
        // The wave is even. Reduce a positive time so that a small negative
        // time cannot round to a full period, and keep the rising half intact.
        float period = 2f * length, r = repeat(java.lang.Math.abs(t), period);
        return r <= length ? r : period - r;
    }
    /**
     * {@code t} bounced back and forth between 0 and {@code length}; see {@link #pingpong(float,
     * float)}.
     * <p>
     * Valid input: {@code length} must be positive.
     */
    public static double pingpong(double t, double length) {
        double period = 2.0 * length, r = repeat(java.lang.Math.abs(t), period);
        return r <= length ? r : period - r;
    }
}
