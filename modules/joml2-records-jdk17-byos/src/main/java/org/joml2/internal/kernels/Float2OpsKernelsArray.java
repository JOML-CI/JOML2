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
        float _t2 = unitScale(otherX, otherY, otherX);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = otherX * _t2;
        float _t9 = otherY * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        float _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s962af6d5_1_fma(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma((float) java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0f - t, t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t2 = unitScale(otherX, otherY, otherX);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = otherX * _t2;
        float _t9 = otherY * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = _t8 * _t8 + _t9 * _t9;
        float _t22 = _t10 * _t10 + _t11 * _t11;
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s962af6d5_1_mulAdd(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, (float) java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s962af6d5_1_fma(float[] dest, int destOffset, float otherX, float otherY, float t, float _selfx, float _selfy, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t64 = _t41 * Math.sinWithCos(_t59);
        float _t65 = _t41 * Math.cosWithSin(_t59);
        float _t66, _t67;
        if (_t55 > 0.0f) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s962af6d5_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float t, float _selfx, float _selfy, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = _t53 * _t53 + _t52 * _t52;
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t64 = _t41 * Math.sinWithCos(_t59);
        float _t65 = _t41 * Math.cosWithSin(_t59);
        float _t66, _t67;
        if (_t55 > 0.0f) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if (_t43 * _t43 + _t42 * _t42 <= 1.4551915E-11f) {
                    dest[destOffset] = (_t65 * _t31 - _t64 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t31 + _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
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
        float _t2 = unitScale(_otherx, _othery, _otherx);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = _otherx * _t2;
        float _t9 = _othery * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        float _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        return slerp_degenerate_sc5f6d4b8_1(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, _t2, _t3, _t8, _t9, _t10, _t11, Math.min(_t3, _t2), _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t22), _t42, _t43, unitScale(_t42, _t43, _t42));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sc5f6d4b8_1(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _otherx, float _othery, float _t2, float _t3, float _t8, float _t9, float _t10, float _t11, float _t12, float _t21, float _t22, float _t26, float _t27, float _t42, float _t43, float _t45) {
        return slerp_degenerate_s83a862c0_1_fma(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma((float) java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0f - t, t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t2 = unitScale(_otherx, _othery, _otherx);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = _otherx * _t2;
        float _t9 = _othery * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = _t8 * _t8 + _t9 * _t9;
        float _t22 = _t10 * _t10 + _t11 * _t11;
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s83a862c0_1_mulAdd(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, (float) java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_fma(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _otherx, float _othery, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t64 = _t41 * Math.sinWithCos(_t59);
        float _t65 = _t41 * Math.cosWithSin(_t59);
        float _t66, _t67;
        if (_t55 > 0.0f) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s83a862c0_1_mulAdd(float[] dest, int destOffset, float t, float _selfx, float _selfy, float _otherx, float _othery, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = _t53 * _t53 + _t52 * _t52;
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t64 = _t41 * Math.sinWithCos(_t59);
        float _t65 = _t41 * Math.cosWithSin(_t59);
        float _t66, _t67;
        if (_t55 > 0.0f) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if (_t43 * _t43 + _t42 * _t42 <= 1.4551915E-11f) {
                    dest[destOffset] = (_t65 * _t31 - _t64 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t31 + _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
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
        float _t2 = unitScale(otherX, otherY, otherX);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = otherX * _t2;
        float _t9 = otherY * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        float _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s12dd52db_1_fma(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma((float) java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0f - t, t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t2 = unitScale(otherX, otherY, otherX);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = otherX * _t2;
        float _t9 = otherY * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = _t8 * _t8 + _t9 * _t9;
        float _t22 = _t10 * _t10 + _t11 * _t11;
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s12dd52db_1_mulAdd(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, (float) java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s12dd52db_1_fma(float[] dest, int destOffset, float otherX, float otherY, float t, float epsilon, float _selfx, float _selfy, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t65 = _t41 * Math.sinWithCos(_t59);
        float _t66 = _t41 * Math.cosWithSin(_t59);
        float _t67, _t68;
        if (_t55 > 0.0f) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if ((epsilon == 0.0f ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s12dd52db_1_mulAdd(float[] dest, int destOffset, float otherX, float otherY, float t, float epsilon, float _selfx, float _selfy, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52, float _t53) {
        float _t55 = _t53 * _t53 + _t52 * _t52;
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t65 = _t41 * Math.sinWithCos(_t59);
        float _t66 = _t41 * Math.cosWithSin(_t59);
        float _t67, _t68;
        if (_t55 > 0.0f) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if ((epsilon == 0.0f ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest[destOffset] = (_t66 * _t31 - _t65 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t31 + _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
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
        float _t2 = unitScale(_otherx, _othery, _otherx);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = _otherx * _t2;
        float _t9 = _othery * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        float _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        return slerp_degenerate_s7a9a112c_1(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t2, _t3, _t8, _t9, _t10, _t11, Math.min(_t3, _t2), _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t22), _t42, _t43, unitScale(_t42, _t43, _t42));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_s7a9a112c_1(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t2, float _t3, float _t8, float _t9, float _t10, float _t11, float _t12, float _t21, float _t22, float _t26, float _t27, float _t42, float _t43, float _t45) {
        return slerp_degenerate_sa94ca514_1_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma((float) java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0f - t, t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45);
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _t2 = unitScale(_otherx, _othery, _otherx);
        float _t3 = unitScale(_selfx, _selfy, _selfx);
        float _t8 = _otherx * _t2;
        float _t9 = _othery * _t2;
        float _t10 = _selfx * _t3;
        float _t11 = _selfy * _t3;
        float _t12 = Math.min(_t3, _t2);
        float _t21 = _t8 * _t8 + _t9 * _t9;
        float _t22 = _t10 * _t10 + _t11 * _t11;
        float _t26 = 1.0f / (float) java.lang.Math.sqrt(_t21);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t22);
        float _sp0 = (float) ((double) _t10 * _t9 - (double) _t11 * _t8 + 0.0) * (_t26 / _t22);
        float _t42 = _t11 * _sp0;
        float _t43 = _t10 * _sp0;
        float _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_sa94ca514_1_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0f / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, (float) java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_fma(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52) {
        float _t53 = -(_t42 * _t45);
        float _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t65 = _t41 * Math.sinWithCos(_t59);
        float _t66 = _t41 * Math.cosWithSin(_t59);
        float _t67, _t68;
        if (_t55 > 0.0f) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if ((epsilon == 0.0f ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_degenerate_sa94ca514_1_mulAdd(float[] dest, int destOffset, float t, float epsilon, float _selfx, float _selfy, float _otherx, float _othery, float _t12_inv, float _t21, float _t22, float _t30, float _t31, float _t40, float _t41, float _t42, float _t43, float _t45, float _t52) {
        float _t53 = -(_t42 * _t45);
        float _t55 = _t53 * _t53 + _t52 * _t52;
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t55);
        float _t59 = t * Math.atan2((float) java.lang.Math.sqrt(_t55), _t40 * _t45);
        float _t65 = _t41 * Math.sinWithCos(_t59);
        float _t66 = _t41 * Math.cosWithSin(_t59);
        float _t67, _t68;
        if (_t55 > 0.0f) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0f) {
            if (_t40 < 0.0f) {
                if ((epsilon == 0.0f ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest[destOffset] = (_t66 * _t31 - _t65 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t31 + _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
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
            return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t0 = unitScale(otherX, otherY, otherX);
            float _t1 = unitScale(_selfx, _selfy, _selfx);
            float _t6 = otherY * _t0;
            float _t7 = _selfx * _t1;
            float _t8 = otherX * _t0;
            float _t9 = _selfy * _t1;
            return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
        }
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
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
            return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        } else {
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
            return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
        }
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float otherX, float otherY) {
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
            float _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            float _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
            return _t18 < 0.0f ? -_t20 : _t20;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t0 = unitScale(otherX, otherY, otherX);
            float _t1 = unitScale(_selfx, _selfy, _selfx);
            float _t6 = otherY * _t0;
            float _t7 = _selfx * _t1;
            float _t8 = otherX * _t0;
            float _t9 = _selfy * _t1;
            float _t18 = _t6 * _t7 - _t8 * _t9;
            float _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
            return _t18 < 0.0f ? -_t20 : _t20;
        }
    }

    public static float orientedAngle_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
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
            float _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            float _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
            return _t18 < 0.0f ? -_t20 : _t20;
        } else {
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
            float _t18 = _t6 * _t7 - _t8 * _t9;
            float _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
            return _t18 < 0.0f ? -_t20 : _t20;
        }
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
