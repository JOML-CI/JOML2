// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link DoubleQuatOps} whose leading storage
 * parameter is a typed {@link java.nio.DoubleBuffer}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code DoubleQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class DoubleQuatOpsKernelsTypedBuffer {
    private DoubleQuatOpsKernelsTypedBuffer() {}

    public static java.nio.DoubleBuffer invert_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invert_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invert(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invert_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invert_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t3_inv = 1.0 / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            dest.put(destOffset, _selfx * -_t3_inv);
            dest.put(destOffset + 1, _selfy * -_t3_inv);
            dest.put(destOffset + 2, _selfz * -_t3_inv);
            dest.put(destOffset + 3, _selfw * _t3_inv);
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t3_inv = 1.0 / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
            dest.put(destOffset, _selfx * -_t3_inv);
            dest.put(destOffset + 1, _selfy * -_t3_inv);
            dest.put(destOffset + 2, _selfz * -_t3_inv);
            dest.put(destOffset + 3, _selfw * _t3_inv);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invertProduct_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invertProduct_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invertProduct(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invertProduct_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invertProduct_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_apiGet_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t20 = java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherZ, _selfy, -(otherY * _selfz));
        double _t21 = java.lang.Math.fma(otherW, _selfw, -otherX * _selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz);
        double _t22 = java.lang.Math.fma(otherY, _selfx, otherZ * _selfw) + java.lang.Math.fma(otherW, _selfz, -otherX * _selfy);
        double _t23 = java.lang.Math.fma(otherX, _selfz, otherW * _selfy) + java.lang.Math.fma(otherY, _selfw, -(otherZ * _selfx));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        dest.put(destOffset, _t20 * -_t27_inv);
        dest.put(destOffset + 1, _t23 * -_t27_inv);
        dest.put(destOffset + 2, _t22 * -_t27_inv);
        dest.put(destOffset + 3, _t21 * _t27_inv);
        return dest;
    }

    /** {@code invertProduct_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t20 = otherX * _selfw + otherW * _selfx + (otherZ * _selfy - otherY * _selfz);
        double _t21 = otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz);
        double _t22 = otherY * _selfx + otherZ * _selfw + (otherW * _selfz - otherX * _selfy);
        double _t23 = otherX * _selfz + otherW * _selfy + (otherY * _selfw - otherZ * _selfx);
        double _t27_inv = 1.0 / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        dest.put(destOffset, _t20 * -_t27_inv);
        dest.put(destOffset + 1, _t23 * -_t27_inv);
        dest.put(destOffset + 2, _t22 * -_t27_inv);
        dest.put(destOffset + 3, _t21 * _t27_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.invertProduct_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.invertProduct(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invertProduct_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invertProduct_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t20 = java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_otherz, _selfy, -(_othery * _selfz));
        double _t21 = java.lang.Math.fma(_otherw, _selfw, -_otherx * _selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz);
        double _t22 = java.lang.Math.fma(_othery, _selfx, _otherz * _selfw) + java.lang.Math.fma(_otherw, _selfz, -_otherx * _selfy);
        double _t23 = java.lang.Math.fma(_otherx, _selfz, _otherw * _selfy) + java.lang.Math.fma(_othery, _selfw, -(_otherz * _selfx));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        dest.put(destOffset, _t20 * -_t27_inv);
        dest.put(destOffset + 1, _t23 * -_t27_inv);
        dest.put(destOffset + 2, _t22 * -_t27_inv);
        dest.put(destOffset + 3, _t21 * _t27_inv);
        return dest;
    }

    /** {@code invertProduct_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t20 = _otherx * _selfw + _otherw * _selfx + (_otherz * _selfy - _othery * _selfz);
        double _t21 = _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz);
        double _t22 = _othery * _selfx + _otherz * _selfw + (_otherw * _selfz - _otherx * _selfy);
        double _t23 = _otherx * _selfz + _otherw * _selfy + (_othery * _selfw - _otherz * _selfx);
        double _t27_inv = 1.0 / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        dest.put(destOffset, _t20 * -_t27_inv);
        dest.put(destOffset + 1, _t23 * -_t27_inv);
        dest.put(destOffset + 2, _t22 * -_t27_inv);
        dest.put(destOffset + 3, _t21 * _t27_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer add_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.add_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer add_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.add(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.add_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.add_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer add_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, otherX + src.get(srcOffset));
        dest.put(destOffset + 1, otherY + _selfy);
        dest.put(destOffset + 2, otherZ + _selfz);
        dest.put(destOffset + 3, otherW + _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer add_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer add_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.add(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.add_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.add_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer add_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, other.get(otherOffset) + src.get(srcOffset));
        dest.put(destOffset + 1, _othery + _selfy);
        dest.put(destOffset + 2, _otherz + _selfz);
        dest.put(destOffset + 3, _otherw + _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.mul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, scalar);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.mul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, scalar);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.mul_apiGet(dest, destOffset, src, srcOffset, scalar);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, scalar * src.get(srcOffset));
        dest.put(destOffset + 1, scalar * _selfy);
        dest.put(destOffset + 2, scalar * _selfz);
        dest.put(destOffset + 3, scalar * _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer negate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer negate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.negate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.negate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.negate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer negate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, -src.get(srcOffset));
        dest.put(destOffset + 1, -_selfy);
        dest.put(destOffset + 2, -_selfz);
        dest.put(destOffset + 3, -_selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.sub_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.sub(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.sub_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.sub_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, src.get(srcOffset) - otherX);
        dest.put(destOffset + 1, _selfy - otherY);
        dest.put(destOffset + 2, _selfz - otherZ);
        dest.put(destOffset + 3, _selfw - otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.sub(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.sub_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.sub_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, src.get(srcOffset) - other.get(otherOffset));
        dest.put(destOffset + 1, _selfy - _othery);
        dest.put(destOffset + 2, _selfz - _otherz);
        dest.put(destOffset + 3, _selfw - _otherw);
        return dest;
    }

    public static java.nio.DoubleBuffer makeUniformRotation_unsafe(java.nio.DoubleBuffer dest, int destOffset, double u1, double u2, double u3) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeUniformRotation_unsafe(_destBase, u1, u2, u3);
        return dest;
    }

    public static java.nio.DoubleBuffer makeUniformRotation_api(java.nio.DoubleBuffer dest, int destOffset, double u1, double u2, double u3) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeUniformRotation(dest.array(), dest.arrayOffset() + destOffset, u1, u2, u3);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeUniformRotation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, u1, u2, u3);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeUniformRotation_apiGet(dest, destOffset, u1, u2, u3);
        return dest;
    }

    public static java.nio.DoubleBuffer makeUniformRotation_apiGet(java.nio.DoubleBuffer dest, int destOffset, double u1, double u2, double u3) {
        double _t0 = java.lang.Math.sqrt(u1);
        double _t1 = u2 * 6.283185307179586;
        double _t3 = u3 * 6.283185307179586;
        double _t4 = java.lang.Math.sqrt(1.0 - u1);
        dest.put(destOffset, Math.sinWithCos(_t1) * _t4);
        dest.put(destOffset + 1, Math.cosWithSin(_t1) * _t4);
        dest.put(destOffset + 2, Math.sinWithCos(_t3) * _t0);
        dest.put(destOffset + 3, Math.cosWithSin(_t3) * _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer set_unsafe(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY, double vZ, double vW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.set_unsafe(_destBase, vX, vY, vZ, vW);
        return dest;
    }

    public static java.nio.DoubleBuffer set_api(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY, double vZ, double vW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.set(dest.array(), dest.arrayOffset() + destOffset, vX, vY, vZ, vW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.set_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, vX, vY, vZ, vW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.set_apiGet(dest, destOffset, vX, vY, vZ, vW);
        return dest;
    }

    public static java.nio.DoubleBuffer set_apiGet(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY, double vZ, double vW) {
        dest.put(destOffset, vX);
        dest.put(destOffset + 1, vY);
        dest.put(destOffset + 2, vZ);
        dest.put(destOffset + 3, vW);
        return dest;
    }

    public static java.nio.DoubleBuffer set_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        DoubleQuatOpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer set_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 4) {
            DoubleQuatOps.set(dest.array(), dest.arrayOffset() + destOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.set_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.set_apiGet(dest, destOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer set_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _vw = v.get(vOffset + 3);
        dest.put(destOffset, v.get(vOffset));
        dest.put(destOffset + 1, _vy);
        dest.put(destOffset + 2, _vz);
        dest.put(destOffset + 3, _vw);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeFromDualQuat_unsafe(_destBase, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_api(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW, double dqDX, double dqDY, double dqDZ, double dqDW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeFromDualQuat(dest.array(), dest.arrayOffset() + destOffset, dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeFromDualQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dqRX, dqRY, dqRZ, dqRW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeFromDualQuat_apiGet(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        dest.put(destOffset, dqRX);
        dest.put(destOffset + 1, dqRY);
        dest.put(destOffset + 2, dqRZ);
        dest.put(destOffset + 3, dqRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeFromMatrixMat3x3_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 9) {
            DoubleQuatOps.makeFromMatrixMat3x3(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeFromMatrixMat3x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeFromMatrixMat3x3_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m00 = m.get(mOffset);
        double _m10 = m.get(mOffset + 1);
        double _m20 = m.get(mOffset + 2);
        double _m01 = m.get(mOffset + 3);
        double _m11 = m.get(mOffset + 4);
        double _m21 = m.get(mOffset + 5);
        double _m02 = m.get(mOffset + 6);
        double _m12 = m.get(mOffset + 7);
        double _m22 = m.get(mOffset + 8);
        double _t0 = _m00 + _m11;
        double _t10 = _m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m00 - (_m11 + _m22));
        double _t16 = 1.0 + (_m11 - (_m00 + _m22));
        double _t17 = 1.0 + (_m22 - _t0);
        return makeFromMatrixMat3x3_apiGet_sd2af1d87_1(dest, destOffset, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat3x3_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeFromMatrixMat3x3_apiGet_sd2af1d87_1(java.nio.DoubleBuffer dest, int destOffset, double _m00, double _m11, double _m22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            dest.put(destOffset, _sp0 * _t1);
            dest.put(destOffset + 1, _sp0 * _t7);
            dest.put(destOffset + 2, _sp0 * _t9);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.put(destOffset + 1, _sp3 * _t4);
                dest.put(destOffset + 2, _sp3 * _t6);
                dest.put(destOffset + 3, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    dest.put(destOffset, _sp1 * _t4);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.put(destOffset + 2, _sp1 * _t8);
                    dest.put(destOffset + 3, _sp1 * _t7);
                } else {
                    dest.put(destOffset, _sp2 * _t6);
                    dest.put(destOffset + 1, _sp2 * _t8);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.put(destOffset + 3, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeFromMatrixMat3x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 12) {
            DoubleQuatOps.makeFromMatrixMat3x4(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeFromMatrixMat3x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeFromMatrixMat3x4_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat3x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m00 = m.get(mOffset);
        double _m01 = m.get(mOffset + 1);
        double _m02 = m.get(mOffset + 2);
        double _m10 = m.get(mOffset + 4);
        double _m11 = m.get(mOffset + 5);
        double _m12 = m.get(mOffset + 6);
        double _m20 = m.get(mOffset + 8);
        double _m21 = m.get(mOffset + 9);
        double _m22 = m.get(mOffset + 10);
        double _t0 = _m00 + _m11;
        double _t10 = _m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m00 - (_m11 + _m22));
        double _t16 = 1.0 + (_m11 - (_m00 + _m22));
        double _t17 = 1.0 + (_m22 - _t0);
        return makeFromMatrixMat3x4_apiGet_sba2f054a_1(dest, destOffset, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat3x4_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeFromMatrixMat3x4_apiGet_sba2f054a_1(java.nio.DoubleBuffer dest, int destOffset, double _m00, double _m11, double _m22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            dest.put(destOffset, _sp0 * _t1);
            dest.put(destOffset + 1, _sp0 * _t7);
            dest.put(destOffset + 2, _sp0 * _t9);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.put(destOffset + 1, _sp3 * _t4);
                dest.put(destOffset + 2, _sp3 * _t6);
                dest.put(destOffset + 3, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    dest.put(destOffset, _sp1 * _t4);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.put(destOffset + 2, _sp1 * _t8);
                    dest.put(destOffset + 3, _sp1 * _t7);
                } else {
                    dest.put(destOffset, _sp2 * _t6);
                    dest.put(destOffset + 1, _sp2 * _t8);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.put(destOffset + 3, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat4x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeFromMatrixMat4x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat4x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 16) {
            DoubleQuatOps.makeFromMatrixMat4x4(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeFromMatrixMat4x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeFromMatrixMat4x4_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromMatrixMat4x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m00 = m.get(mOffset);
        double _m10 = m.get(mOffset + 1);
        double _m20 = m.get(mOffset + 2);
        double _m01 = m.get(mOffset + 4);
        double _m11 = m.get(mOffset + 5);
        double _m21 = m.get(mOffset + 6);
        double _m02 = m.get(mOffset + 8);
        double _m12 = m.get(mOffset + 9);
        double _m22 = m.get(mOffset + 10);
        double _t0 = _m00 + _m11;
        double _t10 = _m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m00 - (_m11 + _m22));
        double _t16 = 1.0 + (_m11 - (_m00 + _m22));
        double _t17 = 1.0 + (_m22 - _t0);
        return makeFromMatrixMat4x4_apiGet_s7bb8447f_1(dest, destOffset, _m00, _m11, _m22, _m21 - _m12, _m01 + _m10, _m02 + _m20, _m02 - _m20, _m12 + _m21, _m10 - _m01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrixMat4x4_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeFromMatrixMat4x4_apiGet_s7bb8447f_1(java.nio.DoubleBuffer dest, int destOffset, double _m00, double _m11, double _m22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            dest.put(destOffset, _sp0 * _t1);
            dest.put(destOffset + 1, _sp0 * _t7);
            dest.put(destOffset + 2, _sp0 * _t9);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_m00 > Math.max(_m11, _m22)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.put(destOffset + 1, _sp3 * _t4);
                dest.put(destOffset + 2, _sp3 * _t6);
                dest.put(destOffset + 3, _sp3 * _t1);
            } else {
                if (_m11 > _m22) {
                    dest.put(destOffset, _sp1 * _t4);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.put(destOffset + 2, _sp1 * _t8);
                    dest.put(destOffset + 3, _sp1 * _t7);
                } else {
                    dest.put(destOffset, _sp2 * _t6);
                    dest.put(destOffset + 1, _sp2 * _t8);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.put(destOffset + 3, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.toDualQuat_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 8 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.toDualQuat(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.toDualQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.toDualQuat_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _selfy);
        dest.put(destOffset + 2, _selfz);
        dest.put(destOffset + 3, _selfw);
        dest.put(destOffset + 4, 0.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.toMatrix_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 16 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.toMatrix(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.toMatrix_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.toMatrix_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix_apiGet_fma(dest, destOffset, src, srcOffset);
        return toMatrix_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toMatrix_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toMatrix_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t5, -_t7));
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, java.lang.Math.fma(_selfy, _t5, -_t6));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 6, java.lang.Math.fma(_selfz, _t3, _t8));
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, java.lang.Math.fma(_selfz, _t5, _t7));
        dest.put(destOffset + 9, java.lang.Math.fma(_selfz, _t3, -_t8));
        dest.put(destOffset + 10, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return toMatrix_apiGet_fma_s6fd93a99_1(dest, destOffset);
    }

    /** Piece 2 of {@code toMatrix_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toMatrix_apiGet_fma_s6fd93a99_1(java.nio.DoubleBuffer dest, int destOffset) {
        dest.put(destOffset + 11, 0.0);
        dest.put(destOffset + 12, 0.0);
        dest.put(destOffset + 13, 0.0);
        dest.put(destOffset + 14, 0.0);
        dest.put(destOffset + 15, 1.0);
        return dest;
    }

    /** {@code toMatrix_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toMatrix_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = 1.0 - _selfz * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, _selfy * _t5 + _t6);
        dest.put(destOffset + 2, _selfz * _t5 - _t7);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _selfy * _t5 - _t6);
        dest.put(destOffset + 5, _t2 * _t5 + _t9);
        dest.put(destOffset + 6, _selfz * _t3 + _t8);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, _selfz * _t5 + _t7);
        dest.put(destOffset + 9, _selfz * _t3 - _t8);
        dest.put(destOffset + 10, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return toMatrix_apiGet_mulAdd_sc11f300_1(dest, destOffset);
    }

    /** Piece 2 of {@code toMatrix_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toMatrix_apiGet_mulAdd_sc11f300_1(java.nio.DoubleBuffer dest, int destOffset) {
        dest.put(destOffset + 11, 0.0);
        dest.put(destOffset + 12, 0.0);
        dest.put(destOffset + 13, 0.0);
        dest.put(destOffset + 14, 0.0);
        dest.put(destOffset + 15, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.toMatrix3x3_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.toMatrix3x3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.toMatrix3x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.toMatrix3x3_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix3x3_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t5, -_t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfy, _t5, -_t6));
        dest.put(destOffset + 4, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(_selfz, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(_selfz, _t5, _t7));
        dest.put(destOffset + 7, java.lang.Math.fma(_selfz, _t3, -_t8));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code toMatrix3x3_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toMatrix3x3_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = 1.0 - _selfz * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, _selfy * _t5 + _t6);
        dest.put(destOffset + 2, _selfz * _t5 - _t7);
        dest.put(destOffset + 3, _selfy * _t5 - _t6);
        dest.put(destOffset + 4, _t2 * _t5 + _t9);
        dest.put(destOffset + 5, _selfz * _t3 + _t8);
        dest.put(destOffset + 6, _selfz * _t5 + _t7);
        dest.put(destOffset + 7, _selfz * _t3 - _t8);
        dest.put(destOffset + 8, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.toMatrix3x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 12 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.toMatrix3x4(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.toMatrix3x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.toMatrix3x4_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toMatrix3x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return toMatrix3x4_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = java.lang.Math.fma(-_selfz, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t5, -_t6));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t5, _t7));
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, java.lang.Math.fma(_selfy, _t5, _t6));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 6, java.lang.Math.fma(_selfz, _t3, -_t8));
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, java.lang.Math.fma(_selfz, _t5, -_t7));
        dest.put(destOffset + 9, java.lang.Math.fma(_selfz, _t3, _t8));
        dest.put(destOffset + 10, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        dest.put(destOffset + 11, 0.0);
        return dest;
    }

    /** {@code toMatrix3x4_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toMatrix3x4_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfy;
        double _t2 = -_selfx;
        double _t3 = _selfy + _selfy;
        double _t4 = _selfz + _selfz;
        double _t5 = _selfx + _selfx;
        double _t6 = _selfw * _t4;
        double _t7 = _selfw * _t3;
        double _t8 = _selfw * _t5;
        double _t9 = 1.0 - _selfz * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, _selfy * _t5 - _t6);
        dest.put(destOffset + 2, _selfz * _t5 + _t7);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _selfy * _t5 + _t6);
        dest.put(destOffset + 5, _t2 * _t5 + _t9);
        dest.put(destOffset + 6, _selfz * _t3 - _t8);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, _selfz * _t5 - _t7);
        dest.put(destOffset + 9, _selfz * _t3 + _t8);
        dest.put(destOffset + 10, _t2 * _t5 + (_t0 * _t3 + 1.0));
        dest.put(destOffset + 11, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_unsafe(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        long _swingBase = UnsafeOpsHolder.U.getLong(swing, UnsafeCopy.BB_ADDRESS_OFFSET) + swingOffset * 8L;
        long _twistBase = UnsafeOpsHolder.U.getLong(twist, UnsafeCopy.BB_ADDRESS_OFFSET) + twistOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.decomposeSwingTwist_unsafe(_swingBase, _twistBase, _srcBase, axisX, axisY, axisZ);
        return swing;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_api(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (swing.hasArray() && swingOffset >= 0 && swingOffset <= swing.limit() - 4 && twist.hasArray() && twistOffset >= 0 && twistOffset <= twist.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.decomposeSwingTwist(swing.array(), swing.arrayOffset() + swingOffset, twist.array(), twist.arrayOffset() + twistOffset, src.array(), src.arrayOffset() + srcOffset, axisX, axisY, axisZ);
            return swing;
        }
        if (swing.order() == java.nio.ByteOrder.nativeOrder() && !swing.isReadOnly() && twist.order() == java.nio.ByteOrder.nativeOrder() && !twist.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.decomposeSwingTwist_api(java.lang.foreign.MemorySegment.ofBuffer(swing.duplicate().position(0)), swingOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(twist.duplicate().position(0)), twistOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, axisX, axisY, axisZ);
            return swing;
        }
        DoubleQuatOpsKernelsTypedBuffer.decomposeSwingTwist_apiGet(swing, swingOffset, twist, twistOffset, src, srcOffset, axisX, axisY, axisZ);
        return swing;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_apiGet(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSwingTwist_apiGet_fma(swing, swingOffset, twist, twistOffset, src, srcOffset, axisX, axisY, axisZ);
        return decomposeSwingTwist_apiGet_mulAdd(swing, swingOffset, twist, twistOffset, src, srcOffset, axisX, axisY, axisZ);
    }

    /** {@code decomposeSwingTwist_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_fma(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        swing.put(swingOffset, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        swing.put(swingOffset + 1, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        swing.put(swingOffset + 2, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        return decomposeSwingTwist_apiGet_fma_s7a564b09_1(swing, swingOffset, twist, twistOffset, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_fma_s7a564b09_1(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, double _selfw, double _t4, double _t8, double _t10, double _t11, double _t12) {
        swing.put(swingOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        twist.put(twistOffset, _t12);
        twist.put(twistOffset + 1, _t11);
        twist.put(twistOffset + 2, _t10);
        twist.put(twistOffset + 3, _t8);
        return swing;
    }

    /** {@code decomposeSwingTwist_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_mulAdd(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = axisZ * _selfz + (axisX * _selfx + axisY * _selfy);
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        swing.put(swingOffset, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        swing.put(swingOffset + 1, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        swing.put(swingOffset + 2, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        swing.put(swingOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        twist.put(twistOffset, _t12);
        twist.put(twistOffset + 1, _t11);
        twist.put(twistOffset + 2, _t10);
        twist.put(twistOffset + 3, _t8);
        return swing;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_unsafe(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        long _swingBase = UnsafeOpsHolder.U.getLong(swing, UnsafeCopy.BB_ADDRESS_OFFSET) + swingOffset * 8L;
        long _twistBase = UnsafeOpsHolder.U.getLong(twist, UnsafeCopy.BB_ADDRESS_OFFSET) + twistOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        DoubleQuatOpsKernelsAddress.decomposeSwingTwist_unsafe(_swingBase, _twistBase, _srcBase, _axisBase);
        return swing;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_api(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (swing.hasArray() && swingOffset >= 0 && swingOffset <= swing.limit() - 4 && twist.hasArray() && twistOffset >= 0 && twistOffset <= twist.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            DoubleQuatOps.decomposeSwingTwist(swing.array(), swing.arrayOffset() + swingOffset, twist.array(), twist.arrayOffset() + twistOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset);
            return swing;
        }
        if (swing.order() == java.nio.ByteOrder.nativeOrder() && !swing.isReadOnly() && twist.order() == java.nio.ByteOrder.nativeOrder() && !twist.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.decomposeSwingTwist_api(java.lang.foreign.MemorySegment.ofBuffer(swing.duplicate().position(0)), swingOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(twist.duplicate().position(0)), twistOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L);
            return swing;
        }
        DoubleQuatOpsKernelsTypedBuffer.decomposeSwingTwist_apiGet(swing, swingOffset, twist, twistOffset, src, srcOffset, axis, axisOffset);
        return swing;
    }

    public static java.nio.DoubleBuffer decomposeSwingTwist_apiGet(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSwingTwist_apiGet_fma(swing, swingOffset, twist, twistOffset, src, srcOffset, axis, axisOffset);
        return decomposeSwingTwist_apiGet_mulAdd(swing, swingOffset, twist, twistOffset, src, srcOffset, axis, axisOffset);
    }

    /** {@code decomposeSwingTwist_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_fma(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = _axisz * _t9;
        double _t11 = _axisy * _t9;
        double _t12 = _axisx * _t9;
        swing.put(swingOffset, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        swing.put(swingOffset + 1, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        swing.put(swingOffset + 2, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        return decomposeSwingTwist_apiGet_fma_s6911a95_1(swing, swingOffset, twist, twistOffset, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_fma_s6911a95_1(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, double _selfw, double _t4, double _t8, double _t10, double _t11, double _t12) {
        swing.put(swingOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        twist.put(twistOffset, _t12);
        twist.put(twistOffset + 1, _t11);
        twist.put(twistOffset + 2, _t10);
        twist.put(twistOffset + 3, _t8);
        return swing;
    }

    /** {@code decomposeSwingTwist_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_mulAdd(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _axisz * _selfz + (_axisx * _selfx + _axisy * _selfy);
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = _axisz * _t9;
        double _t11 = _axisy * _t9;
        double _t12 = _axisx * _t9;
        swing.put(swingOffset, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        swing.put(swingOffset + 1, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        swing.put(swingOffset + 2, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        return decomposeSwingTwist_apiGet_mulAdd_s80d6cae8_1(swing, swingOffset, twist, twistOffset, _selfw, _t4, _t8, _t10, _t11, _t12);
    }

    /** Piece 2 of {@code decomposeSwingTwist_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSwingTwist_apiGet_mulAdd_s80d6cae8_1(java.nio.DoubleBuffer swing, int swingOffset, java.nio.DoubleBuffer twist, int twistOffset, double _selfw, double _t4, double _t8, double _t10, double _t11, double _t12) {
        swing.put(swingOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        twist.put(twistOffset, _t12);
        twist.put(twistOffset + 1, _t11);
        twist.put(twistOffset + 2, _t10);
        twist.put(twistOffset + 3, _t8);
        return swing;
    }

    public static java.nio.DoubleBuffer getSwing_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        DoubleQuatOpsKernelsAddress.getSwing_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer getSwing_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getSwing(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getSwing_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, axisX, axisY, axisZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getSwing_apiGet(dest, destOffset, src, srcOffset, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer getSwing_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getSwing_apiGet_mulAdd(dest, destOffset, src, srcOffset, axisX, axisY, axisZ);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        dest.put(destOffset, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        dest.put(destOffset + 1, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        dest.put(destOffset + 2, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    /** {@code getSwing_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getSwing_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = axisZ * _selfz + (axisX * _selfx + axisY * _selfy);
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        dest.put(destOffset, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        dest.put(destOffset + 1, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        dest.put(destOffset + 2, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer getSwing_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        DoubleQuatOpsKernelsAddress.getSwing_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getSwing_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            DoubleQuatOps.getSwing(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getSwing_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getSwing_apiGet(dest, destOffset, src, srcOffset, axis, axisOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getSwing_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getSwing_apiGet_fma(dest, destOffset, src, srcOffset, axis, axisOffset);
        return getSwing_apiGet_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset);
    }

    /** {@code getSwing_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getSwing_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = _axisz * _t9;
        double _t11 = _axisy * _t9;
        double _t12 = _axisx * _t9;
        dest.put(destOffset, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(_selfx, _t8, -_selfw * _t12))));
        dest.put(destOffset + 1, java.lang.Math.fma(-_selfz, _t12, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(_selfy, _t8, -_selfw * _t11))));
        dest.put(destOffset + 2, java.lang.Math.fma(-_selfx, _t11, java.lang.Math.fma(_selfy, _t12, java.lang.Math.fma(_selfz, _t8, -_selfw * _t10))));
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    /** {@code getSwing_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getSwing_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _axisz * _selfz + (_axisx * _selfx + _axisy * _selfy);
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = _selfw * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = _axisz * _t9;
        double _t11 = _axisy * _t9;
        double _t12 = _axisx * _t9;
        dest.put(destOffset, _selfz * _t11 + (_selfx * _t8 - _selfw * _t12) - _selfy * _t10);
        dest.put(destOffset + 1, _selfx * _t10 + (_selfy * _t8 - _selfw * _t11) - _selfz * _t12);
        dest.put(destOffset + 2, _selfy * _t12 + (_selfz * _t8 - _selfw * _t10) - _selfx * _t11);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        DoubleQuatOpsKernelsAddress.getTwist_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getTwist(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getTwist_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, axisX, axisY, axisZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getTwist_apiGet(dest, destOffset, src, srcOffset, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_apiGet_mulAdd(dest, destOffset, src, srcOffset, axisX, axisY, axisZ);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(axisZ, src.get(srcOffset + 2), java.lang.Math.fma(axisX, src.get(srcOffset), axisY * src.get(srcOffset + 1)));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest.put(destOffset, axisX * _t7);
        dest.put(destOffset + 1, axisY * _t7);
        dest.put(destOffset + 2, axisZ * _t7);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? _selfw * _t5 : 1.0);
        return dest;
    }

    /** {@code getTwist_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getTwist_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double axisX, double axisY, double axisZ) {
        double _selfw = src.get(srcOffset + 3);
        double _t2 = axisZ * src.get(srcOffset + 2) + (axisX * src.get(srcOffset) + axisY * src.get(srcOffset + 1));
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest.put(destOffset, axisX * _t7);
        dest.put(destOffset + 1, axisY * _t7);
        dest.put(destOffset + 2, axisZ * _t7);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? _selfw * _t5 : 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        DoubleQuatOpsKernelsAddress.getTwist_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            DoubleQuatOps.getTwist(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getTwist_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getTwist_apiGet(dest, destOffset, src, srcOffset, axis, axisOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getTwist_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_apiGet_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(_axisz, src.get(srcOffset + 2), java.lang.Math.fma(_axisx, src.get(srcOffset), _axisy * src.get(srcOffset + 1)));
        double _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest.put(destOffset, _axisx * _t7);
        dest.put(destOffset + 1, _axisy * _t7);
        dest.put(destOffset + 2, _axisz * _t7);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? _selfw * _t5 : 1.0);
        return dest;
    }

    /** {@code getTwist_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getTwist_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _axisz * src.get(srcOffset + 2) + (_axisx * src.get(srcOffset) + _axisy * src.get(srcOffset + 1));
        double _t4 = _selfw * _selfw + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
        dest.put(destOffset, _axisx * _t7);
        dest.put(destOffset + 1, _axisy * _t7);
        dest.put(destOffset + 2, _axisz * _t7);
        dest.put(destOffset + 3, _t4 > 1.0E-30 ? _selfw * _t5 : 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_unsafe(java.nio.DoubleBuffer dest, int destOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeIdentity_unsafe(_destBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_api(java.nio.DoubleBuffer dest, int destOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeIdentity(dest.array(), dest.arrayOffset() + destOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeIdentity_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeIdentity_apiGet(dest, destOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_apiGet(java.nio.DoubleBuffer dest, int destOffset) {
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeZero_unsafe(java.nio.DoubleBuffer dest, int destOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeZero_unsafe(_destBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeZero_api(java.nio.DoubleBuffer dest, int destOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeZero(dest.array(), dest.arrayOffset() + destOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeZero_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeZero_apiGet(dest, destOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeZero_apiGet(java.nio.DoubleBuffer dest, int destOffset) {
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.lerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lerp_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            dest.put(destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.put(destOffset + 1, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            dest.put(destOffset + 2, java.lang.Math.fma(t, otherZ - _selfz, _selfz));
            dest.put(destOffset + 3, java.lang.Math.fma(t, otherW - _selfw, _selfw));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            dest.put(destOffset, t * (otherX - _selfx) + _selfx);
            dest.put(destOffset + 1, t * (otherY - _selfy) + _selfy);
            dest.put(destOffset + 2, t * (otherZ - _selfz) + _selfz);
            dest.put(destOffset + 3, t * (otherW - _selfw) + _selfw);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer lerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.lerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lerp_apiGet(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lerp_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(t, other.get(otherOffset) - _selfx, _selfx));
        dest.put(destOffset + 1, java.lang.Math.fma(t, _othery - _selfy, _selfy));
        dest.put(destOffset + 2, java.lang.Math.fma(t, _otherz - _selfz, _selfz));
        dest.put(destOffset + 3, java.lang.Math.fma(t, _otherw - _selfw, _selfw));
        return dest;
    }

    /** {@code lerp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lerp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, t * (other.get(otherOffset) - _selfx) + _selfx);
        dest.put(destOffset + 1, t * (_othery - _selfy) + _selfy);
        dest.put(destOffset + 2, t * (_otherz - _selfz) + _selfz);
        dest.put(destOffset + 3, t * (_otherw - _selfw) + _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.nlerp_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.nlerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.nlerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.nlerp_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(alpha, targetW, src.get(srcOffset + 3) * _t0);
        double _t6 = java.lang.Math.fma(alpha, targetZ, src.get(srcOffset + 2) * _t0);
        double _t7 = java.lang.Math.fma(alpha, targetX, src.get(srcOffset) * _t0);
        double _t8 = java.lang.Math.fma(alpha, targetY, src.get(srcOffset + 1) * _t0);
        double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest.put(destOffset, _t7 * _t13);
            dest.put(destOffset + 1, _t8 * _t13);
            dest.put(destOffset + 2, _t6 * _t13);
            dest.put(destOffset + 3, _t5 * _t13);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    /** {@code nlerp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer nlerp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _t0 = 1.0 - alpha;
        double _t5 = alpha * targetW + src.get(srcOffset + 3) * _t0;
        double _t6 = alpha * targetZ + src.get(srcOffset + 2) * _t0;
        double _t7 = alpha * targetX + src.get(srcOffset) * _t0;
        double _t8 = alpha * targetY + src.get(srcOffset + 1) * _t0;
        double _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest.put(destOffset, _t7 * _t13);
            dest.put(destOffset + 1, _t8 * _t13);
            dest.put(destOffset + 2, _t6 * _t13);
            dest.put(destOffset + 3, _t5 * _t13);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.nlerp_unsafe(_destBase, _srcBase, _targetBase, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.nlerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.nlerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.nlerp_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerp_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(alpha, target.get(targetOffset + 3), src.get(srcOffset + 3) * _t0);
        double _t6 = java.lang.Math.fma(alpha, target.get(targetOffset + 2), src.get(srcOffset + 2) * _t0);
        double _t7 = java.lang.Math.fma(alpha, target.get(targetOffset), src.get(srcOffset) * _t0);
        double _t8 = java.lang.Math.fma(alpha, target.get(targetOffset + 1), src.get(srcOffset + 1) * _t0);
        double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest.put(destOffset, _t7 * _t13);
            dest.put(destOffset + 1, _t8 * _t13);
            dest.put(destOffset + 2, _t6 * _t13);
            dest.put(destOffset + 3, _t5 * _t13);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    /** {@code nlerp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer nlerp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _t0 = 1.0 - alpha;
        double _t5 = alpha * target.get(targetOffset + 3) + src.get(srcOffset + 3) * _t0;
        double _t6 = alpha * target.get(targetOffset + 2) + src.get(srcOffset + 2) * _t0;
        double _t7 = alpha * target.get(targetOffset) + src.get(srcOffset) * _t0;
        double _t8 = alpha * target.get(targetOffset + 1) + src.get(srcOffset + 1) * _t0;
        double _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            dest.put(destOffset, _t7 * _t13);
            dest.put(destOffset + 1, _t8 * _t13);
            dest.put(destOffset + 2, _t6 * _t13);
            dest.put(destOffset + 3, _t5 * _t13);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.nlerpShortest_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.nlerpShortest(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.nlerpShortest_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.nlerpShortest_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY))) < 0.0 ? -alpha : alpha;
        double _t10 = java.lang.Math.fma(_selfw, _t0, targetW * _t5);
        double _t11 = java.lang.Math.fma(_selfz, _t0, targetZ * _t5);
        double _t12 = java.lang.Math.fma(_selfx, _t0, targetX * _t5);
        double _t13 = java.lang.Math.fma(_selfy, _t0, targetY * _t5);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            dest.put(destOffset, _t12 * _t18);
            dest.put(destOffset + 1, _t13 * _t18);
            dest.put(destOffset + 2, _t11 * _t18);
            dest.put(destOffset + 3, _t10 * _t18);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    /** {@code nlerpShortest_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer nlerpShortest_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t5 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY)) < 0.0 ? -alpha : alpha;
        double _t10 = _selfw * _t0 + targetW * _t5;
        double _t11 = _selfz * _t0 + targetZ * _t5;
        double _t12 = _selfx * _t0 + targetX * _t5;
        double _t13 = _selfy * _t0 + targetY * _t5;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            dest.put(destOffset, _t12 * _t18);
            dest.put(destOffset + 1, _t13 * _t18);
            dest.put(destOffset + 2, _t11 * _t18);
            dest.put(destOffset + 3, _t10 * _t18);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.nlerpShortest_unsafe(_destBase, _srcBase, _targetBase, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.nlerpShortest(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.nlerpShortest_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.nlerpShortest_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer nlerpShortest_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return nlerpShortest_apiGet_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return nlerpShortest_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    /** {@code nlerpShortest_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer nlerpShortest_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety))) < 0.0 ? -alpha : alpha;
        double _t10 = java.lang.Math.fma(_selfw, _t0, _targetw * _t5);
        double _t11 = java.lang.Math.fma(_selfz, _t0, _targetz * _t5);
        double _t12 = java.lang.Math.fma(_selfx, _t0, _targetx * _t5);
        double _t13 = java.lang.Math.fma(_selfy, _t0, _targety * _t5);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return nlerpShortest_apiGet_fma_sf85e5cc4_1(dest, destOffset, _t10, _t11, _t12, _t13, _t17, 1.0 / java.lang.Math.sqrt(_t17));
    }

    /** Piece 2 of {@code nlerpShortest_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer nlerpShortest_apiGet_fma_sf85e5cc4_1(java.nio.DoubleBuffer dest, int destOffset, double _t10, double _t11, double _t12, double _t13, double _t17, double _t18) {
        if (_t17 != 0.0) {
            dest.put(destOffset, _t12 * _t18);
            dest.put(destOffset + 1, _t13 * _t18);
            dest.put(destOffset + 2, _t11 * _t18);
            dest.put(destOffset + 3, _t10 * _t18);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    /** {@code nlerpShortest_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer nlerpShortest_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t5 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety)) < 0.0 ? -alpha : alpha;
        double _t10 = _selfw * _t0 + _targetw * _t5;
        double _t11 = _selfz * _t0 + _targetz * _t5;
        double _t12 = _selfx * _t0 + _targetx * _t5;
        double _t13 = _selfy * _t0 + _targety * _t5;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            dest.put(destOffset, _t12 * _t18);
            dest.put(destOffset + 1, _t13 * _t18);
            dest.put(destOffset + 2, _t11 * _t18);
            dest.put(destOffset + 3, _t10 * _t18);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.slerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerp_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_apiGet_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return slerp_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    /** {@code slerp_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _selfw + targetW;
        double _t3 = _selfz + targetZ;
        double _t4 = _selfx + targetX;
        double _t5 = _selfy + targetY;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t10, 1.0), _t22, Math.cosWithSin(_t14));
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t25, targetX * _t26));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t25, targetY * _t26));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t25, targetZ * _t26));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t25, targetW * _t26));
        return dest;
    }

    /** {@code slerp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _selfw + targetW;
        double _t3 = _selfz + targetZ;
        double _t4 = _selfx + targetX;
        double _t5 = _selfy + targetY;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = (1.0 - 0.5 * _t10) * _t22 + Math.cosWithSin(_t14);
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest.put(destOffset, _selfx * _t25 + targetX * _t26);
        dest.put(destOffset + 1, _selfy * _t25 + targetY * _t26);
        dest.put(destOffset + 2, _selfz * _t25 + targetZ * _t26);
        dest.put(destOffset + 3, _selfw * _t25 + targetW * _t26);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_api(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    public static java.nio.DoubleBuffer slerp_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.slerp_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerp_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t13, targetX * _t14));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t13, targetY * _t14));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t13, targetZ * _t14));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t13, targetW * _t14));
        return dest;
    }

    /** {@code slerp_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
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
        dest.put(destOffset, _selfx * _t13 + targetX * _t14);
        dest.put(destOffset + 1, _selfy * _t13 + targetY * _t14);
        dest.put(destOffset + 2, _selfz * _t13 + targetZ * _t14);
        dest.put(destOffset + 3, _selfw * _t13 + targetW * _t14);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, _targetBase, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.slerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerp_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_apiGet_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerp_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    /** {@code slerp_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t2 = _selfw + _targetw;
        double _t3 = _selfz + _targetz;
        double _t4 = _selfx + _targetx;
        double _t5 = _selfy + _targety;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t10, 1.0), _t22, Math.cosWithSin(_t14));
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t25, _targetx * _t26));
        return slerp_apiGet_fma_s7c08cd5d_1(dest, destOffset, _selfy, _selfz, _selfw, _targety, _targetz, _targetw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_fma_s7c08cd5d_1(java.nio.DoubleBuffer dest, int destOffset, double _selfy, double _selfz, double _selfw, double _targety, double _targetz, double _targetw, double _t25, double _t26) {
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t25, _targety * _t26));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t25, _targetz * _t26));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t25, _targetw * _t26));
        return dest;
    }

    /** {@code slerp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t2 = _selfw + _targetw;
        double _t3 = _selfz + _targetz;
        double _t4 = _selfx + _targetx;
        double _t5 = _selfy + _targety;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = (1.0 - 0.5 * _t10) * _t22 + Math.cosWithSin(_t14);
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        dest.put(destOffset, _selfx * _t25 + _targetx * _t26);
        return slerp_apiGet_mulAdd_s47c6f8c8_1(dest, destOffset, _selfy, _selfz, _selfw, _targety, _targetz, _targetw, _t25, _t26);
    }

    /** Piece 2 of {@code slerp_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer slerp_apiGet_mulAdd_s47c6f8c8_1(java.nio.DoubleBuffer dest, int destOffset, double _selfy, double _selfz, double _selfw, double _targety, double _targetz, double _targetw, double _t25, double _t26) {
        dest.put(destOffset + 1, _selfy * _t25 + _targety * _t26);
        dest.put(destOffset + 2, _selfz * _t25 + _targetz * _t26);
        dest.put(destOffset + 3, _selfw * _t25 + _targetw * _t26);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && target.isDirect() && target.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_api(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static java.nio.DoubleBuffer slerp_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, _targetBase, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOpsKernelsArray.slerp_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerp_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerp_degenerate_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerp_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t13, _targetx * _t14));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t13, _targety * _t14));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t13, _targetz * _t14));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t13, _targetw * _t14));
        return dest;
    }

    /** {@code slerp_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerp_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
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
        dest.put(destOffset, _selfx * _t13 + _targetx * _t14);
        dest.put(destOffset + 1, _selfy * _t13 + _targety * _t14);
        dest.put(destOffset + 2, _selfz * _t13 + _targetz * _t14);
        dest.put(destOffset + 3, _selfw * _t13 + _targetw * _t14);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerpShortest_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.slerpShortest(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerpShortest_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerpShortest_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerpShortest_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t4 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY)));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = java.lang.Math.fma(_selfx, _t13, targetX * _t14);
        double _t20 = java.lang.Math.fma(_selfw, _t13, targetW * _t14);
        double _t21 = java.lang.Math.fma(_selfz, _t13, targetZ * _t14);
        double _t22 = java.lang.Math.fma(_selfy, _t13, targetY * _t14);
        double _t27 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t19, _t19, _t22 * _t22))));
        dest.put(destOffset, _t19 * _t27);
        dest.put(destOffset + 1, _t22 * _t27);
        dest.put(destOffset + 2, _t21 * _t27);
        dest.put(destOffset + 3, _t20 * _t27);
        return dest;
    }

    /** {@code slerpShortest_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerpShortest_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t4 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = _selfx * _t13 + targetX * _t14;
        double _t20 = _selfw * _t13 + targetW * _t14;
        double _t21 = _selfz * _t13 + targetZ * _t14;
        double _t22 = _selfy * _t13 + targetY * _t14;
        double _t27 = 1.0 / java.lang.Math.sqrt(_t20 * _t20 + (_t21 * _t21 + (_t19 * _t19 + _t22 * _t22)));
        dest.put(destOffset, _t19 * _t27);
        dest.put(destOffset + 1, _t22 * _t27);
        dest.put(destOffset + 2, _t21 * _t27);
        dest.put(destOffset + 3, _t20 * _t27);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.slerpShortest_unsafe(_destBase, _srcBase, _targetBase, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.slerpShortest(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, alpha);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.slerpShortest_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, alpha);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.slerpShortest_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return dest;
    }

    public static java.nio.DoubleBuffer slerpShortest_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerpShortest_apiGet_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerpShortest_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    /** {@code slerpShortest_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerpShortest_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t4 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety)));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = java.lang.Math.fma(_selfx, _t13, _targetx * _t14);
        double _t20 = java.lang.Math.fma(_selfw, _t13, _targetw * _t14);
        double _t21 = java.lang.Math.fma(_selfz, _t13, _targetz * _t14);
        double _t22 = java.lang.Math.fma(_selfy, _t13, _targety * _t14);
        return slerpShortest_apiGet_fma_saa12e003_1(dest, destOffset, _t19, _t20, _t21, _t22, 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t19, _t19, _t22 * _t22)))));
    }

    /** Piece 2 of {@code slerpShortest_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer slerpShortest_apiGet_fma_saa12e003_1(java.nio.DoubleBuffer dest, int destOffset, double _t19, double _t20, double _t21, double _t22, double _t27) {
        dest.put(destOffset, _t19 * _t27);
        dest.put(destOffset + 1, _t22 * _t27);
        dest.put(destOffset + 2, _t21 * _t27);
        dest.put(destOffset + 3, _t20 * _t27);
        return dest;
    }

    /** {@code slerpShortest_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer slerpShortest_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double alpha) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - alpha;
        double _t4 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = _selfx * _t13 + _targetx * _t14;
        double _t20 = _selfw * _t13 + _targetw * _t14;
        double _t21 = _selfz * _t13 + _targetz * _t14;
        double _t22 = _selfy * _t13 + _targety * _t14;
        return slerpShortest_apiGet_mulAdd_sa029fa8e_1(dest, destOffset, _t19, _t20, _t21, _t22, 1.0 / java.lang.Math.sqrt(_t20 * _t20 + (_t21 * _t21 + (_t19 * _t19 + _t22 * _t22))));
    }

    /** Piece 2 of {@code slerpShortest_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer slerpShortest_apiGet_mulAdd_sa029fa8e_1(java.nio.DoubleBuffer dest, int destOffset, double _t19, double _t20, double _t21, double _t22, double _t27) {
        dest.put(destOffset, _t19 * _t27);
        dest.put(destOffset + 1, _t22 * _t27);
        dest.put(destOffset + 2, _t21 * _t27);
        dest.put(destOffset + 3, _t20 * _t27);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.squad_unsafe(_destBase, _srcBase, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.squad(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.squad_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.squad_apiGet(dest, destOffset, src, srcOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return squad_apiGet_fma(dest, destOffset, src, srcOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        return squad_apiGet_mulAdd(dest, destOffset, src, srcOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
    }

    /** {@code squad_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        double _t0 = 1.0 - t;
        double _t2 = control0W + control1W;
        double _t3 = control0Z + control1Z;
        double _t4 = control0X + control1X;
        double _t5 = control0Y + control1Y;
        double _t6 = Math.min(t, _t0);
        double _t20 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t24 = 4.0 - _t20;
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        return squad_apiGet_fma_sea3f66e4_1(dest, destOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t6, _t38, _t44, _t48, _t38 > 2.0E-14 ? java.lang.Math.fma(java.lang.Math.fma(-0.5, _t20, 1.0), _t48, Math.cosWithSin(_t30)) : 1.0 - _t44, _selfx, _selfy, _selfz, _selfw, _selfw + targetW, _selfz + targetZ, _selfx + targetX, _selfy + targetY, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma_sea3f66e4_1(java.nio.DoubleBuffer dest, int destOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, double _t6, double _t38, double _t44, double _t48, double _t54, double _selfx, double _selfy, double _selfz, double _selfw, double _t7, double _t8, double _t9, double _t10, double _t11) {
        double _t21 = Math.min(4.0, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10))));
        double _t25 = 4.0 - _t21;
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52 = _t38 > 2.0E-14 ? _t48 : _t44;
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t21, 1.0), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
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
        return squad_apiGet_fma_sea3f66e4_2(dest, destOffset, _t11, java.lang.Math.fma(control0X, _t56, control1X * _t57), java.lang.Math.fma(control0W, _t56, control1W * _t57), java.lang.Math.fma(_selfw, _t58, targetW * _t59), java.lang.Math.fma(control0Z, _t56, control1Z * _t57), java.lang.Math.fma(_selfz, _t58, targetZ * _t59), java.lang.Math.fma(_selfx, _t58, targetX * _t59), java.lang.Math.fma(control0Y, _t56, control1Y * _t57), java.lang.Math.fma(_selfy, _t58, targetY * _t59));
    }

    /** Piece 3 of {@code squad_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma_sea3f66e4_2(java.nio.DoubleBuffer dest, int destOffset, double _t11, double _t68, double _t69, double _t70, double _t71, double _t72, double _t73, double _t74, double _t75) {
        double _t76 = _t69 + _t70;
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        double _t96 = _t84 > _t86 ? _t11 : 0.0;
        double _t98 = 2.0 / _t93 * Math.sinWithCos(_t89);
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t84, 1.0), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        dest.put(destOffset, java.lang.Math.fma(_t68, _t100, _t73 * _t101));
        dest.put(destOffset + 1, java.lang.Math.fma(_t74, _t100, _t75 * _t101));
        dest.put(destOffset + 2, java.lang.Math.fma(_t71, _t100, _t72 * _t101));
        dest.put(destOffset + 3, java.lang.Math.fma(_t69, _t100, _t70 * _t101));
        return dest;
    }

    /** {@code squad_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        double _t0 = 1.0 - t;
        double _t2 = control0W + control1W;
        double _t3 = control0Z + control1Z;
        double _t4 = control0X + control1X;
        double _t5 = control0Y + control1Y;
        double _t6 = Math.min(t, _t0);
        double _t20 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t24 = 4.0 - _t20;
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        return squad_apiGet_mulAdd_sfc4ce745_1(dest, destOffset, control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t6, _t38, _t44, _t48, _t38 > 2.0E-14 ? (1.0 - 0.5 * _t20) * _t48 + Math.cosWithSin(_t30) : 1.0 - _t44, _selfx, _selfy, _selfz, _selfw, _selfw + targetW, _selfz + targetZ, _selfx + targetX, _selfy + targetY, _t0 * (t + t));
    }

    /** Piece 2 of {@code squad_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd_sfc4ce745_1(java.nio.DoubleBuffer dest, int destOffset, double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, double _t6, double _t38, double _t44, double _t48, double _t54, double _selfx, double _selfy, double _selfz, double _selfw, double _t7, double _t8, double _t9, double _t10, double _t11) {
        double _t21 = Math.min(4.0, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10)));
        double _t25 = 4.0 - _t21;
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52 = _t38 > 2.0E-14 ? _t48 : _t44;
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = (1.0 - 0.5 * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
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
        double _t69 = control0W * _t56 + control1W * _t57;
        double _t70 = _selfw * _t58 + targetW * _t59;
        return squad_apiGet_mulAdd_sfc4ce745_2(dest, destOffset, _t11, control0X * _t56 + control1X * _t57, _t69, _t70, control0Z * _t56 + control1Z * _t57, _selfz * _t58 + targetZ * _t59, _selfx * _t58 + targetX * _t59, control0Y * _t56 + control1Y * _t57, _selfy * _t58 + targetY * _t59, _t69 + _t70);
    }

    /** Piece 3 of {@code squad_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd_sfc4ce745_2(java.nio.DoubleBuffer dest, int destOffset, double _t11, double _t68, double _t69, double _t70, double _t71, double _t72, double _t73, double _t74, double _t75, double _t76) {
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        double _t96 = _t84 > _t86 ? _t11 : 0.0;
        double _t98 = 2.0 / _t93 * Math.sinWithCos(_t89);
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = (1.0 - 0.5 * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        dest.put(destOffset, _t68 * _t100 + _t73 * _t101);
        dest.put(destOffset + 1, _t74 * _t100 + _t75 * _t101);
        dest.put(destOffset + 2, _t71 * _t100 + _t72 * _t101);
        dest.put(destOffset + 3, _t69 * _t100 + _t70 * _t101);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _control0Base = UnsafeOpsHolder.U.getLong(control0, UnsafeCopy.BB_ADDRESS_OFFSET) + control0Offset * 8L;
        long _control1Base = UnsafeOpsHolder.U.getLong(control1, UnsafeCopy.BB_ADDRESS_OFFSET) + control1Offset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.squad_unsafe(_destBase, _srcBase, _control0Base, _control1Base, _targetBase, t);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && control0.hasArray() && control0Offset >= 0 && control0Offset <= control0.limit() - 4 && control1.hasArray() && control1Offset >= 0 && control1Offset <= control1.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.squad(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, control0.array(), control0.arrayOffset() + control0Offset, control1.array(), control1.arrayOffset() + control1Offset, target.array(), target.arrayOffset() + targetOffset, t);
            return dest;
        }
        return squad_api_s490cbc22_1(dest, destOffset, src, srcOffset, control0, control0Offset, control1, control1Offset, target, targetOffset, t);
    }

    /** Piece 2 of {@code squad_api}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_api_s490cbc22_1(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && control0.order() == java.nio.ByteOrder.nativeOrder() && control1.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.squad_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(control0.duplicate().position(0)), control0Offset * 8L, java.lang.foreign.MemorySegment.ofBuffer(control1.duplicate().position(0)), control1Offset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.squad_apiGet(dest, destOffset, src, srcOffset, control0, control0Offset, control1, control1Offset, target, targetOffset, t);
        return dest;
    }

    public static java.nio.DoubleBuffer squad_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return squad_apiGet_fma(dest, destOffset, src, srcOffset, control0, control0Offset, control1, control1Offset, target, targetOffset, t);
        return squad_apiGet_mulAdd(dest, destOffset, src, srcOffset, control0, control0Offset, control1, control1Offset, target, targetOffset, t);
    }

    /** {@code squad_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _control0x = control0.get(control0Offset);
        double _control0y = control0.get(control0Offset + 1);
        double _control0z = control0.get(control0Offset + 2);
        double _control0w = control0.get(control0Offset + 3);
        double _control1x = control1.get(control1Offset);
        double _control1y = control1.get(control1Offset + 1);
        double _control1z = control1.get(control1Offset + 2);
        double _control1w = control1.get(control1Offset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - t;
        double _t2 = _control0w + _control1w;
        double _t3 = _control0z + _control1z;
        double _t4 = _control0x + _control1x;
        double _t5 = _control0y + _control1y;
        return squad_apiGet_fma_s4ca8c9d3_1(dest, destOffset, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, Math.min(t, _t0), _selfw + _targetw, _selfz + _targetz, _selfx + _targetx, _selfy + _targety, _t0 * (t + t), Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5)))));
    }

    /** Piece 2 of {@code squad_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma_s4ca8c9d3_1(java.nio.DoubleBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _selfw, double _control0x, double _control0y, double _control0z, double _control0w, double _control1x, double _control1y, double _control1z, double _control1w, double _targetx, double _targety, double _targetz, double _targetw, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t20) {
        double _t21 = Math.min(4.0, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10))));
        double _t24 = 4.0 - _t20;
        double _t25 = 4.0 - _t21;
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52, _t54;
        if (_t38 > 2.0E-14) {
            _t52 = _t48;
            _t54 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t20, 1.0), _t48, Math.cosWithSin(_t30));
        } else {
            _t52 = _t44;
            _t54 = 1.0 - _t44;
        }
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t21, 1.0), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        return squad_apiGet_fma_s4ca8c9d3_2(dest, destOffset, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _t11, _t52, _t54, _t53, _t55);
    }

    /** Piece 3 of {@code squad_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma_s4ca8c9d3_2(java.nio.DoubleBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _selfw, double _control0x, double _control0y, double _control0z, double _control0w, double _control1x, double _control1y, double _control1z, double _control1w, double _targetx, double _targety, double _targetz, double _targetw, double _t11, double _t52, double _t54, double _t53, double _t55) {
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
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
        double _t68 = java.lang.Math.fma(_control0x, _t56, _control1x * _t57);
        double _t69 = java.lang.Math.fma(_control0w, _t56, _control1w * _t57);
        double _t70 = java.lang.Math.fma(_selfw, _t58, _targetw * _t59);
        double _t71 = java.lang.Math.fma(_control0z, _t56, _control1z * _t57);
        double _t72 = java.lang.Math.fma(_selfz, _t58, _targetz * _t59);
        double _t73 = java.lang.Math.fma(_selfx, _t58, _targetx * _t59);
        double _t74 = java.lang.Math.fma(_control0y, _t56, _control1y * _t57);
        double _t75 = java.lang.Math.fma(_selfy, _t58, _targety * _t59);
        double _t76 = _t69 + _t70;
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        return squad_apiGet_fma_s4ca8c9d3_3(dest, destOffset, _t68, _t69, _t70, _t71, _t72, _t73, _t74, _t75, _t84, _t89, _t93, _t84 > _t86 ? _t11 : 0.0, 2.0 / _t93 * Math.sinWithCos(_t89));
    }

    /** Piece 4 of {@code squad_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_fma_s4ca8c9d3_3(java.nio.DoubleBuffer dest, int destOffset, double _t68, double _t69, double _t70, double _t71, double _t72, double _t73, double _t74, double _t75, double _t84, double _t89, double _t93, double _t96, double _t98) {
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t84, 1.0), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        dest.put(destOffset, java.lang.Math.fma(_t68, _t100, _t73 * _t101));
        dest.put(destOffset + 1, java.lang.Math.fma(_t74, _t100, _t75 * _t101));
        dest.put(destOffset + 2, java.lang.Math.fma(_t71, _t100, _t72 * _t101));
        dest.put(destOffset + 3, java.lang.Math.fma(_t69, _t100, _t70 * _t101));
        return dest;
    }

    /** {@code squad_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer control0, int control0Offset, java.nio.DoubleBuffer control1, int control1Offset, java.nio.DoubleBuffer target, int targetOffset, double t) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _control0x = control0.get(control0Offset);
        double _control0y = control0.get(control0Offset + 1);
        double _control0z = control0.get(control0Offset + 2);
        double _control0w = control0.get(control0Offset + 3);
        double _control1x = control1.get(control1Offset);
        double _control1y = control1.get(control1Offset + 1);
        double _control1z = control1.get(control1Offset + 2);
        double _control1w = control1.get(control1Offset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t0 = 1.0 - t;
        double _t2 = _control0w + _control1w;
        double _t3 = _control0z + _control1z;
        double _t4 = _control0x + _control1x;
        double _t5 = _control0y + _control1y;
        return squad_apiGet_mulAdd_s6a2e10fe_1(dest, destOffset, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, Math.min(t, _t0), _selfw + _targetw, _selfz + _targetz, _selfx + _targetx, _selfy + _targety, _t0 * (t + t), Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5))));
    }

    /** Piece 2 of {@code squad_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd_s6a2e10fe_1(java.nio.DoubleBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _selfw, double _control0x, double _control0y, double _control0z, double _control0w, double _control1x, double _control1y, double _control1z, double _control1w, double _targetx, double _targety, double _targetz, double _targetw, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t20) {
        double _t21 = Math.min(4.0, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10)));
        double _t24 = 4.0 - _t20;
        double _t25 = 4.0 - _t21;
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52, _t54;
        if (_t38 > 2.0E-14) {
            _t52 = _t48;
            _t54 = (1.0 - 0.5 * _t20) * _t48 + Math.cosWithSin(_t30);
        } else {
            _t52 = _t44;
            _t54 = 1.0 - _t44;
        }
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = (1.0 - 0.5 * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        return squad_apiGet_mulAdd_s6a2e10fe_2(dest, destOffset, t, _selfx, _selfy, _selfz, _selfw, _control0x, _control0y, _control0z, _control0w, _control1x, _control1y, _control1z, _control1w, _targetx, _targety, _targetz, _targetw, _t11, _t52, _t54, _t53, _t55);
    }

    /** Piece 3 of {@code squad_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd_s6a2e10fe_2(java.nio.DoubleBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _selfw, double _control0x, double _control0y, double _control0z, double _control0w, double _control1x, double _control1y, double _control1z, double _control1w, double _targetx, double _targety, double _targetz, double _targetw, double _t11, double _t52, double _t54, double _t53, double _t55) {
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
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
        double _t68 = _control0x * _t56 + _control1x * _t57;
        double _t69 = _control0w * _t56 + _control1w * _t57;
        double _t70 = _selfw * _t58 + _targetw * _t59;
        double _t71 = _control0z * _t56 + _control1z * _t57;
        double _t72 = _selfz * _t58 + _targetz * _t59;
        double _t73 = _selfx * _t58 + _targetx * _t59;
        double _t74 = _control0y * _t56 + _control1y * _t57;
        double _t75 = _selfy * _t58 + _targety * _t59;
        double _t76 = _t69 + _t70;
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        return squad_apiGet_mulAdd_s6a2e10fe_3(dest, destOffset, _t68, _t69, _t70, _t71, _t72, _t73, _t74, _t75, _t84, _t89, _t93, _t84 > _t86 ? _t11 : 0.0, 2.0 / _t93 * Math.sinWithCos(_t89));
    }

    /** Piece 4 of {@code squad_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer squad_apiGet_mulAdd_s6a2e10fe_3(java.nio.DoubleBuffer dest, int destOffset, double _t68, double _t69, double _t70, double _t71, double _t72, double _t73, double _t74, double _t75, double _t84, double _t89, double _t93, double _t96, double _t98) {
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = (1.0 - 0.5 * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        dest.put(destOffset, _t68 * _t100 + _t73 * _t101);
        dest.put(destOffset + 1, _t74 * _t100 + _t75 * _t101);
        dest.put(destOffset + 2, _t71 * _t100 + _t72 * _t101);
        dest.put(destOffset + 3, _t69 * _t100 + _t70 * _t101);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.mul_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.mul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.mul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.mul_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_apiGet_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherZ, _selfy, -(otherY * _selfz)));
        dest.put(destOffset + 1, java.lang.Math.fma(otherX, _selfz, otherW * _selfy) + java.lang.Math.fma(otherY, _selfw, otherZ * -_selfx));
        dest.put(destOffset + 2, java.lang.Math.fma(otherY, _selfx, otherZ * _selfw) + java.lang.Math.fma(otherW, _selfz, -(otherX * _selfy)));
        dest.put(destOffset + 3, java.lang.Math.fma(otherW, _selfw, otherX * -_selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz));
        return dest;
    }

    /** {@code mul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, otherX * _selfw + otherW * _selfx + (otherZ * _selfy - otherY * _selfz));
        dest.put(destOffset + 1, otherX * _selfz + otherW * _selfy + (otherY * _selfw - otherZ * _selfx));
        dest.put(destOffset + 2, otherY * _selfx + otherZ * _selfw + (otherW * _selfz - otherX * _selfy));
        dest.put(destOffset + 3, otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz));
        return dest;
    }

    public static java.nio.DoubleBuffer mul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.mul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.mul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.mul_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_otherz, _selfy, -(_othery * _selfz)));
        dest.put(destOffset + 1, java.lang.Math.fma(_otherx, _selfz, _otherw * _selfy) + java.lang.Math.fma(_othery, _selfw, _otherz * -_selfx));
        dest.put(destOffset + 2, java.lang.Math.fma(_othery, _selfx, _otherz * _selfw) + java.lang.Math.fma(_otherw, _selfz, -(_otherx * _selfy)));
        dest.put(destOffset + 3, java.lang.Math.fma(_otherw, _selfw, _otherx * -_selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz));
        return dest;
    }

    /** {@code mul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, _otherx * _selfw + _otherw * _selfx + (_otherz * _selfy - _othery * _selfz));
        dest.put(destOffset + 1, _otherx * _selfz + _otherw * _selfy + (_othery * _selfw - _otherz * _selfx));
        dest.put(destOffset + 2, _othery * _selfx + _otherz * _selfw + (_otherw * _selfz - _otherx * _selfy));
        dest.put(destOffset + 3, _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz));
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.preMul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.preMul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.preMul_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_apiGet_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(otherX, _selfw, otherW * _selfx) + java.lang.Math.fma(otherY, _selfz, -(otherZ * _selfy)));
        dest.put(destOffset + 1, java.lang.Math.fma(otherY, _selfw, otherZ * _selfx) + java.lang.Math.fma(otherW, _selfy, -otherX * _selfz));
        dest.put(destOffset + 2, java.lang.Math.fma(otherX, _selfy, otherW * _selfz) + java.lang.Math.fma(otherZ, _selfw, -(otherY * _selfx)));
        dest.put(destOffset + 3, java.lang.Math.fma(otherW, _selfw, -otherX * _selfx) - java.lang.Math.fma(otherY, _selfy, otherZ * _selfz));
        return dest;
    }

    /** {@code preMul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preMul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, otherX * _selfw + otherW * _selfx + (otherY * _selfz - otherZ * _selfy));
        dest.put(destOffset + 1, otherY * _selfw + otherZ * _selfx + (otherW * _selfy - otherX * _selfz));
        dest.put(destOffset + 2, otherX * _selfy + otherW * _selfz + (otherZ * _selfw - otherY * _selfx));
        dest.put(destOffset + 3, otherW * _selfw - otherX * _selfx - (otherY * _selfy + otherZ * _selfz));
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.preMul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.preMul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.preMul_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(_otherx, _selfw, _otherw * _selfx) + java.lang.Math.fma(_othery, _selfz, -(_otherz * _selfy)));
        dest.put(destOffset + 1, java.lang.Math.fma(_othery, _selfw, _otherz * _selfx) + java.lang.Math.fma(_otherw, _selfy, -_otherx * _selfz));
        dest.put(destOffset + 2, java.lang.Math.fma(_otherx, _selfy, _otherw * _selfz) + java.lang.Math.fma(_otherz, _selfw, -(_othery * _selfx)));
        dest.put(destOffset + 3, java.lang.Math.fma(_otherw, _selfw, -_otherx * _selfx) - java.lang.Math.fma(_othery, _selfy, _otherz * _selfz));
        return dest;
    }

    /** {@code preMul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preMul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        dest.put(destOffset, _otherx * _selfw + _otherw * _selfx + (_othery * _selfz - _otherz * _selfy));
        dest.put(destOffset + 1, _othery * _selfw + _otherz * _selfx + (_otherw * _selfy - _otherx * _selfz));
        dest.put(destOffset + 2, _otherx * _selfy + _otherw * _selfz + (_otherz * _selfw - _othery * _selfx));
        dest.put(destOffset + 3, _otherw * _selfw - _otherx * _selfx - (_othery * _selfy + _otherz * _selfz));
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double weight) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double weight) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.addScaled(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW, weight);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.addScaled_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW, weight);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.addScaled_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            dest.put(destOffset, java.lang.Math.fma(weight, otherX, src.get(srcOffset)));
            dest.put(destOffset + 1, java.lang.Math.fma(weight, otherY, _selfy));
            dest.put(destOffset + 2, java.lang.Math.fma(weight, otherZ, _selfz));
            dest.put(destOffset + 3, java.lang.Math.fma(weight, otherW, _selfw));
            return dest;
        } else {
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            dest.put(destOffset, weight * otherX + src.get(srcOffset));
            dest.put(destOffset + 1, weight * otherY + _selfy);
            dest.put(destOffset + 2, weight * otherZ + _selfz);
            dest.put(destOffset + 3, weight * otherW + _selfw);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer addScaled_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _otherBase, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.addScaled(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset, weight);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.addScaled_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L, weight);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.addScaled_apiGet(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _othery = other.get(otherOffset + 1);
            double _otherz = other.get(otherOffset + 2);
            double _otherw = other.get(otherOffset + 3);
            dest.put(destOffset, java.lang.Math.fma(weight, other.get(otherOffset), src.get(srcOffset)));
            dest.put(destOffset + 1, java.lang.Math.fma(weight, _othery, _selfy));
            dest.put(destOffset + 2, java.lang.Math.fma(weight, _otherz, _selfz));
            dest.put(destOffset + 3, java.lang.Math.fma(weight, _otherw, _selfw));
            return dest;
        } else {
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _othery = other.get(otherOffset + 1);
            double _otherz = other.get(otherOffset + 2);
            double _otherw = other.get(otherOffset + 3);
            dest.put(destOffset, weight * other.get(otherOffset) + src.get(srcOffset));
            dest.put(destOffset + 1, weight * _othery + _selfy);
            dest.put(destOffset + 2, weight * _otherz + _selfz);
            dest.put(destOffset + 3, weight * _otherw + _selfw);
            return dest;
        }
    }

    public static double angle_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return DoubleQuatOpsKernelsAddress.angle_unsafe(_srcBase);
    }

    public static double angle_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            return DoubleQuatOps.angle(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.angle_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return DoubleQuatOpsKernelsTypedBuffer.angle_apiGet(src, srcOffset);
    }

    public static double angle_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            return 2.0 * Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy))), src.get(srcOffset + 3));
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            return 2.0 * Math.atan2(java.lang.Math.sqrt(_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)), src.get(srcOffset + 3));
        }
    }

    public static double angleTo_unsafe(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return DoubleQuatOpsKernelsAddress.angleTo_unsafe(_srcBase, otherX, otherY, otherZ, otherW);
    }

    public static double angleTo_api(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            return DoubleQuatOps.angleTo(src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.angleTo_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
        }
        return DoubleQuatOpsKernelsTypedBuffer.angleTo_apiGet(src, srcOffset, otherX, otherY, otherZ, otherW);
    }

    public static double angleTo_apiGet(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleTo_apiGet_mulAdd(src, srcOffset, otherX, otherY, otherZ, otherW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(otherW, _selfw, java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy)));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = java.lang.Math.fma(-otherW, _t9, _selfw);
        double _t11 = java.lang.Math.fma(-otherZ, _t9, _selfz);
        double _t12 = java.lang.Math.fma(-otherX, _t9, _selfx);
        double _t13 = java.lang.Math.fma(-otherY, _t9, _selfy);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25, _t17, _t8)), _t8);
    }

    /** {@code angleTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleTo_apiGet_mulAdd(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = otherW * _selfw + (otherZ * _selfz + (otherX * _selfx + otherY * _selfy));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = _selfw - otherW * _t9;
        double _t11 = _selfz - otherZ * _t9;
        double _t12 = _selfx - otherX * _t9;
        double _t13 = _selfy - otherY * _t9;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * (0.25 * _t17 + _t8)), _t8);
    }

    public static double angleTo_unsafe(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        return DoubleQuatOpsKernelsAddress.angleTo_unsafe(_srcBase, _otherBase);
    }

    public static double angleTo_api(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            return DoubleQuatOps.angleTo(src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.angleTo_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
        }
        return DoubleQuatOpsKernelsTypedBuffer.angleTo_apiGet(src, srcOffset, other, otherOffset);
    }

    public static double angleTo_apiGet(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleTo_apiGet_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t7 = java.lang.Math.fma(_otherw, _selfw, java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy)));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = java.lang.Math.fma(-_otherw, _t9, _selfw);
        double _t11 = java.lang.Math.fma(-_otherz, _t9, _selfz);
        double _t12 = java.lang.Math.fma(-_otherx, _t9, _selfx);
        double _t13 = java.lang.Math.fma(-_othery, _t9, _selfy);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25, _t17, _t8)), _t8);
    }

    /** {@code angleTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleTo_apiGet_mulAdd(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t7 = _otherw * _selfw + (_otherz * _selfz + (_otherx * _selfx + _othery * _selfy));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = _selfw - _otherw * _t9;
        double _t11 = _selfz - _otherz * _t9;
        double _t12 = _selfx - _otherx * _t9;
        double _t13 = _selfy - _othery * _t9;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * (0.25 * _t17 + _t8)), _t8);
    }

    public static java.nio.DoubleBuffer axis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.axis_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer axis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.axis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.axis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.axis_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer axis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            double _t4 = _t2 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
            dest.put(destOffset, _selfx * _t4);
            dest.put(destOffset + 1, _selfy * _t4);
            dest.put(destOffset + 2, _selfz * _t4);
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            double _t4 = _t2 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
            dest.put(destOffset, _selfx * _t4);
            dest.put(destOffset + 1, _selfy * _t4);
            dest.put(destOffset + 2, _selfz * _t4);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer calculateW_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.calculateW_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer calculateW_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.calculateW(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.calculateW_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.calculateW_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer calculateW_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _t0 = java.lang.Math.abs(_selfx);
            double _t1 = java.lang.Math.abs(_selfy);
            double _t2 = java.lang.Math.abs(_selfz);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            dest.put(destOffset, _selfx);
            dest.put(destOffset + 1, _selfy);
            dest.put(destOffset + 2, _selfz);
            dest.put(destOffset + 3, java.lang.Math.sqrt(Math.max(0.0, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0))))));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _t0 = java.lang.Math.abs(_selfx);
            double _t1 = java.lang.Math.abs(_selfy);
            double _t2 = java.lang.Math.abs(_selfz);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            dest.put(destOffset, _selfx);
            dest.put(destOffset + 1, _selfy);
            dest.put(destOffset + 2, _selfz);
            dest.put(destOffset + 3, java.lang.Math.sqrt(Math.max(0.0, 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5)));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer conjugate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.conjugate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.conjugate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.conjugate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.conjugate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        dest.put(destOffset, -src.get(srcOffset));
        dest.put(destOffset + 1, -_selfy);
        dest.put(destOffset + 2, -_selfz);
        dest.put(destOffset + 3, _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double qX, double qY, double qZ, double qW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.conjugateBy_unsafe(_destBase, _srcBase, qX, qY, qZ, qW);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.conjugateBy(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, qX, qY, qZ, qW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.conjugateBy_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, qX, qY, qZ, qW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.conjugateBy_apiGet(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return conjugateBy_apiGet_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -qY;
        double _t13 = java.lang.Math.fma(_t0, _selfx, java.lang.Math.fma(qX, _selfy, qW * _selfz));
        double _t14 = java.lang.Math.fma(qZ, _selfx, java.lang.Math.fma(qW, _selfy, -(qX * _selfz)));
        double _t15 = java.lang.Math.fma(qW, _selfx, java.lang.Math.fma(qY, _selfz, -qZ * _selfy));
        double _t16 = -(qX * _selfx) - java.lang.Math.fma(qY, _selfy, qZ * _selfz);
        dest.put(destOffset, java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16));
        dest.put(destOffset + 1, java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13));
        dest.put(destOffset + 2, java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16));
        dest.put(destOffset + 3, _selfw);
        return dest;
    }

    /** {@code conjugateBy_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer conjugateBy_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -qY;
        double _t13 = _t0 * _selfx + (qX * _selfy + qW * _selfz);
        double _t14 = qZ * _selfx + (qW * _selfy - qX * _selfz);
        double _t15 = qW * _selfx + (qY * _selfz - qZ * _selfy);
        double _t16 = -(qX * _selfx) - (qY * _selfy + qZ * _selfz);
        dest.put(destOffset, qY * _t13 - qZ * _t14 + (qW * _t15 - qX * _t16));
        dest.put(destOffset + 1, qZ * _t15 - qY * _t16 + (qW * _t14 - qX * _t13));
        dest.put(destOffset + 2, qX * _t14 + qW * _t13 + (_t0 * _t15 - qZ * _t16));
        dest.put(destOffset + 3, _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer q, int qOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _qBase = UnsafeOpsHolder.U.getLong(q, UnsafeCopy.BB_ADDRESS_OFFSET) + qOffset * 8L;
        DoubleQuatOpsKernelsAddress.conjugateBy_unsafe(_destBase, _srcBase, _qBase);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer q, int qOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && q.hasArray() && qOffset >= 0 && qOffset <= q.limit() - 4) {
            DoubleQuatOps.conjugateBy(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, q.array(), q.arrayOffset() + qOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && q.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.conjugateBy_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(q.duplicate().position(0)), qOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.conjugateBy_apiGet(dest, destOffset, src, srcOffset, q, qOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer conjugateBy_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return conjugateBy_apiGet_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _qx = q.get(qOffset);
        double _qy = q.get(qOffset + 1);
        double _qz = q.get(qOffset + 2);
        double _qw = q.get(qOffset + 3);
        double _t0 = -_qy;
        double _t13 = java.lang.Math.fma(_t0, _selfx, java.lang.Math.fma(_qx, _selfy, _qw * _selfz));
        double _t14 = java.lang.Math.fma(_qz, _selfx, java.lang.Math.fma(_qw, _selfy, -(_qx * _selfz)));
        double _t15 = java.lang.Math.fma(_qw, _selfx, java.lang.Math.fma(_qy, _selfz, -_qz * _selfy));
        double _t16 = -(_qx * _selfx) - java.lang.Math.fma(_qy, _selfy, _qz * _selfz);
        dest.put(destOffset, java.lang.Math.fma(_qy, _t13, -_qz * _t14) + java.lang.Math.fma(_qw, _t15, -_qx * _t16));
        dest.put(destOffset + 1, java.lang.Math.fma(_qz, _t15, -(_qy * _t16)) + java.lang.Math.fma(_qw, _t14, -_qx * _t13));
        dest.put(destOffset + 2, java.lang.Math.fma(_qx, _t14, _qw * _t13) + java.lang.Math.fma(_t0, _t15, -_qz * _t16));
        dest.put(destOffset + 3, _selfw);
        return dest;
    }

    /** {@code conjugateBy_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer conjugateBy_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer q, int qOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _qx = q.get(qOffset);
        double _qy = q.get(qOffset + 1);
        double _qz = q.get(qOffset + 2);
        double _qw = q.get(qOffset + 3);
        double _t0 = -_qy;
        double _t13 = _t0 * _selfx + (_qx * _selfy + _qw * _selfz);
        double _t14 = _qz * _selfx + (_qw * _selfy - _qx * _selfz);
        double _t15 = _qw * _selfx + (_qy * _selfz - _qz * _selfy);
        double _t16 = -(_qx * _selfx) - (_qy * _selfy + _qz * _selfz);
        dest.put(destOffset, _qy * _t13 - _qz * _t14 + (_qw * _t15 - _qx * _t16));
        dest.put(destOffset + 1, _qz * _t15 - _qy * _t16 + (_qw * _t14 - _qx * _t13));
        dest.put(destOffset + 2, _qx * _t14 + _qw * _t13 + (_t0 * _t15 - _qz * _t16));
        dest.put(destOffset + 3, _selfw);
        return dest;
    }

    public static java.nio.DoubleBuffer difference_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.difference_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer difference_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.difference(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.difference_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.difference_apiGet(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        return dest;
    }

    public static java.nio.DoubleBuffer difference_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return difference_apiGet_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3_inv = 1.0 / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        double _sp1 = _t3_inv * _selfz;
        double _sp0 = _selfy * _t3_inv;
        dest.put(destOffset, (java.lang.Math.fma(otherX, _selfw, -otherW * _selfx) + java.lang.Math.fma(otherY, _selfz, -otherZ * _selfy)) * _t3_inv);
        dest.put(destOffset + 1, java.lang.Math.fma(java.lang.Math.fma(otherY, _selfw, otherZ * _selfx), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)));
        dest.put(destOffset + 2, (java.lang.Math.fma(otherX, _selfy, -otherW * _selfz) + java.lang.Math.fma(otherZ, _selfw, -otherY * _selfx)) * _t3_inv);
        dest.put(destOffset + 3, java.lang.Math.fma(java.lang.Math.fma(otherX, _selfx, otherW * _selfw), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
        return dest;
    }

    /** {@code difference_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer difference_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3_inv = 1.0 / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        double _sp1 = _t3_inv * _selfz;
        double _sp0 = _selfy * _t3_inv;
        dest.put(destOffset, (otherX * _selfw - otherW * _selfx + (otherY * _selfz - otherZ * _selfy)) * _t3_inv);
        dest.put(destOffset + 1, (otherY * _selfw + otherZ * _selfx) * _t3_inv + (-otherX * _sp1 - otherW * _sp0));
        dest.put(destOffset + 2, (otherX * _selfy - otherW * _selfz + (otherZ * _selfw - otherY * _selfx)) * _t3_inv);
        dest.put(destOffset + 3, (otherX * _selfx + otherW * _selfw) * _t3_inv + (otherZ * _sp1 + otherY * _sp0));
        return dest;
    }

    public static java.nio.DoubleBuffer difference_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        DoubleQuatOpsKernelsAddress.difference_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer difference_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            DoubleQuatOps.difference(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.difference_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.difference_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer difference_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return difference_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t3_inv = 1.0 / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        double _sp1 = _t3_inv * _selfz;
        double _sp0 = _selfy * _t3_inv;
        dest.put(destOffset, (java.lang.Math.fma(_otherx, _selfw, -_otherw * _selfx) + java.lang.Math.fma(_othery, _selfz, -_otherz * _selfy)) * _t3_inv);
        dest.put(destOffset + 1, java.lang.Math.fma(java.lang.Math.fma(_othery, _selfw, _otherz * _selfx), _t3_inv, java.lang.Math.fma(-_otherx, _sp1, -_otherw * _sp0)));
        dest.put(destOffset + 2, (java.lang.Math.fma(_otherx, _selfy, -_otherw * _selfz) + java.lang.Math.fma(_otherz, _selfw, -_othery * _selfx)) * _t3_inv);
        dest.put(destOffset + 3, java.lang.Math.fma(java.lang.Math.fma(_otherx, _selfx, _otherw * _selfw), _t3_inv, java.lang.Math.fma(_otherz, _sp1, _othery * _sp0)));
        return dest;
    }

    /** {@code difference_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer difference_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _otherx = other.get(otherOffset);
        double _othery = other.get(otherOffset + 1);
        double _otherz = other.get(otherOffset + 2);
        double _otherw = other.get(otherOffset + 3);
        double _t3_inv = 1.0 / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        double _sp1 = _t3_inv * _selfz;
        double _sp0 = _selfy * _t3_inv;
        dest.put(destOffset, (_otherx * _selfw - _otherw * _selfx + (_othery * _selfz - _otherz * _selfy)) * _t3_inv);
        dest.put(destOffset + 1, (_othery * _selfw + _otherz * _selfx) * _t3_inv + (-_otherx * _sp1 - _otherw * _sp0));
        dest.put(destOffset + 2, (_otherx * _selfy - _otherw * _selfz + (_otherz * _selfw - _othery * _selfx)) * _t3_inv);
        dest.put(destOffset + 3, (_otherx * _selfx + _otherw * _selfw) * _t3_inv + (_otherz * _sp1 + _othery * _sp0));
        return dest;
    }

    public static double dot_unsafe(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return DoubleQuatOpsKernelsAddress.dot_unsafe(_srcBase, otherX, otherY, otherZ, otherW);
    }

    public static double dot_api(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            return DoubleQuatOps.dot(src.array(), src.arrayOffset() + srcOffset, otherX, otherY, otherZ, otherW);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.dot_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, otherX, otherY, otherZ, otherW);
        }
        return DoubleQuatOpsKernelsTypedBuffer.dot_apiGet(src, srcOffset, otherX, otherY, otherZ, otherW);
    }

    public static double dot_apiGet(java.nio.DoubleBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(otherW, src.get(srcOffset + 3), java.lang.Math.fma(otherZ, src.get(srcOffset + 2), java.lang.Math.fma(otherX, src.get(srcOffset), otherY * src.get(srcOffset + 1))));
        } else {
            return otherW * src.get(srcOffset + 3) + (otherZ * src.get(srcOffset + 2) + (otherX * src.get(srcOffset) + otherY * src.get(srcOffset + 1)));
        }
    }

    public static double dot_unsafe(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        return DoubleQuatOpsKernelsAddress.dot_unsafe(_srcBase, _otherBase);
    }

    public static double dot_api(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            return DoubleQuatOps.dot(src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.dot_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
        }
        return DoubleQuatOpsKernelsTypedBuffer.dot_apiGet(src, srcOffset, other, otherOffset);
    }

    public static double dot_apiGet(java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(other.get(otherOffset + 3), src.get(srcOffset + 3), java.lang.Math.fma(other.get(otherOffset + 2), src.get(srcOffset + 2), java.lang.Math.fma(other.get(otherOffset), src.get(srcOffset), other.get(otherOffset + 1) * src.get(srcOffset + 1))));
        } else {
            return other.get(otherOffset + 3) * src.get(srcOffset + 3) + (other.get(otherOffset + 2) * src.get(srcOffset + 2) + (other.get(otherOffset) * src.get(srcOffset) + other.get(otherOffset + 1) * src.get(srcOffset + 1)));
        }
    }

    public static java.nio.DoubleBuffer exp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.exp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer exp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.exp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.exp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.exp_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer exp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _t2 = Math.exp(src.get(srcOffset + 3));
        if (!(_t2 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_unsafe(dest, destOffset, src, srcOffset);
            return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_api(dest, destOffset, src, srcOffset);
        }
        double _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t5 = java.lang.Math.sqrt(_t4);
        double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
        dest.put(destOffset, _selfx * _t11);
        dest.put(destOffset + 1, _selfy * _t11);
        dest.put(destOffset + 2, _selfz * _t11);
        dest.put(destOffset + 3, Math.cosWithSin(_t5) * _t2);
        return dest;
    }

    /** {@code exp_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer exp_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _t2 = Math.exp(src.get(srcOffset + 3));
        if (!(_t2 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_unsafe(dest, destOffset, src, srcOffset);
            return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_api(dest, destOffset, src, srcOffset);
        }
        double _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t5 = java.lang.Math.sqrt(_t4);
        double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
        dest.put(destOffset, _selfx * _t11);
        dest.put(destOffset + 1, _selfy * _t11);
        dest.put(destOffset + 2, _selfz * _t11);
        dest.put(destOffset + 3, Math.cosWithSin(_t5) * _t2);
        return dest;
    }

    public static java.nio.DoubleBuffer exp_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer exp_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.exp_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer exp_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.exp_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.exp_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.exp_degenerate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer exp_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _t3 = Math.min(Math.exp(0.5 * src.get(srcOffset + 3)), 1.7976931348623157E308);
        double _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        dest.put(destOffset, _t3 * (_t3 * (_selfx * _t11)));
        dest.put(destOffset + 1, _t3 * (_t3 * (_selfy * _t11)));
        dest.put(destOffset + 2, _t3 * (_t3 * (_selfz * _t11)));
        dest.put(destOffset + 3, _t3 * (_t3 * Math.cosWithSin(_t6)));
        return dest;
    }

    /** {@code exp_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer exp_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _t3 = Math.min(Math.exp(0.5 * src.get(srcOffset + 3)), 1.7976931348623157E308);
        double _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        dest.put(destOffset, _t3 * (_t3 * (_selfx * _t11)));
        dest.put(destOffset + 1, _t3 * (_t3 * (_selfy * _t11)));
        dest.put(destOffset + 2, _t3 * (_t3 * (_selfz * _t11)));
        dest.put(destOffset + 3, _t3 * (_t3 * Math.cosWithSin(_t6)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesXYZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfx, _selfx, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, Math.atan2(_t7, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t8, _t9));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw), _t9, java.lang.Math.fma(_selfx, _selfz, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_selfx, _selfz, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfx * _selfx;
        double _t7 = _selfx * _selfw + _t4;
        double _t8 = _selfx * _selfw - _t4;
        double _t9 = _t6 - _selfy * _selfy;
        double _t10 = _t6 - _selfz * _selfz;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, Math.atan2(_t7, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t8, _t9));
            dest.put(destOffset + 2, Math.atan2((_selfx * _selfy + _selfz * _selfw) * _t9 + (_selfx * _selfz - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
        dest.put(destOffset + 1, Math.atan2(_selfx * _selfz + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesXYZ_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfx, _selfx, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, Math.atan2(_t7, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t8, _t9));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw), _t9, java.lang.Math.fma(_selfx, _selfz, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_selfx, _selfz, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfx * _selfx;
        double _t7 = _selfx * _selfw + _t4;
        double _t8 = _selfx * _selfw - _t4;
        double _t9 = _t6 - _selfy * _selfy;
        double _t10 = _t6 - _selfz * _selfz;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, Math.atan2(_t7, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t8, _t9));
            dest.put(destOffset + 2, Math.atan2((_selfx * _selfy + _selfz * _selfw) * _t9 + (_selfx * _selfz - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
        dest.put(destOffset + 1, Math.atan2(_selfx * _selfz + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesXZY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t1 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = java.lang.Math.fma(_t1, _selfx, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, Math.atan2(_t8, _t10));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t7, _t9));
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _t5), _t7, _t9 * java.lang.Math.fma(-_selfx, _selfz, _selfy * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
        }
        dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_t1, _selfy, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t1 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = _t1 * _selfx + 0.5;
        double _t7 = _selfx * _selfw + _t4;
        double _t8 = _selfx * _selfw - _t4;
        double _t9 = _t6 - _selfz * _selfz;
        double _t10 = _t6 - _selfy * _selfy;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, Math.atan2(_t8, _t10));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t7, _t9));
            dest.put(destOffset + 1, Math.atan2((_selfx * _selfy + _t5) * _t7 + _t9 * (_selfy * _selfw - _selfx * _selfz), _t7 * _t8 + _t10 * _t9));
        }
        dest.put(destOffset + 2, Math.atan2(_t1 * _selfy + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesXZY_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t1 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = java.lang.Math.fma(_t1, _selfx, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfx, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, Math.atan2(_t8, _t10));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t7, _t9));
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfy, _t5), _t7, _t9 * java.lang.Math.fma(-_selfx, _selfz, _selfy * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
        }
        dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_t1, _selfy, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t1 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = _t1 * _selfx + 0.5;
        double _t7 = _selfx * _selfw + _t4;
        double _t8 = _selfx * _selfw - _t4;
        double _t9 = _t6 - _selfz * _selfz;
        double _t10 = _t6 - _selfy * _selfy;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, Math.atan2(_t8, _t10));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_t7, _t9));
            dest.put(destOffset + 1, Math.atan2((_selfx * _selfy + _t5) * _t7 + _t9 * (_selfy * _selfw - _selfx * _selfz), _t7 * _t8 + _t10 * _t9));
        }
        dest.put(destOffset + 2, Math.atan2(_t1 * _selfy + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesYXZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _t5);
        double _t8 = java.lang.Math.fma(_t0, _selfz, _t5);
        double _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        double _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset + 1, Math.atan2(_t8, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_t7, _t9));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfw, _t4), _t9 * java.lang.Math.fma(-_selfx, _selfy, _selfz * _selfw)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        dest.put(destOffset, Math.atan2(java.lang.Math.fma(_selfx, _selfw, -_t4), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfy * _selfy;
        double _t7 = _selfx * _selfz + _t5;
        double _t8 = _t0 * _selfz + _t5;
        double _t9 = _t0 * _selfx + _t6;
        double _t10 = _t6 - _selfz * _selfz;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset + 1, Math.atan2(_t8, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_t7, _t9));
            dest.put(destOffset + 2, Math.atan2(_t7 * (_selfx * _selfw + _t4) + _t9 * (_selfz * _selfw - _selfx * _selfy), _t7 * _t8 + _t9 * _t10));
        }
        dest.put(destOffset, Math.atan2(_selfx * _selfw - _t4, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesYXZ_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _t5);
        double _t8 = java.lang.Math.fma(_t0, _selfz, _t5);
        double _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        double _t10 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset + 1, Math.atan2(_t8, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_t7, _t9));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfw, _t4), _t9 * java.lang.Math.fma(-_selfx, _selfy, _selfz * _selfw)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
        dest.put(destOffset, Math.atan2(java.lang.Math.fma(_selfx, _selfw, -_t4), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfy * _selfy;
        double _t7 = _selfx * _selfz + _t5;
        double _t8 = _t0 * _selfz + _t5;
        double _t9 = _t0 * _selfx + _t6;
        double _t10 = _t6 - _selfz * _selfz;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset + 1, Math.atan2(_t8, _t10));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_t7, _t9));
            dest.put(destOffset + 2, Math.atan2(_t7 * (_selfx * _selfw + _t4) + _t9 * (_selfz * _selfw - _selfx * _selfy), _t7 * _t8 + _t9 * _t10));
        }
        dest.put(destOffset, Math.atan2(_selfx * _selfw - _t4, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesYZX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfx * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5);
        double _t7 = java.lang.Math.fma(_selfy, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfy, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t10 = java.lang.Math.fma(-_selfx, _selfx, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz), _t9, java.lang.Math.fma(_selfx, _selfy, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            dest.put(destOffset + 1, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_selfx, _selfy, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfx * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = 0.5 - _selfy * _selfy;
        double _t7 = _selfy * _selfw + _t4;
        double _t8 = _selfy * _selfw - _t4;
        double _t9 = _t6 - _selfz * _selfz;
        double _t10 = _t6 - _selfx * _selfx;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset, Math.atan2((_selfx * _selfw + _selfy * _selfz) * _t9 + (_selfx * _selfy - _t5) * _t8, _t7 * _t8 + _t10 * _t9));
            dest.put(destOffset + 1, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset + 2, Math.atan2(_selfx * _selfy + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesYZX_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfx * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = java.lang.Math.fma(-_selfy, _selfy, 0.5);
        double _t7 = java.lang.Math.fma(_selfy, _selfw, _t4);
        double _t8 = java.lang.Math.fma(_selfy, _selfw, -_t4);
        double _t9 = java.lang.Math.fma(-_selfz, _selfz, _t6);
        double _t10 = java.lang.Math.fma(-_selfx, _selfx, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz), _t9, java.lang.Math.fma(_selfx, _selfy, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            dest.put(destOffset + 1, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_selfx, _selfy, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t4 = _selfx * _selfz;
        double _t5 = _selfz * _selfw;
        double _t6 = 0.5 - _selfy * _selfy;
        double _t7 = _selfy * _selfw + _t4;
        double _t8 = _selfy * _selfw - _t4;
        double _t9 = _t6 - _selfz * _selfz;
        double _t10 = _t6 - _selfx * _selfx;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset, Math.atan2((_selfx * _selfw + _selfy * _selfz) * _t9 + (_selfx * _selfy - _t5) * _t8, _t7 * _t8 + _t10 * _t9));
            dest.put(destOffset + 1, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset + 2, Math.atan2(_selfx * _selfy + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesZXY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfx * _selfy;
        double _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5);
        double _t7 = java.lang.Math.fma(_selfz, _selfw, _t5);
        double _t8 = java.lang.Math.fma(_selfz, _selfw, -_t5);
        double _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        double _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw), _t9, java.lang.Math.fma(_t0, _selfw, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
            dest.put(destOffset + 2, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset, Math.atan2(java.lang.Math.fma(_selfx, _selfw, _t4), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfx * _selfy;
        double _t6 = 0.5 - _selfz * _selfz;
        double _t7 = _selfz * _selfw + _t5;
        double _t8 = _selfz * _selfw - _t5;
        double _t9 = _t0 * _selfx + _t6;
        double _t10 = _t6 - _selfy * _selfy;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset + 1, Math.atan2((_selfx * _selfz + _selfy * _selfw) * _t9 + (_t0 * _selfw + _t4) * _t8, _t7 * _t8 + _t9 * _t10));
            dest.put(destOffset + 2, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset, Math.atan2(_selfx * _selfw + _t4, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesZXY_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfx * _selfy;
        double _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5);
        double _t7 = java.lang.Math.fma(_selfz, _selfw, _t5);
        double _t8 = java.lang.Math.fma(_selfz, _selfw, -_t5);
        double _t9 = java.lang.Math.fma(_t0, _selfx, _t6);
        double _t10 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw), _t9, java.lang.Math.fma(_t0, _selfw, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
            dest.put(destOffset + 2, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset, Math.atan2(java.lang.Math.fma(_selfx, _selfw, _t4), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = -_selfx;
        double _t4 = _selfy * _selfz;
        double _t5 = _selfx * _selfy;
        double _t6 = 0.5 - _selfz * _selfz;
        double _t7 = _selfz * _selfw + _t5;
        double _t8 = _selfz * _selfw - _t5;
        double _t9 = _t0 * _selfx + _t6;
        double _t10 = _t6 - _selfy * _selfy;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t7, _t10));
        } else {
            dest.put(destOffset + 1, Math.atan2((_selfx * _selfz + _selfy * _selfw) * _t9 + (_t0 * _selfw + _t4) * _t8, _t7 * _t8 + _t9 * _t10));
            dest.put(destOffset + 2, Math.atan2(_t8, _t9));
        }
        dest.put(destOffset, Math.atan2(_selfx * _selfw + _t4, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesZYX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = -_selfx;
        double _t4 = _selfz * _selfw;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _t4);
        double _t8 = java.lang.Math.fma(_t3, _selfy, _t4);
        double _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t10 = java.lang.Math.fma(_t3, _selfx, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t8, _t10));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfz, _t5), _t9 * java.lang.Math.fma(-_selfy, _selfz, _selfx * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            dest.put(destOffset + 2, Math.atan2(_t7, _t9));
        }
        dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_t3, _selfz, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = -_selfx;
        double _t4 = _selfz * _selfw;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfz * _selfz;
        double _t7 = _selfx * _selfy + _t4;
        double _t8 = _t3 * _selfy + _t4;
        double _t9 = _t6 - _selfy * _selfy;
        double _t10 = _t3 * _selfx + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t8, _t10));
        } else {
            dest.put(destOffset, Math.atan2(_t7 * (_selfx * _selfz + _t5) + _t9 * (_selfx * _selfw - _selfy * _selfz), _t7 * _t8 + _t10 * _t9));
            dest.put(destOffset + 2, Math.atan2(_t7, _t9));
        }
        dest.put(destOffset + 1, Math.atan2(_t3 * _selfz + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        DoubleQuatOpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.getEulerAnglesZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.getEulerAnglesZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.getEulerAnglesZYX_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = -_selfx;
        double _t4 = _selfz * _selfw;
        double _t5 = _selfy * _selfw;
        double _t6 = java.lang.Math.fma(-_selfz, _selfz, 0.5);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _t4);
        double _t8 = java.lang.Math.fma(_t3, _selfy, _t4);
        double _t9 = java.lang.Math.fma(-_selfy, _selfy, _t6);
        double _t10 = java.lang.Math.fma(_t3, _selfx, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t8, _t10));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(_selfx, _selfz, _t5), _t9 * java.lang.Math.fma(-_selfy, _selfz, _selfx * _selfw)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)));
            dest.put(destOffset + 2, Math.atan2(_t7, _t9));
        }
        dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_t3, _selfz, _t5), java.lang.Math.sqrt(_t12)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = -_selfx;
        double _t4 = _selfz * _selfw;
        double _t5 = _selfy * _selfw;
        double _t6 = 0.5 - _selfz * _selfz;
        double _t7 = _selfx * _selfy + _t4;
        double _t8 = _t3 * _selfy + _t4;
        double _t9 = _t6 - _selfy * _selfy;
        double _t10 = _t3 * _selfx + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(_t8, _t10));
        } else {
            dest.put(destOffset, Math.atan2(_t7 * (_selfx * _selfz + _t5) + _t9 * (_selfx * _selfw - _selfy * _selfz), _t7 * _t8 + _t10 * _t9));
            dest.put(destOffset + 2, Math.atan2(_t7, _t9));
        }
        dest.put(destOffset + 1, Math.atan2(_t3 * _selfz + _t5, java.lang.Math.sqrt(_t12)));
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angularVelX, double angularVelY, double angularVelZ, double dt) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.integrate_unsafe(_destBase, _srcBase, angularVelX, angularVelY, angularVelZ, dt);
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angularVelX, double angularVelY, double angularVelZ, double dt) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.integrate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angularVelX, angularVelY, angularVelZ, dt);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.integrate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angularVelX, angularVelY, angularVelZ, dt);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.integrate_apiGet(dest, destOffset, src, srcOffset, angularVelX, angularVelY, angularVelZ, dt);
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angularVelX, double angularVelY, double angularVelZ, double dt) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return integrate_apiGet_mulAdd(dest, destOffset, src, srcOffset, angularVelX, angularVelY, angularVelZ, dt);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t9, java.lang.Math.fma(_selfw, _t2, java.lang.Math.fma(_selfz, _t3, -(_selfy * _t1))) * _t12));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(_selfw, _t3, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2))) * _t12));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(_selfw, _t1, java.lang.Math.fma(_selfy, _t2, -(_selfx * _t3))) * _t12));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t9, -java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_selfx, _t2, _selfy * _t3)) * _t12));
        return dest;
    }

    /** {@code integrate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer integrate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angularVelX, double angularVelY, double angularVelZ, double dt) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        dest.put(destOffset, _selfx * _t9 + (_selfw * _t2 + (_selfz * _t3 - _selfy * _t1)) * _t12);
        dest.put(destOffset + 1, _selfy * _t9 + (_selfw * _t3 + (_selfx * _t1 - _selfz * _t2)) * _t12);
        dest.put(destOffset + 2, _selfz * _t9 + (_selfw * _t1 + (_selfy * _t2 - _selfx * _t3)) * _t12);
        dest.put(destOffset + 3, _selfw * _t9 - (_selfz * _t1 + (_selfx * _t2 + _selfy * _t3)) * _t12);
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer angularVel, int angularVelOffset, double dt) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _angularVelBase = UnsafeOpsHolder.U.getLong(angularVel, UnsafeCopy.BB_ADDRESS_OFFSET) + angularVelOffset * 8L;
        DoubleQuatOpsKernelsAddress.integrate_unsafe(_destBase, _srcBase, _angularVelBase, dt);
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer angularVel, int angularVelOffset, double dt) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && angularVel.hasArray() && angularVelOffset >= 0 && angularVelOffset <= angularVel.limit() - 3) {
            DoubleQuatOps.integrate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angularVel.array(), angularVel.arrayOffset() + angularVelOffset, dt);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && angularVel.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.integrate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(angularVel.duplicate().position(0)), angularVelOffset * 8L, dt);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.integrate_apiGet(dest, destOffset, src, srcOffset, angularVel, angularVelOffset, dt);
        return dest;
    }

    public static java.nio.DoubleBuffer integrate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer angularVel, int angularVelOffset, double dt) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return integrate_apiGet_fma(dest, destOffset, src, srcOffset, angularVel, angularVelOffset, dt);
        return integrate_apiGet_mulAdd(dest, destOffset, src, srcOffset, angularVel, angularVelOffset, dt);
    }

    /** {@code integrate_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer integrate_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer angularVel, int angularVelOffset, double dt) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * dt;
        double _t1 = angularVel.get(angularVelOffset + 2) * _t0;
        double _t2 = angularVel.get(angularVelOffset) * _t0;
        double _t3 = angularVel.get(angularVelOffset + 1) * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t9, java.lang.Math.fma(_selfw, _t2, java.lang.Math.fma(_selfz, _t3, -(_selfy * _t1))) * _t12));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(_selfw, _t3, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2))) * _t12));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(_selfw, _t1, java.lang.Math.fma(_selfy, _t2, -(_selfx * _t3))) * _t12));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t9, -java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_selfx, _t2, _selfy * _t3)) * _t12));
        return dest;
    }

    /** {@code integrate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer integrate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer angularVel, int angularVelOffset, double dt) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * dt;
        double _t1 = angularVel.get(angularVelOffset + 2) * _t0;
        double _t2 = angularVel.get(angularVelOffset) * _t0;
        double _t3 = angularVel.get(angularVelOffset + 1) * _t0;
        double _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        dest.put(destOffset, _selfx * _t9 + (_selfw * _t2 + (_selfz * _t3 - _selfy * _t1)) * _t12);
        dest.put(destOffset + 1, _selfy * _t9 + (_selfw * _t3 + (_selfx * _t1 - _selfz * _t2)) * _t12);
        dest.put(destOffset + 2, _selfz * _t9 + (_selfw * _t1 + (_selfy * _t2 - _selfx * _t3)) * _t12);
        dest.put(destOffset + 3, _selfw * _t9 - (_selfz * _t1 + (_selfx * _t2 + _selfy * _t3)) * _t12);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNegativeX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNegativeX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNegativeX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNegativeX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        double _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t12 * _t15));
            dest.put(destOffset + 1, -(_t8 * _t15));
            dest.put(destOffset + 2, -(_t7 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invNegativeX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invNegativeX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfz + _selfy * _selfw;
        double _t8 = _selfx * _selfy - _selfz * _selfw;
        double _t12 = 0.5 * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t12 * _t15));
            dest.put(destOffset + 1, -(_t8 * _t15));
            dest.put(destOffset + 2, -(_t7 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNegativeY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNegativeY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNegativeY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNegativeY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        double _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t7 * _t15));
            dest.put(destOffset + 1, -(_t12 * _t15));
            dest.put(destOffset + 2, -(_t8 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invNegativeY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invNegativeY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfy + _selfz * _selfw;
        double _t8 = _selfy * _selfz - _selfx * _selfw;
        double _t12 = 0.5 * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t7 * _t15));
            dest.put(destOffset + 1, -(_t12 * _t15));
            dest.put(destOffset + 2, -(_t8 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNegativeZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNegativeZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNegativeZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNegativeZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNegativeZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        double _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t8 * _t15));
            dest.put(destOffset + 1, -(_t7 * _t15));
            dest.put(destOffset + 2, -(_t12 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invNegativeZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invNegativeZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfw + _selfy * _selfz;
        double _t8 = _selfx * _selfz - _selfy * _selfw;
        double _t12 = 0.5 * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t8 * _t15));
            dest.put(destOffset + 1, -(_t7 * _t15));
            dest.put(destOffset + 2, -(_t12 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedNegativeX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedNegativeX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedNegativeX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedNegativeX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(_selfy, _t1, -1.0)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfw, _t0, -(_selfx * _t1)));
            dest.put(destOffset + 2, -java.lang.Math.fma(_selfx, _t0, _selfw * _t1));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, _selfz * _t0 + (_selfy * _t1 - 1.0));
            dest.put(destOffset + 1, _selfw * _t0 - _selfx * _t1);
            dest.put(destOffset + 2, -(_selfx * _t0 + _selfw * _t1));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedNegativeY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedNegativeY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedNegativeY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedNegativeY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, -java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t0, java.lang.Math.fma(_selfz, _t1, -1.0)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfw, _t0, -(_selfy * _t1)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, -(_selfy * _t0 + _selfw * _t1));
            dest.put(destOffset + 1, _selfx * _t0 + (_selfz * _t1 - 1.0));
            dest.put(destOffset + 2, _selfw * _t0 - _selfy * _t1);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedNegativeZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedNegativeZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedNegativeZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedNegativeZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedNegativeZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfx + _selfx;
            dest.put(destOffset, java.lang.Math.fma(_selfw, _t0, -(_selfz * _t1)));
            dest.put(destOffset + 1, -java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t0, java.lang.Math.fma(_selfx, _t1, -1.0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfx + _selfx;
            dest.put(destOffset, _selfw * _t0 - _selfz * _t1);
            dest.put(destOffset + 1, -(_selfz * _t0 + _selfw * _t1));
            dest.put(destOffset + 2, _selfy * _t0 + (_selfx * _t1 - 1.0));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedPositiveX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedPositiveX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedPositiveX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedPositiveX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, java.lang.Math.fma(-_selfy, _t0, java.lang.Math.fma(-_selfz, _t1, 1.0)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t0, -(_selfw * _t1)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t1, _selfw * _t0));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, 1.0 - _selfz * _t1 - _selfy * _t0);
            dest.put(destOffset + 1, _selfx * _t0 - _selfw * _t1);
            dest.put(destOffset + 2, _selfx * _t1 + _selfw * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedPositiveY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedPositiveY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedPositiveY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedPositiveY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            dest.put(destOffset + 1, java.lang.Math.fma(-_selfz, _t1, java.lang.Math.fma(-_selfx, _t0, 1.0)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t1, -(_selfw * _t0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, _selfy * _t0 + _selfw * _t1);
            dest.put(destOffset + 1, 1.0 - _selfx * _t0 - _selfz * _t1);
            dest.put(destOffset + 2, _selfy * _t1 - _selfw * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invNormalizedPositiveZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invNormalizedPositiveZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invNormalizedPositiveZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invNormalizedPositiveZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invNormalizedPositiveZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, java.lang.Math.fma(_selfz, _t0, -(_selfw * _t1)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfz, _t1, _selfw * _t0));
            dest.put(destOffset + 2, java.lang.Math.fma(-_selfx, _t0, java.lang.Math.fma(-_selfy, _t1, 1.0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, _selfz * _t0 - _selfw * _t1);
            dest.put(destOffset + 1, _selfz * _t1 + _selfw * _t0);
            dest.put(destOffset + 2, 1.0 - _selfy * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer invPositiveX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invPositiveX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invPositiveX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invPositiveX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invPositiveX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        double _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t12 * _t15);
            dest.put(destOffset + 1, _t8 * _t15);
            dest.put(destOffset + 2, _t7 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invPositiveX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invPositiveX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfz + _selfy * _selfw;
        double _t8 = _selfx * _selfy - _selfz * _selfw;
        double _t12 = 0.5 * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t12 * _t15);
            dest.put(destOffset + 1, _t8 * _t15);
            dest.put(destOffset + 2, _t7 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invPositiveY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invPositiveY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invPositiveY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invPositiveY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        double _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t7 * _t15);
            dest.put(destOffset + 1, _t12 * _t15);
            dest.put(destOffset + 2, _t8 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invPositiveY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invPositiveY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfy + _selfz * _selfw;
        double _t8 = _selfy * _selfz - _selfx * _selfw;
        double _t12 = 0.5 * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t7 * _t15);
            dest.put(destOffset + 1, _t12 * _t15);
            dest.put(destOffset + 2, _t8 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.invPositiveZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.invPositiveZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.invPositiveZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.invPositiveZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invPositiveZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        double _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t8 * _t15);
            dest.put(destOffset + 1, _t7 * _t15);
            dest.put(destOffset + 2, _t12 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code invPositiveZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invPositiveZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfw + _selfy * _selfz;
        double _t8 = _selfx * _selfz - _selfy * _selfw;
        double _t12 = 0.5 * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t8 * _t15);
            dest.put(destOffset + 1, _t7 * _t15);
            dest.put(destOffset + 2, _t12 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static double length_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return DoubleQuatOpsKernelsAddress.length_unsafe(_srcBase);
    }

    public static double length_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            return DoubleQuatOps.length(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.length_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return DoubleQuatOpsKernelsTypedBuffer.length_apiGet(src, srcOffset);
    }

    public static double length_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            return java.lang.Math.sqrt(java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy))));
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            return java.lang.Math.sqrt(_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
        }
    }

    public static double lengthSquared_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return DoubleQuatOpsKernelsAddress.lengthSquared_unsafe(_srcBase);
    }

    public static double lengthSquared_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            return DoubleQuatOps.lengthSquared(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return DoubleQuatOpsKernelsSegment.lengthSquared_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return DoubleQuatOpsKernelsTypedBuffer.lengthSquared_apiGet(src, srcOffset);
    }

    public static double lengthSquared_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            return java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            return _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
        }
    }

    public static java.nio.DoubleBuffer log_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.log_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer log_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.log(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.log_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.log_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer log_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), _selfw) / java.lang.Math.sqrt(_t2) : 0.0;
            dest.put(destOffset, _selfx * _t7);
            dest.put(destOffset + 1, _selfy * _t7);
            dest.put(destOffset + 2, _selfz * _t7);
            dest.put(destOffset + 3, 0.5 * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), _selfw) / java.lang.Math.sqrt(_t2) : 0.0;
            dest.put(destOffset, _selfx * _t7);
            dest.put(destOffset + 1, _selfy * _t7);
            dest.put(destOffset + 2, _selfz * _t7);
            dest.put(destOffset + 3, 0.5 * Math.log(_selfw * _selfw + _t2));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer negativeX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.negativeX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.negativeX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.negativeX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.negativeX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        double _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t12 * _t15));
            dest.put(destOffset + 1, -(_t7 * _t15));
            dest.put(destOffset + 2, -(_t8 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code negativeX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer negativeX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfy + _selfz * _selfw;
        double _t8 = _selfx * _selfz - _selfy * _selfw;
        double _t12 = 0.5 * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t12 * _t15));
            dest.put(destOffset + 1, -(_t7 * _t15));
            dest.put(destOffset + 2, -(_t8 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer negativeY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.negativeY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.negativeY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.negativeY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.negativeY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        double _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t8 * _t15));
            dest.put(destOffset + 1, -(_t12 * _t15));
            dest.put(destOffset + 2, -(_t7 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code negativeY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer negativeY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfw + _selfy * _selfz;
        double _t8 = _selfx * _selfy - _selfz * _selfw;
        double _t12 = 0.5 * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t8 * _t15));
            dest.put(destOffset + 1, -(_t12 * _t15));
            dest.put(destOffset + 2, -(_t7 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer negativeZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.negativeZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.negativeZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.negativeZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.negativeZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer negativeZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return negativeZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        double _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t7 * _t15));
            dest.put(destOffset + 1, -(_t8 * _t15));
            dest.put(destOffset + 2, -(_t12 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code negativeZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer negativeZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfz + _selfy * _selfw;
        double _t8 = _selfy * _selfz - _selfx * _selfw;
        double _t12 = 0.5 * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, -(_t7 * _t15));
            dest.put(destOffset + 1, -(_t8 * _t15));
            dest.put(destOffset + 2, -(_t12 * _t15));
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer normalize_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalize_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalize_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalize(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalize_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalize_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalize_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return normalize_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
        if (_t3 != 0.0) {
            dest.put(destOffset, _selfx * _t4);
            dest.put(destOffset + 1, _selfy * _t4);
            dest.put(destOffset + 2, _selfz * _t4);
            dest.put(destOffset + 3, _selfw * _t4);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    /** {@code normalize_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer normalize_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
        double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
        if (_t3 != 0.0) {
            dest.put(destOffset, _selfx * _t4);
            dest.put(destOffset + 1, _selfy * _t4);
            dest.put(destOffset + 2, _selfz * _t4);
            dest.put(destOffset + 3, _selfw * _t4);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
            dest.put(destOffset + 3, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedNegativeX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedNegativeX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedNegativeX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedNegativeX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(_selfy, _t1, -1.0)));
            dest.put(destOffset + 1, -java.lang.Math.fma(_selfx, _t1, _selfw * _t0));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, _selfz * _t0 + (_selfy * _t1 - 1.0));
            dest.put(destOffset + 1, -(_selfx * _t1 + _selfw * _t0));
            dest.put(destOffset + 2, _selfw * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer normalizedNegativeY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedNegativeY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedNegativeY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedNegativeY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedNegativeY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfx + _selfx;
            dest.put(destOffset, java.lang.Math.fma(_selfw, _t0, -(_selfy * _t1)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(_selfz, _t0, -1.0)));
            dest.put(destOffset + 2, -java.lang.Math.fma(_selfy, _t0, _selfw * _t1));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfz + _selfz;
            double _t1 = _selfx + _selfx;
            dest.put(destOffset, _selfw * _t0 - _selfy * _t1);
            dest.put(destOffset + 1, _selfx * _t1 + (_selfz * _t0 - 1.0));
            dest.put(destOffset + 2, -(_selfy * _t0 + _selfw * _t1));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer normalizedNegativeZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedNegativeZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedNegativeZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedNegativeZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedNegativeZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedNegativeZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, -java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfw, _t0, -(_selfz * _t1)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(_selfx, _t0, -1.0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, -(_selfz * _t0 + _selfw * _t1));
            dest.put(destOffset + 1, _selfw * _t0 - _selfz * _t1);
            dest.put(destOffset + 2, _selfy * _t1 + (_selfx * _t0 - 1.0));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer normalizedPositiveX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedPositiveX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedPositiveX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedPositiveX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedPositiveX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, java.lang.Math.fma(-_selfy, _t0, java.lang.Math.fma(-_selfz, _t1, 1.0)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t0, _selfw * _t1));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t1, -(_selfw * _t0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfy + _selfy;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, 1.0 - _selfz * _t1 - _selfy * _t0);
            dest.put(destOffset + 1, _selfx * _t0 + _selfw * _t1);
            dest.put(destOffset + 2, _selfx * _t1 - _selfw * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer normalizedPositiveY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedPositiveY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedPositiveY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedPositiveY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedPositiveY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, java.lang.Math.fma(_selfy, _t0, -(_selfw * _t1)));
            dest.put(destOffset + 1, java.lang.Math.fma(-_selfz, _t1, java.lang.Math.fma(-_selfx, _t0, 1.0)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t1, _selfw * _t0));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfz + _selfz;
            dest.put(destOffset, _selfy * _t0 - _selfw * _t1);
            dest.put(destOffset + 1, 1.0 - _selfx * _t0 - _selfz * _t1);
            dest.put(destOffset + 2, _selfy * _t1 + _selfw * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer normalizedPositiveZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.normalizedPositiveZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.normalizedPositiveZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.normalizedPositiveZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.normalizedPositiveZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normalizedPositiveZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, java.lang.Math.fma(_selfz, _t0, _selfw * _t1));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfz, _t1, -(_selfw * _t0)));
            dest.put(destOffset + 2, java.lang.Math.fma(-_selfx, _t0, java.lang.Math.fma(-_selfy, _t1, 1.0)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = _selfx + _selfx;
            double _t1 = _selfy + _selfy;
            dest.put(destOffset, _selfz * _t0 + _selfw * _t1);
            dest.put(destOffset + 1, _selfz * _t1 - _selfw * _t0);
            dest.put(destOffset + 2, 1.0 - _selfy * _t1 - _selfx * _t0);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer positiveX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.positiveX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.positiveX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.positiveX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.positiveX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfy, _selfz * _selfw);
        double _t8 = java.lang.Math.fma(_selfx, _selfz, -_selfy * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(_selfx, _selfx, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t12 * _t15);
            dest.put(destOffset + 1, _t7 * _t15);
            dest.put(destOffset + 2, _t8 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code positiveX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer positiveX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfy + _selfz * _selfw;
        double _t8 = _selfx * _selfz - _selfy * _selfw;
        double _t12 = 0.5 * (_selfx * _selfx + _selfw * _selfw - _selfy * _selfy - _selfz * _selfz);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t12 * _t15);
            dest.put(destOffset + 1, _t7 * _t15);
            dest.put(destOffset + 2, _t8 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer positiveY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.positiveY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.positiveY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.positiveY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.positiveY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfw, _selfy * _selfz);
        double _t8 = java.lang.Math.fma(_selfx, _selfy, -_selfz * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(-_selfz, _selfz, java.lang.Math.fma(_selfy, _selfy, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t8 * _t15);
            dest.put(destOffset + 1, _t12 * _t15);
            dest.put(destOffset + 2, _t7 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code positiveY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer positiveY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfw + _selfy * _selfz;
        double _t8 = _selfx * _selfy - _selfz * _selfw;
        double _t12 = 0.5 * (_selfy * _selfy + _selfw * _selfw - _selfz * _selfz - _selfx * _selfx);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t8 * _t15);
            dest.put(destOffset + 1, _t12 * _t15);
            dest.put(destOffset + 2, _t7 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer positiveZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.positiveZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.positiveZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.positiveZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.positiveZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer positiveZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return positiveZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = java.lang.Math.fma(_selfx, _selfz, _selfy * _selfw);
        double _t8 = java.lang.Math.fma(_selfy, _selfz, -_selfx * _selfw);
        double _t12 = 0.5 * java.lang.Math.fma(-_selfy, _selfy, java.lang.Math.fma(-_selfx, _selfx, java.lang.Math.fma(_selfz, _selfz, _selfw * _selfw)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t7 * _t15);
            dest.put(destOffset + 1, _t8 * _t15);
            dest.put(destOffset + 2, _t12 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    /** {@code positiveZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer positiveZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t7 = _selfx * _selfz + _selfy * _selfw;
        double _t8 = _selfy * _selfz - _selfx * _selfw;
        double _t12 = 0.5 * (_selfz * _selfz + _selfw * _selfw - _selfx * _selfx - _selfy * _selfy);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            dest.put(destOffset, _t7 * _t15);
            dest.put(destOffset + 1, _t8 * _t15);
            dest.put(destOffset + 2, _t12 * _t15);
        } else {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, 0.0);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer pow_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.pow_unsafe(_destBase, _srcBase, t);
        return dest;
    }

    public static java.nio.DoubleBuffer pow_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.pow(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.pow_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.pow_apiGet(dest, destOffset, src, srcOffset, t);
        return dest;
    }

    public static java.nio.DoubleBuffer pow_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_apiGet_mulAdd(dest, destOffset, src, srcOffset, t);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t14 = Math.exp(t == 0.0 ? 0.0 : t * 0.5 * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)));
        if (!(_t14 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_unsafe(dest, destOffset, src, srcOffset, t);
            return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_api(dest, destOffset, src, srcOffset, t);
        }
        double _t15 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        double _t16 = Math.sinWithCos(_t7) * _t14;
        dest.put(destOffset, _t16 * (_selfx * _t15));
        dest.put(destOffset + 1, _t16 * (_selfy * _t15));
        dest.put(destOffset + 2, _t16 * (_selfz * _t15));
        dest.put(destOffset + 3, _t14 * (_t2 > 0.0 ? Math.cosWithSin(_t7) : 1.0));
        return dest;
    }

    /** {@code pow_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer pow_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t14 = Math.exp(t == 0.0 ? 0.0 : t * 0.5 * Math.log(_selfw * _selfw + _t2));
        if (!(_t14 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_unsafe(dest, destOffset, src, srcOffset, t);
            return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_api(dest, destOffset, src, srcOffset, t);
        }
        double _t15 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        double _t16 = Math.sinWithCos(_t7) * _t14;
        dest.put(destOffset, _t16 * (_selfx * _t15));
        dest.put(destOffset + 1, _t16 * (_selfy * _t15));
        dest.put(destOffset + 2, _t16 * (_selfz * _t15));
        dest.put(destOffset + 3, _t14 * (_t2 > 0.0 ? Math.cosWithSin(_t7) : 1.0));
        return dest;
    }

    public static java.nio.DoubleBuffer pow_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_unsafe(dest, destOffset, src, srcOffset, t);
        return DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_api(dest, destOffset, src, srcOffset, t);
    }

    public static java.nio.DoubleBuffer pow_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.pow_degenerate_unsafe(_destBase, _srcBase, t);
        return dest;
    }

    public static java.nio.DoubleBuffer pow_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.pow_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.pow_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, t);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.pow_degenerate_apiGet(dest, destOffset, src, srcOffset, t);
        return dest;
    }

    public static java.nio.DoubleBuffer pow_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset, t);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        dest.put(destOffset, _t15 * (_t15 * (_t9 * (_selfx * _t16))));
        dest.put(destOffset + 1, _t15 * (_t15 * (_t9 * (_selfy * _t16))));
        dest.put(destOffset + 2, _t15 * (_t15 * (_t9 * (_selfz * _t16))));
        dest.put(destOffset + 3, _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0)));
        return dest;
    }

    /** {@code pow_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer pow_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double t) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), _selfw);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(_selfw * _selfw + _t2))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        dest.put(destOffset, _t15 * (_t15 * (_t9 * (_selfx * _t16))));
        dest.put(destOffset + 1, _t15 * (_t15 * (_t9 * (_selfy * _t16))));
        dest.put(destOffset + 2, _t15 * (_t15 * (_t9 * (_selfz * _t16))));
        dest.put(destOffset + 3, _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0)));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double step) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, targetX, targetY, targetZ, targetW, step);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double step) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, targetX, targetY, targetZ, targetW, step);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, targetX, targetY, targetZ, targetW, step);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, step);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double step) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, step);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, step);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double step) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = java.lang.Math.fma(_selfw, targetW, java.lang.Math.fma(_selfz, targetZ, java.lang.Math.fma(_selfx, targetX, _selfy * targetY)));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = java.lang.Math.fma(-targetW, _t13, _selfw);
        double _t15 = java.lang.Math.fma(-targetZ, _t13, _selfz);
        double _t16 = java.lang.Math.fma(-targetX, _t13, _selfx);
        double _t17 = java.lang.Math.fma(-targetY, _t13, _selfy);
        double _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25, _t21, _t12));
        double _t27 = java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5));
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        return rotateTowards_apiGet_fma_s10fe4e93_1(dest, destOffset, java.lang.Math.fma(_selfx, _t28, targetX * _t29), java.lang.Math.fma(_selfw, _t28, targetW * _t29), java.lang.Math.fma(_selfz, _t28, targetZ * _t29), java.lang.Math.fma(_selfy, _t28, targetY * _t29));
    }

    /** Piece 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_s10fe4e93_1(java.nio.DoubleBuffer dest, int destOffset, double _t34, double _t35, double _t36, double _t37) {
        double _t42 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        dest.put(destOffset, _t34 * _t42);
        dest.put(destOffset + 1, _t37 * _t42);
        dest.put(destOffset + 2, _t36 * _t42);
        dest.put(destOffset + 3, _t35 * _t42);
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double step) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = _selfw * targetW + (_selfz * targetZ + (_selfx * targetX + _selfy * targetY));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = _selfw - targetW * _t13;
        double _t15 = _selfz - targetZ * _t13;
        double _t16 = _selfx - targetX * _t13;
        double _t17 = _selfy - targetY * _t13;
        double _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * (0.25 * _t21 + _t12));
        double _t27 = Math.cosWithSin(_t5) - _t25 * _t12;
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        return rotateTowards_apiGet_mulAdd_sd9995f1a_1(dest, destOffset, _selfx * _t28 + targetX * _t29, _selfw * _t28 + targetW * _t29, _selfz * _t28 + targetZ * _t29, _selfy * _t28 + targetY * _t29);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_sd9995f1a_1(java.nio.DoubleBuffer dest, int destOffset, double _t34, double _t35, double _t36, double _t37) {
        double _t42 = 1.0 / java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        dest.put(destOffset, _t34 * _t42);
        dest.put(destOffset + 1, _t37 * _t42);
        dest.put(destOffset + 2, _t36 * _t42);
        dest.put(destOffset + 3, _t35 * _t42);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double step) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _targetBase = UnsafeOpsHolder.U.getLong(target, UnsafeCopy.BB_ADDRESS_OFFSET) + targetOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _targetBase, step);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double step) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && target.hasArray() && targetOffset >= 0 && targetOffset <= target.limit() - 4) {
            DoubleQuatOps.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, target.array(), target.arrayOffset() + targetOffset, step);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && target.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(target.duplicate().position(0)), targetOffset * 8L, step);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, target, targetOffset, step);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double step) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, target, targetOffset, step);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, step);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double step) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = java.lang.Math.fma(_selfw, _targetw, java.lang.Math.fma(_selfz, _targetz, java.lang.Math.fma(_selfx, _targetx, _selfy * _targety)));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = java.lang.Math.fma(-_targetw, _t13, _selfw);
        double _t15 = java.lang.Math.fma(-_targetz, _t13, _selfz);
        double _t16 = java.lang.Math.fma(-_targetx, _t13, _selfx);
        double _t17 = java.lang.Math.fma(-_targety, _t13, _selfy);
        double _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25, _t21, _t12));
        return rotateTowards_apiGet_fma_s83144186_1(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _targetx, _targety, _targetz, _targetw, _t13, _t25, java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5)));
    }

    /** Piece 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_s83144186_1(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _targetx, double _targety, double _targetz, double _targetw, double _t13, double _t25, double _t27) {
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        double _t34 = java.lang.Math.fma(_selfx, _t28, _targetx * _t29);
        double _t35 = java.lang.Math.fma(_selfw, _t28, _targetw * _t29);
        double _t36 = java.lang.Math.fma(_selfz, _t28, _targetz * _t29);
        double _t37 = java.lang.Math.fma(_selfy, _t28, _targety * _t29);
        double _t42 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        dest.put(destOffset, _t34 * _t42);
        dest.put(destOffset + 1, _t37 * _t42);
        dest.put(destOffset + 2, _t36 * _t42);
        dest.put(destOffset + 3, _t35 * _t42);
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer target, int targetOffset, double step) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _targetx = target.get(targetOffset);
        double _targety = target.get(targetOffset + 1);
        double _targetz = target.get(targetOffset + 2);
        double _targetw = target.get(targetOffset + 3);
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = _selfw * _targetw + (_selfz * _targetz + (_selfx * _targetx + _selfy * _targety));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = _selfw - _targetw * _t13;
        double _t15 = _selfz - _targetz * _t13;
        double _t16 = _selfx - _targetx * _t13;
        double _t17 = _selfy - _targety * _t13;
        double _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * (0.25 * _t21 + _t12));
        double _t27 = Math.cosWithSin(_t5) - _t25 * _t12;
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        return rotateTowards_apiGet_mulAdd_s344e3b9b_1(dest, destOffset, _selfy, _selfz, _targety, _targetz, _t28, _t29, _selfx * _t28 + _targetx * _t29, _selfw * _t28 + _targetw * _t29);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_s344e3b9b_1(java.nio.DoubleBuffer dest, int destOffset, double _selfy, double _selfz, double _targety, double _targetz, double _t28, double _t29, double _t34, double _t35) {
        double _t36 = _selfz * _t28 + _targetz * _t29;
        double _t37 = _selfy * _t28 + _targety * _t29;
        double _t42 = 1.0 / java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        dest.put(destOffset, _t34 * _t42);
        dest.put(destOffset + 1, _t37 * _t42);
        dest.put(destOffset + 2, _t36 * _t42);
        dest.put(destOffset + 3, _t35 * _t42);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_apiGet_fma_s87eca8c2_1(dest, destOffset, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)));
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s87eca8c2_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t45) {
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_apiGet_fma_s87eca8c2_2(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, _t45, java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s87eca8c2_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_apiGet_fma_s87eca8c2_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s87eca8c2_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t107, double _t108, double _t109, double _t110) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_apiGet_mulAdd_sf3e5fda3_1(dest, destOffset, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sf3e5fda3_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t45) {
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_apiGet_mulAdd_sf3e5fda3_2(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, _t45, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sf3e5fda3_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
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
        dest.put(destOffset, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        dest.put(destOffset + 1, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        dest.put(destOffset + 2, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        dest.put(destOffset + 3, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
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
        return lookAlong_rh_apiGet_fma_s5ed400d8_1(dest, destOffset, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, _t14, _t15, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31));
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s5ed400d8_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_apiGet_fma_s5ed400d8_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s5ed400d8_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_apiGet_fma_s5ed400d8_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s5ed400d8_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t108, double _t109, double _t110, double _t111) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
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
        return lookAlong_rh_apiGet_mulAdd_s6675d859_1(dest, destOffset, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, _t14, _t15, dirY * _t13, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s6675d859_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_apiGet_mulAdd_s6675d859_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s6675d859_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        dest.put(destOffset + 1, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        dest.put(destOffset + 2, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        dest.put(destOffset + 3, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_apiGet_fma_s60585bec_1(dest, destOffset, _dirx, _diry, _dirz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s60585bec_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29) {
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        double _t32 = java.lang.Math.fma(-_t21, _t28, 1.0);
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        return lookAlong_lh_apiGet_fma_s60585bec_2(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32))), 0.5 / java.lang.Math.sqrt(_t62));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s60585bec_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2) {
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t65);
        double _t107, _t108, _t109, _t110;
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_apiGet_fma_s60585bec_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s60585bec_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t107, double _t108, double _t109, double _t110) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_apiGet_mulAdd_sb84b28f3_1(dest, destOffset, _dirx, _diry, _dirz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sb84b28f3_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30) {
        double _t31 = _t23 * _t28;
        double _t32 = 1.0 - _t21 * _t28;
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_apiGet_mulAdd_sb84b28f3_2(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sb84b28f3_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
        double _t107, _t108, _t109, _t110;
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0) {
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
        dest.put(destOffset, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        dest.put(destOffset + 1, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        dest.put(destOffset + 2, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        dest.put(destOffset + 3, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        return lookAlong_rh_apiGet_fma_s31fbd902_1(dest, destOffset, _dirx, _diry, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t23, _t24, _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s31fbd902_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29) {
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_apiGet_fma_s31fbd902_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s31fbd902_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_apiGet_fma_s31fbd902_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s31fbd902_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t108, double _t109, double _t110, double _t111) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s87b77191_1(dest, destOffset, _dirx, _diry, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t23, _t24, _t29, _t23 * _t29);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s87b77191_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29, double _t30) {
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_apiGet_mulAdd_s87b77191_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s87b77191_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        dest.put(destOffset + 1, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        dest.put(destOffset + 2, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        dest.put(destOffset + 3, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_apiGet_fma_s596ca809_1(dest, destOffset, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)));
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s596ca809_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t45) {
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t65 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return lookAlong_lh_apiGet_fma_s596ca809_2(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, _t45, java.lang.Math.fma(dirY, _t12, _t47), java.lang.Math.fma(dirY, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s596ca809_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_apiGet_fma_s596ca809_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s596ca809_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t107, double _t108, double _t109, double _t110) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t21 = detCold(upY, upZ, dirY, dirZ) * _t12;
        double _t22 = detCold(upX, upY, dirX, dirY) * _t12;
        double _t23 = detCold(upZ, upX, dirZ, dirX) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return lookAlong_lh_apiGet_mulAdd_sc1b17570_1(dest, destOffset, dirY, dirZ, _selfx, _selfy, _selfz, _selfw, -dirZ, _t12, _t13, _t14, dirY * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sc1b17570_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t45) {
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_apiGet_mulAdd_sc1b17570_2(dest, destOffset, dirZ, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _t33, _t37, _t45, dirY * _t12 + _t47, dirY * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sc1b17570_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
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
        dest.put(destOffset, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        dest.put(destOffset + 1, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        dest.put(destOffset + 2, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        dest.put(destOffset + 3, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return lookAlong_rh_apiGet_fma_s71be8d0b_1(dest, destOffset, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, _t14, _t15, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, _t24 * _t29, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31));
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s71be8d0b_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_apiGet_fma_s71be8d0b_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s71be8d0b_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_apiGet_fma_s71be8d0b_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s71be8d0b_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t108, double _t109, double _t110, double _t111) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t13;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t13;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return lookAlong_rh_apiGet_mulAdd_s44106ca_1(dest, destOffset, dirY, _selfx, _selfy, _selfz, _selfw, -dirZ, _t13, _t14, _t15, dirY * _t13, dirZ * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s44106ca_1(java.nio.DoubleBuffer dest, int destOffset, double dirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_apiGet_mulAdd_s44106ca_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s44106ca_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        dest.put(destOffset + 1, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        dest.put(destOffset + 2, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        dest.put(destOffset + 3, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_apiGet_fma_sda01a79f_1(dest, destOffset, _dirx, _diry, _dirz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_sda01a79f_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29) {
        double _t30 = _t22 * _t28;
        double _t31 = _t23 * _t28;
        double _t32 = java.lang.Math.fma(-_t21, _t28, 1.0);
        double _t47 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        return lookAlong_lh_apiGet_fma_sda01a79f_2(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t47), java.lang.Math.fma(_diry, _t12, -_t47), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32))), 0.5 / java.lang.Math.sqrt(_t62));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_sda01a79f_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2) {
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t65);
        double _t107, _t108, _t109, _t110;
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t110, _selfw * _t107) + java.lang.Math.fma(_selfy, _t108, -(_selfz * _t109)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t110, _selfz * _t107) + java.lang.Math.fma(_selfw, _t109, -_selfx * _t108));
        return lookAlong_lh_apiGet_fma_sda01a79f_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t107, _t108, _t109, _t110);
    }

    /** Piece 4 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_sda01a79f_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t107, double _t108, double _t109, double _t110) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t109, _selfw * _t108) + java.lang.Math.fma(_selfz, _t110, -(_selfy * _t107)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t110, -_selfx * _t107) - java.lang.Math.fma(_selfy, _t109, _selfz * _t108));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_lh_apiGet_mulAdd_scdac660_1(dest, destOffset, _dirx, _diry, _dirz, _selfx, _selfy, _selfz, _selfw, -_dirz, _t12, _dirz * _t12, _dirx * _t12, _diry * _t12, _t21, _t22, _t23, _t28, _t21 * _t28, _t22 * _t28, _t23 * _t28);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_scdac660_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t22, double _t23, double _t28, double _t29, double _t30, double _t31) {
        double _t32 = 1.0 - _t21 * _t28;
        double _t47 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t65 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return lookAlong_lh_apiGet_mulAdd_scdac660_2(dest, destOffset, _dirz, _selfx, _selfy, _selfz, _selfw, _t12, _t13, _t21, _t28, _t29, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, _diry * _t12 + _t47, _diry * _t12 - _t47, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t59), 0.5 / java.lang.Math.sqrt(_t61), _t65, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t65));
    }

    /** Piece 3 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_scdac660_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _selfx, double _selfy, double _selfz, double _selfw, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t37, double _t45, double _t50, double _t52, double _t55, double _t56, double _t59, double _t61, double _t62, double _sp0, double _sp3, double _t65, double _sp2, double _sp1) {
        double _t107, _t108, _t109, _t110;
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0) {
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
        dest.put(destOffset, _selfx * _t110 + _selfw * _t107 + (_selfy * _t108 - _selfz * _t109));
        dest.put(destOffset + 1, _selfy * _t110 + _selfz * _t107 + (_selfw * _t109 - _selfx * _t108));
        dest.put(destOffset + 2, _selfx * _t109 + _selfw * _t108 + (_selfz * _t110 - _selfy * _t107));
        dest.put(destOffset + 3, _selfw * _t110 - _selfx * _t107 - (_selfy * _t109 + _selfz * _t108));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        return lookAlong_rh_apiGet_fma_s386337c9_1(dest, destOffset, _dirx, _diry, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t23, _t24, _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s386337c9_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29) {
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        double _t32 = _t24 * _t29;
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t63 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t67 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return lookAlong_rh_apiGet_fma_s386337c9_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s386337c9_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t109, _selfw * _t110) + java.lang.Math.fma(_selfy, _t111, -(_selfz * _t108)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t109, _selfz * _t110) + java.lang.Math.fma(_selfw, _t108, -_selfx * _t111));
        return lookAlong_rh_apiGet_fma_s386337c9_3(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t108, _t109, _t110, _t111);
    }

    /** Piece 4 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s386337c9_3(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t108, double _t109, double _t110, double _t111) {
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t108, _selfw * _t111) + java.lang.Math.fma(_selfz, _t109, -(_selfy * _t110)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t109, -_selfx * _t110) - java.lang.Math.fma(_selfy, _t108, _selfz * _t111));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s552e3892_1(dest, destOffset, _dirx, _diry, _selfx, _selfy, _selfz, _selfw, -_dirz, _t13, _dirx * _t13, _dirz * _t13, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t23, _t24, _t29, _t23 * _t29, _t22 * _t29);
    }

    /** Piece 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s552e3892_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t23, double _t24, double _t29, double _t30, double _t31) {
        double _t32 = _t24 * _t29;
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t63 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t67 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return lookAlong_rh_apiGet_mulAdd_s552e3892_2(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t0, _t13, _t15, _t22, _t29, _t31, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, 0.5 / java.lang.Math.sqrt(_t60), _t63, 0.5 / java.lang.Math.sqrt(_t63), _t67, 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t67));
    }

    /** Piece 3 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s552e3892_2(java.nio.DoubleBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t54, double _t56, double _t57, double _t60, double _t61, double _sp1, double _t63, double _sp3, double _t67, double _sp0, double _sp2) {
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
        dest.put(destOffset, _selfx * _t109 + _selfw * _t110 + (_selfy * _t111 - _selfz * _t108));
        dest.put(destOffset + 1, _selfy * _t109 + _selfz * _t110 + (_selfw * _t108 - _selfx * _t111));
        dest.put(destOffset + 2, _selfx * _t108 + _selfw * _t111 + (_selfz * _t109 - _selfy * _t110));
        dest.put(destOffset + 3, _selfw * _t109 - _selfx * _t110 - (_selfy * _t108 + _selfz * _t111));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationAxis_unsafe(_destBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_api(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationAxis(dest.array(), dest.arrayOffset() + destOffset, angle, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle, axisX, axisY, axisZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationAxis_apiGet(dest, destOffset, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dest.put(destOffset, axisX * _t1);
        dest.put(destOffset + 1, axisY * _t1);
        dest.put(destOffset + 2, axisZ * _t1);
        dest.put(destOffset + 3, Math.cosWithSin(_t0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationAxis_unsafe(_destBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            DoubleQuatOps.makeRotationAxis(dest.array(), dest.arrayOffset() + destOffset, axis.array(), axis.arrayOffset() + axisOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationAxis_apiGet(dest, destOffset, axis, axisOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dest.put(destOffset, axis.get(axisOffset) * _t1);
        dest.put(destOffset + 1, _axisy * _t1);
        dest.put(destOffset + 2, _axisz * _t1);
        dest.put(destOffset + 3, Math.cosWithSin(_t0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        return makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_1(dest, destOffset, dirZ, -dirZ, _t12, _t13, _t14, _t21, _t23, _t28, _t29, _t30, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_t15, _t30, -(_t13 * _t31)), java.lang.Math.fma(dirY, _t12, _t46), java.lang.Math.fma(dirY, _t12, -_t46));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_1(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t21, double _t23, double _t28, double _t29, double _t30, double _t32, double _t33, double _t38, double _t45, double _t48, double _t50, double _t51) {
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_2(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _t50, _t51, java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        return makeRotationLookAlong_lh_apiGet_mulAdd_s8be3121c_1(dest, destOffset, dirZ, -dirZ, _t12, _t13, _t14, _t21, _t28, _t29, _t30, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t46, dirY * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_s8be3121c_1(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t21, double _t28, double _t29, double _t30, double _t32, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56) {
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_apiGet_mulAdd_s8be3121c_2(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _t50, _t51, _t55, _t56, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_s8be3121c_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        return makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_1(dest, destOffset, -dirZ, _t13, _t14, _t15, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(_t15, _t32, -_t16 * _t30), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t14, double _t15, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t34, double _t38, double _t46, double _t48, double _t52, double _t53) {
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t52, _t53, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        return makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_1(dest, destOffset, -dirZ, _t13, _t14, _t15, dirZ * _t13 + 1.0, _t22, _t29, _t30, _t31, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t14, double _t15, double _t17, double _t22, double _t29, double _t30, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57) {
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t52, _t53, _t56, _t57, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_apiGet_fma_s617741c5_1(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _t14, _diry * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s617741c5_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38) {
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_apiGet_fma_s617741c5_2(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t46), java.lang.Math.fma(_diry, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s617741c5_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = _dirz * _t12;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_1(dest, destOffset, _diry, _dirz, -_dirz, _t12, _t13, _t14, _diry * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0 - _t21 * _t28, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38, double _t45) {
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_2(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _diry * _t12 + _t46, _diry * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_1(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t15 = _dirz * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_1(dest, destOffset, _diry, -_dirz, _t13, _t14, _t15, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        return makeRotationLookAlong_lh_apiGet_fma_s6d89e086_1(dest, destOffset, dirZ, -dirZ, _t12, _t13, _t14, _t21, _t23, _t28, _t29, _t30, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(dirX, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14), java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_t15, _t30, -(_t13 * _t31)), java.lang.Math.fma(dirY, _t12, _t46), java.lang.Math.fma(dirY, _t12, -_t46));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s6d89e086_1(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t21, double _t23, double _t28, double _t29, double _t30, double _t32, double _t33, double _t38, double _t45, double _t48, double _t50, double _t51) {
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_apiGet_fma_s6d89e086_2(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _t50, _t51, java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s6d89e086_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        return makeRotationLookAlong_lh_apiGet_mulAdd_sd995de2f_1(dest, destOffset, dirZ, -dirZ, _t12, _t13, _t14, _t21, _t28, _t29, _t30, 1.0 - _t21 * _t28, dirX * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30, dirY * _t12 + _t46, dirY * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sd995de2f_1(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t0, double _t12, double _t13, double _t14, double _t21, double _t28, double _t29, double _t30, double _t32, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56) {
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (dirZ * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = dirZ * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_apiGet_mulAdd_sd995de2f_2(dest, destOffset, dirZ, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _t50, _t51, _t55, _t56, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sd995de2f_2(java.nio.DoubleBuffer dest, int destOffset, double dirZ, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (dirZ * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        return makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_1(dest, destOffset, -dirZ, _t13, _t14, _t15, java.lang.Math.fma(dirZ, _t13, 1.0), _t22, _t24, _t29, _t30, _t31, java.lang.Math.fma(dirX, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14), java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(_t15, _t32, -_t16 * _t30), java.lang.Math.fma(-dirY, _t13, _t47), -_t16 - _t47);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t14, double _t15, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t34, double _t38, double _t46, double _t48, double _t52, double _t53) {
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t52, _t53, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        return makeRotationLookAlong_rh_apiGet_mulAdd_sd40f1595_1(dest, destOffset, -dirZ, _t13, _t14, _t15, dirZ * _t13 + 1.0, _t22, _t29, _t30, _t31, dirX * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31, _t47 - dirY * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_sd40f1595_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t14, double _t15, double _t17, double _t22, double _t29, double _t30, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57) {
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_apiGet_mulAdd_sd40f1595_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t52, _t53, _t56, _t57, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_sd40f1595_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t8 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_apiGet_fma_s1a231b6_1(dest, destOffset, _diry, _dirz, -_dirz, _t12, _dirz * _t12, _t14, _diry * _t12, _t21, _t23, _t28, _t21 * _t28, _t30, _t23 * _t28, java.lang.Math.fma(-_t21, _t28, 1.0), java.lang.Math.fma(_dirx, _t12, _t30), java.lang.Math.fma(_t22, _t28, -_t14));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s1a231b6_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38) {
        double _t46 = java.lang.Math.fma(_t14, _t31, -(_t15 * _t29));
        double _t48 = java.lang.Math.fma(_t15, _t30, -(_t13 * _t31));
        double _t59 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(_dirz, _t12, 1.0))));
        double _t61 = java.lang.Math.fma(_t21, _t28, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(_t0, _t12, 1.0))));
        double _t62 = java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(-_t13, _t29, java.lang.Math.fma(_t14, _t30, _t32)));
        double _t63 = java.lang.Math.fma(_t13, _t29, java.lang.Math.fma(-_t14, _t30, java.lang.Math.fma(_t0, _t12, _t32)));
        return makeRotationLookAlong_lh_apiGet_fma_s1a231b6_2(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, java.lang.Math.fma(_t13, _t29, -(_t14 * _t30)), java.lang.Math.fma(_diry, _t12, _t46), java.lang.Math.fma(_diry, _t12, -_t46), java.lang.Math.fma(_t23, _t28, _t48), java.lang.Math.fma(-_t23, _t28, _t48), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s1a231b6_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (java.lang.Math.fma(_dirz, _t12, java.lang.Math.fma(_t21, _t28, _t45)) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t8 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t12 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t13 = _dirz * _t12;
        double _t14 = _dirx * _t12;
        double _t21 = detCold(_upy, _upz, _diry, _dirz) * _t12;
        double _t22 = detCold(_upx, _upy, _dirx, _diry) * _t12;
        double _t23 = detCold(_upz, _upx, _dirz, _dirx) * _t12;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t22 * _t28;
        return makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_1(dest, destOffset, _diry, _dirz, -_dirz, _t12, _t13, _t14, _diry * _t12, _t21, _t23, _t28, _t29, _t30, _t23 * _t28, 1.0 - _t21 * _t28, _dirx * _t12 + _t30, _t22 * _t28 - _t14, _t13 * _t29 - _t14 * _t30);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _dirz, double _t0, double _t12, double _t13, double _t14, double _t15, double _t21, double _t23, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t38, double _t45) {
        double _t46 = _t14 * _t31 - _t15 * _t29;
        double _t48 = _t15 * _t30 - _t13 * _t31;
        double _t59 = _t13 * _t29 + (_t21 * _t28 + (_dirz * _t12 + 1.0) - _t14 * _t30);
        double _t61 = _t21 * _t28 + (_t14 * _t30 + (_t0 * _t12 + 1.0) - _t13 * _t29);
        double _t62 = _dirz * _t12 + (_t14 * _t30 + _t32 - _t13 * _t29);
        double _t63 = _t13 * _t29 + (_t0 * _t12 + _t32 - _t14 * _t30);
        return makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_2(dest, destOffset, _dirz, _t12, _t13, _t21, _t28, _t29, _t33, _t38, _t45, _diry * _t12 + _t46, _diry * _t12 - _t46, _t23 * _t28 + _t48, _t48 - _t23 * _t28, _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_2(java.nio.DoubleBuffer dest, int destOffset, double _dirz, double _t12, double _t13, double _t21, double _t28, double _t29, double _t33, double _t38, double _t45, double _t50, double _t51, double _t55, double _t56, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp2, double _sp3, double _sp1) {
        if (_dirz * _t12 + (_t21 * _t28 + _t45) > 0.0) {
            dest.put(destOffset, _sp0 * _t51);
            dest.put(destOffset + 1, _sp0 * _t38);
            dest.put(destOffset + 2, _sp0 * _t56);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t59));
        } else {
            if (_t29 > Math.max(_t45, _t13)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t55);
                dest.put(destOffset + 2, _sp3 * _t33);
                dest.put(destOffset + 3, _sp3 * _t51);
            } else {
                if (_t45 > _t13) {
                    dest.put(destOffset, _sp1 * _t55);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 2, _sp1 * _t50);
                    dest.put(destOffset + 3, _sp1 * _t38);
                } else {
                    dest.put(destOffset, _sp2 * _t33);
                    dest.put(destOffset + 1, _sp2 * _t50);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 3, _sp2 * _t56);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            DoubleQuatOpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t9 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        return makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_1(dest, destOffset, _diry, -_dirz, _t13, _t14, _dirz * _t13, _diry * _t13, java.lang.Math.fma(_dirz, _t13, 1.0), _t22, _t24, _t29, _t30, _t22 * _t29, _t24 * _t29, java.lang.Math.fma(_dirx, _t13, _t30), java.lang.Math.fma(_t23, _t29, -_t14));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38) {
        double _t47 = java.lang.Math.fma(_t16, _t31, -_t14 * _t32);
        double _t48 = java.lang.Math.fma(_t15, _t32, -_t16 * _t30);
        double _t60 = java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, _t17)));
        double _t61 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(_t22, _t29, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t62 = java.lang.Math.fma(_t14, _t30, java.lang.Math.fma(-_t15, _t31, java.lang.Math.fma(-_t22, _t29, _t17)));
        double _t66 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t30, java.lang.Math.fma(_t15, _t31, java.lang.Math.fma(-_t22, _t29, 1.0))));
        return makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, java.lang.Math.fma(_t14, _t30, -_t15 * _t31), java.lang.Math.fma(-_diry, _t13, _t47), -_t16 - _t47, java.lang.Math.fma(_t24, _t29, _t48), java.lang.Math.fma(-_t24, _t29, _t48), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t22, _t29, _t46)) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t9 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t13 = _t9 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t9) : 0.0;
        double _t14 = _dirx * _t13;
        double _t15 = _dirz * _t13;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t13;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t13;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t13;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        double _t30 = _t23 * _t29;
        double _t31 = _t22 * _t29;
        return makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_1(dest, destOffset, _diry, -_dirz, _t13, _t14, _t15, _diry * _t13, _dirz * _t13 + 1.0, _t22, _t24, _t29, _t30, _t31, _t24 * _t29, _dirx * _t13 + _t30, _t23 * _t29 - _t14, _t14 * _t30 - _t15 * _t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_1(java.nio.DoubleBuffer dest, int destOffset, double _diry, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t22, double _t24, double _t29, double _t30, double _t31, double _t32, double _t34, double _t38, double _t46) {
        double _t47 = _t16 * _t31 - _t14 * _t32;
        double _t48 = _t15 * _t32 - _t16 * _t30;
        double _t60 = _t22 * _t29 + (_t15 * _t31 + _t17 - _t14 * _t30);
        double _t61 = _t14 * _t30 + (_t22 * _t29 + (_t0 * _t13 + 1.0) - _t15 * _t31);
        double _t62 = _t14 * _t30 + (_t17 - _t22 * _t29 - _t15 * _t31);
        double _t66 = _t0 * _t13 + (_t15 * _t31 + (1.0 - _t22 * _t29) - _t14 * _t30);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_2(dest, destOffset, _t0, _t13, _t15, _t22, _t29, _t31, _t34, _t38, _t46, _t47 - _diry * _t13, -_t16 - _t47, _t24 * _t29 + _t48, _t48 - _t24 * _t29, _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62), _t66, 0.5 / java.lang.Math.sqrt(_t66));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t13, double _t15, double _t22, double _t29, double _t31, double _t34, double _t38, double _t46, double _t52, double _t53, double _t56, double _t57, double _t60, double _t61, double _t62, double _sp3, double _sp0, double _sp1, double _t66, double _sp2) {
        if (_t0 * _t13 + (_t22 * _t29 + _t46) > 0.0) {
            dest.put(destOffset, _sp0 * _t53);
            dest.put(destOffset + 1, _sp0 * _t34);
            dest.put(destOffset + 2, _sp0 * _t57);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t61));
        } else {
            if (_t31 > Math.max(_t46, -_t15)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t60));
                dest.put(destOffset + 1, _sp3 * _t56);
                dest.put(destOffset + 2, _sp3 * _t38);
                dest.put(destOffset + 3, _sp3 * _t53);
            } else {
                if (_t46 > -_t15) {
                    dest.put(destOffset, _sp1 * _t56);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t52);
                    dest.put(destOffset + 3, _sp1 * _t34);
                } else {
                    dest.put(destOffset, _sp2 * _t38);
                    dest.put(destOffset + 1, _sp2 * _t52);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t66));
                    dest.put(destOffset + 3, _sp2 * _t57);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationTo_unsafe(_destBase, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_api(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationTo(dest.array(), dest.arrayOffset() + destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationTo_apiGet(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_apiGet_fma(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return makeRotationTo_apiGet_mulAdd(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
    }

    /** {@code makeRotationTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_fma_s50ef0c10_1(dest, destOffset, fromDirY, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma_s50ef0c10_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > 1.0E-13) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * fromDirY);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -fromDirY);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = fromDirX * _t5 - fromDirY * _t4;
        double _t15 = fromDirY * _t3 - fromDirZ * _t5;
        double _t16 = fromDirZ * _t4 - fromDirX * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_mulAdd_sf7f18e0f_1(dest, destOffset, fromDirY, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : fromDirY * fromDirY + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd_sf7f18e0f_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > 1.0E-13) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * fromDirY);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -fromDirY);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _fromDirBase = UnsafeOpsHolder.U.getLong(fromDir, UnsafeCopy.BB_ADDRESS_OFFSET) + fromDirOffset * 8L;
        long _toDirBase = UnsafeOpsHolder.U.getLong(toDir, UnsafeCopy.BB_ADDRESS_OFFSET) + toDirOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationTo_unsafe(_destBase, _fromDirBase, _toDirBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && fromDir.hasArray() && fromDirOffset >= 0 && fromDirOffset <= fromDir.limit() - 3 && toDir.hasArray() && toDirOffset >= 0 && toDirOffset <= toDir.limit() - 3) {
            DoubleQuatOps.makeRotationTo(dest.array(), dest.arrayOffset() + destOffset, fromDir.array(), fromDir.arrayOffset() + fromDirOffset, toDir.array(), toDir.arrayOffset() + toDirOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && fromDir.order() == java.nio.ByteOrder.nativeOrder() && toDir.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(fromDir.duplicate().position(0)), fromDirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(toDir.duplicate().position(0)), toDirOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationTo_apiGet(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_apiGet_fma(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset);
        return makeRotationTo_apiGet_mulAdd(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset);
    }

    /** {@code makeRotationTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t3 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t4 = _fromDirx + toDir.get(toDirOffset);
        double _t5 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        double _t14 = java.lang.Math.fma(_fromDirx, _t5, -(_fromDiry * _t4));
        double _t15 = java.lang.Math.fma(_fromDiry, _t3, -(_fromDirz * _t5));
        double _t16 = java.lang.Math.fma(_fromDirz, _t4, -(_fromDirx * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_fma_s58141b7f_1(dest, destOffset, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : java.lang.Math.fma(_fromDiry, _fromDiry, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma_s58141b7f_1(java.nio.DoubleBuffer dest, int destOffset, double _fromDiry, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > 1.0E-13) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * _fromDiry);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -_fromDiry);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t3 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t4 = _fromDirx + toDir.get(toDirOffset);
        double _t5 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        double _t14 = _fromDirx * _t5 - _fromDiry * _t4;
        double _t15 = _fromDiry * _t3 - _fromDirz * _t5;
        double _t16 = _fromDirz * _t4 - _fromDirx * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_mulAdd_sc2cd7b64_1(dest, destOffset, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : _fromDiry * _fromDiry + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd_sc2cd7b64_1(java.nio.DoubleBuffer dest, int destOffset, double _fromDiry, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > 1.0E-13) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * _fromDiry);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -_fromDiry);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationTo_unsafe(_destBase, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_api(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationTo(dest.array(), dest.arrayOffset() + destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationTo_apiGet(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_apiGet_fma(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return makeRotationTo_apiGet_mulAdd(dest, destOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
    }

    /** {@code makeRotationTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_fma_s6ae8c933_1(dest, destOffset, fromDirY, epsilon, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma_s6ae8c933_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double epsilon, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > epsilon) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * fromDirY);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -fromDirY);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = fromDirX * _t5 - fromDirY * _t4;
        double _t15 = fromDirY * _t3 - fromDirZ * _t5;
        double _t16 = fromDirZ * _t4 - fromDirX * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_mulAdd_se400be2c_1(dest, destOffset, fromDirY, epsilon, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : fromDirY * fromDirY + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd_se400be2c_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double epsilon, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > epsilon) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * fromDirY);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -fromDirY);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _fromDirBase = UnsafeOpsHolder.U.getLong(fromDir, UnsafeCopy.BB_ADDRESS_OFFSET) + fromDirOffset * 8L;
        long _toDirBase = UnsafeOpsHolder.U.getLong(toDir, UnsafeCopy.BB_ADDRESS_OFFSET) + toDirOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationTo_unsafe(_destBase, _fromDirBase, _toDirBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && fromDir.hasArray() && fromDirOffset >= 0 && fromDirOffset <= fromDir.limit() - 3 && toDir.hasArray() && toDirOffset >= 0 && toDirOffset <= toDir.limit() - 3) {
            DoubleQuatOps.makeRotationTo(dest.array(), dest.arrayOffset() + destOffset, fromDir.array(), fromDir.arrayOffset() + fromDirOffset, toDir.array(), toDir.arrayOffset() + toDirOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && fromDir.order() == java.nio.ByteOrder.nativeOrder() && toDir.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.makeRotationTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(fromDir.duplicate().position(0)), fromDirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(toDir.duplicate().position(0)), toDirOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationTo_apiGet(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTo_apiGet_fma(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
        return makeRotationTo_apiGet_mulAdd(dest, destOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
    }

    /** {@code makeRotationTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t3 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t4 = _fromDirx + toDir.get(toDirOffset);
        double _t5 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        double _t14 = java.lang.Math.fma(_fromDirx, _t5, -(_fromDiry * _t4));
        double _t15 = java.lang.Math.fma(_fromDiry, _t3, -(_fromDirz * _t5));
        double _t16 = java.lang.Math.fma(_fromDirz, _t4, -(_fromDirx * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_fma_s68bbafbc_1(dest, destOffset, epsilon, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(_fromDiry, _fromDiry, _t13 * _t13)));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_fma_s68bbafbc_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _fromDiry, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > epsilon) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * _fromDiry);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -_fromDiry);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    /** {@code makeRotationTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t3 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t4 = _fromDirx + toDir.get(toDirOffset);
        double _t5 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t13 = _t0 > _t1 ? -_fromDirx : _fromDirz;
        double _t14 = _fromDirx * _t5 - _fromDiry * _t4;
        double _t15 = _fromDiry * _t3 - _fromDirz * _t5;
        double _t16 = _fromDirz * _t4 - _fromDirx * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        return makeRotationTo_apiGet_mulAdd_s1176867_1(dest, destOffset, epsilon, _fromDiry, _t0, _t1, _t13, _t14, _t15, _t16, _t27, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : _fromDiry * _fromDiry + _t13 * _t13));
    }

    /** Piece 2 of {@code makeRotationTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTo_apiGet_mulAdd_s1176867_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _fromDiry, double _t0, double _t1, double _t13, double _t14, double _t15, double _t16, double _t27, double _t29) {
        if (_t27 > epsilon) {
            dest.put(destOffset, _t29 * _t15);
            dest.put(destOffset + 1, _t29 * _t16);
            dest.put(destOffset + 2, _t29 * _t14);
            dest.put(destOffset + 3, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                dest.put(destOffset, _t29 * _fromDiry);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, 0.0);
                dest.put(destOffset + 3, 0.0);
            } else {
                dest.put(destOffset, 0.0);
                dest.put(destOffset + 1, _t29 * _t13);
                dest.put(destOffset + 2, _t29 * -_fromDiry);
                dest.put(destOffset + 3, 0.0);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationX_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationX(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationX_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = 0.5 * angle;
        dest.put(destOffset, Math.sinWithCos(_t0));
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, Math.cosWithSin(_t0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationXYZ_unsafe(_destBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_api(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationXYZ(dest.array(), dest.arrayOffset() + destOffset, angleX, angleY, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleX, angleY, angleZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationXYZ_apiGet(dest, destOffset, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_apiGet_mulAdd(dest, destOffset, angleX, angleY, angleZ);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        dest.put(destOffset + 2, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        return dest;
    }

    /** {@code makeRotationXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dest.put(destOffset, _t9 * _t5 + _t10 * _t8);
        dest.put(destOffset + 1, _t10 * _t5 - _t9 * _t8);
        dest.put(destOffset + 2, _t11 * _t5 + _t12 * _t8);
        dest.put(destOffset + 3, _t12 * _t5 - _t11 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationXZY_unsafe(_destBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_api(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationXZY(dest.array(), dest.arrayOffset() + destOffset, angleX, angleZ, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleX, angleZ, angleY);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationXZY_apiGet(dest, destOffset, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_apiGet_mulAdd(dest, destOffset, angleX, angleZ, angleY);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t9, _t8, _t10 * _t5));
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        return dest;
    }

    /** {@code makeRotationXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dest.put(destOffset, _t9 * _t5 - _t10 * _t8);
        dest.put(destOffset + 1, _t11 * _t8 - _t12 * _t5);
        dest.put(destOffset + 2, _t9 * _t8 + _t10 * _t5);
        dest.put(destOffset + 3, _t12 * _t8 + _t11 * _t5);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationY_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationY(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationY_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = 0.5 * angle;
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, Math.sinWithCos(_t0));
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, Math.cosWithSin(_t0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationYXZ_unsafe(_destBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_api(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationYXZ(dest.array(), dest.arrayOffset() + destOffset, angleY, angleX, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleY, angleX, angleZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationYXZ_apiGet(dest, destOffset, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_apiGet_mulAdd(dest, destOffset, angleY, angleX, angleZ);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)));
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        return dest;
    }

    /** {@code makeRotationYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dest.put(destOffset, _t9 * _t5 + _t10 * _t8);
        dest.put(destOffset + 1, _t10 * _t5 - _t9 * _t8);
        dest.put(destOffset + 2, _t11 * _t8 - _t12 * _t5);
        dest.put(destOffset + 3, _t12 * _t8 + _t11 * _t5);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationYZX_unsafe(_destBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_api(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationYZX(dest.array(), dest.arrayOffset() + destOffset, angleY, angleZ, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleY, angleZ, angleX);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationYZX_apiGet(dest, destOffset, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_apiGet_mulAdd(dest, destOffset, angleY, angleZ, angleX);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, _t10 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        dest.put(destOffset + 2, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        return dest;
    }

    /** {@code makeRotationYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        dest.put(destOffset, _t9 * _t5 + _t10 * _t8);
        dest.put(destOffset + 1, _t11 * _t5 + _t12 * _t8);
        dest.put(destOffset + 2, _t12 * _t5 - _t11 * _t8);
        dest.put(destOffset + 3, _t10 * _t5 - _t9 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationZ_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZ_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationZ(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationZ_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = 0.5 * angle;
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, Math.sinWithCos(_t0));
        dest.put(destOffset + 3, Math.cosWithSin(_t0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationZXY_unsafe(_destBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_api(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationZXY(dest.array(), dest.arrayOffset() + destOffset, angleZ, angleX, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleZ, angleX, angleY);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationZXY_apiGet(dest, destOffset, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_apiGet_mulAdd(dest, destOffset, angleZ, angleX, angleY);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, _t10 * -_t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        dest.put(destOffset + 2, java.lang.Math.fma(_t9, _t8, _t10 * _t5));
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        return dest;
    }

    /** {@code makeRotationZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dest.put(destOffset, _t9 * _t5 - _t10 * _t8);
        dest.put(destOffset + 1, _t11 * _t5 + _t12 * _t8);
        dest.put(destOffset + 2, _t9 * _t8 + _t10 * _t5);
        dest.put(destOffset + 3, _t12 * _t5 - _t11 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        DoubleQuatOpsKernelsAddress.makeRotationZYX_unsafe(_destBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_api(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            DoubleQuatOps.makeRotationZYX(dest.array(), dest.arrayOffset() + destOffset, angleZ, angleY, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            DoubleQuatOpsKernelsSegment.makeRotationZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleZ, angleY, angleX);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.makeRotationZYX_apiGet(dest, destOffset, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_apiGet_mulAdd(dest, destOffset, angleZ, angleY, angleX);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        dest.put(destOffset, java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t11, _t8, _t12 * _t5));
        dest.put(destOffset + 2, java.lang.Math.fma(_t12, _t8, -(_t11 * _t5)));
        dest.put(destOffset + 3, java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        return dest;
    }

    /** {@code makeRotationZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        dest.put(destOffset, _t9 * _t5 - _t10 * _t8);
        dest.put(destOffset + 1, _t11 * _t8 + _t12 * _t5);
        dest.put(destOffset + 2, _t12 * _t8 - _t11 * _t5);
        dest.put(destOffset + 3, _t10 * _t5 + _t9 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.preRotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.preRotateX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.preRotateX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.preRotateX_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, _selfw * _t2));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, -(_selfz * _t2)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t2, _selfz * _t1));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 + _selfw * _t2);
            dest.put(destOffset + 1, _selfy * _t1 - _selfz * _t2);
            dest.put(destOffset + 2, _selfy * _t2 + _selfz * _t1);
            dest.put(destOffset + 3, _selfw * _t1 - _selfx * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer preRotateY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.preRotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.preRotateY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.preRotateY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.preRotateY_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, _selfz * _t2));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, _selfw * _t2));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, -(_selfx * _t2)));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfy * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 + _selfz * _t2);
            dest.put(destOffset + 1, _selfy * _t1 + _selfw * _t2);
            dest.put(destOffset + 2, _selfz * _t1 - _selfx * _t2);
            dest.put(destOffset + 3, _selfw * _t1 - _selfy * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer preRotateZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.preRotateZ_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.preRotateZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.preRotateZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.preRotateZ_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, -(_selfy * _t2)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t2, _selfy * _t1));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, _selfw * _t2));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfz * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 - _selfy * _t2);
            dest.put(destOffset + 1, _selfx * _t2 + _selfy * _t1);
            dest.put(destOffset + 2, _selfz * _t1 + _selfw * _t2);
            dest.put(destOffset + 3, _selfw * _t1 - _selfz * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer rotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle, axisX, axisY, axisZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateAxis_apiGet(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(axisX, _selfw, java.lang.Math.fma(axisZ, _selfy, -(axisY * _selfz))) * _t2));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(axisY, _selfw, java.lang.Math.fma(axisX, _selfz, -(axisZ * _selfx))) * _t2));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(axisZ, _selfw, java.lang.Math.fma(axisY, _selfx, -(axisX * _selfy))) * _t2));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy)) * _t2));
        return dest;
    }

    /** {@code rotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        dest.put(destOffset, _selfx * _t1 + (axisX * _selfw + (axisZ * _selfy - axisY * _selfz)) * _t2);
        dest.put(destOffset + 1, _selfy * _t1 + (axisY * _selfw + (axisX * _selfz - axisZ * _selfx)) * _t2);
        dest.put(destOffset + 2, _selfz * _t1 + (axisZ * _selfw + (axisY * _selfx - axisX * _selfy)) * _t2);
        dest.put(destOffset + 3, _selfw * _t1 - (axisZ * _selfz + (axisX * _selfx + axisY * _selfy)) * _t2);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            DoubleQuatOps.rotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateAxis_apiGet(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, java.lang.Math.fma(_axisx, _selfw, java.lang.Math.fma(_axisz, _selfy, -(_axisy * _selfz))) * _t2));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, java.lang.Math.fma(_axisy, _selfw, java.lang.Math.fma(_axisx, _selfz, -(_axisz * _selfx))) * _t2));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, java.lang.Math.fma(_axisz, _selfw, java.lang.Math.fma(_axisy, _selfx, -(_axisx * _selfy))) * _t2));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy)) * _t2));
        return dest;
    }

    /** {@code rotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        dest.put(destOffset, _selfx * _t1 + (_axisx * _selfw + (_axisz * _selfy - _axisy * _selfz)) * _t2);
        dest.put(destOffset + 1, _selfy * _t1 + (_axisy * _selfw + (_axisx * _selfz - _axisz * _selfx)) * _t2);
        dest.put(destOffset + 2, _selfz * _t1 + (_axisz * _selfw + (_axisy * _selfx - _axisx * _selfy)) * _t2);
        dest.put(destOffset + 3, _selfw * _t1 - (_axisz * _selfz + (_axisx * _selfx + _axisy * _selfy)) * _t2);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTo_unsafe(_destBase, _srcBase, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateTo(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTo_apiGet(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_apiGet_fma(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        return rotateTo_apiGet_mulAdd(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
    }

    /** {@code rotateTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_apiGet_fma_s7d4c78de_1(dest, destOffset, fromDirY, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma_s7d4c78de_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_apiGet_mulAdd_sc7c5781b_1(dest, destOffset, fromDirY, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd_sc7c5781b_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        dest.put(destOffset + 1, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        dest.put(destOffset + 2, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        dest.put(destOffset + 3, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _fromDirBase = UnsafeOpsHolder.U.getLong(fromDir, UnsafeCopy.BB_ADDRESS_OFFSET) + fromDirOffset * 8L;
        long _toDirBase = UnsafeOpsHolder.U.getLong(toDir, UnsafeCopy.BB_ADDRESS_OFFSET) + toDirOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTo_unsafe(_destBase, _srcBase, _fromDirBase, _toDirBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && fromDir.hasArray() && fromDirOffset >= 0 && fromDirOffset <= fromDir.limit() - 3 && toDir.hasArray() && toDirOffset >= 0 && toDirOffset <= toDir.limit() - 3) {
            DoubleQuatOps.rotateTo(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, fromDir.array(), fromDir.arrayOffset() + fromDirOffset, toDir.array(), toDir.arrayOffset() + toDirOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && fromDir.order() == java.nio.ByteOrder.nativeOrder() && toDir.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(fromDir.duplicate().position(0)), fromDirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(toDir.duplicate().position(0)), toDirOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTo_apiGet(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_apiGet_fma(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset);
        return rotateTo_apiGet_mulAdd(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset);
    }

    /** {@code rotateTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t4 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t5 = _fromDirx + toDir.get(toDirOffset);
        double _t6 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t17 = java.lang.Math.fma(_fromDirx, _t6, -(_fromDiry * _t5));
        double _t18 = java.lang.Math.fma(_fromDiry, _t4, -(_fromDirz * _t6));
        double _t19 = java.lang.Math.fma(_fromDirz, _t5, -(_fromDirx * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_apiGet_fma_s4cbf4cdd_1(dest, destOffset, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma_s4cbf4cdd_1(java.nio.DoubleBuffer dest, int destOffset, double _fromDiry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t4 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t5 = _fromDirx + toDir.get(toDirOffset);
        double _t6 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t17 = _fromDirx * _t6 - _fromDiry * _t5;
        double _t18 = _fromDiry * _t4 - _fromDirz * _t6;
        double _t19 = _fromDirz * _t5 - _fromDirx * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_apiGet_mulAdd_s5a81fc38_1(dest, destOffset, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd_s5a81fc38_1(java.nio.DoubleBuffer dest, int destOffset, double _fromDiry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        dest.put(destOffset + 1, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        dest.put(destOffset + 2, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        dest.put(destOffset + 3, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTo_unsafe(_destBase, _srcBase, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateTo(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTo_apiGet(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_apiGet_fma(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        return rotateTo_apiGet_mulAdd(dest, destOffset, src, srcOffset, fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
    }

    /** {@code rotateTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_apiGet_fma_sa2ff2c65_1(dest, destOffset, fromDirY, epsilon, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma_sa2ff2c65_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double epsilon, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_apiGet_mulAdd_sab806fb8_1(dest, destOffset, fromDirY, epsilon, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd_sab806fb8_1(java.nio.DoubleBuffer dest, int destOffset, double fromDirY, double epsilon, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        dest.put(destOffset + 1, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        dest.put(destOffset + 2, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        dest.put(destOffset + 3, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _fromDirBase = UnsafeOpsHolder.U.getLong(fromDir, UnsafeCopy.BB_ADDRESS_OFFSET) + fromDirOffset * 8L;
        long _toDirBase = UnsafeOpsHolder.U.getLong(toDir, UnsafeCopy.BB_ADDRESS_OFFSET) + toDirOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateTo_unsafe(_destBase, _srcBase, _fromDirBase, _toDirBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && fromDir.hasArray() && fromDirOffset >= 0 && fromDirOffset <= fromDir.limit() - 3 && toDir.hasArray() && toDirOffset >= 0 && toDirOffset <= toDir.limit() - 3) {
            DoubleQuatOps.rotateTo(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, fromDir.array(), fromDir.arrayOffset() + fromDirOffset, toDir.array(), toDir.arrayOffset() + toDirOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && fromDir.order() == java.nio.ByteOrder.nativeOrder() && toDir.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateTo_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(fromDir.duplicate().position(0)), fromDirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(toDir.duplicate().position(0)), toDirOffset * 8L, epsilon);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateTo_apiGet(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTo_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTo_apiGet_fma(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
        return rotateTo_apiGet_mulAdd(dest, destOffset, src, srcOffset, fromDir, fromDirOffset, toDir, toDirOffset, epsilon);
    }

    /** {@code rotateTo_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t4 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t5 = _fromDirx + toDir.get(toDirOffset);
        double _t6 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t17 = java.lang.Math.fma(_fromDirx, _t6, -(_fromDiry * _t5));
        double _t18 = java.lang.Math.fma(_fromDiry, _t4, -(_fromDirz * _t6));
        double _t19 = java.lang.Math.fma(_fromDirz, _t5, -(_fromDirx * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_apiGet_fma_s8d81f5de_1(dest, destOffset, epsilon, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_fma_s8d81f5de_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _fromDiry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_fromDiry, _fromDiry, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, java.lang.Math.fma(_selfx, _t40, _selfw * _t37) + java.lang.Math.fma(_selfy, _t38, -(_selfz * _t39)));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t40, _selfz * _t37) + java.lang.Math.fma(_selfw, _t39, -_selfx * _t38));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t39, _selfw * _t38) + java.lang.Math.fma(_selfz, _t40, -(_selfy * _t37)));
        dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t40, -_selfx * _t37) - java.lang.Math.fma(_selfy, _t39, _selfz * _t38));
        return dest;
    }

    /** {@code rotateTo_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer fromDir, int fromDirOffset, java.nio.DoubleBuffer toDir, int toDirOffset, double epsilon) {
        double _fromDirx = fromDir.get(fromDirOffset);
        double _fromDiry = fromDir.get(fromDirOffset + 1);
        double _fromDirz = fromDir.get(fromDirOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = java.lang.Math.abs(_fromDirx);
        double _t1 = java.lang.Math.abs(_fromDirz);
        double _t4 = _fromDirz + toDir.get(toDirOffset + 2);
        double _t5 = _fromDirx + toDir.get(toDirOffset);
        double _t6 = _fromDiry + toDir.get(toDirOffset + 1);
        double _t17 = _fromDirx * _t6 - _fromDiry * _t5;
        double _t18 = _fromDiry * _t4 - _fromDirz * _t6;
        double _t19 = _fromDirz * _t5 - _fromDirx * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_apiGet_mulAdd_sa2ef86eb_1(dest, destOffset, epsilon, _fromDiry, _selfx, _selfy, _selfz, _selfw, _t0, _t1, _t0 > _t1 ? -_fromDirx : _fromDirz, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTo_apiGet_mulAdd_sa2ef86eb_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _fromDiry, double _selfx, double _selfy, double _selfz, double _selfw, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = _t35 * _fromDiry;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(_fromDiry * _fromDiry + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -_fromDiry;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        dest.put(destOffset, _selfx * _t40 + _selfw * _t37 + (_selfy * _t38 - _selfz * _t39));
        dest.put(destOffset + 1, _selfy * _t40 + _selfz * _t37 + (_selfw * _t39 - _selfx * _t38));
        dest.put(destOffset + 2, _selfx * _t39 + _selfw * _t38 + (_selfz * _t40 - _selfy * _t37));
        dest.put(destOffset + 3, _selfw * _t40 - _selfx * _t37 - (_selfy * _t39 + _selfz * _t38));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateX_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, _selfw * _t2));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, _selfz * _t2));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, -(_selfy * _t2)));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfx * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 + _selfw * _t2);
            dest.put(destOffset + 1, _selfy * _t1 + _selfz * _t2);
            dest.put(destOffset + 2, _selfz * _t1 - _selfy * _t2);
            dest.put(destOffset + 3, _selfw * _t1 - _selfx * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer rotateXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateXYZ_unsafe(_destBase, _srcBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleX, angleY, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleX, angleY, angleZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateXYZ_apiGet(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_apiGet_fma(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return rotateXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(_selfy, _t3, _selfz * _t4);
        double _t16 = java.lang.Math.fma(_selfx, _t3, _selfw * _t4);
        double _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfx * _t4));
        double _t18 = java.lang.Math.fma(_selfz, _t3, -(_selfy * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        dest.put(destOffset, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t25, _t8, _t27 * -_t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
        return dest;
    }

    /** {@code rotateXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = _selfy * _t3 + _selfz * _t4;
        double _t16 = _selfx * _t3 + _selfw * _t4;
        double _t17 = _selfw * _t3 - _selfx * _t4;
        double _t18 = _selfz * _t3 - _selfy * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        dest.put(destOffset, _t25 * _t7 + _t27 * _t8);
        dest.put(destOffset + 1, _t25 * _t8 - _t27 * _t7);
        dest.put(destOffset + 2, _t26 * _t8 + _t28 * _t7);
        dest.put(destOffset + 3, _t28 * _t8 - _t26 * _t7);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateXZY_unsafe(_destBase, _srcBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleX, angleZ, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleX, angleZ, angleY);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateXZY_apiGet(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_apiGet_fma(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return rotateXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(_selfx, _t3, _selfw * _t4);
        double _t16 = java.lang.Math.fma(_selfy, _t3, _selfz * _t4);
        double _t17 = java.lang.Math.fma(_selfz, _t3, -(_selfy * _t4));
        double _t18 = java.lang.Math.fma(_selfw, _t3, -(_selfx * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t5, _t15 * -_t6);
        double _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        double _t28 = java.lang.Math.fma(_t18, _t5, _t17 * -_t6);
        dest.put(destOffset, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        dest.put(destOffset + 2, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = _selfx * _t3 + _selfw * _t4;
        double _t16 = _selfy * _t3 + _selfz * _t4;
        double _t17 = _selfz * _t3 - _selfy * _t4;
        double _t18 = _selfw * _t3 - _selfx * _t4;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t16 * _t5 - _t15 * _t6;
        double _t27 = _t17 * _t5 + _t18 * _t6;
        double _t28 = _t18 * _t5 - _t17 * _t6;
        dest.put(destOffset, _t25 * _t7 - _t27 * _t8);
        dest.put(destOffset + 1, _t26 * _t7 + _t28 * _t8);
        dest.put(destOffset + 2, _t25 * _t8 + _t27 * _t7);
        dest.put(destOffset + 3, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateY_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, -(_selfz * _t2)));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, _selfw * _t2));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t2, _selfz * _t1));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfy * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 - _selfz * _t2);
            dest.put(destOffset + 1, _selfy * _t1 + _selfw * _t2);
            dest.put(destOffset + 2, _selfx * _t2 + _selfz * _t1);
            dest.put(destOffset + 3, _selfw * _t1 - _selfy * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer rotateYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateYXZ_unsafe(_destBase, _srcBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleY, angleX, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleY, angleX, angleZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateYXZ_apiGet(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_apiGet_fma(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return rotateYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(_selfx, _t3, _selfz * _t4);
        double _t16 = java.lang.Math.fma(_selfy, _t4, _selfw * _t3);
        double _t17 = java.lang.Math.fma(_selfx, _t4, -(_selfz * _t3));
        double _t18 = java.lang.Math.fma(_selfw, _t4, -(_selfy * _t3));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t15, _t6, _t16 * -_t5);
        double _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        double _t28 = java.lang.Math.fma(_t18, _t6, _t17 * -_t5);
        dest.put(destOffset, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t25, _t8, _t27 * -_t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
        return dest;
    }

    /** {@code rotateYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = _selfx * _t3 + _selfz * _t4;
        double _t16 = _selfy * _t4 + _selfw * _t3;
        double _t17 = _selfx * _t4 - _selfz * _t3;
        double _t18 = _selfw * _t4 - _selfy * _t3;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t15 * _t6 - _t16 * _t5;
        double _t27 = _t17 * _t6 + _t18 * _t5;
        double _t28 = _t18 * _t6 - _t17 * _t5;
        dest.put(destOffset, _t25 * _t7 + _t27 * _t8);
        dest.put(destOffset + 1, _t25 * _t8 - _t27 * _t7);
        dest.put(destOffset + 2, _t26 * _t8 + _t28 * _t7);
        dest.put(destOffset + 3, _t28 * _t8 - _t26 * _t7);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateYZX_unsafe(_destBase, _srcBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleY, angleZ, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleY, angleZ, angleX);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateYZX_apiGet(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_apiGet_fma(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return rotateYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(_selfy, _t3, _selfw * _t4);
        double _t16 = java.lang.Math.fma(_selfx, _t4, _selfz * _t3);
        double _t17 = java.lang.Math.fma(_selfx, _t3, -(_selfz * _t4));
        double _t18 = java.lang.Math.fma(_selfw, _t3, -(_selfy * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        double _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        dest.put(destOffset, java.lang.Math.fma(_t25, _t7, _t27 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t26, _t8, _t28 * _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t26, _t7, _t28 * -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_t27, _t7, _t25 * -_t8));
        return dest;
    }

    /** {@code rotateYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = _selfy * _t3 + _selfw * _t4;
        double _t16 = _selfx * _t4 + _selfz * _t3;
        double _t17 = _selfx * _t3 - _selfz * _t4;
        double _t18 = _selfw * _t3 - _selfy * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t18 * _t6 - _t16 * _t5;
        double _t28 = _t15 * _t6 - _t17 * _t5;
        dest.put(destOffset, _t25 * _t7 + _t27 * _t8);
        dest.put(destOffset + 1, _t26 * _t8 + _t28 * _t7);
        dest.put(destOffset + 2, _t26 * _t7 - _t28 * _t8);
        dest.put(destOffset + 3, _t27 * _t7 - _t25 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateZ_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateZ_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, java.lang.Math.fma(_selfx, _t1, _selfy * _t2));
            dest.put(destOffset + 1, java.lang.Math.fma(_selfy, _t1, -(_selfx * _t2)));
            dest.put(destOffset + 2, java.lang.Math.fma(_selfz, _t1, _selfw * _t2));
            dest.put(destOffset + 3, java.lang.Math.fma(_selfw, _t1, -(_selfz * _t2)));
            return dest;
        } else {
            double _selfx = src.get(srcOffset);
            double _selfy = src.get(srcOffset + 1);
            double _selfz = src.get(srcOffset + 2);
            double _selfw = src.get(srcOffset + 3);
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            dest.put(destOffset, _selfx * _t1 + _selfy * _t2);
            dest.put(destOffset + 1, _selfy * _t1 - _selfx * _t2);
            dest.put(destOffset + 2, _selfz * _t1 + _selfw * _t2);
            dest.put(destOffset + 3, _selfw * _t1 - _selfz * _t2);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer rotateZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateZXY_unsafe(_destBase, _srcBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleZ, angleX, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleZ, angleX, angleY);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateZXY_apiGet(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_apiGet_fma(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return rotateZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(_selfx, _t3, _selfy * _t4);
        double _t16 = java.lang.Math.fma(_selfz, _t3, _selfw * _t4);
        double _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfz * _t4));
        double _t18 = java.lang.Math.fma(_selfy, _t3, -(_selfx * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        dest.put(destOffset, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        dest.put(destOffset + 2, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = _selfx * _t3 + _selfy * _t4;
        double _t16 = _selfz * _t3 + _selfw * _t4;
        double _t17 = _selfw * _t3 - _selfz * _t4;
        double _t18 = _selfy * _t3 - _selfx * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        dest.put(destOffset, _t25 * _t7 - _t27 * _t8);
        dest.put(destOffset + 1, _t26 * _t7 + _t28 * _t8);
        dest.put(destOffset + 2, _t25 * _t8 + _t27 * _t7);
        dest.put(destOffset + 3, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.rotateZYX_unsafe(_destBase, _srcBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.rotateZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleZ, angleY, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.rotateZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleZ, angleY, angleX);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.rotateZYX_apiGet(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_apiGet_fma(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return rotateZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(_selfx, _t3, _selfy * _t4);
        double _t16 = java.lang.Math.fma(_selfz, _t3, _selfw * _t4);
        double _t17 = java.lang.Math.fma(_selfw, _t3, -(_selfz * _t4));
        double _t18 = java.lang.Math.fma(_selfy, _t3, -(_selfx * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        double _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        double _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        dest.put(destOffset, java.lang.Math.fma(_t26, _t7, _t28 * _t8));
        dest.put(destOffset + 1, java.lang.Math.fma(_t25, _t8, _t27 * _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t25, _t7, _t27 * -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
        return dest;
    }

    /** {@code rotateZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = _selfx * _t3 + _selfy * _t4;
        double _t16 = _selfz * _t3 + _selfw * _t4;
        double _t17 = _selfw * _t3 - _selfz * _t4;
        double _t18 = _selfy * _t3 - _selfx * _t4;
        double _t25 = _t15 * _t6 + _t16 * _t5;
        double _t26 = _t15 * _t5 - _t16 * _t6;
        double _t27 = _t18 * _t5 + _t17 * _t6;
        double _t28 = _t17 * _t5 - _t18 * _t6;
        dest.put(destOffset, _t26 * _t7 + _t28 * _t8);
        dest.put(destOffset + 1, _t25 * _t8 + _t27 * _t7);
        dest.put(destOffset + 2, _t25 * _t7 - _t27 * _t8);
        dest.put(destOffset + 3, _t28 * _t7 - _t26 * _t8);
        return dest;
    }

    public static java.nio.DoubleBuffer transform_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.transform_unsafe(_destBase, _srcBase, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer transform_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.transform(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY, vZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.transform_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY, vZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.transform_apiGet(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer transform_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transform_apiGet_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * java.lang.Math.fma(_selfx, vY, -(_selfy * vX));
        double _t10 = 2.0 * java.lang.Math.fma(_selfz, vX, -(_selfx * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(_selfy, vZ, -(_selfz * vY));
        dest.put(destOffset, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(-_selfz, _t10, java.lang.Math.fma(_selfw, _t11, vX))));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, vY))));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfy, _t11, java.lang.Math.fma(_selfw, _t9, vZ))));
        return dest;
    }

    /** {@code transform_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer transform_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * (_selfx * vY - _selfy * vX);
        double _t10 = 2.0 * (_selfz * vX - _selfx * vZ);
        double _t11 = 2.0 * (_selfy * vZ - _selfz * vY);
        dest.put(destOffset, _selfy * _t9 + (_selfw * _t11 + vX - _selfz * _t10));
        dest.put(destOffset + 1, _selfz * _t11 + (_selfw * _t10 + vY - _selfx * _t9));
        dest.put(destOffset + 2, _selfx * _t10 + (_selfw * _t9 + vZ - _selfy * _t11));
        return dest;
    }

    public static java.nio.DoubleBuffer transform_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        DoubleQuatOpsKernelsAddress.transform_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer transform_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 3) {
            DoubleQuatOps.transform(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.transform_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.transform_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer transform_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transform_apiGet_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * java.lang.Math.fma(_selfx, _vy, -(_selfy * _vx));
        double _t10 = 2.0 * java.lang.Math.fma(_selfz, _vx, -(_selfx * _vz));
        double _t11 = 2.0 * java.lang.Math.fma(_selfy, _vz, -(_selfz * _vy));
        dest.put(destOffset, java.lang.Math.fma(_selfy, _t9, java.lang.Math.fma(-_selfz, _t10, java.lang.Math.fma(_selfw, _t11, _vx))));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfz, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, _vy))));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfy, _t11, java.lang.Math.fma(_selfw, _t9, _vz))));
        return dest;
    }

    /** {@code transform_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer transform_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * (_selfx * _vy - _selfy * _vx);
        double _t10 = 2.0 * (_selfz * _vx - _selfx * _vz);
        double _t11 = 2.0 * (_selfy * _vz - _selfz * _vy);
        dest.put(destOffset, _selfy * _t9 + (_selfw * _t11 + _vx - _selfz * _t10));
        dest.put(destOffset + 1, _selfz * _t11 + (_selfw * _t10 + _vy - _selfx * _t9));
        dest.put(destOffset + 2, _selfx * _t10 + (_selfw * _t9 + _vz - _selfy * _t11));
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        DoubleQuatOpsKernelsAddress.transformInverse_unsafe(_destBase, _srcBase, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            DoubleQuatOps.transformInverse(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY, vZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.transformInverse_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY, vZ);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.transformInverse_apiGet(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformInverse_apiGet_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * java.lang.Math.fma(_selfx, vZ, -(_selfz * vX));
        double _t10 = 2.0 * java.lang.Math.fma(_selfy, vX, -(_selfx * vY));
        double _t11 = 2.0 * java.lang.Math.fma(_selfz, vY, -(_selfy * vZ));
        dest.put(destOffset, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfw, _t11, vX))));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfz, _t11, java.lang.Math.fma(_selfw, _t9, vY))));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, vZ))));
        return dest;
    }

    /** {@code transformInverse_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer transformInverse_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * (_selfx * vZ - _selfz * vX);
        double _t10 = 2.0 * (_selfy * vX - _selfx * vY);
        double _t11 = 2.0 * (_selfz * vY - _selfy * vZ);
        dest.put(destOffset, _selfz * _t9 + (_selfw * _t11 + vX - _selfy * _t10));
        dest.put(destOffset + 1, _selfx * _t10 + (_selfw * _t9 + vY - _selfz * _t11));
        dest.put(destOffset + 2, _selfy * _t11 + (_selfw * _t10 + vZ - _selfx * _t9));
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        DoubleQuatOpsKernelsAddress.transformInverse_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 3) {
            DoubleQuatOps.transformInverse(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            DoubleQuatOpsKernelsSegment.transformInverse_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        DoubleQuatOpsKernelsTypedBuffer.transformInverse_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer transformInverse_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformInverse_apiGet_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * java.lang.Math.fma(_selfx, _vz, -(_selfz * _vx));
        double _t10 = 2.0 * java.lang.Math.fma(_selfy, _vx, -(_selfx * _vy));
        double _t11 = 2.0 * java.lang.Math.fma(_selfz, _vy, -(_selfy * _vz));
        dest.put(destOffset, java.lang.Math.fma(_selfz, _t9, java.lang.Math.fma(-_selfy, _t10, java.lang.Math.fma(_selfw, _t11, _vx))));
        dest.put(destOffset + 1, java.lang.Math.fma(_selfx, _t10, java.lang.Math.fma(-_selfz, _t11, java.lang.Math.fma(_selfw, _t9, _vy))));
        dest.put(destOffset + 2, java.lang.Math.fma(_selfy, _t11, java.lang.Math.fma(-_selfx, _t9, java.lang.Math.fma(_selfw, _t10, _vz))));
        return dest;
    }

    /** {@code transformInverse_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer transformInverse_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _selfx = src.get(srcOffset);
        double _selfy = src.get(srcOffset + 1);
        double _selfz = src.get(srcOffset + 2);
        double _selfw = src.get(srcOffset + 3);
        double _t9 = 2.0 * (_selfx * _vz - _selfz * _vx);
        double _t10 = 2.0 * (_selfy * _vx - _selfx * _vy);
        double _t11 = 2.0 * (_selfz * _vy - _selfy * _vz);
        dest.put(destOffset, _selfz * _t9 + (_selfw * _t11 + _vx - _selfy * _t10));
        dest.put(destOffset + 1, _selfx * _t10 + (_selfw * _t9 + _vy - _selfz * _t11));
        dest.put(destOffset + 2, _selfy * _t11 + (_selfw * _t10 + _vz - _selfx * _t9));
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
