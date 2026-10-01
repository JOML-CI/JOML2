// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float4Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float4Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float4OpsKernelsArray {
    private Float4OpsKernelsArray() {}

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83))) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (_t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83)) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83))) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (_t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83)) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t, epsilon);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t, epsilon);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83)))) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : _t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83))) <= epsilon) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83)))) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : _t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83))) <= epsilon) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
        }
        return dest;
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ, otherW);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t6 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = otherW * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = otherZ * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = otherY * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = otherX * _t6;
        float _t23 = _selfy * _t7;
        float _t30 = _t18 * -_t19;
        float _t31 = -_t22 * _t23;
        float _t32 = -_t22 * _t17;
        float _t33 = _t22 * -_t19;
        float _t34 = -(_t20 * _t17);
        return angleBetween_degenerate_s7acb3cff_1_fma(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t20 * -_t19, java.lang.Math.fma(_t16, _t17, _t30) - java.lang.Math.fma(_t18, _t19, _t30), java.lang.Math.fma(_t20, _t21, _t31) - java.lang.Math.fma(_t22, _t23, _t31), java.lang.Math.fma(_t18, _t21, _t32) - java.lang.Math.fma(_t22, _t17, _t32), java.lang.Math.fma(_t16, _t21, _t33) - java.lang.Math.fma(_t22, _t19, _t33), java.lang.Math.fma(_t18, _t23, _t34) - java.lang.Math.fma(_t20, _t17, _t34));
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t6 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = otherW * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = otherZ * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = otherY * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = otherX * _t6;
        float _t23 = _selfy * _t7;
        return angleBetween_degenerate_s7acb3cff_1_mulAdd(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t16 * _t17 - _t18 * _t19, _t20 * _t21 - _t22 * _t23, _t18 * _t21 - _t22 * _t17, _t16 * _t21 - _t22 * _t19, _t18 * _t23 - _t20 * _t17);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_s7acb3cff_1_fma(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t35, float _t48, float _t49, float _t50, float _t51, float _t52) {
        float _t53 = java.lang.Math.fma(_t16, _t23, _t35) - java.lang.Math.fma(_t20, _t19, _t35);
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, java.lang.Math.fma(_t72, _t72, java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75)))))), java.lang.Math.fma(_t16, _t19, java.lang.Math.fma(_t18, _t17, java.lang.Math.fma(_t22, _t21, _t20 * _t23))) * _t63);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_s7acb3cff_1_mulAdd(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t48, float _t49, float _t50, float _t51, float _t52) {
        float _t53 = _t16 * _t23 - _t20 * _t19;
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + (_t72 * _t72 + (_t73 * _t73 + (_t74 * _t74 + _t75 * _t75))))), (_t16 * _t19 + (_t18 * _t17 + (_t22 * _t21 + _t20 * _t23))) * _t63);
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t6 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = _otherw * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = _otherz * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = _othery * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = _otherx * _t6;
        float _t23 = _selfy * _t7;
        float _t30 = _t18 * -_t19;
        float _t31 = -_t22 * _t23;
        float _t32 = -_t22 * _t17;
        float _t33 = _t22 * -_t19;
        return angleBetween_degenerate_sbffa6adf_1_fma(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, -(_t20 * _t17), _t20 * -_t19, java.lang.Math.fma(_t16, _t17, _t30) - java.lang.Math.fma(_t18, _t19, _t30), java.lang.Math.fma(_t20, _t21, _t31) - java.lang.Math.fma(_t22, _t23, _t31), java.lang.Math.fma(_t18, _t21, _t32) - java.lang.Math.fma(_t22, _t17, _t32), java.lang.Math.fma(_t16, _t21, _t33) - java.lang.Math.fma(_t22, _t19, _t33));
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t6 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = _otherw * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = _otherz * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = _othery * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = _otherx * _t6;
        float _t23 = _selfy * _t7;
        return angleBetween_degenerate_sbffa6adf_1_mulAdd(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t16 * _t17 - _t18 * _t19, _t20 * _t21 - _t22 * _t23, _t18 * _t21 - _t22 * _t17, _t16 * _t21 - _t22 * _t19);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_sbffa6adf_1_fma(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t34, float _t35, float _t48, float _t49, float _t50, float _t51) {
        float _t52 = java.lang.Math.fma(_t18, _t23, _t34) - java.lang.Math.fma(_t20, _t17, _t34);
        float _t53 = java.lang.Math.fma(_t16, _t23, _t35) - java.lang.Math.fma(_t20, _t19, _t35);
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, java.lang.Math.fma(_t72, _t72, java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75)))))), java.lang.Math.fma(_t16, _t19, java.lang.Math.fma(_t18, _t17, java.lang.Math.fma(_t22, _t21, _t20 * _t23))) * _t63);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_sbffa6adf_1_mulAdd(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t48, float _t49, float _t50, float _t51) {
        float _t52 = _t18 * _t23 - _t20 * _t17;
        float _t53 = _t16 * _t23 - _t20 * _t19;
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + (_t72 * _t72 + (_t73 * _t73 + (_t74 * _t74 + _t75 * _t75))))), (_t16 * _t19 + (_t18 * _t17 + (_t22 * _t21 + _t20 * _t23))) * _t63);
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
