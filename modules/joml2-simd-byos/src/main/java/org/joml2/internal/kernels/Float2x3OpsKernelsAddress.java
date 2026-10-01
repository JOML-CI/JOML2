// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float2x3Ops} whose leading storage
 * parameter is a raw {@code long} native address (the shared Unsafe kernels). Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float2x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float2x3OpsKernelsAddress {
    private Float2x3OpsKernelsAddress() {}

    public static long getColumn_unsafe(long dest, long src, int col) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _idxSw0;
        float _idxSw1;
        switch (col) {
            case 0: _idxSw0 = _self00; _idxSw1 = _self10; break;
            case 1: _idxSw0 = _self01; _idxSw1 = _self11; break;
            case 2: _idxSw0 = _self02; _idxSw1 = _self12; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        UnsafeOpsHolder.U.putFloat(dest, _idxSw0);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _idxSw1);
        return dest;
    }

    public static float getRotationAngle_unsafe(long src) {
        return Math.atan2(UnsafeOpsHolder.U.getFloat(src + 4L), UnsafeOpsHolder.U.getFloat(src));
    }

    public static long getRow_unsafe(long dest, long src, int row) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _idxSw0;
        float _idxSw1;
        float _idxSw2;
        switch (row) {
            case 0: _idxSw0 = _self00; _idxSw1 = _self01; _idxSw2 = _self02; break;
            case 1: _idxSw0 = _self10; _idxSw1 = _self11; _idxSw2 = _self12; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        UnsafeOpsHolder.U.putFloat(dest, _idxSw0);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _idxSw1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _idxSw2);
        return dest;
    }

    public static long getTranslation_unsafe(long dest, long src) {
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self12);
        return dest;
    }

    public static float determinant_unsafe(long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _t1 = -(_self01 * _self10);
            return java.lang.Math.fma(UnsafeOpsHolder.U.getFloat(src), UnsafeOpsHolder.U.getFloat(src + 12L), _t1) - java.lang.Math.fma(_self01, _self10, _t1);
        } else {
            return UnsafeOpsHolder.U.getFloat(src) * UnsafeOpsHolder.U.getFloat(src + 12L) - UnsafeOpsHolder.U.getFloat(src + 8L) * UnsafeOpsHolder.U.getFloat(src + 4L);
        }
    }

    public static float frobeniusNorm_unsafe(long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(_self12, _self12, java.lang.Math.fma(_self11, _self11, java.lang.Math.fma(_self10, _self10, java.lang.Math.fma(_self02, _self02, java.lang.Math.fma(_self00, _self00, _self01 * _self01))))));
        } else {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            return (float) java.lang.Math.sqrt(_self12 * _self12 + (_self11 * _self11 + (_self10 * _self10 + (_self02 * _self02 + (_self00 * _self00 + _self01 * _self01)))));
        }
    }

    public static long invert_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invert_unsafe_mulAdd(dest, src);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t3 = -(_self01 * _self10);
        float _t4 = -(_self01 * _self12);
        float _t5 = -(_self02 * _self10);
        float _t9 = java.lang.Math.fma(_self00, _self11, _t3) - java.lang.Math.fma(_self01, _self10, _t3);
        if (!(java.lang.Math.abs(_t9) > 1.1754944E-38f && java.lang.Math.abs(_t9) < 8.507059E37f)) return Float2x3OpsKernelsAddress.invert_degenerate(dest, src);
        float _t9_inv = 1.0f / _t9;
        UnsafeOpsHolder.U.putFloat(dest, _self11 * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * -_t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * -_t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self00 * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 16L, (java.lang.Math.fma(_self01, _self12, _t4) - java.lang.Math.fma(_self02, _self11, _t4)) * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 20L, (java.lang.Math.fma(_self02, _self10, _t5) - java.lang.Math.fma(_self00, _self12, _t5)) * _t9_inv);
        return dest;
    }

    /** {@code invert_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invert_unsafe_mulAdd(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t9 = _self00 * _self11 - _self01 * _self10;
        if (!(java.lang.Math.abs(_t9) > 1.1754944E-38f && java.lang.Math.abs(_t9) < 8.507059E37f)) return Float2x3OpsKernelsAddress.invert_degenerate(dest, src);
        float _t9_inv = 1.0f / _t9;
        UnsafeOpsHolder.U.putFloat(dest, _self11 * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * -_t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * -_t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self00 * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 16L, (_self01 * _self12 - _self02 * _self11) * _t9_inv);
        UnsafeOpsHolder.U.putFloat(dest + 20L, (_self02 * _self10 - _self00 * _self12) * _t9_inv);
        return dest;
    }

    public static long invert_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float2x3OpsKernelsAddress.invert_degenerate_unsafe(dest, src);
        Float2x3OpsKernelsSegment.invert_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 24L), 0L);
        return dest;
    }

    public static long invert_degenerate_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invert_degenerate_unsafe_fma(dest, src);
        return invert_degenerate_unsafe_mulAdd(dest, src);
    }

    /** {@code invert_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invert_degenerate_unsafe_fma(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = unitScale(_self10, _self11, _self10);
        float _t1 = unitScale(_self00, _self01, _self00);
        float _t8 = _self11 * _t0;
        float _t9 = _self00 * _t1;
        float _t10 = _self01 * _t1;
        float _t11 = _self10 * _t0;
        float _t12 = _self02 * _t1;
        float _t13 = _self12 * _t0;
        float _t18_inv = 1.0f / (float) ((double) _t9 * _t8 - (double) _t10 * _t11 + 0.0);
        float _sp1 = _t0 * _t18_inv;
        float _sp0 = _t1 * _t18_inv;
        UnsafeOpsHolder.U.putFloat(dest, _t8 * _sp0);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t11 * _sp0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t10 * _sp1));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t9 * _sp1);
        return invert_degenerate_unsafe_fma_sb8d74ee8_1(dest, _t8, _t9, _t10, _t11, _t12, _t13, -(_t10 * _t13), -(_t12 * _t11), _t18_inv);
    }

    /** Piece 2 of {@code invert_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invert_degenerate_unsafe_fma_sb8d74ee8_1(long dest, float _t8, float _t9, float _t10, float _t11, float _t12, float _t13, float _t16, float _t17, float _t18_inv) {
        UnsafeOpsHolder.U.putFloat(dest + 16L, (java.lang.Math.fma(_t10, _t13, _t16) - java.lang.Math.fma(_t12, _t8, _t16)) * _t18_inv);
        UnsafeOpsHolder.U.putFloat(dest + 20L, (java.lang.Math.fma(_t12, _t11, _t17) - java.lang.Math.fma(_t9, _t13, _t17)) * _t18_inv);
        return dest;
    }

    /** {@code invert_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invert_degenerate_unsafe_mulAdd(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = unitScale(_self10, _self11, _self10);
        float _t1 = unitScale(_self00, _self01, _self00);
        float _t8 = _self11 * _t0;
        float _t9 = _self00 * _t1;
        float _t10 = _self01 * _t1;
        float _t11 = _self10 * _t0;
        float _t12 = _self02 * _t1;
        float _t13 = _self12 * _t0;
        float _t18_inv = 1.0f / (float) ((double) _t9 * _t8 - (double) _t10 * _t11 + 0.0);
        float _sp1 = _t0 * _t18_inv;
        float _sp0 = _t1 * _t18_inv;
        UnsafeOpsHolder.U.putFloat(dest, _t8 * _sp0);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -(_t11 * _sp0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, -(_t10 * _sp1));
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t9 * _sp1);
        UnsafeOpsHolder.U.putFloat(dest + 16L, (_t10 * _t13 - _t12 * _t8) * _t18_inv);
        UnsafeOpsHolder.U.putFloat(dest + 20L, (_t12 * _t11 - _t9 * _t13) * _t18_inv);
        return dest;
    }

    public static long invertProduct_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_unsafe_fma(dest, src, other);
        return invertProduct_unsafe_mulAdd(dest, src, other);
    }

    /** {@code invertProduct_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_fma(long dest, long src, long other) {
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _t0 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _t2 = UnsafeOpsHolder.U.getFloat(src);
        float _t3 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t11 = -(_t3 * _t1);
        float _t21 = java.lang.Math.fma(_t2, _t0, _t11) - java.lang.Math.fma(_t3, _t1, _t11);
        if (!(java.lang.Math.abs(_t21) > 1.0842022E-19f && java.lang.Math.abs(_t21) < 9.223372E18f)) return Float2x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        return invertProduct_unsafe_fma_saeb649aa_1(dest, src, other, _other00, _other10, _other01, _other11, _t0, _t1, _t2, _t3, -(_other01 * _other10), _t21, -java.lang.Math.fma(_other12, _t21, java.lang.Math.fma(_self12, _t2, -(_self02 * _t1))), -java.lang.Math.fma(_other02, _t21, java.lang.Math.fma(_self02, _t0, -(_self12 * _t3))));
    }

    /** Piece 2 of {@code invertProduct_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_fma_saeb649aa_1(long dest, long src, long other, float _other00, float _other10, float _other01, float _other11, float _t0, float _t1, float _t2, float _t3, float _t5, float _t21, float _t26, float _t27) {
        float _ct0 = java.lang.Math.fma(_other00, _other11, _t5) - java.lang.Math.fma(_other01, _other10, _t5);
        if (!(java.lang.Math.abs(_ct0) > 1.0842022E-19f && java.lang.Math.abs(_ct0) < 9.223372E18f)) return Float2x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        float _t30 = 1.0f / (_ct0 * _t21);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_other11, _t0, _other01 * _t1) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -(java.lang.Math.fma(_other10, _t0, _other00 * _t1) * _t30));
        UnsafeOpsHolder.U.putFloat(dest + 8L, -(java.lang.Math.fma(_other11, _t3, _other01 * _t2) * _t30));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_other10, _t3, _other00 * _t2) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(-_other01, _t26, _other11 * _t27) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_other00, _t26, -(_other10 * _t27)) * _t30);
        return dest;
    }

    /** {@code invertProduct_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_mulAdd(long dest, long src, long other) {
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _t0 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t1 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _t2 = UnsafeOpsHolder.U.getFloat(src);
        float _t3 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _t21 = _t2 * _t0 - _t3 * _t1;
        if (!(java.lang.Math.abs(_t21) > 1.0842022E-19f && java.lang.Math.abs(_t21) < 9.223372E18f)) return Float2x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        float _ct0 = _other00 * _other11 - _other01 * _other10;
        if (!(java.lang.Math.abs(_ct0) > 1.0842022E-19f && java.lang.Math.abs(_ct0) < 9.223372E18f)) return Float2x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        return invertProduct_unsafe_mulAdd_s7f31bc6f_1(dest, _other00, _other10, _other01, _other11, _t0, _t1, _t2, _t3, -(_other12 * _t21 + (_self12 * _t2 - _self02 * _t1)), -(_other02 * _t21 + (_self02 * _t0 - _self12 * _t3)), 1.0f / (_ct0 * _t21));
    }

    /** Piece 2 of {@code invertProduct_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_mulAdd_s7f31bc6f_1(long dest, float _other00, float _other10, float _other01, float _other11, float _t0, float _t1, float _t2, float _t3, float _t26, float _t27, float _t30) {
        UnsafeOpsHolder.U.putFloat(dest, (_other11 * _t0 + _other01 * _t1) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 4L, -((_other10 * _t0 + _other00 * _t1) * _t30));
        UnsafeOpsHolder.U.putFloat(dest + 8L, -((_other11 * _t3 + _other01 * _t2) * _t30));
        UnsafeOpsHolder.U.putFloat(dest + 12L, (_other10 * _t3 + _other00 * _t2) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 16L, (_other11 * _t27 - _other01 * _t26) * _t30);
        UnsafeOpsHolder.U.putFloat(dest + 20L, (_other00 * _t26 - _other10 * _t27) * _t30);
        return dest;
    }

    public static long invertProduct_degenerate(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float2x3OpsKernelsAddress.invertProduct_degenerate_unsafe(dest, src, other);
        Float2x3OpsKernelsSegment.invertProduct_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(other, 24L), 0L);
        return dest;
    }

    public static long invertProduct_degenerate_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_unsafe_fma(dest, src, other);
        return invertProduct_degenerate_unsafe_mulAdd(dest, src, other);
    }

    /** {@code invertProduct_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _t0 = unitScale(_other00, _other01, _other00);
        float _t1 = unitScale(_other10, _other11, _other10);
        float _t2 = unitScale(_self10, _self11, _self10);
        float _t3 = unitScale(_self00, _self01, _self00);
        float _t12 = _other01 * _t0;
        float _t13 = _other00 * _t0;
        float _t14 = _other10 * _t1;
        float _t15 = _other11 * _t1;
        float _t28 = (float) ((double) _t13 * _t15 - (double) _t12 * _t14 + 0.0);
        return invertProduct_degenerate_unsafe_fma_see1ccc65_1(dest, _self02, _self12, _other02, _other12, _t0, _t1, _t2, _t3, _t12, _t13, _t14, _t15, _self10 * _t2, _self00 * _t3, _self01 * _t3, _self11 * _t2, _t28, 1.0f / _t28);
    }

    /** Piece 2 of {@code invertProduct_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma_see1ccc65_1(long dest, float _self02, float _self12, float _other02, float _other12, float _t0, float _t1, float _t2, float _t3, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t19, float _t28, float _t28_inv) {
        float _t29 = (float) ((double) _t17 * _t19 - (double) _t18 * _t16 + 0.0);
        float _t29_inv = 1.0f / _t29;
        float _t40 = _t15 * _t0 / _t28;
        float _t41 = _t19 * _t3 / _t29;
        float _t42 = _t17 * _t2 / _t29;
        float _t45 = _t13 * _t1 / _t28;
        float _t46 = -(_t12 * _t1 * _t28_inv);
        float _t47 = -(_t16 * _t3 * _t29_inv);
        float _t48 = -(_t18 * _t2 * _t29_inv);
        float _t49 = -(_t14 * _t0 * _t28_inv);
        float _t52 = _t40 * _t41;
        float _t54 = _t48 * _t40;
        float _t55 = _t47 * _t45;
        float _t61 = -java.lang.Math.fma(_self02, _t47, java.lang.Math.fma(_self12, _t42, _other12));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_t46, _t47, _t52) + java.lang.Math.fma(_t40, _t41, -_t52));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_t49, _t41, _t55) + java.lang.Math.fma(_t47, _t45, -_t55));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_t46, _t42, _t54) + java.lang.Math.fma(_t48, _t40, -_t54));
        return invertProduct_degenerate_unsafe_fma_see1ccc65_2(dest, _t40, _t42, _t45, _t46, _t48, _t49, _t45 * _t42, -java.lang.Math.fma(_self02, _t41, java.lang.Math.fma(_self12, _t48, _other02)), _t61, _t61 * _t45, _t61 * _t46);
    }

    /** Piece 3 of {@code invertProduct_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma_see1ccc65_2(long dest, float _t40, float _t42, float _t45, float _t46, float _t48, float _t49, float _t53, float _t60, float _t61, float _t62, float _t63) {
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_t49, _t48, _t53) + java.lang.Math.fma(_t45, _t42, -_t53));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_t60, _t40, _t63) + java.lang.Math.fma(_t61, _t46, -_t63));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_t60, _t49, _t62) + java.lang.Math.fma(_t61, _t45, -_t62));
        return dest;
    }

    /** {@code invertProduct_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _t0 = unitScale(_other00, _other01, _other00);
        float _t1 = unitScale(_other10, _other11, _other10);
        float _t2 = unitScale(_self10, _self11, _self10);
        float _t3 = unitScale(_self00, _self01, _self00);
        float _t12 = _other01 * _t0;
        float _t13 = _other00 * _t0;
        float _t14 = _other10 * _t1;
        float _t15 = _other11 * _t1;
        float _t28 = (float) ((double) _t13 * _t15 - (double) _t12 * _t14 + 0.0);
        return invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_1(dest, _self02, _self12, _other02, _other12, _t0, _t1, _t2, _t3, _t12, _t13, _t14, _t15, _self10 * _t2, _self00 * _t3, _self01 * _t3, _self11 * _t2, _t28, 1.0f / _t28);
    }

    /** Piece 2 of {@code invertProduct_degenerate_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_1(long dest, float _self02, float _self12, float _other02, float _other12, float _t0, float _t1, float _t2, float _t3, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t19, float _t28, float _t28_inv) {
        float _t29 = (float) ((double) _t17 * _t19 - (double) _t18 * _t16 + 0.0);
        float _t29_inv = 1.0f / _t29;
        float _t40 = _t15 * _t0 / _t28;
        float _t41 = _t19 * _t3 / _t29;
        float _t42 = _t17 * _t2 / _t29;
        float _t45 = _t13 * _t1 / _t28;
        float _t46 = -(_t12 * _t1 * _t28_inv);
        float _t47 = -(_t16 * _t3 * _t29_inv);
        float _t48 = -(_t18 * _t2 * _t29_inv);
        float _t49 = -(_t14 * _t0 * _t28_inv);
        float _t60 = -(_self02 * _t41 + (_self12 * _t48 + _other02));
        float _t61 = -(_self02 * _t47 + (_self12 * _t42 + _other12));
        UnsafeOpsHolder.U.putFloat(dest, _t46 * _t47 + _t40 * _t41);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t49 * _t41 + _t47 * _t45);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _t46 * _t42 + _t48 * _t40);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t49 * _t48 + _t45 * _t42);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _t60 * _t40 + _t61 * _t46);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _t60 * _t49 + _t61 * _t45);
        return dest;
    }

    public static long transpose_unsafe(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long add_unsafe(long dest, long src, long other) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
            float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _eother0 + _eself0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _eother1 + _eself1);
        }
        return dest;
    }

    public static long mul_unsafe(long dest, long src, float scalar) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, scalar * _eself0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, scalar * _eself1);
        }
        return dest;
    }

    public static long negate_unsafe(long dest, long src) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, -_eself0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, -_eself1);
        }
        return dest;
    }

    public static long sub_unsafe(long dest, long src, long other) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
            float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _eself0 - _eother0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _eself1 - _eother1);
        }
        return dest;
    }

    public static long set_unsafe(long dest, long v) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _ev0 = UnsafeOpsHolder.U.getFloat(v + _lo * 4L);
            float _ev1 = UnsafeOpsHolder.U.getFloat(v + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _ev0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _ev1);
        }
        return dest;
    }

    public static long setMat2x2_unsafe(long dest, long m) {
        float _m00 = UnsafeOpsHolder.U.getFloat(m);
        float _m10 = UnsafeOpsHolder.U.getFloat(m + 4L);
        float _m01 = UnsafeOpsHolder.U.getFloat(m + 8L);
        float _m11 = UnsafeOpsHolder.U.getFloat(m + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _m00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _m10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _m01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _m11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long setMat3x3_unsafe(long dest, long m) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _lom = _l * 3;
            float _em0 = UnsafeOpsHolder.U.getFloat(m + _lom * 4L);
            float _em1 = UnsafeOpsHolder.U.getFloat(m + (_lom + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _em0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _em1);
        }
        return dest;
    }

    public static long withTranslation_unsafe(long dest, long src, float tX, float tY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, tX);
        UnsafeOpsHolder.U.putFloat(dest + 20L, tY);
        return dest;
    }

    public static long withTranslation_unsafe(long dest, long src, long t) {
        float _tx = UnsafeOpsHolder.U.getFloat(t);
        float _ty = UnsafeOpsHolder.U.getFloat(t + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _tx);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _ty);
        return dest;
    }

    public static long to2x2_unsafe(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        return dest;
    }

    public static long to3x3_unsafe(long dest, long src) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 24L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 28L, _self12);
        UnsafeOpsHolder.U.putFloat(dest + 32L, 1.0f);
        return dest;
    }

    public static long makeIdentity_unsafe(long dest) {
        UnsafeOpsHolder.U.putFloat(dest, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long lerp_unsafe(long dest, long src, long other, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lerp_unsafe_mulAdd(dest, src, other, t);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
            float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, java.lang.Math.fma(t, _eother0 - _eself0, _eself0));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, java.lang.Math.fma(t, _eother1 - _eself1, _eself1));
        }
        return dest;
    }

    /** {@code lerp_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lerp_unsafe_mulAdd(long dest, long src, long other, float t) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
            float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, t * (_eother0 - _eself0) + _eself0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, t * (_eother1 - _eself1) + _eself1);
        }
        return dest;
    }

    public static long mul_unsafe(long dest, long src, long right) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mul_unsafe_fma(dest, src, right);
        return mul_unsafe_mulAdd(dest, src, right);
    }

    /** {@code mul_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_fma(long dest, long src, long right) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _right00 = UnsafeOpsHolder.U.getFloat(right);
        float _right10 = UnsafeOpsHolder.U.getFloat(right + 4L);
        float _right01 = UnsafeOpsHolder.U.getFloat(right + 8L);
        float _right11 = UnsafeOpsHolder.U.getFloat(right + 12L);
        float _right02 = UnsafeOpsHolder.U.getFloat(right + 16L);
        float _right12 = UnsafeOpsHolder.U.getFloat(right + 20L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12)));
        return dest;
    }

    /** {@code mul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_mulAdd(long dest, long src, long right) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _right00 = UnsafeOpsHolder.U.getFloat(right);
        float _right10 = UnsafeOpsHolder.U.getFloat(right + 4L);
        float _right01 = UnsafeOpsHolder.U.getFloat(right + 8L);
        float _right11 = UnsafeOpsHolder.U.getFloat(right + 12L);
        float _right02 = UnsafeOpsHolder.U.getFloat(right + 16L);
        float _right12 = UnsafeOpsHolder.U.getFloat(right + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _right00 * _self00 + _right10 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _right00 * _self10 + _right10 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _right01 * _self00 + _right11 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _right01 * _self10 + _right11 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _right02 * _self00 + (_right12 * _self01 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _right02 * _self10 + (_right12 * _self11 + _self12));
        return dest;
    }

    public static long mulMat2x2_unsafe(long dest, long src, long right) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_unsafe_mulAdd(dest, src, right);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _right00 = UnsafeOpsHolder.U.getFloat(right);
        float _right10 = UnsafeOpsHolder.U.getFloat(right + 4L);
        float _right01 = UnsafeOpsHolder.U.getFloat(right + 8L);
        float _right11 = UnsafeOpsHolder.U.getFloat(right + 12L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    /** {@code mulMat2x2_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat2x2_unsafe_mulAdd(long dest, long src, long right) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _right00 = UnsafeOpsHolder.U.getFloat(right);
        float _right10 = UnsafeOpsHolder.U.getFloat(right + 4L);
        float _right01 = UnsafeOpsHolder.U.getFloat(right + 8L);
        float _right11 = UnsafeOpsHolder.U.getFloat(right + 12L);
        UnsafeOpsHolder.U.putFloat(dest, _right00 * _self00 + _right10 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _right00 * _self10 + _right10 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _right01 * _self00 + _right11 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _right01 * _self10 + _right11 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long mulMat3x3_unsafe(long dest, long src, long right) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat3x3_unsafe_mulAdd(dest, src, right);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eright0 = UnsafeOpsHolder.U.getFloat(right + _lo * 4L);
            float _eright1 = UnsafeOpsHolder.U.getFloat(right + (_lo + 1) * 4L);
            float _eright2 = UnsafeOpsHolder.U.getFloat(right + (_lo + 2) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 2) * 4L, _eright2);
        }
        return dest;
    }

    /** {@code mulMat3x3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat3x3_unsafe_mulAdd(long dest, long src, long right) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eright0 = UnsafeOpsHolder.U.getFloat(right + _lo * 4L);
            float _eright1 = UnsafeOpsHolder.U.getFloat(right + (_lo + 1) * 4L);
            float _eright2 = UnsafeOpsHolder.U.getFloat(right + (_lo + 2) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 2) * 4L, _eright2);
        }
        return dest;
    }

    public static long preMul_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMul_unsafe_fma(dest, src, other);
        return preMul_unsafe_mulAdd(dest, src, other);
    }

    /** {@code preMul_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_fma(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_other00, _self00, _other01 * _self10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_other10, _self00, _other11 * _self10));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_other00, _self01, _other01 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_other10, _self01, _other11 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_other00, _self02, java.lang.Math.fma(_other01, _self12, _other02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_other10, _self02, java.lang.Math.fma(_other11, _self12, _other12)));
        return dest;
    }

    /** {@code preMul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_mulAdd(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _other00 * _self00 + _other01 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _other10 * _self00 + _other11 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _other00 * _self01 + _other01 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _other10 * _self01 + _other11 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _other00 * _self02 + (_other01 * _self12 + _other02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _other10 * _self02 + (_other11 * _self12 + _other12));
        return dest;
    }

    public static long preMulMat2x2_unsafe(long dest, long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_unsafe_mulAdd(dest, src, other);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
        }
        return dest;
    }

    /** {@code preMulMat2x2_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMulMat2x2_unsafe_mulAdd(long dest, long src, long other) {
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 12L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _other00 * _eself0 + _other01 * _eself1);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _other10 * _eself0 + _other11 * _eself1);
        }
        return dest;
    }

    public static long preMulMat3x3_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat3x3_unsafe_fma(dest, src, other);
        return preMulMat3x3_unsafe_mulAdd(dest, src, other);
    }

    /** {@code preMulMat3x3_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMulMat3x3_unsafe_fma(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other20 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other21 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 24L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 28L);
        float _other22 = UnsafeOpsHolder.U.getFloat(other + 32L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_other00, _self00, _other01 * _self10));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_other10, _self00, _other11 * _self10));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_other20, _self00, _other21 * _self10));
        return preMulMat3x3_unsafe_fma_sf90fb838_1(dest, _self01, _self11, _self02, _self12, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** Piece 2 of {@code preMulMat3x3_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preMulMat3x3_unsafe_fma_sf90fb838_1(long dest, float _self01, float _self11, float _self02, float _self12, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22) {
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_other00, _self01, _other01 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_other10, _self01, _other11 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_other20, _self01, _other21 * _self11));
        UnsafeOpsHolder.U.putFloat(dest + 24L, java.lang.Math.fma(_other00, _self02, java.lang.Math.fma(_other01, _self12, _other02)));
        UnsafeOpsHolder.U.putFloat(dest + 28L, java.lang.Math.fma(_other10, _self02, java.lang.Math.fma(_other11, _self12, _other12)));
        UnsafeOpsHolder.U.putFloat(dest + 32L, java.lang.Math.fma(_other20, _self02, java.lang.Math.fma(_other21, _self12, _other22)));
        return dest;
    }

    /** {@code preMulMat3x3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMulMat3x3_unsafe_mulAdd(long dest, long src, long other) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _other00 = UnsafeOpsHolder.U.getFloat(other);
        float _other10 = UnsafeOpsHolder.U.getFloat(other + 4L);
        float _other20 = UnsafeOpsHolder.U.getFloat(other + 8L);
        float _other01 = UnsafeOpsHolder.U.getFloat(other + 12L);
        float _other11 = UnsafeOpsHolder.U.getFloat(other + 16L);
        float _other21 = UnsafeOpsHolder.U.getFloat(other + 20L);
        float _other02 = UnsafeOpsHolder.U.getFloat(other + 24L);
        float _other12 = UnsafeOpsHolder.U.getFloat(other + 28L);
        float _other22 = UnsafeOpsHolder.U.getFloat(other + 32L);
        UnsafeOpsHolder.U.putFloat(dest, _other00 * _self00 + _other01 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _other10 * _self00 + _other11 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _other20 * _self00 + _other21 * _self10);
        return preMulMat3x3_unsafe_mulAdd_s84f6bed5_1(dest, _self01, _self11, _self02, _self12, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** Piece 2 of {@code preMulMat3x3_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preMulMat3x3_unsafe_mulAdd_s84f6bed5_1(long dest, float _self01, float _self11, float _self02, float _self12, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22) {
        UnsafeOpsHolder.U.putFloat(dest + 12L, _other00 * _self01 + _other01 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _other10 * _self01 + _other11 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _other20 * _self01 + _other21 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 24L, _other00 * _self02 + (_other01 * _self12 + _other02));
        UnsafeOpsHolder.U.putFloat(dest + 28L, _other10 * _self02 + (_other11 * _self12 + _other12));
        UnsafeOpsHolder.U.putFloat(dest + 32L, _other20 * _self02 + (_other21 * _self12 + _other22));
        return dest;
    }

    public static long addScaled_unsafe(long dest, long src, long other, float weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 2;
                float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
                float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
                float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
                float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
                UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, java.lang.Math.fma(weight, _eother0, _eself0));
                UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, java.lang.Math.fma(weight, _eother1, _eself1));
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 2;
                float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
                float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
                float _eother0 = UnsafeOpsHolder.U.getFloat(other + _lo * 4L);
                float _eother1 = UnsafeOpsHolder.U.getFloat(other + (_lo + 1) * 4L);
                UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, weight * _eother0 + _eself0);
                UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, weight * _eother1 + _eself1);
            }
            return dest;
        }
    }

    public static long makeOrtho_unsafe(long dest, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        UnsafeOpsHolder.U.putFloat(dest, _t0_inv + _t0_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t1_inv + _t1_inv);
        UnsafeOpsHolder.U.putFloat(dest + 16L, -(left + right) * _t0_inv);
        UnsafeOpsHolder.U.putFloat(dest + 20L, -(bottom + top) * _t1_inv);
        return dest;
    }

    public static long makeRotation_unsafe(long dest, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putFloat(dest, _t0);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, -_t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _t0);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, float vX, float vY) {
        UnsafeOpsHolder.U.putFloat(dest, vX);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, vY);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        UnsafeOpsHolder.U.putFloat(dest, _vx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _vy);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, float s) {
        UnsafeOpsHolder.U.putFloat(dest, s);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s);
        UnsafeOpsHolder.U.putFloat(dest + 16L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 20L, 0.0f);
        return dest;
    }

    public static long makeTranslation_unsafe(long dest, float vX, float vY) {
        UnsafeOpsHolder.U.putFloat(dest, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, vX);
        UnsafeOpsHolder.U.putFloat(dest + 20L, vY);
        return dest;
    }

    public static long makeTranslation_unsafe(long dest, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        UnsafeOpsHolder.U.putFloat(dest, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 4L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 8L, 0.0f);
        UnsafeOpsHolder.U.putFloat(dest + 12L, 1.0f);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _vx);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _vy);
        return dest;
    }

    public static long ortho_unsafe(long dest, long src, float left, float right, float bottom, float top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_unsafe_mulAdd(dest, src, left, right, bottom, top);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        UnsafeOpsHolder.U.putFloat(dest, _sp0 * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12)));
        return dest;
    }

    /** {@code ortho_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long ortho_unsafe_mulAdd(long dest, long src, float left, float right, float bottom, float top) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        UnsafeOpsHolder.U.putFloat(dest, _sp0 * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sp0 * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sp1 * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sp1 * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 - _self00 * _sp2 - _self01 * _sp3);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12 - _self10 * _sp2 - _self11 * _sp3);
        return dest;
    }

    public static long preRotate_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_unsafe_mulAdd(dest, src, angle);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        return dest;
    }

    /** {@code preRotate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotate_unsafe_mulAdd(long dest, long src, float angle) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self00 * _t1 + _self10 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self01 * _t1 + _self11 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 * _t0 - _self12 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self02 * _t1 + _self12 * _t0);
        return dest;
    }

    public static long preRotateAround_unsafe(long dest, long src, float angle, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_unsafe_mulAdd(dest, src, angle, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t6 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self02, _t0, java.lang.Math.fma(pivotX, _t6, (pivotY - _self12) * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self12, _t0, java.lang.Math.fma(pivotY, _t6, (_self02 - pivotX) * _t1)));
        return dest;
    }

    /** {@code preRotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_mulAdd(long dest, long src, float angle, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t6 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self00 * _t1 + _self10 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self01 * _t1 + _self11 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 * _t0 + (pivotX * _t6 + (pivotY - _self12) * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12 * _t0 + (pivotY * _t6 + (_self02 - pivotX) * _t1));
        return dest;
    }

    public static long preRotateAround_unsafe(long dest, long src, long pivot, float angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_unsafe_fma(dest, src, pivot, angle);
        return preRotateAround_unsafe_mulAdd(dest, src, pivot, angle);
    }

    /** {@code preRotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_fma(long dest, long src, long pivot, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t6 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self02, _t0, java.lang.Math.fma(_pivotx, _t6, (_pivoty - _self12) * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self12, _t0, java.lang.Math.fma(_pivoty, _t6, (_self02 - _pivotx) * _t1)));
        return dest;
    }

    /** {@code preRotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_mulAdd(long dest, long src, long pivot, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t6 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self00 * _t1 + _self10 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self01 * _t1 + _self11 * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 * _t0 + (_pivotx * _t6 + (_pivoty - _self12) * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12 * _t0 + (_pivoty * _t6 + (_self02 - _pivotx) * _t1));
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, float vX, float vY) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _eself0 * vX);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _eself1 * vY);
        }
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, _eself0 * _vx);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, _eself1 * _vy);
        }
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, float s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            float _eself0 = UnsafeOpsHolder.U.getFloat(src + _lo * 4L);
            float _eself1 = UnsafeOpsHolder.U.getFloat(src + (_lo + 1) * 4L);
            UnsafeOpsHolder.U.putFloat(dest + _lo * 4L, s * _eself0);
            UnsafeOpsHolder.U.putFloat(dest + (_lo + 1) * 4L, s * _eself1);
        }
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, float s, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_mulAdd(dest, src, s, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(s, _self02, pivotX * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(s, _self12, pivotY * _t0));
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, float s, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, s * _self02 + pivotX * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 20L, s * _self12 + pivotY * _t0);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, long pivot, float s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_mulAdd(dest, src, pivot, s);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(s, _self02, _pivotx * _t0));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(s, _self12, _pivoty * _t0));
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, long pivot, float s) {
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, s * _self02 + _pivotx * _t0);
        UnsafeOpsHolder.U.putFloat(dest + 20L, s * _self12 + _pivoty * _t0);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_mulAdd(dest, src, sX, sY, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, sX * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, sY * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, sX * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, sY * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(pivotX, 1.0f - sX, sX * _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(pivotY, 1.0f - sY, sY * _self12));
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, sX * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, sY * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, sX * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, sY * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, pivotX * (1.0f - sX) + sX * _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, pivotY * (1.0f - sY) + sY * _self12);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, long s, long pivot) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_mulAdd(dest, src, s, pivot);
        float _sx = UnsafeOpsHolder.U.getFloat(s);
        float _sy = UnsafeOpsHolder.U.getFloat(s + 4L);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _sx * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sy * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sx * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sy * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_pivotx, 1.0f - _sx, _sx * _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_pivoty, 1.0f - _sy, _sy * _self12));
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, long s, long pivot) {
        float _sx = UnsafeOpsHolder.U.getFloat(s);
        float _sy = UnsafeOpsHolder.U.getFloat(s + 4L);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _sx * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sy * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sx * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sy * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _pivotx * (1.0f - _sx) + _sx * _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _pivoty * (1.0f - _sy) + _sy * _self12);
        return dest;
    }

    public static long preTranslate_unsafe(long dest, long src, float vX, float vY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 + vX);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12 + vY);
        return dest;
    }

    public static long preTranslate_unsafe(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02 + _vx);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12 + _vy);
        return dest;
    }

    public static long rotate_unsafe(long dest, long src, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_unsafe_mulAdd(dest, src, angle);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    /** {@code rotate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotate_unsafe_mulAdd(long dest, long src, float angle) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long rotateAround_unsafe(long dest, long src, float angle, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_unsafe_mulAdd(dest, src, angle, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        float _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        return dest;
    }

    /** {@code rotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_mulAdd(long dest, long src, float angle, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = pivotX * _t9 + pivotY * _t1;
        float _t11 = pivotY * _t9 - pivotX * _t1;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t10 + (_self01 * _t11 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t10 + (_self11 * _t11 + _self12));
        return dest;
    }

    public static long rotateAround_unsafe(long dest, long src, long pivot, float angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_unsafe_fma(dest, src, pivot, angle);
        return rotateAround_unsafe_mulAdd(dest, src, pivot, angle);
    }

    /** {@code rotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_fma(long dest, long src, long pivot, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putFloat(dest + 8L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putFloat(dest + 12L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        return rotateAround_unsafe_fma_sa70eb536_1(dest, _self00, _self10, _self01, _self11, _self02, _self12, java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1), java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code rotateAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAround_unsafe_fma_sa70eb536_1(long dest, float _self00, float _self10, float _self01, float _self11, float _self02, float _self12, float _t10, float _t11) {
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        return dest;
    }

    /** {@code rotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_mulAdd(long dest, long src, long pivot, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = _pivotx * _t9 + _pivoty * _t1;
        float _t11 = _pivoty * _t9 - _pivotx * _t1;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t10 + (_self01 * _t11 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t10 + (_self11 * _t11 + _self12));
        return dest;
    }

    public static long scale_unsafe(long dest, long src, float vX, float vY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00 * vX);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * vX);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * vY);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11 * vY);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long scale_unsafe(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _vx);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _vx);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01 * _vy);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11 * _vy);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long scale_unsafe(long dest, long src, float s) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self02);
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self12);
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, float s, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_mulAdd(dest, src, s, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, float s, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t1 + (_self01 * _t2 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t1 + (_self11 * _t2 + _self12));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, long pivot, float s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_mulAdd(dest, src, pivot, s);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        float _t1 = UnsafeOpsHolder.U.getFloat(pivot) * _t0;
        float _t2 = UnsafeOpsHolder.U.getFloat(pivot + 4L) * _t0;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, long pivot, float s) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t0 = 1.0f - s;
        float _t1 = UnsafeOpsHolder.U.getFloat(pivot) * _t0;
        float _t2 = UnsafeOpsHolder.U.getFloat(pivot + 4L) * _t0;
        UnsafeOpsHolder.U.putFloat(dest, s * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, s * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, s * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, s * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t1 + (_self01 * _t2 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t1 + (_self11 * _t2 + _self12));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_mulAdd(dest, src, sX, sY, pivotX, pivotY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        float _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        UnsafeOpsHolder.U.putFloat(dest, sX * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, sX * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, sY * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, sY * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t2 = pivotX * (1 - sX);
        float _t3 = pivotY * (1 - sY);
        UnsafeOpsHolder.U.putFloat(dest, sX * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, sX * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, sY * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, sY * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t2 + (_self01 * _t3 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t2 + (_self11 * _t3 + _self12));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, long s, long pivot) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_mulAdd(dest, src, s, pivot);
        float _sx = UnsafeOpsHolder.U.getFloat(s);
        float _sy = UnsafeOpsHolder.U.getFloat(s + 4L);
        float _pivotx = UnsafeOpsHolder.U.getFloat(pivot);
        float _pivoty = UnsafeOpsHolder.U.getFloat(pivot + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        float _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        UnsafeOpsHolder.U.putFloat(dest, _sx * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sx * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sy * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sy * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, long s, long pivot) {
        float _sx = UnsafeOpsHolder.U.getFloat(s);
        float _sy = UnsafeOpsHolder.U.getFloat(s + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t2 = UnsafeOpsHolder.U.getFloat(pivot) * (1 - _sx);
        float _t3 = UnsafeOpsHolder.U.getFloat(pivot + 4L) * (1 - _sy);
        UnsafeOpsHolder.U.putFloat(dest, _sx * _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _sx * _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _sy * _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _sy * _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _t2 + (_self01 * _t3 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _t2 + (_self11 * _t3 + _self12));
        return dest;
    }

    public static long translate_unsafe(long dest, long src, float vX, float vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_unsafe_mulAdd(dest, src, vX, vY);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        return dest;
    }

    /** {@code translate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long translate_unsafe_mulAdd(long dest, long src, float vX, float vY) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * vX + (_self01 * vY + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * vX + (_self11 * vY + _self12));
        return dest;
    }

    public static long translate_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_unsafe_mulAdd(dest, src, v);
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 20L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        return dest;
    }

    /** {@code translate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long translate_unsafe_mulAdd(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self00);
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10);
        UnsafeOpsHolder.U.putFloat(dest + 8L, _self01);
        UnsafeOpsHolder.U.putFloat(dest + 12L, _self11);
        UnsafeOpsHolder.U.putFloat(dest + 16L, _self00 * _vx + (_self01 * _vy + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 20L, _self10 * _vx + (_self11 * _vy + _self12));
        return dest;
    }

    public static long unproject_unsafe(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_unsafe_mulAdd(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t5 = -(_self01 * _self10);
        float _t16 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ - UnsafeOpsHolder.U.getFloat(src + 16L);
        float _t17 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW - UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t20 = -(_self01 * _t17);
        float _t21 = -(_self10 * _t16);
        float _t22_inv = 1.0f / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        UnsafeOpsHolder.U.putFloat(dest, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_mulAdd(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t16 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ - UnsafeOpsHolder.U.getFloat(src + 16L);
        float _t17 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW - UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t22_inv = 1.0f / (_self00 * _self11 - _self01 * _self10);
        UnsafeOpsHolder.U.putFloat(dest, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static long unproject_unsafe(long dest, long src, long winCoords, long viewport) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return unproject_unsafe_fma(dest, src, winCoords, viewport);
        return unproject_unsafe_mulAdd(dest, src, winCoords, viewport);
    }

    /** {@code unproject_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_fma(long dest, long src, long winCoords, long viewport) {
        float _viewportz = UnsafeOpsHolder.U.getFloat(viewport + 8L);
        float _viewportw = UnsafeOpsHolder.U.getFloat(viewport + 12L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t5 = -(_self01 * _self10);
        float _t16 = java.lang.Math.fma(2.0f, UnsafeOpsHolder.U.getFloat(winCoords) - UnsafeOpsHolder.U.getFloat(viewport), -_viewportz) / _viewportz - UnsafeOpsHolder.U.getFloat(src + 16L);
        float _t17 = java.lang.Math.fma(2.0f, UnsafeOpsHolder.U.getFloat(winCoords + 4L) - UnsafeOpsHolder.U.getFloat(viewport + 4L), -_viewportw) / _viewportw - UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t20 = -(_self01 * _t17);
        float _t21 = -(_self10 * _t16);
        float _t22_inv = 1.0f / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        UnsafeOpsHolder.U.putFloat(dest, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_mulAdd(long dest, long src, long winCoords, long viewport) {
        float _viewportz = UnsafeOpsHolder.U.getFloat(viewport + 8L);
        float _viewportw = UnsafeOpsHolder.U.getFloat(viewport + 12L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _t16 = (2.0f * (UnsafeOpsHolder.U.getFloat(winCoords) - UnsafeOpsHolder.U.getFloat(viewport)) - _viewportz) / _viewportz - UnsafeOpsHolder.U.getFloat(src + 16L);
        float _t17 = (2.0f * (UnsafeOpsHolder.U.getFloat(winCoords + 4L) - UnsafeOpsHolder.U.getFloat(viewport + 4L)) - _viewportw) / _viewportw - UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t22_inv = 1.0f / (_self00 * _self11 - _self01 * _self10);
        UnsafeOpsHolder.U.putFloat(dest, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        UnsafeOpsHolder.U.putFloat(dest + 4L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static long unprojectInv_unsafe(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_unsafe_mulAdd(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t8 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ;
        float _t9 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unprojectInv_unsafe_mulAdd(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t8 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        float _t9 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t8 + (_self01 * _t9 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static long unprojectInv_unsafe(long dest, long src, long winCoords, long viewport) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_unsafe_mulAdd(dest, src, winCoords, viewport);
        float _viewportz = UnsafeOpsHolder.U.getFloat(viewport + 8L);
        float _viewportw = UnsafeOpsHolder.U.getFloat(viewport + 12L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t8 = java.lang.Math.fma(2.0f, UnsafeOpsHolder.U.getFloat(winCoords) - UnsafeOpsHolder.U.getFloat(viewport), -_viewportz) / _viewportz;
        float _t9 = java.lang.Math.fma(2.0f, UnsafeOpsHolder.U.getFloat(winCoords + 4L) - UnsafeOpsHolder.U.getFloat(viewport + 4L), -_viewportw) / _viewportw;
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unprojectInv_unsafe_mulAdd(long dest, long src, long winCoords, long viewport) {
        float _viewportz = UnsafeOpsHolder.U.getFloat(viewport + 8L);
        float _viewportw = UnsafeOpsHolder.U.getFloat(viewport + 12L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        float _t8 = (2.0f * (UnsafeOpsHolder.U.getFloat(winCoords) - UnsafeOpsHolder.U.getFloat(viewport)) - _viewportz) / _viewportz;
        float _t9 = (2.0f * (UnsafeOpsHolder.U.getFloat(winCoords + 4L) - UnsafeOpsHolder.U.getFloat(viewport + 4L)) - _viewportw) / _viewportw;
        UnsafeOpsHolder.U.putFloat(dest, _self00 * _t8 + (_self01 * _t9 + _self02));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static long mulVec3_unsafe(long dest, long src, float vX, float vY, float vZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self02, vZ, java.lang.Math.fma(_self00, vX, _self01 * vY)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY)));
            return dest;
        } else {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, _self02 * vZ + (_self00 * vX + _self01 * vY));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _self12 * vZ + (_self10 * vX + _self11 * vY));
            return dest;
        }
    }

    public static long mulVec3_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_unsafe_mulAdd(dest, src, v);
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self02, _vz, java.lang.Math.fma(_self00, _vx, _self01 * _vy)));
        UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy)));
        return dest;
    }

    /** {@code mulVec3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulVec3_unsafe_mulAdd(long dest, long src, long v) {
        float _vx = UnsafeOpsHolder.U.getFloat(v);
        float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
        float _vz = UnsafeOpsHolder.U.getFloat(v + 8L);
        float _self00 = UnsafeOpsHolder.U.getFloat(src);
        float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
        float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
        float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
        float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
        float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
        UnsafeOpsHolder.U.putFloat(dest, _self02 * _vz + (_self00 * _vx + _self01 * _vy));
        UnsafeOpsHolder.U.putFloat(dest + 4L, _self12 * _vz + (_self10 * _vx + _self11 * _vy));
        return dest;
    }

    public static long transformDirection_unsafe(long dest, long src, float vX, float vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, vX, _self01 * vY));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, vX, _self11 * vY));
            return dest;
        } else {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, _self00 * vX + _self01 * vY);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * vX + _self11 * vY);
            return dest;
        }
    }

    public static long transformDirection_unsafe(long dest, long src, long v) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = UnsafeOpsHolder.U.getFloat(v);
            float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _vx, _self01 * _vy));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
            return dest;
        } else {
            float _vx = UnsafeOpsHolder.U.getFloat(v);
            float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            UnsafeOpsHolder.U.putFloat(dest, _self00 * _vx + _self01 * _vy);
            UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _vx + _self11 * _vy);
            return dest;
        }
    }

    public static long transformPosition_unsafe(long dest, long src, float vX, float vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
            return dest;
        } else {
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, _self00 * vX + (_self01 * vY + _self02));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * vX + (_self11 * vY + _self12));
            return dest;
        }
    }

    public static long transformPosition_unsafe(long dest, long src, long v) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = UnsafeOpsHolder.U.getFloat(v);
            float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
            UnsafeOpsHolder.U.putFloat(dest + 4L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
            return dest;
        } else {
            float _vx = UnsafeOpsHolder.U.getFloat(v);
            float _vy = UnsafeOpsHolder.U.getFloat(v + 4L);
            float _self00 = UnsafeOpsHolder.U.getFloat(src);
            float _self10 = UnsafeOpsHolder.U.getFloat(src + 4L);
            float _self01 = UnsafeOpsHolder.U.getFloat(src + 8L);
            float _self11 = UnsafeOpsHolder.U.getFloat(src + 12L);
            float _self02 = UnsafeOpsHolder.U.getFloat(src + 16L);
            float _self12 = UnsafeOpsHolder.U.getFloat(src + 20L);
            UnsafeOpsHolder.U.putFloat(dest, _self00 * _vx + (_self01 * _vy + _self02));
            UnsafeOpsHolder.U.putFloat(dest + 4L, _self10 * _vx + (_self11 * _vy + _self12));
            return dest;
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
