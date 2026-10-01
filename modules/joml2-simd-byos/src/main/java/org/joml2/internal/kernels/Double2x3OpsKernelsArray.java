// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double2x3Ops} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double2x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double2x3OpsKernelsArray {
    private Double2x3OpsKernelsArray() {}

    public static double[] invert_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invert_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        double _t0 = unitScale(_self10, _self11, _self10);
        double _t1 = unitScale(_self00, _self01, _self00);
        double _t8 = _self11 * _t0;
        double _t9 = _self00 * _t1;
        double _t10 = _self01 * _t1;
        double _t11 = _self10 * _t0;
        double _t12 = _self02 * _t1;
        double _t13 = _self12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        dest[destOffset] = _t8 * _sp0;
        dest[destOffset + 1] = -(_t11 * _sp0);
        dest[destOffset + 2] = -(_t10 * _sp1);
        dest[destOffset + 3] = _t9 * _sp1;
        dest[destOffset + 4] = (java.lang.Math.fma(_t10, _t13, _t16) - java.lang.Math.fma(_t12, _t8, _t16)) * _t18_inv;
        dest[destOffset + 5] = (java.lang.Math.fma(_t12, _t11, _t17) - java.lang.Math.fma(_t9, _t13, _t17)) * _t18_inv;
        return dest;
    }

    /** {@code invert_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invert_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        double _t0 = unitScale(_self10, _self11, _self10);
        double _t1 = unitScale(_self00, _self01, _self00);
        double _t8 = _self11 * _t0;
        double _t9 = _self00 * _t1;
        double _t10 = _self01 * _t1;
        double _t11 = _self10 * _t0;
        double _t12 = _self02 * _t1;
        double _t13 = _self12 * _t0;
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        dest[destOffset] = _t8 * _sp0;
        dest[destOffset + 1] = -(_t11 * _sp0);
        dest[destOffset + 2] = -(_t10 * _sp1);
        dest[destOffset + 3] = _t9 * _sp1;
        dest[destOffset + 4] = (_t10 * _t13 - _t12 * _t8) * _t18_inv;
        dest[destOffset + 5] = (_t12 * _t11 - _t9 * _t13) * _t18_inv;
        return dest;
    }

    public static double[] invertProduct_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _t0 = unitScale(_other00, _other01, _other00);
        double _t1 = unitScale(_other10, _other11, _other10);
        double _t2 = unitScale(_self10, _self11, _self10);
        double _t3 = unitScale(_self00, _self01, _self00);
        double _t12 = _other01 * _t0;
        double _t13 = _other00 * _t0;
        double _t14 = _other10 * _t1;
        double _t15 = _other11 * _t1;
        double _t16 = _self10 * _t2;
        double _t17 = _self00 * _t3;
        double _t18 = _self01 * _t3;
        double _t19 = _self11 * _t2;
        double _t28 = detCold(_t13, _t12, _t14, _t15);
        double _t28_inv = 1.0 / _t28;
        double _t29 = detCold(_t17, _t18, _t16, _t19);
        return invertProduct_degenerate_s13d521b0_1_fma(dest, destOffset, src[srcOffset + 4], src[srcOffset + 5], other[otherOffset + 4], other[otherOffset + 5], _t0, _t2, _t3, _t14, _t16, _t18, _t28_inv, 1.0 / _t29, _t15 * _t0 / _t28, _t19 * _t3 / _t29, _t17 * _t2 / _t29, _t13 * _t1 / _t28, -(_t12 * _t1 * _t28_inv));
    }

    /** {@code invertProduct_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invertProduct_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _t0 = unitScale(_other00, _other01, _other00);
        double _t1 = unitScale(_other10, _other11, _other10);
        double _t2 = unitScale(_self10, _self11, _self10);
        double _t3 = unitScale(_self00, _self01, _self00);
        double _t12 = _other01 * _t0;
        double _t13 = _other00 * _t0;
        double _t14 = _other10 * _t1;
        double _t15 = _other11 * _t1;
        double _t16 = _self10 * _t2;
        double _t17 = _self00 * _t3;
        double _t18 = _self01 * _t3;
        double _t19 = _self11 * _t2;
        double _t28 = detCold(_t13, _t12, _t14, _t15);
        double _t28_inv = 1.0 / _t28;
        double _t29 = detCold(_t17, _t18, _t16, _t19);
        return invertProduct_degenerate_s13d521b0_1_mulAdd(dest, destOffset, src[srcOffset + 4], src[srcOffset + 5], other[otherOffset + 4], other[otherOffset + 5], _t0, _t2, _t3, _t14, _t16, _t18, _t28_inv, 1.0 / _t29, _t15 * _t0 / _t28, _t19 * _t3 / _t29, _t17 * _t2 / _t29, _t13 * _t1 / _t28, -(_t12 * _t1 * _t28_inv));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_fma(double[] dest, int destOffset, double _self02, double _self12, double _other02, double _other12, double _t0, double _t2, double _t3, double _t14, double _t16, double _t18, double _t28_inv, double _t29_inv, double _t40, double _t41, double _t42, double _t45, double _t46) {
        double _t47 = -(_t16 * _t3 * _t29_inv);
        double _t48 = -(_t18 * _t2 * _t29_inv);
        double _t49 = -(_t14 * _t0 * _t28_inv);
        double _t52 = _t40 * _t41;
        double _t53 = _t45 * _t42;
        double _t54 = _t48 * _t40;
        double _t55 = _t47 * _t45;
        double _t60 = -java.lang.Math.fma(_self02, _t41, java.lang.Math.fma(_self12, _t48, _other02));
        double _t61 = -java.lang.Math.fma(_self02, _t47, java.lang.Math.fma(_self12, _t42, _other12));
        double _t62 = _t61 * _t45;
        double _t63 = _t61 * _t46;
        dest[destOffset] = java.lang.Math.fma(_t46, _t47, _t52) + java.lang.Math.fma(_t40, _t41, -_t52);
        dest[destOffset + 1] = java.lang.Math.fma(_t49, _t41, _t55) + java.lang.Math.fma(_t47, _t45, -_t55);
        dest[destOffset + 2] = java.lang.Math.fma(_t46, _t42, _t54) + java.lang.Math.fma(_t48, _t40, -_t54);
        dest[destOffset + 3] = java.lang.Math.fma(_t49, _t48, _t53) + java.lang.Math.fma(_t45, _t42, -_t53);
        dest[destOffset + 4] = java.lang.Math.fma(_t60, _t40, _t63) + java.lang.Math.fma(_t61, _t46, -_t63);
        dest[destOffset + 5] = java.lang.Math.fma(_t60, _t49, _t62) + java.lang.Math.fma(_t61, _t45, -_t62);
        return dest;
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_mulAdd(double[] dest, int destOffset, double _self02, double _self12, double _other02, double _other12, double _t0, double _t2, double _t3, double _t14, double _t16, double _t18, double _t28_inv, double _t29_inv, double _t40, double _t41, double _t42, double _t45, double _t46) {
        double _t47 = -(_t16 * _t3 * _t29_inv);
        double _t48 = -(_t18 * _t2 * _t29_inv);
        double _t49 = -(_t14 * _t0 * _t28_inv);
        double _t60 = -(_self02 * _t41 + (_self12 * _t48 + _other02));
        double _t61 = -(_self02 * _t47 + (_self12 * _t42 + _other12));
        dest[destOffset] = _t46 * _t47 + _t40 * _t41;
        dest[destOffset + 1] = _t49 * _t41 + _t47 * _t45;
        dest[destOffset + 2] = _t46 * _t42 + _t48 * _t40;
        dest[destOffset + 3] = _t49 * _t48 + _t45 * _t42;
        dest[destOffset + 4] = _t60 * _t40 + _t61 * _t46;
        dest[destOffset + 5] = _t60 * _t49 + _t61 * _t45;
        return dest;
    }

    public static double[] set_scalar(double[] dest, int destOffset, double[] v, int vOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            double _ev1 = v[vOffset + _lo + 1];
            dest[destOffset + _lo] = v[vOffset + _lo];
            dest[destOffset + _lo + 1] = _ev1;
        }
        return dest;
    }

    public static double[] setMat2x2_scalar(double[] dest, int destOffset, double[] m, int mOffset) {
        double _m10 = m[mOffset + 1];
        double _m01 = m[mOffset + 2];
        double _m11 = m[mOffset + 3];
        dest[destOffset] = m[mOffset];
        dest[destOffset + 1] = _m10;
        dest[destOffset + 2] = _m01;
        dest[destOffset + 3] = _m11;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = 0.0;
        return dest;
    }

    public static double[] withTranslation_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double tX, double tY) {
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        dest[destOffset + 4] = tX;
        dest[destOffset + 5] = tY;
        return dest;
    }

    public static double[] withTranslation_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] t, int tOffset) {
        double _tx = t[tOffset];
        double _ty = t[tOffset + 1];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        dest[destOffset + 4] = _tx;
        dest[destOffset + 5] = _ty;
        return dest;
    }

    public static double[] to2x2_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        return dest;
    }

    public static double[] preTranslate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY) {
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        dest[destOffset + 4] = _self02 + vX;
        dest[destOffset + 5] = _self12 + vY;
        return dest;
    }

    public static double[] preTranslate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        dest[destOffset + 4] = _self02 + _vx;
        dest[destOffset + 5] = _self12 + _vy;
        return dest;
    }

    public static double[] translate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src[srcOffset];
            double _self10 = src[srcOffset + 1];
            double _self01 = src[srcOffset + 2];
            double _self11 = src[srcOffset + 3];
            double _self02 = src[srcOffset + 4];
            double _self12 = src[srcOffset + 5];
            dest[destOffset] = _self00;
            dest[destOffset + 1] = _self10;
            dest[destOffset + 2] = _self01;
            dest[destOffset + 3] = _self11;
            dest[destOffset + 4] = java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02));
            dest[destOffset + 5] = java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12));
            return dest;
        } else {
            double _self00 = src[srcOffset];
            double _self10 = src[srcOffset + 1];
            double _self01 = src[srcOffset + 2];
            double _self11 = src[srcOffset + 3];
            double _self02 = src[srcOffset + 4];
            double _self12 = src[srcOffset + 5];
            dest[destOffset] = _self00;
            dest[destOffset + 1] = _self10;
            dest[destOffset + 2] = _self01;
            dest[destOffset + 3] = _self11;
            dest[destOffset + 4] = _self00 * vX + (_self01 * vY + _self02);
            dest[destOffset + 5] = _self10 * vX + (_self11 * vY + _self12);
            return dest;
        }
    }

    public static double[] translate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v[vOffset];
            double _vy = v[vOffset + 1];
            double _self00 = src[srcOffset];
            double _self10 = src[srcOffset + 1];
            double _self01 = src[srcOffset + 2];
            double _self11 = src[srcOffset + 3];
            double _self02 = src[srcOffset + 4];
            double _self12 = src[srcOffset + 5];
            dest[destOffset] = _self00;
            dest[destOffset + 1] = _self10;
            dest[destOffset + 2] = _self01;
            dest[destOffset + 3] = _self11;
            dest[destOffset + 4] = java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02));
            dest[destOffset + 5] = java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12));
            return dest;
        } else {
            double _vx = v[vOffset];
            double _vy = v[vOffset + 1];
            double _self00 = src[srcOffset];
            double _self10 = src[srcOffset + 1];
            double _self01 = src[srcOffset + 2];
            double _self11 = src[srcOffset + 3];
            double _self02 = src[srcOffset + 4];
            double _self12 = src[srcOffset + 5];
            dest[destOffset] = _self00;
            dest[destOffset + 1] = _self10;
            dest[destOffset + 2] = _self01;
            dest[destOffset + 3] = _self11;
            dest[destOffset + 4] = _self00 * _vx + (_self01 * _vy + _self02);
            dest[destOffset + 5] = _self10 * _vx + (_self11 * _vy + _self12);
            return dest;
        }
    }

    /** Residual of a + b = sum + error (TwoSum). */
    private static double detCold_sumError(double a, double b, double sum) {
        double t = sum - a;
        return a - (sum - t) + (b - t);
    }

    /** Dekker split for the product residual, including where FMA is disabled. */
    private static double detCold_productError(double a, double b, double p) {
        double u = 134217729.0 * a, v = 134217729.0 * b;
        double ah = u - (u - a), bh = v - (v - b), al = a - ah, bl = b - bh;
        return ah * bh - p + al * bh + ah * bl + al * bl;
    }

    /** Correction for the rounded difference of two rounded products. */
    private static double detCold_low(double b, double c, double d, double e, double p, double q, double diff) {
        return detCold_sumError(p, -q, diff) + (detCold_productError(b, c, p) - detCold_productError(d, e, q));
    }

    /** Renormalize the minor before scaling. For almost equal rows the
     * product errors can be as large as the entire minor. */
    private static double detCold(double a, double b, double c, double d) {
        double p = a * d, q = b * c, diff = p - q;
        return diff + detCold_low(a, d, b, c, p, q, diff);
    }

    /**
     * The power of two that brings max(|a|, |b|, |c|) into [1, 2), from the largest exponent
     * field: multiplying by it is exact. Clamped to [2^-1022, 2^1022], so zero and subnormal
     * values scale up without overflow and the largest doubles land in [2, 4).
     */
    private static double unitScale(double a, double b, double c) {
        long e = java.lang.Math.max(java.lang.Math.max(Double.doubleToRawLongBits(a) & 0x7FF0000000000000L,
                Double.doubleToRawLongBits(b) & 0x7FF0000000000000L), Double.doubleToRawLongBits(c) & 0x7FF0000000000000L);
        return Double.longBitsToDouble(0x7FE0000000000000L
                - java.lang.Math.min(java.lang.Math.max(e, 0x0010000000000000L), 0x7FD0000000000000L));
    }
}
