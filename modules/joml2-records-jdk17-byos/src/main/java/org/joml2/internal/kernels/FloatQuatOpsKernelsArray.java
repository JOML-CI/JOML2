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

    public static float[] invert_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3_inv = 1.0f / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            dest[destOffset] = _selfx * -_t3_inv;
            dest[destOffset + 1] = _selfy * -_t3_inv;
            dest[destOffset + 2] = _selfz * -_t3_inv;
            dest[destOffset + 3] = _selfw * _t3_inv;
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3_inv = 1.0f / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
            dest[destOffset] = _selfx * -_t3_inv;
            dest[destOffset + 1] = _selfy * -_t3_inv;
            dest[destOffset + 2] = _selfz * -_t3_inv;
            dest[destOffset + 3] = _selfw * _t3_inv;
            return dest;
        }
    }

    public static float[] add_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = otherX + src[srcOffset];
        dest[destOffset + 1] = otherY + _selfy;
        dest[destOffset + 2] = otherZ + _selfz;
        dest[destOffset + 3] = otherW + _selfw;
        return dest;
    }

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

    public static float[] sub_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset] - otherX;
        dest[destOffset + 1] = _selfy - otherY;
        dest[destOffset + 2] = _selfz - otherZ;
        dest[destOffset + 3] = _selfw - otherW;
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

    public static float[] getTwist_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float axisX, float axisY, float axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfw = src[srcOffset + 3];
            float _t2 = java.lang.Math.fma(axisZ, src[srcOffset + 2], java.lang.Math.fma(axisX, src[srcOffset], axisY * src[srcOffset + 1]));
            float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            dest[destOffset] = axisX * _t7;
            dest[destOffset + 1] = axisY * _t7;
            dest[destOffset + 2] = axisZ * _t7;
            dest[destOffset + 3] = _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f;
            return dest;
        } else {
            float _selfw = src[srcOffset + 3];
            float _t2 = axisZ * src[srcOffset + 2] + (axisX * src[srcOffset] + axisY * src[srcOffset + 1]);
            float _t4 = _selfw * _selfw + _t2 * _t2;
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            dest[destOffset] = axisX * _t7;
            dest[destOffset + 1] = axisY * _t7;
            dest[destOffset + 2] = axisZ * _t7;
            dest[destOffset + 3] = _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f;
            return dest;
        }
    }

    public static float[] getTwist_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_scalar_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = java.lang.Math.fma(_axisz, src[srcOffset + 2], java.lang.Math.fma(_axisx, src[srcOffset], _axisy * src[srcOffset + 1]));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        dest[destOffset] = _axisx * _t7;
        dest[destOffset + 1] = _axisy * _t7;
        dest[destOffset + 2] = _axisz * _t7;
        dest[destOffset + 3] = _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f;
        return dest;
    }

    /** {@code getTwist_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getTwist_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset) {
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _axisz * src[srcOffset + 2] + (_axisx * src[srcOffset] + _axisy * src[srcOffset + 1]);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        dest[destOffset] = _axisx * _t7;
        dest[destOffset + 1] = _axisy * _t7;
        dest[destOffset + 2] = _axisz * _t7;
        dest[destOffset + 3] = _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f;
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
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety))) < 0.0f ? -alpha : alpha;
        float _t10 = java.lang.Math.fma(_selfw, _t0, _targetw * _t5);
        float _t11 = java.lang.Math.fma(_selfz, _t0, _targetz * _t5);
        float _t12 = java.lang.Math.fma(_selfx, _t0, _targetx * _t5);
        float _t13 = java.lang.Math.fma(_selfy, _t0, _targety * _t5);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            dest[destOffset] = _t12 * _t18;
            dest[destOffset + 1] = _t13 * _t18;
            dest[destOffset + 2] = _t11 * _t18;
            dest[destOffset + 3] = _t10 * _t18;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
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
        float _t0 = 1.0f - alpha;
        float _t5 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety)) < 0.0f ? -alpha : alpha;
        float _t10 = _selfw * _t0 + _targetw * _t5;
        float _t11 = _selfz * _t0 + _targetz * _t5;
        float _t12 = _selfx * _t0 + _targetx * _t5;
        float _t13 = _selfy * _t0 + _targety * _t5;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            dest[destOffset] = _t12 * _t18;
            dest[destOffset + 1] = _t13 * _t18;
            dest[destOffset + 2] = _t11 * _t18;
            dest[destOffset + 3] = _t10 * _t18;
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
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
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
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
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
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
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
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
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

    public static float[] addScaled_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(weight, otherX, src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(weight, otherY, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(weight, otherZ, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(weight, otherW, _selfw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = weight * otherX + src[srcOffset];
            dest[destOffset + 1] = weight * otherY + _selfy;
            dest[destOffset + 2] = weight * otherZ + _selfz;
            dest[destOffset + 3] = weight * otherW + _selfw;
            return dest;
        }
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
        if (!(_t2 < Float.POSITIVE_INFINITY)) {
            if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        float _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
        dest[destOffset] = _selfx * _t11;
        dest[destOffset + 1] = _selfy * _t11;
        dest[destOffset + 2] = _selfz * _t11;
        dest[destOffset + 3] = Math.cosWithSin(_t5) * _t2;
        return dest;
    }

    /** {@code exp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] exp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _t2 = Math.exp(src[srcOffset + 3]);
        if (!(_t2 < Float.POSITIVE_INFINITY)) {
            if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        float _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
        dest[destOffset] = _selfx * _t11;
        dest[destOffset + 1] = _selfy * _t11;
        dest[destOffset + 2] = _selfz * _t11;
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
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        dest[destOffset] = _t3 * (_t3 * (_selfx * _t11));
        dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t11));
        dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t11));
        dest[destOffset + 3] = _t3 * (_t3 * Math.cosWithSin(_t6));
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
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        dest[destOffset] = _t3 * (_t3 * (_selfx * _t11));
        dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t11));
        dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t11));
        dest[destOffset + 3] = _t3 * (_t3 * Math.cosWithSin(_t6));
        return dest;
    }

    public static float[] log_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            dest[destOffset] = _selfx * _t7;
            dest[destOffset + 1] = _selfy * _t7;
            dest[destOffset + 2] = _selfz * _t7;
            dest[destOffset + 3] = 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2));
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            dest[destOffset] = _selfx * _t7;
            dest[destOffset + 1] = _selfy * _t7;
            dest[destOffset + 2] = _selfz * _t7;
            dest[destOffset + 3] = 0.5f * Math.log(_selfw * _selfw + _t2);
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
        return FloatQuatOpsKernelsArray.pow_degenerate_scalar(dest, destOffset, src, srcOffset, t);
    }

    public static float[] pow_degenerate_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, t);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        dest[destOffset] = _t15 * (_t15 * (_t9 * (_selfx * _t16)));
        dest[destOffset + 1] = _t15 * (_t15 * (_t9 * (_selfy * _t16)));
        dest[destOffset + 2] = _t15 * (_t15 * (_t9 * (_selfz * _t16)));
        dest[destOffset + 3] = _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f));
        return dest;
    }

    /** {@code pow_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(_selfw * _selfw + _t2))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        dest[destOffset] = _t15 * (_t15 * (_t9 * (_selfx * _t16)));
        dest[destOffset + 1] = _t15 * (_t15 * (_t9 * (_selfy * _t16)));
        dest[destOffset + 2] = _t15 * (_t15 * (_t9 * (_selfz * _t16)));
        dest[destOffset + 3] = _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f));
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f), java.lang.Math.fma(dirX, _t12, _t30));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_fma(float[] dest, int destOffset, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_s9859a898_2_fma(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_mulAdd(float[] dest, int destOffset, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_s9859a898_2_mulAdd(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_2_fma(float[] dest, int destOffset, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
        float _t107, _t108, _t109, _t110;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5f * (float) java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    _t109 = _sp2 * _t50;
                    _t110 = _sp2 * _t56;
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_2_mulAdd(float[] dest, int destOffset, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
        float _t107, _t108, _t109, _t110;
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5f * (float) java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    _t109 = _sp2 * _t50;
                    _t110 = _sp2 * _t56;
                }
            }
        }
        dest[destOffset] = _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109);
        dest[destOffset + 1] = _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108);
        dest[destOffset + 2] = _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107);
        dest[destOffset + 3] = _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return lookAlong_rh_s1ba54fd6_1(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, _t13, dirX * _t13, _t22, _t23, _t24, _t29, _t23 * _t29);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s1ba54fd6_1(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float _t13, float _t14, float _t22, float _t23, float _t24, float _t29, float _t30) {
        return lookAlong_rh_sb1cf8892_1_fma(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        return lookAlong_rh_sb1cf8892_1_mulAdd(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14);
    }

    /**
     * Piece 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_1_fma(float[] dest, int destOffset, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34, float _t38) {
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /**
     * Piece 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_1_mulAdd(float[] dest, int destOffset, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34, float _t38) {
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
        float _t108, _t109, _t110, _t111;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5f * (float) java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5f * (float) java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
        float _t108, _t109, _t110, _t111;
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5f * (float) java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5f * (float) java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108);
        dest[destOffset + 1] = _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111);
        dest[destOffset + 2] = _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110);
        dest[destOffset + 3] = _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111);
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
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return lookAlong_lh_seca95b12_1_fma(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return lookAlong_lh_seca95b12_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_1_fma(float[] dest, int destOffset, float _dirx, float _diry, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28) {
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        return lookAlong_lh_seca95b12_2_fma(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32))), 0.5f / (float) java.lang.Math.sqrt(_t62));
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_1_mulAdd(float[] dest, int destOffset, float _dirx, float _diry, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28) {
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        return lookAlong_lh_seca95b12_2_mulAdd(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30), 0.5f / (float) java.lang.Math.sqrt(_t62));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_fma(float[] dest, int destOffset, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2) {
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t65);
        float _t107, _t108, _t109, _t110;
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5f * (float) java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    _t109 = _sp2 * _t50;
                    _t110 = _sp2 * _t56;
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108);
        return lookAlong_lh_seca95b12_2_fma_sf35fc860_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 2 of {@code lookAlong_lh_seca95b12_2_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_2_fma_sf35fc860_1(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_mulAdd(float[] dest, int destOffset, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2) {
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t65);
        float _t107, _t108, _t109, _t110;
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5f * (float) java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5f * (float) java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    _t109 = _sp2 * _t50;
                    _t110 = _sp2 * _t56;
                }
            }
        }
        dest[destOffset] = _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109);
        dest[destOffset + 1] = _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108);
        dest[destOffset + 2] = _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107);
        dest[destOffset + 3] = _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108);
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
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        return lookAlong_rh_s79d54354_1_fma(dest, destOffset, _dirx, _diry, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), _t22, _t23, _t24, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24)));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        return lookAlong_rh_s79d54354_1_mulAdd(dest, destOffset, _dirx, _diry, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, _t22, _t23, _t24, _t23 * _t23 + (_t22 * _t22 + _t24 * _t24));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_fma(float[] dest, int destOffset, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t27) {
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f)))), 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_mulAdd(float[] dest, int destOffset, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t27) {
        float _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31), 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t22, float _t29, float _t30, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3) {
        float _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t67);
        float _t108, _t109, _t110, _t111;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5f * (float) java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5f * (float) java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108));
        return lookAlong_rh_s79d54354_2_fma_s9ad7d92d_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 2 of {@code lookAlong_rh_s79d54354_2_fma}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_2_fma_s9ad7d92d_1(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111);
        return lookAlong_rh_s79d54354_3_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t22, float _t29, float _t30, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3) {
        float _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t67);
        float _t108, _t109, _t110, _t111;
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5f * (float) java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5f * (float) java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5f * (float) java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108);
        return lookAlong_rh_s79d54354_2_mulAdd_s38b35eea_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 2 of {@code lookAlong_rh_s79d54354_2_mulAdd}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_2_mulAdd_s38b35eea_1(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        dest[destOffset + 1] = _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111);
        return lookAlong_rh_s79d54354_3_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_3_fma(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111);
        return dest;
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_3_mulAdd(float[] dest, int destOffset, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        dest[destOffset + 2] = _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110);
        dest[destOffset + 3] = _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f), java.lang.Math.fma(dirX, _t12, _t30));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return lookAlong_rh_s193180e_1(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, _t13, dirX * _t13, _t22, _t23, _t24, _t29, _t23 * _t29);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s193180e_1(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float _t13, float _t14, float _t22, float _t23, float _t24, float _t29, float _t30) {
        return lookAlong_rh_sb1cf8892_1_fma(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        return lookAlong_rh_sb1cf8892_1_mulAdd(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14);
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return lookAlong_lh_seca95b12_1_fma(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return lookAlong_lh_seca95b12_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        return lookAlong_rh_s67750d98_1_fma(dest, destOffset, epsilon, _dirx, _diry, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), _t22, _t23, _t24, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24)));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        return lookAlong_rh_s67750d98_1_mulAdd(dest, destOffset, epsilon, _dirx, _diry, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, _t22, _t23, _t24, _t23 * _t23 + (_t22 * _t22 + _t24 * _t24));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_fma(float[] dest, int destOffset, float epsilon, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t27) {
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f)))), 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_mulAdd(float[] dest, int destOffset, float epsilon, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t27) {
        float _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31), 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63));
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
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_fma(float[] dest, int destOffset, float dirY, float dirZ, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t38, float _t45) {
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_s615e211c_2_fma(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, java.lang.Math.fma(dirY, _t12, _t46), java.lang.Math.fma(dirY, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_mulAdd(float[] dest, int destOffset, float dirY, float dirZ, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t38, float _t45) {
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_s615e211c_2_mulAdd(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, dirY * _t12 + _t46, dirY * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_2_fma(float[] dest, int destOffset, float dirZ, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t38, float _t45, float _t50, float _t51, float _t55, float _t56, float _t59, float _sp0, float _t61, float _t62, float _t63, float _sp2, float _sp3, float _sp1) {
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            dest[destOffset] = _sp0 * _t51;
            dest[destOffset + 1] = _sp0 * _t38;
            dest[destOffset + 2] = _sp0 * _t56;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t61);
                dest[destOffset + 1] = _sp3 * _t55;
                dest[destOffset + 2] = _sp3 * _t33;
                dest[destOffset + 3] = _sp3 * _t51;
            } else {
                if (_t45 > _t13) {
                    dest[destOffset] = _sp1 * _t55;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    dest[destOffset + 2] = _sp1 * _t50;
                    dest[destOffset + 3] = _sp1 * _t38;
                } else {
                    dest[destOffset] = _sp2 * _t33;
                    dest[destOffset + 1] = _sp2 * _t50;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    dest[destOffset + 3] = _sp2 * _t56;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_2_mulAdd(float[] dest, int destOffset, float dirZ, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t38, float _t45, float _t50, float _t51, float _t55, float _t56, float _t59, float _sp0, float _t61, float _t62, float _t63, float _sp2, float _sp3, float _sp1) {
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            dest[destOffset] = _sp0 * _t51;
            dest[destOffset + 1] = _sp0 * _t38;
            dest[destOffset + 2] = _sp0 * _t56;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t61);
                dest[destOffset + 1] = _sp3 * _t55;
                dest[destOffset + 2] = _sp3 * _t33;
                dest[destOffset + 3] = _sp3 * _t51;
            } else {
                if (_t45 > _t13) {
                    dest[destOffset] = _sp1 * _t55;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    dest[destOffset + 2] = _sp1 * _t50;
                    dest[destOffset + 3] = _sp1 * _t38;
                } else {
                    dest[destOffset] = _sp2 * _t33;
                    dest[destOffset + 1] = _sp2 * _t50;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    dest[destOffset + 3] = _sp2 * _t56;
                }
            }
        }
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t24, _t29, _t30, _t31, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_fma(float[] dest, int destOffset, float dirY, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34, float _t38, float _t46) {
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        return makeRotationLookAlong_rh_sa38f86b6_2_fma(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62), _t66, 0.5f / (float) java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(float[] dest, int destOffset, float dirY, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34, float _t38, float _t46) {
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62), _t66, 0.5f / (float) java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_2_fma(float[] dest, int destOffset, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t53, float _t56, float _t57, float _t60, float _t61, float _t62, float _sp3, float _sp0, float _sp1, float _t66, float _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            dest[destOffset] = _sp0 * _t53;
            dest[destOffset + 1] = _sp0 * _t34;
            dest[destOffset + 2] = _sp0 * _t57;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t61);
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t60);
                dest[destOffset + 1] = _sp3 * _t56;
                dest[destOffset + 2] = _sp3 * _t38;
                dest[destOffset + 3] = _sp3 * _t53;
            } else {
                if (_t46 > -_t15) {
                    dest[destOffset] = _sp1 * _t56;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    dest[destOffset + 2] = _sp1 * _t52;
                    dest[destOffset + 3] = _sp1 * _t34;
                } else {
                    dest[destOffset] = _sp2 * _t38;
                    dest[destOffset + 1] = _sp2 * _t52;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 3] = _sp2 * _t57;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(float[] dest, int destOffset, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t53, float _t56, float _t57, float _t60, float _t61, float _t62, float _sp3, float _sp0, float _sp1, float _t66, float _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            dest[destOffset] = _sp0 * _t53;
            dest[destOffset + 1] = _sp0 * _t34;
            dest[destOffset + 2] = _sp0 * _t57;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t61);
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t60);
                dest[destOffset + 1] = _sp3 * _t56;
                dest[destOffset + 2] = _sp3 * _t38;
                dest[destOffset + 3] = _sp3 * _t53;
            } else {
                if (_t46 > -_t15) {
                    dest[destOffset] = _sp1 * _t56;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    dest[destOffset + 2] = _sp1 * _t52;
                    dest[destOffset + 3] = _sp1 * _t34;
                } else {
                    dest[destOffset] = _sp2 * _t38;
                    dest[destOffset + 1] = _sp2 * _t52;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t66);
                    dest[destOffset + 3] = _sp2 * _t57;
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
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _dirx, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, 1.0f - _t21 * _t28);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_fma(float[] dest, int destOffset, float _dirx, float _diry, float _dirz, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32) {
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_s615e211c_2_fma(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t46), java.lang.Math.fma(_diry, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(float[] dest, int destOffset, float _dirx, float _diry, float _dirz, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32) {
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_s615e211c_2_mulAdd(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t46, _diry * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _dirx, _diry, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29, _t24 * _t29);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _dirx, _diry, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29, _t24 * _t29);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_fma(float[] dest, int destOffset, float _dirx, float _diry, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32) {
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        return makeRotationLookAlong_rh_sa38f86b6_2_fma(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62), _t66, 0.5f / (float) java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_mulAdd(float[] dest, int destOffset, float _dirx, float _diry, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32) {
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_sa38f86b6_2_mulAdd(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62), _t66, 0.5f / (float) java.lang.Math.sqrt(_t66));
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t24, _t29, _t30, _t31, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _dirx, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, 1.0f - _t21 * _t28);
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _dirx, _diry, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29, _t24 * _t29);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _dirx, _diry, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29, _t24 * _t29);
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
