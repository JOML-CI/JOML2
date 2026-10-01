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
 * Scalar/Unsafe kernel leaves of {@link DoubleQuatOps} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code DoubleQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class DoubleQuatOpsKernelsArray {
    private DoubleQuatOpsKernelsArray() {}

    public static double[] invert_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t3_inv = 1.0 / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            dest[destOffset] = _selfx * -_t3_inv;
            dest[destOffset + 1] = _selfy * -_t3_inv;
            dest[destOffset + 2] = _selfz * -_t3_inv;
            dest[destOffset + 3] = _selfw * _t3_inv;
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t3_inv = 1.0 / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
            dest[destOffset] = _selfx * -_t3_inv;
            dest[destOffset + 1] = _selfy * -_t3_inv;
            dest[destOffset + 2] = _selfz * -_t3_inv;
            dest[destOffset + 3] = _selfw * _t3_inv;
            return dest;
        }
    }

    public static double[] add_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        dest[destOffset] = otherX + src[srcOffset];
        dest[destOffset + 1] = otherY + _selfy;
        dest[destOffset + 2] = otherZ + _selfz;
        dest[destOffset + 3] = otherW + _selfw;
        return dest;
    }

    public static double[] add_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _otherw = other[otherOffset + 3];
        dest[destOffset] = other[otherOffset] + src[srcOffset];
        dest[destOffset + 1] = _othery + _selfy;
        dest[destOffset + 2] = _otherz + _selfz;
        dest[destOffset + 3] = _otherw + _selfw;
        return dest;
    }

    public static double[] mul_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        dest[destOffset] = scalar * src[srcOffset];
        dest[destOffset + 1] = scalar * _selfy;
        dest[destOffset + 2] = scalar * _selfz;
        dest[destOffset + 3] = scalar * _selfw;
        return dest;
    }

    public static double[] negate_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        dest[destOffset] = -src[srcOffset];
        dest[destOffset + 1] = -_selfy;
        dest[destOffset + 2] = -_selfz;
        dest[destOffset + 3] = -_selfw;
        return dest;
    }

    public static double[] sub_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset] - otherX;
        dest[destOffset + 1] = _selfy - otherY;
        dest[destOffset + 2] = _selfz - otherZ;
        dest[destOffset + 3] = _selfw - otherW;
        return dest;
    }

    public static double[] sub_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _otherw = other[otherOffset + 3];
        dest[destOffset] = src[srcOffset] - other[otherOffset];
        dest[destOffset + 1] = _selfy - _othery;
        dest[destOffset + 2] = _selfz - _otherz;
        dest[destOffset + 3] = _selfw - _otherw;
        return dest;
    }

    public static double[] set_scalar(double[] dest, int destOffset, double[] v, int vOffset) {
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        double _vw = v[vOffset + 3];
        dest[destOffset] = v[vOffset];
        dest[destOffset + 1] = _vy;
        dest[destOffset + 2] = _vz;
        dest[destOffset + 3] = _vw;
        return dest;
    }

    public static double[] toDualQuat_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _selfy;
        dest[destOffset + 2] = _selfz;
        dest[destOffset + 3] = _selfw;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = 0.0;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = 0.0;
        return dest;
    }

    public static double[] getTwist_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfw = src[srcOffset + 3];
            double _t2 = java.lang.Math.fma(axisZ, src[srcOffset + 2], java.lang.Math.fma(axisX, src[srcOffset], axisY * src[srcOffset + 1]));
            double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            dest[destOffset] = axisX * _t7;
            dest[destOffset + 1] = axisY * _t7;
            dest[destOffset + 2] = axisZ * _t7;
            dest[destOffset + 3] = _t4 > 1.0E-30 ? _selfw * _t5 : 1.0;
            return dest;
        } else {
            double _selfw = src[srcOffset + 3];
            double _t2 = axisZ * src[srcOffset + 2] + (axisX * src[srcOffset] + axisY * src[srcOffset + 1]);
            double _t4 = _selfw * _selfw + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            dest[destOffset] = axisX * _t7;
            dest[destOffset + 1] = axisY * _t7;
            dest[destOffset + 2] = axisZ * _t7;
            dest[destOffset + 3] = _t4 > 1.0E-30 ? _selfw * _t5 : 1.0;
            return dest;
        }
    }

    public static double[] getTwist_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_scalar_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = java.lang.Math.fma(_axisz, src[srcOffset + 2], java.lang.Math.fma(_axisx, src[srcOffset], _axisy * src[srcOffset + 1]));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest[destOffset] = _axisx * _t7;
        dest[destOffset + 1] = _axisy * _t7;
        dest[destOffset + 2] = _axisz * _t7;
        dest[destOffset + 3] = _t4 > 1.0E-30 ? _selfw * _t5 : 1.0;
        return dest;
    }

    /** {@code getTwist_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] getTwist_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset) {
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = _axisz * src[srcOffset + 2] + (_axisx * src[srcOffset] + _axisy * src[srcOffset + 1]);
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest[destOffset] = _axisx * _t7;
        dest[destOffset + 1] = _axisy * _t7;
        dest[destOffset + 2] = _axisz * _t7;
        dest[destOffset + 3] = _t4 > 1.0E-30 ? _selfw * _t5 : 1.0;
        return dest;
    }

    public static double[] makeZero_scalar(double[] dest, int destOffset) {
        dest[destOffset] = 0.0;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = 0.0;
        return dest;
    }

    public static double[] lerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
            return dest;
        }
    }

    public static double[] lerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _othery = other[otherOffset + 1];
            double _otherz = other[otherOffset + 2];
            double _otherw = other[otherOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, other[otherOffset] - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _othery = other[otherOffset + 1];
            double _otherz = other[otherOffset + 2];
            double _otherw = other[otherOffset + 3];
            dest[destOffset] = t * (other[otherOffset] - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
            return dest;
        }
    }

    public static double[] nlerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(alpha, target[targetOffset + 3], src[srcOffset + 3] * _t0);
        double _t6 = java.lang.Math.fma(alpha, target[targetOffset + 2], src[srcOffset + 2] * _t0);
        double _t7 = java.lang.Math.fma(alpha, target[targetOffset], src[srcOffset] * _t0);
        double _t8 = java.lang.Math.fma(alpha, target[targetOffset + 1], src[srcOffset + 1] * _t0);
        double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest[destOffset] = _t7 * _t13;
            dest[destOffset + 1] = _t8 * _t13;
            dest[destOffset + 2] = _t6 * _t13;
            dest[destOffset + 3] = _t5 * _t13;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
            dest[destOffset + 3] = 0.0;
        }
        return dest;
    }

    /** {@code nlerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] nlerp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _t0 = 1.0 - alpha;
        double _t5 = alpha * target[targetOffset + 3] + src[srcOffset + 3] * _t0;
        double _t6 = alpha * target[targetOffset + 2] + src[srcOffset + 2] * _t0;
        double _t7 = alpha * target[targetOffset] + src[srcOffset] * _t0;
        double _t8 = alpha * target[targetOffset + 1] + src[srcOffset + 1] * _t0;
        double _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest[destOffset] = _t7 * _t13;
            dest[destOffset + 1] = _t8 * _t13;
            dest[destOffset + 2] = _t6 * _t13;
            dest[destOffset + 3] = _t5 * _t13;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
            dest[destOffset + 3] = 0.0;
        }
        return dest;
    }

    public static double[] nlerpShortest_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety))) < 0.0 ? -alpha : alpha;
        double _t10 = java.lang.Math.fma(_selfw, _t0, _targetw * _t5);
        double _t11 = java.lang.Math.fma(_selfz, _t0, _targetz * _t5);
        double _t12 = java.lang.Math.fma(_selfx, _t0, _targetx * _t5);
        double _t13 = java.lang.Math.fma(_selfy, _t0, _targety * _t5);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            dest[destOffset] = _t12 * _t18;
            dest[destOffset + 1] = _t13 * _t18;
            dest[destOffset + 2] = _t11 * _t18;
            dest[destOffset + 3] = _t10 * _t18;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
            dest[destOffset + 3] = 0.0;
        }
        return dest;
    }

    /** {@code nlerpShortest_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] nlerpShortest_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t0 = 1.0 - alpha;
        double _t5 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety)) < 0.0 ? -alpha : alpha;
        double _t10 = _selfw * _t0 + _targetw * _t5;
        double _t11 = _selfz * _t0 + _targetz * _t5;
        double _t12 = _selfx * _t0 + _targetx * _t5;
        double _t13 = _selfy * _t0 + _targety * _t5;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            dest[destOffset] = _t12 * _t18;
            dest[destOffset + 1] = _t13 * _t18;
            dest[destOffset + 2] = _t11 * _t18;
            dest[destOffset + 3] = _t10 * _t18;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
            dest[destOffset + 3] = 0.0;
        }
        return dest;
    }

    public static double[] slerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_scalar_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return slerp_scalar_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code slerp_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = _selfw + targetW;
        double _t3 = _selfz + targetZ;
        double _t4 = _selfx + targetX;
        double _t5 = _selfy + targetY;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct5 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct5 > 2.0E-14 && _ct5 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct5;
        double _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t10, 1.0), _t22, Math.cosWithSin(_t14));
        double _t25, _t26;
        if (alpha < 0.5) {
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
    private static double[] slerp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = _selfw + targetW;
        double _t3 = _selfz + targetZ;
        double _t4 = _selfx + targetX;
        double _t5 = _selfy + targetY;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct5 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct5 > 2.0E-14 && _ct5 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct5;
        double _t24 = (1.0 - 0.5 * _t10) * _t22 + Math.cosWithSin(_t14);
        double _t25, _t26;
        if (alpha < 0.5) {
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

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return DoubleQuatOpsSimd.slerp_degenerate_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return DoubleQuatOpsSimd.slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        }
        return DoubleQuatOpsKernelsArray.slerp_degenerate_scalar(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    public static double[] slerp_degenerate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t1 = _selfw + targetW;
        double _t2 = _selfz + targetZ;
        double _t3 = _selfx + targetX;
        double _t4 = _selfy + targetY;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, targetX * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, targetY * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, targetZ * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, targetW * _t14);
        return dest;
    }

    /** {@code slerp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t1 = _selfw + targetW;
        double _t2 = _selfz + targetZ;
        double _t3 = _selfx + targetX;
        double _t4 = _selfy + targetY;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        dest[destOffset] = _selfx * _t13 + targetX * _t14;
        dest[destOffset + 1] = _selfy * _t13 + targetY * _t14;
        dest[destOffset + 2] = _selfz * _t13 + targetZ * _t14;
        dest[destOffset + 3] = _selfw * _t13 + targetW * _t14;
        return dest;
    }

    public static double[] slerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_scalar_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerp_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    /** {@code slerp_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t2 = _selfw + _targetw;
        double _t3 = _selfz + _targetz;
        double _t4 = _selfx + _targetx;
        double _t5 = _selfy + _targety;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct5 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct5 > 2.0E-14 && _ct5 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct5;
        double _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t10, 1.0), _t22, Math.cosWithSin(_t14));
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t25, _targetx * _t26);
        return slerp_scalar_fma_s1fd38059_1(dest, destOffset, _selfy, _selfz, _selfw, _targety, _targetz, _targetw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_scalar_fma}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_scalar_fma_s1fd38059_1(double[] dest, int destOffset, double _selfy, double _selfz, double _selfw, double _targety, double _targetz, double _targetw, double _t25, double _t26) {
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t25, _targety * _t26);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t25, _targetz * _t26);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t25, _targetw * _t26);
        return dest;
    }

    /** {@code slerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t2 = _selfw + _targetw;
        double _t3 = _selfz + _targetz;
        double _t4 = _selfx + _targetx;
        double _t5 = _selfy + _targety;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct5 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct5 > 2.0E-14 && _ct5 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct5;
        double _t24 = (1.0 - 0.5 * _t10) * _t22 + Math.cosWithSin(_t14);
        double _t25, _t26;
        if (alpha < 0.5) {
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

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return DoubleQuatOpsSimd.slerp_degenerate_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
            return DoubleQuatOpsSimd.slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        }
        return DoubleQuatOpsKernelsArray.slerp_degenerate_scalar(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static double[] slerp_degenerate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t1 = _selfw + _targetw;
        double _t2 = _selfz + _targetz;
        double _t3 = _selfx + _targetx;
        double _t4 = _selfy + _targety;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, _targetx * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, _targety * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, _targetz * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, _targetw * _t14);
        return dest;
    }

    /** {@code slerp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
        double _t1 = _selfw + _targetw;
        double _t2 = _selfz + _targetz;
        double _t3 = _selfx + _targetx;
        double _t4 = _selfy + _targety;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        dest[destOffset] = _selfx * _t13 + _targetx * _t14;
        dest[destOffset + 1] = _selfy * _t13 + _targety * _t14;
        dest[destOffset + 2] = _selfz * _t13 + _targetz * _t14;
        dest[destOffset + 3] = _selfw * _t13 + _targetw * _t14;
        return dest;
    }

    public static double[] addScaled_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(weight, otherX, src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(weight, otherY, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(weight, otherZ, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(weight, otherW, _selfw);
            return dest;
        } else {
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            dest[destOffset] = weight * otherX + src[srcOffset];
            dest[destOffset + 1] = weight * otherY + _selfy;
            dest[destOffset + 2] = weight * otherZ + _selfz;
            dest[destOffset + 3] = weight * otherW + _selfw;
            return dest;
        }
    }

    public static double[] addScaled_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _othery = other[otherOffset + 1];
            double _otherz = other[otherOffset + 2];
            double _otherw = other[otherOffset + 3];
            dest[destOffset] = java.lang.Math.fma(weight, other[otherOffset], src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(weight, _othery, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(weight, _otherz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(weight, _otherw, _selfw);
            return dest;
        } else {
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _othery = other[otherOffset + 1];
            double _otherz = other[otherOffset + 2];
            double _otherw = other[otherOffset + 3];
            dest[destOffset] = weight * other[otherOffset] + src[srcOffset];
            dest[destOffset + 1] = weight * _othery + _selfy;
            dest[destOffset + 2] = weight * _otherz + _selfz;
            dest[destOffset + 3] = weight * _otherw + _selfw;
            return dest;
        }
    }

    public static double[] calculateW_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _t0 = java.lang.Math.abs(_selfx);
            double _t1 = java.lang.Math.abs(_selfy);
            double _t2 = java.lang.Math.abs(_selfz);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            dest[destOffset] = _selfx;
            dest[destOffset + 1] = _selfy;
            dest[destOffset + 2] = _selfz;
            dest[destOffset + 3] = java.lang.Math.sqrt(Math.max(0.0, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0)))));
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _t0 = java.lang.Math.abs(_selfx);
            double _t1 = java.lang.Math.abs(_selfy);
            double _t2 = java.lang.Math.abs(_selfz);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            dest[destOffset] = _selfx;
            dest[destOffset + 1] = _selfy;
            dest[destOffset + 2] = _selfz;
            dest[destOffset + 3] = java.lang.Math.sqrt(Math.max(0.0, 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5));
            return dest;
        }
    }

    public static double[] exp_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_scalar_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = Math.exp(src[srcOffset + 3]);
        if (!(_t2 < Double.POSITIVE_INFINITY)) {
            if (SimdSupport.DOUBLE_COLUMNS) return DoubleQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return DoubleQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        double _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t5 = java.lang.Math.sqrt(_t4);
        double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
        dest[destOffset] = _selfx * _t11;
        dest[destOffset + 1] = _selfy * _t11;
        dest[destOffset + 2] = _selfz * _t11;
        dest[destOffset + 3] = Math.cosWithSin(_t5) * _t2;
        return dest;
    }

    /** {@code exp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] exp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = Math.exp(src[srcOffset + 3]);
        if (!(_t2 < Double.POSITIVE_INFINITY)) {
            if (SimdSupport.DOUBLE_COLUMNS) return DoubleQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
            return DoubleQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
        }
        double _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t5 = java.lang.Math.sqrt(_t4);
        double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
        dest[destOffset] = _selfx * _t11;
        dest[destOffset + 1] = _selfy * _t11;
        dest[destOffset + 2] = _selfz * _t11;
        dest[destOffset + 3] = Math.cosWithSin(_t5) * _t2;
        return dest;
    }

    public static double[] exp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) return DoubleQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
        return DoubleQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
    }

    public static double[] exp_degenerate_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t3 = Math.min(Math.exp(0.5 * src[srcOffset + 3]), 1.7976931348623157E308);
        double _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        dest[destOffset] = _t3 * (_t3 * (_selfx * _t11));
        dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t11));
        dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t11));
        dest[destOffset + 3] = _t3 * (_t3 * Math.cosWithSin(_t6));
        return dest;
    }

    /** {@code exp_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] exp_degenerate_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t3 = Math.min(Math.exp(0.5 * src[srcOffset + 3]), 1.7976931348623157E308);
        double _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        dest[destOffset] = _t3 * (_t3 * (_selfx * _t11));
        dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t11));
        dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t11));
        dest[destOffset + 3] = _t3 * (_t3 * Math.cosWithSin(_t6));
        return dest;
    }

    public static double[] log_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), _selfw) / java.lang.Math.sqrt(_t2) : 0.0;
            dest[destOffset] = _selfx * _t7;
            dest[destOffset + 1] = _selfy * _t7;
            dest[destOffset + 2] = _selfz * _t7;
            dest[destOffset + 3] = 0.5 * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2));
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), _selfw) / java.lang.Math.sqrt(_t2) : 0.0;
            dest[destOffset] = _selfx * _t7;
            dest[destOffset + 1] = _selfy * _t7;
            dest[destOffset + 2] = _selfz * _t7;
            dest[destOffset + 3] = 0.5 * Math.log(_selfw * _selfw + _t2);
            return dest;
        }
    }

    public static double[] normalize_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0;
                dest[destOffset + 1] = 0.0;
                dest[destOffset + 2] = 0.0;
                dest[destOffset + 3] = 0.0;
            }
            return dest;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _selfz = src[srcOffset + 2];
            double _selfw = src[srcOffset + 3];
            double _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0;
                dest[destOffset + 1] = 0.0;
                dest[destOffset + 2] = 0.0;
                dest[destOffset + 3] = 0.0;
            }
            return dest;
        }
    }

    public static double[] pow_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        if (SimdSupport.DOUBLE_COLUMNS) return DoubleQuatOpsSimd.pow_degenerate(dest, destOffset, src, srcOffset, t);
        return DoubleQuatOpsKernelsArray.pow_degenerate_scalar(dest, destOffset, src, srcOffset, t);
    }

    public static double[] pow_degenerate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_scalar_mulAdd(dest, destOffset, src, srcOffset, t);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        dest[destOffset] = _t15 * (_t15 * (_t9 * (_selfx * _t16)));
        dest[destOffset + 1] = _t15 * (_t15 * (_t9 * (_selfy * _t16)));
        dest[destOffset + 2] = _t15 * (_t15 * (_t9 * (_selfz * _t16)));
        dest[destOffset + 3] = _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0));
        return dest;
    }

    /** {@code pow_degenerate_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] pow_degenerate_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(_selfw * _selfw + _t2))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        dest[destOffset] = _t15 * (_t15 * (_t9 * (_selfx * _t16)));
        dest[destOffset + 1] = _t15 * (_t15 * (_t9 * (_selfy * _t16)));
        dest[destOffset + 2] = _t15 * (_t15 * (_t9 * (_selfz * _t16)));
        dest[destOffset + 3] = _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0));
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_s62f659ca_1_fma(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, _t14, dirY * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_s62f659ca_1_mulAdd(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, _t14, dirY * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_1_fma(double[] dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37) {
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_s62f659ca_2_fma(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_1_mulAdd(double[] dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37) {
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_s62f659ca_2_mulAdd(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_2_fma(double[] dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
        double _t107, _t108, _t109, _t110;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5 * java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5 * java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5 * java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5 * java.lang.Math.sqrt(_t62);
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
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_2_mulAdd(double[] dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
        double _t107, _t108, _t109, _t110;
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            _t107 = _sp0 * _t52;
            _t108 = _sp0 * _t56;
            _t109 = _sp0 * _t37;
            _t110 = 0.5 * java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                _t107 = 0.5 * java.lang.Math.sqrt(_t61);
                _t108 = _sp3 * _t33;
                _t109 = _sp3 * _t55;
                _t110 = _sp3 * _t52;
            } else {
                if (_t45 > _t13) {
                    _t107 = _sp1 * _t55;
                    _t108 = _sp1 * _t50;
                    _t109 = 0.5 * java.lang.Math.sqrt(_t65);
                    _t110 = _sp1 * _t37;
                } else {
                    _t107 = _sp2 * _t33;
                    _t108 = 0.5 * java.lang.Math.sqrt(_t62);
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

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return lookAlong_rh_s90611efc_1_fma(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, _t15, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return lookAlong_rh_s90611efc_1_mulAdd(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, _t15, dirY * _t13, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s90611efc_1_fma(double[] dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_s90611efc_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s90611efc_1_mulAdd(double[] dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_s90611efc_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s90611efc_2_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
        double _t108, _t109, _t110, _t111;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5 * java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5 * java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5 * java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5 * java.lang.Math.sqrt(_t67);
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
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s90611efc_2_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
        double _t108, _t109, _t110, _t111;
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            _t108 = _sp0 * _t34;
            _t109 = 0.5 * java.lang.Math.sqrt(_t61);
            _t110 = _sp0 * _t54;
            _t111 = _sp0 * _t57;
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                _t108 = _sp1 * _t56;
                _t109 = _sp1 * _t54;
                _t110 = 0.5 * java.lang.Math.sqrt(_t60);
                _t111 = _sp1 * _t38;
            } else {
                if (_t46 > -_t15) {
                    _t108 = 0.5 * java.lang.Math.sqrt(_t63);
                    _t109 = _sp3 * _t34;
                    _t110 = _sp3 * _t56;
                    _t111 = _sp3 * _t52;
                } else {
                    _t108 = _sp2 * _t52;
                    _t109 = _sp2 * _t57;
                    _t110 = _sp2 * _t38;
                    _t111 = 0.5 * java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108);
        dest[destOffset + 1] = _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111);
        dest[destOffset + 2] = _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110);
        dest[destOffset + 3] = _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_sf22bfa3e_1_fma(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_sf22bfa3e_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_1_fma(double[] dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30, double _t31) {
        double _t32 = java.lang.Math.fma(-_t21, _t28, 1.0);
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_s62f659ca_2_fma(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_1_mulAdd(double[] dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30, double _t31) {
        double _t32 = 1.0 - _t21 * _t28;
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_s62f659ca_2_mulAdd(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_s497d3370_1_fma(dest, destOffset, _dirx, _diry, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_s497d3370_1_mulAdd(dest, destOffset, _dirx, _diry, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29);
    }

    /**
     * Piece 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s497d3370_1_fma(double[] dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29, double _t30, double _t31) {
        double _t32 = _t24 * _t29;
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_s90611efc_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /**
     * Piece 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s497d3370_1_mulAdd(double[] dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29, double _t30, double _t31) {
        double _t32 = _t24 * _t29;
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_s90611efc_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_s62f659ca_1_fma(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, _t14, dirY * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_s62f659ca_1_mulAdd(dest, destOffset, dirY, dirZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t12, dirZ * _t12, _t14, dirY * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return lookAlong_rh_s63fca90f_1_fma(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return lookAlong_rh_s63fca90f_1_mulAdd(dest, destOffset, dirY, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -dirZ, _t13, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s63fca90f_1_fma(double[] dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_s90611efc_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s63fca90f_1_mulAdd(double[] dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_s90611efc_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_sf22bfa3e_1_fma(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_sf22bfa3e_1_mulAdd(dest, destOffset, _dirx, _diry, _dirz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_s497d3370_1_fma(dest, destOffset, _dirx, _diry, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_s497d3370_1_mulAdd(dest, destOffset, _dirx, _diry, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29);
    }

    public static double[] makeRotationAxis_scalar(double[] dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dest[destOffset] = axisX * _t1;
        dest[destOffset + 1] = axisY * _t1;
        dest[destOffset + 2] = axisZ * _t1;
        dest[destOffset + 3] = Math.cosWithSin(_t0);
        return dest;
    }

    public static double[] makeRotationAxis_scalar(double[] dest, int destOffset, double[] axis, int axisOffset, double angle) {
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dest[destOffset] = axis[axisOffset] * _t1;
        dest[destOffset + 1] = _axisy * _t1;
        dest[destOffset + 2] = _axisz * _t1;
        dest[destOffset + 3] = Math.cosWithSin(_t0);
        return dest;
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, _t15, _t21, _t23, _t28, _t29, _t30, _t31, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_t14, _t31, -(_t15 * _t29)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, _t15, _t21, _t23, _t28, _t29, _t30, _t31, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _t14 * _t31 - _t15 * _t29);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_fma(double[] dest, int destOffset, double dirY, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38, double _t45, double _t46) {
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_s4a191ef7_2_fma(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, java.lang.Math.fma(dirY, _t12, _t46), java.lang.Math.fma(dirY, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(double[] dest, int destOffset, double dirY, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38, double _t45, double _t46) {
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, dirY * _t12 + _t46, dirY * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_2_fma(double[] dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            dest[destOffset] = _sp0 * _t51;
            dest[destOffset + 1] = _sp0 * _t38;
            dest[destOffset + 2] = _sp0 * _t56;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t61);
                dest[destOffset + 1] = _sp3 * _t55;
                dest[destOffset + 2] = _sp3 * _t33;
                dest[destOffset + 3] = _sp3 * _t51;
            } else {
                if (_t45 > _t13) {
                    dest[destOffset] = _sp1 * _t55;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t63);
                    dest[destOffset + 2] = _sp1 * _t50;
                    dest[destOffset + 3] = _sp1 * _t38;
                } else {
                    dest[destOffset] = _sp2 * _t33;
                    dest[destOffset + 1] = _sp2 * _t50;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t62);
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
    private static double[] makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(double[] dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            dest[destOffset] = _sp0 * _t51;
            dest[destOffset + 1] = _sp0 * _t38;
            dest[destOffset + 2] = _sp0 * _t56;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t59);
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t61);
                dest[destOffset + 1] = _sp3 * _t55;
                dest[destOffset + 2] = _sp3 * _t33;
                dest[destOffset + 3] = _sp3 * _t51;
            } else {
                if (_t45 > _t13) {
                    dest[destOffset] = _sp1 * _t55;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t63);
                    dest[destOffset + 2] = _sp1 * _t50;
                    dest[destOffset + 3] = _sp1 * _t38;
                } else {
                    dest[destOffset] = _sp2 * _t33;
                    dest[destOffset + 1] = _sp2 * _t50;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t62);
                    dest[destOffset + 3] = _sp2 * _t56;
                }
            }
        }
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, _t16, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, _t32, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(_t16, _t31, -_t14 * _t32));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, _t16, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t32, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t16 * _t31 - _t14 * _t32);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_fma(double[] dest, int destOffset, double dirY, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46, double _t47) {
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_s4129997d_2_fma(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_mulAdd(double[] dest, int destOffset, double dirY, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46, double _t47) {
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_s4129997d_2_mulAdd(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_2_fma(double[] dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            dest[destOffset] = _sp0 * _t53;
            dest[destOffset + 1] = _sp0 * _t34;
            dest[destOffset + 2] = _sp0 * _t57;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t61);
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t60);
                dest[destOffset + 1] = _sp3 * _t56;
                dest[destOffset + 2] = _sp3 * _t38;
                dest[destOffset + 3] = _sp3 * _t53;
            } else {
                if (_t46 > -_t15) {
                    dest[destOffset] = _sp1 * _t56;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t62);
                    dest[destOffset + 2] = _sp1 * _t52;
                    dest[destOffset + 3] = _sp1 * _t34;
                } else {
                    dest[destOffset] = _sp2 * _t38;
                    dest[destOffset + 1] = _sp2 * _t52;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t66);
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
    private static double[] makeRotationLookAlong_rh_s4129997d_2_mulAdd(double[] dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            dest[destOffset] = _sp0 * _t53;
            dest[destOffset + 1] = _sp0 * _t34;
            dest[destOffset + 2] = _sp0 * _t57;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t61);
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t60);
                dest[destOffset + 1] = _sp3 * _t56;
                dest[destOffset + 2] = _sp3 * _t38;
                dest[destOffset + 3] = _sp3 * _t53;
            } else {
                if (_t46 > -_t15) {
                    dest[destOffset] = _sp1 * _t56;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t62);
                    dest[destOffset + 2] = _sp1 * _t52;
                    dest[destOffset + 3] = _sp1 * _t34;
                } else {
                    dest[destOffset] = _sp2 * _t38;
                    dest[destOffset + 1] = _sp2 * _t52;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t66);
                    dest[destOffset + 3] = _sp2 * _t57;
                }
            }
        }
        return dest;
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _t14, _diry * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _t14, _diry * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0 - _t21 * _t28, _dirx * _t12 + _t30, _t22 * _t28 - _t14);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_fma(double[] dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38) {
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_s4a191ef7_2_fma(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t46), java.lang.Math.fma(_diry, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_mulAdd(double[] dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38) {
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t46, _diry * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, _dirx * _t13 + _t30, _t23 * _t29 - _t14);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_fma(double[] dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_s4129997d_2_fma(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_mulAdd(double[] dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_s4129997d_2_mulAdd(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, _t15, _t21, _t23, _t28, _t29, _t30, _t31, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_t14, _t31, -(_t15 * _t29)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, dirY, dirZ, -dirZ, _t12, _t13, _t14, _t15, _t21, _t23, _t28, _t29, _t30, _t31, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _t14 * _t31 - _t15 * _t29);
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, _t16, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, _t32, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(_t16, _t31, -_t14 * _t32));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, dirY, -dirZ, _t13, _t14, _t15, _t16, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t32, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t16 * _t31 - _t14 * _t32);
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s24ef9376_1_fma(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(_dirx, _t12, _t30));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_s24ef9376_1_mulAdd(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0 - _t21 * _t28, _dirx * _t12 + _t30);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s24ef9376_1_fma(double[] dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33) {
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_s4a191ef7_2_fma(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t46), java.lang.Math.fma(_diry, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s24ef9376_1_mulAdd(double[] dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33) {
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t46, _diry * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, _dirx * _t13 + _t30, _t23 * _t29 - _t14);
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
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]:
     * 2 asin(|a-b|/2) up to pi/2 and pi - 2 asin(|a+b|/2) beyond, so asin always sees an
     * argument of at most sqrt(2)/2 and the angle stays accurate at both ends.
     */
    private static double quatArcAngle(double s) {
        double d = 4.0 - s;
        return s > d ? 2.0 * Math.asin(0.5 * java.lang.Math.sqrt(d)) : Math.PI - 2.0 * Math.asin(0.5 * java.lang.Math.sqrt(s));
    }
}
