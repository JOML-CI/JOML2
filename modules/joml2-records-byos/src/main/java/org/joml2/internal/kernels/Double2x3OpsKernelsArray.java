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
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        dest[destOffset] = _t8 * _sp0;
        dest[destOffset + 1] = -(_t11 * _sp0);
        dest[destOffset + 2] = -(_t10 * _sp1);
        dest[destOffset + 3] = _t9 * _sp1;
        dest[destOffset + 4] = (_t10 * _t13 + _t16 - (_t12 * _t8 + _t16)) * _t18_inv;
        dest[destOffset + 5] = (_t12 * _t11 + _t17 - (_t9 * _t13 + _t17)) * _t18_inv;
        return dest;
    }

    public static double[] invertProduct_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _other02 = other[otherOffset + 4];
        double _other12 = other[otherOffset + 5];
        double _t0 = unitScale(_other00, _other01, _other00);
        double _t1 = unitScale(_other10, _other11, _other10);
        double _t2 = unitScale(_self10, _self11, _self10);
        double _t3 = unitScale(_self00, _self01, _self00);
        double _t16 = _other01 * _t0;
        double _t17 = _other00 * _t0;
        double _t18 = _other10 * _t1;
        double _t19 = _other11 * _t1;
        double _t20 = _self10 * _t2;
        double _t22 = _self01 * _t3;
        double _t24 = _self12 * _t2;
        double _t25 = _self02 * _t3;
        double _t26 = _other02 * _t0;
        double _t27 = _other12 * _t1;
        return invertProduct_degenerate_s13d521b0_1_fma(dest, destOffset, _t0, _t1, _t2, _t3, _t16, _t17, _t18, _t19, _t20, _self00 * _t3, _t22, _self11 * _t2, _t24, _t25, _t26, _t27, -(_t25 * _t20), -(_t22 * _t24), -(_t16 * _t27), -(_t26 * _t18), detCold(_t17, _t16, _t18, _t19));
    }

    /** {@code invertProduct_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invertProduct_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self10 = src[srcOffset + 1];
        double _self01 = src[srcOffset + 2];
        double _self11 = src[srcOffset + 3];
        double _self02 = src[srcOffset + 4];
        double _self12 = src[srcOffset + 5];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _other02 = other[otherOffset + 4];
        double _other12 = other[otherOffset + 5];
        double _t0 = unitScale(_other00, _other01, _other00);
        double _t1 = unitScale(_other10, _other11, _other10);
        double _t2 = unitScale(_self10, _self11, _self10);
        double _t3 = unitScale(_self00, _self01, _self00);
        double _t16 = _other01 * _t0;
        double _t17 = _other00 * _t0;
        double _t18 = _other10 * _t1;
        double _t19 = _other11 * _t1;
        double _t20 = _self10 * _t2;
        double _t22 = _self01 * _t3;
        double _t24 = _self12 * _t2;
        double _t25 = _self02 * _t3;
        double _t26 = _other02 * _t0;
        double _t27 = _other12 * _t1;
        return invertProduct_degenerate_s13d521b0_1_mulAdd(dest, destOffset, _t0, _t1, _t2, _t3, _t16, _t17, _t18, _t19, _t20, _self00 * _t3, _t22, _self11 * _t2, _t24, _t25, _t26, _t27, -(_t25 * _t20), -(_t22 * _t24), -(_t16 * _t27), -(_t26 * _t18), detCold(_t17, _t16, _t18, _t19));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_fma(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t40, double _t41, double _t42, double _t43, double _t44) {
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        double _t60 = _t19 * _t0 / _t44;
        double _t61 = _t23 * _t3 / _t45;
        double _t62 = _t21 * _t2 / _t45;
        double _t65 = _t17 * _t1 / _t44;
        double _t66 = -(_t16 * _t1 * _t44_inv);
        double _t67 = -(_t20 * _t3 * _t45_inv);
        double _t68 = -(_t22 * _t2 * _t45_inv);
        double _t69 = -(_t18 * _t0 * _t44_inv);
        double _t72 = _t60 * _t61;
        double _t74 = _t68 * _t60;
        double _t75 = _t67 * _t65;
        dest[destOffset] = java.lang.Math.fma(_t66, _t67, _t72) + java.lang.Math.fma(_t60, _t61, -_t72);
        dest[destOffset + 1] = java.lang.Math.fma(_t69, _t61, _t75) + java.lang.Math.fma(_t67, _t65, -_t75);
        dest[destOffset + 2] = java.lang.Math.fma(_t66, _t62, _t74) + java.lang.Math.fma(_t68, _t60, -_t74);
        return invertProduct_degenerate_s13d521b0_2_fma(dest, destOffset, _t16, _t17, _t18, _t19, _t26, _t27, _t42, _t43, _t44_inv, _t60, _t62, _t65, _t66, _t68, _t69, _t65 * _t62, -((java.lang.Math.fma(_t21, _t24, _t40) - java.lang.Math.fma(_t25, _t20, _t40)) * _t45_inv), -((java.lang.Math.fma(_t25, _t23, _t41) - java.lang.Math.fma(_t22, _t24, _t41)) * _t45_inv));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_mulAdd(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t40, double _t41, double _t42, double _t43, double _t44) {
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        double _t60 = _t19 * _t0 / _t44;
        double _t61 = _t23 * _t3 / _t45;
        double _t62 = _t21 * _t2 / _t45;
        double _t65 = _t17 * _t1 / _t44;
        double _t66 = -(_t16 * _t1 * _t44_inv);
        double _t67 = -(_t20 * _t3 * _t45_inv);
        double _t68 = -(_t22 * _t2 * _t45_inv);
        double _t69 = -(_t18 * _t0 * _t44_inv);
        double _t72 = _t60 * _t61;
        double _t74 = _t68 * _t60;
        double _t75 = _t67 * _t65;
        dest[destOffset] = _t66 * _t67 + _t72 + (_t60 * _t61 - _t72);
        dest[destOffset + 1] = _t69 * _t61 + _t75 + (_t67 * _t65 - _t75);
        dest[destOffset + 2] = _t66 * _t62 + _t74 + (_t68 * _t60 - _t74);
        return invertProduct_degenerate_s13d521b0_2_mulAdd(dest, destOffset, _t16, _t17, _t18, _t19, _t26, _t27, _t42, _t43, _t44_inv, _t60, _t62, _t65, _t66, _t68, _t69, _t65 * _t62, -((_t21 * _t24 + _t40 - (_t25 * _t20 + _t40)) * _t45_inv), -((_t25 * _t23 + _t41 - (_t22 * _t24 + _t41)) * _t45_inv));
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_fma(double[] dest, int destOffset, double _t16, double _t17, double _t18, double _t19, double _t26, double _t27, double _t42, double _t43, double _t44_inv, double _t60, double _t62, double _t65, double _t66, double _t68, double _t69, double _t73, double _t80, double _t81) {
        dest[destOffset + 3] = java.lang.Math.fma(_t69, _t68, _t73) + java.lang.Math.fma(_t65, _t62, -_t73);
        dest[destOffset + 4] = java.lang.Math.fma(_t80, _t66, java.lang.Math.fma(_t81, _t60, -((java.lang.Math.fma(_t26, _t19, _t42) - java.lang.Math.fma(_t16, _t27, _t42)) * _t44_inv)));
        dest[destOffset + 5] = java.lang.Math.fma(_t80, _t65, java.lang.Math.fma(_t81, _t69, -((java.lang.Math.fma(_t17, _t27, _t43) - java.lang.Math.fma(_t26, _t18, _t43)) * _t44_inv)));
        return dest;
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_mulAdd(double[] dest, int destOffset, double _t16, double _t17, double _t18, double _t19, double _t26, double _t27, double _t42, double _t43, double _t44_inv, double _t60, double _t62, double _t65, double _t66, double _t68, double _t69, double _t73, double _t80, double _t81) {
        dest[destOffset + 3] = _t69 * _t68 + _t73 + (_t65 * _t62 - _t73);
        dest[destOffset + 4] = _t80 * _t66 + (_t81 * _t60 - (_t26 * _t19 + _t42 - (_t16 * _t27 + _t42)) * _t44_inv);
        dest[destOffset + 5] = _t80 * _t65 + (_t81 * _t69 - (_t17 * _t27 + _t43 - (_t26 * _t18 + _t43)) * _t44_inv);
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
        return (a - (sum - t)) + (b - t);
    }

    /** Dekker split for the product residual, including where FMA is disabled. */
    private static double detCold_productError(double a, double b, double p) {
        double u = 134217729.0 * a, v = 134217729.0 * b;
        double ah = u - (u - a), bh = v - (v - b), al = a - ah, bl = b - bh;
        return (((ah * bh - p) + al * bh) + ah * bl) + al * bl;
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
