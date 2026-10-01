// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;
import org.joml2.internal.opssimd.*;
import org.joml2.internal.simd.*;

/**
 * Scalar/Unsafe kernel leaves of {@link FloatQuatOps} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code FloatQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class FloatQuatOpsKernelsArray {
    private FloatQuatOpsKernelsArray() {}

    public static float[] add_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = other[otherOffset] + src[srcOffset];
        dest[destOffset + 1] = _othery + _selfy;
        dest[destOffset + 2] = _otherz + _selfz;
        dest[destOffset + 3] = _otherw + _selfw;
        return dest;
    }

    public static float[] mul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = scalar * src[srcOffset];
        dest[destOffset + 1] = scalar * _selfy;
        dest[destOffset + 2] = scalar * _selfz;
        dest[destOffset + 3] = scalar * _selfw;
        return dest;
    }

    public static float[] negate_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = -src[srcOffset];
        dest[destOffset + 1] = -_selfy;
        dest[destOffset + 2] = -_selfz;
        dest[destOffset + 3] = -_selfw;
        return dest;
    }

    public static float[] sub_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = src[srcOffset] - other[otherOffset];
        dest[destOffset + 1] = _selfy - _othery;
        dest[destOffset + 2] = _selfz - _otherz;
        dest[destOffset + 3] = _selfw - _otherw;
        return dest;
    }

    public static float[] set_scalar(float[] dest, int destOffset, float[] v, int vOffset) {
        float _vy = v[vOffset + 1];
        float _vz = v[vOffset + 2];
        float _vw = v[vOffset + 3];
        dest[destOffset] = v[vOffset];
        dest[destOffset + 1] = _vy;
        dest[destOffset + 2] = _vz;
        dest[destOffset + 3] = _vw;
        return dest;
    }

    public static float[] toDualQuat_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _selfy;
        dest[destOffset + 2] = _selfz;
        dest[destOffset + 3] = _selfw;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        return dest;
    }

    public static float[] makeIdentity_scalar(float[] dest, int destOffset) {
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 1.0f;
        return dest;
    }

    public static float[] makeZero_scalar(float[] dest, int destOffset) {
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        return dest;
    }

    public static float[] lerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
            return dest;
        }
    }

    public static float[] lerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, other[otherOffset] - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = t * (other[otherOffset] - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
            return dest;
        }
    }

    public static float[] nlerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(alpha, target[targetOffset + 3], src[srcOffset + 3] * _t0);
        float _t6 = java.lang.Math.fma(alpha, target[targetOffset + 2], src[srcOffset + 2] * _t0);
        float _t7 = java.lang.Math.fma(alpha, target[targetOffset], src[srcOffset] * _t0);
        float _t8 = java.lang.Math.fma(alpha, target[targetOffset + 1], src[srcOffset + 1] * _t0);
        float _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            dest[destOffset] = _t7 * _t13;
            dest[destOffset + 1] = _t8 * _t13;
            dest[destOffset + 2] = _t6 * _t13;
            dest[destOffset + 3] = _t5 * _t13;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    /** {@code nlerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] nlerp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _t0 = 1.0f - alpha;
        float _t5 = alpha * target[targetOffset + 3] + src[srcOffset + 3] * _t0;
        float _t6 = alpha * target[targetOffset + 2] + src[srcOffset + 2] * _t0;
        float _t7 = alpha * target[targetOffset] + src[srcOffset] * _t0;
        float _t8 = alpha * target[targetOffset + 1] + src[srcOffset + 1] * _t0;
        float _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            dest[destOffset] = _t7 * _t13;
            dest[destOffset + 1] = _t8 * _t13;
            dest[destOffset + 2] = _t6 * _t13;
            dest[destOffset + 3] = _t5 * _t13;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    public static float[] nlerpShortest_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t1 = 1.0f - alpha;
        float _t18, _t19, _t20, _t21;
        if (-java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety))) > 0.0f) {
            _t18 = java.lang.Math.fma(alpha, -_targetw, _selfw * _t1);
            _t19 = java.lang.Math.fma(alpha, -_targetz, _selfz * _t1);
            _t20 = java.lang.Math.fma(alpha, -_targetx, _selfx * _t1);
            _t21 = java.lang.Math.fma(alpha, -_targety, _selfy * _t1);
        } else {
            _t18 = java.lang.Math.fma(alpha, _targetw, _selfw * _t1);
            _t19 = java.lang.Math.fma(alpha, _targetz, _selfz * _t1);
            _t20 = java.lang.Math.fma(alpha, _targetx, _selfx * _t1);
            _t21 = java.lang.Math.fma(alpha, _targety, _selfy * _t1);
        }
        float _t25 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        return nlerpShortest_scalar_s9c94b261_1(dest, destOffset, _t18, _t19, _t20, _t21, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** {@code nlerpShortest_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] nlerpShortest_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t1 = 1.0f - alpha;
        float _t18, _t19, _t20, _t21;
        if (-(_selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety))) > 0.0f) {
            _t18 = _selfw * _t1 - alpha * _targetw;
            _t19 = _selfz * _t1 - alpha * _targetz;
            _t20 = _selfx * _t1 - alpha * _targetx;
            _t21 = _selfy * _t1 - alpha * _targety;
        } else {
            _t18 = alpha * _targetw + _selfw * _t1;
            _t19 = alpha * _targetz + _selfz * _t1;
            _t20 = alpha * _targetx + _selfx * _t1;
            _t21 = alpha * _targety + _selfy * _t1;
        }
        float _t25 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        return nlerpShortest_scalar_s9c94b261_1(dest, destOffset, _t18, _t19, _t20, _t21, _t25, 1.0f / (float) java.lang.Math.sqrt(_t25));
    }

    /** Piece 2 of {@code nlerpShortest_scalar}, split to fit the inline budget; reached only through it. */
    private static float[] nlerpShortest_scalar_s9c94b261_1(float[] dest, int destOffset, float _t18, float _t19, float _t20, float _t21, float _t25, float _t26) {
        if (_t25 != 0.0f) {
            dest[destOffset] = _t20 * _t26;
            dest[destOffset + 1] = _t21 * _t26;
            dest[destOffset + 2] = _t19 * _t26;
            dest[destOffset + 3] = _t18 * _t26;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    public static float[] slerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_scalar_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return slerp_scalar_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code slerp_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _selfw + targetW;
        float _t3 = _selfz + targetZ;
        float _t4 = _selfx + targetX;
        float _t5 = _selfy + targetY;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct5 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct5 > 2.0E-6f && _ct5 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct5;
        float _t24 = Math.cosWithSin(_t14) - java.lang.Math.fma(0.5f, _t10, -1.0f) * _t22;
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t25, targetX * _t26);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t25, targetY * _t26);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t25, targetZ * _t26);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t25, targetW * _t26);
        return dest;
    }

    /** {@code slerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _selfw + targetW;
        float _t3 = _selfz + targetZ;
        float _t4 = _selfx + targetX;
        float _t5 = _selfy + targetY;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct5 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct5 > 2.0E-6f && _ct5 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct5;
        float _t24 = Math.cosWithSin(_t14) - (0.5f * _t10 - 1.0f) * _t22;
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest[destOffset] = _selfx * _t25 + targetX * _t26;
        dest[destOffset + 1] = _selfy * _t25 + targetY * _t26;
        dest[destOffset + 2] = _selfz * _t25 + targetZ * _t26;
        dest[destOffset + 3] = _selfw * _t25 + targetW * _t26;
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (SimdSupport.VECTOR_API) {
            if (SimdSupport.USE_FMA) return FloatQuatOpsSimd.slerp_degenerate_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return FloatQuatOpsSimd.slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        }
        return FloatQuatOpsKernelsArray.slerp_degenerate_scalar(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    public static float[] slerp_degenerate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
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

    /** {@code slerp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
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

    public static float[] slerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_scalar_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerp_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    /** {@code slerp_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t2 = _selfw + _targetw;
        float _t3 = _selfz + _targetz;
        float _t4 = _selfx + _targetx;
        float _t5 = _selfy + _targety;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct5 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct5 > 2.0E-6f && _ct5 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct5;
        float _t24 = Math.cosWithSin(_t14) - java.lang.Math.fma(0.5f, _t10, -1.0f) * _t22;
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t25, _targetx * _t26);
        return slerp_scalar_fma_s35de2dad_1(dest, destOffset, _selfy, _selfz, _selfw, _targety, _targetz, _targetw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_scalar_fma}, split to fit the inline budget; reached only through it. */
    private static float[] slerp_scalar_fma_s35de2dad_1(float[] dest, int destOffset, float _selfy, float _selfz, float _selfw, float _targety, float _targetz, float _targetw, float _t25, float _t26) {
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t25, _targety * _t26);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t25, _targetz * _t26);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t25, _targetw * _t26);
        return dest;
    }

    /** {@code slerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _targetx = target[targetOffset];
        float _targety = target[targetOffset + 1];
        float _targetz = target[targetOffset + 2];
        float _targetw = target[targetOffset + 3];
        float _t2 = _selfw + _targetw;
        float _t3 = _selfz + _targetz;
        float _t4 = _selfx + _targetx;
        float _t5 = _selfy + _targety;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct5 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct5 > 2.0E-6f && _ct5 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct5;
        float _t24 = Math.cosWithSin(_t14) - (0.5f * _t10 - 1.0f) * _t22;
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest[destOffset] = _selfx * _t25 + _targetx * _t26;
        dest[destOffset + 1] = _selfy * _t25 + _targety * _t26;
        dest[destOffset + 2] = _selfz * _t25 + _targetz * _t26;
        dest[destOffset + 3] = _selfw * _t25 + _targetw * _t26;
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (SimdSupport.VECTOR_API) {
            if (SimdSupport.USE_FMA) return FloatQuatOpsSimd.slerp_degenerate_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
            return FloatQuatOpsSimd.slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        }
        return FloatQuatOpsKernelsArray.slerp_degenerate_scalar(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static float[] slerp_degenerate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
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

    /** {@code slerp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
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

    public static float[] addScaled_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = java.lang.Math.fma(weight, other[otherOffset], src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(weight, _othery, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(weight, _otherz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(weight, _otherw, _selfw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = weight * other[otherOffset] + src[srcOffset];
            dest[destOffset + 1] = weight * _othery + _selfy;
            dest[destOffset + 2] = weight * _otherz + _selfz;
            dest[destOffset + 3] = weight * _otherw + _selfw;
            return dest;
        }
    }

    public static float[] calculateW_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _t0 = java.lang.Math.abs(_selfx);
            float _t1 = java.lang.Math.abs(_selfy);
            float _t2 = java.lang.Math.abs(_selfz);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            dest[destOffset] = _selfx;
            dest[destOffset + 1] = _selfy;
            dest[destOffset + 2] = _selfz;
            dest[destOffset + 3] = (float) java.lang.Math.sqrt(Math.max(0.0f, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f)))));
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _t0 = java.lang.Math.abs(_selfx);
            float _t1 = java.lang.Math.abs(_selfy);
            float _t2 = java.lang.Math.abs(_selfz);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            dest[destOffset] = _selfx;
            dest[destOffset + 1] = _selfy;
            dest[destOffset + 2] = _selfz;
            dest[destOffset + 3] = (float) java.lang.Math.sqrt(Math.max(0.0f, 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5));
            return dest;
        }
    }

    public static float[] exp_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_scalar_mulAdd(dest, destOffset, src, srcOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t2 = Math.exp(src[srcOffset + 3]);
        if (!(_t2 > -1.0f && _t2 < Float.POSITIVE_INFINITY)) {
            if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        float _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t10 = _t2 * (Math.sinWithCos(_t5) / _t5);
        if (_t4 > 0.0f) {
            dest[destOffset] = _selfx * _t10;
            dest[destOffset + 1] = _selfy * _t10;
            dest[destOffset + 2] = _selfz * _t10;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = Math.cosWithSin(_t5) * _t2;
        return dest;
    }

    /** {@code exp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] exp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t2 = Math.exp(src[srcOffset + 3]);
        if (!(_t2 > -1.0f && _t2 < Float.POSITIVE_INFINITY)) {
            if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        float _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t10 = _t2 * (Math.sinWithCos(_t5) / _t5);
        if (_t4 > 0.0f) {
            dest[destOffset] = _selfx * _t10;
            dest[destOffset + 1] = _selfy * _t10;
            dest[destOffset + 2] = _selfz * _t10;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        dest[destOffset + 3] = Math.cosWithSin(_t5) * _t2;
        return dest;
    }

    public static float[] exp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
        return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
    }

    public static float[] exp_degenerate_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset);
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

    /** {@code exp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] exp_degenerate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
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

    public static float[] log_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            float _t6 = Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) * (1.0f / (float) java.lang.Math.sqrt(_t2));
            if (_t2 > 0.0f) {
                dest[destOffset] = _selfx * _t6;
                dest[destOffset + 1] = _selfy * _t6;
                dest[destOffset + 2] = _selfz * _t6;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
            }
            dest[destOffset + 3] = Math.log((float) java.lang.Math.sqrt(java.lang.Math.fma(_selfw, _selfw, _t2)));
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            float _t6 = Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) * (1.0f / (float) java.lang.Math.sqrt(_t2));
            if (_t2 > 0.0f) {
                dest[destOffset] = _selfx * _t6;
                dest[destOffset + 1] = _selfy * _t6;
                dest[destOffset + 2] = _selfz * _t6;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
            }
            dest[destOffset + 3] = Math.log((float) java.lang.Math.sqrt(_selfw * _selfw + _t2));
            return dest;
        }
    }

    public static float[] normalize_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        }
    }

    public static float[] pow_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.pow_degenerate(dest, destOffset, src, srcOffset, t);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_scalar_fma(dest, destOffset, src, srcOffset, t);
        return pow_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, t);
    }

    public static float[] pow_degenerate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_scalar_fma(dest, destOffset, src, srcOffset, t);
        return pow_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, t);
    }

    /** {@code pow_degenerate_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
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

    /** {@code pow_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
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

    public static float[] makeRotationAxis_scalar(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dest[destOffset] = axisX * _t1;
        dest[destOffset + 1] = axisY * _t1;
        dest[destOffset + 2] = axisZ * _t1;
        dest[destOffset + 3] = Math.cosWithSin(_t0);
        return dest;
    }

    public static float[] makeRotationAxis_scalar(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dest[destOffset] = axis[axisOffset] * _t1;
        dest[destOffset + 1] = _axisy * _t1;
        dest[destOffset + 2] = _axisz * _t1;
        dest[destOffset + 3] = Math.cosWithSin(_t0);
        return dest;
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

    public static float[] makeRotationYXZ_scalar(float[] dest, int destOffset, float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_scalar_mulAdd(dest, destOffset, angleY, angleX, angleZ);
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dest[destOffset] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dest[destOffset + 1] = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        dest[destOffset + 2] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dest[destOffset + 3] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        return dest;
    }

    /** {@code makeRotationYXZ_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationYXZ_scalar_mulAdd(float[] dest, int destOffset, float angleY, float angleX, float angleZ) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dest[destOffset] = _t9 * _t5 + _t10 * _t8;
        dest[destOffset + 1] = _t10 * _t5 - _t9 * _t8;
        dest[destOffset + 2] = _t11 * _t8 - _t12 * _t5;
        dest[destOffset + 3] = _t12 * _t8 + _t11 * _t5;
        return dest;
    }

    /** cos(k pi/8) and sin(k pi/8), k = 0..4: the float quatArcAngle's rotations. */
    private static final double[] QUAT_ARC_ANGLE_COS = new double[] {1.0, 0x1.d906bcf328d46p-1, 0x1.6a09e667f3bcdp-1, 0x1.87de2a6aea963p-2, 0.0};
    private static final double[] QUAT_ARC_ANGLE_SIN = new double[] {0.0, 0x1.87de2a6aea963p-2, 0x1.6a09e667f3bcdp-1, 0x1.d906bcf328d46p-1, 1.0};

    /**
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]. With
     * |a-b|^2 = 4 - s and half the angle in [0, pi/2], that half is k pi/8 + asin(|a-b|/2
     * cos(k pi/8) - |a+b|/2 sin(k pi/8)) for the k (four comparisons of 4 - s) that keeps the
     * argument within sin(pi/16): there the arcsine's odd Taylor polynomial to x^11 (3e-10 of it
     * left out), in double, is exact to well below a float ulp. Within 0.5005 ulp of the angle,
     * and no call, where java.lang.Math.asin is one: slerp is 15-24% faster.
     */
    private static float quatArcAngle_fma(float s) {
        double d = 4.0 - s, sd = java.lang.Math.sqrt(d), ss = java.lang.Math.sqrt(s);
        int k = (d > 0x1.37ca1866b95cfp-3 ? 1 : 0) + (d > 0x1.3c10eaca8ab4fp+0 ? 1 : 0)
                + (d > 0x1.61f78a9abaa59p+1 ? 1 : 0) + (d > 0x1.ec835e79946a3p+1 ? 1 : 0);
        double x = 0.5 * java.lang.Math.fma(sd, QUAT_ARC_ANGLE_COS[k], -ss * QUAT_ARC_ANGLE_SIN[k]), t = x * x;
        double p = java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 0x1.6e8ba2e8ba2e9p-6, 0x1.f1c71c71c71c7p-6),
                0x1.6db6db6db6db7p-5), 0x1.3333333333333p-4), 0x1.5555555555555p-3);
        return (float) (k * (Math.PI / 4) + 2 * java.lang.Math.fma(x * t, p, x));
    }

    /**
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]. With
     * |a-b|^2 = 4 - s and half the angle in [0, pi/2], that half is k pi/8 + asin(|a-b|/2
     * cos(k pi/8) - |a+b|/2 sin(k pi/8)) for the k (four comparisons of 4 - s) that keeps the
     * argument within sin(pi/16): there the arcsine's odd Taylor polynomial to x^11 (3e-10 of it
     * left out), in double, is exact to well below a float ulp. Within 0.5005 ulp of the angle,
     * and no call, where java.lang.Math.asin is one: slerp is 15-24% faster.
     */
    private static float quatArcAngle_mulAdd(float s) {
        double d = 4.0 - s, sd = java.lang.Math.sqrt(d), ss = java.lang.Math.sqrt(s);
        int k = (d > 0x1.37ca1866b95cfp-3 ? 1 : 0) + (d > 0x1.3c10eaca8ab4fp+0 ? 1 : 0)
                + (d > 0x1.61f78a9abaa59p+1 ? 1 : 0) + (d > 0x1.ec835e79946a3p+1 ? 1 : 0);
        double x = 0.5 * (sd * QUAT_ARC_ANGLE_COS[k] - ss * QUAT_ARC_ANGLE_SIN[k]), t = x * x;
        double p = t * (t * (t * (t * 0x1.6e8ba2e8ba2e9p-6 + 0x1.f1c71c71c71c7p-6) + 0x1.6db6db6db6db7p-5) + 0x1.3333333333333p-4) + 0x1.5555555555555p-3;
        return (float) (k * (Math.PI / 4) + 2 * (x * t * p + x));
    }
}
