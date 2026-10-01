// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link FloatQuatOps} whose leading storage
 * parameter is a raw {@code long} native address (the shared Unsafe kernels). Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code FloatQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class FloatQuatOpsKernelsAddress {
    private FloatQuatOpsKernelsAddress() {}

    public static long invert_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t3_inv = 1.0f / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            UnsafeOpsHolder.U.putFloat(dest, _selfx * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t3_inv);
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t3_inv = 1.0f / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
            UnsafeOpsHolder.U.putFloat(dest, _selfx * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * -_t3_inv);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t3_inv);
            return dest;
        }
    }

    public static long invertProduct_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_unsafe_mulAdd(dest, src, otherX, otherY, otherZ, otherW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t20 = java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherZ, _selfy, -(otherY * _selfz));
        float _t21 = java.lang.Math.fma(otherW, _selfw, -otherX * _selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz);
        float _t22 = java.lang.Math.fma(otherY, _selfx, otherZ * _selfw) + java.lang.Math.fma(otherW, _selfz, -otherX * _selfy);
        float _t23 = java.lang.Math.fma(otherX, _selfz, otherW * _selfy) + java.lang.Math.fma(otherY, _selfw, -(otherZ * _selfx));
        float _t27_inv = 1.0f / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t27_inv);
        return dest;
    }

    /** {@code invertProduct_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_mulAdd(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t20 = otherX * _selfw + otherW * _selfx + (otherZ * _selfy - otherY * _selfz);
        float _t21 = otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz);
        float _t22 = otherY * _selfx + otherZ * _selfw + (otherW * _selfz - otherX * _selfy);
        float _t23 = otherX * _selfz + otherW * _selfy + (otherY * _selfw - otherZ * _selfx);
        float _t27_inv = 1.0f / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t27_inv);
        return dest;
    }

    public static long invertProduct_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_unsafe_fma(dest, src, other);
        return invertProduct_unsafe_mulAdd(dest, src, other);
    }

    /** {@code invertProduct_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_fma(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t20 = java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_otherz, _selfy, -(_othery * _selfz));
        float _t21 = java.lang.Math.fma(_otherw, _selfw, -_otherx * _selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz);
        float _t22 = java.lang.Math.fma(_othery, _selfx, _otherz * _selfw) + java.lang.Math.fma(_otherw, _selfz, -_otherx * _selfy);
        float _t23 = java.lang.Math.fma(_otherx, _selfz, _otherw * _selfy) + java.lang.Math.fma(_othery, _selfw, -(_otherz * _selfx));
        float _t27_inv = 1.0f / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t27_inv);
        return dest;
    }

    /** {@code invertProduct_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_mulAdd(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t20 = _otherx * _selfw + _otherw * _selfx + (_otherz * _selfy - _othery * _selfz);
        float _t21 = _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz);
        float _t22 = _othery * _selfx + _otherz * _selfw + (_otherw * _selfz - _otherx * _selfy);
        float _t23 = _otherx * _selfz + _otherw * _selfy + (_othery * _selfw - _otherz * _selfx);
        float _t27_inv = 1.0f / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * -_t27_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t27_inv);
        return dest;
    }

    public static long add_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, otherX + _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, otherY + _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, otherZ + _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, otherW + _selfw);
        return dest;
    }

    public static long add_unsafe(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _otherx + _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _othery + _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _otherz + _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _otherw + _selfw);
        return dest;
    }

    public static long mul_unsafe(long dest, long src, float scalar) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, scalar * _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, scalar * _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, scalar * _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, scalar * _selfw);
        return dest;
    }

    public static long negate_unsafe(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, -_selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -_selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, -_selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, -_selfw);
        return dest;
    }

    public static long sub_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _selfx - otherX);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy - otherY);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz - otherZ);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw - otherW);
        return dest;
    }

    public static long sub_unsafe(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _selfx - _otherx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy - _othery);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz - _otherz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw - _otherw);
        return dest;
    }

    public static long makeUniformRotation_unsafe(long dest, float u1, float u2, float u3) {
        float _t0 = (float) java.lang.Math.sqrt(u1);
        float _t1 = u2 * 6.2831855f;
        float _t3 = u3 * 6.2831855f;
        float _t4 = (float) java.lang.Math.sqrt(1.0f - u1);
        UnsafeOpsHolder.U.putFloat(dest, Math.sinWithCos(_t1) * _t4);
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.cosWithSin(_t1) * _t4);
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.sinWithCos(_t3) * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t3) * _t0);
        return dest;
    }

    public static long set_unsafe(long dest, float vX, float vY, float vZ, float vW) {
        UnsafeOpsHolder.U.putFloat(dest, vX);
        UnsafeOpsHolder.U.putFloat(dest + 4L, vY);
        UnsafeOpsHolder.U.putFloat(dest + 8L, vZ);
        UnsafeOpsHolder.U.putFloat(dest + 12L, vW);
        return dest;
    }

    public static long set_unsafe(long dest, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _vw = UnsafeOpsHolder.U.getFloat(v + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _vx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _vy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _vz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _vw);
        return dest;
    }

    public static long makeFromDualQuat_unsafe(long dest, float dqRX, float dqRY, float dqRZ, float dqRW) {
        UnsafeOpsHolder.U.putFloat(dest, dqRX);
        UnsafeOpsHolder.U.putFloat(dest + 4L, dqRY);
        UnsafeOpsHolder.U.putFloat(dest + 8L, dqRZ);
        UnsafeOpsHolder.U.putFloat(dest + 12L, dqRW);
        return dest;
    }

    public static long makeFromMatrixMat3x3_unsafe(long dest, long m) {
        float _m00 = UnsafeOpsHolder.U.getFloat(m);
        float _m10 = UnsafeOpsHolder.U.getFloat(m + 4L);
        float _m20 = UnsafeOpsHolder.U.getFloat(m + 8L);
        float _m01 = UnsafeOpsHolder.U.getFloat(m + 12L);
        float _m11 = UnsafeOpsHolder.U.getFloat(m + 16L);
        float _m21 = UnsafeOpsHolder.U.getFloat(m + 20L);
        float _m02 = UnsafeOpsHolder.U.getFloat(m + 24L);
        float _m12 = UnsafeOpsHolder.U.getFloat(m + 28L);
        float _m22 = UnsafeOpsHolder.U.getFloat(m + 32L);
        float _t0 = _m00 + _m11;
        float _t10 = _m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m00 - (_m11 + _m22));
        float _t16 = 1.0f + (_m11 - (_m00 + _m22));
        float _t17 = 1.0f + (_m22 - _t0);
        return makeFromMatrixMat3x3_unsafe_se9dcf998_1(dest, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat3x3_unsafe}, split to fit the inline budget; reached only through it. */
    private static long makeFromMatrixMat3x3_unsafe_se9dcf998_1(long dest, float _m00, float _m11, float _m22, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t10 > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t7);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t9);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t15));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t4);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t6);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t4);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t16));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t7);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t6);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t17));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static long makeFromMatrixMat3x4_unsafe(long dest, long m) {
        float _m00 = UnsafeOpsHolder.U.getFloat(m);
        float _m01 = UnsafeOpsHolder.U.getFloat(m + 4L);
        float _m02 = UnsafeOpsHolder.U.getFloat(m + 8L);
        float _m10 = UnsafeOpsHolder.U.getFloat(m + 16L);
        float _m11 = UnsafeOpsHolder.U.getFloat(m + 20L);
        float _m12 = UnsafeOpsHolder.U.getFloat(m + 24L);
        float _m20 = UnsafeOpsHolder.U.getFloat(m + 32L);
        float _m21 = UnsafeOpsHolder.U.getFloat(m + 36L);
        float _m22 = UnsafeOpsHolder.U.getFloat(m + 40L);
        float _t0 = _m00 + _m11;
        float _t10 = _m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m00 - (_m11 + _m22));
        float _t16 = 1.0f + (_m11 - (_m00 + _m22));
        float _t17 = 1.0f + (_m22 - _t0);
        return makeFromMatrixMat3x4_unsafe_s928885d3_1(dest, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat3x4_unsafe}, split to fit the inline budget; reached only through it. */
    private static long makeFromMatrixMat3x4_unsafe_s928885d3_1(long dest, float _m00, float _m11, float _m22, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t10 > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t7);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t9);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t15));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t4);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t6);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t4);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t16));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t7);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t6);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t17));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static long makeFromMatrixMat4x4_unsafe(long dest, long m) {
        float _m00 = UnsafeOpsHolder.U.getFloat(m);
        float _m10 = UnsafeOpsHolder.U.getFloat(m + 4L);
        float _m20 = UnsafeOpsHolder.U.getFloat(m + 8L);
        float _m01 = UnsafeOpsHolder.U.getFloat(m + 16L);
        float _m11 = UnsafeOpsHolder.U.getFloat(m + 20L);
        float _m21 = UnsafeOpsHolder.U.getFloat(m + 24L);
        float _m02 = UnsafeOpsHolder.U.getFloat(m + 32L);
        float _m12 = UnsafeOpsHolder.U.getFloat(m + 36L);
        float _m22 = UnsafeOpsHolder.U.getFloat(m + 40L);
        float _t0 = _m00 + _m11;
        float _t10 = _m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m00 - (_m11 + _m22));
        float _t16 = 1.0f + (_m11 - (_m00 + _m22));
        float _t17 = 1.0f + (_m22 - _t0);
        return makeFromMatrixMat4x4_unsafe_s3ec70630_1(dest, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat4x4_unsafe}, split to fit the inline budget; reached only through it. */
    private static long makeFromMatrixMat4x4_unsafe_s3ec70630_1(long dest, float _m00, float _m11, float _m22, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t10 > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t7);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t9);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t15));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t4);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t6);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t4);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t16));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t7);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t6);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t8);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t17));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static long toDualQuat_unsafe(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 24L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 28L, 0.0f);
        return dest;
    }

    public static long toMatrix_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix_unsafe_fma(dest, src);
        return toMatrix_unsafe_mulAdd(dest, src);
    }

    /** {@code toMatrix_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix_unsafe_fma(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t5, _t6));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t5, -_t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_selfy, _t5, -_t6));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 24L, java.lang.Math.fma(_selfz, _t3, _t8));
        UnsafeOpsHolder.U.putFloat(dest + 28L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 32L, java.lang.Math.fma(_selfz, _t5, _t7));
        UnsafeOpsHolder.U.putFloat(dest + 36L, java.lang.Math.fma(_selfz, _t3, -_t8));
        return toMatrix_unsafe_fma_sdc57158d_1(dest, _t0, _t2, _t3, _t5);
    }

    /** Piece 2 of {@code toMatrix_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long toMatrix_unsafe_fma_sdc57158d_1(long dest, float _t0, float _t2, float _t3, float _t5) {
        UnsafeOpsHolder.U.putFloat(dest + 40L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)));
        UnsafeOpsHolder.U.putFloat(dest + 44L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 48L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 52L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 56L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 60L, 1.0f);
        return dest;
    }

    /** {@code toMatrix_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = 1.0f - _selfz * _t4;
        UnsafeOpsHolder.U.putFloat(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t5 + _t6);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t5 - _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _selfy * _t5 - _t6);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 24L, _selfz * _t3 + _t8);
        UnsafeOpsHolder.U.putFloat(dest + 28L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 32L, _selfz * _t5 + _t7);
        UnsafeOpsHolder.U.putFloat(dest + 36L, _selfz * _t3 - _t8);
        return toMatrix_unsafe_mulAdd_sc2f236b6_1(dest, _t0, _t2, _t3, _t5);
    }

    /** Piece 2 of {@code toMatrix_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long toMatrix_unsafe_mulAdd_sc2f236b6_1(long dest, float _t0, float _t2, float _t3, float _t5) {
        UnsafeOpsHolder.U.putFloat(dest + 40L, _t2 * _t5 + (_t0 * _t3 + 1.0f));
        UnsafeOpsHolder.U.putFloat(dest + 44L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 48L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 52L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 56L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 60L, 1.0f);
        return dest;
    }

    public static long toMatrix3x3_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix3x3_unsafe_fma(dest, src);
        return toMatrix3x3_unsafe_mulAdd(dest, src);
    }

    /** {@code toMatrix3x3_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix3x3_unsafe_fma(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t5, _t6));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t5, -_t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfy, _t5, -_t6));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_selfz, _t3, _t8));
        UnsafeOpsHolder.U.putFloat(dest + 24L, java.lang.Math.fma(_selfz, _t5, _t7));
        UnsafeOpsHolder.U.putFloat(dest + 28L, java.lang.Math.fma(_selfz, _t3, -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 32L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)));
        return dest;
    }

    /** {@code toMatrix3x3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix3x3_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = 1.0f - _selfz * _t4;
        UnsafeOpsHolder.U.putFloat(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t5 + _t6);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t5 - _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfy * _t5 - _t6);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _selfz * _t3 + _t8);
        UnsafeOpsHolder.U.putFloat(dest + 24L, _selfz * _t5 + _t7);
        UnsafeOpsHolder.U.putFloat(dest + 28L, _selfz * _t3 - _t8);
        UnsafeOpsHolder.U.putFloat(dest + 32L, _t2 * _t5 + (_t0 * _t3 + 1.0f));
        return dest;
    }

    public static long toMatrix3x4_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix3x4_unsafe_fma(dest, src);
        return toMatrix3x4_unsafe_mulAdd(dest, src);
    }

    /** {@code toMatrix3x4_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix3x4_unsafe_fma(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t5, -_t6));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t5, _t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_selfy, _t5, _t6));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putFloat(dest + 24L, java.lang.Math.fma(_selfz, _t3, -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 28L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 32L, java.lang.Math.fma(_selfz, _t5, -_t7));
        return toMatrix3x4_unsafe_fma_sa2f6a18c_1(dest, _selfz, _t0, _t2, _t3, _t5, _t8);
    }

    /** Piece 2 of {@code toMatrix3x4_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long toMatrix3x4_unsafe_fma_sa2f6a18c_1(long dest, float _selfz, float _t0, float _t2, float _t3, float _t5, float _t8) {
        UnsafeOpsHolder.U.putFloat(dest + 36L, java.lang.Math.fma(_selfz, _t3, _t8));
        UnsafeOpsHolder.U.putFloat(dest + 40L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)));
        UnsafeOpsHolder.U.putFloat(dest + 44L, 0.0f);
        return dest;
    }

    /** {@code toMatrix3x4_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toMatrix3x4_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfy;
        float _t2 = -_selfx;
        float _t3 = _selfy + _selfy;
        float _t4 = _selfz + _selfz;
        float _t5 = _selfx + _selfx;
        float _t6 = _selfw * _t4;
        float _t7 = _selfw * _t3;
        float _t8 = _selfw * _t5;
        float _t9 = 1.0f - _selfz * _t4;
        UnsafeOpsHolder.U.putFloat(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t5 - _t6);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t5 + _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _selfy * _t5 + _t6);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putFloat(dest + 24L, _selfz * _t3 - _t8);
        UnsafeOpsHolder.U.putFloat(dest + 28L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 32L, _selfz * _t5 - _t7);
        return toMatrix3x4_unsafe_mulAdd_s3857129d_1(dest, _selfz, _t0, _t2, _t3, _t5, _t8);
    }

    /** Piece 2 of {@code toMatrix3x4_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long toMatrix3x4_unsafe_mulAdd_s3857129d_1(long dest, float _selfz, float _t0, float _t2, float _t3, float _t5, float _t8) {
        UnsafeOpsHolder.U.putFloat(dest + 36L, _selfz * _t3 + _t8);
        UnsafeOpsHolder.U.putFloat(dest + 40L, _t2 * _t5 + (_t0 * _t3 + 1.0f));
        UnsafeOpsHolder.U.putFloat(dest + 44L, 0.0f);
        return dest;
    }

    public static long decomposeSwingTwist_unsafe(long swing, long twist, long src, float axisX, float axisY, float axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSwingTwist_unsafe_fma(swing, twist, src, axisX, axisY, axisZ);
        return decomposeSwingTwist_unsafe_mulAdd(swing, twist, src, axisX, axisY, axisZ);
    }

    /** {@code decomposeSwingTwist_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSwingTwist_unsafe_fma(long swing, long twist, long src, float axisX, float axisY, float axisZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        UnsafeOpsHolder.U.putFloat(swing, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        UnsafeOpsHolder.U.putFloat(swing + 4L, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        UnsafeOpsHolder.U.putFloat(swing + 8L, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        return decomposeSwingTwist_unsafe_fma_s7bbd72c2_1(swing, twist, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeSwingTwist_unsafe_fma_s7bbd72c2_1(long swing, long twist, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(swing + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        UnsafeOpsHolder.U.putFloat(twist, _t12);
        UnsafeOpsHolder.U.putFloat(twist + 4L, _t11);
        UnsafeOpsHolder.U.putFloat(twist + 8L, _t10);
        UnsafeOpsHolder.U.putFloat(twist + 12L, _t8);
        return swing;
    }

    /** {@code decomposeSwingTwist_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSwingTwist_unsafe_mulAdd(long swing, long twist, long src, float axisX, float axisY, float axisZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = axisZ * _selfz + (axisX * _selfx + axisY * _selfy);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        UnsafeOpsHolder.U.putFloat(swing, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        UnsafeOpsHolder.U.putFloat(swing + 4L, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        UnsafeOpsHolder.U.putFloat(swing + 8L, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        UnsafeOpsHolder.U.putFloat(swing + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        return decomposeSwingTwist_unsafe_mulAdd_s7d13b401_1(swing, twist, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeSwingTwist_unsafe_mulAdd_s7d13b401_1(long swing, long twist, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(twist, _t12);
        UnsafeOpsHolder.U.putFloat(twist + 4L, _t11);
        UnsafeOpsHolder.U.putFloat(twist + 8L, _t10);
        UnsafeOpsHolder.U.putFloat(twist + 12L, _t8);
        return swing;
    }

    public static long decomposeSwingTwist_unsafe(long swing, long twist, long src, long axis) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSwingTwist_unsafe_fma(swing, twist, src, axis);
        return decomposeSwingTwist_unsafe_mulAdd(swing, twist, src, axis);
    }

    /** {@code decomposeSwingTwist_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSwingTwist_unsafe_fma(long swing, long twist, long src, long axis) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axisz * _t9;
        float _t11 = _axisy * _t9;
        float _t12 = _axisx * _t9;
        UnsafeOpsHolder.U.putFloat(swing, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        UnsafeOpsHolder.U.putFloat(swing + 4L, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        return decomposeSwingTwist_unsafe_fma_s9213e089_1(swing, twist, _selfx, _selfy, _selfz, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeSwingTwist_unsafe_fma_s9213e089_1(long swing, long twist, float _selfx, float _selfy, float _selfz, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(swing + 8L, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        UnsafeOpsHolder.U.putFloat(swing + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        UnsafeOpsHolder.U.putFloat(twist, _t12);
        UnsafeOpsHolder.U.putFloat(twist + 4L, _t11);
        UnsafeOpsHolder.U.putFloat(twist + 8L, _t10);
        UnsafeOpsHolder.U.putFloat(twist + 12L, _t8);
        return swing;
    }

    /** {@code decomposeSwingTwist_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSwingTwist_unsafe_mulAdd(long swing, long twist, long src, long axis) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _axisz * _selfz + (_axisx * _selfx + _axisy * _selfy);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axisz * _t9;
        float _t11 = _axisy * _t9;
        float _t12 = _axisx * _t9;
        UnsafeOpsHolder.U.putFloat(swing, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        UnsafeOpsHolder.U.putFloat(swing + 4L, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        UnsafeOpsHolder.U.putFloat(swing + 8L, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        return decomposeSwingTwist_unsafe_mulAdd_sda9110ca_1(swing, twist, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeSwingTwist_unsafe_mulAdd_sda9110ca_1(long swing, long twist, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(swing + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        UnsafeOpsHolder.U.putFloat(twist, _t12);
        UnsafeOpsHolder.U.putFloat(twist + 4L, _t11);
        UnsafeOpsHolder.U.putFloat(twist + 8L, _t10);
        UnsafeOpsHolder.U.putFloat(twist + 12L, _t8);
        return swing;
    }

    public static long getSwing_unsafe(long dest, long src, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getSwing_unsafe_mulAdd(dest, src, axisX, axisY, axisZ);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        return getSwing_unsafe_se9a84930_1(dest, _selfx, _selfy, _selfz, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code getSwing_unsafe}, split to fit the inline budget; reached only through it. */
    private static long getSwing_unsafe_se9a84930_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    /** {@code getSwing_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getSwing_unsafe_mulAdd(long dest, long src, float axisX, float axisY, float axisZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = axisZ * _selfz + (axisX * _selfx + axisY * _selfy);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        UnsafeOpsHolder.U.putFloat(dest, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    public static long getSwing_unsafe(long dest, long src, long axis) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getSwing_unsafe_fma(dest, src, axis);
        return getSwing_unsafe_mulAdd(dest, src, axis);
    }

    /** {@code getSwing_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getSwing_unsafe_fma(long dest, long src, long axis) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axisz * _t9;
        float _t11 = _axisy * _t9;
        float _t12 = _axisx * _t9;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        return getSwing_unsafe_fma_sc55c06b6_1(dest, _selfx, _selfy, _selfz, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code getSwing_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long getSwing_unsafe_fma_sc55c06b6_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    /** {@code getSwing_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getSwing_unsafe_mulAdd(long dest, long src, long axis) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _axisz * _selfz + (_axisx * _selfx + _axisy * _selfy);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axisz * _t9;
        float _t11 = _axisy * _t9;
        float _t12 = _axisx * _t9;
        UnsafeOpsHolder.U.putFloat(dest, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        return getSwing_unsafe_mulAdd_scf97a5ff_1(dest, _selfx, _selfy, _selfz, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code getSwing_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long getSwing_unsafe_mulAdd_scf97a5ff_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t4, float _t8, float _t10, float _t11, float _t12) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    public static long getTwist_unsafe(long dest, long src, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_unsafe_mulAdd(dest, src, axisX, axisY, axisZ);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(axisZ, UnsafeOpsHolder.U.getFloat(src + 8L), java.lang.Math.fma(axisX, UnsafeOpsHolder.U.getFloat(src), axisY * UnsafeOpsHolder.U.getFloat(src + 4L)));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, axisX * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, axisY * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, axisZ * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f);
        return dest;
    }

    /** {@code getTwist_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getTwist_unsafe_mulAdd(long dest, long src, float axisX, float axisY, float axisZ) {
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = axisZ * UnsafeOpsHolder.U.getFloat(src + 8L) + (axisX * UnsafeOpsHolder.U.getFloat(src) + axisY * UnsafeOpsHolder.U.getFloat(src + 4L));
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, axisX * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, axisY * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, axisZ * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f);
        return dest;
    }

    public static long getTwist_unsafe(long dest, long src, long axis) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_unsafe_mulAdd(dest, src, axis);
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_axisz, UnsafeOpsHolder.U.getFloat(src + 8L), java.lang.Math.fma(_axisx, UnsafeOpsHolder.U.getFloat(src), _axisy * UnsafeOpsHolder.U.getFloat(src + 4L)));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _axisx * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _axisy * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _axisz * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f);
        return dest;
    }

    /** {@code getTwist_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getTwist_unsafe_mulAdd(long dest, long src, long axis) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _axisz * UnsafeOpsHolder.U.getFloat(src + 8L) + (_axisx * UnsafeOpsHolder.U.getFloat(src) + _axisy * UnsafeOpsHolder.U.getFloat(src + 4L));
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _axisx * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _axisy * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _axisz * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t4 > 1.0E-14f ? _selfw * _t5 : 1.0f);
        return dest;
    }

    public static long makeIdentity_unsafe(long dest) {
        UnsafeOpsHolder.U.putFloat(dest, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 1.0f);
        return dest;
    }

    public static long makeZero_unsafe(long dest) {
        UnsafeOpsHolder.U.putFloat(dest, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        return dest;
    }

    public static long lerp_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(t, otherZ - _selfz, _selfz));
            UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(t, otherW - _selfw, _selfw));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, t * (otherX - _selfx) + _selfx);
            UnsafeOpsHolder.U.putFloat(dest + 4L, t * (otherY - _selfy) + _selfy);
            UnsafeOpsHolder.U.putFloat(dest + 8L, t * (otherZ - _selfz) + _selfz);
            UnsafeOpsHolder.U.putFloat(dest + 12L, t * (otherW - _selfw) + _selfw);
            return dest;
        }
    }

    public static long lerp_unsafe(long dest, long src, long other, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lerp_unsafe_mulAdd(dest, src, other, t);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(t, _othery - _selfy, _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(t, _otherz - _selfz, _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(t, _otherw - _selfw, _selfw));
        return dest;
    }

    /** {@code lerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lerp_unsafe_mulAdd(long dest, long src, long other, float t) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, t * (_otherx - _selfx) + _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, t * (_othery - _selfy) + _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, t * (_otherz - _selfz) + _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, t * (_otherw - _selfw) + _selfw);
        return dest;
    }

    public static long nlerp_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, alpha);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(alpha, targetW, UnsafeOpsHolder.U.getFloat(src + 12L) * _t0);
        float _t6 = java.lang.Math.fma(alpha, targetZ, UnsafeOpsHolder.U.getFloat(src + 8L) * _t0);
        float _t7 = java.lang.Math.fma(alpha, targetX, UnsafeOpsHolder.U.getFloat(src) * _t0);
        float _t8 = java.lang.Math.fma(alpha, targetY, UnsafeOpsHolder.U.getFloat(src + 4L) * _t0);
        float _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t6 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t5 * _t13);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    /** {@code nlerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerp_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t0 = 1.0f - alpha;
        float _t5 = alpha * targetW + UnsafeOpsHolder.U.getFloat(src + 12L) * _t0;
        float _t6 = alpha * targetZ + UnsafeOpsHolder.U.getFloat(src + 8L) * _t0;
        float _t7 = alpha * targetX + UnsafeOpsHolder.U.getFloat(src) * _t0;
        float _t8 = alpha * targetY + UnsafeOpsHolder.U.getFloat(src + 4L) * _t0;
        float _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t6 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t5 * _t13);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    public static long nlerp_unsafe(long dest, long src, long target, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_unsafe_fma(dest, src, target, alpha);
        return nlerp_unsafe_mulAdd(dest, src, target, alpha);
    }

    /** {@code nlerp_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerp_unsafe_fma(long dest, long src, long target, float alpha) {
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(alpha, UnsafeOpsHolder.U.getFloat(target + 12L), UnsafeOpsHolder.U.getFloat(src + 12L) * _t0);
        float _t6 = java.lang.Math.fma(alpha, UnsafeOpsHolder.U.getFloat(target + 8L), UnsafeOpsHolder.U.getFloat(src + 8L) * _t0);
        float _t7 = java.lang.Math.fma(alpha, UnsafeOpsHolder.U.getFloat(target), UnsafeOpsHolder.U.getFloat(src) * _t0);
        float _t8 = java.lang.Math.fma(alpha, UnsafeOpsHolder.U.getFloat(target + 4L), UnsafeOpsHolder.U.getFloat(src + 4L) * _t0);
        float _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t6 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t5 * _t13);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    /** {@code nlerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerp_unsafe_mulAdd(long dest, long src, long target, float alpha) {
        float _t0 = 1.0f - alpha;
        float _t5 = alpha * UnsafeOpsHolder.U.getFloat(target + 12L) + UnsafeOpsHolder.U.getFloat(src + 12L) * _t0;
        float _t6 = alpha * UnsafeOpsHolder.U.getFloat(target + 8L) + UnsafeOpsHolder.U.getFloat(src + 8L) * _t0;
        float _t7 = alpha * UnsafeOpsHolder.U.getFloat(target) + UnsafeOpsHolder.U.getFloat(src) * _t0;
        float _t8 = alpha * UnsafeOpsHolder.U.getFloat(target + 4L) + UnsafeOpsHolder.U.getFloat(src + 4L) * _t0;
        float _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t6 * _t13);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t5 * _t13);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    public static long nlerpShortest_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_unsafe_fma(dest, src, targetX, targetY, targetZ, targetW, alpha);
        return nlerpShortest_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code nlerpShortest_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerpShortest_unsafe_fma(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY))) < 0.0f ? -alpha : alpha;
        float _t10 = java.lang.Math.fma(_selfw, _t0, targetW * _t5);
        float _t11 = java.lang.Math.fma(_selfz, _t0, targetZ * _t5);
        float _t12 = java.lang.Math.fma(_selfx, _t0, targetX * _t5);
        float _t13 = java.lang.Math.fma(_selfy, _t0, targetY * _t5);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t13 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t18);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    /** {@code nlerpShortest_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerpShortest_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 1.0f - alpha;
        float _t5 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY)) < 0.0f ? -alpha : alpha;
        float _t10 = _selfw * _t0 + targetW * _t5;
        float _t11 = _selfz * _t0 + targetZ * _t5;
        float _t12 = _selfx * _t0 + targetX * _t5;
        float _t13 = _selfy * _t0 + targetY * _t5;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t13 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t18);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    public static long nlerpShortest_unsafe(long dest, long src, long target, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_unsafe_fma(dest, src, target, alpha);
        return nlerpShortest_unsafe_mulAdd(dest, src, target, alpha);
    }

    /** {@code nlerpShortest_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerpShortest_unsafe_fma(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety))) < 0.0f ? -alpha : alpha;
        float _t10 = java.lang.Math.fma(_selfw, _t0, _targetw * _t5);
        float _t11 = java.lang.Math.fma(_selfz, _t0, _targetz * _t5);
        float _t12 = java.lang.Math.fma(_selfx, _t0, _targetx * _t5);
        float _t13 = java.lang.Math.fma(_selfy, _t0, _targety * _t5);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return nlerpShortest_unsafe_fma_s512aac7_1(dest, _t10, _t11, _t12, _t13, _t17, 1.0f / (float) java.lang.Math.sqrt(_t17));
    }

    /** Piece 2 of {@code nlerpShortest_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long nlerpShortest_unsafe_fma_s512aac7_1(long dest, float _t10, float _t11, float _t12, float _t13, float _t17, float _t18) {
        if (_t17 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t13 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t18);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    /** {@code nlerpShortest_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long nlerpShortest_unsafe_mulAdd(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t0 = 1.0f - alpha;
        float _t5 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety)) < 0.0f ? -alpha : alpha;
        float _t10 = _selfw * _t0 + _targetw * _t5;
        float _t11 = _selfz * _t0 + _targetz * _t5;
        float _t12 = _selfx * _t0 + _targetx * _t5;
        float _t13 = _selfy * _t0 + _targety * _t5;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return nlerpShortest_unsafe_mulAdd_s94422b6a_1(dest, _t10, _t11, _t12, _t13, _t17, 1.0f / (float) java.lang.Math.sqrt(_t17));
    }

    /** Piece 2 of {@code nlerpShortest_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long nlerpShortest_unsafe_mulAdd_s94422b6a_1(long dest, float _t10, float _t11, float _t12, float _t13, float _t17, float _t18) {
        if (_t17 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t13 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t18);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t18);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    public static long slerp_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_unsafe_fma(dest, src, targetX, targetY, targetZ, targetW, alpha);
        return slerp_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code slerp_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_unsafe_fma(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _selfw + targetW;
        float _t3 = _selfz + targetZ;
        float _t4 = _selfx + targetX;
        float _t5 = _selfy + targetY;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.slerp_degenerate(dest, src, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t25, targetX * _t26));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t25, targetY * _t26));
        return slerp_unsafe_fma_se22bcaff_1(dest, targetZ, targetW, _selfz, _selfw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long slerp_unsafe_fma_se22bcaff_1(long dest, float targetZ, float targetW, float _selfz, float _selfw, float _t25, float _t26) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t25, targetZ * _t26));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t25, targetW * _t26));
        return dest;
    }

    /** {@code slerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _selfw + targetW;
        float _t3 = _selfz + targetZ;
        float _t4 = _selfx + targetX;
        float _t5 = _selfy + targetY;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.slerp_degenerate(dest, src, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t25 + targetX * _t26);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t25 + targetY * _t26);
        return slerp_unsafe_mulAdd_s7457022_1(dest, targetZ, targetW, _selfz, _selfw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long slerp_unsafe_mulAdd_s7457022_1(long dest, float targetZ, float targetW, float _selfz, float _selfw, float _t25, float _t26) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t25 + targetZ * _t26);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t25 + targetW * _t26);
        return dest;
    }

    public static long slerp_degenerate(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.slerp_degenerate_unsafe(dest, src, targetX, targetY, targetZ, targetW, alpha);
        FloatQuatOpsKernelsSegment.slerp_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static long slerp_degenerate_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, alpha);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t13, targetX * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t13, targetY * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t13, targetZ * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t13, targetW * _t14));
        return dest;
    }

    /** {@code slerp_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_degenerate_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t13 + targetX * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t13 + targetY * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t13 + targetZ * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t13 + targetW * _t14);
        return dest;
    }

    public static long slerp_unsafe(long dest, long src, long target, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_unsafe_fma(dest, src, target, alpha);
        return slerp_unsafe_mulAdd(dest, src, target, alpha);
    }

    /** {@code slerp_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_unsafe_fma(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t2 = _selfw + _targetw;
        float _t3 = _selfz + _targetz;
        float _t4 = _selfx + _targetx;
        float _t5 = _selfy + _targety;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.slerp_degenerate(dest, src, target, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        return slerp_unsafe_fma_sd03c405c_1(dest, alpha, _selfx, _selfy, _selfz, _selfw, _targetx, _targety, _targetz, _targetw, _t22, java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14)));
    }

    /** Piece 2 of {@code slerp_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long slerp_unsafe_fma_sd03c405c_1(long dest, float alpha, float _selfx, float _selfy, float _selfz, float _selfw, float _targetx, float _targety, float _targetz, float _targetw, float _t22, float _t24) {
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t25, _targetx * _t26));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t25, _targety * _t26));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t25, _targetz * _t26));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t25, _targetw * _t26));
        return dest;
    }

    /** {@code slerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_unsafe_mulAdd(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t2 = _selfw + _targetw;
        float _t3 = _selfz + _targetz;
        float _t4 = _selfx + _targetx;
        float _t5 = _selfy + _targety;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.slerp_degenerate(dest, src, target, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        return slerp_unsafe_mulAdd_sbb1575df_1(dest, _selfx, _selfy, _selfz, _selfw, _targetx, _targety, _targetz, _targetw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long slerp_unsafe_mulAdd_sbb1575df_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _targetx, float _targety, float _targetz, float _targetw, float _t25, float _t26) {
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t25 + _targetx * _t26);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t25 + _targety * _t26);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t25 + _targetz * _t26);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t25 + _targetw * _t26);
        return dest;
    }

    public static long slerp_degenerate(long dest, long src, long target, float alpha) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.slerp_degenerate_unsafe(dest, src, target, alpha);
        FloatQuatOpsKernelsSegment.slerp_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(target, 16L), 0L, alpha);
        return dest;
    }

    public static long slerp_degenerate_unsafe(long dest, long src, long target, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_unsafe_fma(dest, src, target, alpha);
        return slerp_degenerate_unsafe_mulAdd(dest, src, target, alpha);
    }

    /** {@code slerp_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_degenerate_unsafe_fma(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t13, _targetx * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t13, _targety * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t13, _targetz * _t14));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t13, _targetw * _t14));
        return dest;
    }

    /** {@code slerp_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerp_degenerate_unsafe_mulAdd(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t13 + _targetx * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t13 + _targety * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t13 + _targetz * _t14);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t13 + _targetw * _t14);
        return dest;
    }

    public static long slerpShortest_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerpShortest_unsafe_fma(dest, src, targetX, targetY, targetZ, targetW, alpha);
        return slerpShortest_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code slerpShortest_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerpShortest_unsafe_fma(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY)));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : alpha;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = java.lang.Math.fma(_selfx, _t14, targetX * _t15);
        float _t21 = java.lang.Math.fma(_selfw, _t14, targetW * _t15);
        float _t22 = java.lang.Math.fma(_selfz, _t14, targetZ * _t15);
        float _t23 = java.lang.Math.fma(_selfy, _t14, targetY * _t15);
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * _t28);
        return slerpShortest_unsafe_fma_se0b08d51_1(dest, _t21, _t22, _t23, _t28);
    }

    /** Piece 2 of {@code slerpShortest_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long slerpShortest_unsafe_fma_se0b08d51_1(long dest, float _t21, float _t22, float _t23, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t28);
        return dest;
    }

    /** {@code slerpShortest_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerpShortest_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(1.0f - _t5 * _t5) : alpha;
        float _t14 = Math.cosWithSin(_t7) - _t5 * _t13;
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = _selfx * _t14 + targetX * _t15;
        float _t21 = _selfw * _t14 + targetW * _t15;
        float _t22 = _selfz * _t14 + targetZ * _t15;
        float _t23 = _selfy * _t14 + targetY * _t15;
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(_t21 * _t21 + (_t22 * _t22 + (_t20 * _t20 + _t23 * _t23)));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t28);
        return dest;
    }

    public static long slerpShortest_unsafe(long dest, long src, long target, float alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerpShortest_unsafe_fma(dest, src, target, alpha);
        return slerpShortest_unsafe_mulAdd(dest, src, target, alpha);
    }

    /** {@code slerpShortest_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerpShortest_unsafe_fma(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t3 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety)));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : alpha;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        return slerpShortest_unsafe_fma_s31e1a86_1(dest, java.lang.Math.fma(_selfx, _t14, _targetx * _t15), java.lang.Math.fma(_selfw, _t14, _targetw * _t15), java.lang.Math.fma(_selfz, _t14, _targetz * _t15), java.lang.Math.fma(_selfy, _t14, _targety * _t15));
    }

    /** Piece 2 of {@code slerpShortest_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long slerpShortest_unsafe_fma_s31e1a86_1(long dest, float _t20, float _t21, float _t22, float _t23) {
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        UnsafeOpsHolder.U.putFloat(dest, _t20 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t28);
        return dest;
    }

    /** {@code slerpShortest_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long slerpShortest_unsafe_mulAdd(long dest, long src, long target, float alpha) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t3 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(1.0f - _t5 * _t5) : alpha;
        float _t14 = Math.cosWithSin(_t7) - _t5 * _t13;
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = _selfx * _t14 + _targetx * _t15;
        float _t21 = _selfw * _t14 + _targetw * _t15;
        float _t22 = _selfz * _t14 + _targetz * _t15;
        float _t23 = _selfy * _t14 + _targety * _t15;
        return slerpShortest_unsafe_mulAdd_seef19a49_1(dest, _t20, _t21, _t22, _t23, 1.0f / (float) java.lang.Math.sqrt(_t21 * _t21 + (_t22 * _t22 + (_t20 * _t20 + _t23 * _t23))));
    }

    /** Piece 2 of {@code slerpShortest_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long slerpShortest_unsafe_mulAdd_seef19a49_1(long dest, float _t20, float _t21, float _t22, float _t23, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest, _t20 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t23 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t22 * _t28);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t21 * _t28);
        return dest;
    }

    public static long squad_unsafe(long dest, long src, float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return squad_unsafe_fma(dest, src, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        return squad_unsafe_mulAdd(dest, src, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
    }

    /** {@code squad_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long squad_unsafe_fma(long dest, long src, float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t) {
        float _t0 = 1.0f - t;
        float _t2 = control0W + control1W;
        float _t3 = control0Z + control1Z;
        float _t4 = control0X + control1X;
        float _t5 = control0Y + control1Y;
        float _t6 = Math.min(t, _t0);
        float _t20 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t24 = 4.0f - _t20;
        float _t30 = _t6 * quatArcAngle_fma(_t20);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        return squad_unsafe_fma_sf2488599_1(dest, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t6, _t38, _t44, _t48, _t38 > 2.0E-6f ? java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t20, 1.0f), _t48, Math.cosWithSin(_t30)) : 1.0f - _t44, _selfx, _selfy, _selfz, _selfw, _selfw + targetW, _selfz + targetZ, _selfx + targetX, _selfy + targetY, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_fma_sf2488599_1(long dest, float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t, float _t6, float _t38, float _t44, float _t48, float _t54, float _selfx, float _selfy, float _selfz, float _selfw, float _t7, float _t8, float _t9, float _t10, float _t11) {
        float _t21 = Math.min(4.0f, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10))));
        float _t25 = 4.0f - _t21;
        float _t31 = _t6 * quatArcAngle_fma(_t21);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t45 = _t21 > _t25 ? _t6 : 0.0f;
        float _t49 = 2.0f / _t40 * Math.sinWithCos(_t31);
        float _t52 = _t38 > 2.0E-6f ? _t48 : _t44;
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t21, 1.0f), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        return squad_unsafe_fma_sf2488599_2(dest, _t11, java.lang.Math.fma(control0X, _t56, control1X * _t57), java.lang.Math.fma(control0W, _t56, control1W * _t57), java.lang.Math.fma(_selfw, _t58, targetW * _t59), java.lang.Math.fma(control0Z, _t56, control1Z * _t57), java.lang.Math.fma(_selfz, _t58, targetZ * _t59), java.lang.Math.fma(_selfx, _t58, targetX * _t59), java.lang.Math.fma(control0Y, _t56, control1Y * _t57), java.lang.Math.fma(_selfy, _t58, targetY * _t59));
    }

    /** Piece 3 of {@code squad_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_fma_sf2488599_2(long dest, float _t11, float _t68, float _t69, float _t70, float _t71, float _t72, float _t73, float _t74, float _t75) {
        float _t76 = _t69 + _t70;
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        float _t86 = 4.0f - _t84;
        float _t89 = _t11 * quatArcAngle_fma(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t84, 1.0f), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t68, _t100, _t73 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t74, _t100, _t75 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t71, _t100, _t72 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t69, _t100, _t70 * _t101));
        return dest;
    }

    /** {@code squad_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long squad_unsafe_mulAdd(long dest, long src, float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t) {
        float _t0 = 1.0f - t;
        float _t2 = control0W + control1W;
        float _t3 = control0Z + control1Z;
        float _t4 = control0X + control1X;
        float _t5 = control0Y + control1Y;
        float _t6 = Math.min(t, _t0);
        float _t20 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t24 = 4.0f - _t20;
        float _t30 = _t6 * quatArcAngle_mulAdd(_t20);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        return squad_unsafe_mulAdd_s749ec21c_1(dest, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t6, _t38, _t44, _t48, _t38 > 2.0E-6f ? (1.0f - 0.5f * _t20) * _t48 + Math.cosWithSin(_t30) : 1.0f - _t44, _selfx, _selfy, _selfz, _selfw, _selfw + targetW, _selfz + targetZ, _selfx + targetX, _selfy + targetY, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_mulAdd_s749ec21c_1(long dest, float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t, float _t6, float _t38, float _t44, float _t48, float _t54, float _selfx, float _selfy, float _selfz, float _selfw, float _t7, float _t8, float _t9, float _t10, float _t11) {
        float _t21 = Math.min(4.0f, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10)));
        float _t25 = 4.0f - _t21;
        float _t31 = _t6 * quatArcAngle_mulAdd(_t21);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t45 = _t21 > _t25 ? _t6 : 0.0f;
        float _t49 = 2.0f / _t40 * Math.sinWithCos(_t31);
        float _t52 = _t38 > 2.0E-6f ? _t48 : _t44;
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = (1.0f - 0.5f * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        float _t69 = control0W * _t56 + control1W * _t57;
        float _t70 = _selfw * _t58 + targetW * _t59;
        return squad_unsafe_mulAdd_s749ec21c_2(dest, _t11, control0X * _t56 + control1X * _t57, _t69, _t70, control0Z * _t56 + control1Z * _t57, _selfz * _t58 + targetZ * _t59, _selfx * _t58 + targetX * _t59, control0Y * _t56 + control1Y * _t57, _selfy * _t58 + targetY * _t59, _t69 + _t70);
    }

    /** Piece 3 of {@code squad_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_mulAdd_s749ec21c_2(long dest, float _t11, float _t68, float _t69, float _t70, float _t71, float _t72, float _t73, float _t74, float _t75, float _t76) {
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        float _t86 = 4.0f - _t84;
        float _t89 = _t11 * quatArcAngle_mulAdd(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = (1.0f - 0.5f * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        UnsafeOpsHolder.U.putFloat(dest, _t68 * _t100 + _t73 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t74 * _t100 + _t75 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t71 * _t100 + _t72 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t69 * _t100 + _t70 * _t101);
        return dest;
    }

    public static long squad_unsafe(long dest, long src, long control0, long control1, long target, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return squad_unsafe_fma(dest, src, control0, control1, target, t);
        return squad_unsafe_mulAdd(dest, src, control0, control1, target, t);
    }

    /** {@code squad_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long squad_unsafe_fma(long dest, long src, long control0, long control1, long target, float t) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _control0x = UnsafeOpsHolder.U.getFloat(control0);
        float _control0y = UnsafeOpsHolder.U.getFloat(control0 + 4L);
        float _control0z = UnsafeOpsHolder.U.getFloat(control0 + 8L);
        float _control0w = UnsafeOpsHolder.U.getFloat(control0 + 12L);
        float _control1x = UnsafeOpsHolder.U.getFloat(control1);
        float _control1y = UnsafeOpsHolder.U.getFloat(control1 + 4L);
        float _control1z = UnsafeOpsHolder.U.getFloat(control1 + 8L);
        float _control1w = UnsafeOpsHolder.U.getFloat(control1 + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t0 = 1.0f - t;
        return squad_unsafe_fma_s8dc4f73_1(dest, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _control0w + _control1w, _control0z + _control1z, _control0x + _control1x, _control0y + _control1y, Math.min(t, _t0), _selfw + _targetw, _selfz + _targetz, _selfx + _targetx, _selfy + _targety, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_fma_s8dc4f73_1(long dest, float t, float _selfx, float _selfy, float _selfz, float _selfw, float _control0x, float _control0y, float _control0z, float _control0w, float _control1x, float _control1y, float _control1z, float _control1w, float _targetx, float _targety, float _targetz, float _targetw, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t9, float _t10, float _t11) {
        float _t20 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t21 = Math.min(4.0f, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10))));
        float _t24 = 4.0f - _t20;
        float _t25 = 4.0f - _t21;
        float _t30 = _t6 * quatArcAngle_fma(_t20);
        float _t31 = _t6 * quatArcAngle_fma(_t21);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _t52, _t54;
        if (_t38 > 2.0E-6f) {
            _t52 = _t48;
            _t54 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t20, 1.0f), _t48, Math.cosWithSin(_t30));
        } else {
            _t52 = _t44;
            _t54 = 1.0f - _t44;
        }
        return squad_unsafe_fma_s8dc4f73_2(dest, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _t11, _t21, _t31, _t40, _t21 > _t25 ? _t6 : 0.0f, 2.0f / _t40 * Math.sinWithCos(_t31), _t52, _t54);
    }

    /** Piece 3 of {@code squad_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_fma_s8dc4f73_2(long dest, float t, float _selfx, float _selfy, float _selfz, float _selfw, float _control0x, float _control0y, float _control0z, float _control0w, float _control1x, float _control1y, float _control1z, float _control1w, float _targetx, float _targety, float _targetz, float _targetw, float _t11, float _t21, float _t31, float _t40, float _t45, float _t49, float _t52, float _t54) {
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t21, 1.0f), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        float _t68 = java.lang.Math.fma(_control0x, _t56, _control1x * _t57);
        float _t69 = java.lang.Math.fma(_control0w, _t56, _control1w * _t57);
        float _t70 = java.lang.Math.fma(_selfw, _t58, _targetw * _t59);
        float _t71 = java.lang.Math.fma(_control0z, _t56, _control1z * _t57);
        float _t72 = java.lang.Math.fma(_selfz, _t58, _targetz * _t59);
        float _t73 = java.lang.Math.fma(_selfx, _t58, _targetx * _t59);
        float _t74 = java.lang.Math.fma(_control0y, _t56, _control1y * _t57);
        float _t75 = java.lang.Math.fma(_selfy, _t58, _targety * _t59);
        float _t76 = _t69 + _t70;
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        return squad_unsafe_fma_s8dc4f73_3(dest, _t11, _t68, _t69, _t70, _t71, _t72, _t73, _t74, _t75, _t84, 4.0f - _t84);
    }

    /** Piece 4 of {@code squad_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_fma_s8dc4f73_3(long dest, float _t11, float _t68, float _t69, float _t70, float _t71, float _t72, float _t73, float _t74, float _t75, float _t84, float _t86) {
        float _t89 = _t11 * quatArcAngle_fma(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t84, 1.0f), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t68, _t100, _t73 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t74, _t100, _t75 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t71, _t100, _t72 * _t101));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t69, _t100, _t70 * _t101));
        return dest;
    }

    /** {@code squad_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long squad_unsafe_mulAdd(long dest, long src, long control0, long control1, long target, float t) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _control0x = UnsafeOpsHolder.U.getFloat(control0);
        float _control0y = UnsafeOpsHolder.U.getFloat(control0 + 4L);
        float _control0z = UnsafeOpsHolder.U.getFloat(control0 + 8L);
        float _control0w = UnsafeOpsHolder.U.getFloat(control0 + 12L);
        float _control1x = UnsafeOpsHolder.U.getFloat(control1);
        float _control1y = UnsafeOpsHolder.U.getFloat(control1 + 4L);
        float _control1z = UnsafeOpsHolder.U.getFloat(control1 + 8L);
        float _control1w = UnsafeOpsHolder.U.getFloat(control1 + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t0 = 1.0f - t;
        return squad_unsafe_mulAdd_s1f58adbc_1(dest, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _control0w + _control1w, _control0z + _control1z, _control0x + _control1x, _control0y + _control1y, Math.min(t, _t0), _selfw + _targetw, _selfz + _targetz, _selfx + _targetx, _selfy + _targety, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_mulAdd_s1f58adbc_1(long dest, float t, float _selfx, float _selfy, float _selfz, float _selfw, float _control0x, float _control0y, float _control0z, float _control0w, float _control1x, float _control1y, float _control1z, float _control1w, float _targetx, float _targety, float _targetz, float _targetw, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t9, float _t10, float _t11) {
        float _t20 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t21 = Math.min(4.0f, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10)));
        float _t24 = 4.0f - _t20;
        float _t25 = 4.0f - _t21;
        float _t30 = _t6 * quatArcAngle_mulAdd(_t20);
        float _t31 = _t6 * quatArcAngle_mulAdd(_t21);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _t52, _t54;
        if (_t38 > 2.0E-6f) {
            _t52 = _t48;
            _t54 = (1.0f - 0.5f * _t20) * _t48 + Math.cosWithSin(_t30);
        } else {
            _t52 = _t44;
            _t54 = 1.0f - _t44;
        }
        return squad_unsafe_mulAdd_s1f58adbc_2(dest, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _t11, _t21, _t31, _t40, _t21 > _t25 ? _t6 : 0.0f, 2.0f / _t40 * Math.sinWithCos(_t31), _t52, _t54);
    }

    /** Piece 3 of {@code squad_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_mulAdd_s1f58adbc_2(long dest, float t, float _selfx, float _selfy, float _selfz, float _selfw, float _control0x, float _control0y, float _control0z, float _control0w, float _control1x, float _control1y, float _control1z, float _control1w, float _targetx, float _targety, float _targetz, float _targetw, float _t11, float _t21, float _t31, float _t40, float _t45, float _t49, float _t52, float _t54) {
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = (1.0f - 0.5f * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        float _t68 = _control0x * _t56 + _control1x * _t57;
        float _t69 = _control0w * _t56 + _control1w * _t57;
        float _t70 = _selfw * _t58 + _targetw * _t59;
        float _t71 = _control0z * _t56 + _control1z * _t57;
        float _t72 = _selfz * _t58 + _targetz * _t59;
        float _t73 = _selfx * _t58 + _targetx * _t59;
        float _t74 = _control0y * _t56 + _control1y * _t57;
        float _t75 = _selfy * _t58 + _targety * _t59;
        float _t76 = _t69 + _t70;
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        return squad_unsafe_mulAdd_s1f58adbc_3(dest, _t11, _t68, _t69, _t70, _t71, _t72, _t73, _t74, _t75, _t84, 4.0f - _t84);
    }

    /** Piece 4 of {@code squad_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long squad_unsafe_mulAdd_s1f58adbc_3(long dest, float _t11, float _t68, float _t69, float _t70, float _t71, float _t72, float _t73, float _t74, float _t75, float _t84, float _t86) {
        float _t89 = _t11 * quatArcAngle_mulAdd(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = (1.0f - 0.5f * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        UnsafeOpsHolder.U.putFloat(dest, _t68 * _t100 + _t73 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t74 * _t100 + _t75 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t71 * _t100 + _t72 * _t101);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t69 * _t100 + _t70 * _t101);
        return dest;
    }

    public static long mul_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_unsafe_mulAdd(dest, src, otherX, otherY, otherZ, otherW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherZ, _selfy, -(otherY * _selfz)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(otherX, _selfz, otherW * _selfy) + java.lang.Math.fma(otherY, _selfw, otherZ * -_selfx));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(otherY, _selfx, otherZ * _selfw) + java.lang.Math.fma(otherW, _selfz, -(otherX * _selfy)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(otherW, _selfw, otherX * -_selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz));
        return dest;
    }

    /** {@code mul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_mulAdd(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, otherX * _selfw + otherW * _selfx + (otherZ * _selfy - otherY * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 4L, otherX * _selfz + otherW * _selfy + (otherY * _selfw - otherZ * _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 8L, otherY * _selfx + otherZ * _selfw + (otherW * _selfz - otherX * _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 12L, otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz));
        return dest;
    }

    public static long mul_unsafe(long dest, long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_unsafe_mulAdd(dest, src, other);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_otherz, _selfy, -(_othery * _selfz)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_otherx, _selfz, _otherw * _selfy) + java.lang.Math.fma(_othery, _selfw, _otherz * -_selfx));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_othery, _selfx, _otherz * _selfw) + java.lang.Math.fma(_otherw, _selfz, -(_otherx * _selfy)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_otherw, _selfw, _otherx * -_selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz));
        return dest;
    }

    /** {@code mul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_mulAdd(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _otherx * _selfw + _otherw * _selfx + (_otherz * _selfy - _othery * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _otherx * _selfz + _otherw * _selfy + (_othery * _selfw - _otherz * _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _othery * _selfx + _otherz * _selfw + (_otherw * _selfz - _otherx * _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz));
        return dest;
    }

    public static long preMul_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_unsafe_mulAdd(dest, src, otherX, otherY, otherZ, otherW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherY, _selfz, -(otherZ * _selfy)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(otherY, _selfw, otherZ * _selfx) + java.lang.Math.fma(otherW, _selfy, -otherX * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(otherX, _selfy, otherW * _selfz) + java.lang.Math.fma(otherZ, _selfw, -(otherY * _selfx)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(otherW, _selfw, -otherX * _selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz));
        return dest;
    }

    /** {@code preMul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_mulAdd(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, otherX * _selfw + otherW * _selfx + (otherY * _selfz - otherZ * _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 4L, otherY * _selfw + otherZ * _selfx + (otherW * _selfy - otherX * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 8L, otherX * _selfy + otherW * _selfz + (otherZ * _selfw - otherY * _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 12L, otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz));
        return dest;
    }

    public static long preMul_unsafe(long dest, long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_unsafe_mulAdd(dest, src, other);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_othery, _selfz, -(_otherz * _selfy)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_othery, _selfw, _otherz * _selfx) + java.lang.Math.fma(_otherw, _selfy, -_otherx * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_otherx, _selfy, _otherw * _selfz) + java.lang.Math.fma(_otherz, _selfw, -(_othery * _selfx)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_otherw, _selfw, -_otherx * _selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz));
        return dest;
    }

    /** {@code preMul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_mulAdd(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _otherx * _selfw + _otherw * _selfx + (_othery * _selfz - _otherz * _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _othery * _selfw + _otherz * _selfx + (_otherw * _selfy - _otherx * _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _otherx * _selfy + _otherw * _selfz + (_otherz * _selfw - _othery * _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz));
        return dest;
    }

    public static long addScaled_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW, float weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(weight, otherX, _selfx));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(weight, otherY, _selfy));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(weight, otherZ, _selfz));
            UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(weight, otherW, _selfw));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, weight * otherX + _selfx);
            UnsafeOpsHolder.U.putFloat(dest + 4L, weight * otherY + _selfy);
            UnsafeOpsHolder.U.putFloat(dest + 8L, weight * otherZ + _selfz);
            UnsafeOpsHolder.U.putFloat(dest + 12L, weight * otherW + _selfw);
            return dest;
        }
    }

    public static long addScaled_unsafe(long dest, long src, long other, float weight) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return addScaled_unsafe_mulAdd(dest, src, other, weight);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(weight, _otherx, _selfx));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(weight, _othery, _selfy));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(weight, _otherz, _selfz));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(weight, _otherw, _selfw));
        return dest;
    }

    /** {@code addScaled_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long addScaled_unsafe_mulAdd(long dest, long src, long other, float weight) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        UnsafeOpsHolder.U.putFloat(dest, weight * _otherx + _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, weight * _othery + _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, weight * _otherz + _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, weight * _otherw + _selfw);
        return dest;
    }

    public static float angle_unsafe(long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            return 2.0f * Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy))), UnsafeOpsHolder.U.getFloat(src + 12L));
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)), UnsafeOpsHolder.U.getFloat(src + 12L));
        }
    }

    public static float angleTo_unsafe(long src, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleTo_unsafe_mulAdd(src, otherX, otherY, otherZ, otherW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(otherW, _selfw, java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy)));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = java.lang.Math.fma(-otherW, _t9, _selfw);
        float _t11 = java.lang.Math.fma(-otherZ, _t9, _selfz);
        float _t12 = java.lang.Math.fma(-otherX, _t9, _selfx);
        float _t13 = java.lang.Math.fma(-otherY, _t9, _selfy);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25f, _t17, _t8)), _t8);
    }

    /** {@code angleTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleTo_unsafe_mulAdd(long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = otherW * _selfw + (otherZ * _selfz + (otherX * _selfx + otherY * _selfy));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = _selfw - otherW * _t9;
        float _t11 = _selfz - otherZ * _t9;
        float _t12 = _selfx - otherX * _t9;
        float _t13 = _selfy - otherY * _t9;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * (0.25f * _t17 + _t8)), _t8);
    }

    public static float angleTo_unsafe(long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleTo_unsafe_mulAdd(src, other);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t7 = java.lang.Math.fma(_otherw, _selfw, java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy)));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = java.lang.Math.fma(-_otherw, _t9, _selfw);
        float _t11 = java.lang.Math.fma(-_otherz, _t9, _selfz);
        float _t12 = java.lang.Math.fma(-_otherx, _t9, _selfx);
        float _t13 = java.lang.Math.fma(-_othery, _t9, _selfy);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25f, _t17, _t8)), _t8);
    }

    /** {@code angleTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleTo_unsafe_mulAdd(long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t7 = _otherw * _selfw + (_otherz * _selfz + (_otherx * _selfx + _othery * _selfy));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = _selfw - _otherw * _t9;
        float _t11 = _selfz - _otherz * _t9;
        float _t12 = _selfx - _otherx * _t9;
        float _t13 = _selfy - _othery * _t9;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * (0.25f * _t17 + _t8)), _t8);
    }

    public static long axis_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            float _t4 = _t2 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            UnsafeOpsHolder.U.putFloat(dest, _selfx * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t4);
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            float _t4 = _t2 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            UnsafeOpsHolder.U.putFloat(dest, _selfx * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t4);
            return dest;
        }
    }

    public static long calculateW_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return calculateW_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t0 = java.lang.Math.abs(_selfx);
        float _t1 = java.lang.Math.abs(_selfy);
        float _t2 = java.lang.Math.abs(_selfz);
        float _t3 = Math.max(_t0, _t1);
        float _t4 = Math.min(_t0, _t1);
        float _t5 = Math.min(_t3, _t2);
        float _t6 = Math.max(_t3, _t2);
        UnsafeOpsHolder.U.putFloat(dest, _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, (float) java.lang.Math.sqrt(Math.max(0.0f, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f))))));
        return dest;
    }

    /** {@code calculateW_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long calculateW_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t0 = java.lang.Math.abs(_selfx);
        float _t1 = java.lang.Math.abs(_selfy);
        float _t2 = java.lang.Math.abs(_selfz);
        float _t3 = Math.max(_t0, _t1);
        float _t4 = Math.min(_t0, _t1);
        float _t5 = Math.min(_t3, _t2);
        float _t6 = Math.max(_t3, _t2);
        UnsafeOpsHolder.U.putFloat(dest, _selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, (float) java.lang.Math.sqrt(Math.max(0.0f, 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5)));
        return dest;
    }

    public static long conjugate_unsafe(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, -_selfx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -_selfy);
        UnsafeOpsHolder.U.putFloat(dest + 8L, -_selfz);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        return dest;
    }

    public static long conjugateBy_unsafe(long dest, long src, float qX, float qY, float qZ, float qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return conjugateBy_unsafe_mulAdd(dest, src, qX, qY, qZ, qW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -qY;
        float _t13 = java.lang.Math.fma(_t0, _selfx, java.lang.Math.fma(qX, _selfy, qW * _selfz));
        float _t14 = java.lang.Math.fma(qZ, _selfx, java.lang.Math.fma(qW, _selfy, -(qX * _selfz)));
        float _t15 = java.lang.Math.fma(qW, _selfx, java.lang.Math.fma(qY, _selfz, -qZ * _selfy));
        float _t16 = -(qX * _selfx) - java.lang.Math.fma(qY, _selfy, qZ * _selfz);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        return dest;
    }

    /** {@code conjugateBy_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long conjugateBy_unsafe_mulAdd(long dest, long src, float qX, float qY, float qZ, float qW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -qY;
        float _t13 = _t0 * _selfx + (qX * _selfy + qW * _selfz);
        float _t14 = qZ * _selfx + (qW * _selfy - qX * _selfz);
        float _t15 = qW * _selfx + (qY * _selfz - qZ * _selfy);
        float _t16 = -(qX * _selfx) - (qY * _selfy + qZ * _selfz);
        UnsafeOpsHolder.U.putFloat(dest, qY * _t13 - qZ * _t14 + (qW * _t15 - qX * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 4L, qZ * _t15 - qY * _t16 + (qW * _t14 - qX * _t13));
        UnsafeOpsHolder.U.putFloat(dest + 8L, qX * _t14 + qW * _t13 + (_t0 * _t15 - qZ * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        return dest;
    }

    public static long conjugateBy_unsafe(long dest, long src, long q) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return conjugateBy_unsafe_fma(dest, src, q);
        return conjugateBy_unsafe_mulAdd(dest, src, q);
    }

    /** {@code conjugateBy_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long conjugateBy_unsafe_fma(long dest, long src, long q) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _qx = UnsafeOpsHolder.U.getFloat(q);
        float _qy = UnsafeOpsHolder.U.getFloat(q + 4L);
        float _qz = UnsafeOpsHolder.U.getFloat(q + 8L);
        float _qw = UnsafeOpsHolder.U.getFloat(q + 12L);
        float _t0 = -_qy;
        float _t13 = java.lang.Math.fma(_t0, _selfx, java.lang.Math.fma(_qx, _selfy, _qw * _selfz));
        float _t14 = java.lang.Math.fma(_qz, _selfx, java.lang.Math.fma(_qw, _selfy, -(_qx * _selfz)));
        float _t15 = java.lang.Math.fma(_qw, _selfx, java.lang.Math.fma(_qy, _selfz, -_qz * _selfy));
        float _t16 = -(_qx * _selfx) - java.lang.Math.fma(_qy, _selfy, _qz * _selfz);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_qy, _t13, -_qz * _t14) + java.lang.Math.fma(_qw, _t15, -_qx * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_qz, _t15, -(_qy * _t16)) + java.lang.Math.fma(_qw, _t14, -_qx * _t13));
        return conjugateBy_unsafe_fma_s30370fa7_1(dest, _selfw, _qx, _qz, _qw, _t0, _t13, _t14, _t15, _t16);
    }

    /** Piece 2 of {@code conjugateBy_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long conjugateBy_unsafe_fma_s30370fa7_1(long dest, float _selfw, float _qx, float _qz, float _qw, float _t0, float _t13, float _t14, float _t15, float _t16) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_qx, _t14, _qw * _t13) + java.lang.Math.fma(_t0, _t15, -_qz * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        return dest;
    }

    /** {@code conjugateBy_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long conjugateBy_unsafe_mulAdd(long dest, long src, long q) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _qx = UnsafeOpsHolder.U.getFloat(q);
        float _qy = UnsafeOpsHolder.U.getFloat(q + 4L);
        float _qz = UnsafeOpsHolder.U.getFloat(q + 8L);
        float _qw = UnsafeOpsHolder.U.getFloat(q + 12L);
        float _t0 = -_qy;
        float _t13 = _t0 * _selfx + (_qx * _selfy + _qw * _selfz);
        float _t14 = _qz * _selfx + (_qw * _selfy - _qx * _selfz);
        float _t15 = _qw * _selfx + (_qy * _selfz - _qz * _selfy);
        float _t16 = -(_qx * _selfx) - (_qy * _selfy + _qz * _selfz);
        UnsafeOpsHolder.U.putFloat(dest, _qy * _t13 - _qz * _t14 + (_qw * _t15 - _qx * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _qz * _t15 - _qy * _t16 + (_qw * _t14 - _qx * _t13));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _qx * _t14 + _qw * _t13 + (_t0 * _t15 - _qz * _t16));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw);
        return dest;
    }

    public static long difference_unsafe(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return difference_unsafe_mulAdd(dest, src, otherX, otherY, otherZ, otherW);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3_inv = 1.0f / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        float _sp1 = _t3_inv * _selfz;
        float _sp0 = _selfy * _t3_inv;
        UnsafeOpsHolder.U.putFloat(dest, (java.lang.Math.fma(otherX, _selfw, -otherW * _selfx) + java.lang.Math.fma(otherY, _selfz, -otherZ * _selfy)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(java.lang.Math.fma(otherY, _selfw, otherZ * _selfx), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, (java.lang.Math.fma(otherX, _selfy, -otherW * _selfz) + java.lang.Math.fma(otherZ, _selfw, -otherY * _selfx)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(java.lang.Math.fma(otherX, _selfx, otherW * _selfw), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
        return dest;
    }

    /** {@code difference_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long difference_unsafe_mulAdd(long dest, long src, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3_inv = 1.0f / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        float _sp1 = _t3_inv * _selfz;
        float _sp0 = _selfy * _t3_inv;
        UnsafeOpsHolder.U.putFloat(dest, (otherX * _selfw - otherW * _selfx + (otherY * _selfz - otherZ * _selfy)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (otherY * _selfw + otherZ * _selfx) * _t3_inv + (-otherX * _sp1 - otherW * _sp0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, (otherX * _selfy - otherW * _selfz + (otherZ * _selfw - otherY * _selfx)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, (otherX * _selfx + otherW * _selfw) * _t3_inv + (otherZ * _sp1 + otherY * _sp0));
        return dest;
    }

    public static long difference_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return difference_unsafe_fma(dest, src, other);
        return difference_unsafe_mulAdd(dest, src, other);
    }

    /** {@code difference_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long difference_unsafe_fma(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t3_inv = 1.0f / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        float _sp1 = _t3_inv * _selfz;
        float _sp0 = _selfy * _t3_inv;
        UnsafeOpsHolder.U.putFloat(dest, (java.lang.Math.fma(_otherx, _selfw, -_otherw * _selfx) + java.lang.Math.fma(_othery, _selfz, -_otherz * _selfy)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(java.lang.Math.fma(_othery, _selfw, _otherz * _selfx), _t3_inv, java.lang.Math.fma(-_otherx, _sp1, -_otherw * _sp0)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, (java.lang.Math.fma(_otherx, _selfy, -_otherw * _selfz) + java.lang.Math.fma(_otherz, _selfw, -_othery * _selfx)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(java.lang.Math.fma(_otherx, _selfx, _otherw * _selfw), _t3_inv, java.lang.Math.fma(_otherz, _sp1, _othery * _sp0)));
        return dest;
    }

    /** {@code difference_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long difference_unsafe_mulAdd(long dest, long src, long other) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _otherx = UnsafeOpsHolder.U.getFloat(other);
        float _othery = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _otherz = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _otherw = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _t3_inv = 1.0f / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        float _sp1 = _t3_inv * _selfz;
        float _sp0 = _selfy * _t3_inv;
        UnsafeOpsHolder.U.putFloat(dest, (_otherx * _selfw - _otherw * _selfx + (_othery * _selfz - _otherz * _selfy)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (_othery * _selfw + _otherz * _selfx) * _t3_inv + (-_otherx * _sp1 - _otherw * _sp0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, (_otherx * _selfy - _otherw * _selfz + (_otherz * _selfw - _othery * _selfx)) * _t3_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, (_otherx * _selfx + _otherw * _selfw) * _t3_inv + (_otherz * _sp1 + _othery * _sp0));
        return dest;
    }

    public static float dot_unsafe(long src, float otherX, float otherY, float otherZ, float otherW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(otherW, UnsafeOpsHolder.U.getFloat(src + 12L), java.lang.Math.fma(otherZ, UnsafeOpsHolder.U.getFloat(src + 8L), java.lang.Math.fma(otherX, UnsafeOpsHolder.U.getFloat(src), otherY * UnsafeOpsHolder.U.getFloat(src + 4L))));
        } else {
            return otherW * UnsafeOpsHolder.U.getFloat(src + 12L) + (otherZ * UnsafeOpsHolder.U.getFloat(src + 8L) + (otherX * UnsafeOpsHolder.U.getFloat(src) + otherY * UnsafeOpsHolder.U.getFloat(src + 4L)));
        }
    }

    public static float dot_unsafe(long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(UnsafeOpsHolder.U.getFloat(other + 12L), UnsafeOpsHolder.U.getFloat(src + 12L), java.lang.Math.fma(UnsafeOpsHolder.U.getFloat(other + 8L), UnsafeOpsHolder.U.getFloat(src + 8L), java.lang.Math.fma(UnsafeOpsHolder.U.getFloat(other), UnsafeOpsHolder.U.getFloat(src), UnsafeOpsHolder.U.getFloat(other + 4L) * UnsafeOpsHolder.U.getFloat(src + 4L))));
        } else {
            return UnsafeOpsHolder.U.getFloat(other + 12L) * UnsafeOpsHolder.U.getFloat(src + 12L) + (UnsafeOpsHolder.U.getFloat(other + 8L) * UnsafeOpsHolder.U.getFloat(src + 8L) + (UnsafeOpsHolder.U.getFloat(other) * UnsafeOpsHolder.U.getFloat(src) + UnsafeOpsHolder.U.getFloat(other + 4L) * UnsafeOpsHolder.U.getFloat(src + 4L)));
        }
    }

    public static long exp_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t2 = Math.exp(UnsafeOpsHolder.U.getFloat(src + 12L));
        if (!(_t2 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.exp_degenerate(dest, src);
        float _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t5) * _t2);
        return dest;
    }

    /** {@code exp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long exp_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t2 = Math.exp(UnsafeOpsHolder.U.getFloat(src + 12L));
        if (!(_t2 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.exp_degenerate(dest, src);
        float _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t5 = (float) java.lang.Math.sqrt(_t4);
        float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t11);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t5) * _t2);
        return dest;
    }

    public static long exp_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.exp_degenerate_unsafe(dest, src);
        FloatQuatOpsKernelsSegment.exp_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L);
        return dest;
    }

    public static long exp_degenerate_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t3 = Math.min(Math.exp(0.5f * UnsafeOpsHolder.U.getFloat(src + 12L)), 3.4028235E38f);
        float _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, _t3 * (_t3 * (_selfx * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t3 * (_t3 * (_selfy * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t3 * (_t3 * (_selfz * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t3 * (_t3 * Math.cosWithSin(_t6)));
        return dest;
    }

    /** {@code exp_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long exp_degenerate_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t3 = Math.min(Math.exp(0.5f * UnsafeOpsHolder.U.getFloat(src + 12L)), 3.4028235E38f);
        float _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, _t3 * (_t3 * (_selfx * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t3 * (_t3 * (_selfy * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t3 * (_t3 * (_selfz * _t11)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t3 * (_t3 * Math.cosWithSin(_t6)));
        return dest;
    }

    public static long getEulerAnglesXYZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfx, _selfx, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw), _t9, java.lang.Math.fma(_selfx, _selfz, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(_selfx, _selfz, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXYZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfx * _selfx;
        float _t7 = _selfx * _selfw + _t4;
        float _t8 = _selfx * _selfw - _t4;
        float _t9 = _t6 - _selfy * _selfy;
        float _t10 = _t6 - _selfz * _selfz;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2((_selfx * _selfy + _selfz * _selfw) * _t9 + (_selfx * _selfz - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_selfx * _selfz + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesXYZ_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfx, _selfx, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw), _t9, java.lang.Math.fma(_selfx, _selfz, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(_selfx, _selfz, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXYZ_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfx * _selfx;
        float _t7 = _selfx * _selfw + _t4;
        float _t8 = _selfx * _selfw - _t4;
        float _t9 = _t6 - _selfy * _selfy;
        float _t10 = _t6 - _selfz * _selfz;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2((_selfx * _selfy + _selfz * _selfw) * _t9 + (_selfx * _selfz - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_selfx * _selfz + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesXZY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = java.lang.Math.fma(_t1, _selfx, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _t5), _t7, _t9 * java.lang.Math.fma(-_selfx, _selfz, _selfy * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_t1, _selfy, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXZY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = _t1 * _selfx + 0.5f;
        float _t7 = _selfx * _selfw + _t4;
        float _t8 = _selfx * _selfw - _t4;
        float _t9 = _t6 - _selfz * _selfz;
        float _t10 = _t6 - _selfy * _selfy;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2((_selfx * _selfy + _t5) * _t7 + _t9 * (_selfy * _selfw - _selfx * _selfz), _t7 * _t8 + _t10 * _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t1 * _selfy + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesXZY_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = java.lang.Math.fma(_t1, _selfx, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _t5), _t7, _t9 * java.lang.Math.fma(-_selfx, _selfz, _selfy * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_t1, _selfy, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXZY_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = _t1 * _selfx + 0.5f;
        float _t7 = _selfx * _selfw + _t4;
        float _t8 = _selfx * _selfw - _t4;
        float _t9 = _t6 - _selfz * _selfz;
        float _t10 = _t6 - _selfy * _selfy;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2((_selfx * _selfy + _t5) * _t7 + _t9 * (_selfy * _selfw - _selfx * _selfz), _t7 * _t8 + _t10 * _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t1 * _selfy + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesYXZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _t5);
        float _t8 = java.lang.Math.fma(_t0, _selfz, _t5);
        float _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        float _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfw, _t4), _t9 * java.lang.Math.fma(-_selfx, _selfy, _selfz * _selfw)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_selfx, _selfw, -_t4), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYXZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfy * _selfy;
        float _t7 = _selfx * _selfz + _t5;
        float _t8 = _t0 * _selfz + _t5;
        float _t9 = _t0 * _selfx + _t6;
        float _t10 = _t6 - _selfz * _selfz;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7 * (_selfx * _selfw + _t4) + _t9 * (_selfz * _selfw - _selfx * _selfy), _t7 * _t8 + _t9 * _t10));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_selfx * _selfw - _t4, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesYXZ_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _t5);
        float _t8 = java.lang.Math.fma(_t0, _selfz, _t5);
        float _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        float _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfw, _t4), _t9 * java.lang.Math.fma(-_selfx, _selfy, _selfz * _selfw)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_selfx, _selfw, -_t4), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYXZ_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfy * _selfy;
        float _t7 = _selfx * _selfz + _t5;
        float _t8 = _t0 * _selfz + _t5;
        float _t9 = _t0 * _selfx + _t6;
        float _t10 = _t6 - _selfz * _selfz;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7 * (_selfx * _selfw + _t4) + _t9 * (_selfz * _selfw - _selfx * _selfy), _t7 * _t8 + _t9 * _t10));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_selfx * _selfw - _t4, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesYZX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfx * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5f);
        float _t7 = java.lang.Math.fma(_selfy, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfy, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t10 = java.lang.Math.fma(-_selfx, _selfx, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz), _t9, java.lang.Math.fma(_selfx, _selfy, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_selfx, _selfy, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYZX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfx * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = 0.5f - _selfy * _selfy;
        float _t7 = _selfy * _selfw + _t4;
        float _t8 = _selfy * _selfw - _t4;
        float _t9 = _t6 - _selfz * _selfz;
        float _t10 = _t6 - _selfx * _selfx;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2((_selfx * _selfw + _selfy * _selfz) * _t9 + (_selfx * _selfy - _t5) * _t8, _t7 * _t8 + _t10 * _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_selfx * _selfy + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesYZX_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfx * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5f);
        float _t7 = java.lang.Math.fma(_selfy, _selfw, _t4);
        float _t8 = java.lang.Math.fma(_selfy, _selfw, -_t4);
        float _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        float _t10 = java.lang.Math.fma(-_selfx, _selfx, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz), _t9, java.lang.Math.fma(_selfx, _selfy, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(java.lang.Math.fma(_selfx, _selfy, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYZX_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t4 = _selfx * _selfz;
        float _t5 = _selfz * _selfw;
        float _t6 = 0.5f - _selfy * _selfy;
        float _t7 = _selfy * _selfw + _t4;
        float _t8 = _selfy * _selfw - _t4;
        float _t9 = _t6 - _selfz * _selfz;
        float _t10 = _t6 - _selfx * _selfx;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2((_selfx * _selfw + _selfy * _selfz) * _t9 + (_selfx * _selfy - _t5) * _t8, _t7 * _t8 + _t10 * _t9));
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_selfx * _selfy + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesZXY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfx * _selfy;
        float _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5f);
        float _t7 = java.lang.Math.fma(_selfz, _selfw, _t5);
        float _t8 = java.lang.Math.fma(_selfz, _selfw, -_t5);
        float _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        float _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw), _t9, java.lang.Math.fma(_t0, _selfw, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_selfx, _selfw, _t4), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZXY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfx * _selfy;
        float _t6 = 0.5f - _selfz * _selfz;
        float _t7 = _selfz * _selfw + _t5;
        float _t8 = _selfz * _selfw - _t5;
        float _t9 = _t0 * _selfx + _t6;
        float _t10 = _t6 - _selfy * _selfy;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2((_selfx * _selfz + _selfy * _selfw) * _t9 + (_t0 * _selfw + _t4) * _t8, _t7 * _t8 + _t9 * _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_selfx * _selfw + _t4, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesZXY_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfx * _selfy;
        float _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5f);
        float _t7 = java.lang.Math.fma(_selfz, _selfw, _t5);
        float _t8 = java.lang.Math.fma(_selfz, _selfw, -_t5);
        float _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        float _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw), _t9, java.lang.Math.fma(_t0, _selfw, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_selfx, _selfw, _t4), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZXY_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = -_selfx;
        float _t4 = _selfy * _selfz;
        float _t5 = _selfx * _selfy;
        float _t6 = 0.5f - _selfz * _selfz;
        float _t7 = _selfz * _selfw + _t5;
        float _t8 = _selfz * _selfw - _t5;
        float _t9 = _t0 * _selfx + _t6;
        float _t10 = _t6 - _selfy * _selfy;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2((_selfx * _selfz + _selfy * _selfw) * _t9 + (_t0 * _selfw + _t4) * _t8, _t7 * _t8 + _t9 * _t10));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_selfx * _selfw + _t4, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesZYX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = -_selfx;
        float _t4 = _selfz * _selfw;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _t4);
        float _t8 = java.lang.Math.fma(_t3, _selfy, _t4);
        float _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t10 = java.lang.Math.fma(_t3, _selfx, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfz, _t5), _t9 * java.lang.Math.fma(-_selfy, _selfz, _selfx * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(_t3, _selfz, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZYX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = -_selfx;
        float _t4 = _selfz * _selfw;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfz * _selfz;
        float _t7 = _selfx * _selfy + _t4;
        float _t8 = _t3 * _selfy + _t4;
        float _t9 = _t6 - _selfy * _selfy;
        float _t10 = _t3 * _selfx + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7 * (_selfx * _selfz + _t5) + _t9 * (_selfx * _selfw - _selfy * _selfz), _t7 * _t8 + _t10 * _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t3 * _selfz + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long getEulerAnglesZYX_unsafe(long dest, long src, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_unsafe_mulAdd(dest, src, epsilon);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = -_selfx;
        float _t4 = _selfz * _selfw;
        float _t5 = _selfy * _selfw;
        float _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5f);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _t4);
        float _t8 = java.lang.Math.fma(_t3, _selfy, _t4);
        float _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        float _t10 = java.lang.Math.fma(_t3, _selfx, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfz, _t5), _t9 * java.lang.Math.fma(-_selfy, _selfz, _selfx * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(java.lang.Math.fma(_t3, _selfz, _t5), (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZYX_unsafe_mulAdd(long dest, long src, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = -_selfx;
        float _t4 = _selfz * _selfw;
        float _t5 = _selfy * _selfw;
        float _t6 = 0.5f - _selfz * _selfz;
        float _t7 = _selfx * _selfy + _t4;
        float _t8 = _t3 * _selfy + _t4;
        float _t9 = _t6 - _selfy * _selfy;
        float _t10 = _t3 * _selfx + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t8, _t10));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, Math.atan2(_t7 * (_selfx * _selfz + _t5) + _t9 * (_selfx * _selfw - _selfy * _selfz), _t7 * _t8 + _t10 * _t9));
            UnsafeOpsHolder.U.putFloat(dest + 8L, Math.atan2(_t7, _t9));
        }
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.atan2(_t3 * _selfz + _t5, (float) java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static long integrate_unsafe(long dest, long src, float angularVelX, float angularVelY, float angularVelZ, float dt) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return integrate_unsafe_fma(dest, src, angularVelX, angularVelY, angularVelZ, dt);
        return integrate_unsafe_mulAdd(dest, src, angularVelX, angularVelY, angularVelZ, dt);
    }

    /** {@code integrate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long integrate_unsafe_fma(long dest, long src, float angularVelX, float angularVelY, float angularVelZ, float dt) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * dt;
        float _t1 = angularVelZ * _t0;
        float _t2 = angularVelX * _t0;
        float _t3 = angularVelY * _t0;
        float _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t9, java.lang.Math.fma(_selfw, _t2, java.lang.Math.fma(_selfz, _t3, -(_selfy * _t1))) * _t12));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(_selfw, _t3, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2))) * _t12));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(_selfw, _t1, java.lang.Math.fma(_selfy, _t2, -(_selfx * _t3))) * _t12));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t9, -java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_selfx, _t2, _selfy * _t3)) * _t12));
        return dest;
    }

    /** {@code integrate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long integrate_unsafe_mulAdd(long dest, long src, float angularVelX, float angularVelY, float angularVelZ, float dt) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * dt;
        float _t1 = angularVelZ * _t0;
        float _t2 = angularVelX * _t0;
        float _t3 = angularVelY * _t0;
        float _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t9 + (_selfw * _t2 + (_selfz * _t3 - _selfy * _t1)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t9 + (_selfw * _t3 + (_selfx * _t1 - _selfz * _t2)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t9 + (_selfw * _t1 + (_selfy * _t2 - _selfx * _t3)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t9 - (_selfz * _t1 + (_selfx * _t2 + _selfy * _t3)) * _t12);
        return dest;
    }

    public static long integrate_unsafe(long dest, long src, long angularVel, float dt) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return integrate_unsafe_fma(dest, src, angularVel, dt);
        return integrate_unsafe_mulAdd(dest, src, angularVel, dt);
    }

    /** {@code integrate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long integrate_unsafe_fma(long dest, long src, long angularVel, float dt) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * dt;
        float _t1 = UnsafeOpsHolder.U.getFloat(angularVel + 8L) * _t0;
        float _t2 = UnsafeOpsHolder.U.getFloat(angularVel) * _t0;
        float _t3 = UnsafeOpsHolder.U.getFloat(angularVel + 4L) * _t0;
        float _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t9, java.lang.Math.fma(_selfw, _t2, java.lang.Math.fma(_selfz, _t3, -(_selfy * _t1))) * _t12));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(_selfw, _t3, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2))) * _t12));
        return integrate_unsafe_fma_s1addb2d7_1(dest, _selfx, _selfy, _selfz, _selfw, _t1, _t2, _t3, _t9, _t12);
    }

    /** Piece 2 of {@code integrate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long integrate_unsafe_fma_s1addb2d7_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t1, float _t2, float _t3, float _t9, float _t12) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(_selfw, _t1, java.lang.Math.fma(_selfy, _t2, -(_selfx * _t3))) * _t12));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t9, -java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_selfx, _t2, _selfy * _t3)) * _t12));
        return dest;
    }

    /** {@code integrate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long integrate_unsafe_mulAdd(long dest, long src, long angularVel, float dt) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * dt;
        float _t1 = UnsafeOpsHolder.U.getFloat(angularVel + 8L) * _t0;
        float _t2 = UnsafeOpsHolder.U.getFloat(angularVel) * _t0;
        float _t3 = UnsafeOpsHolder.U.getFloat(angularVel + 4L) * _t0;
        float _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t9 + (_selfw * _t2 + (_selfz * _t3 - _selfy * _t1)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t9 + (_selfw * _t3 + (_selfx * _t1 - _selfz * _t2)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t9 + (_selfw * _t1 + (_selfy * _t2 - _selfx * _t3)) * _t12);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t9 - (_selfz * _t1 + (_selfx * _t2 + _selfy * _t3)) * _t12);
        return dest;
    }

    public static long invNegativeX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        float _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t7 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invNegativeX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invNegativeX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfz + _selfy * _selfw;
        float _t8 = _selfx * _selfy - _selfz * _selfw;
        float _t12 = 0.5f * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t7 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long invNegativeY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        float _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t8 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invNegativeY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invNegativeY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfy + _selfz * _selfw;
        float _t8 = _selfy * _selfz - _selfx * _selfw;
        float _t12 = 0.5f * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t8 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long invNegativeZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        float _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t12 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invNegativeZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invNegativeZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfw + _selfy * _selfz;
        float _t8 = _selfx * _selfz - _selfy * _selfw;
        float _t12 = 0.5f * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t12 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long invNormalizedNegativeX_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(_selfy, _t1, -1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfw, _t0, -(_selfx * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -java.lang.Math.fma(_selfx, _t0, _selfw * _t1));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, _selfz * _t0 + (_selfy * _t1 - 1.0f));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfw * _t0 - _selfx * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_selfx * _t0 + _selfw * _t1));
            return dest;
        }
    }

    public static long invNormalizedNegativeY_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, -java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t0, java.lang.Math.fma(_selfz, _t1, -1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfw, _t0, -(_selfy * _t1)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, -(_selfy * _t0 + _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t0 + (_selfz * _t1 - 1.0f));
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfw * _t0 - _selfy * _t1);
            return dest;
        }
    }

    public static long invNormalizedNegativeZ_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfx + _selfx;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfw, _t0, -(_selfz * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t0, java.lang.Math.fma(_selfx, _t1, -1.0f)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfx + _selfx;
            UnsafeOpsHolder.U.putFloat(dest, _selfw * _t0 - _selfz * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_selfz * _t0 + _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t0 + (_selfx * _t1 - 1.0f));
            return dest;
        }
    }

    public static long invNormalizedPositiveX_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(-_selfy, _t0, java.lang.Math.fma(-_selfz, _t1, 1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t0, -(_selfw * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t1, _selfw * _t0));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, 1.0f - _selfz * _t1 - _selfy * _t0);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t0 - _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t1 + _selfw * _t0);
            return dest;
        }
    }

    public static long invNormalizedPositiveY_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(-_selfz, _t1, java.lang.Math.fma(-_selfx, _t0, 1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t1, -(_selfw * _t0)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, _selfy * _t0 + _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 1.0f - _selfx * _t0 - _selfz * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t1 - _selfw * _t0);
            return dest;
        }
    }

    public static long invNormalizedPositiveZ_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t0, -(_selfw * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfz, _t1, _selfw * _t0));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(-_selfx, _t0, java.lang.Math.fma(-_selfy, _t1, 1.0f)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, _selfz * _t0 - _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfz * _t1 + _selfw * _t0);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 1.0f - _selfy * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static long invPositiveX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        float _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t7 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invPositiveX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invPositiveX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfz + _selfy * _selfw;
        float _t8 = _selfx * _selfy - _selfz * _selfw;
        float _t12 = 0.5f * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t7 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long invPositiveY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        float _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t8 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invPositiveY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invPositiveY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfy + _selfz * _selfw;
        float _t8 = _selfy * _selfz - _selfx * _selfw;
        float _t12 = 0.5f * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t8 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long invPositiveZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        float _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code invPositiveZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invPositiveZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfw + _selfy * _selfz;
        float _t8 = _selfx * _selfz - _selfy * _selfw;
        float _t12 = 0.5f * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static float length_unsafe(long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy))));
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            return (float) java.lang.Math.sqrt(_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        }
    }

    public static float lengthSquared_unsafe(long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            return java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            return _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
        }
    }

    public static long log_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return log_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)));
        return dest;
    }

    /** {@code log_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long log_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * Math.log(_selfw * _selfw + _t2));
        return dest;
    }

    public static long negativeX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        float _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t8 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code negativeX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long negativeX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfy + _selfz * _selfw;
        float _t8 = _selfx * _selfz - _selfy * _selfw;
        float _t12 = 0.5f * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t8 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long negativeY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        float _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t7 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code negativeY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long negativeY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfw + _selfy * _selfz;
        float _t8 = _selfx * _selfy - _selfz * _selfw;
        float _t12 = 0.5f * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t12 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t7 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long negativeZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        float _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t12 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code negativeZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long negativeZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfz + _selfy * _selfw;
        float _t8 = _selfy * _selfz - _selfx * _selfw;
        float _t12 = 0.5f * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, -(_t7 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t8 * _t15));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t12 * _t15));
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long normalize_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return normalize_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
        if (_t3 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _selfx * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t4);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    /** {@code normalize_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long normalize_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
        float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
        if (_t3 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _selfx * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t4);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t4);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
        }
        return dest;
    }

    public static long normalizedNegativeX_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(_selfy, _t1, -1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -java.lang.Math.fma(_selfx, _t1, _selfw * _t0));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t0)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, _selfz * _t0 + (_selfy * _t1 - 1.0f));
            UnsafeOpsHolder.U.putFloat(dest + 4L, -(_selfx * _t1 + _selfw * _t0));
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfw * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static long normalizedNegativeY_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfx + _selfx;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfw, _t0, -(_selfy * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(_selfz, _t0, -1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfz + _selfz;
            float _t1 = _selfx + _selfx;
            UnsafeOpsHolder.U.putFloat(dest, _selfw * _t0 - _selfy * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t1 + (_selfz * _t0 - 1.0f));
            UnsafeOpsHolder.U.putFloat(dest + 8L, -(_selfy * _t0 + _selfw * _t1));
            return dest;
        }
    }

    public static long normalizedNegativeZ_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, -java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfw, _t0, -(_selfz * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(_selfx, _t0, -1.0f)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, -(_selfz * _t0 + _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfw * _t0 - _selfz * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t1 + (_selfx * _t0 - 1.0f));
            return dest;
        }
    }

    public static long normalizedPositiveX_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(-_selfy, _t0, java.lang.Math.fma(-_selfz, _t1, 1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t1, -(_selfw * _t0)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfy + _selfy;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, 1.0f - _selfz * _t1 - _selfy * _t0);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t0 + _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t1 - _selfw * _t0);
            return dest;
        }
    }

    public static long normalizedPositiveY_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfy, _t0, -(_selfw * _t1)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(-_selfz, _t1, java.lang.Math.fma(-_selfx, _t0, 1.0f)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t1, _selfw * _t0));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfz + _selfz;
            UnsafeOpsHolder.U.putFloat(dest, _selfy * _t0 - _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 1.0f - _selfx * _t0 - _selfz * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t1 + _selfw * _t0);
            return dest;
        }
    }

    public static long normalizedPositiveZ_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfz, _t1, -(_selfw * _t0)));
            UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(-_selfx, _t0, java.lang.Math.fma(-_selfy, _t1, 1.0f)));
            return dest;
        } else {
            float _selfx = UnsafeOpsHolder.U.getFloat(src);
            float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _t0 = _selfx + _selfx;
            float _t1 = _selfy + _selfy;
            UnsafeOpsHolder.U.putFloat(dest, _selfz * _t0 + _selfw * _t1);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _selfz * _t1 - _selfw * _t0);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 1.0f - _selfy * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static long positiveX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveX_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        float _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t8 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code positiveX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long positiveX_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfy + _selfz * _selfw;
        float _t8 = _selfx * _selfz - _selfy * _selfw;
        float _t12 = 0.5f * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t8 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long positiveY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveY_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        float _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t7 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code positiveY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long positiveY_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfw + _selfy * _selfz;
        float _t8 = _selfx * _selfy - _selfz * _selfw;
        float _t12 = 0.5f * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t12 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t7 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long positiveZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveZ_unsafe_mulAdd(dest, src);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        float _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        float _t12 = 0.5f * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    /** {@code positiveZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long positiveZ_unsafe_mulAdd(long dest, long src) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t7 = _selfx * _selfz + _selfy * _selfw;
        float _t8 = _selfy * _selfz - _selfx * _selfw;
        float _t12 = 0.5f * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _t7 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t8 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t15);
        } else {
            UnsafeOpsHolder.U.putFloat(dest, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
            UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        }
        return dest;
    }

    public static long pow_unsafe(long dest, long src, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_unsafe_mulAdd(dest, src, t);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t7 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t14 = Math.exp(t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)));
        if (!(_t14 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.pow_degenerate(dest, src, t);
        float _t15 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        float _t16 = Math.sinWithCos(_t7) * _t14;
        UnsafeOpsHolder.U.putFloat(dest, _t16 * (_selfx * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t16 * (_selfy * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t16 * (_selfz * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t14 * (_t2 > 0.0f ? Math.cosWithSin(_t7) : 1.0f));
        return dest;
    }

    /** {@code pow_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long pow_unsafe_mulAdd(long dest, long src, float t) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t7 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t14 = Math.exp(t == 0.0f ? 0.0f : t * 0.5f * Math.log(_selfw * _selfw + _t2));
        if (!(_t14 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsAddress.pow_degenerate(dest, src, t);
        float _t15 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        float _t16 = Math.sinWithCos(_t7) * _t14;
        UnsafeOpsHolder.U.putFloat(dest, _t16 * (_selfx * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t16 * (_selfy * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t16 * (_selfz * _t15));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t14 * (_t2 > 0.0f ? Math.cosWithSin(_t7) : 1.0f));
        return dest;
    }

    public static long pow_degenerate(long dest, long src, float t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.pow_degenerate_unsafe(dest, src, t);
        FloatQuatOpsKernelsSegment.pow_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, t);
        return dest;
    }

    public static long pow_degenerate_unsafe(long dest, long src, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_unsafe_mulAdd(dest, src, t);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _t15 * (_t15 * (_t9 * (_selfx * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t15 * (_t15 * (_t9 * (_selfy * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t15 * (_t15 * (_t9 * (_selfz * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f)));
        return dest;
    }

    /** {@code pow_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long pow_degenerate_unsafe_mulAdd(long dest, long src, float t) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(_selfw * _selfw + _t2))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        UnsafeOpsHolder.U.putFloat(dest, _t15 * (_t15 * (_t9 * (_selfx * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t15 * (_t15 * (_t9 * (_selfy * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t15 * (_t15 * (_t9 * (_selfz * _t16))));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f)));
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float step) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, targetX, targetY, targetZ, targetW, step);
        return rotateTowards_unsafe_mulAdd(dest, src, targetX, targetY, targetZ, targetW, step);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float step) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY)));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = java.lang.Math.fma(-targetW, _t13, _selfw);
        float _t15 = java.lang.Math.fma(-targetZ, _t13, _selfz);
        float _t16 = java.lang.Math.fma(-targetX, _t13, _selfx);
        float _t17 = java.lang.Math.fma(-targetY, _t13, _selfy);
        float _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        float _t25 = Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25f, _t21, _t12));
        float _t27 = java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5));
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        return rotateTowards_unsafe_fma_sc2de3c1c_1(dest, targetY, _selfy, _t28, _t29, java.lang.Math.fma(_selfx, _t28, targetX * _t29), java.lang.Math.fma(_selfw, _t28, targetW * _t29), java.lang.Math.fma(_selfz, _t28, targetZ * _t29));
    }

    /** Piece 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_sc2de3c1c_1(long dest, float targetY, float _selfy, float _t28, float _t29, float _t34, float _t35, float _t36) {
        float _t37 = java.lang.Math.fma(_selfy, _t28, targetY * _t29);
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        UnsafeOpsHolder.U.putFloat(dest, _t34 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t37 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t36 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t35 * _t42);
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, float targetX, float targetY, float targetZ, float targetW, float step) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = _selfw - targetW * _t13;
        float _t15 = _selfz - targetZ * _t13;
        float _t16 = _selfx - targetX * _t13;
        float _t17 = _selfy - targetY * _t13;
        float _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        float _t25 = Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * (0.25f * _t21 + _t12));
        float _t27 = Math.cosWithSin(_t5) - _t25 * _t12;
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        return rotateTowards_unsafe_mulAdd_sac2bf7c5_1(dest, _selfx * _t28 + targetX * _t29, _selfw * _t28 + targetW * _t29, _selfz * _t28 + targetZ * _t29, _selfy * _t28 + targetY * _t29);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_sac2bf7c5_1(long dest, float _t34, float _t35, float _t36, float _t37) {
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        UnsafeOpsHolder.U.putFloat(dest, _t34 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t37 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t36 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t35 * _t42);
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, long target, float step) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, target, step);
        return rotateTowards_unsafe_mulAdd(dest, src, target, step);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, long target, float step) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety)));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = java.lang.Math.fma(-_targetw, _t13, _selfw);
        float _t15 = java.lang.Math.fma(-_targetz, _t13, _selfz);
        float _t16 = java.lang.Math.fma(-_targetx, _t13, _selfx);
        float _t17 = java.lang.Math.fma(-_targety, _t13, _selfy);
        float _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        float _t25 = Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25f, _t21, _t12));
        return rotateTowards_unsafe_fma_sb1885abf_1(dest, _selfx, _selfy, _selfz, _selfw, _targetx, _targety, _targetz, _targetw, _t13, _t25, java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5)));
    }

    /** Piece 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_sb1885abf_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _targetx, float _targety, float _targetz, float _targetw, float _t13, float _t25, float _t27) {
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        float _t34 = java.lang.Math.fma(_selfx, _t28, _targetx * _t29);
        float _t35 = java.lang.Math.fma(_selfw, _t28, _targetw * _t29);
        float _t36 = java.lang.Math.fma(_selfz, _t28, _targetz * _t29);
        float _t37 = java.lang.Math.fma(_selfy, _t28, _targety * _t29);
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        UnsafeOpsHolder.U.putFloat(dest, _t34 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t37 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t36 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t35 * _t42);
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, long target, float step) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _targetx = UnsafeOpsHolder.U.getFloat(target);
        float _targety = UnsafeOpsHolder.U.getFloat(target + 4L);
        float _targetz = UnsafeOpsHolder.U.getFloat(target + 8L);
        float _targetw = UnsafeOpsHolder.U.getFloat(target + 12L);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = _selfw - _targetw * _t13;
        float _t15 = _selfz - _targetz * _t13;
        float _t16 = _selfx - _targetx * _t13;
        float _t17 = _selfy - _targety * _t13;
        float _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        float _t25 = Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * (0.25f * _t21 + _t12));
        return rotateTowards_unsafe_mulAdd_sdc78ce94_1(dest, _selfx, _selfy, _selfz, _selfw, _targetx, _targety, _targetz, _targetw, _t13, _t25, Math.cosWithSin(_t5) - _t25 * _t12);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_sdc78ce94_1(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _targetx, float _targety, float _targetz, float _targetw, float _t13, float _t25, float _t27) {
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        float _t34 = _selfx * _t28 + _targetx * _t29;
        float _t35 = _selfw * _t28 + _targetw * _t29;
        float _t36 = _selfz * _t28 + _targetz * _t29;
        float _t37 = _selfy * _t28 + _targety * _t29;
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        UnsafeOpsHolder.U.putFloat(dest, _t34 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t37 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t36 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t35 * _t42);
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        FloatQuatOpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return lookAlong_lh_unsafe_fma_sc15c32f4_1(dest, dirX, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sc15c32f4_1(long dest, float dirX, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32) {
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_unsafe_fma_sc15c32f4_2(dest, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sc15c32f4_2(long dest, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_unsafe_fma_sc15c32f4_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sc15c32f4_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_unsafe_mulAdd_s588deedb_1(dest, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s588deedb_1(long dest, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_unsafe_mulAdd_s588deedb_2(dest, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s588deedb_2(long dest, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        return lookAlong_lh_unsafe_mulAdd_s588deedb_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s588deedb_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        FloatQuatOpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        return lookAlong_rh_unsafe_fma_s21542cce_1(dest, dirX, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29, _t24 * _t29);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s21542cce_1(long dest, float dirX, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32) {
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        return lookAlong_rh_unsafe_fma_s21542cce_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s21542cce_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_unsafe_fma_s21542cce_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s21542cce_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        return lookAlong_rh_unsafe_mulAdd_sac4825bd_1(dest, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t23, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, dirX * _t13 + _t30);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sac4825bd_1(long dest, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34) {
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_unsafe_mulAdd_sac4825bd_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sac4825bd_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        return lookAlong_rh_unsafe_mulAdd_sac4825bd_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sac4825bd_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dir, up);
        FloatQuatOpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dir, up);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dir, up);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        return lookAlong_lh_unsafe_fma_s96ce96ea_1(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s96ce96ea_1(long dest, float _dirx, float _diry, float _dirz, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        return lookAlong_lh_unsafe_fma_s96ce96ea_2(dest, _dirz, _selfx, _selfy, _selfz, _selfw, _t0, _t12, _t13, _t14, _t21, _t28, _t29, _t30, _t32, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f)))), java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f)))), java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32))));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s96ce96ea_2(long dest, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t21, float _t28, float _t29, float _t30, float _t32, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62) {
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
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
        return lookAlong_lh_unsafe_fma_s96ce96ea_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s96ce96ea_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        return lookAlong_lh_unsafe_mulAdd_se2d36c15_1(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_se2d36c15_1(long dest, float _dirx, float _diry, float _dirz, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        return lookAlong_lh_unsafe_mulAdd_se2d36c15_2(dest, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29), 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_se2d36c15_2(long dest, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65) {
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        return lookAlong_lh_unsafe_mulAdd_se2d36c15_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_se2d36c15_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dir, up);
        FloatQuatOpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dir, up);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dir, up);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        return lookAlong_rh_unsafe_fma_s5403cc14_1(dest, _dirx, _diry, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s5403cc14_1(long dest, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24) {
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        return lookAlong_rh_unsafe_fma_s5403cc14_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t17, _t22, _t29, _t30, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f)))), 0.5f / (float) java.lang.Math.sqrt(_t60));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s5403cc14_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t17, float _t22, float _t29, float _t30, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1) {
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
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
        return lookAlong_rh_unsafe_fma_s5403cc14_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s5403cc14_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        return lookAlong_rh_unsafe_mulAdd_sfcfb9957_1(dest, _dirx, _diry, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, _t22, _t23, _t24, _t23 * _t23 + (_t22 * _t22 + _t24 * _t24));
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sfcfb9957_1(long dest, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t27) {
        float _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        return lookAlong_rh_unsafe_mulAdd_sfcfb9957_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30), 0.5f / (float) java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sfcfb9957_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        return lookAlong_rh_unsafe_mulAdd_sfcfb9957_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sfcfb9957_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        FloatQuatOpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        return lookAlong_lh_unsafe_fma_se9067338_1(dest, dirX, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0f));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_se9067338_1(long dest, float dirX, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32) {
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_unsafe_fma_se9067338_2(dest, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_se9067338_2(long dest, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_unsafe_fma_se9067338_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_se9067338_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t22 * _t28;
        return lookAlong_lh_unsafe_mulAdd_sb80cdb81_1(dest, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, 1.0f - _t21 * _t28, dirX * _t12 + _t30);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sb80cdb81_1(long dest, float dirY, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33) {
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_unsafe_mulAdd_sb80cdb81_2(dest, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t65, 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sb80cdb81_2(long dest, float dirZ, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65, float _sp2, float _sp1) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        return lookAlong_lh_unsafe_mulAdd_sb80cdb81_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sb80cdb81_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        FloatQuatOpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        return lookAlong_rh_unsafe_fma_sceb4cb1a_1(dest, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t22, _t23, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30));
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_sceb4cb1a_1(long dest, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34) {
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        return lookAlong_rh_unsafe_fma_sceb4cb1a_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_sceb4cb1a_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_unsafe_fma_sceb4cb1a_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_sceb4cb1a_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        return lookAlong_rh_unsafe_mulAdd_s55703723_1(dest, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t22, _t23, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, dirX * _t13 + _t30);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s55703723_1(long dest, float dirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24, float _t29, float _t30, float _t31, float _t32, float _t34) {
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_unsafe_mulAdd_s55703723_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63), _t67, 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s55703723_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t15, float _t22, float _t29, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3, float _t67, float _sp0, float _sp2) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        return lookAlong_rh_unsafe_mulAdd_s55703723_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s55703723_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dir, up, epsilon);
        FloatQuatOpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L, epsilon);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, long dir, long up, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dir, up, epsilon);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dir, up, epsilon);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        return lookAlong_lh_unsafe_fma_sd82b6aa6_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sd82b6aa6_1(long dest, float epsilon, float _dirx, float _diry, float _dirz, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        return lookAlong_lh_unsafe_fma_sd82b6aa6_2(dest, _dirz, _selfx, _selfy, _selfz, _selfw, _t0, _t12, _t13, _t14, _t21, _t28, _t29, _t30, _t32, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f)))), java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f)))), java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32))));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sd82b6aa6_2(long dest, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t21, float _t28, float _t29, float _t30, float _t32, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62) {
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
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
        return lookAlong_lh_unsafe_fma_sd82b6aa6_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_sd82b6aa6_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        return lookAlong_lh_unsafe_mulAdd_sf9449a9b_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sf9449a9b_1(long dest, float epsilon, float _dirx, float _diry, float _dirz, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t12, float _t13, float _t14, float _t15, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t47 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        return lookAlong_lh_unsafe_mulAdd_sf9449a9b_2(dest, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29), 0.5f / (float) java.lang.Math.sqrt(_t59), 0.5f / (float) java.lang.Math.sqrt(_t61), _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sf9449a9b_2(long dest, float _dirz, float _selfx, float _selfy, float _selfz, float _selfw, float _t12, float _t13, float _t21, float _t28, float _t29, float _t33, float _t37, float _t45, float _t50, float _t52, float _t55, float _t56, float _t59, float _t61, float _t62, float _sp0, float _sp3, float _t65) {
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        return lookAlong_lh_unsafe_mulAdd_sf9449a9b_3(dest, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sf9449a9b_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t107, float _t108, float _t109, float _t110) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dir, up, epsilon);
        FloatQuatOpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L, epsilon);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, long dir, long up, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dir, up, epsilon);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dir, up, epsilon);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        return lookAlong_rh_unsafe_fma_s3ec297d8_1(dest, epsilon, _dirx, _diry, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0f), (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s3ec297d8_1(long dest, float epsilon, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24) {
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        return lookAlong_rh_unsafe_fma_s3ec297d8_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f)))), 0.5f / (float) java.lang.Math.sqrt(_t60), java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17))));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s3ec297d8_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t22, float _t29, float _t30, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63) {
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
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
        return lookAlong_rh_unsafe_fma_s3ec297d8_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s3ec297d8_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        return lookAlong_rh_unsafe_mulAdd_s1edaf42d_1(dest, epsilon, _dirx, _diry, _upx, _upy, _upz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0f, (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13);
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s1edaf42d_1(long dest, float epsilon, float _dirx, float _diry, float _upx, float _upy, float _upz, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t16, float _t17, float _t22, float _t23, float _t24) {
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        return lookAlong_rh_unsafe_mulAdd_s1edaf42d_2(dest, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t14, _t15, _t22, _t29, _t30, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31), 0.5f / (float) java.lang.Math.sqrt(_t60), _t63, 0.5f / (float) java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s1edaf42d_2(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t13, float _t14, float _t15, float _t22, float _t29, float _t30, float _t31, float _t34, float _t38, float _t46, float _t52, float _t54, float _t56, float _t57, float _t60, float _t61, float _sp1, float _t63, float _sp3) {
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
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        return lookAlong_rh_unsafe_mulAdd_s1edaf42d_3(dest, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s1edaf42d_3(long dest, float _selfx, float _selfy, float _selfz, float _selfw, float _t108, float _t109, float _t110, float _t111) {
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static long makeRotationAxis_unsafe(long dest, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, axisX * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, axisY * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, axisZ * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t0));
        return dest;
    }

    public static long makeRotationAxis_unsafe(long dest, long axis, float angle) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _axisx * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _axisy * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _axisz * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t0));
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = -dirZ;
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t33 = java.lang.Math.fma(dirX, _t12, _t30);
        float _t38 = java.lang.Math.fma(_t22, _t28, -_t14);
        float _t45 = java.lang.Math.fma(_t13, _t29, -(_t14 * _t30));
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t50 = java.lang.Math.fma(dirY, _t12, _t46);
        float _t51 = java.lang.Math.fma(dirY, _t12, -_t46);
        float _t55 = java.lang.Math.fma(_t23, _t28, _t48);
        float _t56 = java.lang.Math.fma(-_t23, _t28, _t48);
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = -dirZ;
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t33 = dirX * _t12 + _t30;
        float _t38 = _t22 * _t28 - _t14;
        float _t45 = _t13 * _t29 - _t14 * _t30;
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t50 = dirY * _t12 + _t46;
        float _t51 = dirY * _t12 - _t46;
        float _t55 = _t23 * _t28 + _t48;
        float _t56 = _t48 - _t23 * _t28;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = -dirZ;
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = java.lang.Math.fma(dirZ, _t13, 1.0f);
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = java.lang.Math.fma(dirX, _t13, _t30);
        float _t38 = java.lang.Math.fma(_t23, _t29, -_t14);
        float _t46 = java.lang.Math.fma(_t14, _t30, -_t15 * _t31);
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t52 = java.lang.Math.fma(-dirY, _t13, _t47);
        float _t53 = -_t16 - _t47;
        float _t56 = java.lang.Math.fma(_t24, _t29, _t48);
        float _t57 = java.lang.Math.fma(-_t24, _t29, _t48);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = -dirZ;
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = dirZ * _t13 + 1.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = dirX * _t13 + _t30;
        float _t38 = _t23 * _t29 - _t14;
        float _t46 = _t14 * _t30 - _t15 * _t31;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t52 = _t47 - dirY * _t13;
        float _t53 = -_t16 - _t47;
        float _t56 = _t24 * _t29 + _t48;
        float _t57 = _t48 - _t24 * _t29;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dir, up);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dir, up);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dir, up);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = _dirz * _t12;
        float _t14 = _dirx * _t12;
        float _t15 = _diry * _t12;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t33 = java.lang.Math.fma(_dirx, _t12, _t30);
        float _t38 = java.lang.Math.fma(_t22, _t28, -_t14);
        float _t45 = java.lang.Math.fma(_t13, _t29, -(_t14 * _t30));
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t50 = java.lang.Math.fma(_diry, _t12, _t46);
        float _t51 = java.lang.Math.fma(_diry, _t12, -_t46);
        float _t55 = java.lang.Math.fma(_t23, _t28, _t48);
        float _t56 = java.lang.Math.fma(-_t23, _t28, _t48);
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f))));
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = _dirz * _t12;
        float _t14 = _dirx * _t12;
        float _t15 = _diry * _t12;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t33 = _dirx * _t12 + _t30;
        float _t38 = _t22 * _t28 - _t14;
        float _t45 = _t13 * _t29 - _t14 * _t30;
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t50 = _diry * _t12 + _t46;
        float _t51 = _diry * _t12 - _t46;
        float _t55 = _t23 * _t28 + _t48;
        float _t56 = _t48 - _t23 * _t28;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dir, up);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dir, up);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dir, up);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = _dirx * _t13;
        float _t15 = _dirz * _t13;
        float _t16 = _diry * _t13;
        float _t17 = java.lang.Math.fma(_dirz, _t13, 1.0f);
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = java.lang.Math.fma(_dirx, _t13, _t30);
        float _t38 = java.lang.Math.fma(_t23, _t29, -_t14);
        float _t46 = java.lang.Math.fma(_t14, _t30, -_t15 * _t31);
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t52 = java.lang.Math.fma(-_diry, _t13, _t47);
        float _t53 = -_t16 - _t47;
        float _t56 = java.lang.Math.fma(_t24, _t29, _t48);
        float _t57 = java.lang.Math.fma(-_t24, _t29, _t48);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, long dir, long up) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = _dirx * _t13;
        float _t15 = _dirz * _t13;
        float _t16 = _diry * _t13;
        float _t17 = _dirz * _t13 + 1.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = _dirx * _t13 + _t30;
        float _t38 = _t23 * _t29 - _t14;
        float _t46 = _t14 * _t30 - _t15 * _t31;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t52 = _t47 - _diry * _t13;
        float _t53 = -_t16 - _t47;
        float _t56 = _t24 * _t29 + _t48;
        float _t57 = _t48 - _t24 * _t29;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = -dirZ;
        float _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t33 = java.lang.Math.fma(dirX, _t12, _t30);
        float _t38 = java.lang.Math.fma(_t22, _t28, -_t14);
        float _t45 = java.lang.Math.fma(_t13, _t29, -(_t14 * _t30));
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t50 = java.lang.Math.fma(dirY, _t12, _t46);
        float _t51 = java.lang.Math.fma(dirY, _t12, -_t46);
        float _t55 = java.lang.Math.fma(_t23, _t28, _t48);
        float _t56 = java.lang.Math.fma(-_t23, _t28, _t48);
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = -dirZ;
        float _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = dirZ * _t12;
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t21 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t12;
        float _t22 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t12;
        float _t23 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t33 = dirX * _t12 + _t30;
        float _t38 = _t22 * _t28 - _t14;
        float _t45 = _t13 * _t29 - _t14 * _t30;
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t50 = dirY * _t12 + _t46;
        float _t51 = dirY * _t12 - _t46;
        float _t55 = _t23 * _t28 + _t48;
        float _t56 = _t48 - _t23 * _t28;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0f) - _t14 * _t30);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = -dirZ;
        float _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = java.lang.Math.fma(dirZ, _t13, 1.0f);
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = java.lang.Math.fma(dirX, _t13, _t30);
        float _t38 = java.lang.Math.fma(_t23, _t29, -_t14);
        float _t46 = java.lang.Math.fma(_t14, _t30, -_t15 * _t31);
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t52 = java.lang.Math.fma(-dirY, _t13, _t47);
        float _t53 = -_t16 - _t47;
        float _t56 = java.lang.Math.fma(_t24, _t29, _t48);
        float _t57 = java.lang.Math.fma(-_t24, _t29, _t48);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = -dirZ;
        float _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = dirZ * _t13 + 1.0f;
        float _t22 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t13;
        float _t23 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t13;
        float _t24 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = dirX * _t13 + _t30;
        float _t38 = _t23 * _t29 - _t14;
        float _t46 = _t14 * _t30 - _t15 * _t31;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t52 = _t47 - dirY * _t13;
        float _t53 = -_t16 - _t47;
        float _t56 = _t24 * _t29 + _t48;
        float _t57 = _t48 - _t24 * _t29;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dir, up, epsilon);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, long dir, long up, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dir, up, epsilon);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dir, up, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = _dirz * _t12;
        float _t14 = _dirx * _t12;
        float _t15 = _diry * _t12;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = java.lang.Math.fma(-_t21, _t28, 1.0f);
        float _t33 = java.lang.Math.fma(_dirx, _t12, _t30);
        float _t38 = java.lang.Math.fma(_t22, _t28, -_t14);
        float _t45 = java.lang.Math.fma(_t13, _t29, -(_t14 * _t30));
        float _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        float _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        float _t50 = java.lang.Math.fma(_diry, _t12, _t46);
        float _t51 = java.lang.Math.fma(_diry, _t12, -_t46);
        float _t55 = java.lang.Math.fma(_t23, _t28, _t48);
        float _t56 = java.lang.Math.fma(-_t23, _t28, _t48);
        float _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0f))));
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0f))));
        float _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        float _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t12 = _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f;
        float _t13 = _dirz * _t12;
        float _t14 = _dirx * _t12;
        float _t15 = _diry * _t12;
        float _t21 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t12;
        float _t22 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t12;
        float _t23 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t12;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t22 * _t28;
        float _t31 = _t23 * _t28;
        float _t32 = 1.0f - _t21 * _t28;
        float _t33 = _dirx * _t12 + _t30;
        float _t38 = _t22 * _t28 - _t14;
        float _t45 = _t13 * _t29 - _t14 * _t30;
        float _t46 = _t14 * _t31 - _t15 * _t29;
        float _t48 = _t15 * _t30 - _t13 * _t31;
        float _t50 = _diry * _t12 + _t46;
        float _t51 = _diry * _t12 - _t46;
        float _t55 = _t23 * _t28 + _t48;
        float _t56 = _t48 - _t23 * _t28;
        float _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0f) - _t14 * _t30);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t59);
        float _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0f) - _t13 * _t29);
        float _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        float _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t51);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t38);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t56);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t55);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t33);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t55);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t38);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t33);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return FloatQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dir, up, epsilon);
        FloatQuatOpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 16L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 12L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 12L), 0L, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, long dir, long up, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dir, up, epsilon);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dir, up, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = _dirx * _t13;
        float _t15 = _dirz * _t13;
        float _t16 = _diry * _t13;
        float _t17 = java.lang.Math.fma(_dirz, _t13, 1.0f);
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        float _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = java.lang.Math.fma(_dirx, _t13, _t30);
        float _t38 = java.lang.Math.fma(_t23, _t29, -_t14);
        float _t46 = java.lang.Math.fma(_t14, _t30, -_t15 * _t31);
        float _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        float _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        float _t52 = java.lang.Math.fma(-_diry, _t13, _t47);
        float _t53 = -_t16 - _t47;
        float _t56 = java.lang.Math.fma(_t24, _t29, _t48);
        float _t57 = java.lang.Math.fma(-_t24, _t29, _t48);
        float _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        float _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0f))));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, long dir, long up, float epsilon) {
        float _dirx = UnsafeOpsHolder.U.getFloat(dir);
        float _diry = UnsafeOpsHolder.U.getFloat(dir + 4L);
        float _dirz = UnsafeOpsHolder.U.getFloat(dir + 8L);
        float _upx = UnsafeOpsHolder.U.getFloat(up);
        float _upy = UnsafeOpsHolder.U.getFloat(up + 4L);
        float _upz = UnsafeOpsHolder.U.getFloat(up + 8L);
        float _t0 = -_dirz;
        float _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t13 = _t9 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t9) : 0.0f;
        float _t14 = _dirx * _t13;
        float _t15 = _dirz * _t13;
        float _t16 = _diry * _t13;
        float _t17 = _dirz * _t13 + 1.0f;
        float _t22 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t13;
        float _t23 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t13;
        float _t24 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t13;
        float _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        float _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t27) : 0.0f;
        float _t30 = _t23 * _t29;
        float _t31 = _t22 * _t29;
        float _t32 = _t24 * _t29;
        float _t34 = _dirx * _t13 + _t30;
        float _t38 = _t23 * _t29 - _t14;
        float _t46 = _t14 * _t30 - _t15 * _t31;
        float _t47 = _t16 * _t31 - _t14 * _t32;
        float _t48 = _t15 * _t32 - _t16 * _t30;
        float _t52 = _t47 - _diry * _t13;
        float _t53 = -_t16 - _t47;
        float _t56 = _t24 * _t29 + _t48;
        float _t57 = _t48 - _t24 * _t29;
        float _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        float _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0f) - _t15 * _t31);
        float _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t60);
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0f - _t22 * _t29) - _t14 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t66);
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0f) {
            UnsafeOpsHolder.U.putFloat(dest, _sp0 * _t53);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _t34);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _sp0 * _t57);
            UnsafeOpsHolder.U.putFloat(dest + 12L, 0.5f * (float) java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                UnsafeOpsHolder.U.putFloat(dest, 0.5f * (float) java.lang.Math.sqrt(_t60));
                UnsafeOpsHolder.U.putFloat(dest + 4L, _sp3 * _t56);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _sp3 * _t38);
                UnsafeOpsHolder.U.putFloat(dest + 12L, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    UnsafeOpsHolder.U.putFloat(dest, _sp1 * _t56);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, 0.5f * (float) java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _t34);
                } else {
                    UnsafeOpsHolder.U.putFloat(dest, _sp2 * _t38);
                    UnsafeOpsHolder.U.putFloat(dest + 4L, _sp2 * _t52);
                    UnsafeOpsHolder.U.putFloat(dest + 8L, 0.5f * (float) java.lang.Math.sqrt(_t66));
                    UnsafeOpsHolder.U.putFloat(dest + 12L, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static long makeRotationTo_unsafe(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_unsafe_fma(dest, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return makeRotationTo_unsafe_mulAdd(dest, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
    }

    /** {@code makeRotationTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_fma(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        float _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        float _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_fma_s4c531fa7_1(dest, fromDirY, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_fma_s4c531fa7_1(long dest, float fromDirY, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > 6.0E-8f) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = fromDirX * _t5 - fromDirY * _t4;
        float _t15 = fromDirY * _t3 - fromDirZ * _t5;
        float _t16 = fromDirZ * _t4 - fromDirX * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_mulAdd_s23659066_1(dest, fromDirY, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : fromDirY * fromDirY + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd_s23659066_1(long dest, float fromDirY, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > 6.0E-8f) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    public static long makeRotationTo_unsafe(long dest, long fromDir, long toDir) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_unsafe_fma(dest, fromDir, toDir);
        return makeRotationTo_unsafe_mulAdd(dest, fromDir, toDir);
    }

    /** {@code makeRotationTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_fma(long dest, long fromDir, long toDir) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t3 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t4 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t5 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        float _t14 = java.lang.Math.fma(_fromDirx, _t5, -(_fromDiry * _t4));
        float _t15 = java.lang.Math.fma(_fromDiry, _t3, -(_fromDirz * _t5));
        float _t16 = java.lang.Math.fma(_fromDirz, _t4, -(_fromDirx * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_fma_s654afdc5_1(dest, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : java.lang.Math.fma(_fromDiry, _fromDiry, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_fma_s654afdc5_1(long dest, float _fromDiry, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > 6.0E-8f) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * _fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -_fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd(long dest, long fromDir, long toDir) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t3 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t4 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t5 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        float _t14 = _fromDirx * _t5 - _fromDiry * _t4;
        float _t15 = _fromDiry * _t3 - _fromDirz * _t5;
        float _t16 = _fromDirz * _t4 - _fromDirx * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_mulAdd_sbfdcd4f0_1(dest, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : _fromDiry * _fromDiry + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd_sbfdcd4f0_1(long dest, float _fromDiry, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > 6.0E-8f) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * _fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -_fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    public static long makeRotationTo_unsafe(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_unsafe_fma(dest, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return makeRotationTo_unsafe_mulAdd(dest, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
    }

    /** {@code makeRotationTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_fma(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        float _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        float _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_fma_s9663613d_1(dest, fromDirY, epsilon, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_fma_s9663613d_1(long dest, float fromDirY, float epsilon, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd(long dest, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = fromDirX * _t5 - fromDirY * _t4;
        float _t15 = fromDirY * _t3 - fromDirZ * _t5;
        float _t16 = fromDirZ * _t4 - fromDirX * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_mulAdd_s69ed13b2_1(dest, fromDirY, epsilon, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : fromDirY * fromDirY + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd_s69ed13b2_1(long dest, float fromDirY, float epsilon, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -fromDirY);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    public static long makeRotationTo_unsafe(long dest, long fromDir, long toDir, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_unsafe_fma(dest, fromDir, toDir, epsilon);
        return makeRotationTo_unsafe_mulAdd(dest, fromDir, toDir, epsilon);
    }

    /** {@code makeRotationTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_fma(long dest, long fromDir, long toDir, float epsilon) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t3 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t4 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t5 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        float _t14 = java.lang.Math.fma(_fromDirx, _t5, -(_fromDiry * _t4));
        float _t15 = java.lang.Math.fma(_fromDiry, _t3, -(_fromDirz * _t5));
        float _t16 = java.lang.Math.fma(_fromDirz, _t4, -(_fromDirx * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_fma_seb46d7cb_1(dest, epsilon, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(_fromDiry, _fromDiry, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_fma_seb46d7cb_1(long dest, float epsilon, float _fromDiry, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * _fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -_fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd(long dest, long fromDir, long toDir, float epsilon) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t3 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t4 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t5 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        float _t14 = _fromDirx * _t5 - _fromDiry * _t4;
        float _t15 = _fromDiry * _t3 - _fromDirz * _t5;
        float _t16 = _fromDirz * _t4 - _fromDirx * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        return makeRotationTo_unsafe_mulAdd_s6570cf44_1(dest, epsilon, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : _fromDiry * _fromDiry + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTo_unsafe_mulAdd_s6570cf44_1(long dest, float epsilon, float _fromDiry, float _t0, float _t1, float _t13, float _t14, float _t15, float _t16, float _t27, float _t29) {
        if (_t27 > epsilon) {
            UnsafeOpsHolder.U.putFloat(dest, _t29 * _t15);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t16);
            UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * _t14);
            UnsafeOpsHolder.U.putFloat(dest + 12L, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                UnsafeOpsHolder.U.putFloat(dest, _t29 * _fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            } else {
                UnsafeOpsHolder.U.putFloat(dest, 0.0f);
                UnsafeOpsHolder.U.putFloat(dest + 4L, _t29 * _t13);
                UnsafeOpsHolder.U.putFloat(dest + 8L, _t29 * -_fromDiry);
                UnsafeOpsHolder.U.putFloat(dest + 12L, 0.0f);
            }
        }
        return dest;
    }

    public static long makeRotationX_unsafe(long dest, float angle) {
        float _t0 = 0.5f * angle;
        UnsafeOpsHolder.U.putFloat(dest, Math.sinWithCos(_t0));
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t0));
        return dest;
    }

    public static long makeRotationXYZ_unsafe(long dest, float angleX, float angleY, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_unsafe_mulAdd(dest, angleX, angleY, angleZ);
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
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        return dest;
    }

    /** {@code makeRotationXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationXYZ_unsafe_mulAdd(long dest, float angleX, float angleY, float angleZ) {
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
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 + _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t10 * _t5 - _t9 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t5 + _t12 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t12 * _t5 - _t11 * _t8);
        return dest;
    }

    public static long makeRotationXZY_unsafe(long dest, float angleX, float angleZ, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_unsafe_mulAdd(dest, angleX, angleZ, angleY);
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t9, _t8, _t10 * _t5));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        return dest;
    }

    /** {@code makeRotationXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationXZY_unsafe_mulAdd(long dest, float angleX, float angleZ, float angleY) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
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
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 - _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t11 * _t8 - _t12 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t9 * _t8 + _t10 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t12 * _t8 + _t11 * _t5);
        return dest;
    }

    public static long makeRotationY_unsafe(long dest, float angle) {
        float _t0 = 0.5f * angle;
        UnsafeOpsHolder.U.putFloat(dest, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, Math.sinWithCos(_t0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t0));
        return dest;
    }

    public static long makeRotationYXZ_unsafe(long dest, float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_unsafe_mulAdd(dest, angleY, angleX, angleZ);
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
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        return dest;
    }

    /** {@code makeRotationYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationYXZ_unsafe_mulAdd(long dest, float angleY, float angleX, float angleZ) {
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
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 + _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t10 * _t5 - _t9 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t11 * _t8 - _t12 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t12 * _t8 + _t11 * _t5);
        return dest;
    }

    public static long makeRotationYZX_unsafe(long dest, float angleY, float angleZ, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_unsafe_mulAdd(dest, angleY, angleZ, angleX);
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.sinWithCos(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.cosWithSin(_t0);
        float _t7 = Math.cosWithSin(_t1);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t7;
        float _t12 = _t4 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        return dest;
    }

    /** {@code makeRotationYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationYZX_unsafe_mulAdd(long dest, float angleY, float angleZ, float angleX) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.sinWithCos(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.cosWithSin(_t0);
        float _t7 = Math.cosWithSin(_t1);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t7;
        float _t12 = _t4 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 + _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t11 * _t5 + _t12 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t5 - _t11 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t5 - _t9 * _t8);
        return dest;
    }

    public static long makeRotationZ_unsafe(long dest, float angle) {
        float _t0 = 0.5f * angle;
        UnsafeOpsHolder.U.putFloat(dest, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, Math.sinWithCos(_t0));
        UnsafeOpsHolder.U.putFloat(dest + 12L, Math.cosWithSin(_t0));
        return dest;
    }

    public static long makeRotationZXY_unsafe(long dest, float angleZ, float angleX, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_unsafe_mulAdd(dest, angleZ, angleX, angleY);
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, _t10 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t9, _t8, _t10 * _t5));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        return dest;
    }

    /** {@code makeRotationZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationZXY_unsafe_mulAdd(long dest, float angleZ, float angleX, float angleY) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 - _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t11 * _t5 + _t12 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t9 * _t8 + _t10 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t12 * _t5 - _t11 * _t8);
        return dest;
    }

    public static long makeRotationZYX_unsafe(long dest, float angleZ, float angleY, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_unsafe_mulAdd(dest, angleZ, angleY, angleX);
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.sinWithCos(_t2);
        float _t6 = Math.sinWithCos(_t0);
        float _t7 = Math.sinWithCos(_t1);
        float _t8 = Math.cosWithSin(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t6 * _t4;
        float _t12 = _t7 * _t3;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t11, _t8, _t12 * _t5));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t12, _t8, -(_t11 * _t5)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        return dest;
    }

    /** {@code makeRotationZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationZYX_unsafe_mulAdd(long dest, float angleZ, float angleY, float angleX) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.sinWithCos(_t2);
        float _t6 = Math.sinWithCos(_t0);
        float _t7 = Math.sinWithCos(_t1);
        float _t8 = Math.cosWithSin(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t6 * _t4;
        float _t12 = _t7 * _t3;
        UnsafeOpsHolder.U.putFloat(dest, _t9 * _t5 - _t10 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t11 * _t8 + _t12 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t12 * _t8 - _t11 * _t5);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t10 * _t5 + _t9 * _t8);
        return dest;
    }

    public static long preRotateX_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, -(_selfz * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t2, _selfz * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t2)));
        return dest;
    }

    /** {@code preRotateX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateX_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 - _selfz * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t2 + _selfz * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfx * _t2);
        return dest;
    }

    public static long preRotateY_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, _selfz * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, -(_selfx * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfy * _t2)));
        return dest;
    }

    /** {@code preRotateY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateY_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + _selfz * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 - _selfx * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfy * _t2);
        return dest;
    }

    public static long preRotateZ_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateZ_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, -(_selfy * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t2, _selfy * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfz * _t2)));
        return dest;
    }

    /** {@code preRotateZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateZ_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 - _selfy * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t2 + _selfy * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfz * _t2);
        return dest;
    }

    public static long rotateAxis_unsafe(long dest, long src, float angle, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_unsafe_mulAdd(dest, src, angle, axisX, axisY, axisZ);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(axisX, _selfw, java.lang.Math.fma(axisZ, _selfy, -(axisY * _selfz))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(axisY, _selfw, java.lang.Math.fma(axisX, _selfz, -(axisZ * _selfx))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(axisZ, _selfw, java.lang.Math.fma(axisY, _selfx, -(axisX * _selfy))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy)) * _t2));
        return dest;
    }

    /** {@code rotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_mulAdd(long dest, long src, float angle, float axisX, float axisY, float axisZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + (axisX * _selfw + (axisZ * _selfy - axisY * _selfz)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 + (axisY * _selfw + (axisX * _selfz - axisZ * _selfx)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 + (axisZ * _selfw + (axisY * _selfx - axisX * _selfy)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - (axisZ * _selfz + (axisX * _selfx + axisY * _selfy)) * _t2);
        return dest;
    }

    public static long rotateAxis_unsafe(long dest, long src, long axis, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_unsafe_mulAdd(dest, src, axis, angle);
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(_axisx, _selfw, java.lang.Math.fma(_axisz, _selfy, -(_axisy * _selfz))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(_axisy, _selfw, java.lang.Math.fma(_axisx, _selfz, -(_axisz * _selfx))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_axisz, _selfw, java.lang.Math.fma(_axisy, _selfx, -(_axisx * _selfy))) * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy)) * _t2));
        return dest;
    }

    /** {@code rotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_mulAdd(long dest, long src, long axis, float angle) {
        float _axisx = UnsafeOpsHolder.U.getFloat(axis);
        float _axisy = UnsafeOpsHolder.U.getFloat(axis + 4L);
        float _axisz = UnsafeOpsHolder.U.getFloat(axis + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + (_axisx * _selfw + (_axisz * _selfy - _axisy * _selfz)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 + (_axisy * _selfw + (_axisx * _selfz - _axisz * _selfx)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 + (_axisz * _selfw + (_axisy * _selfx - _axisx * _selfy)) * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - (_axisz * _selfz + (_axisx * _selfx + _axisy * _selfy)) * _t2);
        return dest;
    }

    public static long rotateTo_unsafe(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_unsafe_fma(dest, src, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return rotateTo_unsafe_mulAdd(dest, src, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
    }

    /** {@code rotateTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_fma(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_unsafe_fma_sbc9d98aa_1(dest, fromDirY, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_fma_sbc9d98aa_1(long dest, float fromDirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_mulAdd(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = fromDirX * _t6 - fromDirY * _t5;
        float _t18 = fromDirY * _t4 - fromDirZ * _t6;
        float _t19 = fromDirZ * _t5 - fromDirX * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_unsafe_mulAdd_sb5b2c505_1(dest, fromDirY, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_mulAdd_sb5b2c505_1(long dest, float fromDirY, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static long rotateTo_unsafe(long dest, long src, long fromDir, long toDir) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_unsafe_fma(dest, src, fromDir, toDir);
        return rotateTo_unsafe_mulAdd(dest, src, fromDir, toDir);
    }

    /** {@code rotateTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_fma(long dest, long src, long fromDir, long toDir) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t4 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t5 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t6 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t17 = java.lang.Math.fma(_fromDirx, _t6, -(_fromDiry * _t5));
        float _t18 = java.lang.Math.fma(_fromDiry, _t4, -(_fromDirz * _t6));
        float _t19 = java.lang.Math.fma(_fromDirz, _t5, -(_fromDirx * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_unsafe_fma_sca439734_1(dest, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_fma_sca439734_1(long dest, float _fromDiry, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_mulAdd(long dest, long src, long fromDir, long toDir) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t4 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t5 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t6 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t17 = _fromDirx * _t6 - _fromDiry * _t5;
        float _t18 = _fromDiry * _t4 - _fromDirz * _t6;
        float _t19 = _fromDirz * _t5 - _fromDirx * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_unsafe_mulAdd_s9184fbb3_1(dest, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_mulAdd_s9184fbb3_1(long dest, float _fromDiry, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static long rotateTo_unsafe(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_unsafe_fma(dest, src, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return rotateTo_unsafe_mulAdd(dest, src, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
    }

    /** {@code rotateTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_fma(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_unsafe_fma_s66a47ce6_1(dest, fromDirY, epsilon, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_fma_s66a47ce6_1(long dest, float fromDirY, float epsilon, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_mulAdd(long dest, long src, float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = fromDirX * _t6 - fromDirY * _t5;
        float _t18 = fromDirY * _t4 - fromDirZ * _t6;
        float _t19 = fromDirZ * _t5 - fromDirX * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_unsafe_mulAdd_se6fda78b_1(dest, fromDirY, epsilon, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_mulAdd_se6fda78b_1(long dest, float fromDirY, float epsilon, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static long rotateTo_unsafe(long dest, long src, long fromDir, long toDir, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_unsafe_fma(dest, src, fromDir, toDir, epsilon);
        return rotateTo_unsafe_mulAdd(dest, src, fromDir, toDir, epsilon);
    }

    /** {@code rotateTo_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_fma(long dest, long src, long fromDir, long toDir, float epsilon) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t4 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t5 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t6 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t17 = java.lang.Math.fma(_fromDirx, _t6, -(_fromDiry * _t5));
        float _t18 = java.lang.Math.fma(_fromDiry, _t4, -(_fromDirz * _t6));
        float _t19 = java.lang.Math.fma(_fromDirz, _t5, -(_fromDirx * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_unsafe_fma_sfc8d6af8_1(dest, epsilon, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_fma_sfc8d6af8_1(long dest, float epsilon, float _fromDiry, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTo_unsafe_mulAdd(long dest, long src, long fromDir, long toDir, float epsilon) {
        float _fromDirx = UnsafeOpsHolder.U.getFloat(fromDir);
        float _fromDiry = UnsafeOpsHolder.U.getFloat(fromDir + 4L);
        float _fromDirz = UnsafeOpsHolder.U.getFloat(fromDir + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = java.lang.Math.abs(_fromDirx);
        float _t1 = java.lang.Math.abs(_fromDirz);
        float _t4 = _fromDirz + UnsafeOpsHolder.U.getFloat(toDir + 8L);
        float _t5 = _fromDirx + UnsafeOpsHolder.U.getFloat(toDir);
        float _t6 = _fromDiry + UnsafeOpsHolder.U.getFloat(toDir + 4L);
        float _t17 = _fromDirx * _t6 - _fromDiry * _t5;
        float _t18 = _fromDiry * _t4 - _fromDirz * _t6;
        float _t19 = _fromDirz * _t5 - _fromDirx * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_unsafe_mulAdd_s8cd5ff99_1(dest, epsilon, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTo_unsafe_mulAdd_s8cd5ff99_1(long dest, float epsilon, float _fromDiry, float _selfx, float _selfy, float _selfz, float _selfw, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static long rotateX_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, _selfz * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, -(_selfy * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t2)));
        return dest;
    }

    /** {@code rotateX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateX_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 + _selfz * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 - _selfy * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfx * _t2);
        return dest;
    }

    public static long rotateXYZ_unsafe(long dest, long src, float angleX, float angleY, float angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_unsafe_fma(dest, src, angleX, angleY, angleZ);
        return rotateXYZ_unsafe_mulAdd(dest, src, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXYZ_unsafe_fma(long dest, long src, float angleX, float angleY, float angleZ) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfy, _t3, _selfz * _t4);
        float _t16 = java.lang.Math.fma(_selfx, _t3, _selfw * _t4);
        float _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfx * _t4));
        float _t18 = java.lang.Math.fma(_selfz, _t3, -(_selfy * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t25, _t8, _t27 * -_t7));
        return rotateXYZ_unsafe_fma_s2d5fcdf3_1(dest, _t7, _t8, java.lang.Math.fma(_t16, _t6, _t18 * _t5), java.lang.Math.fma(_t17, _t5, _t15 * -_t6));
    }

    /** Piece 2 of {@code rotateXYZ_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateXYZ_unsafe_fma_s2d5fcdf3_1(long dest, float _t7, float _t8, float _t26, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
        return dest;
    }

    /** {@code rotateXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXYZ_unsafe_mulAdd(long dest, long src, float angleX, float angleY, float angleZ) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfy * _t3 + _selfz * _t4;
        float _t16 = _selfx * _t3 + _selfw * _t4;
        float _t17 = _selfw * _t3 - _selfx * _t4;
        float _t18 = _selfz * _t3 - _selfy * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, _t25 * _t7 + _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t25 * _t8 - _t27 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t26 * _t8 + _t28 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t28 * _t8 - _t26 * _t7);
        return dest;
    }

    public static long rotateXZY_unsafe(long dest, long src, float angleX, float angleZ, float angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_unsafe_fma(dest, src, angleX, angleZ, angleY);
        return rotateXZY_unsafe_mulAdd(dest, src, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXZY_unsafe_fma(long dest, long src, float angleX, float angleZ, float angleY) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfx, _t3, _selfw * _t4);
        float _t16 = java.lang.Math.fma(_selfy, _t3, _selfz * _t4);
        float _t17 = java.lang.Math.fma(_selfz, _t3, -(_selfy * _t4));
        float _t18 = java.lang.Math.fma(_selfw, _t3, -(_selfx * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t5, _t15 * -_t6);
        float _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        float _t28 = java.lang.Math.fma(_t18, _t5, _t17 * -_t6);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        return rotateXZY_unsafe_fma_s801838e9_1(dest, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code rotateXZY_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateXZY_unsafe_fma_s801838e9_1(long dest, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXZY_unsafe_mulAdd(long dest, long src, float angleX, float angleZ, float angleY) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfx * _t3 + _selfw * _t4;
        float _t16 = _selfy * _t3 + _selfz * _t4;
        float _t17 = _selfz * _t3 - _selfy * _t4;
        float _t18 = _selfw * _t3 - _selfx * _t4;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t26 = _t16 * _t5 - _t15 * _t6;
        float _t27 = _t17 * _t5 + _t18 * _t6;
        float _t28 = _t18 * _t5 - _t17 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, _t25 * _t7 - _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t26 * _t7 + _t28 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t25 * _t8 + _t27 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static long rotateY_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t2, _selfz * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfy * _t2)));
        return dest;
    }

    /** {@code rotateY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateY_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 - _selfz * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t2 + _selfz * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfy * _t2);
        return dest;
    }

    public static long rotateYXZ_unsafe(long dest, long src, float angleY, float angleX, float angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_unsafe_fma(dest, src, angleY, angleX, angleZ);
        return rotateYXZ_unsafe_mulAdd(dest, src, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYXZ_unsafe_fma(long dest, long src, float angleY, float angleX, float angleZ) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfx, _t3, _selfz * _t4);
        float _t16 = java.lang.Math.fma(_selfy, _t4, _selfw * _t3);
        float _t17 = java.lang.Math.fma(_selfx, _t4, -(_selfz * _t3));
        float _t18 = java.lang.Math.fma(_selfw, _t4, -(_selfy * _t3));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t25, _t8, _t27 * -_t7));
        return rotateYXZ_unsafe_fma_s75cbabd_1(dest, _t7, _t8, java.lang.Math.fma(_t15, _t6, _t16 * -_t5), java.lang.Math.fma(_t18, _t6, _t17 * -_t5));
    }

    /** Piece 2 of {@code rotateYXZ_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateYXZ_unsafe_fma_s75cbabd_1(long dest, float _t7, float _t8, float _t26, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
        return dest;
    }

    /** {@code rotateYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYXZ_unsafe_mulAdd(long dest, long src, float angleY, float angleX, float angleZ) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfx * _t3 + _selfz * _t4;
        float _t16 = _selfy * _t4 + _selfw * _t3;
        float _t17 = _selfx * _t4 - _selfz * _t3;
        float _t18 = _selfw * _t4 - _selfy * _t3;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t26 = _t15 * _t6 - _t16 * _t5;
        float _t27 = _t17 * _t6 + _t18 * _t5;
        float _t28 = _t18 * _t6 - _t17 * _t5;
        UnsafeOpsHolder.U.putFloat(dest, _t25 * _t7 + _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t25 * _t8 - _t27 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t26 * _t8 + _t28 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t28 * _t8 - _t26 * _t7);
        return dest;
    }

    public static long rotateYZX_unsafe(long dest, long src, float angleY, float angleZ, float angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_unsafe_fma(dest, src, angleY, angleZ, angleX);
        return rotateYZX_unsafe_mulAdd(dest, src, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYZX_unsafe_fma(long dest, long src, float angleY, float angleZ, float angleX) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfy, _t3, _selfw * _t4);
        float _t16 = java.lang.Math.fma(_selfx, _t4, _selfz * _t3);
        float _t17 = java.lang.Math.fma(_selfx, _t3, -(_selfz * _t4));
        float _t18 = java.lang.Math.fma(_selfw, _t3, -(_selfy * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        float _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        return rotateYZX_unsafe_fma_s8e7e47b5_1(dest, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code rotateYZX_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateYZX_unsafe_fma_s8e7e47b5_1(long dest, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t26, _t7, _t28 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t27, _t7, _t25 * -_t8));
        return dest;
    }

    /** {@code rotateYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYZX_unsafe_mulAdd(long dest, long src, float angleY, float angleZ, float angleX) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfy * _t3 + _selfw * _t4;
        float _t16 = _selfx * _t4 + _selfz * _t3;
        float _t17 = _selfx * _t3 - _selfz * _t4;
        float _t18 = _selfw * _t3 - _selfy * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t18 * _t6 - _t16 * _t5;
        float _t28 = _t15 * _t6 - _t17 * _t5;
        UnsafeOpsHolder.U.putFloat(dest, _t25 * _t7 + _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t26 * _t8 + _t28 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t26 * _t7 - _t28 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t27 * _t7 - _t25 * _t8);
        return dest;
    }

    public static long rotateZ_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateZ_unsafe_mulAdd(dest, src, angle);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfx, _t1, _selfy * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfy, _t1, -(_selfx * _t2)));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfz, _t1, _selfw * _t2));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_selfw, _t1, -(_selfz * _t2)));
        return dest;
    }

    /** {@code rotateZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZ_unsafe_mulAdd(long dest, long src, float angle) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        UnsafeOpsHolder.U.putFloat(dest, _selfx * _t1 + _selfy * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfy * _t1 - _selfx * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfz * _t1 + _selfw * _t2);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _selfw * _t1 - _selfz * _t2);
        return dest;
    }

    public static long rotateZXY_unsafe(long dest, long src, float angleZ, float angleX, float angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_unsafe_fma(dest, src, angleZ, angleX, angleY);
        return rotateZXY_unsafe_mulAdd(dest, src, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZXY_unsafe_fma(long dest, long src, float angleZ, float angleX, float angleY) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfx, _t3, _selfy * _t4);
        float _t16 = java.lang.Math.fma(_selfz, _t3, _selfw * _t4);
        float _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfz * _t4));
        float _t18 = java.lang.Math.fma(_selfy, _t3, -(_selfx * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        return rotateZXY_unsafe_fma_s7d047c05_1(dest, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code rotateZXY_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateZXY_unsafe_fma_s7d047c05_1(long dest, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZXY_unsafe_mulAdd(long dest, long src, float angleZ, float angleX, float angleY) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfx * _t3 + _selfy * _t4;
        float _t16 = _selfz * _t3 + _selfw * _t4;
        float _t17 = _selfw * _t3 - _selfz * _t4;
        float _t18 = _selfy * _t3 - _selfx * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, _t25 * _t7 - _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t26 * _t7 + _t28 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t25 * _t8 + _t27 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static long rotateZYX_unsafe(long dest, long src, float angleZ, float angleY, float angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_unsafe_fma(dest, src, angleZ, angleY, angleX);
        return rotateZYX_unsafe_mulAdd(dest, src, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZYX_unsafe_fma(long dest, long src, float angleZ, float angleY, float angleX) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = java.lang.Math.fma(_selfx, _t3, _selfy * _t4);
        float _t16 = java.lang.Math.fma(_selfz, _t3, _selfw * _t4);
        float _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfz * _t4));
        float _t18 = java.lang.Math.fma(_selfy, _t3, -(_selfx * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        float _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        float _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        return rotateZYX_unsafe_fma_s663d2e7_1(dest, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code rotateZYX_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateZYX_unsafe_fma_s663d2e7_1(long dest, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZYX_unsafe_mulAdd(long dest, long src, float angleZ, float angleY, float angleX) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t15 = _selfx * _t3 + _selfy * _t4;
        float _t16 = _selfz * _t3 + _selfw * _t4;
        float _t17 = _selfw * _t3 - _selfz * _t4;
        float _t18 = _selfy * _t3 - _selfx * _t4;
        float _t25 = _t15 * _t6 + _t16 * _t5;
        float _t26 = _t15 * _t5 - _t16 * _t6;
        float _t27 = _t18 * _t5 + _t17 * _t6;
        float _t28 = _t17 * _t5 - _t18 * _t6;
        UnsafeOpsHolder.U.putFloat(dest, _t26 * _t7 + _t28 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t25 * _t8 + _t27 * _t7);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t25 * _t7 - _t27 * _t8);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static long transform_unsafe(long dest, long src, float vX, float vY, float vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transform_unsafe_mulAdd(dest, src, vX, vY, vZ);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * java.lang.Math.fma(_selfx, vY, -(_selfy * vX));
        float _t10 = 2.0f * java.lang.Math.fma(_selfz, vX, -(_selfx * vZ));
        float _t11 = 2.0f * java.lang.Math.fma(_selfy, vZ, -(_selfz * vY));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(-_selfz, _t10, java.lang.Math.fma(_selfw, _t11, vX))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, vY))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfy, _t11, java.lang.Math.fma(_selfw, _t9, vZ))));
        return dest;
    }

    /** {@code transform_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long transform_unsafe_mulAdd(long dest, long src, float vX, float vY, float vZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * (_selfx * vY - _selfy * vX);
        float _t10 = 2.0f * (_selfz * vX - _selfx * vZ);
        float _t11 = 2.0f * (_selfy * vZ - _selfz * vY);
        UnsafeOpsHolder.U.putFloat(dest, _selfy * _t9 + (_selfw * _t11 + vX - _selfz * _t10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfz * _t11 + (_selfw * _t10 + vY - _selfx * _t9));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t10 + (_selfw * _t9 + vZ - _selfy * _t11));
        return dest;
    }

    public static long transform_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transform_unsafe_mulAdd(dest, src, v);
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * java.lang.Math.fma(_selfx, _vy, -(_selfy * _vx));
        float _t10 = 2.0f * java.lang.Math.fma(_selfz, _vx, -(_selfx * _vz));
        float _t11 = 2.0f * java.lang.Math.fma(_selfy, _vz, -(_selfz * _vy));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(-_selfz, _t10, java.lang.Math.fma(_selfw, _t11, _vx))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, _vy))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfy, _t11, java.lang.Math.fma(_selfw, _t9, _vz))));
        return dest;
    }

    /** {@code transform_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long transform_unsafe_mulAdd(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * (_selfx * _vy - _selfy * _vx);
        float _t10 = 2.0f * (_selfz * _vx - _selfx * _vz);
        float _t11 = 2.0f * (_selfy * _vz - _selfz * _vy);
        UnsafeOpsHolder.U.putFloat(dest, _selfy * _t9 + (_selfw * _t11 + _vx - _selfz * _t10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfz * _t11 + (_selfw * _t10 + _vy - _selfx * _t9));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfx * _t10 + (_selfw * _t9 + _vz - _selfy * _t11));
        return dest;
    }

    public static long transformInverse_unsafe(long dest, long src, float vX, float vY, float vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformInverse_unsafe_mulAdd(dest, src, vX, vY, vZ);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * java.lang.Math.fma(_selfx, vZ, -(_selfz * vX));
        float _t10 = 2.0f * java.lang.Math.fma(_selfy, vX, -(_selfx * vY));
        float _t11 = 2.0f * java.lang.Math.fma(_selfz, vY, -(_selfy * vZ));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfw, _t11, vX))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfz, _t11, java.lang.Math.fma(_selfw, _t9, vY))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, vZ))));
        return dest;
    }

    /** {@code transformInverse_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long transformInverse_unsafe_mulAdd(long dest, long src, float vX, float vY, float vZ) {
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * (_selfx * vZ - _selfz * vX);
        float _t10 = 2.0f * (_selfy * vX - _selfx * vY);
        float _t11 = 2.0f * (_selfz * vY - _selfy * vZ);
        UnsafeOpsHolder.U.putFloat(dest, _selfz * _t9 + (_selfw * _t11 + vX - _selfy * _t10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t10 + (_selfw * _t9 + vY - _selfz * _t11));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t11 + (_selfw * _t10 + vZ - _selfx * _t9));
        return dest;
    }

    public static long transformInverse_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformInverse_unsafe_mulAdd(dest, src, v);
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * java.lang.Math.fma(_selfx, _vz, -(_selfz * _vx));
        float _t10 = 2.0f * java.lang.Math.fma(_selfy, _vx, -(_selfx * _vy));
        float _t11 = 2.0f * java.lang.Math.fma(_selfz, _vy, -(_selfy * _vz));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfw, _t11, _vx))));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfz, _t11, java.lang.Math.fma(_selfw, _t9, _vy))));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_selfy, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, _vz))));
        return dest;
    }

    /** {@code transformInverse_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long transformInverse_unsafe_mulAdd(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _selfx = UnsafeOpsHolder.U.getFloat(src);
        float _selfy = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _selfz = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _selfw = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t9 = 2.0f * (_selfx * _vz - _selfz * _vx);
        float _t10 = 2.0f * (_selfy * _vx - _selfx * _vy);
        float _t11 = 2.0f * (_selfz * _vy - _selfy * _vz);
        UnsafeOpsHolder.U.putFloat(dest, _selfz * _t9 + (_selfw * _t11 + _vx - _selfy * _t10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _selfx * _t10 + (_selfw * _t9 + _vy - _selfz * _t11));
        UnsafeOpsHolder.U.putFloat(dest + 8L, _selfy * _t11 + (_selfw * _t10 + _vz - _selfx * _t9));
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
