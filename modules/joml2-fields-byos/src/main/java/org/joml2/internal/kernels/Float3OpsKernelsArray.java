// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float3Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float3OpsKernelsArray {
    private Float3OpsKernelsArray() {}

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = otherZ * _t1;
        float _t10 = otherX * _t1;
        float _t11 = otherY * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t10, _t10, _t11 * _t11));
        float _t36 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_s339548db_1_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, _t40, _t41, _t41 * _t12, _t41 * _t13, _t41 * _t14, _t40 / _t36);
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = otherZ * _t1;
        float _t10 = otherX * _t1;
        float _t11 = otherY * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = _t9 * _t9 + (_t10 * _t10 + _t11 * _t11);
        float _t36 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_s339548db_1_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, _t40, _t41, _t41 * _t12, _t41 * _t13, _t41 * _t14, _t40 / _t36);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_1_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t60) {
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = java.lang.Math.fma(_t13, _t24, _t14 * _t25) * _t60;
        float _t67 = java.lang.Math.fma(_t13, _t26, -_t12 * _t25) * _t60;
        float _t68 = java.lang.Math.fma(-_t12, _t24, -(_t14 * _t26)) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t65, _t65, java.lang.Math.fma(_t69, _t69, _t64 * _t64)));
        float _t91 = java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t80, _t80, _t79 * _t79));
        return slerp_degenerate_s339548db_2_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), java.lang.Math.fma(_t9, _t12, java.lang.Math.fma(_t10, _t13, _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t91, 1.0f / (float) java.lang.Math.sqrt(_t91));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t60) {
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = (_t13 * _t24 + _t14 * _t25) * _t60;
        float _t67 = (_t13 * _t26 - _t12 * _t25) * _t60;
        float _t68 = (-_t12 * _t24 - _t14 * _t26) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(_t65 * _t65 + (_t69 * _t69 + _t64 * _t64));
        float _t91 = _t76 * _t76 + (_t80 * _t80 + _t79 * _t79);
        return slerp_degenerate_s339548db_2_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), (_t9 * _t12 + (_t10 * _t13 + _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t91, 1.0f / (float) java.lang.Math.sqrt(_t91));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_2_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91, float _t93) {
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t103, _t104, _t105;
        if (_t91 > 0.0f) {
            _t103 = _t93 * _t76;
            _t104 = _t93 * _t80;
            _t105 = _t93 * _t79;
        } else {
            _t103 = _t87;
            _t104 = _t86;
            _t105 = _t88;
        }
        return slerp_degenerate_s339548db_3_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t66, _t67, _t68, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), _t103, _t104, _t105);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_2_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91, float _t93) {
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t103, _t104, _t105;
        if (_t91 > 0.0f) {
            _t103 = _t93 * _t76;
            _t104 = _t93 * _t80;
            _t105 = _t93 * _t79;
        } else {
            _t103 = _t87;
            _t104 = _t86;
            _t105 = _t88;
        }
        return slerp_degenerate_s339548db_3_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t66, _t67, _t68, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), _t103, _t104, _t105);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_3_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t66, float _t67, float _t68, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (java.lang.Math.fma(_t66, _t66, java.lang.Math.fma(_t68, _t68, _t67 * _t67)) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t86, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t88, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t87, _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t104, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t105, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t103, _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t101, _t104, _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t101, _t105, _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t101, _t103, _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s339548db_3_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t66, float _t67, float _t68, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t66 * _t66 + (_t68 * _t68 + _t67 * _t67) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t101 * _t86 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t88 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t87 + _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = (_t101 * _t104 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t105 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t103 + _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t101 * _t104 + _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = (_t101 * _t105 + _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = (_t101 * _t103 + _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = _otherz * _t1;
        float _t10 = _otherx * _t1;
        float _t11 = _othery * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t10, _t10, _t11 * _t11));
        float _t36 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_s83a862c0_1_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, 1.0f / (float) java.lang.Math.sqrt(_t35), _t41, _t41 * _t12);
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = _otherz * _t1;
        float _t10 = _otherx * _t1;
        float _t11 = _othery * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = _t9 * _t9 + (_t10 * _t10 + _t11 * _t11);
        float _t36 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_s83a862c0_1_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, 1.0f / (float) java.lang.Math.sqrt(_t35), _t41, _t41 * _t12);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_fma(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42) {
        float _t43 = _t41 * _t13;
        float _t44 = _t41 * _t14;
        float _t60 = _t40 / _t36;
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = java.lang.Math.fma(_t13, _t24, _t14 * _t25) * _t60;
        float _t67 = java.lang.Math.fma(_t13, _t26, -_t12 * _t25) * _t60;
        float _t68 = java.lang.Math.fma(-_t12, _t24, -(_t14 * _t26)) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        return slerp_degenerate_s83a862c0_1_fma_se1e4a84_1(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, _t16_inv, _t35, _t36, _t40, _t41, _t42, _t43, _t44, _t64, _t65, _t69, _t66, _t67, _t68, _t72, _t66 * _t72, _t67 * _t72, _t68 * _t72, 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t65, _t65, java.lang.Math.fma(_t69, _t69, _t64 * _t64))));
    }

    /** Piece 2 of {@code slerp_degenerate_s83a862c0_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_fma_se1e4a84_1(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t64, float _t65, float _t69, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t85) {
        return slerp_degenerate_s83a862c0_2_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), java.lang.Math.fma(_t9, _t12, java.lang.Math.fma(_t10, _t13, _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t80, _t80, _t79 * _t79)));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_mulAdd(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42) {
        float _t43 = _t41 * _t13;
        float _t44 = _t41 * _t14;
        float _t60 = _t40 / _t36;
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = (_t13 * _t24 + _t14 * _t25) * _t60;
        float _t67 = (_t13 * _t26 - _t12 * _t25) * _t60;
        float _t68 = (-_t12 * _t24 - _t14 * _t26) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(_t65 * _t65 + (_t69 * _t69 + _t64 * _t64));
        return slerp_degenerate_s83a862c0_2_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), (_t9 * _t12 + (_t10 * _t13 + _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t76 * _t76 + (_t80 * _t80 + _t79 * _t79));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_2_fma(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91) {
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(_t91);
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t103, _t104, _t105;
        if (_t91 > 0.0f) {
            _t103 = _t93 * _t76;
            _t104 = _t93 * _t80;
            _t105 = _t93 * _t79;
        } else {
            _t103 = _t87;
            _t104 = _t86;
            _t105 = _t88;
        }
        return slerp_degenerate_s83a862c0_3_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t66, _t67, _t68, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), _t103, _t104, _t105);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_2_mulAdd(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91) {
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(_t91);
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t103, _t104, _t105;
        if (_t91 > 0.0f) {
            _t103 = _t93 * _t76;
            _t104 = _t93 * _t80;
            _t105 = _t93 * _t79;
        } else {
            _t103 = _t87;
            _t104 = _t86;
            _t105 = _t88;
        }
        return slerp_degenerate_s83a862c0_3_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t66, _t67, _t68, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), _t103, _t104, _t105);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_3_fma(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t66, float _t67, float _t68, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (java.lang.Math.fma(_t66, _t66, java.lang.Math.fma(_t68, _t68, _t67 * _t67)) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t86, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t88, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t87, _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t104, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t105, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t103, _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t101, _t104, _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t101, _t105, _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t101, _t103, _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_3_mulAdd(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t66, float _t67, float _t68, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t66 * _t66 + (_t68 * _t68 + _t67 * _t67) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t101 * _t86 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t88 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t87 + _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = (_t101 * _t104 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t105 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t103 + _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t101 * _t104 + _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = (_t101 * _t105 + _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = (_t101 * _t103 + _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float t, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = otherZ * _t1;
        float _t10 = otherX * _t1;
        float _t11 = otherY * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t10, _t10, _t11 * _t11));
        float _t36 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_sb843d981_1_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, _t40, _t41, _t41 * _t12, _t41 * _t13, _t41 * _t14, _t40 / _t36);
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = otherZ * _t1;
        float _t10 = otherX * _t1;
        float _t11 = otherY * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = _t9 * _t9 + (_t10 * _t10 + _t11 * _t11);
        float _t36 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_sb843d981_1_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, _t40, _t41, _t41 * _t12, _t41 * _t13, _t41 * _t14, _t40 / _t36);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_1_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t60) {
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = java.lang.Math.fma(_t13, _t24, _t14 * _t25) * _t60;
        float _t67 = java.lang.Math.fma(_t13, _t26, -_t12 * _t25) * _t60;
        float _t68 = java.lang.Math.fma(-_t12, _t24, -(_t14 * _t26)) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t65, _t65, java.lang.Math.fma(_t69, _t69, _t64 * _t64)));
        float _t91 = java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t80, _t80, _t79 * _t79));
        return slerp_degenerate_sb843d981_2_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), java.lang.Math.fma(_t9, _t12, java.lang.Math.fma(_t10, _t13, _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t91, 1.0f / (float) java.lang.Math.sqrt(_t91));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t60) {
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = (_t13 * _t24 + _t14 * _t25) * _t60;
        float _t67 = (_t13 * _t26 - _t12 * _t25) * _t60;
        float _t68 = (-_t12 * _t24 - _t14 * _t26) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(_t65 * _t65 + (_t69 * _t69 + _t64 * _t64));
        float _t91 = _t76 * _t76 + (_t80 * _t80 + _t79 * _t79);
        return slerp_degenerate_sb843d981_2_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), (_t9 * _t12 + (_t10 * _t13 + _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t91, 1.0f / (float) java.lang.Math.sqrt(_t91));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_2_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91, float _t93) {
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t104, _t105, _t106;
        if (_t91 > 0.0f) {
            _t104 = _t93 * _t76;
            _t105 = _t93 * _t80;
            _t106 = _t93 * _t79;
        } else {
            _t104 = _t87;
            _t105 = _t86;
            _t106 = _t88;
        }
        return slerp_degenerate_sb843d981_3_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), epsilon == 0.0f ? _t91 : java.lang.Math.fma(_t66, _t66, java.lang.Math.fma(_t68, _t68, _t67 * _t67)), _t104, _t105, _t106);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_2_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91, float _t93) {
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t104, _t105, _t106;
        if (_t91 > 0.0f) {
            _t104 = _t93 * _t76;
            _t105 = _t93 * _t80;
            _t106 = _t93 * _t79;
        } else {
            _t104 = _t87;
            _t105 = _t86;
            _t106 = _t88;
        }
        return slerp_degenerate_sb843d981_3_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), epsilon == 0.0f ? _t91 : _t66 * _t66 + (_t68 * _t68 + _t67 * _t67), _t104, _t105, _t106);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_3_fma(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105, float _t106) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t103 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t86, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t88, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t87, _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t105, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t106, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t104, _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t101, _t105, _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t101, _t106, _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t101, _t104, _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sb843d981_3_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float otherZ, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105, float _t106) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t103 <= epsilon) {
                    dest[destOffset] = (_t101 * _t86 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t88 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t87 + _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = (_t101 * _t105 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t106 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t104 + _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t101 * _t105 + _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = (_t101 * _t106 + _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = (_t101 * _t104 + _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = _otherz * _t1;
        float _t10 = _otherx * _t1;
        float _t11 = _othery * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t36 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        return slerp_degenerate_s7a9a112c_1(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, Math.min(_t2, _t1), java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t10, _t10, _t11 * _t11)), _t36, 1.0f / (float) java.lang.Math.sqrt(_t36));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s7a9a112c_1(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t35, float _t36, float _t41) {
        return slerp_degenerate_sa94ca514_1_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, 1.0f / (float) java.lang.Math.sqrt(_t35), _t41, _t41 * _t12);
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t9 = _otherz * _t1;
        float _t10 = _otherx * _t1;
        float _t11 = _othery * _t1;
        float _t12 = _selfz * _t2;
        float _t13 = _selfx * _t2;
        float _t14 = _selfy * _t2;
        float _t16 = Math.min(_t2, _t1);
        float _t35 = _t9 * _t9 + (_t10 * _t10 + _t11 * _t11);
        float _t36 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t41 = 1.0f / (float) java.lang.Math.sqrt(_t36);
        return slerp_degenerate_sa94ca514_1_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, 1.0f / _t16, (float) ((double) _t13 * _t9 - (double) _t12 * _t10 + 0.0), (float) ((double) _t14 * _t9 - (double) _t12 * _t11 + 0.0), (float) ((double) _t13 * _t11 - (double) _t14 * _t10 + 0.0), _t35, _t36, 1.0f / (float) java.lang.Math.sqrt(_t35), _t41, _t41 * _t12);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42) {
        float _t43 = _t41 * _t13;
        float _t44 = _t41 * _t14;
        float _t60 = _t40 / _t36;
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = java.lang.Math.fma(_t13, _t24, _t14 * _t25) * _t60;
        float _t67 = java.lang.Math.fma(_t13, _t26, -_t12 * _t25) * _t60;
        float _t68 = java.lang.Math.fma(-_t12, _t24, -(_t14 * _t26)) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        return slerp_degenerate_sa94ca514_1_fma_s76e6ab15_1(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t1, _t2, _t9, _t10, _t11, _t12, _t13, _t14, _t16, _t16_inv, _t35, _t36, _t40, _t41, _t42, _t43, _t44, _t64, _t65, _t69, _t66, _t67, _t68, _t72, _t66 * _t72, _t67 * _t72, _t68 * _t72, 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t65, _t65, java.lang.Math.fma(_t69, _t69, _t64 * _t64))));
    }

    /** Piece 2 of {@code slerp_degenerate_sa94ca514_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_fma_s76e6ab15_1(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t35, float _t36, float _t40, float _t41, float _t42, float _t43, float _t44, float _t64, float _t65, float _t69, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t85) {
        return slerp_degenerate_sa94ca514_2_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), java.lang.Math.fma(_t9, _t12, java.lang.Math.fma(_t10, _t13, _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t80, _t80, _t79 * _t79)));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t1, float _t2, float _t9, float _t10, float _t11, float _t12, float _t13, float _t14, float _t16, float _t16_inv, float _t24, float _t25, float _t26, float _t35, float _t36, float _t40, float _t41, float _t42) {
        float _t43 = _t41 * _t13;
        float _t44 = _t41 * _t14;
        float _t60 = _t40 / _t36;
        float _t64, _t65, _t69;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t43)) {
            _t64 = _t44;
            _t65 = 0.0f;
            _t69 = -_t43;
        } else {
            _t64 = 0.0f;
            _t65 = -_t44;
            _t69 = _t42;
        }
        float _t66 = (_t13 * _t24 + _t14 * _t25) * _t60;
        float _t67 = (_t13 * _t26 - _t12 * _t25) * _t60;
        float _t68 = (-_t12 * _t24 - _t14 * _t26) * _t60;
        float _t72 = unitScale(_t68, _t67, _t66);
        float _t76 = _t66 * _t72;
        float _t79 = _t67 * _t72;
        float _t80 = _t68 * _t72;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(_t65 * _t65 + (_t69 * _t69 + _t64 * _t64));
        return slerp_degenerate_sa94ca514_2_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, t * (float) java.lang.Math.sqrt(_t35) * (_t16 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t36) * (_t16 / _t2), (_t9 * _t12 + (_t10 * _t13 + _t11 * _t14)) * _t40 * _t41, _t66, _t67, _t68, _t72, _t76, _t79, _t80, _t85 * _t64, _t85 * _t65, _t85 * _t69, _t76 * _t76 + (_t80 * _t80 + _t79 * _t79));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_2_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91) {
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(_t91);
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t104, _t105, _t106;
        if (_t91 > 0.0f) {
            _t104 = _t93 * _t76;
            _t105 = _t93 * _t80;
            _t106 = _t93 * _t79;
        } else {
            _t104 = _t87;
            _t105 = _t86;
            _t106 = _t88;
        }
        return slerp_degenerate_sa94ca514_3_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), epsilon == 0.0f ? _t91 : java.lang.Math.fma(_t66, _t66, java.lang.Math.fma(_t68, _t68, _t67 * _t67)), _t104, _t105, _t106);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_2_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t62, float _t63, float _t66, float _t67, float _t68, float _t72, float _t76, float _t79, float _t80, float _t86, float _t87, float _t88, float _t91) {
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(_t91);
        float _t95 = t * Math.atan2((float) java.lang.Math.sqrt(_t91), _t63 * _t72);
        float _t104, _t105, _t106;
        if (_t91 > 0.0f) {
            _t104 = _t93 * _t76;
            _t105 = _t93 * _t80;
            _t106 = _t93 * _t79;
        } else {
            _t104 = _t87;
            _t105 = _t86;
            _t106 = _t88;
        }
        return slerp_degenerate_sa94ca514_3_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t63, _t86, _t87, _t88, _t62 * Math.sinWithCos(_t95), _t62 * Math.cosWithSin(_t95), epsilon == 0.0f ? _t91 : _t66 * _t66 + (_t68 * _t68 + _t67 * _t67), _t104, _t105, _t106);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_3_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105, float _t106) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t103 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t86, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t88, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t87, _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t101, _t105, _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t101, _t106, _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t101, _t104, _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t101, _t105, _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t101, _t106, _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t101, _t104, _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_3_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _selfz, float _otherx, float _othery, float _otherz, float _t16_inv, float _t35, float _t36, float _t42, float _t43, float _t44, float _t63, float _t86, float _t87, float _t88, float _t101, float _t102, float _t103, float _t104, float _t105, float _t106) {
        if (_t35 * _t36 > 0.0f) {
            if (_t63 < 0.0f) {
                if (_t103 <= epsilon) {
                    dest[destOffset] = (_t101 * _t86 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t88 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t87 + _t102 * _t42) * _t16_inv;
                } else {
                    dest[destOffset] = (_t101 * _t105 + _t102 * _t43) * _t16_inv;
                    dest[destOffset + 1] = (_t101 * _t106 + _t102 * _t44) * _t16_inv;
                    dest[destOffset + 2] = (_t101 * _t104 + _t102 * _t42) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t101 * _t105 + _t102 * _t43) * _t16_inv;
                dest[destOffset + 1] = (_t101 * _t106 + _t102 * _t44) * _t16_inv;
                dest[destOffset + 2] = (_t101 * _t104 + _t102 * _t42) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
        }
        return dest;
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float otherX, float otherY, float otherZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t0 = unitScale(otherX, otherY, otherZ);
        float _t1 = unitScale(_selfx, _selfy, _selfz);
        float _t8 = otherZ * _t0;
        float _t9 = _selfy * _t1;
        float _t10 = otherY * _t0;
        float _t11 = _selfz * _t1;
        float _t12 = _selfx * _t1;
        float _t13 = otherX * _t0;
        float _t17 = _t10 * -_t11;
        float _t18 = -(_t13 * _t9);
        float _t19 = _t13 * -_t11;
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t8, _t12, _t19) - java.lang.Math.fma(_t13, _t11, _t19);
        float _t29 = unitScale(_t27, _t28, _t26);
        float _t33 = _t26 * _t29;
        float _t34 = _t27 * _t29;
        float _t35 = _t28 * _t29;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t8, _t11, java.lang.Math.fma(_t13, _t12, _t10 * _t9)) * _t29);
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float otherX, float otherY, float otherZ) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t0 = unitScale(otherX, otherY, otherZ);
        float _t1 = unitScale(_selfx, _selfy, _selfz);
        float _t8 = otherZ * _t0;
        float _t9 = _selfy * _t1;
        float _t10 = otherY * _t0;
        float _t11 = _selfz * _t1;
        float _t12 = _selfx * _t1;
        float _t13 = otherX * _t0;
        float _t17 = _t10 * -_t11;
        float _t18 = -(_t13 * _t9);
        float _t19 = _t13 * -_t11;
        float _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        float _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        float _t28 = _t8 * _t12 + _t19 - (_t13 * _t11 + _t19);
        float _t29 = unitScale(_t27, _t28, _t26);
        float _t33 = _t26 * _t29;
        float _t34 = _t27 * _t29;
        float _t35 = _t28 * _t29;
        return Math.atan2((float) java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t8 * _t11 + (_t13 * _t12 + _t10 * _t9)) * _t29);
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t0 = unitScale(_otherx, _othery, _otherz);
        float _t1 = unitScale(_selfx, _selfy, _selfz);
        float _t8 = _otherz * _t0;
        float _t9 = _selfy * _t1;
        float _t10 = _othery * _t0;
        float _t11 = _selfz * _t1;
        float _t12 = _selfx * _t1;
        float _t13 = _otherx * _t0;
        float _t17 = _t10 * -_t11;
        float _t18 = -(_t13 * _t9);
        float _t19 = _t13 * -_t11;
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t8, _t12, _t19) - java.lang.Math.fma(_t13, _t11, _t19);
        float _t29 = unitScale(_t27, _t28, _t26);
        float _t33 = _t26 * _t29;
        float _t34 = _t27 * _t29;
        float _t35 = _t28 * _t29;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t8, _t11, java.lang.Math.fma(_t13, _t12, _t10 * _t9)) * _t29);
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _t0 = unitScale(_otherx, _othery, _otherz);
        float _t1 = unitScale(_selfx, _selfy, _selfz);
        float _t8 = _otherz * _t0;
        float _t9 = _selfy * _t1;
        float _t10 = _othery * _t0;
        float _t11 = _selfz * _t1;
        float _t12 = _selfx * _t1;
        float _t13 = _otherx * _t0;
        float _t17 = _t10 * -_t11;
        float _t18 = -(_t13 * _t9);
        float _t19 = _t13 * -_t11;
        float _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        float _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        float _t28 = _t8 * _t12 + _t19 - (_t13 * _t11 + _t19);
        float _t29 = unitScale(_t27, _t28, _t26);
        float _t33 = _t26 * _t29;
        float _t34 = _t27 * _t29;
        float _t35 = _t28 * _t29;
        return Math.atan2((float) java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t8 * _t11 + (_t13 * _t12 + _t10 * _t9)) * _t29);
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float normalX, float normalY, float normalZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t0 = unitScale(normalX, normalY, normalZ);
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t13 = otherY * _t1;
        float _t14 = _selfx * _t2;
        float _t15 = otherX * _t1;
        float _t16 = _selfy * _t2;
        float _t17 = otherZ * _t1;
        float _t18 = _selfz * _t2;
        float _t25 = -(_t15 * _t16);
        float _t26 = -(_t13 * _t18);
        float _t27 = -(_t17 * _t14);
        float _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        float _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        float _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        float _t39 = unitScale(_t37, _t38, _t36);
        float _t45 = _t36 * _t39;
        float _t46 = _t37 * _t39;
        float _t47 = _t38 * _t39;
        return orientedAngle_degenerate_sb63a3024_1_fma(normalX, normalY, normalZ, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, java.lang.Math.fma(normalZ * _t0, _t45, java.lang.Math.fma(normalX * _t0, _t46, normalY * _t0 * _t47)));
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float orientedAngle_degenerate_mulAdd(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float normalX, float normalY, float normalZ) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t0 = unitScale(normalX, normalY, normalZ);
        float _t1 = unitScale(otherX, otherY, otherZ);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t13 = otherY * _t1;
        float _t14 = _selfx * _t2;
        float _t15 = otherX * _t1;
        float _t16 = _selfy * _t2;
        float _t17 = otherZ * _t1;
        float _t18 = _selfz * _t2;
        float _t25 = -(_t15 * _t16);
        float _t26 = -(_t13 * _t18);
        float _t27 = -(_t17 * _t14);
        float _t36 = _t13 * _t14 + _t25 - (_t15 * _t16 + _t25);
        float _t37 = _t17 * _t16 + _t26 - (_t13 * _t18 + _t26);
        float _t38 = _t15 * _t18 + _t27 - (_t17 * _t14 + _t27);
        float _t39 = unitScale(_t37, _t38, _t36);
        float _t45 = _t36 * _t39;
        float _t46 = _t37 * _t39;
        float _t47 = _t38 * _t39;
        return orientedAngle_degenerate_sb63a3024_1_mulAdd(normalX, normalY, normalZ, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, normalZ * _t0 * _t45 + (normalX * _t0 * _t46 + normalY * _t0 * _t47));
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static float orientedAngle_degenerate_sb63a3024_1_fma(float normalX, float normalY, float normalZ, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t39, float _t45, float _t46, float _t47, float _t51) {
        float _t55 = Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0f ? _t51 : java.lang.Math.fma(normalZ, _t45, java.lang.Math.fma(normalX, _t46, normalY * _t47))) < 0.0f ? -_t55 : _t55;
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static float orientedAngle_degenerate_sb63a3024_1_mulAdd(float normalX, float normalY, float normalZ, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t39, float _t45, float _t46, float _t47, float _t51) {
        float _t55 = Math.atan2((float) java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0f ? _t51 : normalZ * _t45 + (normalX * _t46 + normalY * _t47)) < 0.0f ? -_t55 : _t55;
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float[] other, int otherOffset, float[] normal, int normalOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, other, otherOffset, normal, normalOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _normalz = normal[normalOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t13 = _othery * _t1;
        float _t14 = _selfx * _t2;
        float _t15 = _otherx * _t1;
        float _t16 = _selfy * _t2;
        float _t17 = _otherz * _t1;
        float _t18 = _selfz * _t2;
        float _t25 = -(_t15 * _t16);
        float _t26 = -(_t13 * _t18);
        float _t27 = -(_t17 * _t14);
        float _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        float _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        float _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        float _t39 = unitScale(_t37, _t38, _t36);
        return orientedAngle_degenerate_s73e6e621_1_fma(_normalx, _normaly, _normalz, unitScale(_normalx, _normaly, _normalz), _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t36 * _t39, _t37 * _t39, _t38 * _t39);
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float orientedAngle_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset, float[] normal, int normalOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _normalz = normal[normalOffset + 2];
        float _t1 = unitScale(_otherx, _othery, _otherz);
        float _t2 = unitScale(_selfx, _selfy, _selfz);
        float _t13 = _othery * _t1;
        float _t14 = _selfx * _t2;
        float _t15 = _otherx * _t1;
        float _t16 = _selfy * _t2;
        float _t17 = _otherz * _t1;
        float _t18 = _selfz * _t2;
        float _t25 = -(_t15 * _t16);
        float _t26 = -(_t13 * _t18);
        float _t27 = -(_t17 * _t14);
        float _t36 = _t13 * _t14 + _t25 - (_t15 * _t16 + _t25);
        float _t37 = _t17 * _t16 + _t26 - (_t13 * _t18 + _t26);
        float _t38 = _t15 * _t18 + _t27 - (_t17 * _t14 + _t27);
        float _t39 = unitScale(_t37, _t38, _t36);
        return orientedAngle_degenerate_s73e6e621_1_mulAdd(_normalx, _normaly, _normalz, unitScale(_normalx, _normaly, _normalz), _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t36 * _t39, _t37 * _t39, _t38 * _t39);
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static float orientedAngle_degenerate_s73e6e621_1_fma(float _normalx, float _normaly, float _normalz, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t39, float _t45, float _t46, float _t47) {
        float _t51 = java.lang.Math.fma(_normalz * _t0, _t45, java.lang.Math.fma(_normalx * _t0, _t46, _normaly * _t0 * _t47));
        float _t55 = Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0f ? _t51 : java.lang.Math.fma(_normalz, _t45, java.lang.Math.fma(_normalx, _t46, _normaly * _t47))) < 0.0f ? -_t55 : _t55;
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static float orientedAngle_degenerate_s73e6e621_1_mulAdd(float _normalx, float _normaly, float _normalz, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t39, float _t45, float _t46, float _t47) {
        float _t51 = _normalz * _t0 * _t45 + (_normalx * _t0 * _t46 + _normaly * _t0 * _t47);
        float _t55 = Math.atan2((float) java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0f ? _t51 : _normalz * _t45 + (_normalx * _t46 + _normaly * _t47)) < 0.0f ? -_t55 : _t55;
    }

    public static float[] triangleNormal_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p2X, float p2Y, float p2Z) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t20 = Math.min(8.507059E37f, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X))), java.lang.Math.abs(Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z))))) * 1.1529215E18f);
        float _t30 = _selfy * _t20;
        float _t31 = p1Y * _t20;
        float _t32 = p2Y * _t20;
        float _t33 = _selfz * _t20;
        float _t34 = p1Z * _t20;
        float _t35 = p2Z * _t20;
        float _t36 = _selfx * _t20;
        float _t37 = p1X * _t20;
        float _t38 = p2X * _t20;
        float _t39 = (float) detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0f, 1.0f, 1.0f);
        float _t40 = (float) detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0f, 1.0f, 1.0f);
        float _t41 = (float) detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0f, 1.0f, 1.0f);
        float _t42 = unitScale(_t39, _t40, _t41);
        return triangleNormal_degenerate_sc0703c02_1_fma(dest, destOffset, _t42 * _t41, _t42 * _t39, _t42 * _t40);
    }

    /** {@code triangleNormal_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] triangleNormal_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p2X, float p2Y, float p2Z) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t20 = Math.min(8.507059E37f, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X))), java.lang.Math.abs(Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z))))) * 1.1529215E18f);
        float _t30 = _selfy * _t20;
        float _t31 = p1Y * _t20;
        float _t32 = p2Y * _t20;
        float _t33 = _selfz * _t20;
        float _t34 = p1Z * _t20;
        float _t35 = p2Z * _t20;
        float _t36 = _selfx * _t20;
        float _t37 = p1X * _t20;
        float _t38 = p2X * _t20;
        float _t39 = (float) detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0f, 1.0f, 1.0f);
        float _t40 = (float) detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0f, 1.0f, 1.0f);
        float _t41 = (float) detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0f, 1.0f, 1.0f);
        float _t42 = unitScale(_t39, _t40, _t41);
        return triangleNormal_degenerate_sc0703c02_1_mulAdd(dest, destOffset, _t42 * _t41, _t42 * _t39, _t42 * _t40);
    }

    /** Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] triangleNormal_degenerate_sc0703c02_1_fma(float[] dest, int destOffset, float _t46, float _t47, float _t48) {
        float _t51 = java.lang.Math.fma(_t46, _t46, java.lang.Math.fma(_t47, _t47, _t48 * _t48));
        float _t52 = 1.0f / (float) java.lang.Math.sqrt(_t51);
        if (_t51 != 0.0f) {
            dest[destOffset] = _t52 * _t47;
            dest[destOffset + 1] = _t52 * _t48;
            dest[destOffset + 2] = _t52 * _t46;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] triangleNormal_degenerate_sc0703c02_1_mulAdd(float[] dest, int destOffset, float _t46, float _t47, float _t48) {
        float _t51 = _t46 * _t46 + (_t47 * _t47 + _t48 * _t48);
        float _t52 = 1.0f / (float) java.lang.Math.sqrt(_t51);
        if (_t51 != 0.0f) {
            dest[destOffset] = _t52 * _t47;
            dest[destOffset + 1] = _t52 * _t48;
            dest[destOffset + 2] = _t52 * _t46;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] triangleNormal_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _t20 = Math.min(8.507059E37f, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x))), java.lang.Math.abs(Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z))))) * 1.1529215E18f);
        float _t30 = _selfy * _t20;
        float _t31 = _p1y * _t20;
        float _t32 = _p2y * _t20;
        float _t33 = _selfz * _t20;
        float _t34 = _p1z * _t20;
        float _t35 = _p2z * _t20;
        return triangleNormal_degenerate_s1fd73457_1_fma(dest, destOffset, _t30, _t31, _t32, _t33, _t34, _t35, _selfx * _t20, _p1x * _t20, _p2x * _t20, (float) detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0f, 1.0f, 1.0f));
    }

    /** {@code triangleNormal_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] triangleNormal_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _t20 = Math.min(8.507059E37f, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x))), java.lang.Math.abs(Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z))))) * 1.1529215E18f);
        float _t30 = _selfy * _t20;
        float _t31 = _p1y * _t20;
        float _t32 = _p2y * _t20;
        float _t33 = _selfz * _t20;
        float _t34 = _p1z * _t20;
        float _t35 = _p2z * _t20;
        return triangleNormal_degenerate_s1fd73457_1_mulAdd(dest, destOffset, _t30, _t31, _t32, _t33, _t34, _t35, _selfx * _t20, _p1x * _t20, _p2x * _t20, (float) detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0f, 1.0f, 1.0f));
    }

    /** Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] triangleNormal_degenerate_s1fd73457_1_fma(float[] dest, int destOffset, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39) {
        float _t40 = (float) detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0f, 1.0f, 1.0f);
        float _t41 = (float) detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0f, 1.0f, 1.0f);
        float _t42 = unitScale(_t39, _t40, _t41);
        float _t46 = _t42 * _t41;
        float _t47 = _t42 * _t39;
        float _t48 = _t42 * _t40;
        float _t51 = java.lang.Math.fma(_t46, _t46, java.lang.Math.fma(_t47, _t47, _t48 * _t48));
        float _t52 = 1.0f / (float) java.lang.Math.sqrt(_t51);
        if (_t51 != 0.0f) {
            dest[destOffset] = _t52 * _t47;
            dest[destOffset + 1] = _t52 * _t48;
            dest[destOffset + 2] = _t52 * _t46;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] triangleNormal_degenerate_s1fd73457_1_mulAdd(float[] dest, int destOffset, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39) {
        float _t40 = (float) detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0f, 1.0f, 1.0f);
        float _t41 = (float) detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0f, 1.0f, 1.0f);
        float _t42 = unitScale(_t39, _t40, _t41);
        float _t46 = _t42 * _t41;
        float _t47 = _t42 * _t39;
        float _t48 = _t42 * _t40;
        float _t51 = _t46 * _t46 + (_t47 * _t47 + _t48 * _t48);
        float _t52 = 1.0f / (float) java.lang.Math.sqrt(_t51);
        if (_t51 != 0.0f) {
            dest[destOffset] = _t52 * _t47;
            dest[destOffset + 1] = _t52 * _t48;
            dest[destOffset + 2] = _t52 * _t46;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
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
