// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link FloatQuatOps} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code FloatQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class FloatQuatOpsKernelsArray {
    private FloatQuatOpsKernelsArray() {}

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = _selfw + targetW;
        float _t2 = _selfz + targetZ;
        float _t3 = _selfx + targetX;
        float _t4 = _selfy + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, targetX * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, targetY * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, targetZ * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, targetW * _t14);
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = _selfw + targetW;
        float _t2 = _selfz + targetZ;
        float _t3 = _selfx + targetX;
        float _t4 = _selfy + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        dest[destOffset] = _selfx * _t13 + targetX * _t14;
        dest[destOffset + 1] = _selfy * _t13 + targetY * _t14;
        dest[destOffset + 2] = _selfz * _t13 + targetZ * _t14;
        dest[destOffset + 3] = _selfw * _t13 + targetW * _t14;
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t1 = _selfw + _targetw;
        float _t2 = _selfz + _targetz;
        float _t3 = _selfx + _targetx;
        float _t4 = _selfy + _targety;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, _targetx * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, _targety * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, _targetz * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, _targetw * _t14);
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t1 = _selfw + _targetw;
        float _t2 = _selfz + _targetz;
        float _t3 = _selfx + _targetx;
        float _t4 = _selfy + _targety;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        dest[destOffset] = _selfx * _t13 + _targetx * _t14;
        dest[destOffset + 1] = _selfy * _t13 + _targety * _t14;
        dest[destOffset + 2] = _selfz * _t13 + _targetz * _t14;
        dest[destOffset + 3] = _selfw * _t13 + _targetw * _t14;
        return dest;
    }

    public static float[] exp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t3 = Math.min(Math.exp(0.5f * src[srcOffset + 3]), 3.4028235E38f);
        float _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0f) {
            dest[destOffset] = _t3 * (_t3 * (_selfx * _t10));
            dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t10));
            dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t10));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = _t3 * (Math.cosWithSin(_t6) * _t3);
        return dest;
    }

    /** {@code exp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] exp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t3 = Math.min(Math.exp(0.5f * src[srcOffset + 3]), 3.4028235E38f);
        float _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0f) {
            dest[destOffset] = _t3 * (_t3 * (_selfx * _t10));
            dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t10));
            dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t10));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = _t3 * (Math.cosWithSin(_t6) * _t3);
        return dest;
    }

    public static float[] pow_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_fma(dest, destOffset, src, srcOffset, t);
        return pow_degenerate_mulAdd(dest, destOffset, src, srcOffset, t);
    }

    /** {@code pow_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t13 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * Math.log((float) java.lang.Math.sqrt(java.lang.Math.fma(_selfw, _selfw, _t2))))), 3.4028235E38f);
        float _t14 = Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) * (1.0f / (float) java.lang.Math.sqrt(_t2));
        float _t21, _t22, _t23;
        if (_t2 > 0.0f) {
            _t21 = t * _selfz * _t14;
            _t22 = t * _selfx * _t14;
            _t23 = t * _selfy * _t14;
        } else {
            _t21 = t * 0.0f;
            _t22 = t * 0.0f;
            _t23 = t * 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, _t23 * _t23));
        float _t27 = (float) java.lang.Math.sqrt(_t26);
        float _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0f) {
            dest[destOffset] = _t13 * (_t13 * (_t22 * _t31));
            dest[destOffset + 1] = _t13 * (_t13 * (_t23 * _t31));
            dest[destOffset + 2] = _t13 * (_t13 * (_t21 * _t31));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = _t13 * (Math.cosWithSin(_t27) * _t13);
        return dest;
    }

    /** {@code pow_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t13 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * Math.log((float) java.lang.Math.sqrt(_selfw * _selfw + _t2)))), 3.4028235E38f);
        float _t14 = Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) * (1.0f / (float) java.lang.Math.sqrt(_t2));
        float _t21, _t22, _t23;
        if (_t2 > 0.0f) {
            _t21 = t * _selfz * _t14;
            _t22 = t * _selfx * _t14;
            _t23 = t * _selfy * _t14;
        } else {
            _t21 = t * 0.0f;
            _t22 = t * 0.0f;
            _t23 = t * 0.0f;
        }
        float _t26 = _t21 * _t21 + (_t22 * _t22 + _t23 * _t23);
        float _t27 = (float) java.lang.Math.sqrt(_t26);
        float _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0f) {
            dest[destOffset] = _t13 * (_t13 * (_t22 * _t31));
            dest[destOffset + 1] = _t13 * (_t13 * (_t23 * _t31));
            dest[destOffset + 2] = _t13 * (_t13 * (_t21 * _t31));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = _t13 * (Math.cosWithSin(_t27) * _t13);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return lookAlong_lh_s39a537f0_1(dest, destOffset, src, srcOffset, _t20, _t21, _t22, _t31, _t32, _t33);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s39a537f0_1(float[] dest, int destOffset, float[] src, int srcOffset, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33) {
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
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
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s9859a898_1_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36) {
        float _t37 = 1.0f + _t31;
        float _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        float _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        float _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20));
        float _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31));
        return lookAlong_lh_s9859a898_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s9859a898_1_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36) {
        float _t37 = 1.0f + _t31;
        float _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        float _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        float _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31));
        return lookAlong_lh_s9859a898_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp3, float _sp1, float _sp2, float _sp0) {
        float _t112, _t113, _t114, _t115;
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0f) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5f * (float) java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t114, _selfw * _t112) + java.lang.Math.fma(_selfy, _t115, -(_selfz * _t113));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t114, _selfz * _t112) + java.lang.Math.fma(_selfw, _t113, -_selfx * _t115);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t113, _selfw * _t115) + java.lang.Math.fma(_selfz, _t114, -(_selfy * _t112));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t114, -_selfx * _t112) - java.lang.Math.fma(_selfy, _t113, _selfz * _t115);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp3, float _sp1, float _sp2, float _sp0) {
        float _t112, _t113, _t114, _t115;
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0f) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5f * (float) java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t114 + _selfw * _t112 + (_selfy * _t115 - _selfz * _t113);
        dest[destOffset + 1] = _selfy * _t114 + _selfz * _t112 + (_selfw * _t113 - _selfx * _t115);
        dest[destOffset + 2] = _selfx * _t113 + _selfw * _t115 + (_selfz * _t114 - _selfy * _t112);
        dest[destOffset + 3] = _selfw * _t114 - _selfx * _t112 - (_selfy * _t113 + _selfz * _t115);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return lookAlong_rh_s1ba54fd6_1(dest, destOffset, src, srcOffset, _t20, _t21, _t22, _t33, _t34, _t35);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s1ba54fd6_1(float[] dest, int destOffset, float[] src, int srcOffset, float _t20, float _t21, float _t22, float _t33, float _t34, float _t35) {
        return lookAlong_rh_sb1cf8892_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return lookAlong_rh_sb1cf8892_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_sb1cf8892_1_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36) {
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        float _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_sb1cf8892_1_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36) {
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        float _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34));
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t23, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp3, float _sp1, float _sp2, float _sp0) {
        float _t114, _t115, _t116, _t117;
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0f) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5f * (float) java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5f * (float) java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t116, _selfw * _t114) + java.lang.Math.fma(_selfy, _t117, -(_selfz * _t115));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t116, _selfz * _t114) + java.lang.Math.fma(_selfw, _t115, -_selfx * _t117);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t115, _selfw * _t117) + java.lang.Math.fma(_selfz, _t116, -(_selfy * _t114));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t116, -_selfx * _t114) - java.lang.Math.fma(_selfy, _t115, _selfz * _t117);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t23, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp3, float _sp1, float _sp2, float _sp0) {
        float _t114, _t115, _t116, _t117;
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0f) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5f * (float) java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5f * (float) java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = _selfx * _t116 + _selfw * _t114 + (_selfy * _t117 - _selfz * _t115);
        dest[destOffset + 1] = _selfy * _t116 + _selfz * _t114 + (_selfw * _t115 - _selfx * _t117);
        dest[destOffset + 2] = _selfx * _t115 + _selfw * _t117 + (_selfz * _t116 - _selfy * _t114);
        dest[destOffset + 3] = _selfw * _t116 - _selfx * _t114 - (_selfy * _t115 + _selfz * _t117);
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_lh_seca95b12_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_lh_seca95b12_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        float _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20));
        return lookAlong_lh_seca95b12_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), _t65, _t66, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        return lookAlong_lh_seca95b12_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20)), _t65, _t66, _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp3, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67));
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64));
        float _t112, _t113, _t114, _t115;
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0f) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5f * (float) java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t114, _selfw * _t112) + java.lang.Math.fma(_selfy, _t115, -(_selfz * _t113));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t114, _selfz * _t112) + java.lang.Math.fma(_selfw, _t113, -_selfx * _t115);
        return lookAlong_lh_seca95b12_3_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t112, _t113, _t114, _t115);
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp3, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67));
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64));
        float _t112, _t113, _t114, _t115;
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0f) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5f * (float) java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t114 + _selfw * _t112 + (_selfy * _t115 - _selfz * _t113);
        dest[destOffset + 1] = _selfy * _t114 + _selfz * _t112 + (_selfw * _t113 - _selfx * _t115);
        return lookAlong_lh_seca95b12_3_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t112, _t113, _t114, _t115);
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_3_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t112, float _t113, float _t114, float _t115) {
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t113, _selfw * _t115) + java.lang.Math.fma(_selfz, _t114, -(_selfy * _t112));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t114, -_selfx * _t112) - java.lang.Math.fma(_selfy, _t113, _selfz * _t115);
        return dest;
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_3_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t112, float _t113, float _t114, float _t115) {
        dest[destOffset + 2] = _selfx * _t113 + _selfw * _t115 + (_selfz * _t114 - _selfy * _t112);
        dest[destOffset + 3] = _selfw * _t114 - _selfx * _t112 - (_selfy * _t113 + _selfz * _t115);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_rh_s79d54354_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_rh_s79d54354_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t39 = 1.0f + _t34;
        return lookAlong_rh_s79d54354_1_fma_s7cb5a413_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t22, _t23, _t24, _t33, _t34, _t35, _t36, _t37, -_t35, _t39, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21)));
    }

    /** Piece 2 of {@code lookAlong_rh_s79d54354_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_fma_s7cb5a413_1(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t67, float _t68) {
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21)), _t67, _t68, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21)), _t67, _t68, _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t23, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp3, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69));
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66));
        float _t114, _t115, _t116, _t117;
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0f) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5f * (float) java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5f * (float) java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t116, _selfw * _t114) + java.lang.Math.fma(_selfy, _t117, -(_selfz * _t115));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t116, _selfz * _t114) + java.lang.Math.fma(_selfw, _t115, -_selfx * _t117);
        return lookAlong_lh_seca95b12_3_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t114, _t115, _t116, _t117);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t23, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp3, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69));
        float _sp0 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66));
        float _t114, _t115, _t116, _t117;
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0f) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5f * (float) java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5f * (float) java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = _selfx * _t116 + _selfw * _t114 + (_selfy * _t117 - _selfz * _t115);
        dest[destOffset + 1] = _selfy * _t116 + _selfz * _t114 + (_selfw * _t115 - _selfx * _t117);
        return lookAlong_lh_seca95b12_3_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t114, _t115, _t116, _t117);
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return lookAlong_lh_s3fad34cc_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33);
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
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return lookAlong_lh_s3fad34cc_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s3fad34cc_1_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35) {
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        float _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        float _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20));
        float _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31));
        return lookAlong_lh_s9859a898_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s3fad34cc_1_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35) {
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        float _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        float _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31));
        return lookAlong_lh_s9859a898_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)));
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return lookAlong_rh_s193180e_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return lookAlong_rh_s193180e_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s193180e_1_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35) {
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        float _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s193180e_1_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35) {
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        float _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34));
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_lh_s19a36b8e_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_lh_s19a36b8e_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        float _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20));
        return lookAlong_lh_seca95b12_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), _t65, _t66, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        return lookAlong_lh_seca95b12_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20)), _t65, _t66, _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)));
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_rh_s67750d98_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_rh_s67750d98_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t39 = 1.0f + _t34;
        return lookAlong_rh_s67750d98_1_fma_s7d60b326_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t22, _t23, _t24, _t33, _t34, _t35, _t36, _t37, -_t35, _t39, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21)));
    }

    /** Piece 2 of {@code lookAlong_rh_s67750d98_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_fma_s7d60b326_1(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t67, float _t68) {
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21)), _t67, _t68, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21)), _t67, _t68, _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0f + _t31, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)));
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
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0f + _t31, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_fma(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t41, float _t42, float _t53) {
        float _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        float _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        float _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20));
        float _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31));
        return makeRotationLookAlong_lh_s615e211c_2_fma(dest, destOffset, _t20, _t21, _t31, _t34, _t41, _t42, _t53, java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t41, float _t42, float _t53) {
        float _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        float _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        float _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31));
        return makeRotationLookAlong_lh_s615e211c_2_mulAdd(dest, destOffset, _t20, _t21, _t31, _t34, _t41, _t42, _t53, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_2_fma(float[] dest, int destOffset, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0f) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_2_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0f) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_fma(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) dirX * upY - (double) dirY * upX + 0.0);
        float _t18 = _t9 * (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0);
        float _t19 = _t9 * (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0f + _t34, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21));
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
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0f + _t34, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_fma(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t43, float _t44, float _t55) {
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        float _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34));
        return makeRotationLookAlong_rh_sa38f86b6_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, _t55, java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t43, float _t44, float _t55) {
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        float _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34));
        return makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, _t55, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_2_fma(float[] dest, int destOffset, float _t20, float _t21, float _t24, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0f) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t24, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0f) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma_s80a604fd_1(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, _t34, -_t33, _t36, _t37, java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20)), java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_s8bb6db3e_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_fma_s80a604fd_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t64, float _t66, float _t67) {
        return makeRotationLookAlong_lh_s8bb6db3e_2_fma(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20)), _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        float _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31));
        return makeRotationLookAlong_lh_s8bb6db3e_2_mulAdd(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20)), _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_2_fma(float[] dest, int destOffset, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp0, float _sp1, float _sp2) {
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65));
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0f) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_2_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t31, float _t34, float _t41, float _t42, float _t53, float _t58, float _t59, float _t61, float _t62, float _t64, float _t65, float _t66, float _t67, float _sp0, float _sp1, float _sp2) {
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t65));
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0f) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, -_t22, -_t21, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, -_t22, -_t21, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        return makeRotationLookAlong_rh_s41b44b40_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21)), _t68, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        return makeRotationLookAlong_rh_s41b44b40_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21)), _t68, _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_2_fma(float[] dest, int destOffset, float _t20, float _t21, float _t24, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp0, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67));
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0f) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_2_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t24, float _t33, float _t34, float _t36, float _t43, float _t44, float _t55, float _t60, float _t61, float _t63, float _t64, float _t66, float _t67, float _t68, float _t69, float _sp0, float _sp1) {
        float _sp2 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69));
        float _sp3 = 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67));
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0f) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
        return dest;
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t17 = _t9 * (float) ((double) upX * dirY - (double) upY * dirX + 0.0);
        float _t18 = _t9 * (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0);
        float _t19 = _t9 * (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0);
        float _t20, _t21, _t22;
        if (_t7 != 0.0f) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0f + _t31, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)));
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
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t27 = 1.0f / (float) java.lang.Math.sqrt(_t26);
        float _t31, _t32, _t33;
        if (_t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0f + _t31, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21);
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
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return makeRotationLookAlong_rh_se03c20c2_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0f + _t34, _t33 - _t20, _t33 + _t20);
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
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        return makeRotationLookAlong_rh_se03c20c2_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0f + _t34, _t33 - _t20, _t33 + _t20);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_se03c20c2_1_fma(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t43, float _t44) {
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        float _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34));
        return makeRotationLookAlong_rh_sa38f86b6_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_se03c20c2_1_mulAdd(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t23, float _t24, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t43, float _t44) {
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        float _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34));
        return makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t69)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_lh_s2d7b7dca_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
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
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_lh_s2d7b7dca_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0f / (float) java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s2d7b7dca_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        return makeRotationLookAlong_lh_s2d7b7dca_1_fma_s9eb0a8ef_1(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, _t34, -_t33, _t36, _t37, java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t31 - _t20)), java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0f + _t20 - _t31)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_s2d7b7dca_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s2d7b7dca_1_fma_s9eb0a8ef_1(float[] dest, int destOffset, float _t20, float _t21, float _t22, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t64, float _t66, float _t67) {
        return makeRotationLookAlong_lh_s8bb6db3e_2_fma(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20)), _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_lh_s2d7b7dca_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t26, float _t27) {
        float _t31, _t32, _t33;
        if (_t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0f;
            _t32 = 0.0f;
            _t33 = 0.0f;
        }
        float _t34 = -_t32;
        float _t35 = -_t33;
        float _t36 = -_t31;
        float _t37 = 1.0f + _t31;
        float _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        float _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0f - _t31 - _t20));
        float _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0f + _t20 - _t31));
        return makeRotationLookAlong_lh_s8bb6db3e_2_mulAdd(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20)), _t66, _t67, 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t64)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t67)));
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return makeRotationLookAlong_rh_s5700ca94_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, -_t22, -_t21, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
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
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0f;
            _t21 = 0.0f;
            _t22 = 0.0f;
        }
        float _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return makeRotationLookAlong_rh_s5700ca94_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t17, _t18, _t19, _t20, _t21, _t22, -_t22, -_t21, _t28, 1.0f / (float) java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s5700ca94_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        float _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0f - _t34 + _t21));
        return makeRotationLookAlong_rh_s41b44b40_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21)), _t68, java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationLookAlong_rh_s5700ca94_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t28, float _t29) {
        float _t33, _t34, _t35;
        if (_t28 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0f;
            _t34 = 0.0f;
            _t35 = 0.0f;
        }
        float _t36 = -_t34;
        float _t37 = -_t33;
        float _t38 = -_t35;
        float _t39 = 1.0f + _t34;
        float _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        float _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0f - _t34 + _t21));
        return makeRotationLookAlong_rh_s41b44b40_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21)), _t68, _t37 * _t20 + (_t34 * _t21 + (1.0f - _t21 - _t34)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t66)), 0.5f * (1.0f / (float) java.lang.Math.sqrt(_t68)));
    }
}
