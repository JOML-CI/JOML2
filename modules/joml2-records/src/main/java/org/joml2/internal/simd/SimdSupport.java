// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.simd;

import org.joml2.*;
import org.joml2.Math;

/**
 * The SIMD {@code *Ops} classes can read these flags even when {@code jdk.incubator.vector} is
 * absent. This class has no dependencies on the module. {@link #VECTOR_API} copies
 * {@link Joml#VECTOR_API}, which checks {@code JomlConfig}, {@code -Djoml.vectorApi} and finally
 * {@link VectorApiProbe}. The JIT can fold both flags into the calling code.
 */
public final class SimdSupport {
    private SimdSupport() {}
    /**
     * The scalar dispatchers and {@code *OpsSimd} kernels use the same snapshot of
     * {@link Math#useFma()}.
     */
    public static final boolean USE_FMA = Math.useFma();
    /** True when {@code jdk.incubator.vector} is available and enabled. */
    public static final boolean VECTOR_API = Joml.VECTOR_API;
    /**
     * Use the vector loop for bulk {@code lerp} when {@link #VECTOR_API} is enabled, except under
     * strict math with {@link #USE_FMA}. In that case {@code FmaSwitch.STRICT} selects a single
     * fused loop so the last few elements round the same way as the rest.
     */
    public static final boolean LERP_VECTORS = VECTOR_API && !(USE_FMA && Math.strictMath());
    /** True iff {@link #VECTOR_API} and the vector unit holds 256 bits (AVX2, AVX-512). */
    public static final boolean VECTOR_256 = VECTOR_API && VectorApiProbe.DOUBLE_LANES >= 4;
    /** True iff the double kernels compute on four-lane columns. That takes a vector unit that
     *  holds one ({@link #VECTOR_256}): on a 128-bit unit (NEON, SSE) the Vector API runs four-lane
     *  double vectors in its Java fallback, far slower than scalar code. And it is off under
     *  {@code joml.strictMath} ({@link Math#setStrictMath}): a column kernel and the scalar kernel
     *  a narrower unit takes add up their products in different orders, and strict math promises
     *  the same result on every machine - it takes the scalar kernels on all of them. A kernel
     *  that is the same lane-wise computation at another width asks {@link #VECTOR_256} instead. */
    public static final boolean DOUBLE_COLUMNS = VECTOR_256 && !Math.strictMath();
    /** True iff {@link #VECTOR_API} on an x86 CPU. Gates the kernels that assemble vectors from
     *  scalars lane by lane: a lane insert is one cheap instruction on x86, but slow on
     *  aarch64/NEON, where those kernels lose to scalar code. */
    public static final boolean X86 = VECTOR_API && isX86(System.getProperty("os.arch", ""));

    private static boolean isX86(String arch) {
        return arch.equals("amd64") || arch.equals("x86_64") || arch.equals("x86") || arch.matches("i[3-6]86");
    }
}
