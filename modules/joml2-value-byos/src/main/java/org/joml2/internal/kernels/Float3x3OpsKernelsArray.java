// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float3x3Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float3x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float3x3OpsKernelsArray {
    private Float3x3OpsKernelsArray() {}

    public static float determinant_degenerate(float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        return (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static float[] invert_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t2 = unitScale(_self20, _self21, _self22);
        float _t12 = _self11 * _t1;
        float _t13 = _self12 * _t1;
        float _t14 = _self21 * _t2;
        float _t15 = _self22 * _t2;
        float _t16 = _self00 * _t0;
        float _t17 = _self01 * _t0;
        float _t18 = _self02 * _t0;
        float _t19 = _self10 * _t1;
        float _t20 = _self20 * _t2;
        float _t21_inv = 1.0f / (float) detCold(_t16, _t17, _t18, _t19, _t12, _t13, _t20, _t14, _t15);
        float _sp0 = _t0 * _t21_inv;
        dest[destOffset] = _sp0 * (float) ((double) _t12 * _t15 - (double) _t13 * _t14 + 0.0);
        dest[destOffset + 1] = _sp0 * -(float) ((double) _t19 * _t15 - (double) _t13 * _t20 + 0.0);
        return invert_degenerate_sc8781f7c_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invert_degenerate_sc8781f7c_1(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _sp2, float _sp1, float _sp0) {
        dest[destOffset + 2] = _sp0 * (float) ((double) _t19 * _t14 - (double) _t12 * _t20 + 0.0);
        dest[destOffset + 3] = _sp1 * -(float) ((double) _t17 * _t15 - (double) _t18 * _t14 + 0.0);
        dest[destOffset + 4] = _sp1 * (float) ((double) _t16 * _t15 - (double) _t18 * _t20 + 0.0);
        dest[destOffset + 5] = _sp1 * -(float) ((double) _t16 * _t14 - (double) _t17 * _t20 + 0.0);
        dest[destOffset + 6] = _sp2 * (float) ((double) _t17 * _t13 - (double) _t18 * _t12 + 0.0);
        dest[destOffset + 7] = _sp2 * -(float) ((double) _t16 * _t13 - (double) _t18 * _t19 + 0.0);
        dest[destOffset + 8] = _sp2 * (float) ((double) _t16 * _t12 - (double) _t17 * _t19 + 0.0);
        return dest;
    }

    public static float[] invertProduct_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        float _t0 = unitScale(_other20, _other21, _other22);
        float _t1 = unitScale(_other00, _other01, _other02);
        float _t2 = unitScale(_other10, _other11, _other12);
        float _t4 = unitScale(_self10, _self11, _self12);
        return invertProduct_degenerate_sffcca8a5_1_fma(dest, destOffset, _self00, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0, _t1, _t2, unitScale(_self00, _self01, _self02), _t4, unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2, _other00 * _t1, _other10 * _t2, _other20 * _t0, _other21 * _t0, _other22 * _t0, _self10 * _t4);
    }

    /** {@code invertProduct_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invertProduct_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        float _t0 = unitScale(_other20, _other21, _other22);
        float _t1 = unitScale(_other00, _other01, _other02);
        float _t2 = unitScale(_other10, _other11, _other12);
        float _t4 = unitScale(_self10, _self11, _self12);
        return invertProduct_degenerate_sffcca8a5_1_mulAdd(dest, destOffset, _self00, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0, _t1, _t2, unitScale(_self00, _self01, _self02), _t4, unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2, _other00 * _t1, _other10 * _t2, _other20 * _t0, _other21 * _t0, _other22 * _t0, _self10 * _t4);
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_1_fma(float[] dest, int destOffset, float _self00, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t34 = _self11 * _t4;
        float _t35 = _self20 * _t5;
        float _t36 = _self21 * _t5;
        float _t37 = _self00 * _t3;
        float _t38 = _self01 * _t3;
        float _t39 = _self02 * _t3;
        float _t40 = _self12 * _t4;
        float _t41 = _self22 * _t5;
        float _t78 = (float) detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        float _t78_inv = 1.0f / _t78;
        float _t79 = (float) detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        float _t79_inv = 1.0f / _t79;
        return invertProduct_degenerate_sffcca8a5_2_fma(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * (float) ((double) _t24 * _t27 - (double) _t25 * _t26 + 0.0) / _t78, _t3 * (float) ((double) _t33 * _t36 - (double) _t34 * _t35 + 0.0) / _t79, _t1 * (float) ((double) _t26 * _t32 - (double) _t27 * _t31 + 0.0) / _t78, _t3 * (float) ((double) _t34 * _t41 - (double) _t40 * _t36 + 0.0) / _t79);
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_1_mulAdd(float[] dest, int destOffset, float _self00, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t34 = _self11 * _t4;
        float _t35 = _self20 * _t5;
        float _t36 = _self21 * _t5;
        float _t37 = _self00 * _t3;
        float _t38 = _self01 * _t3;
        float _t39 = _self02 * _t3;
        float _t40 = _self12 * _t4;
        float _t41 = _self22 * _t5;
        float _t78 = (float) detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        float _t78_inv = 1.0f / _t78;
        float _t79 = (float) detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        float _t79_inv = 1.0f / _t79;
        return invertProduct_degenerate_sffcca8a5_2_mulAdd(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * (float) ((double) _t24 * _t27 - (double) _t25 * _t26 + 0.0) / _t78, _t3 * (float) ((double) _t33 * _t36 - (double) _t34 * _t35 + 0.0) / _t79, _t1 * (float) ((double) _t26 * _t32 - (double) _t27 * _t31 + 0.0) / _t78, _t3 * (float) ((double) _t34 * _t41 - (double) _t40 * _t36 + 0.0) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_2_fma(float[] dest, int destOffset, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78, float _t78_inv, float _sp0, float _t79, float _t79_inv, float _sp1, float _t98, float _t99, float _t102, float _t103) {
        return invertProduct_degenerate_sffcca8a5_3_fma(dest, destOffset, _t0, _t1, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t78_inv, _sp0, _t98, _t99, _t102, _t103, _t4 * (float) ((double) _t37 * _t41 - (double) _t39 * _t35 + 0.0) / _t79, _t5 * (float) ((double) _t37 * _t34 - (double) _t38 * _t33 + 0.0) / _t79, _t5 * (float) ((double) _t38 * _t40 - (double) _t39 * _t34 + 0.0) / _t79, _t2 * (float) ((double) _t28 * _t32 - (double) _t25 * _t30 + 0.0) / _t78, _t0 * (float) ((double) _t28 * _t26 - (double) _t24 * _t29 + 0.0) / _t78, _t1 * (float) ((double) _t29 * _t31 - (double) _t26 * _t30 + 0.0) / _t78, -(_sp0 * (float) ((double) _t24 * _t32 - (double) _t25 * _t31 + 0.0)), -(_t3 * (float) ((double) _t33 * _t41 - (double) _t40 * _t35 + 0.0) * _t79_inv), -(_sp1 * (float) ((double) _t37 * _t36 - (double) _t38 * _t35 + 0.0)), -(_sp1 * (float) ((double) _t38 * _t41 - (double) _t39 * _t36 + 0.0)), -(_t5 * (float) ((double) _t37 * _t40 - (double) _t39 * _t33 + 0.0) * _t79_inv));
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_2_mulAdd(float[] dest, int destOffset, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78, float _t78_inv, float _sp0, float _t79, float _t79_inv, float _sp1, float _t98, float _t99, float _t102, float _t103) {
        return invertProduct_degenerate_sffcca8a5_3_mulAdd(dest, destOffset, _t0, _t1, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t78_inv, _sp0, _t98, _t99, _t102, _t103, _t4 * (float) ((double) _t37 * _t41 - (double) _t39 * _t35 + 0.0) / _t79, _t5 * (float) ((double) _t37 * _t34 - (double) _t38 * _t33 + 0.0) / _t79, _t5 * (float) ((double) _t38 * _t40 - (double) _t39 * _t34 + 0.0) / _t79, _t2 * (float) ((double) _t28 * _t32 - (double) _t25 * _t30 + 0.0) / _t78, _t0 * (float) ((double) _t28 * _t26 - (double) _t24 * _t29 + 0.0) / _t78, _t1 * (float) ((double) _t29 * _t31 - (double) _t26 * _t30 + 0.0) / _t78, -(_sp0 * (float) ((double) _t24 * _t32 - (double) _t25 * _t31 + 0.0)), -(_t3 * (float) ((double) _t33 * _t41 - (double) _t40 * _t35 + 0.0) * _t79_inv), -(_sp1 * (float) ((double) _t37 * _t36 - (double) _t38 * _t35 + 0.0)), -(_sp1 * (float) ((double) _t38 * _t41 - (double) _t39 * _t36 + 0.0)), -(_t5 * (float) ((double) _t37 * _t40 - (double) _t39 * _t33 + 0.0) * _t79_inv));
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_3_fma(float[] dest, int destOffset, float _t0, float _t1, float _t24, float _t25, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t78_inv, float _sp0, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115, float _t116, float _t117, float _t118, float _t119, float _t120) {
        float _t121 = -(_t0 * (float) ((double) _t28 * _t27 - (double) _t25 * _t29 + 0.0) * _t78_inv);
        float _t122 = -(_t1 * (float) ((double) _t29 * _t32 - (double) _t27 * _t30 + 0.0) * _t78_inv);
        float _t123 = -(_sp0 * (float) ((double) _t28 * _t31 - (double) _t24 * _t30 + 0.0));
        dest[destOffset] = java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103));
        dest[destOffset + 1] = java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112));
        dest[destOffset + 2] = java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103));
        dest[destOffset + 3] = java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102));
        dest[destOffset + 4] = java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105));
        dest[destOffset + 5] = java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115));
        dest[destOffset + 6] = java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109));
        dest[destOffset + 7] = java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112));
        dest[destOffset + 8] = java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109));
        return dest;
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_3_mulAdd(float[] dest, int destOffset, float _t0, float _t1, float _t24, float _t25, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t78_inv, float _sp0, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115, float _t116, float _t117, float _t118, float _t119, float _t120) {
        float _t121 = -(_t0 * (float) ((double) _t28 * _t27 - (double) _t25 * _t29 + 0.0) * _t78_inv);
        float _t122 = -(_t1 * (float) ((double) _t29 * _t32 - (double) _t27 * _t30 + 0.0) * _t78_inv);
        float _t123 = -(_sp0 * (float) ((double) _t28 * _t31 - (double) _t24 * _t30 + 0.0));
        dest[destOffset] = _t98 * _t99 + (_t116 * _t117 + _t102 * _t103);
        dest[destOffset + 1] = _t121 * _t99 + (_t122 * _t103 + _t117 * _t112);
        dest[destOffset + 2] = _t113 * _t99 + (_t123 * _t117 + _t115 * _t103);
        dest[destOffset + 3] = _t118 * _t98 + (_t116 * _t105 + _t119 * _t102);
        dest[destOffset + 4] = _t121 * _t118 + (_t122 * _t119 + _t112 * _t105);
        dest[destOffset + 5] = _t118 * _t113 + (_t123 * _t105 + _t119 * _t115);
        dest[destOffset + 6] = _t98 * _t107 + (_t116 * _t120 + _t102 * _t109);
        dest[destOffset + 7] = _t121 * _t107 + (_t122 * _t109 + _t120 * _t112);
        dest[destOffset + 8] = _t113 * _t107 + (_t123 * _t120 + _t115 * _t109);
        return dest;
    }

    public static float[] normal_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t2 = unitScale(_self20, _self21, _self22);
        float _t12 = _self11 * _t1;
        float _t13 = _self12 * _t1;
        float _t14 = _self21 * _t2;
        float _t15 = _self22 * _t2;
        float _t16 = _self00 * _t0;
        float _t17 = _self01 * _t0;
        float _t18 = _self02 * _t0;
        float _t19 = _self10 * _t1;
        float _t20 = _self20 * _t2;
        float _t21_inv = 1.0f / (float) detCold(_t16, _t17, _t18, _t19, _t12, _t13, _t20, _t14, _t15);
        float _sp0 = _t0 * _t21_inv;
        dest[destOffset] = _sp0 * (float) ((double) _t12 * _t15 - (double) _t13 * _t14 + 0.0);
        return normal_degenerate_s2861130b_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] normal_degenerate_s2861130b_1(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _sp2, float _sp1, float _sp0) {
        dest[destOffset + 1] = _sp1 * -(float) ((double) _t17 * _t15 - (double) _t18 * _t14 + 0.0);
        dest[destOffset + 2] = _sp2 * (float) ((double) _t17 * _t13 - (double) _t18 * _t12 + 0.0);
        dest[destOffset + 3] = _sp0 * -(float) ((double) _t19 * _t15 - (double) _t13 * _t20 + 0.0);
        dest[destOffset + 4] = _sp1 * (float) ((double) _t16 * _t15 - (double) _t18 * _t20 + 0.0);
        dest[destOffset + 5] = _sp2 * -(float) ((double) _t16 * _t13 - (double) _t18 * _t19 + 0.0);
        dest[destOffset + 6] = _sp0 * (float) ((double) _t19 * _t14 - (double) _t12 * _t20 + 0.0);
        dest[destOffset + 7] = _sp1 * -(float) ((double) _t16 * _t14 - (double) _t17 * _t20 + 0.0);
        dest[destOffset + 8] = _sp2 * (float) ((double) _t16 * _t12 - (double) _t17 * _t19 + 0.0);
        return dest;
    }

    public static float[] set_scalar(float[] dest, int destOffset, float[] v, int vOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = v[vOffset + _i];
        }
        return dest;
    }

    public static float[] withTranslation_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float tX, float tY) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = tX;
        dest[destOffset + 7] = tY;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    public static float[] withTranslation_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] t, int tOffset) {
        float _tx = t[tOffset];
        float _ty = t[tOffset + 1];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _tx;
        dest[destOffset + 7] = _ty;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    public static float[] toRigid_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toRigid_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        float _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t33 = _t30 * _t18;
        float _t34 = _t30 * _t19;
        float _t35 = _t30 * _t20;
        float _t36 = _t31 * _t17;
        float _t37 = _t31 * _t15;
        float _t38 = _t31 * _t16;
        float _t39 = _t32 * _t13;
        float _t40 = _t32 * _t12;
        float _t41 = _t32 * _t14;
        float _t72, _t75, _t87;
        if (java.lang.Math.abs(_t33) < java.lang.Math.abs(_t34)) {
            _t72 = _t35;
            _t75 = 0.0f;
            _t87 = -_t34;
        } else {
            _t72 = 0.0f;
            _t75 = -_t35;
            _t87 = _t33;
        }
        float _t73, _t76, _t88;
        if (java.lang.Math.abs(_t37) < java.lang.Math.abs(_t38)) {
            _t73 = _t36;
            _t76 = 0.0f;
            _t88 = -_t38;
        } else {
            _t73 = 0.0f;
            _t76 = -_t36;
            _t88 = _t37;
        }
        float _t74, _t77, _t89;
        if (java.lang.Math.abs(_t40) < java.lang.Math.abs(_t39)) {
            _t74 = _t41;
            _t77 = 0.0f;
            _t89 = -_t39;
        } else {
            _t74 = 0.0f;
            _t77 = -_t41;
            _t89 = _t40;
        }
        float _t99 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t75, _t75, java.lang.Math.fma(_t87, _t87, _t72 * _t72)));
        float _t100 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t88, _t88, _t73 * _t73)));
        float _t101 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t89, _t89, _t74 * _t74)));
        float _t102 = _t99 * _t72;
        float _t103 = _t100 * _t73;
        float _t104 = _t101 * _t74;
        float _t105 = _t100 * _t76;
        float _t106 = _t99 * _t75;
        float _t107 = _t101 * _t77;
        float _t114 = _t100 * _t88;
        float _t115 = _t101 * _t89;
        float _t116 = _t99 * _t87;
        float _t165, _t167, _t170, _t166, _t168, _t171, _t169, _t172, _t173;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t165 = 0.0f;
                    _t167 = 1.0f;
                    _t170 = 0.0f;
                    _t166 = 0.0f;
                    _t168 = 0.0f;
                    _t171 = 1.0f;
                    _t169 = 0.0f;
                    _t172 = 0.0f;
                    _t173 = 1.0f;
                } else {
                    _t165 = _t102;
                    _t167 = _t116;
                    _t170 = _t106;
                    _t166 = java.lang.Math.fma(_t33, _t102, -(_t34 * _t106));
                    _t168 = java.lang.Math.fma(_t35, _t106, -_t33 * _t116);
                    _t171 = java.lang.Math.fma(_t34, _t116, -(_t35 * _t102));
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t165 = java.lang.Math.fma(_t36, _t105, -_t37 * _t114);
                    _t167 = java.lang.Math.fma(_t37, _t103, -(_t38 * _t105));
                    _t170 = java.lang.Math.fma(_t38, _t114, -(_t36 * _t103));
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t105;
                    _t172 = _t114;
                    _t173 = _t103;
                } else {
                    _t165 = java.lang.Math.fma(_t33, _t36, _t35 * -_t37);
                    _t167 = java.lang.Math.fma(_t34, _t37, -_t33 * _t38);
                    _t170 = java.lang.Math.fma(_t35, _t38, -(_t34 * _t36));
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        } else {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t115;
                    _t168 = _t104;
                    _t171 = _t107;
                    _t169 = java.lang.Math.fma(_t39, _t115, -(_t41 * _t104));
                    _t172 = java.lang.Math.fma(_t40, _t104, -(_t39 * _t107));
                    _t173 = java.lang.Math.fma(_t41, _t107, -_t40 * _t115);
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = java.lang.Math.fma(_t33, _t39, -(_t34 * _t40));
                    _t168 = java.lang.Math.fma(_t35, _t40, -_t33 * _t41);
                    _t171 = java.lang.Math.fma(_t34, _t41, -(_t35 * _t39));
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = java.lang.Math.fma(_t39, _t36, -(_t41 * _t38));
                    _t172 = java.lang.Math.fma(_t40, _t38, -(_t39 * _t37));
                    _t173 = java.lang.Math.fma(_t41, _t37, -_t40 * _t36);
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        }
        float _t182 = _t170 - _t166;
        float _t184 = _t170 + _t166;
        float _t194, _t195, _t196;
        if (java.lang.Math.fma(java.lang.Math.fma(_t165, _t166, -(_t167 * _t168)), _t169, java.lang.Math.fma(java.lang.Math.fma(_t170, _t168, -(_t165 * _t171)), _t172, java.lang.Math.fma(_t167, _t171, -(_t170 * _t166)) * _t173)) < 0.0f) {
            _t194 = -_t173;
            _t195 = -_t172;
            _t196 = -_t169;
        } else {
            _t194 = _t173;
            _t195 = _t172;
            _t196 = _t169;
        }
        float _t199 = _t195 + _t165;
        float _t200 = _t196 + _t168;
        float _t201 = _t168 - _t196;
        float _t202 = _t195 - _t165;
        float _t206 = _t194 + _t167 + _t171;
        float _t207 = 1.0f + _t206;
        float _t208 = 1.0f + _t194 - _t167 - _t171;
        float _t209 = 1.0f + _t167 - _t194 - _t171;
        float _t210 = 1.0f + _t171 - _t194 - _t167;
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t207));
        float _sp1 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t209));
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t210));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t208));
        if (_t206 > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t182;
            dest[destOffset + 4] = _sp0 * _t201;
            dest[destOffset + 5] = _sp0 * _t202;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t207);
        } else {
            if (_t194 > Math.max(_t167, _t171)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t208);
                dest[destOffset + 4] = _sp3 * _t199;
                dest[destOffset + 5] = _sp3 * _t200;
                dest[destOffset + 6] = _sp3 * _t182;
            } else {
                if (_t167 > _t171) {
                    dest[destOffset + 3] = _sp1 * _t199;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t209);
                    dest[destOffset + 5] = _sp1 * _t184;
                    dest[destOffset + 6] = _sp1 * _t201;
                } else {
                    dest[destOffset + 3] = _sp2 * _t200;
                    dest[destOffset + 4] = _sp2 * _t184;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t210);
                    dest[destOffset + 6] = _sp2 * _t202;
                }
            }
        }
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        return dest;
    }

    /** {@code toRigid_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toRigid_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        float _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t33 = _t30 * _t18;
        float _t34 = _t30 * _t19;
        float _t35 = _t30 * _t20;
        float _t36 = _t31 * _t17;
        float _t37 = _t31 * _t15;
        float _t38 = _t31 * _t16;
        float _t39 = _t32 * _t13;
        float _t40 = _t32 * _t12;
        float _t41 = _t32 * _t14;
        float _t72, _t75, _t87;
        if (java.lang.Math.abs(_t33) < java.lang.Math.abs(_t34)) {
            _t72 = _t35;
            _t75 = 0.0f;
            _t87 = -_t34;
        } else {
            _t72 = 0.0f;
            _t75 = -_t35;
            _t87 = _t33;
        }
        float _t73, _t76, _t88;
        if (java.lang.Math.abs(_t37) < java.lang.Math.abs(_t38)) {
            _t73 = _t36;
            _t76 = 0.0f;
            _t88 = -_t38;
        } else {
            _t73 = 0.0f;
            _t76 = -_t36;
            _t88 = _t37;
        }
        float _t74, _t77, _t89;
        if (java.lang.Math.abs(_t40) < java.lang.Math.abs(_t39)) {
            _t74 = _t41;
            _t77 = 0.0f;
            _t89 = -_t39;
        } else {
            _t74 = 0.0f;
            _t77 = -_t41;
            _t89 = _t40;
        }
        float _t99 = 1.0f / (float) java.lang.Math.sqrt(_t75 * _t75 + (_t87 * _t87 + _t72 * _t72));
        float _t100 = 1.0f / (float) java.lang.Math.sqrt(_t76 * _t76 + (_t88 * _t88 + _t73 * _t73));
        float _t101 = 1.0f / (float) java.lang.Math.sqrt(_t77 * _t77 + (_t89 * _t89 + _t74 * _t74));
        float _t102 = _t99 * _t72;
        float _t103 = _t100 * _t73;
        float _t104 = _t101 * _t74;
        float _t105 = _t100 * _t76;
        float _t106 = _t99 * _t75;
        float _t107 = _t101 * _t77;
        float _t114 = _t100 * _t88;
        float _t115 = _t101 * _t89;
        float _t116 = _t99 * _t87;
        float _t165, _t167, _t170, _t166, _t168, _t171, _t169, _t172, _t173;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t165 = 0.0f;
                    _t167 = 1.0f;
                    _t170 = 0.0f;
                    _t166 = 0.0f;
                    _t168 = 0.0f;
                    _t171 = 1.0f;
                    _t169 = 0.0f;
                    _t172 = 0.0f;
                    _t173 = 1.0f;
                } else {
                    _t165 = _t102;
                    _t167 = _t116;
                    _t170 = _t106;
                    _t166 = _t33 * _t102 - _t34 * _t106;
                    _t168 = _t35 * _t106 - _t33 * _t116;
                    _t171 = _t34 * _t116 - _t35 * _t102;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t165 = _t36 * _t105 - _t37 * _t114;
                    _t167 = _t37 * _t103 - _t38 * _t105;
                    _t170 = _t38 * _t114 - _t36 * _t103;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t105;
                    _t172 = _t114;
                    _t173 = _t103;
                } else {
                    _t165 = _t33 * _t36 - _t35 * _t37;
                    _t167 = _t34 * _t37 - _t33 * _t38;
                    _t170 = _t35 * _t38 - _t34 * _t36;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        } else {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t115;
                    _t168 = _t104;
                    _t171 = _t107;
                    _t169 = _t39 * _t115 - _t41 * _t104;
                    _t172 = _t40 * _t104 - _t39 * _t107;
                    _t173 = _t41 * _t107 - _t40 * _t115;
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t33 * _t39 - _t34 * _t40;
                    _t168 = _t35 * _t40 - _t33 * _t41;
                    _t171 = _t34 * _t41 - _t35 * _t39;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t39 * _t36 - _t41 * _t38;
                    _t172 = _t40 * _t38 - _t39 * _t37;
                    _t173 = _t41 * _t37 - _t40 * _t36;
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        }
        float _t182 = _t170 - _t166;
        float _t184 = _t170 + _t166;
        float _t194, _t195, _t196;
        if ((_t165 * _t166 - _t167 * _t168) * _t169 + ((_t170 * _t168 - _t165 * _t171) * _t172 + (_t167 * _t171 - _t170 * _t166) * _t173) < 0.0f) {
            _t194 = -_t173;
            _t195 = -_t172;
            _t196 = -_t169;
        } else {
            _t194 = _t173;
            _t195 = _t172;
            _t196 = _t169;
        }
        float _t199 = _t195 + _t165;
        float _t200 = _t196 + _t168;
        float _t201 = _t168 - _t196;
        float _t202 = _t195 - _t165;
        float _t206 = _t194 + _t167 + _t171;
        float _t207 = 1.0f + _t206;
        float _t208 = 1.0f + _t194 - _t167 - _t171;
        float _t209 = 1.0f + _t167 - _t194 - _t171;
        float _t210 = 1.0f + _t171 - _t194 - _t167;
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t207));
        float _sp1 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t209));
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t210));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t208));
        if (_t206 > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t182;
            dest[destOffset + 4] = _sp0 * _t201;
            dest[destOffset + 5] = _sp0 * _t202;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t207);
        } else {
            if (_t194 > Math.max(_t167, _t171)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t208);
                dest[destOffset + 4] = _sp3 * _t199;
                dest[destOffset + 5] = _sp3 * _t200;
                dest[destOffset + 6] = _sp3 * _t182;
            } else {
                if (_t167 > _t171) {
                    dest[destOffset + 3] = _sp1 * _t199;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t209);
                    dest[destOffset + 5] = _sp1 * _t184;
                    dest[destOffset + 6] = _sp1 * _t201;
                } else {
                    dest[destOffset + 3] = _sp2 * _t200;
                    dest[destOffset + 4] = _sp2 * _t184;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t210);
                    dest[destOffset + 6] = _sp2 * _t202;
                }
            }
        }
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        return dest;
    }

    public static float[] toTransform_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toTransform_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        float _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t35 = _t30 * _t18;
        float _t36 = _t30 * _t19;
        float _t37 = _t30 * _t20;
        float _t38 = _t31 * _t17;
        float _t39 = _t31 * _t15;
        float _t40 = _t31 * _t16;
        float _t41 = _t32 * _t13;
        float _t42 = _t32 * _t12;
        float _t43 = _t32 * _t14;
        float _t56 = _t29 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t29) / _t2;
        float _t75, _t78, _t90;
        if (java.lang.Math.abs(_t35) < java.lang.Math.abs(_t36)) {
            _t75 = _t37;
            _t78 = 0.0f;
            _t90 = -_t36;
        } else {
            _t75 = 0.0f;
            _t78 = -_t37;
            _t90 = _t35;
        }
        float _t76, _t79, _t91;
        if (java.lang.Math.abs(_t39) < java.lang.Math.abs(_t40)) {
            _t76 = _t38;
            _t79 = 0.0f;
            _t91 = -_t40;
        } else {
            _t76 = 0.0f;
            _t79 = -_t38;
            _t91 = _t39;
        }
        float _t77, _t80, _t92;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t41)) {
            _t77 = _t43;
            _t80 = 0.0f;
            _t92 = -_t41;
        } else {
            _t77 = 0.0f;
            _t80 = -_t43;
            _t92 = _t42;
        }
        float _t102 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t90, _t90, _t75 * _t75)));
        float _t103 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t79, _t79, java.lang.Math.fma(_t91, _t91, _t76 * _t76)));
        float _t104 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t80, _t80, java.lang.Math.fma(_t92, _t92, _t77 * _t77)));
        float _t105 = _t102 * _t75;
        float _t106 = _t103 * _t76;
        float _t107 = _t104 * _t77;
        float _t108 = _t103 * _t79;
        float _t109 = _t102 * _t78;
        float _t110 = _t104 * _t80;
        float _t117 = _t103 * _t91;
        float _t118 = _t104 * _t92;
        float _t119 = _t102 * _t90;
        float _t168, _t170, _t173, _t169, _t171, _t174, _t172, _t175, _t176;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t168 = 0.0f;
                    _t170 = 1.0f;
                    _t173 = 0.0f;
                    _t169 = 0.0f;
                    _t171 = 0.0f;
                    _t174 = 1.0f;
                    _t172 = 0.0f;
                    _t175 = 0.0f;
                    _t176 = 1.0f;
                } else {
                    _t168 = _t105;
                    _t170 = _t119;
                    _t173 = _t109;
                    _t169 = java.lang.Math.fma(_t35, _t105, -(_t36 * _t109));
                    _t171 = java.lang.Math.fma(_t37, _t109, -_t35 * _t119);
                    _t174 = java.lang.Math.fma(_t36, _t119, -(_t37 * _t105));
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t168 = java.lang.Math.fma(_t38, _t108, -_t39 * _t117);
                    _t170 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t108));
                    _t173 = java.lang.Math.fma(_t40, _t117, -(_t38 * _t106));
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t108;
                    _t175 = _t117;
                    _t176 = _t106;
                } else {
                    _t168 = java.lang.Math.fma(_t35, _t38, _t37 * -_t39);
                    _t170 = java.lang.Math.fma(_t36, _t39, -_t35 * _t40);
                    _t173 = java.lang.Math.fma(_t37, _t40, -(_t36 * _t38));
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        } else {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t118;
                    _t171 = _t107;
                    _t174 = _t110;
                    _t172 = java.lang.Math.fma(_t41, _t118, -(_t43 * _t107));
                    _t175 = java.lang.Math.fma(_t42, _t107, -(_t41 * _t110));
                    _t176 = java.lang.Math.fma(_t43, _t110, -_t42 * _t118);
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = java.lang.Math.fma(_t35, _t41, -(_t36 * _t42));
                    _t171 = java.lang.Math.fma(_t37, _t42, -_t35 * _t43);
                    _t174 = java.lang.Math.fma(_t36, _t43, -(_t37 * _t41));
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = java.lang.Math.fma(_t41, _t38, -(_t43 * _t40));
                    _t175 = java.lang.Math.fma(_t42, _t40, -(_t41 * _t39));
                    _t176 = java.lang.Math.fma(_t43, _t39, -_t42 * _t38);
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        }
        float _t185 = _t173 - _t169;
        float _t186 = Math.max(_t170, _t174);
        float _t187 = _t173 + _t169;
        float _t196 = java.lang.Math.fma(java.lang.Math.fma(_t168, _t169, -(_t170 * _t171)), _t172, java.lang.Math.fma(java.lang.Math.fma(_t173, _t171, -(_t168 * _t174)), _t175, java.lang.Math.fma(_t170, _t174, -(_t173 * _t169)) * _t176));
        float _t197, _t198, _t199;
        if (_t196 < 0.0f) {
            _t197 = -_t176;
            _t198 = -_t175;
            _t199 = -_t172;
        } else {
            _t197 = _t176;
            _t198 = _t175;
            _t199 = _t172;
        }
        float _t202 = _t198 + _t168;
        float _t203 = _t199 + _t171;
        float _t204 = _t171 - _t199;
        float _t205 = _t198 - _t168;
        float _t209 = _t197 + _t170 + _t174;
        float _t210 = 1.0f + _t209;
        float _t211 = 1.0f + _t197 - _t170 - _t174;
        float _t212 = 1.0f + _t170 - _t197 - _t174;
        float _t213 = 1.0f + _t174 - _t197 - _t170;
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t210));
        float _sp1 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t212));
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t213));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t211));
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = _t209 > 0.0f ? _sp0 * _t185 : _t197 > _t186 ? 0.5f * (float) java.lang.Math.sqrt(_t211) : _t170 > _t174 ? _sp1 * _t202 : _sp2 * _t203;
        dest[destOffset + 4] = _t209 > 0.0f ? _sp0 * _t204 : _t197 > _t186 ? _sp3 * _t202 : _t170 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t212) : _sp2 * _t187;
        dest[destOffset + 5] = _t209 > 0.0f ? _sp0 * _t205 : _t197 > _t186 ? _sp3 * _t203 : _t170 > _t174 ? _sp1 * _t187 : 0.5f * (float) java.lang.Math.sqrt(_t213);
        dest[destOffset + 6] = _t209 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t210) : _t197 > _t186 ? _sp3 * _t185 : _t170 > _t174 ? _sp1 * _t204 : _sp2 * _t205;
        dest[destOffset + 7] = _t196 < 0.0f ? -_t56 : _t56;
        dest[destOffset + 8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    /** {@code toTransform_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toTransform_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        float _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t35 = _t30 * _t18;
        float _t36 = _t30 * _t19;
        float _t37 = _t30 * _t20;
        float _t38 = _t31 * _t17;
        float _t39 = _t31 * _t15;
        float _t40 = _t31 * _t16;
        float _t41 = _t32 * _t13;
        float _t42 = _t32 * _t12;
        float _t43 = _t32 * _t14;
        float _t56 = _t29 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t29) / _t2;
        float _t75, _t78, _t90;
        if (java.lang.Math.abs(_t35) < java.lang.Math.abs(_t36)) {
            _t75 = _t37;
            _t78 = 0.0f;
            _t90 = -_t36;
        } else {
            _t75 = 0.0f;
            _t78 = -_t37;
            _t90 = _t35;
        }
        float _t76, _t79, _t91;
        if (java.lang.Math.abs(_t39) < java.lang.Math.abs(_t40)) {
            _t76 = _t38;
            _t79 = 0.0f;
            _t91 = -_t40;
        } else {
            _t76 = 0.0f;
            _t79 = -_t38;
            _t91 = _t39;
        }
        float _t77, _t80, _t92;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t41)) {
            _t77 = _t43;
            _t80 = 0.0f;
            _t92 = -_t41;
        } else {
            _t77 = 0.0f;
            _t80 = -_t43;
            _t92 = _t42;
        }
        float _t102 = 1.0f / (float) java.lang.Math.sqrt(_t78 * _t78 + (_t90 * _t90 + _t75 * _t75));
        float _t103 = 1.0f / (float) java.lang.Math.sqrt(_t79 * _t79 + (_t91 * _t91 + _t76 * _t76));
        float _t104 = 1.0f / (float) java.lang.Math.sqrt(_t80 * _t80 + (_t92 * _t92 + _t77 * _t77));
        float _t105 = _t102 * _t75;
        float _t106 = _t103 * _t76;
        float _t107 = _t104 * _t77;
        float _t108 = _t103 * _t79;
        float _t109 = _t102 * _t78;
        float _t110 = _t104 * _t80;
        float _t117 = _t103 * _t91;
        float _t118 = _t104 * _t92;
        float _t119 = _t102 * _t90;
        float _t168, _t170, _t173, _t169, _t171, _t174, _t172, _t175, _t176;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t168 = 0.0f;
                    _t170 = 1.0f;
                    _t173 = 0.0f;
                    _t169 = 0.0f;
                    _t171 = 0.0f;
                    _t174 = 1.0f;
                    _t172 = 0.0f;
                    _t175 = 0.0f;
                    _t176 = 1.0f;
                } else {
                    _t168 = _t105;
                    _t170 = _t119;
                    _t173 = _t109;
                    _t169 = _t35 * _t105 - _t36 * _t109;
                    _t171 = _t37 * _t109 - _t35 * _t119;
                    _t174 = _t36 * _t119 - _t37 * _t105;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t168 = _t38 * _t108 - _t39 * _t117;
                    _t170 = _t39 * _t106 - _t40 * _t108;
                    _t173 = _t40 * _t117 - _t38 * _t106;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t108;
                    _t175 = _t117;
                    _t176 = _t106;
                } else {
                    _t168 = _t35 * _t38 - _t37 * _t39;
                    _t170 = _t36 * _t39 - _t35 * _t40;
                    _t173 = _t37 * _t40 - _t36 * _t38;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        } else {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t118;
                    _t171 = _t107;
                    _t174 = _t110;
                    _t172 = _t41 * _t118 - _t43 * _t107;
                    _t175 = _t42 * _t107 - _t41 * _t110;
                    _t176 = _t43 * _t110 - _t42 * _t118;
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t35 * _t41 - _t36 * _t42;
                    _t171 = _t37 * _t42 - _t35 * _t43;
                    _t174 = _t36 * _t43 - _t37 * _t41;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0f) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t41 * _t38 - _t43 * _t40;
                    _t175 = _t42 * _t40 - _t41 * _t39;
                    _t176 = _t43 * _t39 - _t42 * _t38;
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        }
        float _t185 = _t173 - _t169;
        float _t186 = Math.max(_t170, _t174);
        float _t187 = _t173 + _t169;
        float _t196 = (_t168 * _t169 - _t170 * _t171) * _t172 + ((_t173 * _t171 - _t168 * _t174) * _t175 + (_t170 * _t174 - _t173 * _t169) * _t176);
        float _t197, _t198, _t199;
        if (_t196 < 0.0f) {
            _t197 = -_t176;
            _t198 = -_t175;
            _t199 = -_t172;
        } else {
            _t197 = _t176;
            _t198 = _t175;
            _t199 = _t172;
        }
        float _t202 = _t198 + _t168;
        float _t203 = _t199 + _t171;
        float _t204 = _t171 - _t199;
        float _t205 = _t198 - _t168;
        float _t209 = _t197 + _t170 + _t174;
        float _t210 = 1.0f + _t209;
        float _t211 = 1.0f + _t197 - _t170 - _t174;
        float _t212 = 1.0f + _t170 - _t197 - _t174;
        float _t213 = 1.0f + _t174 - _t197 - _t170;
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t210));
        float _sp1 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t212));
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t213));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t211));
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = _t209 > 0.0f ? _sp0 * _t185 : _t197 > _t186 ? 0.5f * (float) java.lang.Math.sqrt(_t211) : _t170 > _t174 ? _sp1 * _t202 : _sp2 * _t203;
        dest[destOffset + 4] = _t209 > 0.0f ? _sp0 * _t204 : _t197 > _t186 ? _sp3 * _t202 : _t170 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t212) : _sp2 * _t187;
        dest[destOffset + 5] = _t209 > 0.0f ? _sp0 * _t205 : _t197 > _t186 ? _sp3 * _t203 : _t170 > _t174 ? _sp1 * _t187 : 0.5f * (float) java.lang.Math.sqrt(_t213);
        dest[destOffset + 6] = _t209 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t210) : _t197 > _t186 ? _sp3 * _t185 : _t170 > _t174 ? _sp1 * _t204 : _sp2 * _t205;
        dest[destOffset + 7] = _t196 < 0.0f ? -_t56 : _t56;
        dest[destOffset + 8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirY * _t9;
            _t22 = dirZ * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirY * _t9;
            _t22 = dirZ * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        float _t39 = java.lang.Math.fma(_t31, _t21, -(_t32 * _t22));
        float _t40 = java.lang.Math.fma(_t30, _t22, -(_t31 * _t20));
        float _t41 = java.lang.Math.fma(_t32, _t20, -(_t30 * _t21));
        dest[destOffset] = java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t32, _self01 * _t40));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t32, _self11 * _t40));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t32, _self21 * _t40));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t22, java.lang.Math.fma(_self00, _t31, _self01 * _t41));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t22, java.lang.Math.fma(_self10, _t31, _self11 * _t41));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t22, java.lang.Math.fma(_self20, _t31, _self21 * _t41));
        return dest;
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        float _t39 = _t31 * _t21 - _t32 * _t22;
        float _t40 = _t30 * _t22 - _t31 * _t20;
        float _t41 = _t32 * _t20 - _t30 * _t21;
        dest[destOffset] = _self02 * _t20 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 1] = _self12 * _t20 + (_self10 * _t30 + _self11 * _t39);
        dest[destOffset + 2] = _self22 * _t20 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 3] = _self02 * _t21 + (_self00 * _t32 + _self01 * _t40);
        dest[destOffset + 4] = _self12 * _t21 + (_self10 * _t32 + _self11 * _t40);
        dest[destOffset + 5] = _self22 * _t21 + (_self20 * _t32 + _self21 * _t40);
        dest[destOffset + 6] = _self02 * _t22 + (_self00 * _t31 + _self01 * _t41);
        dest[destOffset + 7] = _self12 * _t22 + (_self10 * _t31 + _self11 * _t41);
        dest[destOffset + 8] = _self22 * _t22 + (_self20 * _t31 + _self21 * _t41);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t20 = _t12 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t21 = _t12 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t22 = _t12 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = dirX * _t12;
            _t24 = dirZ * _t12;
            _t25 = dirY * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, _t22 * _t22));
        return lookAlong_rh_sb1cf8892_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t20, _t21, _t22, _t23, _t24, _t25, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t20 = _t12 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t21 = _t12 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t22 = _t12 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = dirX * _t12;
            _t24 = dirZ * _t12;
            _t25 = dirY * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        float _t28 = _t20 * _t20 + (_t21 * _t21 + _t22 * _t22);
        return lookAlong_rh_sb1cf8892_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t20, _t21, _t22, _t23, _t24, _t25, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_sb1cf8892_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = java.lang.Math.fma(_t34, _t24, -(_t35 * _t25));
        float _t43 = java.lang.Math.fma(_t35, _t23, -(_t33 * _t24));
        float _t44 = java.lang.Math.fma(_t33, _t25, -(_t34 * _t23));
        dest[destOffset] = java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t33, _self01 * _t42));
        dest[destOffset + 1] = java.lang.Math.fma(_t1, _t23, java.lang.Math.fma(_self10, _t33, _self11 * _t42));
        dest[destOffset + 2] = java.lang.Math.fma(_t2, _t23, java.lang.Math.fma(_self20, _t33, _self21 * _t42));
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t25, java.lang.Math.fma(_self00, _t34, _self01 * _t43));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t25, java.lang.Math.fma(_self10, _t34, _self11 * _t43));
        dest[destOffset + 5] = java.lang.Math.fma(_t2, _t25, java.lang.Math.fma(_self20, _t34, _self21 * _t43));
        dest[destOffset + 6] = java.lang.Math.fma(_t0, _t24, java.lang.Math.fma(_self00, _t35, _self01 * _t44));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self10, _self20, _self11, _self21, _t1, _t2, _t24, _t35, _t44);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_sb1cf8892_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = _t34 * _t24 - _t35 * _t25;
        float _t43 = _t35 * _t23 - _t33 * _t24;
        float _t44 = _t33 * _t25 - _t34 * _t23;
        dest[destOffset] = _t0 * _t23 + (_self00 * _t33 + _self01 * _t42);
        dest[destOffset + 1] = _t1 * _t23 + (_self10 * _t33 + _self11 * _t42);
        dest[destOffset + 2] = _t2 * _t23 + (_self20 * _t33 + _self21 * _t42);
        dest[destOffset + 3] = _t0 * _t25 + (_self00 * _t34 + _self01 * _t43);
        dest[destOffset + 4] = _t1 * _t25 + (_self10 * _t34 + _self11 * _t43);
        dest[destOffset + 5] = _t2 * _t25 + (_self20 * _t34 + _self21 * _t43);
        dest[destOffset + 6] = _t0 * _t24 + (_self00 * _t35 + _self01 * _t44);
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self10, _self20, _self11, _self21, _t1, _t2, _t24, _t35, _t44);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_fma(float[] dest, int destOffset, float _self10, float _self20, float _self11, float _self21, float _t1, float _t2, float _t24, float _t35, float _t44) {
        dest[destOffset + 7] = java.lang.Math.fma(_t1, _t24, java.lang.Math.fma(_self10, _t35, _self11 * _t44));
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t24, java.lang.Math.fma(_self20, _t35, _self21 * _t44));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_mulAdd(float[] dest, int destOffset, float _self10, float _self20, float _self11, float _self21, float _t1, float _t2, float _t24, float _t35, float _t44) {
        dest[destOffset + 7] = _t1 * _t24 + (_self10 * _t35 + _self11 * _t44);
        dest[destOffset + 8] = _t2 * _t24 + (_self20 * _t35 + _self21 * _t44);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirx * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirz * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        return lookAlong_lh_seca95b12_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t17, _t18, _t19, _t20, _t21, _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirx * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirz * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        return lookAlong_lh_seca95b12_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t17, _t18, _t19, _t20, _t21, _t22, _t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25) {
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        float _t39 = java.lang.Math.fma(_t31, _t21, -(_t32 * _t22));
        float _t40 = java.lang.Math.fma(_t30, _t22, -(_t31 * _t20));
        dest[destOffset] = java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t32, _self01 * _t40));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t32, _self11 * _t40));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t32, _self21 * _t40));
        return lookAlong_lh_seca95b12_1_fma_se0cdf4af_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t22, _t31, java.lang.Math.fma(_t32, _t20, -(_t30 * _t21)));
    }

    /** Piece 2 of {@code lookAlong_lh_seca95b12_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_fma_se0cdf4af_1(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t22, float _t31, float _t41) {
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t22, java.lang.Math.fma(_self00, _t31, _self01 * _t41));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t22, _t31, _t41);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25) {
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        float _t39 = _t31 * _t21 - _t32 * _t22;
        float _t40 = _t30 * _t22 - _t31 * _t20;
        float _t41 = _t32 * _t20 - _t30 * _t21;
        dest[destOffset] = _self02 * _t20 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 1] = _self12 * _t20 + (_self10 * _t30 + _self11 * _t39);
        dest[destOffset + 2] = _self22 * _t20 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 3] = _self02 * _t21 + (_self00 * _t32 + _self01 * _t40);
        dest[destOffset + 4] = _self12 * _t21 + (_self10 * _t32 + _self11 * _t40);
        dest[destOffset + 5] = _self22 * _t21 + (_self20 * _t32 + _self21 * _t40);
        dest[destOffset + 6] = _self02 * _t22 + (_self00 * _t31 + _self01 * _t41);
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t22, _t31, _t41);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = _dirx * _t12;
            _t24 = _dirz * _t12;
            _t25 = _diry * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        return lookAlong_rh_s79d54354_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t12 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0), _t12 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0), _t12 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0), _t23, _t24, _t25);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = _dirx * _t12;
            _t24 = _dirz * _t12;
            _t25 = _diry * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        return lookAlong_rh_s79d54354_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t12 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0), _t12 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0), _t12 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0), _t23, _t24, _t25);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        float _t28 = java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, _t22 * _t22));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = java.lang.Math.fma(_t34, _t24, -(_t35 * _t25));
        float _t43 = java.lang.Math.fma(_t35, _t23, -(_t33 * _t24));
        dest[destOffset] = java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t33, _self01 * _t42));
        dest[destOffset + 1] = java.lang.Math.fma(_t1, _t23, java.lang.Math.fma(_self10, _t33, _self11 * _t42));
        dest[destOffset + 2] = java.lang.Math.fma(_t2, _t23, java.lang.Math.fma(_self20, _t33, _self21 * _t42));
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t25, java.lang.Math.fma(_self00, _t34, _self01 * _t43));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t25, java.lang.Math.fma(_self10, _t34, _self11 * _t43));
        dest[destOffset + 5] = java.lang.Math.fma(_t2, _t25, java.lang.Math.fma(_self20, _t34, _self21 * _t43));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t24, _t35, java.lang.Math.fma(_t33, _t25, -(_t34 * _t23)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        float _t28 = _t20 * _t20 + (_t21 * _t21 + _t22 * _t22);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = _t34 * _t24 - _t35 * _t25;
        float _t43 = _t35 * _t23 - _t33 * _t24;
        dest[destOffset] = _t0 * _t23 + (_self00 * _t33 + _self01 * _t42);
        dest[destOffset + 1] = _t1 * _t23 + (_self10 * _t33 + _self11 * _t42);
        dest[destOffset + 2] = _t2 * _t23 + (_self20 * _t33 + _self21 * _t42);
        dest[destOffset + 3] = _t0 * _t25 + (_self00 * _t34 + _self01 * _t43);
        dest[destOffset + 4] = _t1 * _t25 + (_self10 * _t34 + _self11 * _t43);
        dest[destOffset + 5] = _t2 * _t25 + (_self20 * _t34 + _self21 * _t43);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t24, _t35, _t33 * _t25 - _t34 * _t23);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t24, float _t35, float _t44) {
        dest[destOffset + 6] = java.lang.Math.fma(_t0, _t24, java.lang.Math.fma(_self00, _t35, _self01 * _t44));
        dest[destOffset + 7] = java.lang.Math.fma(_t1, _t24, java.lang.Math.fma(_self10, _t35, _self11 * _t44));
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t24, java.lang.Math.fma(_self20, _t35, _self21 * _t44));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t24, float _t35, float _t44) {
        dest[destOffset + 6] = _t0 * _t24 + (_self00 * _t35 + _self01 * _t44);
        dest[destOffset + 7] = _t1 * _t24 + (_self10 * _t35 + _self11 * _t44);
        dest[destOffset + 8] = _t2 * _t24 + (_self20 * _t35 + _self21 * _t44);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirY * _t9;
            _t22 = dirZ * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirY * _t9;
            _t22 = dirZ * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t20, _t21, _t22, _t30, _t31, _t32);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t20 = _t12 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t21 = _t12 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t22 = _t12 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = dirX * _t12;
            _t24 = dirZ * _t12;
            _t25 = dirY * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, _t22 * _t22));
        return lookAlong_rh_s193180e_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t20, _t21, _t22, _t23, _t24, _t25, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t20 = _t12 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t21 = _t12 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t22 = _t12 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = dirX * _t12;
            _t24 = dirZ * _t12;
            _t25 = dirY * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        float _t28 = _t20 * _t20 + (_t21 * _t21 + _t22 * _t22);
        return lookAlong_rh_s193180e_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t20, _t21, _t22, _t23, _t24, _t25, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s193180e_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = java.lang.Math.fma(_t34, _t24, -(_t35 * _t25));
        float _t43 = java.lang.Math.fma(_t35, _t23, -(_t33 * _t24));
        float _t44 = java.lang.Math.fma(_t33, _t25, -(_t34 * _t23));
        dest[destOffset] = java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t33, _self01 * _t42));
        dest[destOffset + 1] = java.lang.Math.fma(_t1, _t23, java.lang.Math.fma(_self10, _t33, _self11 * _t42));
        dest[destOffset + 2] = java.lang.Math.fma(_t2, _t23, java.lang.Math.fma(_self20, _t33, _self21 * _t42));
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t25, java.lang.Math.fma(_self00, _t34, _self01 * _t43));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t25, java.lang.Math.fma(_self10, _t34, _self11 * _t43));
        dest[destOffset + 5] = java.lang.Math.fma(_t2, _t25, java.lang.Math.fma(_self20, _t34, _self21 * _t43));
        dest[destOffset + 6] = java.lang.Math.fma(_t0, _t24, java.lang.Math.fma(_self00, _t35, _self01 * _t44));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self10, _self20, _self11, _self21, _t1, _t2, _t24, _t35, _t44);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s193180e_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = _t34 * _t24 - _t35 * _t25;
        float _t43 = _t35 * _t23 - _t33 * _t24;
        float _t44 = _t33 * _t25 - _t34 * _t23;
        dest[destOffset] = _t0 * _t23 + (_self00 * _t33 + _self01 * _t42);
        dest[destOffset + 1] = _t1 * _t23 + (_self10 * _t33 + _self11 * _t42);
        dest[destOffset + 2] = _t2 * _t23 + (_self20 * _t33 + _self21 * _t42);
        dest[destOffset + 3] = _t0 * _t25 + (_self00 * _t34 + _self01 * _t43);
        dest[destOffset + 4] = _t1 * _t25 + (_self10 * _t34 + _self11 * _t43);
        dest[destOffset + 5] = _t2 * _t25 + (_self20 * _t34 + _self21 * _t43);
        dest[destOffset + 6] = _t0 * _t24 + (_self00 * _t35 + _self01 * _t44);
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self10, _self20, _self11, _self21, _t1, _t2, _t24, _t35, _t44);
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirx * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirz * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        return lookAlong_lh_s19a36b8e_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t17, _t18, _t19, _t20, _t21, _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirx * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirz * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        return lookAlong_lh_s19a36b8e_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _t17, _t18, _t19, _t20, _t21, _t22, _t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25) {
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        float _t39 = java.lang.Math.fma(_t31, _t21, -(_t32 * _t22));
        float _t40 = java.lang.Math.fma(_t30, _t22, -(_t31 * _t20));
        dest[destOffset] = java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t32, _self01 * _t40));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t32, _self11 * _t40));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t32, _self21 * _t40));
        return lookAlong_lh_s19a36b8e_1_fma_s9009cb38_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t22, _t31, java.lang.Math.fma(_t32, _t20, -(_t30 * _t21)));
    }

    /** Piece 2 of {@code lookAlong_lh_s19a36b8e_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_fma_s9009cb38_1(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t22, float _t31, float _t41) {
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t22, java.lang.Math.fma(_self00, _t31, _self01 * _t41));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t22, _t31, _t41);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25) {
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t17;
            _t32 = _t26 * _t19;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        float _t39 = _t31 * _t21 - _t32 * _t22;
        float _t40 = _t30 * _t22 - _t31 * _t20;
        float _t41 = _t32 * _t20 - _t30 * _t21;
        dest[destOffset] = _self02 * _t20 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 1] = _self12 * _t20 + (_self10 * _t30 + _self11 * _t39);
        dest[destOffset + 2] = _self22 * _t20 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 3] = _self02 * _t21 + (_self00 * _t32 + _self01 * _t40);
        dest[destOffset + 4] = _self12 * _t21 + (_self10 * _t32 + _self11 * _t40);
        dest[destOffset + 5] = _self22 * _t21 + (_self20 * _t32 + _self21 * _t40);
        dest[destOffset + 6] = _self02 * _t22 + (_self00 * _t31 + _self01 * _t41);
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t22, _t31, _t41);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = _dirx * _t12;
            _t24 = _dirz * _t12;
            _t25 = _diry * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        return lookAlong_rh_s67750d98_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t12 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0), _t12 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0), _t12 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0), _t23, _t24, _t25);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t23, _t24, _t25;
        if (_t10 != 0.0f) {
            _t23 = _dirx * _t12;
            _t24 = _dirz * _t12;
            _t25 = _diry * _t12;
        } else {
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 0.0f;
        }
        return lookAlong_rh_s67750d98_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], -_self02, -_self12, -_self22, _t12 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0), _t12 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0), _t12 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0), _t23, _t24, _t25);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        float _t28 = java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, _t22 * _t22));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = java.lang.Math.fma(_t34, _t24, -(_t35 * _t25));
        float _t43 = java.lang.Math.fma(_t35, _t23, -(_t33 * _t24));
        dest[destOffset] = java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t33, _self01 * _t42));
        dest[destOffset + 1] = java.lang.Math.fma(_t1, _t23, java.lang.Math.fma(_self10, _t33, _self11 * _t42));
        dest[destOffset + 2] = java.lang.Math.fma(_t2, _t23, java.lang.Math.fma(_self20, _t33, _self21 * _t42));
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t25, java.lang.Math.fma(_self00, _t34, _self01 * _t43));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t25, java.lang.Math.fma(_self10, _t34, _self11 * _t43));
        dest[destOffset + 5] = java.lang.Math.fma(_t2, _t25, java.lang.Math.fma(_self20, _t34, _self21 * _t43));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t24, _t35, java.lang.Math.fma(_t33, _t25, -(_t34 * _t23)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t0, float _t1, float _t2, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        float _t28 = _t20 * _t20 + (_t21 * _t21 + _t22 * _t22);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t33 = _t29 * _t21;
            _t34 = _t29 * _t22;
            _t35 = _t29 * _t20;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t42 = _t34 * _t24 - _t35 * _t25;
        float _t43 = _t35 * _t23 - _t33 * _t24;
        dest[destOffset] = _t0 * _t23 + (_self00 * _t33 + _self01 * _t42);
        dest[destOffset + 1] = _t1 * _t23 + (_self10 * _t33 + _self11 * _t42);
        dest[destOffset + 2] = _t2 * _t23 + (_self20 * _t33 + _self21 * _t42);
        dest[destOffset + 3] = _t0 * _t25 + (_self00 * _t34 + _self01 * _t43);
        dest[destOffset + 4] = _t1 * _t25 + (_self10 * _t34 + _self11 * _t43);
        dest[destOffset + 5] = _t2 * _t25 + (_self20 * _t34 + _self21 * _t43);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t24, _t35, _t33 * _t25 - _t34 * _t23);
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_fma(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirY * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t32, _t20, -(_t31 * _t21));
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_lh_fma_s4370de83_1(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_fma_s4370de83_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = java.lang.Math.fma(_t30, _t21, -(_t32 * _t22));
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t31, _t22, -(_t30 * _t20));
        dest[destOffset + 8] = _t21;
        return dest;
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirY * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t32 * _t20 - _t31 * _t21;
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_lh_mulAdd_sf6216d4_1(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_mulAdd}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd_sf6216d4_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = _t30 * _t21 - _t32 * _t22;
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t31 * _t22 - _t30 * _t20;
        dest[destOffset + 8] = _t21;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirY * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t31, _t20, _t32 * -_t21);
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirY * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t31 * _t20 - _t32 * _t21;
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_fma(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = java.lang.Math.fma(_t32, _t22, _t30 * -_t20);
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t30, _t21, _t31 * -_t22);
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = _t32 * _t22 - _t30 * _t20;
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t30 * _t21 - _t31 * _t22;
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _diry * _t9;
            _t21 = _dirz * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _diry * _t9;
            _t21 = _dirz * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t32, _t20, -(_t31 * _t21));
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = java.lang.Math.fma(_t30, _t21, -(_t32 * _t22));
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t31, _t22, -(_t30 * _t20));
        dest[destOffset + 8] = _t21;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t32 * _t20 - _t31 * _t21;
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = _t30 * _t21 - _t32 * _t22;
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t31 * _t22 - _t30 * _t20;
        dest[destOffset + 8] = _t21;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0);
        float _t18 = _t9 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0);
        float _t19 = _t9 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirz * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0);
        float _t18 = _t9 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0);
        float _t19 = _t9 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirz * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t31, _t20, _t32 * -_t21);
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = java.lang.Math.fma(_t32, _t22, _t30 * -_t20);
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t30, _t21, _t31 * -_t22);
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t31 * _t20 - _t32 * _t21;
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = _t32 * _t22 - _t30 * _t20;
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t30 * _t21 - _t31 * _t22;
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_fma(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirY * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t32, _t20, -(_t31 * _t21));
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_lh_fma_s891cc7a9_1(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_fma_s891cc7a9_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = java.lang.Math.fma(_t30, _t21, -(_t32 * _t22));
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t31, _t22, -(_t30 * _t20));
        dest[destOffset + 8] = _t21;
        return dest;
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirY * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t32 * _t20 - _t31 * _t21;
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_lh_mulAdd_s6d47bc18_1(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_mulAdd}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd_s6d47bc18_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t30, float _t31, float _t32) {
        dest[destOffset + 4] = _t30 * _t21 - _t32 * _t22;
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t31 * _t22 - _t30 * _t20;
        dest[destOffset + 8] = _t21;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirY * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t31, _t20, _t32 * -_t21);
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirY * _t9;
            _t22 = dirX * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t25);
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t31 * _t20 - _t32 * _t21;
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t30, _t31, _t32);
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _diry * _t9;
            _t21 = _dirz * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_lh_s2d7b7dca_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0);
        float _t18 = _t9 * (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0);
        float _t19 = _t9 * (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _diry * _t9;
            _t21 = _dirz * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_lh_s2d7b7dca_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s2d7b7dca_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t32, _t20, -(_t31 * _t21));
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = java.lang.Math.fma(_t30, _t21, -(_t32 * _t22));
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t31, _t22, -(_t30 * _t20));
        dest[destOffset + 8] = _t21;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s2d7b7dca_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t32 * _t20 - _t31 * _t21;
        dest[destOffset + 2] = _t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = _t30 * _t21 - _t32 * _t22;
        dest[destOffset + 5] = _t20;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t31 * _t22 - _t30 * _t20;
        dest[destOffset + 8] = _t21;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0);
        float _t18 = _t9 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0);
        float _t19 = _t9 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirz * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_rh_s5700ca94_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0);
        float _t18 = _t9 * (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0);
        float _t19 = _t9 * (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = _dirz * _t9;
            _t21 = _diry * _t9;
            _t22 = _dirx * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t25 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_rh_s5700ca94_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s5700ca94_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = java.lang.Math.fma(_t31, _t20, _t32 * -_t21);
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = java.lang.Math.fma(_t32, _t22, _t30 * -_t20);
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t30, _t21, _t31 * -_t22);
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s5700ca94_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t25, float _t26) {
        float _t30, _t31, _t32;
        if (_t25 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t30 = _t26 * _t18;
            _t31 = _t26 * _t19;
            _t32 = _t26 * _t17;
        } else {
            _t30 = 0.0f;
            _t31 = 0.0f;
            _t32 = 0.0f;
        }
        dest[destOffset] = _t30;
        dest[destOffset + 1] = _t31 * _t20 - _t32 * _t21;
        dest[destOffset + 2] = -_t22;
        dest[destOffset + 3] = _t31;
        dest[destOffset + 4] = _t32 * _t22 - _t30 * _t20;
        dest[destOffset + 5] = -_t21;
        dest[destOffset + 6] = _t32;
        dest[destOffset + 7] = _t30 * _t21 - _t31 * _t22;
        dest[destOffset + 8] = -_t20;
        return dest;
    }

    public static float[] translate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_scalar_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22));
        return dest;
    }

    /** {@code translate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] translate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00 * vX + (_self01 * vY + _self02);
        dest[destOffset + 7] = _self10 * vX + (_self11 * vY + _self12);
        dest[destOffset + 8] = _self20 * vX + (_self21 * vY + _self22);
        return dest;
    }

    public static float[] translate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_scalar_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22));
        return dest;
    }

    /** {@code translate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] translate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00 * _vx + (_self01 * _vy + _self02);
        dest[destOffset + 7] = _self10 * _vx + (_self11 * _vy + _self12);
        dest[destOffset + 8] = _self20 * _vx + (_self21 * _vy + _self22);
        return dest;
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

    /** Low part of a * (b*c - d*e), including the rounding of the corrected minor. */
    private static double detCold_termError(double a, double b, double c, double d, double e, double minor, double term) {
        double p = b * c, q = d * e, diff = p - q;
        double low = detCold_low(b, c, d, e, p, q, diff);
        return a * detCold_sumError(diff, low, minor) + detCold_productError(a, minor, term);
    }

    /** Recover the errors of all three minors, their multiplications and both additions.
     * Each float input widens exactly before the first product. */
    private static double detCold(double a, double b, double c, double d, double e, double f, double g, double h, double i) {
        double u = detCold(e, f, h, i), v = detCold(f, d, i, g), w = detCold(d, e, g, h);
        double x = a * u, y = b * v, z = c * w;
        double xy = x + y, sum = xy + z;
        double low = detCold_termError(a, e, i, f, h, u, x)
                + (detCold_termError(b, f, g, d, i, v, y) + detCold_sumError(x, y, xy))
                + (detCold_termError(c, d, h, e, g, w, z) + detCold_sumError(xy, z, sum));
        return sum + low;
    }

    /**
     * The power of two that brings max(|a|, |b|, |c|) into [1, 2), from the largest exponent
     * field: multiplying by it is exact. Clamped to [2^-126, 2^126], so zero and subnormal
     * values scale up without overflow and the largest floats land in [2, 4).
     */
    private static float unitScale(float a, float b, float c) {
        int e = java.lang.Math.max(java.lang.Math.max(Float.floatToRawIntBits(a) & 0x7F800000,
                Float.floatToRawIntBits(b) & 0x7F800000), Float.floatToRawIntBits(c) & 0x7F800000);
        return Float.intBitsToFloat(0x7F000000 - java.lang.Math.min(java.lang.Math.max(e, 0x00800000), 0x7E800000));
    }
}
