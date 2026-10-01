// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float2Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float2Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float2OpsKernelsArray {
    private Float2OpsKernelsArray() {}

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t1 = unitScale(otherX, otherY, otherX);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = otherX * _t1;
        float _t8 = otherY * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t21 = java.lang.Math.fma(_t9, _t9, _t10 * _t10);
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        float _t48 = unitScale(_t46, _t45, _t46);
        return slerp_degenerate_s962af6d5_1_fma(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, java.lang.Math.fma(_t7, _t9, _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, _t48, _t45 * _t48, -(_t44 * _t48));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t1 = unitScale(otherX, otherY, otherX);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = otherX * _t1;
        float _t8 = otherY * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = _t7 * _t7 + _t8 * _t8;
        float _t21 = _t9 * _t9 + _t10 * _t10;
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        float _t48 = unitScale(_t46, _t45, _t46);
        return slerp_degenerate_s962af6d5_1_mulAdd(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, (_t7 * _t9 + _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, _t48, _t45 * _t48, -(_t44 * _t48));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s962af6d5_1_fma(float[] dest, int destOffset, float otherX, float otherY, float t, float _selfx, float _selfy, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48, float _t55, float _t56) {
        float _t58 = java.lang.Math.fma(_t56, _t56, _t55 * _t55);
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t67 = _t43 * Math.sinWithCos(_t62);
        float _t68 = _t43 * Math.cosWithSin(_t62);
        float _t69, _t70;
        if (_t58 > 0.0f) {
            _t69 = _t60 * _t55;
            _t70 = _t60 * _t56;
        } else {
            _t69 = _t30;
            _t70 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (java.lang.Math.fma(_t45, _t45, _t44 * _t44) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t67, _t31, _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t67, _t30, _t68 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t67, _t70, _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t67, _t69, _t68 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t67, _t70, _t68 * _t30) * _t11_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t67, _t69, _t68 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s962af6d5_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float t, float _selfx, float _selfy, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48, float _t55, float _t56) {
        float _t58 = _t56 * _t56 + _t55 * _t55;
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t67 = _t43 * Math.sinWithCos(_t62);
        float _t68 = _t43 * Math.cosWithSin(_t62);
        float _t69, _t70;
        if (_t58 > 0.0f) {
            _t69 = _t60 * _t55;
            _t70 = _t60 * _t56;
        } else {
            _t69 = _t30;
            _t70 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t45 * _t45 + _t44 * _t44 <= 1.4551915E-11f) {
                    dest[destOffset] = (_t67 * _t31 + _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t67 * _t30 + _t68 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = (_t67 * _t70 + _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t67 * _t69 + _t68 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = (_t67 * _t70 + _t68 * _t30) * _t11_inv;
                dest[destOffset + 1] = (_t67 * _t69 + _t68 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t1 = unitScale(_otherx, _othery, _otherx);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = _otherx * _t1;
        float _t8 = _othery * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t21 = java.lang.Math.fma(_t9, _t9, _t10 * _t10);
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        return slerp_degenerate_s83a862c0_1_fma(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, java.lang.Math.fma(_t7, _t9, _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, unitScale(_t46, _t45, _t46));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t1 = unitScale(_otherx, _othery, _otherx);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = _otherx * _t1;
        float _t8 = _othery * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = _t7 * _t7 + _t8 * _t8;
        float _t21 = _t9 * _t9 + _t10 * _t10;
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        return slerp_degenerate_s83a862c0_1_mulAdd(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, (_t7 * _t9 + _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, unitScale(_t46, _t45, _t46));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_fma(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48) {
        float _t55 = _t45 * _t48;
        float _t56 = -(_t44 * _t48);
        float _t58 = java.lang.Math.fma(_t56, _t56, _t55 * _t55);
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t67 = _t43 * Math.sinWithCos(_t62);
        float _t68 = _t43 * Math.cosWithSin(_t62);
        float _t69, _t70;
        if (_t58 > 0.0f) {
            _t69 = _t60 * _t55;
            _t70 = _t60 * _t56;
        } else {
            _t69 = _t30;
            _t70 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (java.lang.Math.fma(_t45, _t45, _t44 * _t44) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t67, _t31, _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t67, _t30, _t68 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t67, _t70, _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t67, _t69, _t68 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t67, _t70, _t68 * _t30) * _t11_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t67, _t69, _t68 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_mulAdd(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48) {
        float _t55 = _t45 * _t48;
        float _t56 = -(_t44 * _t48);
        float _t58 = _t56 * _t56 + _t55 * _t55;
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t67 = _t43 * Math.sinWithCos(_t62);
        float _t68 = _t43 * Math.cosWithSin(_t62);
        float _t69, _t70;
        if (_t58 > 0.0f) {
            _t69 = _t60 * _t55;
            _t70 = _t60 * _t56;
        } else {
            _t69 = _t30;
            _t70 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t45 * _t45 + _t44 * _t44 <= 1.4551915E-11f) {
                    dest[destOffset] = (_t67 * _t31 + _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t67 * _t30 + _t68 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = (_t67 * _t70 + _t68 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t67 * _t69 + _t68 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = (_t67 * _t70 + _t68 * _t30) * _t11_inv;
                dest[destOffset + 1] = (_t67 * _t69 + _t68 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t1 = unitScale(otherX, otherY, otherX);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = otherX * _t1;
        float _t8 = otherY * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t20 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t21 = java.lang.Math.fma(_t9, _t9, _t10 * _t10);
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        return slerp_degenerate_s9d41201b_1(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, _t1, _t2, _t7, _t8, _t9, _t10, Math.min(_t2, _t1), _t20, _t21, _t25, _t26, _t26 * _t10, _t44, _t45, unitScale(_t46, _t45, _t46));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s9d41201b_1(float[] dest, int destOffset, float otherX, float otherY, float t, float epsilon, float _selfx, float _selfy, float _t1, float _t2, float _t7, float _t8, float _t9, float _t10, float _t11, float _t20, float _t21, float _t25, float _t26, float _t29, float _t44, float _t45, float _t48) {
        return slerp_degenerate_s12dd52db_1_fma(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, java.lang.Math.fma(_t7, _t9, _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, _t48, _t45 * _t48, -(_t44 * _t48));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t1 = unitScale(otherX, otherY, otherX);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = otherX * _t1;
        float _t8 = otherY * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = _t7 * _t7 + _t8 * _t8;
        float _t21 = _t9 * _t9 + _t10 * _t10;
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        float _t48 = unitScale(_t46, _t45, _t46);
        return slerp_degenerate_s12dd52db_1_mulAdd(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, (_t7 * _t9 + _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, _t48, _t45 * _t48, -(_t44 * _t48));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s12dd52db_1_fma(float[] dest, int destOffset, float otherX, float otherY, float t, float epsilon, float _selfx, float _selfy, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48, float _t55, float _t56) {
        float _t58 = java.lang.Math.fma(_t56, _t56, _t55 * _t55);
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t65 = epsilon == 0.0f ? _t58 : java.lang.Math.fma(_t45, _t45, _t44 * _t44);
        float _t68 = _t43 * Math.sinWithCos(_t62);
        float _t69 = _t43 * Math.cosWithSin(_t62);
        float _t70, _t71;
        if (_t58 > 0.0f) {
            _t70 = _t60 * _t55;
            _t71 = _t60 * _t56;
        } else {
            _t70 = _t30;
            _t71 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t65 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t68, _t31, _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t68, _t30, _t69 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t68, _t71, _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t68, _t70, _t69 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t68, _t71, _t69 * _t30) * _t11_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t68, _t70, _t69 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s12dd52db_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float t, float epsilon, float _selfx, float _selfy, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48, float _t55, float _t56) {
        float _t58 = _t56 * _t56 + _t55 * _t55;
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t65 = epsilon == 0.0f ? _t58 : _t45 * _t45 + _t44 * _t44;
        float _t68 = _t43 * Math.sinWithCos(_t62);
        float _t69 = _t43 * Math.cosWithSin(_t62);
        float _t70, _t71;
        if (_t58 > 0.0f) {
            _t70 = _t60 * _t55;
            _t71 = _t60 * _t56;
        } else {
            _t70 = _t30;
            _t71 = _t31;
        }
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t65 <= epsilon) {
                    dest[destOffset] = (_t68 * _t31 + _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t68 * _t30 + _t69 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = (_t68 * _t71 + _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t68 * _t70 + _t69 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = (_t68 * _t71 + _t69 * _t30) * _t11_inv;
                dest[destOffset + 1] = (_t68 * _t70 + _t69 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t1 = unitScale(_otherx, _othery, _otherx);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = _otherx * _t1;
        float _t8 = _othery * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t20 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t21 = java.lang.Math.fma(_t9, _t9, _t10 * _t10);
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        return slerp_degenerate_s7a9a112c_1(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t1, _t2, _t7, _t8, _t9, _t10, Math.min(_t2, _t1), _t20, _t21, _t25, _t26, _t26 * _t10, _t44, _t9 * _sp0, -_t44);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s7a9a112c_1(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t1, float _t2, float _t7, float _t8, float _t9, float _t10, float _t11, float _t20, float _t21, float _t25, float _t26, float _t29, float _t44, float _t45, float _t46) {
        return slerp_degenerate_sa94ca514_1_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, java.lang.Math.fma(_t7, _t9, _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, unitScale(_t46, _t45, _t46));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t1 = unitScale(_otherx, _othery, _otherx);
        float _t2 = unitScale(_selfx, _selfy, _selfx);
        float _t7 = _otherx * _t1;
        float _t8 = _othery * _t1;
        float _t9 = _selfx * _t2;
        float _t10 = _selfy * _t2;
        float _t11 = Math.min(_t2, _t1);
        float _t20 = _t7 * _t7 + _t8 * _t8;
        float _t21 = _t9 * _t9 + _t10 * _t10;
        float _t25 = 1.0f / (float) java.lang.Math.sqrt(_t20);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t29 = _t26 * _t10;
        float _sp0 = (float) ((double) _t9 * _t8 - (double) _t10 * _t7 + 0.0) * (_t25 / _t21);
        float _t44 = _t10 * _sp0;
        float _t45 = _t9 * _sp0;
        float _t46 = -_t44;
        return slerp_degenerate_sa94ca514_1_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0f / _t11, _t20, _t21, _t29, _t26 * _t9, -_t29, (_t7 * _t9 + _t8 * _t10) * _t25 * _t26, t * (float) java.lang.Math.sqrt(_t20) * (_t11 / _t1) + (1.0f - t) * (float) java.lang.Math.sqrt(_t21) * (_t11 / _t2), _t44, _t45, unitScale(_t46, _t45, _t46));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48) {
        float _t55 = _t45 * _t48;
        float _t56 = -(_t44 * _t48);
        float _t58 = java.lang.Math.fma(_t56, _t56, _t55 * _t55);
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t70, _t71;
        if (_t58 > 0.0f) {
            _t70 = _t60 * _t55;
            _t71 = _t60 * _t56;
        } else {
            _t70 = _t30;
            _t71 = _t31;
        }
        return slerp_degenerate_sa94ca514_2_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t11_inv, _t20, _t21, _t29, _t30, _t31, _t42, epsilon == 0.0f ? _t58 : java.lang.Math.fma(_t45, _t45, _t44 * _t44), _t43 * Math.sinWithCos(_t62), _t43 * Math.cosWithSin(_t62), _t70, _t71);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t43, float _t44, float _t45, float _t48) {
        float _t55 = _t45 * _t48;
        float _t56 = -(_t44 * _t48);
        float _t58 = _t56 * _t56 + _t55 * _t55;
        float _t60 = 1.0f / (float) java.lang.Math.sqrt(_t58);
        float _t62 = t * Math.atan2((float) java.lang.Math.sqrt(_t58), _t42 * _t48);
        float _t70, _t71;
        if (_t58 > 0.0f) {
            _t70 = _t60 * _t55;
            _t71 = _t60 * _t56;
        } else {
            _t70 = _t30;
            _t71 = _t31;
        }
        return slerp_degenerate_sa94ca514_2_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t11_inv, _t20, _t21, _t29, _t30, _t31, _t42, epsilon == 0.0f ? _t58 : _t45 * _t45 + _t44 * _t44, _t43 * Math.sinWithCos(_t62), _t43 * Math.cosWithSin(_t62), _t70, _t71);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_2_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t65, float _t68, float _t69, float _t70, float _t71) {
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t65 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t68, _t31, _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t68, _t30, _t69 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t68, _t71, _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t68, _t70, _t69 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t68, _t71, _t69 * _t30) * _t11_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t68, _t70, _t69 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_2_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t11_inv, float _t20, float _t21, float _t29, float _t30, float _t31, float _t42, float _t65, float _t68, float _t69, float _t70, float _t71) {
        if (_t20 * _t21 > 0.0f) {
            if (_t42 < 0.0f) {
                if (_t65 <= epsilon) {
                    dest[destOffset] = (_t68 * _t31 + _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t68 * _t30 + _t69 * _t29) * _t11_inv;
                } else {
                    dest[destOffset] = (_t68 * _t71 + _t69 * _t30) * _t11_inv;
                    dest[destOffset + 1] = (_t68 * _t70 + _t69 * _t29) * _t11_inv;
                }
            } else {
                dest[destOffset] = (_t68 * _t71 + _t69 * _t30) * _t11_inv;
                dest[destOffset + 1] = (_t68 * _t70 + _t69 * _t29) * _t11_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
        }
        return dest;
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float otherX, float otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t0 = unitScale(otherX, otherY, otherX);
            float _t1 = unitScale(_selfx, _selfy, _selfx);
            float _t6 = otherY * _t0;
            float _t7 = _selfx * _t1;
            float _t8 = otherX * _t0;
            float _t9 = _selfy * _t1;
            float _t11 = _t6 * _t9;
            float _t12 = -(_t8 * _t9);
            float _t15 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            float _t16 = unitScale(_t15, _t15, _t15);
            return Math.atan2(java.lang.Math.abs(_t15 * _t16), (java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11)) * _t16);
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t0 = unitScale(otherX, otherY, otherX);
            float _t1 = unitScale(_selfx, _selfy, _selfx);
            float _t6 = otherY * _t0;
            float _t7 = _selfx * _t1;
            float _t8 = otherX * _t0;
            float _t9 = _selfy * _t1;
            float _t11 = _t6 * _t9;
            float _t12 = -(_t8 * _t9);
            float _t15 = _t6 * _t7 + _t12 - (_t8 * _t9 + _t12);
            float _t16 = unitScale(_t15, _t15, _t15);
            return Math.atan2(java.lang.Math.abs(_t15 * _t16), (_t8 * _t7 + _t11 + (_t6 * _t9 - _t11)) * _t16);
        }
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t0 = unitScale(_otherx, _othery, _otherx);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = _othery * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = _otherx * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t15 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
        float _t16 = unitScale(_t15, _t15, _t15);
        return Math.atan2(java.lang.Math.abs(_t15 * _t16), (java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11)) * _t16);
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t0 = unitScale(_otherx, _othery, _otherx);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = _othery * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = _otherx * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t15 = _t6 * _t7 + _t12 - (_t8 * _t9 + _t12);
        float _t16 = unitScale(_t15, _t15, _t15);
        return Math.atan2(java.lang.Math.abs(_t15 * _t16), (_t8 * _t7 + _t11 + (_t6 * _t9 - _t11)) * _t16);
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float otherX, float otherY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, otherX, otherY);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t0 = unitScale(otherX, otherY, otherX);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = otherY * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = otherX * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t19 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
        float _t20 = unitScale(_t19, _t19, _t19);
        float _t24 = _t19 * _t20;
        float _t26 = Math.atan2(java.lang.Math.abs(_t24), (java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11)) * _t20);
        return _t24 < 0.0f ? -_t26 : _t26;
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float orientedAngle_degenerate_mulAdd(float[] src, int srcOffset, float otherX, float otherY) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t0 = unitScale(otherX, otherY, otherX);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = otherY * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = otherX * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t19 = _t6 * _t7 + _t12 - (_t8 * _t9 + _t12);
        float _t20 = unitScale(_t19, _t19, _t19);
        float _t24 = _t19 * _t20;
        float _t26 = Math.atan2(java.lang.Math.abs(_t24), (_t8 * _t7 + _t11 + (_t6 * _t9 - _t11)) * _t20);
        return _t24 < 0.0f ? -_t26 : _t26;
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t0 = unitScale(_otherx, _othery, _otherx);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = _othery * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = _otherx * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t19 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
        float _t20 = unitScale(_t19, _t19, _t19);
        float _t24 = _t19 * _t20;
        float _t26 = Math.atan2(java.lang.Math.abs(_t24), (java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11)) * _t20);
        return _t24 < 0.0f ? -_t26 : _t26;
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float orientedAngle_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t0 = unitScale(_otherx, _othery, _otherx);
        float _t1 = unitScale(_selfx, _selfy, _selfx);
        float _t6 = _othery * _t0;
        float _t7 = _selfx * _t1;
        float _t8 = _otherx * _t0;
        float _t9 = _selfy * _t1;
        float _t11 = _t6 * _t9;
        float _t12 = -(_t8 * _t9);
        float _t19 = _t6 * _t7 + _t12 - (_t8 * _t9 + _t12);
        float _t20 = unitScale(_t19, _t19, _t19);
        float _t24 = _t19 * _t20;
        float _t26 = Math.atan2(java.lang.Math.abs(_t24), (_t8 * _t7 + _t11 + (_t6 * _t9 - _t11)) * _t20);
        return _t24 < 0.0f ? -_t26 : _t26;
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
