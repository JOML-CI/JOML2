// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

public final class SaturatingMath {
    private SaturatingMath() {
    }

    /**
     * {@code a + b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int satAdd(int a, int b) {
        return (int) Math.min(Math.max((long) a + (long) b, Integer.MIN_VALUE), Integer.MAX_VALUE);
    }

    /**
     * {@code a - b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int satSub(int a, int b) {
        return (int) Math.min(Math.max((long) a - (long) b, Integer.MIN_VALUE), Integer.MAX_VALUE);
    }

    /**
     * {@code a * b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int satMul(int a, int b) {
        return (int) Math.min(Math.max((long) a * (long) b, Integer.MIN_VALUE), Integer.MAX_VALUE);
    }

    /**
     * {@code -a}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static int satNeg(int a) {
        return -Math.max(a, -Integer.MAX_VALUE);
    }

    /**
     * {@code a + b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long satAddL(long a, long b) {
        long r = a + b;
        if (((a ^ r) & (b ^ r)) >= 0) return r;
        // MAX_VALUE + 0 = MAX_VALUE for a>=0; MAX_VALUE + 1 wraps to MIN_VALUE for a<0.
        return Long.MAX_VALUE + (a >>> 63);
    }

    /**
     * {@code a - b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long satSubL(long a, long b) {
        long r = a - b;
        if (((a ^ b) & (a ^ r)) >= 0) return r;
        return Long.MAX_VALUE + (a >>> 63);
    }

    /**
     * {@code a * b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long satMulL(long a, long b) {
        long r = a * b;
        // The product fits if its upper 64 bits only repeat the sign of the lower ones.
        if (java.lang.Math.multiplyHigh(a, b) == r >> 63) return r;
        // A negative product gives MIN_VALUE = MAX_VALUE + 1, a positive one MAX_VALUE.
        return Long.MAX_VALUE + ((a ^ b) >>> 63);
    }

    /**
     * {@code -a}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static long satNegL(long a) {
        return -Math.max(a, -Long.MAX_VALUE);
    }

    /**
     * {@code a + b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte satAddB(byte a, byte b) { return clampB(a + b); }

    /**
     * {@code a - b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte satSubB(byte a, byte b) { return clampB(a - b); }

    /**
     * {@code a * b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte satMulB(byte a, byte b) { return clampB(a * b); }

    /**
     * {@code -a}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static byte satNegB(byte a) {
        return (byte) -Math.max(a, -Byte.MAX_VALUE);
    }

    /**
     * {@code a + b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short satAddS(short a, short b) { return clampS(a + b); }

    /**
     * {@code a - b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short satSubS(short a, short b) { return clampS(a - b); }

    /**
     * {@code a * b}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short satMulS(short a, short b) { return clampS(a * b); }

    /**
     * {@code -a}, clamped to the range of the result type.
     * <p>
     * Valid input: the package defaults apply.
     */
    public static short satNegS(short a) {
        return (short) -Math.max(a, -Short.MAX_VALUE);
    }

    private static byte clampB(int r) {
        return (byte) Math.min(Math.max(r, Byte.MIN_VALUE), Byte.MAX_VALUE);
    }

    private static short clampS(int r) {
        return (short) Math.min(Math.max(r, Short.MIN_VALUE), Short.MAX_VALUE);
    }
}
