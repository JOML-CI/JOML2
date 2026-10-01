// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3x3Ops} whose leading storage
 * parameter is a typed {@link java.nio.DoubleBuffer}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3x3OpsKernelsTypedBuffer {
    private Double3x3OpsKernelsTypedBuffer() {}

    public static java.nio.DoubleBuffer getColumn_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int col) {
        Double3x3OpsKernelsAddress.getColumn_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, col);
        return dest;
    }

    public static java.nio.DoubleBuffer getColumn_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int col) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getColumn(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, col);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getColumn_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, col);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getColumn_apiGet(dest, destOffset, src, srcOffset, col);
        return dest;
    }

    public static java.nio.DoubleBuffer getColumn_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int col) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (col) {
            case 0: _idxSw0 = src.get(srcOffset); _idxSw1 = src.get(srcOffset + 1); _idxSw2 = src.get(srcOffset + 2); break;
            case 1: _idxSw0 = src.get(srcOffset + 3); _idxSw1 = src.get(srcOffset + 4); _idxSw2 = src.get(srcOffset + 5); break;
            case 2: _idxSw0 = src.get(srcOffset + 6); _idxSw1 = src.get(srcOffset + 7); _idxSw2 = src.get(srcOffset + 8); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dest.put(destOffset, _idxSw0);
        dest.put(destOffset + 1, _idxSw1);
        dest.put(destOffset + 2, _idxSw2);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self02, _self02, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.put(destOffset + 1, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= (_self02 * _self02 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 2, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.put(destOffset + 1, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self02, _self02, _t1)) {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.put(destOffset + 1, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= epsilon * (_self02 * _self02 + _t1)) {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 2, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.put(destOffset + 1, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= java.lang.Math.fma(_self01, _self01, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.put(destOffset + 2, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= (_self01 * _self01 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 1, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.put(destOffset + 2, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= epsilon * java.lang.Math.fma(_self01, _self01, _t1)) {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.put(destOffset + 2, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= epsilon * (_self01 * _self01 + _t1)) {
            dest.put(destOffset, Math.atan2(-_self12, _self22));
            dest.put(destOffset + 1, 0.0);
        } else {
            dest.put(destOffset, Math.atan2(_self21, _self11));
            dest.put(destOffset + 1, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.put(destOffset + 2, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self12, _self12, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.put(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= (_self12 * _self12 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
            dest.put(destOffset + 2, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.put(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.get(srcOffset);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self12, _self12, _t1)) {
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
            dest.put(destOffset + 2, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.put(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= epsilon * (_self12 * _self12 + _t1)) {
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
            dest.put(destOffset + 2, 0.0);
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
            dest.put(destOffset + 2, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.put(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= java.lang.Math.fma(_self10, _self10, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
        }
        dest.put(destOffset + 2, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= (_self10 * _self10 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
        } else {
            dest.put(destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
        }
        dest.put(destOffset + 2, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= epsilon * java.lang.Math.fma(_self10, _self10, _t1)) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
        }
        dest.put(destOffset + 2, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= epsilon * (_self10 * _self10 + _t1)) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 1, Math.atan2(_self02, _self22));
        } else {
            dest.put(destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.put(destOffset + 1, Math.atan2(-_self20, _self00));
        }
        dest.put(destOffset + 2, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= java.lang.Math.fma(_self21, _self21, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        } else {
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        }
        dest.put(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= (_self21 * _self21 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        }
        dest.put(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= epsilon * java.lang.Math.fma(_self21, _self21, _t1)) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        } else {
            dest.put(destOffset + 1, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        }
        dest.put(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= epsilon * (_self21 * _self21 + _t1)) {
            dest.put(destOffset + 1, 0.0);
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        } else {
            dest.put(destOffset + 1, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        }
        dest.put(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= java.lang.Math.fma(_self20, _self20, _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        }
        dest.put(destOffset + 1, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= (_self20 * _self20 + _t1) * 7.888609052210118E-31) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        } else {
            dest.put(destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        }
        dest.put(destOffset + 1, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getEulerAnglesZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getEulerAnglesZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_apiGet(dest, destOffset, src, srcOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= epsilon * java.lang.Math.fma(_self20, _self20, _t1)) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        } else {
            dest.put(destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        }
        dest.put(destOffset + 1, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getEulerAnglesZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= epsilon * (_self20 * _self20 + _t1)) {
            dest.put(destOffset, 0.0);
            dest.put(destOffset + 2, Math.atan2(-_self01, _self11));
        } else {
            dest.put(destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.put(destOffset + 2, Math.atan2(_self10, _self00));
        }
        dest.put(destOffset + 1, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.DoubleBuffer getNormalizedRotation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getNormalizedRotation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getNormalizedRotation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getNormalizedRotation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getNormalizedRotation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getNormalizedRotation_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getNormalizedRotation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getNormalizedRotation_apiGet_fma(dest, destOffset, src, srcOffset);
        return getNormalizedRotation_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code getNormalizedRotation_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        double _t7 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        double _t8 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_apiGet_fma_sa2dc8e0_1(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_fma_sa2dc8e0_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
        double _t43 = java.lang.Math.fma(_self20, java.lang.Math.fma(_t21, _t22, -(_t23 * _t24)), java.lang.Math.fma(_self00, java.lang.Math.fma(_t24, _t25, -(_t22 * _t26)), _self10 * java.lang.Math.fma(_t23, _t26, -(_t21 * _t25)))) < 0.0 ? -_t14 : _t14;
        double _t47 = _self00 * _t43;
        double _t48 = _self10 * _t43;
        double _t49 = _self20 * _t43;
        double _t50 = _t47 + _t24;
        double _t56 = _t50 + _t25;
        double _t60 = 1.0 + _t56;
        double _t61 = 1.0 + (_t47 - (_t24 + _t25));
        double _t62 = 1.0 + (_t24 - (_t47 + _t25));
        double _t63 = 1.0 + (_t25 - _t50);
        return getNormalizedRotation_apiGet_fma_sa2dc8e0_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_fma_sa2dc8e0_2(java.nio.DoubleBuffer dest, int destOffset, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            dest.put(destOffset, _sp0 * _t30);
            dest.put(destOffset + 1, _sp0 * _t54);
            dest.put(destOffset + 2, _sp0 * _t55);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t51);
                dest.put(destOffset + 2, _sp3 * _t53);
                dest.put(destOffset + 3, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.put(destOffset, _sp1 * _t51);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t33);
                    dest.put(destOffset + 3, _sp1 * _t54);
                } else {
                    dest.put(destOffset, _sp2 * _t53);
                    dest.put(destOffset + 1, _sp2 * _t33);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 3, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    /** {@code getNormalizedRotation_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        double _t7 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        double _t8 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_apiGet_mulAdd_s6f5111d7_1(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_mulAdd_s6f5111d7_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
        double _t43 = _self20 * (_t21 * _t22 - _t23 * _t24) + (_self00 * (_t24 * _t25 - _t22 * _t26) + _self10 * (_t23 * _t26 - _t21 * _t25)) < 0.0 ? -_t14 : _t14;
        double _t47 = _self00 * _t43;
        double _t48 = _self10 * _t43;
        double _t49 = _self20 * _t43;
        double _t50 = _t47 + _t24;
        double _t56 = _t50 + _t25;
        double _t60 = 1.0 + _t56;
        double _t61 = 1.0 + (_t47 - (_t24 + _t25));
        double _t62 = 1.0 + (_t24 - (_t47 + _t25));
        double _t63 = 1.0 + (_t25 - _t50);
        return getNormalizedRotation_apiGet_mulAdd_s6f5111d7_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer getNormalizedRotation_apiGet_mulAdd_s6f5111d7_2(java.nio.DoubleBuffer dest, int destOffset, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            dest.put(destOffset, _sp0 * _t30);
            dest.put(destOffset + 1, _sp0 * _t54);
            dest.put(destOffset + 2, _sp0 * _t55);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.put(destOffset + 1, _sp3 * _t51);
                dest.put(destOffset + 2, _sp3 * _t53);
                dest.put(destOffset + 3, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.put(destOffset, _sp1 * _t51);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.put(destOffset + 2, _sp1 * _t33);
                    dest.put(destOffset + 3, _sp1 * _t54);
                } else {
                    dest.put(destOffset, _sp2 * _t53);
                    dest.put(destOffset + 1, _sp2 * _t33);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.put(destOffset + 3, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer getRow_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int row) {
        Double3x3OpsKernelsAddress.getRow_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L, row);
        return dest;
    }

    public static java.nio.DoubleBuffer getRow_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int row) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getRow(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, row);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getRow_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, row);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getRow_apiGet(dest, destOffset, src, srcOffset, row);
        return dest;
    }

    public static java.nio.DoubleBuffer getRow_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int row) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (row) {
            case 0: _idxSw0 = src.get(srcOffset); _idxSw1 = src.get(srcOffset + 3); _idxSw2 = src.get(srcOffset + 6); break;
            case 1: _idxSw0 = src.get(srcOffset + 1); _idxSw1 = src.get(srcOffset + 4); _idxSw2 = src.get(srcOffset + 7); break;
            case 2: _idxSw0 = src.get(srcOffset + 2); _idxSw1 = src.get(srcOffset + 5); _idxSw2 = src.get(srcOffset + 8); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dest.put(destOffset, _idxSw0);
        dest.put(destOffset + 1, _idxSw1);
        dest.put(destOffset + 2, _idxSw2);
        return dest;
    }

    public static java.nio.DoubleBuffer getScale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getScale_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getScale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getScale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getScale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getScale_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getScale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getScale_apiGet_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10))));
        dest.put(destOffset + 1, java.lang.Math.sqrt(java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11))));
        dest.put(destOffset + 2, java.lang.Math.sqrt(java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12))));
        return dest;
    }

    /** {@code getScale_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer getScale_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10)));
        dest.put(destOffset + 1, java.lang.Math.sqrt(_self21 * _self21 + (_self01 * _self01 + _self11 * _self11)));
        dest.put(destOffset + 2, java.lang.Math.sqrt(_self22 * _self22 + (_self02 * _self02 + _self12 * _self12)));
        return dest;
    }

    public static java.nio.DoubleBuffer getTranslation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getTranslation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getTranslation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getTranslation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getTranslation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getTranslation_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getTranslation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self12 = src.get(srcOffset + 7);
        dest.put(destOffset, src.get(srcOffset + 6));
        dest.put(destOffset + 1, _self12);
        return dest;
    }

    public static java.nio.DoubleBuffer getUnnormalizedRotation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getUnnormalizedRotation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L);
        return dest;
    }

    public static java.nio.DoubleBuffer getUnnormalizedRotation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.getUnnormalizedRotation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.getUnnormalizedRotation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.getUnnormalizedRotation_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer getUnnormalizedRotation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = _self00 + _self11;
        double _t10 = _self22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_self00 - (_self11 + _self22));
        double _t16 = 1.0 + (_self11 - (_self00 + _self22));
        double _t17 = 1.0 + (_self22 - _t0);
        return getUnnormalizedRotation_apiGet_s26b71fa_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code getUnnormalizedRotation_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer getUnnormalizedRotation_apiGet_s26b71fa_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self11, double _self22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            dest.put(destOffset, _sp0 * _t1);
            dest.put(destOffset + 1, _sp0 * _t7);
            dest.put(destOffset + 2, _sp0 * _t9);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.put(destOffset + 1, _sp3 * _t4);
                dest.put(destOffset + 2, _sp3 * _t6);
                dest.put(destOffset + 3, _sp3 * _t1);
            } else {
                if (_self11 > _self22) {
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

    public static java.nio.DoubleBuffer cofactor_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.cofactor_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer cofactor_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.cofactor(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.cofactor_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.cofactor_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer cofactor_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return cofactor_apiGet_fma(dest, destOffset, src, srcOffset);
        return cofactor_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code cofactor_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer cofactor_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = -_self12 * _self21;
        double _t10 = -_self10 * _self22;
        double _t12 = -(_self01 * _self22);
        double _t13 = -(_self02 * _self20);
        double _t15 = _self02 * -_self11;
        dest.put(destOffset, java.lang.Math.fma(_self11, _self22, _t9) - java.lang.Math.fma(_self12, _self21, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(_self02, _self21, _t12) - java.lang.Math.fma(_self01, _self22, _t12));
        dest.put(destOffset + 2, java.lang.Math.fma(_self01, _self12, _t15) - java.lang.Math.fma(_self02, _self11, _t15));
        dest.put(destOffset + 3, java.lang.Math.fma(_self12, _self20, _t10) - java.lang.Math.fma(_self10, _self22, _t10));
        dest.put(destOffset + 4, java.lang.Math.fma(_self00, _self22, _t13) - java.lang.Math.fma(_self02, _self20, _t13));
        return cofactor_apiGet_fma_sf9a577f8_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, -_self11 * _self20, -(_self00 * _self21), _self00 * -_self12, _self01 * -_self10);
    }

    /** Piece 2 of {@code cofactor_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer cofactor_apiGet_fma_sf9a577f8_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _t11, double _t14, double _t16, double _t17) {
        dest.put(destOffset + 5, java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16));
        dest.put(destOffset + 6, java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11));
        dest.put(destOffset + 7, java.lang.Math.fma(_self01, _self20, _t14) - java.lang.Math.fma(_self00, _self21, _t14));
        dest.put(destOffset + 8, java.lang.Math.fma(_self00, _self11, _t17) - java.lang.Math.fma(_self01, _self10, _t17));
        return dest;
    }

    /** {@code cofactor_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer cofactor_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, _self11 * _self22 - _self12 * _self21);
        dest.put(destOffset + 1, _self02 * _self21 - _self01 * _self22);
        dest.put(destOffset + 2, _self01 * _self12 - _self02 * _self11);
        dest.put(destOffset + 3, _self12 * _self20 - _self10 * _self22);
        dest.put(destOffset + 4, _self00 * _self22 - _self02 * _self20);
        dest.put(destOffset + 5, _self02 * _self10 - _self00 * _self12);
        dest.put(destOffset + 6, _self10 * _self21 - _self11 * _self20);
        dest.put(destOffset + 7, _self01 * _self20 - _self00 * _self21);
        dest.put(destOffset + 8, _self00 * _self11 - _self01 * _self10);
        return dest;
    }

    public static double determinant_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return Double3x3OpsKernelsAddress.determinant_unsafe(_srcBase);
    }

    public static double determinant_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            return Double3x3Ops.determinant(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return Double3x3OpsKernelsSegment.determinant_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return Double3x3OpsKernelsTypedBuffer.determinant_apiGet(src, srcOffset);
    }

    public static double determinant_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return determinant_apiGet_mulAdd(src, srcOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t3 = -(_self11 * _self20);
        double _t4 = -_self12 * _self21;
        double _t5 = -_self12 * _self20;
        double _ct0 = java.lang.Math.fma(src.get(srcOffset + 6), java.lang.Math.fma(_self10, _self21, _t3) - java.lang.Math.fma(_self11, _self20, _t3), java.lang.Math.fma(_self00, java.lang.Math.fma(_self11, _self22, _t4) - java.lang.Math.fma(_self12, _self21, _t4), src.get(srcOffset + 3) * (java.lang.Math.fma(_self12, _self20, _t5) - java.lang.Math.fma(_self10, _self22, _t5))));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_unsafe(src, srcOffset);
            return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_api(src, srcOffset);
        }
        return _ct0;
    }

    /** {@code determinant_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double determinant_apiGet_mulAdd(java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _ct0 = src.get(srcOffset + 6) * (_self10 * _self21 - _self11 * _self20) + (_self00 * (_self11 * _self22 - _self12 * _self21) + src.get(srcOffset + 3) * (_self12 * _self20 - _self10 * _self22));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_unsafe(src, srcOffset);
            return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_api(src, srcOffset);
        }
        return _ct0;
    }

    public static double determinant_degenerate(java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_unsafe(src, srcOffset);
        return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_api(src, srcOffset);
    }

    public static double determinant_degenerate_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return Double3x3OpsKernelsAddress.determinant_degenerate_unsafe(_srcBase);
    }

    public static double determinant_degenerate_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            return Double3x3OpsKernelsArray.determinant_degenerate(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return Double3x3OpsKernelsSegment.determinant_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return Double3x3OpsKernelsTypedBuffer.determinant_degenerate_apiGet(src, srcOffset);
    }

    public static double determinant_degenerate_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        return detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static double frobeniusNorm_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return Double3x3OpsKernelsAddress.frobeniusNorm_unsafe(_srcBase);
    }

    public static double frobeniusNorm_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            return Double3x3Ops.frobeniusNorm(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return Double3x3OpsKernelsSegment.frobeniusNorm_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return Double3x3OpsKernelsTypedBuffer.frobeniusNorm_apiGet(src, srcOffset);
    }

    public static double frobeniusNorm_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src.get(srcOffset);
            double _self10 = src.get(srcOffset + 1);
            double _self20 = src.get(srcOffset + 2);
            double _self01 = src.get(srcOffset + 3);
            double _self11 = src.get(srcOffset + 4);
            double _self21 = src.get(srcOffset + 5);
            double _self02 = src.get(srcOffset + 6);
            double _self12 = src.get(srcOffset + 7);
            double _self22 = src.get(srcOffset + 8);
            return java.lang.Math.sqrt(java.lang.Math.fma(_self00, _self00, _self01 * _self01) + java.lang.Math.fma(_self02, _self02, _self10 * _self10) + (java.lang.Math.fma(_self11, _self11, _self12 * _self12) + java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self21, _self21, _self22 * _self22))));
        } else {
            double _self00 = src.get(srcOffset);
            double _self10 = src.get(srcOffset + 1);
            double _self20 = src.get(srcOffset + 2);
            double _self01 = src.get(srcOffset + 3);
            double _self11 = src.get(srcOffset + 4);
            double _self21 = src.get(srcOffset + 5);
            double _self02 = src.get(srcOffset + 6);
            double _self12 = src.get(srcOffset + 7);
            double _self22 = src.get(srcOffset + 8);
            return java.lang.Math.sqrt(_self00 * _self00 + _self01 * _self01 + (_self02 * _self02 + _self10 * _self10) + (_self11 * _self11 + _self12 * _self12 + (_self20 * _self20 + (_self21 * _self21 + _self22 * _self22))));
        }
    }

    public static java.nio.DoubleBuffer invert_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.invert_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.invert(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.invert_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.invert_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invert_apiGet_fma(dest, destOffset, src, srcOffset);
        return invert_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code invert_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invert_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        double _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invert_degenerate(dest, destOffset, src, srcOffset);
        return invert_apiGet_fma_s58cb22d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self11, -_self02 * _self20, -_self00 * _self12, -_self00 * _self21, -_self01 * _self10, _t28, _t29, _t30, _t35);
    }

    /** Piece 2 of {@code invert_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invert_apiGet_fma_s58cb22d_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        double _t35_inv = 1.0 / _t35;
        dest.put(destOffset, _t28 * _t35_inv);
        dest.put(destOffset + 1, -_t30 * _t35_inv);
        dest.put(destOffset + 2, _t29 * _t35_inv);
        dest.put(destOffset + 3, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.put(destOffset + 4, (java.lang.Math.fma(_self00, _self22, _t15) - java.lang.Math.fma(_self02, _self20, _t15)) * _t35_inv);
        dest.put(destOffset + 5, (java.lang.Math.fma(_self01, _self20, _t17) - java.lang.Math.fma(_self00, _self21, _t17)) * _t35_inv);
        dest.put(destOffset + 6, (java.lang.Math.fma(_self01, _self12, _t14) - java.lang.Math.fma(_self02, _self11, _t14)) * _t35_inv);
        dest.put(destOffset + 7, (java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16)) * _t35_inv);
        dest.put(destOffset + 8, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code invert_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invert_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invert_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.put(destOffset, _t28 * _t35_inv);
        dest.put(destOffset + 1, -_t30 * _t35_inv);
        dest.put(destOffset + 2, _t29 * _t35_inv);
        dest.put(destOffset + 3, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        dest.put(destOffset + 4, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        return invert_apiGet_mulAdd_s83263964_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _t35_inv);
    }

    /** Piece 2 of {@code invert_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invert_apiGet_mulAdd_s83263964_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _t35_inv) {
        dest.put(destOffset + 5, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.put(destOffset + 6, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.put(destOffset + 7, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.put(destOffset + 8, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.invert_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsTypedBuffer.invert_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer invert_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.invert_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.invert_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.invert_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.invert_degenerate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invert_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t2 = unitScale(_self20, _self21, _self22);
        double _t12 = _self11 * _t1;
        double _t13 = _self12 * _t1;
        double _t14 = _self21 * _t2;
        double _t15 = _self22 * _t2;
        double _t16 = _self00 * _t0;
        double _t17 = _self01 * _t0;
        double _t18 = _self02 * _t0;
        double _t19 = _self10 * _t1;
        double _t20 = _self20 * _t2;
        double _t21_inv = 1.0 / detCold(_t16, _t17, _t18, _t19, _t12, _t13, _t20, _t14, _t15);
        double _sp0 = _t0 * _t21_inv;
        dest.put(destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.put(destOffset + 1, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        return invert_degenerate_apiGet_sc517efd7_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code invert_degenerate_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invert_degenerate_apiGet_sc517efd7_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest.put(destOffset + 2, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.put(destOffset + 3, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        dest.put(destOffset + 4, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.put(destOffset + 5, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.put(destOffset + 6, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.put(destOffset + 7, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.put(destOffset + 8, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.invertProduct_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.invertProduct(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.invertProduct_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.invertProduct_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_apiGet_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        return invertProduct_apiGet_fma_s4a040649_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, -_other02 * _other11, -(_other11 * _other20), -_other12 * _other21, -_other12 * _other20, -(_self11 * _self20), -(_self12 * _self21), -(_self10 * _self22), -_other01 * _other22, -_self00 * _self21, -_self02 * _self20, -_self01 * _self22, -_self01 * _self10, -_self00 * _self12);
    }

    /** Piece 2 of {@code invertProduct_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_fma_s4a040649_1(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32) {
        double _t81 = java.lang.Math.fma(_other10, _other21, _t21) - java.lang.Math.fma(_other11, _other20, _t21);
        double _t82 = java.lang.Math.fma(_other11, _other22, _t22) - java.lang.Math.fma(_other12, _other21, _t22);
        double _t83 = java.lang.Math.fma(_other10, _other22, _t23) - java.lang.Math.fma(_other12, _other20, _t23);
        double _ct0 = java.lang.Math.fma(_other02, _t81, java.lang.Math.fma(_other00, _t82, -(_other01 * _t83)));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_other00 * _other11 * _other22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_apiGet_fma_s4a040649_2(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t20, _t27, _t28, _t29, _t30, _t31, _t32, -_self02 * _self11, -_other00 * _other12, -_other02 * _other20, -_other01 * _other10, -_other00 * _other21, _t81, _t82, _t83, java.lang.Math.fma(_self10, _self21, _t24) - java.lang.Math.fma(_self11, _self20, _t24), java.lang.Math.fma(_self11, _self22, _t25) - java.lang.Math.fma(_self12, _self21, _t25), java.lang.Math.fma(_self12, _self20, _t26) - java.lang.Math.fma(_self10, _self22, _t26), 1.0 / _ct0);
    }

    /** Piece 3 of {@code invertProduct_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_fma_s4a040649_2(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86, double _t109) {
        double _ct1 = java.lang.Math.fma(_self02, _t84, java.lang.Math.fma(_self00, _t85, _self01 * _t86));
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t111 = 1.0 / _ct1;
        return invertProduct_apiGet_fma_s4a040649_3(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t30, _t31, _t32, _t33, _t83, _t109, _t111, (java.lang.Math.fma(_other01, _other12, _t20) - java.lang.Math.fma(_other02, _other11, _t20)) * _t109, (java.lang.Math.fma(_other02, _other21, _t27) - java.lang.Math.fma(_other01, _other22, _t27)) * _t109, _t82 * _t109, (java.lang.Math.fma(_other02, _other10, _t34) - java.lang.Math.fma(_other00, _other12, _t34)) * _t109, (java.lang.Math.fma(_other00, _other22, _t35) - java.lang.Math.fma(_other02, _other20, _t35)) * _t109, (java.lang.Math.fma(_other00, _other11, _t36) - java.lang.Math.fma(_other01, _other10, _t36)) * _t109, (java.lang.Math.fma(_other01, _other20, _t37) - java.lang.Math.fma(_other00, _other21, _t37)) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (java.lang.Math.fma(_self01, _self20, _t28) - java.lang.Math.fma(_self00, _self21, _t28)) * _t111);
    }

    /** Piece 4 of {@code invertProduct_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_fma_s4a040649_3(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t30, double _t31, double _t32, double _t33, double _t83, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141) {
        double _t142 = (java.lang.Math.fma(_self00, _self22, _t29) - java.lang.Math.fma(_self02, _self20, _t29)) * _t111;
        double _t143 = (java.lang.Math.fma(_self02, _self21, _t30) - java.lang.Math.fma(_self01, _self22, _t30)) * _t111;
        double _t147 = -_t83 * _t109;
        dest.put(destOffset, java.lang.Math.fma(_t120, _t138, java.lang.Math.fma(_t122, _t139, _t124 * _t140)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t132, _t138, java.lang.Math.fma(_t133, _t139, _t147 * _t140)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t135, _t138, java.lang.Math.fma(_t136, _t139, _t137 * _t140)));
        dest.put(destOffset + 3, java.lang.Math.fma(_t120, _t141, java.lang.Math.fma(_t122, _t142, _t124 * _t143)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t132, _t141, java.lang.Math.fma(_t133, _t142, _t147 * _t143)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t135, _t141, java.lang.Math.fma(_t136, _t142, _t137 * _t143)));
        return invertProduct_apiGet_fma_s4a040649_4(dest, destOffset, _t120, _t122, _t124, _t132, _t133, _t135, _t136, _t137, (java.lang.Math.fma(_self00, _self11, _t31) - java.lang.Math.fma(_self01, _self10, _t31)) * _t111, (java.lang.Math.fma(_self02, _self10, _t32) - java.lang.Math.fma(_self00, _self12, _t32)) * _t111, (java.lang.Math.fma(_self01, _self12, _t33) - java.lang.Math.fma(_self02, _self11, _t33)) * _t111, _t147);
    }

    /** Piece 5 of {@code invertProduct_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_fma_s4a040649_4(java.nio.DoubleBuffer dest, int destOffset, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t144, double _t145, double _t146, double _t147) {
        dest.put(destOffset + 6, java.lang.Math.fma(_t120, _t144, java.lang.Math.fma(_t122, _t145, _t124 * _t146)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t132, _t144, java.lang.Math.fma(_t133, _t145, _t147 * _t146)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t135, _t144, java.lang.Math.fma(_t136, _t145, _t137 * _t146)));
        return dest;
    }

    /** {@code invertProduct_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        return invertProduct_apiGet_mulAdd_s5e0bcc8e_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _other10 * _other21 - _other11 * _other20, _other11 * _other22 - _other12 * _other21, _other10 * _other22 - _other12 * _other20, _self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21, _self12 * _self20 - _self10 * _self22);
    }

    /** Piece 2 of {@code invertProduct_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd_s5e0bcc8e_1(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86) {
        double _ct0 = _other02 * _t81 + (_other00 * _t82 - _other01 * _t83);
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_other00 * _other11 * _other22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t109 = 1.0 / _ct0;
        double _ct1 = _self02 * _t84 + (_self00 * _t85 + _self01 * _t86);
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t111 = 1.0 / _ct1;
        return invertProduct_apiGet_mulAdd_s5e0bcc8e_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t83, _t109, _t111, (_other01 * _other12 - _other02 * _other11) * _t109, (_other02 * _other21 - _other01 * _other22) * _t109, _t82 * _t109, (_other02 * _other10 - _other00 * _other12) * _t109, (_other00 * _other22 - _other02 * _other20) * _t109, (_other00 * _other11 - _other01 * _other10) * _t109, (_other01 * _other20 - _other00 * _other21) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (_self01 * _self20 - _self00 * _self21) * _t111);
    }

    /** Piece 3 of {@code invertProduct_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd_s5e0bcc8e_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t83, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141) {
        double _t142 = (_self00 * _self22 - _self02 * _self20) * _t111;
        double _t143 = (_self02 * _self21 - _self01 * _self22) * _t111;
        double _t144 = (_self00 * _self11 - _self01 * _self10) * _t111;
        double _t145 = (_self02 * _self10 - _self00 * _self12) * _t111;
        double _t146 = (_self01 * _self12 - _self02 * _self11) * _t111;
        double _t147 = -_t83 * _t109;
        dest.put(destOffset, _t120 * _t138 + (_t122 * _t139 + _t124 * _t140));
        dest.put(destOffset + 1, _t132 * _t138 + (_t133 * _t139 + _t147 * _t140));
        dest.put(destOffset + 2, _t135 * _t138 + (_t136 * _t139 + _t137 * _t140));
        dest.put(destOffset + 3, _t120 * _t141 + (_t122 * _t142 + _t124 * _t143));
        dest.put(destOffset + 4, _t132 * _t141 + (_t133 * _t142 + _t147 * _t143));
        dest.put(destOffset + 5, _t135 * _t141 + (_t136 * _t142 + _t137 * _t143));
        dest.put(destOffset + 6, _t120 * _t144 + (_t122 * _t145 + _t124 * _t146));
        return invertProduct_apiGet_mulAdd_s5e0bcc8e_3(dest, destOffset, _t132, _t133, _t135, _t136, _t137, _t144, _t145, _t146, _t147);
    }

    /** Piece 4 of {@code invertProduct_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_apiGet_mulAdd_s5e0bcc8e_3(java.nio.DoubleBuffer dest, int destOffset, double _t132, double _t133, double _t135, double _t136, double _t137, double _t144, double _t145, double _t146, double _t147) {
        dest.put(destOffset + 7, _t132 * _t144 + (_t133 * _t145 + _t147 * _t146));
        dest.put(destOffset + 8, _t135 * _t144 + (_t136 * _t145 + _t137 * _t146));
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static java.nio.DoubleBuffer invertProduct_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.invertProduct_degenerate_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3OpsKernelsArray.invertProduct_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.invertProduct_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.invertProduct_degenerate_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer invertProduct_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_apiGet_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_degenerate_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        return invertProduct_degenerate_apiGet_fma_saff5b874_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other20, _other21, _other22, unitScale(_other20, _other21, _other22), _t1, _t2, unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2, _other00 * _t1, _other10 * _t2);
    }

    /** Piece 2 of {@code invertProduct_degenerate_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_fma_saff5b874_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other20, double _other21, double _other22, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29) {
        double _t30 = _other20 * _t0;
        double _t31 = _other21 * _t0;
        double _t32 = _other22 * _t0;
        double _t33 = _self10 * _t4;
        double _t34 = _self11 * _t4;
        double _t35 = _self20 * _t5;
        double _t36 = _self21 * _t5;
        double _t37 = _self00 * _t3;
        double _t38 = _self01 * _t3;
        double _t39 = _self02 * _t3;
        double _t40 = _self12 * _t4;
        double _t41 = _self22 * _t5;
        double _t78 = detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        double _t78_inv = 1.0 / _t78;
        double _t79 = detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        double _t79_inv = 1.0 / _t79;
        return invertProduct_degenerate_apiGet_fma_saff5b874_2(dest, destOffset, _t0, _t1, _t2, _t3, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_fma_saff5b874_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99, double _t102, double _t103, double _t105) {
        double _t112 = _t2 * detCold(_t28, _t25, _t30, _t32) / _t78;
        double _t116 = -(_sp0 * detCold(_t24, _t25, _t31, _t32));
        double _t117 = -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv);
        double _t121 = -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv);
        double _t122 = -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv);
        dest.put(destOffset, java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112)));
        return invertProduct_degenerate_apiGet_fma_saff5b874_3(dest, destOffset, _t98, _t99, _t102, _t103, _t105, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t112, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, _t116, _t117, -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), _t121, _t122, -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_fma_saff5b874_3(java.nio.DoubleBuffer dest, int destOffset, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        dest.put(destOffset + 2, java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103)));
        dest.put(destOffset + 3, java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115)));
        dest.put(destOffset + 6, java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109)));
        return dest;
    }

    /** {@code invertProduct_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        return invertProduct_degenerate_apiGet_mulAdd_sb1085419_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other20, _other21, _other22, unitScale(_other20, _other21, _other22), _t1, _t2, unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2, _other00 * _t1, _other10 * _t2);
    }

    /** Piece 2 of {@code invertProduct_degenerate_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_mulAdd_sb1085419_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other20, double _other21, double _other22, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29) {
        double _t30 = _other20 * _t0;
        double _t31 = _other21 * _t0;
        double _t32 = _other22 * _t0;
        double _t33 = _self10 * _t4;
        double _t34 = _self11 * _t4;
        double _t35 = _self20 * _t5;
        double _t36 = _self21 * _t5;
        double _t37 = _self00 * _t3;
        double _t38 = _self01 * _t3;
        double _t39 = _self02 * _t3;
        double _t40 = _self12 * _t4;
        double _t41 = _self22 * _t5;
        double _t78 = detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        double _t78_inv = 1.0 / _t78;
        double _t79 = detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        double _t79_inv = 1.0 / _t79;
        return invertProduct_degenerate_apiGet_mulAdd_sb1085419_2(dest, destOffset, _t0, _t1, _t2, _t3, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_mulAdd_sb1085419_2(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99, double _t102, double _t103, double _t105) {
        double _t112 = _t2 * detCold(_t28, _t25, _t30, _t32) / _t78;
        double _t116 = -(_sp0 * detCold(_t24, _t25, _t31, _t32));
        double _t117 = -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv);
        double _t121 = -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv);
        double _t122 = -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv);
        dest.put(destOffset, _t98 * _t99 + (_t116 * _t117 + _t102 * _t103));
        dest.put(destOffset + 1, _t121 * _t99 + (_t122 * _t103 + _t117 * _t112));
        return invertProduct_degenerate_apiGet_mulAdd_sb1085419_3(dest, destOffset, _t98, _t99, _t102, _t103, _t105, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t112, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, _t116, _t117, -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), _t121, _t122, -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer invertProduct_degenerate_apiGet_mulAdd_sb1085419_3(java.nio.DoubleBuffer dest, int destOffset, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        dest.put(destOffset + 2, _t113 * _t99 + (_t123 * _t117 + _t115 * _t103));
        dest.put(destOffset + 3, _t118 * _t98 + (_t116 * _t105 + _t119 * _t102));
        dest.put(destOffset + 4, _t121 * _t118 + (_t122 * _t119 + _t112 * _t105));
        dest.put(destOffset + 5, _t118 * _t113 + (_t123 * _t105 + _t119 * _t115));
        dest.put(destOffset + 6, _t98 * _t107 + (_t116 * _t120 + _t102 * _t109));
        dest.put(destOffset + 7, _t121 * _t107 + (_t122 * _t109 + _t120 * _t112));
        dest.put(destOffset + 8, _t113 * _t107 + (_t123 * _t120 + _t115 * _t109));
        return dest;
    }

    public static java.nio.DoubleBuffer normal_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.normal_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normal_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.normal(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.normal_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.normal_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normal_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return normal_apiGet_fma(dest, destOffset, src, srcOffset);
        return normal_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code normal_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer normal_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        double _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.normal_degenerate(dest, destOffset, src, srcOffset);
        return normal_apiGet_fma_s3d9e2962_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self20, -_self00 * _self21, -_self02 * _self11, -_self00 * _self12, -_self01 * _self10, _t28, _t29, _t30, _t35);
    }

    /** Piece 2 of {@code normal_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer normal_apiGet_fma_s3d9e2962_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        double _t35_inv = 1.0 / _t35;
        dest.put(destOffset, _t28 * _t35_inv);
        dest.put(destOffset + 1, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.put(destOffset + 2, (java.lang.Math.fma(_self01, _self12, _t16) - java.lang.Math.fma(_self02, _self11, _t16)) * _t35_inv);
        dest.put(destOffset + 3, -_t30 * _t35_inv);
        dest.put(destOffset + 4, (java.lang.Math.fma(_self00, _self22, _t14) - java.lang.Math.fma(_self02, _self20, _t14)) * _t35_inv);
        dest.put(destOffset + 5, (java.lang.Math.fma(_self02, _self10, _t17) - java.lang.Math.fma(_self00, _self12, _t17)) * _t35_inv);
        dest.put(destOffset + 6, _t29 * _t35_inv);
        dest.put(destOffset + 7, (java.lang.Math.fma(_self01, _self20, _t15) - java.lang.Math.fma(_self00, _self21, _t15)) * _t35_inv);
        dest.put(destOffset + 8, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code normal_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer normal_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsTypedBuffer.normal_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.put(destOffset, _t28 * _t35_inv);
        dest.put(destOffset + 1, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        dest.put(destOffset + 2, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.put(destOffset + 3, -_t30 * _t35_inv);
        return normal_apiGet_mulAdd_s13f377f1_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t35_inv);
    }

    /** Piece 2 of {@code normal_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer normal_apiGet_mulAdd_s13f377f1_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t35_inv) {
        dest.put(destOffset + 4, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        dest.put(destOffset + 5, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.put(destOffset + 6, _t29 * _t35_inv);
        dest.put(destOffset + 7, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.put(destOffset + 8, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer normal_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.normal_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsTypedBuffer.normal_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer normal_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.normal_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer normal_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.normal_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.normal_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.normal_degenerate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer normal_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t2 = unitScale(_self20, _self21, _self22);
        double _t12 = _self11 * _t1;
        double _t13 = _self12 * _t1;
        double _t14 = _self21 * _t2;
        double _t15 = _self22 * _t2;
        double _t16 = _self00 * _t0;
        double _t17 = _self01 * _t0;
        double _t18 = _self02 * _t0;
        double _t19 = _self10 * _t1;
        double _t20 = _self20 * _t2;
        double _t21_inv = 1.0 / detCold(_t16, _t17, _t18, _t19, _t12, _t13, _t20, _t14, _t15);
        double _sp1 = _t1 * _t21_inv;
        double _sp0 = _t0 * _t21_inv;
        dest.put(destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.put(destOffset + 1, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        return normal_degenerate_apiGet_sd94699c6_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _sp1, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer normal_degenerate_apiGet_sd94699c6_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest.put(destOffset + 2, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.put(destOffset + 3, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        dest.put(destOffset + 4, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.put(destOffset + 5, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.put(destOffset + 6, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.put(destOffset + 7, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.put(destOffset + 8, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static double trace_unsafe(java.nio.DoubleBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        return Double3x3OpsKernelsAddress.trace_unsafe(_srcBase);
    }

    public static double trace_api(java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            return Double3x3Ops.trace(src.array(), src.arrayOffset() + srcOffset);
        }
        if (src.order() == java.nio.ByteOrder.nativeOrder()) {
            return Double3x3OpsKernelsSegment.trace_api(java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
        }
        return Double3x3OpsKernelsTypedBuffer.trace_apiGet(src, srcOffset);
    }

    public static double trace_apiGet(java.nio.DoubleBuffer src, int srcOffset) {
        return src.get(srcOffset + 8) + (src.get(srcOffset) + src.get(srcOffset + 4));
    }

    public static java.nio.DoubleBuffer transpose_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.transpose_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer transpose_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.transpose(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.transpose_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.transpose_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer transpose_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self01);
        dest.put(destOffset + 2, _self02);
        dest.put(destOffset + 3, _self10);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self12);
        dest.put(destOffset + 6, _self20);
        dest.put(destOffset + 7, _self21);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer add_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer add_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.add(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.add_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.add_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer add_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.put(destOffset + _i, other.get(otherOffset + _i) + src.get(srcOffset + _i));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer mul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.mul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, scalar);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, scalar);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mul_apiGet(dest, destOffset, src, srcOffset, scalar);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double scalar) {
        for (int _i = 0; _i < 9; _i++) {
            dest.put(destOffset + _i, scalar * src.get(srcOffset + _i));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer negate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer negate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.negate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.negate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.negate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer negate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.put(destOffset + _i, -src.get(srcOffset + _i));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer sub_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.sub(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.sub_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.sub_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer sub_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.put(destOffset + _i, src.get(srcOffset + _i) - other.get(otherOffset + _i));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer set_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer set_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 9) {
            Double3x3Ops.set(dest.array(), dest.arrayOffset() + destOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.set_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.set_apiGet(dest, destOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer set_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.put(destOffset + _i, v.get(vOffset + _i));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x2_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        Double3x3OpsKernelsAddress.setMat2x2_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x2_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 4) {
            Double3x3Ops.setMat2x2(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.setMat2x2_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.setMat2x2_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x2_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m10 = m.get(mOffset + 1);
        double _m01 = m.get(mOffset + 2);
        double _m11 = m.get(mOffset + 3);
        dest.put(destOffset, m.get(mOffset));
        dest.put(destOffset + 1, _m10);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _m01);
        dest.put(destOffset + 4, _m11);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        Double3x3OpsKernelsAddress.setMat2x3_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 6) {
            Double3x3Ops.setMat2x3(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.setMat2x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.setMat2x3_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat2x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m10 = m.get(mOffset + 1);
        double _m01 = m.get(mOffset + 2);
        double _m11 = m.get(mOffset + 3);
        double _m02 = m.get(mOffset + 4);
        double _m12 = m.get(mOffset + 5);
        dest.put(destOffset, m.get(mOffset));
        dest.put(destOffset + 1, _m10);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _m01);
        dest.put(destOffset + 4, _m11);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, _m02);
        dest.put(destOffset + 7, _m12);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat3x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        Double3x3OpsKernelsAddress.setMat3x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat3x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 12) {
            Double3x3Ops.setMat3x4(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.setMat3x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.setMat3x4_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat3x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        double _m01 = m.get(mOffset + 1);
        double _m02 = m.get(mOffset + 2);
        double _m10 = m.get(mOffset + 4);
        double _m11 = m.get(mOffset + 5);
        double _m12 = m.get(mOffset + 6);
        double _m20 = m.get(mOffset + 8);
        double _m21 = m.get(mOffset + 9);
        double _m22 = m.get(mOffset + 10);
        dest.put(destOffset, m.get(mOffset));
        dest.put(destOffset + 1, _m10);
        dest.put(destOffset + 2, _m20);
        dest.put(destOffset + 3, _m01);
        dest.put(destOffset + 4, _m11);
        dest.put(destOffset + 5, _m21);
        dest.put(destOffset + 6, _m02);
        dest.put(destOffset + 7, _m12);
        dest.put(destOffset + 8, _m22);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat4x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset * 8L;
        Double3x3OpsKernelsAddress.setMat4x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat4x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && m.hasArray() && mOffset >= 0 && mOffset <= m.limit() - 16) {
            Double3x3Ops.setMat4x4(dest.array(), dest.arrayOffset() + destOffset, m.array(), m.arrayOffset() + mOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && m.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.setMat4x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(m.duplicate().position(0)), mOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.setMat4x4_apiGet(dest, destOffset, m, mOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer setMat4x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer m, int mOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            int _lom = _l * 4;
            double _em1 = m.get(mOffset + _lom + 1);
            double _em2 = m.get(mOffset + _lom + 2);
            dest.put(destOffset + _lo, m.get(mOffset + _lom));
            dest.put(destOffset + _lo + 1, _em1);
            dest.put(destOffset + _lo + 2, _em2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double tX, double tY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, tX, tY);
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double tX, double tY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.withTranslation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, tX, tY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.withTranslation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, tX, tY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.withTranslation_apiGet(dest, destOffset, src, srcOffset, tX, tY);
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double tX, double tY) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, tX);
        dest.put(destOffset + 7, tY);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer t, int tOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _tBase = UnsafeOpsHolder.U.getLong(t, UnsafeCopy.BB_ADDRESS_OFFSET) + tOffset * 8L;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, _tBase);
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer t, int tOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && t.hasArray() && tOffset >= 0 && tOffset <= t.limit() - 2) {
            Double3x3Ops.withTranslation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, t.array(), t.arrayOffset() + tOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && t.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.withTranslation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(t.duplicate().position(0)), tOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.withTranslation_apiGet(dest, destOffset, src, srcOffset, t, tOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer withTranslation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer t, int tOffset) {
        double _tx = t.get(tOffset);
        double _ty = t.get(tOffset + 1);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _tx);
        dest.put(destOffset + 7, _ty);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromRigid_unsafe(java.nio.DoubleBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeFromRigid_unsafe(_destBase, rRX, rRY, rRZ, rRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromRigid_api(java.nio.DoubleBuffer dest, int destOffset, double rTX, double rTY, double rTZ, double rRX, double rRY, double rRZ, double rRW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeFromRigid(dest.array(), dest.arrayOffset() + destOffset, rTX, rTY, rTZ, rRX, rRY, rRZ, rRW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeFromRigid_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, rRX, rRY, rRZ, rRW);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeFromRigid_apiGet(dest, destOffset, rRX, rRY, rRZ, rRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromRigid_apiGet(java.nio.DoubleBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_apiGet_mulAdd(dest, destOffset, rRX, rRY, rRZ, rRW);
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = java.lang.Math.fma(-rRZ, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(rRY, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(rRZ, _t5, -_t7));
        dest.put(destOffset + 3, java.lang.Math.fma(rRY, _t5, -_t6));
        dest.put(destOffset + 4, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(rRZ, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(rRZ, _t5, _t7));
        dest.put(destOffset + 7, java.lang.Math.fma(rRZ, _t3, -_t8));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /**
     * {@code makeFromRigid_apiGet} with plain multiply-adds ({@code joml.useFma}). Shared by the
     * identical private paths of {@code makeFromRigid} and {@code makeFromDualQuat}; reached only
     * through them.
     */
    private static java.nio.DoubleBuffer makeFromRigid_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = 1.0 - rRZ * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, rRY * _t5 + _t6);
        dest.put(destOffset + 2, rRZ * _t5 - _t7);
        dest.put(destOffset + 3, rRY * _t5 - _t6);
        dest.put(destOffset + 4, _t2 * _t5 + _t9);
        dest.put(destOffset + 5, rRZ * _t3 + _t8);
        dest.put(destOffset + 6, rRZ * _t5 + _t7);
        dest.put(destOffset + 7, rRZ * _t3 - _t8);
        dest.put(destOffset + 8, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromTransform_unsafe(java.nio.DoubleBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeFromTransform_unsafe(_destBase, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromTransform_api(java.nio.DoubleBuffer dest, int destOffset, double tTX, double tTY, double tTZ, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeFromTransform(dest.array(), dest.arrayOffset() + destOffset, tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeFromTransform_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeFromTransform_apiGet(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromTransform_apiGet(java.nio.DoubleBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromTransform_apiGet_mulAdd(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        dest.put(destOffset, java.lang.Math.fma(-java.lang.Math.fma(tRY, tRY, _t3), _t0, tSX));
        dest.put(destOffset + 1, java.lang.Math.fma(tRX, tRY, _t4) * _t0);
        dest.put(destOffset + 2, java.lang.Math.fma(tRX, tRZ, -_t5) * _t0);
        dest.put(destOffset + 3, java.lang.Math.fma(tRX, tRY, -_t4) * _t1);
        dest.put(destOffset + 4, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, _t3), _t1, tSY));
        dest.put(destOffset + 5, java.lang.Math.fma(tRY, tRZ, _t6) * _t1);
        dest.put(destOffset + 6, java.lang.Math.fma(tRX, tRZ, _t5) * _t2);
        dest.put(destOffset + 7, java.lang.Math.fma(tRY, tRZ, -_t6) * _t2);
        dest.put(destOffset + 8, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, tRY * tRY), _t2, tSZ));
        return dest;
    }

    /** {@code makeFromTransform_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeFromTransform_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        dest.put(destOffset, tSX - (tRY * tRY + _t3) * _t0);
        dest.put(destOffset + 1, (tRX * tRY + _t4) * _t0);
        dest.put(destOffset + 2, (tRX * tRZ - _t5) * _t0);
        dest.put(destOffset + 3, (tRX * tRY - _t4) * _t1);
        dest.put(destOffset + 4, tSY - (tRX * tRX + _t3) * _t1);
        dest.put(destOffset + 5, (tRY * tRZ + _t6) * _t1);
        dest.put(destOffset + 6, (tRX * tRZ + _t5) * _t2);
        dest.put(destOffset + 7, (tRY * tRZ - _t6) * _t2);
        dest.put(destOffset + 8, tSZ - (tRX * tRX + tRY * tRY) * _t2);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x2_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.to2x2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x2_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.to2x2(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.to2x2_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.to2x2_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x2_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self01);
        dest.put(destOffset + 3, _self11);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.to2x3_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 6 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.to2x3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.to2x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.to2x3_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer to2x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _loself = _l * 3;
            double _eself1 = src.get(srcOffset + _loself + 1);
            dest.put(destOffset + _lo, src.get(srcOffset + _loself));
            dest.put(destOffset + _lo + 1, _eself1);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer to3x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.to3x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer to3x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 12 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.to3x4(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.to3x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.to3x4_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer to3x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self01);
        dest.put(destOffset + 2, _self02);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _self10);
        dest.put(destOffset + 5, _self11);
        dest.put(destOffset + 6, _self12);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, _self20);
        dest.put(destOffset + 9, _self21);
        dest.put(destOffset + 10, _self22);
        dest.put(destOffset + 11, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer to4x4_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.to4x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer to4x4_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 16 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.to4x4(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.to4x4_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.to4x4_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer to4x4_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _self01);
        dest.put(destOffset + 5, _self11);
        dest.put(destOffset + 6, _self21);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, _self02);
        dest.put(destOffset + 9, _self12);
        dest.put(destOffset + 10, _self22);
        dest.put(destOffset + 11, 0.0);
        dest.put(destOffset + 12, 0.0);
        dest.put(destOffset + 13, 0.0);
        dest.put(destOffset + 14, 0.0);
        dest.put(destOffset + 15, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.toDualQuat_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 8 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.toDualQuat(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.toDualQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.toDualQuat_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toDualQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t1 = 1.0 - _self00;
        double _t13 = _self22 + (_self00 + _self11);
        double _t14 = 1.0 + _t13;
        double _t15 = _self00 + (1.0 - _self11 - _self22);
        double _t16 = _self11 + (_t1 - _self22);
        double _t17 = _self22 + (_t1 - _self11);
        return toDualQuat_apiGet_sa85bfa44_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code toDualQuat_apiGet}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toDualQuat_apiGet_sa85bfa44_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self11, double _self22, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t13 > 0.0) {
            dest.put(destOffset, _sp0 * _t3);
            dest.put(destOffset + 1, _sp0 * _t7);
            dest.put(destOffset + 2, _sp0 * _t9);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.put(destOffset + 1, _sp3 * _t5);
                dest.put(destOffset + 2, _sp3 * _t6);
                dest.put(destOffset + 3, _sp3 * _t3);
            } else {
                if (_self11 > _self22) {
                    dest.put(destOffset, _sp1 * _t5);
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
        dest.put(destOffset + 4, 0.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.toRigid_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 7 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.toRigid(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.toRigid_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.toRigid_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_apiGet_fma(dest, destOffset, src, srcOffset);
        return toRigid_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _ct0 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        return toRigid_apiGet_fma_sacb411a3_1(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t15, _t16, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17, _self21 * _t15);
    }

    /** Piece 2 of {@code toRigid_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_fma_sacb411a3_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t23) {
        double _t24 = _self11 * _t15;
        double _t26 = _self00 * _t17;
        double _t43, _t44, _t45;
        if (java.lang.Math.fma(java.lang.Math.fma(-_t18, _t19, _t20 * _t21), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t18, _t23, -(_t24 * _t21)), _self02 * _t16, java.lang.Math.fma(_t24, _t19, -(_t20 * _t23)) * _t26)) < 0.0) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        double _t46 = 1.0 + _t43;
        double _t47 = 1.0 - _t43;
        double _t58 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t46));
        double _t60 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t47));
        double _t61 = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t47));
        return toRigid_apiGet_fma_sacb411a3_2(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, java.lang.Math.fma(_self12, _t16, _t23), java.lang.Math.fma(_self21, _t15, -_t20), _t43, java.lang.Math.fma(_self01, _t15, _t44), java.lang.Math.fma(_self02, _t16, _t45), java.lang.Math.fma(_self02, _t16, -_t45), java.lang.Math.fma(-_self01, _t15, _t44), _t58, 0.5 / java.lang.Math.sqrt(_t58), _t60, _t61, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t46)), 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code toRigid_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_fma_sacb411a3_2(java.nio.DoubleBuffer dest, int destOffset, double _self11, double _self22, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0, double _t60, double _t61, double _t62, double _sp1, double _sp2) {
        return toRigid_apiGet_fma_sacb411a3_3(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, _t27, _t31, _t43, _t49, _t50, _t51, _t52, _t58, _sp0, _t60, _t61, _t62, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t62));
    }

    /** Piece 4 of {@code toRigid_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_fma_sacb411a3_3(java.nio.DoubleBuffer dest, int destOffset, double _self11, double _self22, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0, double _t60, double _t61, double _t62, double _sp1, double _sp2, double _sp3) {
        if (java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t43)) > 0.0) {
            dest.put(destOffset + 3, _sp0 * _t31);
            dest.put(destOffset + 4, _sp0 * _t51);
            dest.put(destOffset + 5, _sp0 * _t52);
            dest.put(destOffset + 6, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t62));
                dest.put(destOffset + 4, _sp3 * _t49);
                dest.put(destOffset + 5, _sp3 * _t50);
                dest.put(destOffset + 6, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.put(destOffset + 3, _sp1 * _t49);
                    dest.put(destOffset + 4, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.put(destOffset + 5, _sp1 * _t27);
                    dest.put(destOffset + 6, _sp1 * _t51);
                } else {
                    dest.put(destOffset + 3, _sp2 * _t50);
                    dest.put(destOffset + 4, _sp2 * _t27);
                    dest.put(destOffset + 5, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.put(destOffset + 6, _sp2 * _t52);
                }
            }
        }
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        return dest;
    }

    /** {@code toRigid_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _ct0 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        return toRigid_apiGet_mulAdd_sec99b8a2_1(dest, destOffset, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t15, _t16, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17, _self21 * _t15, _self11 * _t15, _self00 * _t17);
    }

    /** Piece 2 of {@code toRigid_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_mulAdd_sec99b8a2_1(java.nio.DoubleBuffer dest, int destOffset, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t15, double _t16, double _t18, double _t19, double _t20, double _t21, double _t23, double _t24, double _t26) {
        double _t43, _t44, _t45;
        if ((_t20 * _t21 - _t18 * _t19) * (_self01 * _t15) + ((_t18 * _t23 - _t24 * _t21) * (_self02 * _t16) + (_t24 * _t19 - _t20 * _t23) * _t26) < 0.0) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        double _t46 = 1.0 + _t43;
        double _t47 = 1.0 - _t43;
        double _t58 = _self11 * _t15 + (_self22 * _t16 + _t46);
        double _t60 = _self11 * _t15 + (_t1 * _t16 + _t47);
        double _t61 = _self22 * _t16 + (_t0 * _t15 + _t47);
        double _t62 = _t0 * _t15 + (_t1 * _t16 + _t46);
        return toRigid_apiGet_mulAdd_sec99b8a2_2(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, _self12 * _t16 + _t23, _self21 * _t15 - _t20, _t43, _self01 * _t15 + _t44, _self02 * _t16 + _t45, _self02 * _t16 - _t45, _t44 - _self01 * _t15, _t58, 0.5 / java.lang.Math.sqrt(_t58), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62));
    }

    /** Piece 3 of {@code toRigid_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toRigid_apiGet_mulAdd_sec99b8a2_2(java.nio.DoubleBuffer dest, int destOffset, double _self11, double _self22, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0, double _t60, double _t61, double _t62, double _sp1, double _sp2, double _sp3) {
        if (_self11 * _t15 + (_self22 * _t16 + _t43) > 0.0) {
            dest.put(destOffset + 3, _sp0 * _t31);
            dest.put(destOffset + 4, _sp0 * _t51);
            dest.put(destOffset + 5, _sp0 * _t52);
            dest.put(destOffset + 6, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t62));
                dest.put(destOffset + 4, _sp3 * _t49);
                dest.put(destOffset + 5, _sp3 * _t50);
                dest.put(destOffset + 6, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.put(destOffset + 3, _sp1 * _t49);
                    dest.put(destOffset + 4, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.put(destOffset + 5, _sp1 * _t27);
                    dest.put(destOffset + 6, _sp1 * _t51);
                } else {
                    dest.put(destOffset + 3, _sp2 * _t50);
                    dest.put(destOffset + 4, _sp2 * _t27);
                    dest.put(destOffset + 5, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.put(destOffset + 6, _sp2 * _t52);
                }
            }
        }
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsTypedBuffer.toRigid_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer toRigid_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.toRigid_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 7 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.toRigid_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.toRigid_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.toRigid_degenerate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toRigid_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_apiGet_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toRigid_degenerate_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self01, _self11, _self21);
        double _t1 = unitScale(_self02, _self12, _self22);
        double _t2 = unitScale(_self00, _self10, _self20);
        double _t12 = _self21 * _t0;
        double _t13 = _self01 * _t0;
        double _t14 = _self11 * _t0;
        double _t15 = _self22 * _t1;
        double _t16 = _self02 * _t1;
        double _t17 = _self12 * _t1;
        double _t18 = _self20 * _t2;
        double _t19 = _self00 * _t2;
        double _t20 = _self10 * _t2;
        double _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        double _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, _t81 * _t81));
        double _t91 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t36, _t36, _t82 * _t82));
        double _t92 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t40, _t40, _t83 * _t83));
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = java.lang.Math.fma(_t34, _t93, -(_t35 * _t97));
                    _t159 = java.lang.Math.fma(_t33, _t97, -_t34 * _t107);
                    _t162 = java.lang.Math.fma(_t35, _t107, -(_t33 * _t93));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = java.lang.Math.fma(_t36, _t96, -_t37 * _t105);
                    _t158 = java.lang.Math.fma(_t37, _t94, -(_t38 * _t96));
                    _t161 = java.lang.Math.fma(_t38, _t105, -_t36 * _t94);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = java.lang.Math.fma(_t34, _t36, _t33 * -_t37);
                    _t158 = java.lang.Math.fma(_t35, _t37, -_t34 * _t38);
                    _t161 = java.lang.Math.fma(_t33, _t38, _t35 * -_t36);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t95));
                    _t163 = java.lang.Math.fma(_t41, _t95, -(_t39 * _t98));
                    _t164 = java.lang.Math.fma(_t40, _t98, -_t41 * _t106);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = java.lang.Math.fma(_t34, _t39, -(_t35 * _t41));
                    _t159 = java.lang.Math.fma(_t33, _t41, _t34 * -_t40);
                    _t162 = java.lang.Math.fma(_t35, _t40, -(_t33 * _t39));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = java.lang.Math.fma(_t39, _t36, -(_t40 * _t38));
                    _t163 = java.lang.Math.fma(_t41, _t38, -(_t39 * _t37));
                    _t164 = java.lang.Math.fma(_t40, _t37, -_t41 * _t36);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if (java.lang.Math.fma(java.lang.Math.fma(_t156, _t157, -(_t158 * _t159)), _t160, java.lang.Math.fma(java.lang.Math.fma(_t161, _t159, -(_t156 * _t162)), _t163, java.lang.Math.fma(_t158, _t162, -(_t161 * _t157)) * _t164)) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        if (_t194 > 0.0) {
            dest.put(destOffset + 3, _sp0 * _t170);
            dest.put(destOffset + 4, _sp0 * _t189);
            dest.put(destOffset + 5, _sp0 * _t190);
            dest.put(destOffset + 6, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t196));
                dest.put(destOffset + 4, _sp3 * _t187);
                dest.put(destOffset + 5, _sp3 * _t188);
                dest.put(destOffset + 6, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.put(destOffset + 3, _sp1 * _t187);
                    dest.put(destOffset + 4, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.put(destOffset + 5, _sp1 * _t172);
                    dest.put(destOffset + 6, _sp1 * _t189);
                } else {
                    dest.put(destOffset + 3, _sp2 * _t188);
                    dest.put(destOffset + 4, _sp2 * _t172);
                    dest.put(destOffset + 5, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.put(destOffset + 6, _sp2 * _t190);
                }
            }
        }
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        return dest;
    }

    /** {@code toRigid_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toRigid_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self01, _self11, _self21);
        double _t1 = unitScale(_self02, _self12, _self22);
        double _t2 = unitScale(_self00, _self10, _self20);
        double _t12 = _self21 * _t0;
        double _t13 = _self01 * _t0;
        double _t14 = _self11 * _t0;
        double _t15 = _self22 * _t1;
        double _t16 = _self02 * _t1;
        double _t17 = _self12 * _t1;
        double _t18 = _self20 * _t2;
        double _t19 = _self00 * _t2;
        double _t20 = _self10 * _t2;
        double _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        double _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        double _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(_t33 * _t33 + _t81 * _t81);
        double _t91 = 1.0 / java.lang.Math.sqrt(_t36 * _t36 + _t82 * _t82);
        double _t92 = 1.0 / java.lang.Math.sqrt(_t40 * _t40 + _t83 * _t83);
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = _t34 * _t93 - _t35 * _t97;
                    _t159 = _t33 * _t97 - _t34 * _t107;
                    _t162 = _t35 * _t107 - _t33 * _t93;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t36 * _t96 - _t37 * _t105;
                    _t158 = _t37 * _t94 - _t38 * _t96;
                    _t161 = _t38 * _t105 - _t36 * _t94;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = _t34 * _t36 - _t33 * _t37;
                    _t158 = _t35 * _t37 - _t34 * _t38;
                    _t161 = _t33 * _t38 - _t35 * _t36;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = _t39 * _t106 - _t40 * _t95;
                    _t163 = _t41 * _t95 - _t39 * _t98;
                    _t164 = _t40 * _t98 - _t41 * _t106;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t34 * _t39 - _t35 * _t41;
                    _t159 = _t33 * _t41 - _t34 * _t40;
                    _t162 = _t35 * _t40 - _t33 * _t39;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t39 * _t36 - _t40 * _t38;
                    _t163 = _t41 * _t38 - _t39 * _t37;
                    _t164 = _t40 * _t37 - _t41 * _t36;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if ((_t156 * _t157 - _t158 * _t159) * _t160 + ((_t161 * _t159 - _t156 * _t162) * _t163 + (_t158 * _t162 - _t161 * _t157) * _t164) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        if (_t194 > 0.0) {
            dest.put(destOffset + 3, _sp0 * _t170);
            dest.put(destOffset + 4, _sp0 * _t189);
            dest.put(destOffset + 5, _sp0 * _t190);
            dest.put(destOffset + 6, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t196));
                dest.put(destOffset + 4, _sp3 * _t187);
                dest.put(destOffset + 5, _sp3 * _t188);
                dest.put(destOffset + 6, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.put(destOffset + 3, _sp1 * _t187);
                    dest.put(destOffset + 4, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.put(destOffset + 5, _sp1 * _t172);
                    dest.put(destOffset + 6, _sp1 * _t189);
                } else {
                    dest.put(destOffset + 3, _sp2 * _t188);
                    dest.put(destOffset + 4, _sp2 * _t172);
                    dest.put(destOffset + 5, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.put(destOffset + 6, _sp2 * _t190);
                }
            }
        }
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        return dest;
    }

    public static java.nio.DoubleBuffer toTransform_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.toTransform_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toTransform_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 10 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.toTransform(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.toTransform_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.toTransform_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toTransform_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_apiGet_fma(dest, destOffset, src, srcOffset);
        return toTransform_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t12 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t14 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        return toTransform_apiGet_fma_s7cda5560_4(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** Part 1 of {@code toTransform_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double toTransform_apiGet_fma_s7cda5560_1(double _self01, double _self02, double _t15, double _t16, double _t19, double _t20, double _t21, double _t22, double _t24, double _t25, double _t27) {
        return java.lang.Math.fma(java.lang.Math.fma(-_t19, _t20, _t21 * _t22), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t19, _t24, -(_t25 * _t22)), _self02 * _t16, java.lang.Math.fma(_t25, _t20, -(_t21 * _t24)) * _t27));
    }

    /** Part 2 of {@code toTransform_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static void toTransform_apiGet_fma_s7cda5560_2(java.nio.DoubleBuffer dest, int destOffset, double _t20, double _t25, double _t28, double _t32, double _t33, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        dest.put(destOffset + 4, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.put(destOffset + 5, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.put(destOffset + 6, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
    }

    /** Part 3 of {@code toTransform_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_fma_s7cda5560_3(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t18, double _t43) {
        dest.put(destOffset + 7, _t43 < 0.0 ? -_t18 : _t18);
        dest.put(destOffset + 8, java.lang.Math.sqrt(_t12));
        dest.put(destOffset + 9, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** Piece 2 of {@code toTransform_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_fma_s7cda5560_4(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17, double _t19, double _t20, double _t21, double _t22) {
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = toTransform_apiGet_fma_s7cda5560_1(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        double _t44, _t45, _t46;
        if (_t43 < 0.0) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        double _t47 = 1.0 + _t44;
        double _t48 = 1.0 - _t44;
        double _t59 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t47));
        double _t61 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t48));
        toTransform_apiGet_fma_s7cda5560_2(dest, destOffset, _t20, _t25, java.lang.Math.fma(_self12, _t16, _t24), java.lang.Math.fma(_self21, _t15, -_t21), Math.max(_t25, _t20), _t44, java.lang.Math.fma(_self01, _t15, _t45), java.lang.Math.fma(_self02, _t16, _t46), java.lang.Math.fma(_self02, _t16, -_t46), java.lang.Math.fma(-_self01, _t15, _t45), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t44)), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)), 0.5 / java.lang.Math.sqrt(_t61));
        return toTransform_apiGet_fma_s7cda5560_3(dest, destOffset, _t12, _t13, _t18, _t43);
    }

    /** {@code toTransform_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t12 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t14 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        return toTransform_apiGet_mulAdd_se91bbb57_4(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** Part 1 of {@code toTransform_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double toTransform_apiGet_mulAdd_se91bbb57_1(double _self01, double _self02, double _t15, double _t16, double _t19, double _t20, double _t21, double _t22, double _t24, double _t25, double _t27) {
        return (_t21 * _t22 - _t19 * _t20) * (_self01 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_self02 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
    }

    /** Part 2 of {@code toTransform_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static void toTransform_apiGet_mulAdd_se91bbb57_2(java.nio.DoubleBuffer dest, int destOffset, double _t20, double _t25, double _t28, double _t32, double _t33, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        dest.put(destOffset + 4, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.put(destOffset + 5, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.put(destOffset + 6, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
    }

    /** Part 3 of {@code toTransform_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_mulAdd_se91bbb57_3(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t18, double _t43) {
        dest.put(destOffset + 7, _t43 < 0.0 ? -_t18 : _t18);
        dest.put(destOffset + 8, java.lang.Math.sqrt(_t12));
        dest.put(destOffset + 9, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** Piece 2 of {@code toTransform_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer toTransform_apiGet_mulAdd_se91bbb57_4(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17, double _t19, double _t20, double _t21, double _t22) {
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = toTransform_apiGet_mulAdd_se91bbb57_1(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        double _t44, _t45, _t46;
        if (_t43 < 0.0) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        double _t47 = 1.0 + _t44;
        double _t48 = 1.0 - _t44;
        double _t59 = _self11 * _t15 + (_self22 * _t16 + _t47);
        double _t61 = _self11 * _t15 + (_t1 * _t16 + _t48);
        toTransform_apiGet_mulAdd_se91bbb57_2(dest, destOffset, _t20, _t25, _self12 * _t16 + _t24, _self21 * _t15 - _t21, Math.max(_t25, _t20), _t44, _self01 * _t15 + _t45, _self02 * _t16 + _t46, _self02 * _t16 - _t46, _t45 - _self01 * _t15, _self11 * _t15 + (_self22 * _t16 + _t44), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _self22 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47), 0.5 / java.lang.Math.sqrt(_t61));
        return toTransform_apiGet_mulAdd_se91bbb57_3(dest, destOffset, _t12, _t13, _t18, _t43);
    }

    public static java.nio.DoubleBuffer toTransform_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsTypedBuffer.toTransform_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer toTransform_degenerate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.toTransform_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer toTransform_degenerate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 10 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.toTransform_degenerate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.toTransform_degenerate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.toTransform_degenerate_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer toTransform_degenerate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_apiGet_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toTransform_degenerate_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self01, _self11, _self21);
        double _t1 = unitScale(_self02, _self12, _self22);
        double _t2 = unitScale(_self00, _self10, _self20);
        double _t12 = _self21 * _t0;
        double _t13 = _self01 * _t0;
        double _t14 = _self11 * _t0;
        double _t15 = _self22 * _t1;
        double _t16 = _self02 * _t1;
        double _t17 = _self12 * _t1;
        double _t18 = _self20 * _t2;
        double _t19 = _self00 * _t2;
        double _t20 = _self10 * _t2;
        double _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        double _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t35 = _t30 * _t20;
        double _t36 = _t30 * _t18;
        double _t37 = _t30 * _t19;
        double _t38 = _t31 * _t17;
        double _t39 = _t31 * _t15;
        double _t40 = _t31 * _t16;
        double _t41 = _t32 * _t13;
        double _t42 = _t32 * _t14;
        double _t43 = _t32 * _t12;
        double _t44 = java.lang.Math.abs(_t36);
        double _t45 = java.lang.Math.abs(_t37);
        double _t46 = java.lang.Math.abs(_t39);
        double _t47 = java.lang.Math.abs(_t40);
        double _t48 = java.lang.Math.abs(_t43);
        double _t49 = java.lang.Math.abs(_t41);
        double _t50 = _t29 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t29) / _t2;
        double _t84 = _t44 < _t45 ? -_t37 : _t36;
        double _t85 = _t46 < _t47 ? -_t40 : _t39;
        double _t86 = _t48 < _t49 ? -_t41 : _t43;
        double _t93 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, _t84 * _t84));
        double _t94 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t38, _t38, _t85 * _t85));
        double _t95 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t86 * _t86));
        double _t96 = _t93 * (_t44 < _t45 ? _t35 : 0.0);
        double _t97 = _t94 * (_t46 < _t47 ? _t38 : 0.0);
        double _t98 = _t95 * (_t48 < _t49 ? _t42 : 0.0);
        double _t99 = _t94 * (_t46 < _t47 ? 0.0 : -_t38);
        double _t100 = _t93 * (_t44 < _t45 ? 0.0 : -_t35);
        double _t101 = _t95 * (_t48 < _t49 ? 0.0 : -_t42);
        double _t108 = _t94 * _t85;
        double _t109 = _t95 * _t86;
        double _t110 = _t93 * _t84;
        double _t159, _t161, _t164, _t160, _t162, _t165, _t163, _t166, _t167;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t159 = 0.0;
                    _t161 = 1.0;
                    _t164 = 0.0;
                    _t160 = 0.0;
                    _t162 = 0.0;
                    _t165 = 1.0;
                    _t163 = 0.0;
                    _t166 = 0.0;
                    _t167 = 1.0;
                } else {
                    _t159 = _t96;
                    _t161 = _t110;
                    _t164 = _t100;
                    _t160 = java.lang.Math.fma(_t36, _t96, -(_t37 * _t100));
                    _t162 = java.lang.Math.fma(_t35, _t100, -_t36 * _t110);
                    _t165 = java.lang.Math.fma(_t37, _t110, -(_t35 * _t96));
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t159 = java.lang.Math.fma(_t38, _t99, -_t39 * _t108);
                    _t161 = java.lang.Math.fma(_t39, _t97, -(_t40 * _t99));
                    _t164 = java.lang.Math.fma(_t40, _t108, -_t38 * _t97);
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t99;
                    _t166 = _t108;
                    _t167 = _t97;
                } else {
                    _t159 = java.lang.Math.fma(_t36, _t38, _t35 * -_t39);
                    _t161 = java.lang.Math.fma(_t37, _t39, -_t36 * _t40);
                    _t164 = java.lang.Math.fma(_t35, _t40, _t37 * -_t38);
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t109;
                    _t162 = _t98;
                    _t165 = _t101;
                    _t163 = java.lang.Math.fma(_t41, _t109, -(_t42 * _t98));
                    _t166 = java.lang.Math.fma(_t43, _t98, -(_t41 * _t101));
                    _t167 = java.lang.Math.fma(_t42, _t101, -_t43 * _t109);
                } else {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = java.lang.Math.fma(_t36, _t41, -(_t37 * _t43));
                    _t162 = java.lang.Math.fma(_t35, _t43, _t36 * -_t42);
                    _t165 = java.lang.Math.fma(_t37, _t42, -(_t35 * _t41));
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = java.lang.Math.fma(_t41, _t38, -(_t42 * _t40));
                    _t166 = java.lang.Math.fma(_t43, _t40, -(_t41 * _t39));
                    _t167 = java.lang.Math.fma(_t42, _t39, -_t43 * _t38);
                } else {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            }
        }
        double _t173 = _t164 - _t160;
        double _t174 = Math.max(_t161, _t165);
        double _t175 = _t164 + _t160;
        double _t184 = java.lang.Math.fma(java.lang.Math.fma(_t159, _t160, -(_t161 * _t162)), _t163, java.lang.Math.fma(java.lang.Math.fma(_t164, _t162, -(_t159 * _t165)), _t166, java.lang.Math.fma(_t161, _t165, -(_t164 * _t160)) * _t167));
        double _t185, _t186, _t187;
        if (_t184 < 0.0) {
            _t185 = -_t167;
            _t186 = -_t166;
            _t187 = -_t163;
        } else {
            _t185 = _t167;
            _t186 = _t166;
            _t187 = _t163;
        }
        double _t190 = _t186 + _t159;
        double _t191 = _t187 + _t162;
        double _t192 = _t162 - _t187;
        double _t193 = _t186 - _t159;
        double _t197 = _t185 + _t161 + _t165;
        double _t198 = 1.0 + _t197;
        double _t199 = 1.0 + _t185 - _t161 - _t165;
        double _t200 = 1.0 + _t161 - _t185 - _t165;
        double _t201 = 1.0 + _t165 - _t185 - _t161;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t200);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t201);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t199);
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.put(destOffset + 4, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.put(destOffset + 5, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.put(destOffset + 6, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.put(destOffset + 7, _t184 < 0.0 ? -_t50 : _t50);
        dest.put(destOffset + 8, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.put(destOffset + 9, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    /** {@code toTransform_degenerate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer toTransform_degenerate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = unitScale(_self01, _self11, _self21);
        double _t1 = unitScale(_self02, _self12, _self22);
        double _t2 = unitScale(_self00, _self10, _self20);
        double _t12 = _self21 * _t0;
        double _t13 = _self01 * _t0;
        double _t14 = _self11 * _t0;
        double _t15 = _self22 * _t1;
        double _t16 = _self02 * _t1;
        double _t17 = _self12 * _t1;
        double _t18 = _self20 * _t2;
        double _t19 = _self00 * _t2;
        double _t20 = _self10 * _t2;
        double _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        double _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        double _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t35 = _t30 * _t20;
        double _t36 = _t30 * _t18;
        double _t37 = _t30 * _t19;
        double _t38 = _t31 * _t17;
        double _t39 = _t31 * _t15;
        double _t40 = _t31 * _t16;
        double _t41 = _t32 * _t13;
        double _t42 = _t32 * _t14;
        double _t43 = _t32 * _t12;
        double _t44 = java.lang.Math.abs(_t36);
        double _t45 = java.lang.Math.abs(_t37);
        double _t46 = java.lang.Math.abs(_t39);
        double _t47 = java.lang.Math.abs(_t40);
        double _t48 = java.lang.Math.abs(_t43);
        double _t49 = java.lang.Math.abs(_t41);
        double _t50 = _t29 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t29) / _t2;
        double _t84 = _t44 < _t45 ? -_t37 : _t36;
        double _t85 = _t46 < _t47 ? -_t40 : _t39;
        double _t86 = _t48 < _t49 ? -_t41 : _t43;
        double _t93 = 1.0 / java.lang.Math.sqrt(_t35 * _t35 + _t84 * _t84);
        double _t94 = 1.0 / java.lang.Math.sqrt(_t38 * _t38 + _t85 * _t85);
        double _t95 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t86 * _t86);
        double _t96 = _t93 * (_t44 < _t45 ? _t35 : 0.0);
        double _t97 = _t94 * (_t46 < _t47 ? _t38 : 0.0);
        double _t98 = _t95 * (_t48 < _t49 ? _t42 : 0.0);
        double _t99 = _t94 * (_t46 < _t47 ? 0.0 : -_t38);
        double _t100 = _t93 * (_t44 < _t45 ? 0.0 : -_t35);
        double _t101 = _t95 * (_t48 < _t49 ? 0.0 : -_t42);
        double _t108 = _t94 * _t85;
        double _t109 = _t95 * _t86;
        double _t110 = _t93 * _t84;
        double _t159, _t161, _t164, _t160, _t162, _t165, _t163, _t166, _t167;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t159 = 0.0;
                    _t161 = 1.0;
                    _t164 = 0.0;
                    _t160 = 0.0;
                    _t162 = 0.0;
                    _t165 = 1.0;
                    _t163 = 0.0;
                    _t166 = 0.0;
                    _t167 = 1.0;
                } else {
                    _t159 = _t96;
                    _t161 = _t110;
                    _t164 = _t100;
                    _t160 = _t36 * _t96 - _t37 * _t100;
                    _t162 = _t35 * _t100 - _t36 * _t110;
                    _t165 = _t37 * _t110 - _t35 * _t96;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t159 = _t38 * _t99 - _t39 * _t108;
                    _t161 = _t39 * _t97 - _t40 * _t99;
                    _t164 = _t40 * _t108 - _t38 * _t97;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t99;
                    _t166 = _t108;
                    _t167 = _t97;
                } else {
                    _t159 = _t36 * _t38 - _t35 * _t39;
                    _t161 = _t37 * _t39 - _t36 * _t40;
                    _t164 = _t35 * _t40 - _t37 * _t38;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t109;
                    _t162 = _t98;
                    _t165 = _t101;
                    _t163 = _t41 * _t109 - _t42 * _t98;
                    _t166 = _t43 * _t98 - _t41 * _t101;
                    _t167 = _t42 * _t101 - _t43 * _t109;
                } else {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t36 * _t41 - _t37 * _t43;
                    _t162 = _t35 * _t43 - _t36 * _t42;
                    _t165 = _t37 * _t42 - _t35 * _t41;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t41 * _t38 - _t42 * _t40;
                    _t166 = _t43 * _t40 - _t41 * _t39;
                    _t167 = _t42 * _t39 - _t43 * _t38;
                } else {
                    _t159 = _t41;
                    _t161 = _t42;
                    _t164 = _t43;
                    _t160 = _t38;
                    _t162 = _t40;
                    _t165 = _t39;
                    _t163 = _t36;
                    _t166 = _t35;
                    _t167 = _t37;
                }
            }
        }
        double _t173 = _t164 - _t160;
        double _t174 = Math.max(_t161, _t165);
        double _t175 = _t164 + _t160;
        double _t184 = (_t159 * _t160 - _t161 * _t162) * _t163 + ((_t164 * _t162 - _t159 * _t165) * _t166 + (_t161 * _t165 - _t164 * _t160) * _t167);
        double _t185, _t186, _t187;
        if (_t184 < 0.0) {
            _t185 = -_t167;
            _t186 = -_t166;
            _t187 = -_t163;
        } else {
            _t185 = _t167;
            _t186 = _t166;
            _t187 = _t163;
        }
        double _t190 = _t186 + _t159;
        double _t191 = _t187 + _t162;
        double _t192 = _t162 - _t187;
        double _t193 = _t186 - _t159;
        double _t197 = _t185 + _t161 + _t165;
        double _t198 = 1.0 + _t197;
        double _t199 = 1.0 + _t185 - _t161 - _t165;
        double _t200 = 1.0 + _t161 - _t185 - _t165;
        double _t201 = 1.0 + _t165 - _t185 - _t161;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t200);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t201);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t199);
        dest.put(destOffset, 0.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.put(destOffset + 4, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.put(destOffset + 5, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.put(destOffset + 6, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.put(destOffset + 7, _t184 < 0.0 ? -_t50 : _t50);
        dest.put(destOffset + 8, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.put(destOffset + 9, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeRotation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.decomposeRotation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeRotation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.decomposeRotation(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.decomposeRotation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.decomposeRotation_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeRotation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeRotation_apiGet_fma(dest, destOffset, src, srcOffset);
        return decomposeRotation_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeRotation_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        double _t14 = _self00 * _t9;
        double _t15 = _self10 * _t9;
        double _t17 = _t9 * _t9;
        double _t18 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11)) * _t17;
        double _t22 = java.lang.Math.fma(_t0, _t18, _self21);
        double _t23 = java.lang.Math.fma(_t1, _t18, _self01);
        double _t24 = java.lang.Math.fma(_t2, _t18, _self11);
        double _t28 = java.lang.Math.fma(_self20, _t22, java.lang.Math.fma(_self00, _t23, _self10 * _t24)) * _t17;
        double _t32 = java.lang.Math.fma(_t0, _t28, _t22);
        double _t33 = java.lang.Math.fma(_t1, _t28, _t23);
        double _t34 = java.lang.Math.fma(_t2, _t28, _t24);
        double _t38 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t33, _t33, _t34 * _t34)));
        double _t42 = _t38 * _t34;
        double _t43 = _t38 * _t33;
        return decomposeRotation_apiGet_fma_scb130a68_1(dest, destOffset, src, srcOffset, _t14, _t15, _self20 * _t9, _t42, _t43, _t38 * _t32, java.lang.Math.fma(_t14, _t42, -(_t15 * _t43)));
    }

    /** Piece 2 of {@code decomposeRotation_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_fma_scb130a68_1(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44, double _t51) {
        double _t52 = java.lang.Math.fma(_t15, _t44, -(_t16 * _t42));
        double _t53 = java.lang.Math.fma(_t16, _t43, -(_t14 * _t44));
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (java.lang.Math.fma(src.get(srcOffset + 8), _t51, java.lang.Math.fma(src.get(srcOffset + 6), _t52, src.get(srcOffset + 7) * _t53)) < 0.0) {
            _t57 = -_t14;
            _t58 = -_t15;
            _t59 = -_t16;
            _t63 = -_t51;
            _t64 = -_t53;
            _t65 = -_t52;
        } else {
            _t57 = _t14;
            _t58 = _t15;
            _t59 = _t16;
            _t63 = _t51;
            _t64 = _t53;
            _t65 = _t52;
        }
        double _t60 = _t42 + _t57;
        double _t73 = _t60 + _t63;
        double _t77 = 1.0 + _t73;
        double _t78 = 1.0 + (_t57 - (_t42 + _t63));
        double _t79 = 1.0 + (_t42 - (_t57 + _t63));
        double _t80 = 1.0 + (_t63 - _t60);
        return decomposeRotation_apiGet_fma_scb130a68_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_fma_scb130a68_2(java.nio.DoubleBuffer dest, int destOffset, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            dest.put(destOffset, _sp0 * _t66);
            dest.put(destOffset + 1, _sp0 * _t72);
            dest.put(destOffset + 2, _sp0 * _t62);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.put(destOffset + 1, _sp3 * _t61);
                dest.put(destOffset + 2, _sp3 * _t71);
                dest.put(destOffset + 3, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.put(destOffset, _sp1 * _t61);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.put(destOffset + 2, _sp1 * _t69);
                    dest.put(destOffset + 3, _sp1 * _t72);
                } else {
                    dest.put(destOffset, _sp2 * _t71);
                    dest.put(destOffset + 1, _sp2 * _t69);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.put(destOffset + 3, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    /** {@code decomposeRotation_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        double _t14 = _self00 * _t9;
        double _t15 = _self10 * _t9;
        double _t17 = _t9 * _t9;
        double _t18 = (_self20 * _self21 + (_self00 * _self01 + _self10 * _self11)) * _t17;
        double _t22 = _t0 * _t18 + _self21;
        double _t23 = _t1 * _t18 + _self01;
        double _t24 = _t2 * _t18 + _self11;
        double _t28 = (_self20 * _t22 + (_self00 * _t23 + _self10 * _t24)) * _t17;
        double _t32 = _t0 * _t28 + _t22;
        double _t33 = _t1 * _t28 + _t23;
        double _t34 = _t2 * _t28 + _t24;
        double _t38 = 1.0 / java.lang.Math.sqrt(_t32 * _t32 + (_t33 * _t33 + _t34 * _t34));
        double _t42 = _t38 * _t34;
        double _t43 = _t38 * _t33;
        return decomposeRotation_apiGet_mulAdd_sa93af3f_1(dest, destOffset, src, srcOffset, _t14, _t15, _self20 * _t9, _t42, _t43, _t38 * _t32, _t14 * _t42 - _t15 * _t43);
    }

    /** Piece 2 of {@code decomposeRotation_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_mulAdd_sa93af3f_1(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44, double _t51) {
        double _t52 = _t15 * _t44 - _t16 * _t42;
        double _t53 = _t16 * _t43 - _t14 * _t44;
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (src.get(srcOffset + 8) * _t51 + (src.get(srcOffset + 6) * _t52 + src.get(srcOffset + 7) * _t53) < 0.0) {
            _t57 = -_t14;
            _t58 = -_t15;
            _t59 = -_t16;
            _t63 = -_t51;
            _t64 = -_t53;
            _t65 = -_t52;
        } else {
            _t57 = _t14;
            _t58 = _t15;
            _t59 = _t16;
            _t63 = _t51;
            _t64 = _t53;
            _t65 = _t52;
        }
        double _t60 = _t42 + _t57;
        double _t73 = _t60 + _t63;
        double _t77 = 1.0 + _t73;
        double _t78 = 1.0 + (_t57 - (_t42 + _t63));
        double _t79 = 1.0 + (_t42 - (_t57 + _t63));
        double _t80 = 1.0 + (_t63 - _t60);
        return decomposeRotation_apiGet_mulAdd_sa93af3f_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeRotation_apiGet_mulAdd_sa93af3f_2(java.nio.DoubleBuffer dest, int destOffset, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            dest.put(destOffset, _sp0 * _t66);
            dest.put(destOffset + 1, _sp0 * _t72);
            dest.put(destOffset + 2, _sp0 * _t62);
            dest.put(destOffset + 3, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.put(destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.put(destOffset + 1, _sp3 * _t61);
                dest.put(destOffset + 2, _sp3 * _t71);
                dest.put(destOffset + 3, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.put(destOffset, _sp1 * _t61);
                    dest.put(destOffset + 1, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.put(destOffset + 2, _sp1 * _t69);
                    dest.put(destOffset + 3, _sp1 * _t72);
                } else {
                    dest.put(destOffset, _sp2 * _t71);
                    dest.put(destOffset + 1, _sp2 * _t69);
                    dest.put(destOffset + 2, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.put(destOffset + 3, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeScale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.decomposeScale_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeScale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.decomposeScale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.decomposeScale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.decomposeScale_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeScale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeScale_apiGet_fma(dest, destOffset, src, srcOffset);
        return decomposeScale_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeScale_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeScale_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = -_self10;
        double _t1 = -_self20;
        double _t2 = -_self00;
        double _t7 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t10 = java.lang.Math.sqrt(_t7);
        double _t13 = _t7 != 0.0 ? 1.0 / _t10 : 0.0;
        double _t18 = _self00 * _t13;
        double _t19 = _self10 * _t13;
        double _t20 = _self20 * _t13;
        double _t22 = _t13 * _t13;
        double _t24 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11)) * _t22;
        double _t33 = -java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        return decomposeScale_apiGet_fma_s4efd8890_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, java.lang.Math.fma(_t1, _t24, _self21), java.lang.Math.fma(_t2, _t24, _self01), java.lang.Math.fma(_t0, _t24, _self11), java.lang.Math.fma(_t33, _t20, _self22), java.lang.Math.fma(_t33, _t18, _self02), java.lang.Math.fma(_t33, _t19, _self12));
    }

    /** Piece 2 of {@code decomposeScale_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeScale_apiGet_fma_s4efd8890_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t37, double _t38, double _t39) {
        double _t42 = java.lang.Math.fma(_self20, _t28, java.lang.Math.fma(_self00, _t29, _self10 * _t30)) * _t22;
        double _t46 = java.lang.Math.fma(_t0, _t42, _t30);
        double _t47 = java.lang.Math.fma(_t1, _t42, _t28);
        double _t48 = java.lang.Math.fma(_t2, _t42, _t29);
        double _t51 = java.lang.Math.fma(_t47, _t47, java.lang.Math.fma(_t48, _t48, _t46 * _t46));
        double _t53 = java.lang.Math.sqrt(_t51);
        double _t56 = _t51 != 0.0 ? 1.0 / _t53 : 0.0;
        double _t60 = _t46 * _t56;
        double _t61 = _t48 * _t56;
        double _t62 = _t47 * _t56;
        double _t66 = -java.lang.Math.fma(_t37, _t62, java.lang.Math.fma(_t38, _t61, _t39 * _t60));
        double _t70 = java.lang.Math.fma(_t66, _t62, _t37);
        double _t71 = java.lang.Math.fma(_t66, _t61, _t38);
        double _t72 = java.lang.Math.fma(_t66, _t60, _t39);
        dest.put(destOffset, java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t61)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t62, -(_t20 * _t60)), _self12 * java.lang.Math.fma(_t20, _t61, -(_t18 * _t62)))) < 0.0 ? -_t10 : _t10);
        dest.put(destOffset + 1, _t53);
        dest.put(destOffset + 2, java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, _t72 * _t72))));
        return dest;
    }

    /** {@code decomposeScale_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeScale_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = -_self10;
        double _t1 = -_self20;
        double _t2 = -_self00;
        double _t7 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t10 = java.lang.Math.sqrt(_t7);
        double _t13 = _t7 != 0.0 ? 1.0 / _t10 : 0.0;
        double _t18 = _self00 * _t13;
        double _t19 = _self10 * _t13;
        double _t20 = _self20 * _t13;
        double _t22 = _t13 * _t13;
        double _t24 = (_self20 * _self21 + (_self00 * _self01 + _self10 * _self11)) * _t22;
        double _t33 = -(_self22 * _t20 + (_self02 * _t18 + _self12 * _t19));
        return decomposeScale_apiGet_mulAdd_sa9e63247_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, _t1 * _t24 + _self21, _t2 * _t24 + _self01, _t0 * _t24 + _self11, _t33 * _t20 + _self22, _t33 * _t18 + _self02, _t33 * _t19 + _self12);
    }

    /** Piece 2 of {@code decomposeScale_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeScale_apiGet_mulAdd_sa9e63247_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t37, double _t38, double _t39) {
        double _t42 = (_self20 * _t28 + (_self00 * _t29 + _self10 * _t30)) * _t22;
        double _t46 = _t0 * _t42 + _t30;
        double _t47 = _t1 * _t42 + _t28;
        double _t48 = _t2 * _t42 + _t29;
        double _t51 = _t47 * _t47 + (_t48 * _t48 + _t46 * _t46);
        double _t53 = java.lang.Math.sqrt(_t51);
        double _t56 = _t51 != 0.0 ? 1.0 / _t53 : 0.0;
        double _t60 = _t46 * _t56;
        double _t61 = _t48 * _t56;
        double _t62 = _t47 * _t56;
        double _t66 = -(_t37 * _t62 + (_t38 * _t61 + _t39 * _t60));
        double _t70 = _t66 * _t62 + _t37;
        double _t71 = _t66 * _t61 + _t38;
        double _t72 = _t66 * _t60 + _t39;
        dest.put(destOffset, _self22 * (_t18 * _t60 - _t19 * _t61) + (_self02 * (_t19 * _t62 - _t20 * _t60) + _self12 * (_t20 * _t61 - _t18 * _t62)) < 0.0 ? -_t10 : _t10);
        dest.put(destOffset + 1, _t53);
        dest.put(destOffset + 2, java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + _t72 * _t72)));
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeScale_degenerate(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        return Double3x3Ops.decomposeScale(dest, destOffset, src, srcOffset);
    }

    public static java.nio.DoubleBuffer decomposeSkew_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.decomposeSkew_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeSkew_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.decomposeSkew(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.decomposeSkew_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.decomposeSkew_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer decomposeSkew_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSkew_apiGet_fma(dest, destOffset, src, srcOffset);
        return decomposeSkew_apiGet_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeSkew_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSkew_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t8 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11));
        double _t12 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        double _t17 = _self20 * _t12;
        double _t18 = _self00 * _t12;
        double _t19 = _self10 * _t12;
        double _t22 = _t12 * _t12;
        double _t24 = _t8 * _t22;
        double _t32 = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        return decomposeSkew_apiGet_fma_sfe248438_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, java.lang.Math.fma(_t0, _t24, _self21), java.lang.Math.fma(_t1, _t24, _self01), java.lang.Math.fma(_t2, _t24, _self11), _t32, java.lang.Math.fma(-_t32, _t17, _self22), java.lang.Math.fma(-_t32, _t18, _self02), java.lang.Math.fma(-_t32, _t19, _self12));
    }

    /** Piece 2 of {@code decomposeSkew_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSkew_apiGet_fma_sfe248438_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30, double _t32, double _t36, double _t37, double _t38) {
        double _t41 = java.lang.Math.fma(_self20, _t28, java.lang.Math.fma(_self00, _t29, _self10 * _t30)) * _t22;
        double _t45 = java.lang.Math.fma(_t0, _t41, _t28);
        double _t46 = java.lang.Math.fma(_t1, _t41, _t29);
        double _t47 = java.lang.Math.fma(_t2, _t41, _t30);
        double _t54 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t47 * _t47)));
        double _t58 = _t45 * _t54;
        double _t59 = _t46 * _t54;
        double _t60 = _t47 * _t54;
        double _t73 = java.lang.Math.fma(_t36, _t58, java.lang.Math.fma(_t37, _t59, _t38 * _t60));
        double _t78 = java.lang.Math.fma(-_t73, _t58, _t36);
        double _t79 = java.lang.Math.fma(-_t73, _t59, _t37);
        double _t80 = java.lang.Math.fma(-_t73, _t60, _t38);
        return decomposeSkew_apiGet_fma_sfe248438_2(dest, destOffset, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t79, _t79, _t80 * _t80))));
    }

    /** Piece 3 of {@code decomposeSkew_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSkew_apiGet_fma_sfe248438_2(java.nio.DoubleBuffer dest, int destOffset, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t59)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t58, -(_t17 * _t60)), _self12 * java.lang.Math.fma(_t17, _t59, -(_t18 * _t58)))) < 0.0) {
            dest.put(destOffset + 1, _t85 * -_t32);
            dest.put(destOffset + 2, _t54 * -_t21);
        } else {
            dest.put(destOffset + 1, _t85 * _t32);
            dest.put(destOffset + 2, _t54 * _t21);
        }
        dest.put(destOffset, _t73 * _t85);
        return dest;
    }

    /** {@code decomposeSkew_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer decomposeSkew_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t8 = _self20 * _self21 + (_self00 * _self01 + _self10 * _self11);
        double _t12 = 1.0 / java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        double _t17 = _self20 * _t12;
        double _t18 = _self00 * _t12;
        double _t19 = _self10 * _t12;
        double _t22 = _t12 * _t12;
        double _t24 = _t8 * _t22;
        double _t28 = _t0 * _t24 + _self21;
        double _t29 = _t1 * _t24 + _self01;
        double _t30 = _t2 * _t24 + _self11;
        double _t32 = _self22 * _t17 + (_self02 * _t18 + _self12 * _t19);
        return decomposeSkew_apiGet_mulAdd_se712b6cf_1(dest, destOffset, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t28, _t29, _t30, _t32, _self22 - _t32 * _t17, _self02 - _t32 * _t18, _self12 - _t32 * _t19, (_self20 * _t28 + (_self00 * _t29 + _self10 * _t30)) * _t22);
    }

    /** Piece 2 of {@code decomposeSkew_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer decomposeSkew_apiGet_mulAdd_se712b6cf_1(java.nio.DoubleBuffer dest, int destOffset, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t28, double _t29, double _t30, double _t32, double _t36, double _t37, double _t38, double _t41) {
        double _t45 = _t0 * _t41 + _t28;
        double _t46 = _t1 * _t41 + _t29;
        double _t47 = _t2 * _t41 + _t30;
        double _t54 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t47 * _t47));
        double _t58 = _t45 * _t54;
        double _t59 = _t46 * _t54;
        double _t60 = _t47 * _t54;
        double _t73 = _t36 * _t58 + (_t37 * _t59 + _t38 * _t60);
        double _t78 = _t36 - _t73 * _t58;
        double _t79 = _t37 - _t73 * _t59;
        double _t80 = _t38 - _t73 * _t60;
        double _t85 = 1.0 / java.lang.Math.sqrt(_t78 * _t78 + (_t79 * _t79 + _t80 * _t80));
        if (_self22 * (_t18 * _t60 - _t19 * _t59) + (_self02 * (_t19 * _t58 - _t17 * _t60) + _self12 * (_t17 * _t59 - _t18 * _t58)) < 0.0) {
            dest.put(destOffset + 1, _t85 * -_t32);
            dest.put(destOffset + 2, _t54 * -_t21);
        } else {
            dest.put(destOffset + 1, _t85 * _t32);
            dest.put(destOffset + 2, _t54 * _t21);
        }
        dest.put(destOffset, _t73 * _t85);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_unsafe(java.nio.DoubleBuffer dest, int destOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeIdentity_unsafe(_destBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_api(java.nio.DoubleBuffer dest, int destOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeIdentity(dest.array(), dest.arrayOffset() + destOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeIdentity_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeIdentity_apiGet(dest, destOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeIdentity_apiGet(java.nio.DoubleBuffer dest, int destOffset) {
        dest.put(destOffset, 1.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, 1.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.lerp(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset, t);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lerp_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L, t);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lerp_apiGet(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return dest;
    }

    public static java.nio.DoubleBuffer lerp_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.get(srcOffset + _i);
                dest.put(destOffset + _i, java.lang.Math.fma(t, other.get(otherOffset + _i) - _eself, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.get(srcOffset + _i);
                dest.put(destOffset + _i, t * (other.get(otherOffset + _i) - _eself) + _eself);
            }
            return dest;
        }
    }

    public static java.nio.DoubleBuffer mul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset * 8L;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && right.hasArray() && rightOffset >= 0 && rightOffset <= right.limit() - 9) {
            Double3x3Ops.mul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, right.array(), right.arrayOffset() + rightOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && right.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(right.duplicate().position(0)), rightOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mul_apiGet(dest, destOffset, src, srcOffset, right, rightOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer mul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_apiGet_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.get(rightOffset + _lo);
            double _eright1 = right.get(rightOffset + _lo + 1);
            double _eright2 = right.get(rightOffset + _lo + 2);
            dest.put(destOffset + _lo, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            dest.put(destOffset + _lo + 1, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            dest.put(destOffset + _lo + 2, java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21)));
        }
        return dest;
    }

    /** {@code mul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.get(rightOffset + _lo);
            double _eright1 = right.get(rightOffset + _lo + 1);
            double _eright2 = right.get(rightOffset + _lo + 2);
            dest.put(destOffset + _lo, _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            dest.put(destOffset + _lo + 1, _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            dest.put(destOffset + _lo + 2, _eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x2_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset * 8L;
        Double3x3OpsKernelsAddress.mulMat2x2_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x2_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && right.hasArray() && rightOffset >= 0 && rightOffset <= right.limit() - 4) {
            Double3x3Ops.mulMat2x2(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, right.array(), right.arrayOffset() + rightOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && right.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mulMat2x2_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(right.duplicate().position(0)), rightOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mulMat2x2_apiGet(dest, destOffset, src, srcOffset, right, rightOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x2_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_apiGet_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _right00 = right.get(rightOffset);
        double _right10 = right.get(rightOffset + 1);
        double _right01 = right.get(rightOffset + 2);
        double _right11 = right.get(rightOffset + 3);
        dest.put(destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.put(destOffset + 1, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        dest.put(destOffset + 2, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.put(destOffset + 3, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.put(destOffset + 4, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.put(destOffset + 5, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code mulMat2x2_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mulMat2x2_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _right00 = right.get(rightOffset);
        double _right10 = right.get(rightOffset + 1);
        double _right01 = right.get(rightOffset + 2);
        double _right11 = right.get(rightOffset + 3);
        dest.put(destOffset, _right00 * _self00 + _right10 * _self01);
        dest.put(destOffset + 1, _right00 * _self10 + _right10 * _self11);
        dest.put(destOffset + 2, _right00 * _self20 + _right10 * _self21);
        dest.put(destOffset + 3, _right01 * _self00 + _right11 * _self01);
        dest.put(destOffset + 4, _right01 * _self10 + _right11 * _self11);
        dest.put(destOffset + 5, _right01 * _self20 + _right11 * _self21);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset * 8L;
        Double3x3OpsKernelsAddress.mulMat2x3_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && right.hasArray() && rightOffset >= 0 && rightOffset <= right.limit() - 6) {
            Double3x3Ops.mulMat2x3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, right.array(), right.arrayOffset() + rightOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && right.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mulMat2x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(right.duplicate().position(0)), rightOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mulMat2x3_apiGet(dest, destOffset, src, srcOffset, right, rightOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer mulMat2x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_apiGet_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x3_apiGet_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@code mulMat2x3_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mulMat2x3_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _right00 = right.get(rightOffset);
        double _right10 = right.get(rightOffset + 1);
        double _right01 = right.get(rightOffset + 2);
        double _right11 = right.get(rightOffset + 3);
        double _right02 = right.get(rightOffset + 4);
        double _right12 = right.get(rightOffset + 5);
        dest.put(destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.put(destOffset + 1, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        dest.put(destOffset + 2, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.put(destOffset + 3, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.put(destOffset + 4, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.put(destOffset + 5, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        return mulMat2x3_apiGet_fma_s71417bf9_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer mulMat2x3_apiGet_fma_s71417bf9_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right02, double _right12) {
        dest.put(destOffset + 6, java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_right02, _self20, java.lang.Math.fma(_right12, _self21, _self22)));
        return dest;
    }

    /** {@code mulMat2x3_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mulMat2x3_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer right, int rightOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _right00 = right.get(rightOffset);
        double _right10 = right.get(rightOffset + 1);
        double _right01 = right.get(rightOffset + 2);
        double _right11 = right.get(rightOffset + 3);
        double _right02 = right.get(rightOffset + 4);
        double _right12 = right.get(rightOffset + 5);
        dest.put(destOffset, _right00 * _self00 + _right10 * _self01);
        dest.put(destOffset + 1, _right00 * _self10 + _right10 * _self11);
        dest.put(destOffset + 2, _right00 * _self20 + _right10 * _self21);
        dest.put(destOffset + 3, _right01 * _self00 + _right11 * _self01);
        dest.put(destOffset + 4, _right01 * _self10 + _right11 * _self11);
        dest.put(destOffset + 5, _right01 * _self20 + _right11 * _self21);
        dest.put(destOffset + 6, _right02 * _self00 + (_right12 * _self01 + _self02));
        return mulMat2x3_apiGet_mulAdd_sdab17fee_1(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer mulMat2x3_apiGet_mulAdd_sdab17fee_1(java.nio.DoubleBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _right02, double _right12) {
        dest.put(destOffset + 7, _right02 * _self10 + (_right12 * _self11 + _self12));
        dest.put(destOffset + 8, _right02 * _self20 + (_right12 * _self21 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.preMul(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preMul_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preMul_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preMul_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.put(destOffset + _lo + 1, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.put(destOffset + _lo + 2, java.lang.Math.fma(_other22, _eself2, java.lang.Math.fma(_other20, _eself0, _other21 * _eself1)));
        }
        return dest;
    }

    /** {@code preMul_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preMul_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other20 = other.get(otherOffset + 2);
        double _other01 = other.get(otherOffset + 3);
        double _other11 = other.get(otherOffset + 4);
        double _other21 = other.get(otherOffset + 5);
        double _other02 = other.get(otherOffset + 6);
        double _other12 = other.get(otherOffset + 7);
        double _other22 = other.get(otherOffset + 8);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.put(destOffset + _lo + 1, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.put(destOffset + _lo + 2, _other22 * _eself2 + (_other20 * _eself0 + _other21 * _eself1));
        }
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x2_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.preMulMat2x2_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x2_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 4) {
            Double3x3Ops.preMulMat2x2(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preMulMat2x2_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preMulMat2x2_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x2_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other01 = other.get(otherOffset + 2);
        double _other11 = other.get(otherOffset + 3);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            dest.put(destOffset + _lo + 1, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x2_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preMulMat2x2_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other01 = other.get(otherOffset + 2);
        double _other11 = other.get(otherOffset + 3);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, _other00 * _eself0 + _other01 * _eself1);
            dest.put(destOffset + _lo + 1, _other10 * _eself0 + _other11 * _eself1);
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.preMulMat2x3_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 6) {
            Double3x3Ops.preMulMat2x3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preMulMat2x3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preMulMat2x3_apiGet(dest, destOffset, src, srcOffset, other, otherOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preMulMat2x3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_apiGet_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other01 = other.get(otherOffset + 2);
        double _other11 = other.get(otherOffset + 3);
        double _other02 = other.get(otherOffset + 4);
        double _other12 = other.get(otherOffset + 5);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.put(destOffset + _lo + 1, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x3_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preMulMat2x3_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset) {
        double _other00 = other.get(otherOffset);
        double _other10 = other.get(otherOffset + 1);
        double _other01 = other.get(otherOffset + 2);
        double _other11 = other.get(otherOffset + 3);
        double _other02 = other.get(otherOffset + 4);
        double _other12 = other.get(otherOffset + 5);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(srcOffset + _lo);
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.put(destOffset + _lo + 1, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset * 8L;
        Double3x3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _otherBase, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && other.hasArray() && otherOffset >= 0 && otherOffset <= other.limit() - 9) {
            Double3x3Ops.addScaled(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, other.array(), other.arrayOffset() + otherOffset, weight);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && other.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.addScaled_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(other.duplicate().position(0)), otherOffset * 8L, weight);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.addScaled_apiGet(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return dest;
    }

    public static java.nio.DoubleBuffer addScaled_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer other, int otherOffset, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                dest.put(destOffset + _i, java.lang.Math.fma(weight, other.get(otherOffset + _i), src.get(srcOffset + _i)));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                dest.put(destOffset + _i, weight * other.get(otherOffset + _i) + src.get(srcOffset + _i));
            }
            return dest;
        }
    }

    public static java.nio.DoubleBuffer makeOuterProduct_unsafe(java.nio.DoubleBuffer dest, int destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, colX, colY, colZ, rowX, rowY, rowZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOuterProduct_api(java.nio.DoubleBuffer dest, int destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeOuterProduct(dest.array(), dest.arrayOffset() + destOffset, colX, colY, colZ, rowX, rowY, rowZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeOuterProduct_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, colX, colY, colZ, rowX, rowY, rowZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeOuterProduct_apiGet(dest, destOffset, colX, colY, colZ, rowX, rowY, rowZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOuterProduct_apiGet(java.nio.DoubleBuffer dest, int destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        dest.put(destOffset, colX * rowX);
        dest.put(destOffset + 1, colY * rowX);
        dest.put(destOffset + 2, colZ * rowX);
        dest.put(destOffset + 3, colX * rowY);
        dest.put(destOffset + 4, colY * rowY);
        dest.put(destOffset + 5, colZ * rowY);
        dest.put(destOffset + 6, colX * rowZ);
        dest.put(destOffset + 7, colY * rowZ);
        dest.put(destOffset + 8, colZ * rowZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOuterProduct_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer col, int colOffset, java.nio.DoubleBuffer row, int rowOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _colBase = UnsafeOpsHolder.U.getLong(col, UnsafeCopy.BB_ADDRESS_OFFSET) + colOffset * 8L;
        long _rowBase = UnsafeOpsHolder.U.getLong(row, UnsafeCopy.BB_ADDRESS_OFFSET) + rowOffset * 8L;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, _colBase, _rowBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOuterProduct_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer col, int colOffset, java.nio.DoubleBuffer row, int rowOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && col.hasArray() && colOffset >= 0 && colOffset <= col.limit() - 3 && row.hasArray() && rowOffset >= 0 && rowOffset <= row.limit() - 3) {
            Double3x3Ops.makeOuterProduct(dest.array(), dest.arrayOffset() + destOffset, col.array(), col.arrayOffset() + colOffset, row.array(), row.arrayOffset() + rowOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && col.order() == java.nio.ByteOrder.nativeOrder() && row.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeOuterProduct_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(col.duplicate().position(0)), colOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(row.duplicate().position(0)), rowOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeOuterProduct_apiGet(dest, destOffset, col, colOffset, row, rowOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOuterProduct_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer col, int colOffset, java.nio.DoubleBuffer row, int rowOffset) {
        double _colx = col.get(colOffset);
        double _coly = col.get(colOffset + 1);
        double _colz = col.get(colOffset + 2);
        double _rowx = row.get(rowOffset);
        double _rowy = row.get(rowOffset + 1);
        double _rowz = row.get(rowOffset + 2);
        dest.put(destOffset, _colx * _rowx);
        dest.put(destOffset + 1, _coly * _rowx);
        dest.put(destOffset + 2, _colz * _rowx);
        dest.put(destOffset + 3, _colx * _rowy);
        dest.put(destOffset + 4, _coly * _rowy);
        dest.put(destOffset + 5, _colz * _rowy);
        dest.put(destOffset + 6, _colx * _rowz);
        dest.put(destOffset + 7, _coly * _rowz);
        dest.put(destOffset + 8, _colz * _rowz);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_apiGet_fma_s87eca8c2_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s87eca8c2_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_apiGet_mulAdd_sf3e5fda3_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sf3e5fda3_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.put(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.put(destOffset + 1, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.put(destOffset + 2, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.put(destOffset + 3, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.put(destOffset + 4, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.put(destOffset + 5, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_fma_s5ed400d8_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_fma_s5ed400d8_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_fma_s5ed400d8_1(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.put(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s5ed400d8_2(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.put(destOffset + 3, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.put(destOffset + 6, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s6675d859_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_mulAdd_s6675d859_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_mulAdd_s6675d859_1(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.put(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.put(destOffset + 1, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.put(destOffset + 2, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s6675d859_2(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.put(destOffset + 3, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.put(destOffset + 4, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.put(destOffset + 5, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.put(destOffset + 6, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.put(destOffset + 7, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.put(destOffset + 8, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_apiGet_fma_s60585bec_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_apiGet_fma_s60585bec_1(_upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_apiGet_fma_s60585bec_1(double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        return _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s60585bec_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_apiGet_mulAdd_sb84b28f3_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_apiGet_mulAdd_sb84b28f3_1(_upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_apiGet_mulAdd_sb84b28f3_1(double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sb84b28f3_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.put(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.put(destOffset + 1, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.put(destOffset + 2, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.put(destOffset + 3, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.put(destOffset + 4, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.put(destOffset + 5, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_fma_s31fbd902_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_fma_s31fbd902_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_fma_s31fbd902_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.put(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s31fbd902_2(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.put(destOffset + 3, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.put(destOffset + 6, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s87b77191_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_mulAdd_s87b77191_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_mulAdd_s87b77191_1(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.put(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.put(destOffset + 1, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.put(destOffset + 2, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s87b77191_2(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.put(destOffset + 3, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.put(destOffset + 4, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.put(destOffset + 5, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.put(destOffset + 6, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.put(destOffset + 7, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.put(destOffset + 8, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_apiGet_fma_s596ca809_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_s596ca809_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_apiGet_mulAdd_sc1b17570_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_sc1b17570_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.put(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.put(destOffset + 1, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.put(destOffset + 2, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.put(destOffset + 3, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.put(destOffset + 4, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.put(destOffset + 5, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3OpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_fma_s71be8d0b_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_fma_s71be8d0b_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_fma_s71be8d0b_1(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.put(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s71be8d0b_2(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.put(destOffset + 3, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.put(destOffset + 6, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s44106ca_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_mulAdd_s44106ca_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_mulAdd_s44106ca_1(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.put(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.put(destOffset + 1, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.put(destOffset + 2, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s44106ca_2(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.put(destOffset + 3, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.put(destOffset + 4, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.put(destOffset + 5, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.put(destOffset + 6, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.put(destOffset + 7, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.put(destOffset + 8, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_lh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.lookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_lh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_apiGet_fma_sda01a79f_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_apiGet_fma_sda01a79f_1(epsilon, _upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_apiGet_fma_sda01a79f_1(double epsilon, double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        return _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_fma_sda01a79f_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_apiGet_mulAdd_scdac660_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_apiGet_mulAdd_scdac660_1(epsilon, _upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_apiGet_mulAdd_scdac660_1(double epsilon, double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_lh_apiGet_mulAdd_scdac660_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.put(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.put(destOffset + 1, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.put(destOffset + 2, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.put(destOffset + 3, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.put(destOffset + 4, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.put(destOffset + 5, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return Double3x3OpsKernelsTypedBuffer.lookAlong_rh_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer lookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer lookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.lookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.lookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.lookAlong_rh_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_fma_s386337c9_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_fma_s386337c9_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_fma_s386337c9_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.put(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.put(destOffset + 1, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.put(destOffset + 2, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_fma_s386337c9_2(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.put(destOffset + 3, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.put(destOffset + 6, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.put(destOffset + 7, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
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
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _t0 = -src.get(srcOffset + 6);
        double _t1 = -src.get(srcOffset + 7);
        double _t2 = -src.get(srcOffset + 8);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_apiGet_mulAdd_s552e3892_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_apiGet_mulAdd_s552e3892_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_apiGet_mulAdd_s552e3892_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.put(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.put(destOffset + 1, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.put(destOffset + 2, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer lookAlong_rh_apiGet_mulAdd_s552e3892_2(java.nio.DoubleBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.put(destOffset + 3, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.put(destOffset + 4, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.put(destOffset + 5, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.put(destOffset + 6, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.put(destOffset + 7, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.put(destOffset + 8, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeFromDualQuat_unsafe(_destBase, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_api(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW, double dqDX, double dqDY, double dqDZ, double dqDW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeFromDualQuat(dest.array(), dest.arrayOffset() + destOffset, dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeFromDualQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dqRX, dqRY, dqRZ, dqRW);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeFromDualQuat_apiGet(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeFromDualQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_apiGet_mulAdd(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        double _t0 = -dqRY;
        double _t2 = -dqRX;
        double _t3 = dqRY + dqRY;
        double _t4 = dqRZ + dqRZ;
        double _t5 = dqRX + dqRX;
        double _t6 = dqRW * _t4;
        double _t7 = dqRW * _t3;
        double _t8 = dqRW * _t5;
        double _t9 = java.lang.Math.fma(-dqRZ, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(dqRY, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(dqRZ, _t5, -_t7));
        dest.put(destOffset + 3, java.lang.Math.fma(dqRY, _t5, -_t6));
        dest.put(destOffset + 4, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(dqRZ, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(dqRZ, _t5, _t7));
        dest.put(destOffset + 7, java.lang.Math.fma(dqRZ, _t3, -_t8));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    public static java.nio.DoubleBuffer makeOrtho_unsafe(java.nio.DoubleBuffer dest, int destOffset, double left, double right, double bottom, double top) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeOrtho_unsafe(_destBase, left, right, bottom, top);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOrtho_api(java.nio.DoubleBuffer dest, int destOffset, double left, double right, double bottom, double top) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeOrtho(dest.array(), dest.arrayOffset() + destOffset, left, right, bottom, top);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeOrtho_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, left, right, bottom, top);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeOrtho_apiGet(dest, destOffset, left, right, bottom, top);
        return dest;
    }

    public static java.nio.DoubleBuffer makeOrtho_apiGet(java.nio.DoubleBuffer dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest.put(destOffset, _t0_inv + _t0_inv);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _t1_inv + _t1_inv);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, -(left + right) * _t0_inv);
        dest.put(destOffset + 7, -(bottom + top) * _t1_inv);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotation_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotation_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotation_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotation(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotation_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotation_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _t0);
        dest.put(destOffset + 1, _t1);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, -_t1);
        dest.put(destOffset + 4, _t0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_api(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationAxis(dest.array(), dest.arrayOffset() + destOffset, angle, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle, axisX, axisY, axisZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationAxis_apiGet(dest, destOffset, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_apiGet_mulAdd(dest, destOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t13 = java.lang.Math.fma(-axisY, _t0, axisY);
        dest.put(destOffset, java.lang.Math.fma(axisX, _t12, _t0));
        dest.put(destOffset + 1, java.lang.Math.fma(axisY, _t12, _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(axisZ, _t12, -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(axisY, _t12, -_t7));
        dest.put(destOffset + 4, java.lang.Math.fma(axisY, _t13, _t0));
        dest.put(destOffset + 5, java.lang.Math.fma(axisZ, _t13, _t9));
        dest.put(destOffset + 6, java.lang.Math.fma(axisZ, _t12, _t8));
        dest.put(destOffset + 7, java.lang.Math.fma(axisZ, _t13, -_t9));
        dest.put(destOffset + 8, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = axisX * (1 - _t0);
        double _t13 = axisY * (1 - _t0);
        dest.put(destOffset, axisX * _t12 + _t0);
        dest.put(destOffset + 1, axisY * _t12 + _t7);
        dest.put(destOffset + 2, axisZ * _t12 - _t8);
        dest.put(destOffset + 3, axisY * _t12 - _t7);
        dest.put(destOffset + 4, axisY * _t13 + _t0);
        dest.put(destOffset + 5, axisZ * _t13 + _t9);
        dest.put(destOffset + 6, axisZ * _t12 + _t8);
        dest.put(destOffset + 7, axisZ * _t13 - _t9);
        dest.put(destOffset + 8, axisZ * (axisZ * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            Double3x3Ops.makeRotationAxis(dest.array(), dest.arrayOffset() + destOffset, axis.array(), axis.arrayOffset() + axisOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationAxis_apiGet(dest, destOffset, axis, axisOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_apiGet_mulAdd(dest, destOffset, axis, axisOffset, angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t13 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        dest.put(destOffset, java.lang.Math.fma(_axisx, _t12, _t0));
        dest.put(destOffset + 1, java.lang.Math.fma(_axisy, _t12, _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_axisz, _t12, -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_axisy, _t12, -_t7));
        dest.put(destOffset + 4, java.lang.Math.fma(_axisy, _t13, _t0));
        dest.put(destOffset + 5, java.lang.Math.fma(_axisz, _t13, _t9));
        dest.put(destOffset + 6, java.lang.Math.fma(_axisz, _t12, _t8));
        dest.put(destOffset + 7, java.lang.Math.fma(_axisz, _t13, -_t9));
        dest.put(destOffset + 8, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = _axisx * (1 - _t0);
        double _t13 = _axisy * (1 - _t0);
        dest.put(destOffset, _axisx * _t12 + _t0);
        dest.put(destOffset + 1, _axisy * _t12 + _t7);
        dest.put(destOffset + 2, _axisz * _t12 - _t8);
        dest.put(destOffset + 3, _axisy * _t12 - _t7);
        dest.put(destOffset + 4, _axisy * _t13 + _t0);
        dest.put(destOffset + 5, _axisz * _t13 + _t9);
        dest.put(destOffset + 6, _axisz * _t12 + _t8);
        dest.put(destOffset + 7, _axisz * _t13 - _t9);
        dest.put(destOffset + 8, _axisz * (_axisz * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.put(destOffset + 5, _t12);
        return makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_se0bd8cb5_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t28 - _t13 * _t27);
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t28);
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t14 * _t27 - _t12 * _t26);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirZ * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(dirY, dirZ, upY, upZ) * _t11;
        double _t19 = detCold(dirX, dirY, upX, upY) * _t11;
        double _t20 = detCold(dirZ, dirX, upZ, upX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.put(destOffset + 5, -_t13);
        return makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s94bd45c7_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirZ * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(dirY, dirZ, upY, upZ) * _t11;
        double _t19 = detCold(dirX, dirY, upX, upY) * _t11;
        double _t20 = detCold(dirZ, dirX, upZ, upX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 5, -_t13);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s4186ac6e_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset);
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
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        return makeRotationLookAlong_lh_apiGet_fma_s617741c5_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s617741c5_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.put(destOffset + 8, _t13);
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
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t14 = _dirx * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t28 - _t13 * _t27);
        dest.put(destOffset + 2, _t14);
        return makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sd969b47e_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t28);
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t14 * _t27 - _t12 * _t26);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset);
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
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        return makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_s6dd5dd3f_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.put(destOffset + 5, -_t13);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.put(destOffset + 8, -_t12);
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
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirx * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 2, -_t14);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s375a14b0_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 5, -_t13);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.put(destOffset + 5, _t12);
        return makeRotationLookAlong_lh_apiGet_fma_s6d89e086_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s6d89e086_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t28 - _t13 * _t27);
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t28);
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t14 * _t27 - _t12 * _t26);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirZ * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(dirY, dirZ, upY, upZ) * _t11;
        double _t19 = detCold(dirX, dirY, upX, upY) * _t11;
        double _t20 = detCold(dirZ, dirX, upZ, upX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.put(destOffset + 5, -_t13);
        return makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sc8bb9414_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirZ * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(dirY, dirZ, upY, upZ) * _t11;
        double _t19 = detCold(dirX, dirY, upX, upY) * _t11;
        double _t20 = detCold(dirZ, dirX, upZ, upX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 5, -_t13);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_lh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_lh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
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
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        return makeRotationLookAlong_lh_apiGet_fma_s1a231b6_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_fma_s1a231b6_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 2, _t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.put(destOffset + 8, _t13);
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
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t14 = _dirx * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t28 - _t13 * _t27);
        dest.put(destOffset + 2, _t14);
        return makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_lh_apiGet_mulAdd_sc1d37205_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t28);
        dest.put(destOffset + 5, _t12);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t14 * _t27 - _t12 * _t26);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationLookAlong_rh_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3OpsKernelsArray.makeRotationLookAlong_rh(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh_apiGet(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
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
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        return makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_fma_sfd42d2fc_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 2, -_t14);
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.put(destOffset + 5, -_t13);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.put(destOffset + 8, -_t12);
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
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirx * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 2, -_t14);
        return makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationLookAlong_rh_apiGet_mulAdd_s3408f3d3_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, _t27);
        dest.put(destOffset + 4, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 5, -_t13);
        dest.put(destOffset + 6, _t28);
        dest.put(destOffset + 7, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 8, -_t12);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, qX, qY, qZ, qW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_api(java.nio.DoubleBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationQuat(dest.array(), dest.arrayOffset() + destOffset, qX, qY, qZ, qW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, qX, qY, qZ, qW);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationQuat_apiGet(dest, destOffset, qX, qY, qZ, qW);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_apiGet_mulAdd(dest, destOffset, qX, qY, qZ, qW);
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = java.lang.Math.fma(-qZ, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(qY, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(qZ, _t5, -_t7));
        dest.put(destOffset + 3, java.lang.Math.fma(qY, _t5, -_t6));
        dest.put(destOffset + 4, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(qZ, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(qZ, _t5, _t7));
        dest.put(destOffset + 7, java.lang.Math.fma(qZ, _t3, -_t8));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationQuat_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = 1.0 - qZ * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, qY * _t5 + _t6);
        dest.put(destOffset + 2, qZ * _t5 - _t7);
        dest.put(destOffset + 3, qY * _t5 - _t6);
        dest.put(destOffset + 4, _t2 * _t5 + _t9);
        dest.put(destOffset + 5, qZ * _t3 + _t8);
        dest.put(destOffset + 6, qZ * _t5 + _t7);
        dest.put(destOffset + 7, qZ * _t3 - _t8);
        dest.put(destOffset + 8, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer q, int qOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _qBase = UnsafeOpsHolder.U.getLong(q, UnsafeCopy.BB_ADDRESS_OFFSET) + qOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, _qBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer q, int qOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && q.hasArray() && qOffset >= 0 && qOffset <= q.limit() - 4) {
            Double3x3Ops.makeRotationQuat(dest.array(), dest.arrayOffset() + destOffset, q.array(), q.arrayOffset() + qOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && q.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationQuat_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(q.duplicate().position(0)), qOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationQuat_apiGet(dest, destOffset, q, qOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationQuat_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_apiGet_mulAdd(dest, destOffset, q, qOffset);
        double _qx = q.get(qOffset);
        double _qy = q.get(qOffset + 1);
        double _qz = q.get(qOffset + 2);
        double _qw = q.get(qOffset + 3);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = java.lang.Math.fma(-_qz, _t4, 1.0);
        dest.put(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.put(destOffset + 1, java.lang.Math.fma(_qy, _t5, _t6));
        dest.put(destOffset + 2, java.lang.Math.fma(_qz, _t5, -_t7));
        dest.put(destOffset + 3, java.lang.Math.fma(_qy, _t5, -_t6));
        dest.put(destOffset + 4, java.lang.Math.fma(_t2, _t5, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(_qz, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(_qz, _t5, _t7));
        dest.put(destOffset + 7, java.lang.Math.fma(_qz, _t3, -_t8));
        dest.put(destOffset + 8, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationQuat_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer q, int qOffset) {
        double _qx = q.get(qOffset);
        double _qy = q.get(qOffset + 1);
        double _qz = q.get(qOffset + 2);
        double _qw = q.get(qOffset + 3);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = 1.0 - _qz * _t4;
        dest.put(destOffset, _t0 * _t3 + _t9);
        dest.put(destOffset + 1, _qy * _t5 + _t6);
        dest.put(destOffset + 2, _qz * _t5 - _t7);
        dest.put(destOffset + 3, _qy * _t5 - _t6);
        dest.put(destOffset + 4, _t2 * _t5 + _t9);
        dest.put(destOffset + 5, _qz * _t3 + _t8);
        dest.put(destOffset + 6, _qz * _t5 + _t7);
        dest.put(destOffset + 7, _qz * _t3 - _t8);
        dest.put(destOffset + 8, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationTowards(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationTowards_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationTowards_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_apiGet_fma_s8f23610_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma_s8f23610_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.put(destOffset + 5, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        dest.put(destOffset + 3, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 5, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3Ops.makeRotationTowards(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationTowards_apiGet(dest, destOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationTowards_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        return makeRotationTowards_apiGet_fma_sac8a5bfa_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma_sac8a5bfa_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        return makeRotationTowards_apiGet_mulAdd_s1a23da8b_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd_s1a23da8b_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 5, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_api(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationTowards(dest.array(), dest.arrayOffset() + destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationTowards_apiGet(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_apiGet_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationTowards_apiGet_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_apiGet_fma_sad0a7333_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma_sad0a7333_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.put(destOffset + 5, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirY * _t11;
        double _t13 = dirZ * _t11;
        double _t14 = dirX * _t11;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        dest.put(destOffset + 3, _t12 * _t27 - _t13 * _t28);
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 5, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3Ops.makeRotationTowards(dest.array(), dest.arrayOffset() + destOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeRotationTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationTowards_apiGet(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_apiGet_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationTowards_apiGet_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        return makeRotationTowards_apiGet_fma_s89cca991_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_fma_s89cca991_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 3, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.put(destOffset + 4, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.put(destOffset + 5, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.put(destOffset, _t26);
        dest.put(destOffset + 1, _t28);
        dest.put(destOffset + 2, _t27);
        dest.put(destOffset + 3, _t12 * _t27 - _t13 * _t28);
        return makeRotationTowards_apiGet_mulAdd_s59cce588_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer makeRotationTowards_apiGet_mulAdd_s59cce588_1(java.nio.DoubleBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.put(destOffset + 4, _t13 * _t26 - _t14 * _t27);
        dest.put(destOffset + 5, _t14 * _t28 - _t12 * _t26);
        dest.put(destOffset + 6, _t14);
        dest.put(destOffset + 7, _t12);
        dest.put(destOffset + 8, _t13);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationX_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationX(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationX_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, 1.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _t0);
        dest.put(destOffset + 5, _t1);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, -_t1);
        dest.put(destOffset + 8, _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationXYZ_unsafe(_destBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_api(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationXYZ(dest.array(), dest.arrayOffset() + destOffset, angleX, angleY, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleX, angleY, angleZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationXYZ_apiGet(dest, destOffset, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_apiGet_mulAdd(dest, destOffset, angleX, angleY, angleZ);
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t4 * _t1;
        double _t7 = _t2 * _t5;
        double _t8 = _t4 * _t2;
        double _t9 = _t5 * _t1;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, java.lang.Math.fma(_t6, _t3, _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t9, -_t3, _t8));
        dest.put(destOffset + 3, _t2 * -_t0);
        dest.put(destOffset + 4, java.lang.Math.fma(_t8, -_t3, _t9));
        dest.put(destOffset + 5, java.lang.Math.fma(_t7, _t3, _t6));
        dest.put(destOffset + 6, _t3);
        dest.put(destOffset + 7, _t4 * -_t0);
        dest.put(destOffset + 8, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t4 * _t1;
        double _t7 = _t2 * _t5;
        double _t8 = _t4 * _t2;
        double _t9 = _t5 * _t1;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t6 * _t3 + _t7);
        dest.put(destOffset + 2, _t8 - _t9 * _t3);
        dest.put(destOffset + 3, _t2 * -_t0);
        dest.put(destOffset + 4, _t9 - _t8 * _t3);
        dest.put(destOffset + 5, _t7 * _t3 + _t6);
        dest.put(destOffset + 6, _t3);
        dest.put(destOffset + 7, _t4 * -_t0);
        dest.put(destOffset + 8, _t5 * _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationXZY_unsafe(_destBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_api(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationXZY(dest.array(), dest.arrayOffset() + destOffset, angleX, angleZ, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleX, angleZ, angleY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationXZY_apiGet(dest, destOffset, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_apiGet_mulAdd(dest, destOffset, angleX, angleZ, angleY);
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _t6 = _t4 * _t0;
        double _t7 = _t5 * _t3;
        double _t8 = _t3 * _t4;
        double _t9 = _t5 * _t0;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, java.lang.Math.fma(_t6, _t2, _t7));
        dest.put(destOffset + 2, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.put(destOffset + 3, -_t2);
        dest.put(destOffset + 4, _t4 * _t1);
        dest.put(destOffset + 5, _t5 * _t1);
        dest.put(destOffset + 6, _t3 * _t1);
        dest.put(destOffset + 7, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.put(destOffset + 8, java.lang.Math.fma(_t7, _t2, _t6));
        return dest;
    }

    /** {@code makeRotationXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _t6 = _t4 * _t0;
        double _t7 = _t5 * _t3;
        double _t8 = _t3 * _t4;
        double _t9 = _t5 * _t0;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t6 * _t2 + _t7);
        dest.put(destOffset + 2, _t9 * _t2 - _t8);
        dest.put(destOffset + 3, -_t2);
        dest.put(destOffset + 4, _t4 * _t1);
        dest.put(destOffset + 5, _t5 * _t1);
        dest.put(destOffset + 6, _t3 * _t1);
        dest.put(destOffset + 7, _t8 * _t2 - _t9);
        dest.put(destOffset + 8, _t7 * _t2 + _t6);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationY_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_api(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationY(dest.array(), dest.arrayOffset() + destOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationY_apiGet(dest, destOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _t0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, -_t1);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, 1.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, _t1);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationYXZ_unsafe(_destBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_api(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationYXZ(dest.array(), dest.arrayOffset() + destOffset, angleY, angleX, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleY, angleX, angleZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationYXZ_apiGet(dest, destOffset, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_apiGet_mulAdd(dest, destOffset, angleY, angleX, angleZ);
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.sinWithCos(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t0 * _t4;
        double _t9 = _t1 * _t3;
        dest.put(destOffset, java.lang.Math.fma(_t6, _t2, _t7));
        dest.put(destOffset + 1, _t1 * _t5);
        dest.put(destOffset + 2, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.put(destOffset + 3, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.put(destOffset + 4, _t5 * _t4);
        dest.put(destOffset + 5, java.lang.Math.fma(_t7, _t2, _t6));
        dest.put(destOffset + 6, _t0 * _t5);
        dest.put(destOffset + 7, -_t2);
        dest.put(destOffset + 8, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.sinWithCos(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t0 * _t4;
        double _t9 = _t1 * _t3;
        dest.put(destOffset, _t6 * _t2 + _t7);
        dest.put(destOffset + 1, _t1 * _t5);
        dest.put(destOffset + 2, _t9 * _t2 - _t8);
        dest.put(destOffset + 3, _t8 * _t2 - _t9);
        dest.put(destOffset + 4, _t5 * _t4);
        dest.put(destOffset + 5, _t7 * _t2 + _t6);
        dest.put(destOffset + 6, _t0 * _t5);
        dest.put(destOffset + 7, -_t2);
        dest.put(destOffset + 8, _t5 * _t3);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationYZX_unsafe(_destBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_api(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationYZX(dest.array(), dest.arrayOffset() + destOffset, angleY, angleZ, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleY, angleZ, angleX);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationYZX_apiGet(dest, destOffset, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_apiGet_mulAdd(dest, destOffset, angleY, angleZ, angleX);
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleX);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.sinWithCos(angleY);
        double _t6 = _t2 * _t0;
        double _t7 = _t4 * _t5;
        double _t8 = _t4 * _t0;
        double _t9 = _t5 * _t2;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t3);
        dest.put(destOffset + 2, _t5 * -_t1);
        dest.put(destOffset + 3, java.lang.Math.fma(_t6, -_t3, _t7));
        dest.put(destOffset + 4, _t2 * _t1);
        dest.put(destOffset + 5, java.lang.Math.fma(_t9, _t3, _t8));
        dest.put(destOffset + 6, java.lang.Math.fma(_t8, _t3, _t9));
        dest.put(destOffset + 7, _t4 * -_t1);
        dest.put(destOffset + 8, java.lang.Math.fma(_t7, -_t3, _t6));
        return dest;
    }

    /** {@code makeRotationYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleX);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.sinWithCos(angleY);
        double _t6 = _t2 * _t0;
        double _t7 = _t4 * _t5;
        double _t8 = _t4 * _t0;
        double _t9 = _t5 * _t2;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t3);
        dest.put(destOffset + 2, _t5 * -_t1);
        dest.put(destOffset + 3, _t7 - _t6 * _t3);
        dest.put(destOffset + 4, _t2 * _t1);
        dest.put(destOffset + 5, _t9 * _t3 + _t8);
        dest.put(destOffset + 6, _t8 * _t3 + _t9);
        dest.put(destOffset + 7, _t4 * -_t1);
        dest.put(destOffset + 8, _t6 - _t7 * _t3);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationZXY_unsafe(_destBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_api(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationZXY(dest.array(), dest.arrayOffset() + destOffset, angleZ, angleX, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleZ, angleX, angleY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationZXY_apiGet(dest, destOffset, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_apiGet_mulAdd(dest, destOffset, angleZ, angleX, angleY);
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.sinWithCos(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t3;
        double _t9 = _t0 * _t4;
        dest.put(destOffset, java.lang.Math.fma(_t6, -_t2, _t7));
        dest.put(destOffset + 1, java.lang.Math.fma(_t9, _t2, _t8));
        dest.put(destOffset + 2, _t0 * -_t5);
        dest.put(destOffset + 3, _t1 * -_t5);
        dest.put(destOffset + 4, _t5 * _t4);
        dest.put(destOffset + 5, _t2);
        dest.put(destOffset + 6, java.lang.Math.fma(_t8, _t2, _t9));
        dest.put(destOffset + 7, java.lang.Math.fma(_t7, -_t2, _t6));
        dest.put(destOffset + 8, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.sinWithCos(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t3;
        double _t9 = _t0 * _t4;
        dest.put(destOffset, _t7 - _t6 * _t2);
        dest.put(destOffset + 1, _t9 * _t2 + _t8);
        dest.put(destOffset + 2, _t0 * -_t5);
        dest.put(destOffset + 3, _t1 * -_t5);
        dest.put(destOffset + 4, _t5 * _t4);
        dest.put(destOffset + 5, _t2);
        dest.put(destOffset + 6, _t8 * _t2 + _t9);
        dest.put(destOffset + 7, _t6 - _t7 * _t2);
        dest.put(destOffset + 8, _t5 * _t3);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeRotationZYX_unsafe(_destBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_api(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeRotationZYX(dest.array(), dest.arrayOffset() + destOffset, angleZ, angleY, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeRotationZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, angleZ, angleY, angleX);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeRotationZYX_apiGet(dest, destOffset, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer makeRotationZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_apiGet_mulAdd(dest, destOffset, angleZ, angleY, angleX);
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t2 * _t1;
        double _t7 = _t4 * _t5;
        double _t8 = _t5 * _t1;
        double _t9 = _t2 * _t4;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t4 * _t0);
        dest.put(destOffset + 2, -_t3);
        dest.put(destOffset + 3, java.lang.Math.fma(_t6, _t3, -_t7));
        dest.put(destOffset + 4, java.lang.Math.fma(_t9, _t3, _t8));
        dest.put(destOffset + 5, _t2 * _t0);
        dest.put(destOffset + 6, java.lang.Math.fma(_t8, _t3, _t9));
        dest.put(destOffset + 7, java.lang.Math.fma(_t7, _t3, -_t6));
        dest.put(destOffset + 8, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer makeRotationZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _t6 = _t2 * _t1;
        double _t7 = _t4 * _t5;
        double _t8 = _t5 * _t1;
        double _t9 = _t2 * _t4;
        dest.put(destOffset, _t0 * _t1);
        dest.put(destOffset + 1, _t4 * _t0);
        dest.put(destOffset + 2, -_t3);
        dest.put(destOffset + 3, _t6 * _t3 - _t7);
        dest.put(destOffset + 4, _t9 * _t3 + _t8);
        dest.put(destOffset + 5, _t2 * _t0);
        dest.put(destOffset + 6, _t8 * _t3 + _t9);
        dest.put(destOffset + 7, _t7 * _t3 - _t6);
        dest.put(destOffset + 8, _t5 * _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_unsafe(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_api(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeScaling(dest.array(), dest.arrayOffset() + destOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeScaling_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeScaling_apiGet(dest, destOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_apiGet(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        dest.put(destOffset, vX);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, vY);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.makeScaling(dest.array(), dest.arrayOffset() + destOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeScaling_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeScaling_apiGet(dest, destOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vy = v.get(vOffset + 1);
        dest.put(destOffset, v.get(vOffset));
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, _vy);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_unsafe(java.nio.DoubleBuffer dest, int destOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, s);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_api(java.nio.DoubleBuffer dest, int destOffset, double s) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeScaling(dest.array(), dest.arrayOffset() + destOffset, s);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeScaling_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, s);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeScaling_apiGet(dest, destOffset, s);
        return dest;
    }

    public static java.nio.DoubleBuffer makeScaling_apiGet(java.nio.DoubleBuffer dest, int destOffset, double s) {
        dest.put(destOffset, s);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, s);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, 0.0);
        dest.put(destOffset + 7, 0.0);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_unsafe(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_api(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            Double3x3Ops.makeTranslation(dest.array(), dest.arrayOffset() + destOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly()) {
            Double3x3OpsKernelsSegment.makeTranslation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeTranslation_apiGet(dest, destOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_apiGet(java.nio.DoubleBuffer dest, int destOffset, double vX, double vY) {
        dest.put(destOffset, 1.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, 1.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, vX);
        dest.put(destOffset + 7, vY);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.makeTranslation(dest.array(), dest.arrayOffset() + destOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.makeTranslation_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.makeTranslation_apiGet(dest, destOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer makeTranslation_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        dest.put(destOffset, 1.0);
        dest.put(destOffset + 1, 0.0);
        dest.put(destOffset + 2, 0.0);
        dest.put(destOffset + 3, 0.0);
        dest.put(destOffset + 4, 1.0);
        dest.put(destOffset + 5, 0.0);
        dest.put(destOffset + 6, _vx);
        dest.put(destOffset + 7, _vy);
        dest.put(destOffset + 8, 1.0);
        return dest;
    }

    public static java.nio.DoubleBuffer ortho_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.ortho_unsafe(_destBase, _srcBase, left, right, bottom, top);
        return dest;
    }

    public static java.nio.DoubleBuffer ortho_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.ortho(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, left, right, bottom, top);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.ortho_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, left, right, bottom, top);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.ortho_apiGet(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return dest;
    }

    public static java.nio.DoubleBuffer ortho_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho_apiGet_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho_apiGet_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer ortho_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest.put(destOffset, _sp0 * _self00);
        dest.put(destOffset + 1, _sp0 * _self10);
        dest.put(destOffset + 2, _sp0 * _self20);
        dest.put(destOffset + 3, _sp1 * _self01);
        dest.put(destOffset + 4, _sp1 * _self11);
        dest.put(destOffset + 5, _sp1 * _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self22)));
        return dest;
    }

    /** {@code ortho_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer ortho_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest.put(destOffset, _sp0 * _self00);
        dest.put(destOffset + 1, _sp0 * _self10);
        dest.put(destOffset + 2, _sp0 * _self20);
        dest.put(destOffset + 3, _sp1 * _self01);
        dest.put(destOffset + 4, _sp1 * _self11);
        dest.put(destOffset + 5, _sp1 * _self21);
        dest.put(destOffset + 6, _self02 - _self00 * _sp2 - _self01 * _sp3);
        dest.put(destOffset + 7, _self12 - _self10 * _sp2 - _self11 * _sp3);
        dest.put(destOffset + 8, _self22 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preRotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preRotate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotate_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preRotate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _self00 * _t0 - _self10 * _t1);
        dest.put(destOffset + 1, _self00 * _t1 + _self10 * _t0);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01 * _t0 - _self11 * _t1);
        dest.put(destOffset + 4, _self01 * _t1 + _self11 * _t0);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _self02 * _t0 - _self12 * _t1);
        dest.put(destOffset + 7, _self02 * _t1 + _self12 * _t0);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preRotateAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateAround_apiGet(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_apiGet_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return preRotateAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code preRotateAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        double _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        dest.put(destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        dest.put(destOffset + 1, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        dest.put(destOffset + 4, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        dest.put(destOffset + 5, _self21);
        return preRotateAround_apiGet_fma_s77de5d03_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_fma_s77de5d03_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 6, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.put(destOffset + 7, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preRotateAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        dest.put(destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        dest.put(destOffset + 1, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.put(destOffset + 4, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        dest.put(destOffset + 5, _self21);
        return preRotateAround_apiGet_mulAdd_scdee4350_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_mulAdd_scdee4350_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 6, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.put(destOffset + 7, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.preRotateAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, pivot.array(), pivot.arrayOffset() + pivotOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateAround_apiGet(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_apiGet_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return preRotateAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code preRotateAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1);
        double _t11 = java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1));
        dest.put(destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        dest.put(destOffset + 1, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        return preRotateAround_apiGet_fma_s872f20ab_1(dest, destOffset, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_fma_s872f20ab_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 4, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.put(destOffset + 7, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preRotateAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = _pivotx * _t9 + _pivoty * _t1;
        double _t11 = _pivoty * _t9 - _pivotx * _t1;
        dest.put(destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        dest.put(destOffset + 1, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.put(destOffset + 4, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        dest.put(destOffset + 5, _self21);
        return preRotateAround_apiGet_mulAdd_s49d0eba0_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAround_apiGet_mulAdd_s49d0eba0_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 6, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.put(destOffset + 7, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preRotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle, axisX, axisY, axisZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateAxis_apiGet(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_apiGet_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return preRotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code preRotateAxis_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        double _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        double _t20 = java.lang.Math.fma(axisZ, _t14, _t8);
        double _t23 = java.lang.Math.fma(axisY, _t14, -_t9);
        dest.put(destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        return preRotateAxis_apiGet_fma_s1e8eb4e1_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), _t23, java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisZ, _t14, -_t8));
    }

    /** Piece 2 of {@code preRotateAxis_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_fma_s1e8eb4e1_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 1, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t18 = axisY * _t15 + _t0;
        double _t20 = axisZ * _t14 + _t8;
        double _t21 = axisY * _t14 + _t9;
        double _t23 = axisY * _t14 - _t9;
        double _t24 = axisZ * _t15 - _t10;
        dest.put(destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        dest.put(destOffset + 1, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        return preRotateAxis_apiGet_mulAdd_s48908e4e_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, _t18, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, _t21, axisZ * _t15 + _t10, _t23, _t24, axisZ * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_mulAdd_s48908e4e_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 2, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.put(destOffset + 3, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.put(destOffset + 4, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.put(destOffset + 5, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.put(destOffset + 6, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        dest.put(destOffset + 7, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.put(destOffset + 8, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            Double3x3Ops.preRotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateAxis_apiGet(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_apiGet_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return preRotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code preRotateAxis_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_apiGet_fma_sc076cbc1_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10), java.lang.Math.fma(_axisz, _t14, -_t8));
    }

    /** Piece 2 of {@code preRotateAxis_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_fma_sc076cbc1_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        double _t17 = _axisx * _t14 + _t0;
        double _t20 = _axisz * _t14 + _t8;
        double _t23 = _axisy * _t14 - _t9;
        dest.put(destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        return preRotateAxis_apiGet_mulAdd_se36db41e_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _t20, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _t23, _axisz * _t15 - _t10, _axisz * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer preRotateAxis_apiGet_mulAdd_se36db41e_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 1, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        dest.put(destOffset + 2, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.put(destOffset + 3, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.put(destOffset + 4, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.put(destOffset + 5, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.put(destOffset + 6, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        dest.put(destOffset + 7, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.put(destOffset + 8, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preRotateX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateX_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t0, -(_self20 * _t1)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self10, _t1, _self20 * _t0));
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, java.lang.Math.fma(_self11, _t0, -(_self21 * _t1)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self11, _t1, _self21 * _t0));
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t0, -(_self22 * _t1)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self12, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code preRotateX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10 * _t0 - _self20 * _t1);
        dest.put(destOffset + 2, _self10 * _t1 + _self20 * _t0);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11 * _t0 - _self21 * _t1);
        dest.put(destOffset + 5, _self11 * _t1 + _self21 * _t0);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12 * _t0 - _self22 * _t1);
        dest.put(destOffset + 8, _self12 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preRotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preRotateY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preRotateY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preRotateY_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer preRotateY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, _self20 * _t1));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t0, -(_self00 * _t1)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, _self21 * _t1));
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t0, -(_self01 * _t1)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t0, _self22 * _t1));
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t0, -(_self02 * _t1)));
        return dest;
    }

    /** {@code preRotateY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preRotateY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _self00 * _t0 + _self20 * _t1);
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20 * _t0 - _self00 * _t1);
        dest.put(destOffset + 3, _self01 * _t0 + _self21 * _t1);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21 * _t0 - _self01 * _t1);
        dest.put(destOffset + 6, _self02 * _t0 + _self22 * _t1);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22 * _t0 - _self02 * _t1);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preScale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScale_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, src.get(srcOffset + _lo) * vX);
            dest.put(destOffset + _lo + 1, _eself1 * vY);
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.preScale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScale_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, src.get(srcOffset + _lo) * _vx);
            dest.put(destOffset + _lo + 1, _eself1 * _vy);
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preScale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, s);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScale_apiGet(dest, destOffset, src, srcOffset, s);
        return dest;
    }

    public static java.nio.DoubleBuffer preScale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(srcOffset + _lo + 1);
            double _eself2 = src.get(srcOffset + _lo + 2);
            dest.put(destOffset + _lo, s * src.get(srcOffset + _lo));
            dest.put(destOffset + _lo + 1, s * _eself1);
            dest.put(destOffset + _lo + 2, _eself2);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preScaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, s, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScaleAround_apiGet(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.put(destOffset, java.lang.Math.fma(s, src.get(srcOffset), _self20 * _t1));
        dest.put(destOffset + 1, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(s, _self01, _self21 * _t1));
        dest.put(destOffset + 4, java.lang.Math.fma(s, _self11, _self21 * _t2));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.put(destOffset + 7, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preScaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preScaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.put(destOffset, s * src.get(srcOffset) + _self20 * _t1);
        dest.put(destOffset + 1, s * _self10 + _self20 * _t2);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, s * _self01 + _self21 * _t1);
        dest.put(destOffset + 4, s * _self11 + _self21 * _t2);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, s * _self02 + _self22 * _t1);
        dest.put(destOffset + 7, s * _self12 + _self22 * _t2);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.preScaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, pivot.array(), pivot.arrayOffset() + pivotOffset, s);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L, s);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScaleAround_apiGet(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(pivotOffset) * _t0;
        double _t2 = pivot.get(pivotOffset + 1) * _t0;
        dest.put(destOffset, java.lang.Math.fma(s, src.get(srcOffset), _self20 * _t1));
        dest.put(destOffset + 1, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(s, _self01, _self21 * _t1));
        dest.put(destOffset + 4, java.lang.Math.fma(s, _self11, _self21 * _t2));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.put(destOffset + 7, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preScaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preScaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(pivotOffset) * _t0;
        double _t2 = pivot.get(pivotOffset + 1) * _t0;
        dest.put(destOffset, s * src.get(srcOffset) + _self20 * _t1);
        dest.put(destOffset + 1, s * _self10 + _self20 * _t2);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, s * _self01 + _self21 * _t1);
        dest.put(destOffset + 4, s * _self11 + _self21 * _t2);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, s * _self02 + _self22 * _t1);
        dest.put(destOffset + 7, s * _self12 + _self22 * _t2);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preScaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, sX, sY, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, sX, sY, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScaleAround_apiGet(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest.put(destOffset, java.lang.Math.fma(sX, src.get(srcOffset), _self20 * _t2));
        dest.put(destOffset + 1, java.lang.Math.fma(sY, _self10, _self20 * _t3));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(sX, _self01, _self21 * _t2));
        dest.put(destOffset + 4, java.lang.Math.fma(sY, _self11, _self21 * _t3));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(sX, _self02, _self22 * _t2));
        dest.put(destOffset + 7, java.lang.Math.fma(sY, _self12, _self22 * _t3));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preScaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preScaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        dest.put(destOffset, sX * src.get(srcOffset) + _self20 * _t2);
        dest.put(destOffset + 1, sY * _self10 + _self20 * _t3);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, sX * _self01 + _self21 * _t2);
        dest.put(destOffset + 4, sY * _self11 + _self21 * _t3);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, sX * _self02 + _self22 * _t2);
        dest.put(destOffset + 7, sY * _self12 + _self22 * _t3);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _sBase = UnsafeOpsHolder.U.getLong(s, UnsafeCopy.BB_ADDRESS_OFFSET) + sOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && s.hasArray() && sOffset >= 0 && sOffset <= s.limit() - 2 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.preScaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s.array(), s.arrayOffset() + sOffset, pivot.array(), pivot.arrayOffset() + pivotOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preScaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(s.duplicate().position(0)), sOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preScaleAround_apiGet(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preScaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_apiGet_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code preScaleAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preScaleAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        double _sx = s.get(sOffset);
        double _sy = s.get(sOffset + 1);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest.put(destOffset, java.lang.Math.fma(_sx, src.get(srcOffset), _self20 * _t2));
        dest.put(destOffset + 1, java.lang.Math.fma(_sy, _self10, _self20 * _t3));
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(_sx, _self01, _self21 * _t2));
        dest.put(destOffset + 4, java.lang.Math.fma(_sy, _self11, _self21 * _t3));
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_sx, _self02, _self22 * _t2));
        dest.put(destOffset + 7, java.lang.Math.fma(_sy, _self12, _self22 * _t3));
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code preScaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer preScaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        double _sx = s.get(sOffset);
        double _sy = s.get(sOffset + 1);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = pivot.get(pivotOffset) * (1 - _sx);
        double _t3 = pivot.get(pivotOffset + 1) * (1 - _sy);
        dest.put(destOffset, _sx * src.get(srcOffset) + _self20 * _t2);
        dest.put(destOffset + 1, _sy * _self10 + _self20 * _t3);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _sx * _self01 + _self21 * _t2);
        dest.put(destOffset + 4, _sy * _self11 + _self21 * _t3);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _sx * _self02 + _self22 * _t2);
        dest.put(destOffset + 7, _sy * _self12 + _self22 * _t3);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer preTranslate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer preTranslate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.preTranslate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preTranslate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preTranslate_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer preTranslate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself1 = src.get(srcOffset + _lo + 1);
                double _eself2 = src.get(srcOffset + _lo + 2);
                dest.put(destOffset + _lo, java.lang.Math.fma(_eself2, vX, src.get(srcOffset + _lo)));
                dest.put(destOffset + _lo + 1, java.lang.Math.fma(_eself2, vY, _eself1));
                dest.put(destOffset + _lo + 2, _eself2);
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself1 = src.get(srcOffset + _lo + 1);
                double _eself2 = src.get(srcOffset + _lo + 2);
                dest.put(destOffset + _lo, _eself2 * vX + src.get(srcOffset + _lo));
                dest.put(destOffset + _lo + 1, _eself2 * vY + _eself1);
                dest.put(destOffset + _lo + 2, _eself2);
            }
            return dest;
        }
    }

    public static java.nio.DoubleBuffer preTranslate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer preTranslate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.preTranslate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.preTranslate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.preTranslate_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer preTranslate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself1 = src.get(srcOffset + _lo + 1);
                double _eself2 = src.get(srcOffset + _lo + 2);
                dest.put(destOffset + _lo, java.lang.Math.fma(_eself2, _vx, src.get(srcOffset + _lo)));
                dest.put(destOffset + _lo + 1, java.lang.Math.fma(_eself2, _vy, _eself1));
                dest.put(destOffset + _lo + 2, _eself2);
            }
            return dest;
        } else {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself1 = src.get(srcOffset + _lo + 1);
                double _eself2 = src.get(srcOffset + _lo + 2);
                dest.put(destOffset + _lo, _eself2 * _vx + src.get(srcOffset + _lo));
                dest.put(destOffset + _lo + 1, _eself2 * _vy + _eself1);
                dest.put(destOffset + _lo + 2, _eself2);
            }
            return dest;
        }
    }

    public static java.nio.DoubleBuffer rotate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotate_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    /** {@code rotate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.put(destOffset + 1, _self10 * _t0 + _self11 * _t1);
        dest.put(destOffset + 2, _self20 * _t0 + _self21 * _t1);
        dest.put(destOffset + 3, _self01 * _t0 - _self00 * _t1);
        dest.put(destOffset + 4, _self11 * _t0 - _self10 * _t1);
        dest.put(destOffset + 5, _self21 * _t0 - _self20 * _t1);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateAround_apiGet(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_apiGet_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return rotateAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code rotateAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        return rotateAround_apiGet_fma_s7a76eaf0_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(pivotX, _t9, pivotY * _t1), java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1)));
    }

    /** Piece 2 of {@code rotateAround_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_fma_s7a76eaf0_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        dest.put(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.put(destOffset + 1, _self10 * _t0 + _self11 * _t1);
        dest.put(destOffset + 2, _self20 * _t0 + _self21 * _t1);
        dest.put(destOffset + 3, _self01 * _t0 - _self00 * _t1);
        dest.put(destOffset + 4, _self11 * _t0 - _self10 * _t1);
        dest.put(destOffset + 5, _self21 * _t0 - _self20 * _t1);
        dest.put(destOffset + 6, _self00 * _t10 + (_self01 * _t11 + _self02));
        return rotateAround_apiGet_mulAdd_sa1c2dcf1_1(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code rotateAround_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_mulAdd_sa1c2dcf1_1(java.nio.DoubleBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 7, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.put(destOffset + 8, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.rotateAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, pivot.array(), pivot.arrayOffset() + pivotOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateAround_apiGet(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_apiGet_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return rotateAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code rotateAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        return rotateAround_apiGet_fma_sa5576080_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1), java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code rotateAround_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_fma_sa5576080_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.put(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.put(destOffset + 1, _self10 * _t0 + _self11 * _t1);
        dest.put(destOffset + 2, _self20 * _t0 + _self21 * _t1);
        dest.put(destOffset + 3, _self01 * _t0 - _self00 * _t1);
        dest.put(destOffset + 4, _self11 * _t0 - _self10 * _t1);
        dest.put(destOffset + 5, _self21 * _t0 - _self20 * _t1);
        return rotateAround_apiGet_mulAdd_sf8b07a2d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _pivotx * _t9 + _pivoty * _t1, _pivoty * _t9 - _pivotx * _t1);
    }

    /** Piece 2 of {@code rotateAround_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAround_apiGet_mulAdd_sf8b07a2d_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.put(destOffset + 6, _self00 * _t10 + (_self01 * _t11 + _self02));
        dest.put(destOffset + 7, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.put(destOffset + 8, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle, axisX, axisY, axisZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle, axisX, axisY, axisZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateAxis_apiGet(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_apiGet_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return rotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code rotateAxis_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        double _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        double _t20 = java.lang.Math.fma(axisY, _t14, _t9);
        double _t23 = java.lang.Math.fma(axisZ, _t14, -_t8);
        dest.put(destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        return rotateAxis_apiGet_fma_s1e874386_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8), _t23, java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10));
    }

    /** Piece 2 of {@code rotateAxis_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_fma_s1e874386_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t20 = axisY * _t14 + _t9;
        double _t23 = axisZ * _t14 - _t8;
        dest.put(destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        dest.put(destOffset + 1, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        return rotateAxis_apiGet_mulAdd_sa294ce8f_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisZ * _t15 + _t10, axisZ * _t14 + _t8, _t23, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd_sa294ce8f_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 2, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.put(destOffset + 3, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.put(destOffset + 4, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.put(destOffset + 5, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.put(destOffset + 6, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        dest.put(destOffset + 7, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.put(destOffset + 8, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset * 8L;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && axis.hasArray() && axisOffset >= 0 && axisOffset <= axis.limit() - 3) {
            Double3x3Ops.rotateAxis(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, axis.array(), axis.arrayOffset() + axisOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateAxis_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(axis.duplicate().position(0)), axisOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateAxis_apiGet(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateAxis_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_apiGet_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return rotateAxis_apiGet_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code rotateAxis_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_apiGet_fma_s2c9306a6_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisz, _t14, -_t8), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10));
    }

    /** Piece 2 of {@code rotateAxis_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_fma_s2c9306a6_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.get(axisOffset);
        double _axisy = axis.get(axisOffset + 1);
        double _axisz = axis.get(axisOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        double _t17 = _axisx * _t14 + _t0;
        double _t20 = _axisy * _t14 + _t9;
        double _t23 = _axisz * _t14 - _t8;
        dest.put(destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        return rotateAxis_apiGet_mulAdd_s92319d4b_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _t20, _axisz * _t15 + _t10, _axisz * _t14 + _t8, _t23, _axisy * _t14 - _t9, _axisz * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateAxis_apiGet_mulAdd_s92319d4b_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.put(destOffset + 1, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        dest.put(destOffset + 2, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.put(destOffset + 3, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.put(destOffset + 4, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.put(destOffset + 5, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.put(destOffset + 6, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        dest.put(destOffset + 7, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.put(destOffset + 8, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_apiGet_fma_se0feb42c_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_se0feb42c_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_apiGet_mulAdd_s6c004a1d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_s6c004a1d_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.put(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.put(destOffset + 1, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.put(destOffset + 2, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.put(destOffset + 3, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.put(destOffset + 4, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.put(destOffset + 5, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3Ops.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return rotateTowards_apiGet_fma_sc71f768e_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, rotateTowards_apiGet_fma_sc71f768e_1(_upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double rotateTowards_apiGet_fma_sc71f768e_1(double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        return _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_sc71f768e_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return rotateTowards_apiGet_mulAdd_se52eb1ad_1(dest, destOffset, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, _t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_se52eb1ad_1(java.nio.DoubleBuffer dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.put(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.put(destOffset + 1, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.put(destOffset + 2, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.put(destOffset + 3, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.put(destOffset + 4, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.put(destOffset + 5, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        return rotateTowards_apiGet_mulAdd_se52eb1ad_2(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t12, _t13, _t14);
    }

    /** Piece 3 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_se52eb1ad_2(java.nio.DoubleBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t12, double _t13, double _t14) {
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_apiGet_fma_sa4758c5f_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_sa4758c5f_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_apiGet_mulAdd_s3a272b9e_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_s3a272b9e_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.put(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.put(destOffset + 1, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.put(destOffset + 2, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.put(destOffset + 3, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.put(destOffset + 4, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.put(destOffset + 5, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset * 8L;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset * 8L;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && dir.hasArray() && dirOffset >= 0 && dirOffset <= dir.limit() - 3 && up.hasArray() && upOffset >= 0 && upOffset <= up.limit() - 3) {
            Double3x3Ops.rotateTowards(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, dir.array(), dir.arrayOffset() + dirOffset, up.array(), up.arrayOffset() + upOffset, epsilon);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateTowards_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(dir.duplicate().position(0)), dirOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(up.duplicate().position(0)), upOffset * 8L, epsilon);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateTowards_apiGet(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateTowards_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_apiGet_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_apiGet_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code rotateTowards_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return rotateTowards_apiGet_fma_s1e8af4b5_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, rotateTowards_apiGet_fma_s1e8af4b5_1(epsilon, _upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static double rotateTowards_apiGet_fma_s1e8af4b5_1(double epsilon, double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        return _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code rotateTowards_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_fma_s1e8af4b5_2(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.put(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer dir, int dirOffset, java.nio.DoubleBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.get(dirOffset);
        double _diry = dir.get(dirOffset + 1);
        double _dirz = dir.get(dirOffset + 2);
        double _upx = up.get(upOffset);
        double _upy = up.get(upOffset + 1);
        double _upz = up.get(upOffset + 2);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return rotateTowards_apiGet_mulAdd_s41cd224e_1(dest, destOffset, epsilon, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, _t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
    }

    /** Piece 2 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_s41cd224e_1(java.nio.DoubleBuffer dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.put(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.put(destOffset + 1, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.put(destOffset + 2, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.put(destOffset + 3, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.put(destOffset + 4, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.put(destOffset + 5, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.put(destOffset + 6, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        return rotateTowards_apiGet_mulAdd_s41cd224e_2(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t12, _t13, _t14);
    }

    /** Piece 3 of {@code rotateTowards_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateTowards_apiGet_mulAdd_s41cd224e_2(java.nio.DoubleBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t12, double _t13, double _t14) {
        dest.put(destOffset + 7, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateX_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, java.lang.Math.fma(_self01, _t0, _self02 * _t1));
        dest.put(destOffset + 4, java.lang.Math.fma(_self11, _t0, _self12 * _t1));
        dest.put(destOffset + 5, java.lang.Math.fma(_self21, _t0, _self22 * _t1));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t0, -(_self01 * _t1)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t0, -(_self11 * _t1)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t0, -(_self21 * _t1)));
        return dest;
    }

    /** {@code rotateX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01 * _t0 + _self02 * _t1);
        dest.put(destOffset + 4, _self11 * _t0 + _self12 * _t1);
        dest.put(destOffset + 5, _self21 * _t0 + _self22 * _t1);
        dest.put(destOffset + 6, _self02 * _t0 - _self01 * _t1);
        dest.put(destOffset + 7, _self12 * _t0 - _self11 * _t1);
        dest.put(destOffset + 8, _self22 * _t0 - _self21 * _t1);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX180_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateX180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX180_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateX180(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateX180_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateX180_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX180_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, -_self01);
        dest.put(destOffset + 4, -_self11);
        dest.put(destOffset + 5, -_self21);
        dest.put(destOffset + 6, -_self02);
        dest.put(destOffset + 7, -_self12);
        dest.put(destOffset + 8, -_self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX270_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateX270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX270_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateX270(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateX270_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateX270_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX270_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, -_self02);
        dest.put(destOffset + 4, -_self12);
        dest.put(destOffset + 5, -_self22);
        dest.put(destOffset + 6, _self01);
        dest.put(destOffset + 7, _self11);
        dest.put(destOffset + 8, _self21);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX90_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateX90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX90_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateX90(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateX90_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateX90_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateX90_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset));
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self02);
        dest.put(destOffset + 4, _self12);
        dest.put(destOffset + 5, _self22);
        dest.put(destOffset + 6, -_self01);
        dest.put(destOffset + 7, -_self11);
        dest.put(destOffset + 8, -_self21);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXYZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateXYZ_unsafe(_destBase, _srcBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXYZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateXYZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleX, angleY, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateXYZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleX, angleY, angleZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateXYZ_apiGet(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXYZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_apiGet_fma(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return rotateXYZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, -_t2, _t7);
        dest.put(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        return rotateXYZ_apiGet_fma_sf8a8aa5e_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, -_t2, _t6));
    }

    /** Piece 2 of {@code rotateXYZ_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_fma_sf8a8aa5e_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self01, _t17, -(_self00 * _t11))));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self11, _t17, -(_self10 * _t11))));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self21, _t17, -(_self20 * _t11))));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t2, -(_self01 * _t13))));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t2, -(_self11 * _t13))));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t2, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateXYZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t7 - _t6 * _t2;
        dest.put(destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.put(destOffset + 1, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        return rotateXYZ_apiGet_mulAdd_sd25c611d_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t6 - _t7 * _t2);
    }

    /** Piece 2 of {@code rotateXYZ_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateXYZ_apiGet_mulAdd_sd25c611d_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.put(destOffset + 3, _self02 * _t15 + (_self01 * _t17 - _self00 * _t11));
        dest.put(destOffset + 4, _self12 * _t15 + (_self11 * _t17 - _self10 * _t11));
        dest.put(destOffset + 5, _self22 * _t15 + (_self21 * _t17 - _self20 * _t11));
        dest.put(destOffset + 6, _self02 * _t12 + (_self00 * _t2 - _self01 * _t13));
        dest.put(destOffset + 7, _self12 * _t12 + (_self10 * _t2 - _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t12 + (_self20 * _t2 - _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateXZY_unsafe(_destBase, _srcBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateXZY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleX, angleZ, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateXZY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleX, angleZ, angleY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateXZY_apiGet(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateXZY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_apiGet_fma(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return rotateXZY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest.put(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        return rotateXZY_apiGet_fma_s5d3101c6_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateXZY_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_fma_s5d3101c6_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self01, _t12, -(_self00 * _t2))));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self11, _t12, -(_self10 * _t2))));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self21, _t12, -(_self20 * _t2))));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t13, _self01 * _t17)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t13, _self11 * _t17)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t13, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateXZY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t6 * _t2 - _t7;
        dest.put(destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.put(destOffset + 1, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        return rotateXZY_apiGet_mulAdd_s4efc6205_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateXZY_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateXZY_apiGet_mulAdd_s4efc6205_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.put(destOffset + 3, _self02 * _t11 + (_self01 * _t12 - _self00 * _t2));
        dest.put(destOffset + 4, _self12 * _t11 + (_self11 * _t12 - _self10 * _t2));
        dest.put(destOffset + 5, _self22 * _t11 + (_self21 * _t12 - _self20 * _t2));
        dest.put(destOffset + 6, _self02 * _t15 + (_self00 * _t13 + _self01 * _t17));
        dest.put(destOffset + 7, _self12 * _t15 + (_self10 * _t13 + _self11 * _t17));
        dest.put(destOffset + 8, _self22 * _t15 + (_self20 * _t13 + _self21 * _t17));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angle);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angle);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateY_apiGet(dest, destOffset, src, srcOffset, angle);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, java.lang.Math.fma(_self00, _t0, -(_self02 * _t1)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t0, -(_self12 * _t1)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self20, _t0, -(_self22 * _t1)));
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t1, _self02 * _t0));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t1, _self12 * _t0));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code rotateY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angle) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.put(destOffset, _self00 * _t0 - _self02 * _t1);
        dest.put(destOffset + 1, _self10 * _t0 - _self12 * _t1);
        dest.put(destOffset + 2, _self20 * _t0 - _self22 * _t1);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _self00 * _t1 + _self02 * _t0);
        dest.put(destOffset + 7, _self10 * _t1 + _self12 * _t0);
        dest.put(destOffset + 8, _self20 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY180_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateY180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY180_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateY180(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateY180_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateY180_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY180_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, -src.get(srcOffset));
        dest.put(destOffset + 1, -_self10);
        dest.put(destOffset + 2, -_self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, -_self02);
        dest.put(destOffset + 7, -_self12);
        dest.put(destOffset + 8, -_self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY270_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateY270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY270_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateY270(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateY270_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateY270_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY270_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset + 6));
        dest.put(destOffset + 1, _self12);
        dest.put(destOffset + 2, _self22);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, -_self00);
        dest.put(destOffset + 7, -_self10);
        dest.put(destOffset + 8, -_self20);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY90_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateY90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY90_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateY90(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateY90_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateY90_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateY90_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, -src.get(srcOffset + 6));
        dest.put(destOffset + 1, -_self12);
        dest.put(destOffset + 2, -_self22);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _self00);
        dest.put(destOffset + 7, _self10);
        dest.put(destOffset + 8, _self20);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYXZ_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateYXZ_unsafe(_destBase, _srcBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYXZ_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateYXZ(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleY, angleX, angleZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateYXZ_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleY, angleX, angleZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateYXZ_apiGet(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYXZ_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_apiGet_fma(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return rotateYXZ_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = java.lang.Math.fma(_t8, _t2, _t9);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest.put(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t14, _self01 * _t10)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t14, _self11 * _t10)));
        return rotateYXZ_apiGet_fma_s1e99b6c6_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, java.lang.Math.fma(_t9, _t2, _t8), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateYXZ_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_fma_s1e99b6c6_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t14, _self21 * _t10)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t17, _self01 * _t11)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t17, _self11 * _t11)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t17, _self21 * _t11)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t13, -(_self01 * _t2))));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t13, -(_self11 * _t2))));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t13, -(_self21 * _t2))));
        return dest;
    }

    /** {@code rotateYXZ_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = _t8 * _t2 + _t9;
        double _t16 = _t6 * _t2 - _t7;
        dest.put(destOffset, _self02 * _t16 + (_self00 * _t14 + _self01 * _t10));
        dest.put(destOffset + 1, _self12 * _t16 + (_self10 * _t14 + _self11 * _t10));
        return rotateYXZ_apiGet_mulAdd_s8f996af1_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, _t9 * _t2 + _t8, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateYXZ_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateYXZ_apiGet_mulAdd_s8f996af1_1(java.nio.DoubleBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, _self22 * _t16 + (_self20 * _t14 + _self21 * _t10));
        dest.put(destOffset + 3, _self02 * _t15 + (_self00 * _t17 + _self01 * _t11));
        dest.put(destOffset + 4, _self12 * _t15 + (_self10 * _t17 + _self11 * _t11));
        dest.put(destOffset + 5, _self22 * _t15 + (_self20 * _t17 + _self21 * _t11));
        dest.put(destOffset + 6, _self02 * _t12 + (_self00 * _t13 - _self01 * _t2));
        dest.put(destOffset + 7, _self12 * _t12 + (_self10 * _t13 - _self11 * _t2));
        dest.put(destOffset + 8, _self22 * _t12 + (_self20 * _t13 - _self21 * _t2));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateYZX_unsafe(_destBase, _srcBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateYZX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleY, angleZ, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateYZX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleY, angleZ, angleX);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateYZX_apiGet(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateYZX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_apiGet_fma(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return rotateYZX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        dest.put(destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t7, _self01 * _t3)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t7, _self11 * _t3)));
        return rotateYZX_apiGet_fma_sf820b2f6_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t8, _t3, _t9), java.lang.Math.fma(_t9, _t3, _t8), java.lang.Math.fma(_t10, -_t3, _t11), java.lang.Math.fma(_t11, -_t3, _t10));
    }

    /** Piece 2 of {@code rotateYZX_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_fma_sf820b2f6_1(java.nio.DoubleBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t7, _self21 * _t3)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t16, _self01 * _t12)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t16, _self11 * _t12)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t16, _self21 * _t12)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t15, -(_self01 * _t13))));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t15, -(_self11 * _t13))));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t15, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateYZX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        dest.put(destOffset, _self00 * _t7 + _self01 * _t3 - _self02 * _t6);
        dest.put(destOffset + 1, _self10 * _t7 + _self11 * _t3 - _self12 * _t6);
        dest.put(destOffset + 2, _self20 * _t7 + _self21 * _t3 - _self22 * _t6);
        return rotateYZX_apiGet_mulAdd_sf55f031d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t4 * _t1, _t5 * _t1, _t8 * _t3 + _t9, _t9 * _t3 + _t8, _t11 - _t10 * _t3, _t10 - _t11 * _t3);
    }

    /** Piece 2 of {@code rotateYZX_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateYZX_apiGet_mulAdd_sf55f031d_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 3, _self02 * _t14 + (_self00 * _t16 + _self01 * _t12));
        dest.put(destOffset + 4, _self12 * _t14 + (_self10 * _t16 + _self11 * _t12));
        dest.put(destOffset + 5, _self22 * _t14 + (_self20 * _t16 + _self21 * _t12));
        dest.put(destOffset + 6, _self02 * _t17 + (_self00 * _t15 - _self01 * _t13));
        dest.put(destOffset + 7, _self12 * _t17 + (_self10 * _t15 - _self11 * _t13));
        dest.put(destOffset + 8, _self22 * _t17 + (_self20 * _t15 - _self21 * _t13));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ180_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateZ180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ180_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateZ180(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateZ180_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateZ180_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ180_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, -src.get(srcOffset));
        dest.put(destOffset + 1, -_self10);
        dest.put(destOffset + 2, -_self20);
        dest.put(destOffset + 3, -_self01);
        dest.put(destOffset + 4, -_self11);
        dest.put(destOffset + 5, -_self21);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ270_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateZ270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ270_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateZ270(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateZ270_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateZ270_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ270_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, -src.get(srcOffset + 3));
        dest.put(destOffset + 1, -_self11);
        dest.put(destOffset + 2, -_self21);
        dest.put(destOffset + 3, _self00);
        dest.put(destOffset + 4, _self10);
        dest.put(destOffset + 5, _self20);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ90_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateZ90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ90_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateZ90(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateZ90_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateZ90_apiGet(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZ90_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset + 3));
        dest.put(destOffset + 1, _self11);
        dest.put(destOffset + 2, _self21);
        dest.put(destOffset + 3, -_self00);
        dest.put(destOffset + 4, -_self10);
        dest.put(destOffset + 5, -_self20);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZXY_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateZXY_unsafe(_destBase, _srcBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZXY_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateZXY(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleZ, angleX, angleY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateZXY_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleZ, angleX, angleY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateZXY_apiGet(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZXY_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_apiGet_fma(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return rotateZXY_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = java.lang.Math.fma(_t9, _t3, _t10);
        double _t16 = java.lang.Math.fma(_t7, -_t3, _t8);
        dest.put(destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        return rotateZXY_apiGet_fma_sd0505b46_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, java.lang.Math.fma(_t10, _t3, _t9), _t16, java.lang.Math.fma(_t8, -_t3, _t7));
    }

    /** Piece 2 of {@code rotateZXY_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_fma_sd0505b46_1(java.nio.DoubleBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self01, _t11, -(_self00 * _t12))));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self11, _t11, -(_self10 * _t12))));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self21, _t11, -(_self20 * _t12))));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZXY_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = _t9 * _t3 + _t10;
        double _t16 = _t8 - _t7 * _t3;
        dest.put(destOffset, _self00 * _t16 + _self01 * _t14 - _self02 * _t6);
        dest.put(destOffset + 1, _self10 * _t16 + _self11 * _t14 - _self12 * _t6);
        return rotateZXY_apiGet_mulAdd_s9b96e821_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, _t10 * _t3 + _t9, _t16, _t7 - _t8 * _t3);
    }

    /** Piece 2 of {@code rotateZXY_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateZXY_apiGet_mulAdd_s9b96e821_1(java.nio.DoubleBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, _self20 * _t16 + _self21 * _t14 - _self22 * _t6);
        dest.put(destOffset + 3, _self02 * _t3 + (_self01 * _t11 - _self00 * _t12));
        dest.put(destOffset + 4, _self12 * _t3 + (_self11 * _t11 - _self10 * _t12));
        dest.put(destOffset + 5, _self22 * _t3 + (_self21 * _t11 - _self20 * _t12));
        dest.put(destOffset + 6, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.put(destOffset + 7, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.put(destOffset + 8, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.rotateZYX_unsafe(_destBase, _srcBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.rotateZYX(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, angleZ, angleY, angleX);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.rotateZYX_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, angleZ, angleY, angleX);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.rotateZYX_apiGet(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.DoubleBuffer rotateZYX_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_apiGet_fma(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return rotateZYX_apiGet_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        dest.put(destOffset, java.lang.Math.fma(_self02, -_t0, java.lang.Math.fma(_self00, _t6, _self01 * _t7)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, -_t0, java.lang.Math.fma(_self10, _t6, _self11 * _t7)));
        return rotateZYX_apiGet_fma_s966aec16_1(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t11, _t0, _t12), java.lang.Math.fma(_t12, _t0, _t11), java.lang.Math.fma(_t9, _t0, -_t10), java.lang.Math.fma(_t10, _t0, -_t9));
    }

    /** Piece 2 of {@code rotateZYX_apiGet_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_fma_s966aec16_1(java.nio.DoubleBuffer dest, int destOffset, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, -_t0, java.lang.Math.fma(_self20, _t6, _self21 * _t7)));
        dest.put(destOffset + 3, java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.put(destOffset + 4, java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        dest.put(destOffset + 5, java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.put(destOffset + 6, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZYX_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        dest.put(destOffset, _self00 * _t6 + _self01 * _t7 - _self02 * _t0);
        dest.put(destOffset + 1, _self10 * _t6 + _self11 * _t7 - _self12 * _t0);
        dest.put(destOffset + 2, _self20 * _t6 + _self21 * _t7 - _self22 * _t0);
        return rotateZYX_apiGet_mulAdd_sd9537bc5_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t4 * _t1, _t5 * _t1, _t11 * _t0 + _t12, _t12 * _t0 + _t11, _t9 * _t0 - _t10, _t10 * _t0 - _t9);
    }

    /** Piece 2 of {@code rotateZYX_apiGet_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.DoubleBuffer rotateZYX_apiGet_mulAdd_sd9537bc5_1(java.nio.DoubleBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.put(destOffset + 3, _self02 * _t8 + (_self00 * _t16 + _self01 * _t14));
        dest.put(destOffset + 4, _self12 * _t8 + (_self10 * _t16 + _self11 * _t14));
        dest.put(destOffset + 5, _self22 * _t8 + (_self20 * _t16 + _self21 * _t14));
        dest.put(destOffset + 6, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.put(destOffset + 7, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.put(destOffset + 8, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.nio.DoubleBuffer scale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.scale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scale_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset) * vX);
        dest.put(destOffset + 1, _self10 * vX);
        dest.put(destOffset + 2, _self20 * vX);
        dest.put(destOffset + 3, _self01 * vY);
        dest.put(destOffset + 4, _self11 * vY);
        dest.put(destOffset + 5, _self21 * vY);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.scale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scale_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset) * _vx);
        dest.put(destOffset + 1, _self10 * _vx);
        dest.put(destOffset + 2, _self20 * _vx);
        dest.put(destOffset + 3, _self01 * _vy);
        dest.put(destOffset + 4, _self11 * _vy);
        dest.put(destOffset + 5, _self21 * _vy);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.scale(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scale_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, s);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scale_apiGet(dest, destOffset, src, srcOffset, s);
        return dest;
    }

    public static java.nio.DoubleBuffer scale_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, s * src.get(srcOffset));
        dest.put(destOffset + 1, s * _self10);
        dest.put(destOffset + 2, s * _self20);
        dest.put(destOffset + 3, s * _self01);
        dest.put(destOffset + 4, s * _self11);
        dest.put(destOffset + 5, s * _self21);
        dest.put(destOffset + 6, _self02);
        dest.put(destOffset + 7, _self12);
        dest.put(destOffset + 8, _self22);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.scaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, s, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scaleAround_apiGet(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.put(destOffset, s * _self00);
        dest.put(destOffset + 1, s * _self10);
        dest.put(destOffset + 2, s * _self20);
        dest.put(destOffset + 3, s * _self01);
        dest.put(destOffset + 4, s * _self11);
        dest.put(destOffset + 5, s * _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer scaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.put(destOffset, s * _self00);
        dest.put(destOffset + 1, s * _self10);
        dest.put(destOffset + 2, s * _self20);
        dest.put(destOffset + 3, s * _self01);
        dest.put(destOffset + 4, s * _self11);
        dest.put(destOffset + 5, s * _self21);
        dest.put(destOffset + 6, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.put(destOffset + 7, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.put(destOffset + 8, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.scaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, pivot.array(), pivot.arrayOffset() + pivotOffset, s);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L, s);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scaleAround_apiGet(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(pivotOffset) * _t0;
        double _t2 = pivot.get(pivotOffset + 1) * _t0;
        dest.put(destOffset, s * _self00);
        dest.put(destOffset + 1, s * _self10);
        dest.put(destOffset + 2, s * _self20);
        dest.put(destOffset + 3, s * _self01);
        dest.put(destOffset + 4, s * _self11);
        dest.put(destOffset + 5, s * _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer scaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer pivot, int pivotOffset, double s) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(pivotOffset) * _t0;
        double _t2 = pivot.get(pivotOffset + 1) * _t0;
        dest.put(destOffset, s * _self00);
        dest.put(destOffset + 1, s * _self10);
        dest.put(destOffset + 2, s * _self20);
        dest.put(destOffset + 3, s * _self01);
        dest.put(destOffset + 4, s * _self11);
        dest.put(destOffset + 5, s * _self21);
        dest.put(destOffset + 6, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.put(destOffset + 7, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.put(destOffset + 8, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.scaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, sX, sY, pivotX, pivotY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, sX, sY, pivotX, pivotY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scaleAround_apiGet(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest.put(destOffset, sX * _self00);
        dest.put(destOffset + 1, sX * _self10);
        dest.put(destOffset + 2, sX * _self20);
        dest.put(destOffset + 3, sY * _self01);
        dest.put(destOffset + 4, sY * _self11);
        dest.put(destOffset + 5, sY * _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer scaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        dest.put(destOffset, sX * _self00);
        dest.put(destOffset + 1, sX * _self10);
        dest.put(destOffset + 2, sX * _self20);
        dest.put(destOffset + 3, sY * _self01);
        dest.put(destOffset + 4, sY * _self11);
        dest.put(destOffset + 5, sY * _self21);
        dest.put(destOffset + 6, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.put(destOffset + 7, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.put(destOffset + 8, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _sBase = UnsafeOpsHolder.U.getLong(s, UnsafeCopy.BB_ADDRESS_OFFSET) + sOffset * 8L;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset * 8L;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && s.hasArray() && sOffset >= 0 && sOffset <= s.limit() - 2 && pivot.hasArray() && pivotOffset >= 0 && pivotOffset <= pivot.limit() - 2) {
            Double3x3Ops.scaleAround(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, s.array(), s.arrayOffset() + sOffset, pivot.array(), pivot.arrayOffset() + pivotOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.scaleAround_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(s.duplicate().position(0)), sOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(pivot.duplicate().position(0)), pivotOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.scaleAround_apiGet(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer scaleAround_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_apiGet_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return scaleAround_apiGet_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code scaleAround_apiGet} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer scaleAround_apiGet_fma(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        double _sx = s.get(sOffset);
        double _sy = s.get(sOffset + 1);
        double _pivotx = pivot.get(pivotOffset);
        double _pivoty = pivot.get(pivotOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest.put(destOffset, _sx * _self00);
        dest.put(destOffset + 1, _sx * _self10);
        dest.put(destOffset + 2, _sx * _self20);
        dest.put(destOffset + 3, _sy * _self01);
        dest.put(destOffset + 4, _sy * _self11);
        dest.put(destOffset + 5, _sy * _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer scaleAround_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer s, int sOffset, java.nio.DoubleBuffer pivot, int pivotOffset) {
        double _sx = s.get(sOffset);
        double _sy = s.get(sOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        double _t2 = pivot.get(pivotOffset) * (1 - _sx);
        double _t3 = pivot.get(pivotOffset + 1) * (1 - _sy);
        dest.put(destOffset, _sx * _self00);
        dest.put(destOffset + 1, _sx * _self10);
        dest.put(destOffset + 2, _sx * _self20);
        dest.put(destOffset + 3, _sy * _self01);
        dest.put(destOffset + 4, _sy * _self11);
        dest.put(destOffset + 5, _sy * _self21);
        dest.put(destOffset + 6, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.put(destOffset + 7, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.put(destOffset + 8, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer translate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer translate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.translate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.translate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.translate_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer translate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_apiGet_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, _self00);
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22)));
        return dest;
    }

    /** {@code translate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer translate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, _self00);
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _self00 * vX + (_self01 * vY + _self02));
        dest.put(destOffset + 7, _self10 * vX + (_self11 * vY + _self12));
        dest.put(destOffset + 8, _self20 * vX + (_self21 * vY + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer translate_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer translate_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 9 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.translate(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.translate_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.translate_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer translate_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_apiGet_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, _self00);
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
        dest.put(destOffset + 7, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        dest.put(destOffset + 8, java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22)));
        return dest;
    }

    /** {@code translate_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer translate_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self02 = src.get(srcOffset + 6);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, _self00);
        dest.put(destOffset + 1, _self10);
        dest.put(destOffset + 2, _self20);
        dest.put(destOffset + 3, _self01);
        dest.put(destOffset + 4, _self11);
        dest.put(destOffset + 5, _self21);
        dest.put(destOffset + 6, _self00 * _vx + (_self01 * _vy + _self02));
        dest.put(destOffset + 7, _self10 * _vx + (_self11 * _vy + _self12));
        dest.put(destOffset + 8, _self20 * _vx + (_self21 * _vy + _self22));
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.unproject(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.unproject_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.unproject_apiGet(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_apiGet_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - src.get(srcOffset + 6);
        double _t17 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - src.get(srcOffset + 7);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest.put(destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.put(destOffset + 1, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer unproject_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _t16 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - src.get(srcOffset + 6);
        double _t17 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - src.get(srcOffset + 7);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.put(destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.put(destOffset + 1, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _winCoordsBase = UnsafeOpsHolder.U.getLong(winCoords, UnsafeCopy.BB_ADDRESS_OFFSET) + winCoordsOffset * 8L;
        long _viewportBase = UnsafeOpsHolder.U.getLong(viewport, UnsafeCopy.BB_ADDRESS_OFFSET) + viewportOffset * 8L;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && winCoords.hasArray() && winCoordsOffset >= 0 && winCoordsOffset <= winCoords.limit() - 2 && viewport.hasArray() && viewportOffset >= 0 && viewportOffset <= viewport.limit() - 4) {
            Double3x3Ops.unproject(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, winCoords.array(), winCoords.arrayOffset() + winCoordsOffset, viewport.array(), viewport.arrayOffset() + viewportOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.unproject_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(winCoords.duplicate().position(0)), winCoordsOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(viewport.duplicate().position(0)), viewportOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.unproject_apiGet(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer unproject_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_apiGet_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _viewportz = viewport.get(viewportOffset + 2);
        double _viewportw = viewport.get(viewportOffset + 3);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoords.get(winCoordsOffset) - viewport.get(viewportOffset), -_viewportz) / _viewportz - src.get(srcOffset + 6);
        double _t17 = java.lang.Math.fma(2.0, winCoords.get(winCoordsOffset + 1) - viewport.get(viewportOffset + 1), -_viewportw) / _viewportw - src.get(srcOffset + 7);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest.put(destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.put(destOffset + 1, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer unproject_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        double _viewportz = viewport.get(viewportOffset + 2);
        double _viewportw = viewport.get(viewportOffset + 3);
        double _self00 = src.get(srcOffset);
        double _self10 = src.get(srcOffset + 1);
        double _self01 = src.get(srcOffset + 3);
        double _self11 = src.get(srcOffset + 4);
        double _t16 = (2.0 * (winCoords.get(winCoordsOffset) - viewport.get(viewportOffset)) - _viewportz) / _viewportz - src.get(srcOffset + 6);
        double _t17 = (2.0 * (winCoords.get(winCoordsOffset + 1) - viewport.get(viewportOffset + 1)) - _viewportw) / _viewportw - src.get(srcOffset + 7);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.put(destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.put(destOffset + 1, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.nio.DoubleBuffer unprojectInv_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.DoubleBuffer unprojectInv_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.unprojectInv(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.unprojectInv_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.unprojectInv_apiGet(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.DoubleBuffer unprojectInv_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            double _t8 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
            double _t9 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
            dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), _t8, java.lang.Math.fma(src.get(srcOffset + 3), _t9, src.get(srcOffset + 6))));
            dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
            return dest;
        } else {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            double _t8 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
            double _t9 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
            dest.put(destOffset, src.get(srcOffset) * _t8 + (src.get(srcOffset + 3) * _t9 + src.get(srcOffset + 6)));
            dest.put(destOffset + 1, _self10 * _t8 + (_self11 * _t9 + _self12));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer unprojectInv_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _winCoordsBase = UnsafeOpsHolder.U.getLong(winCoords, UnsafeCopy.BB_ADDRESS_OFFSET) + winCoordsOffset * 8L;
        long _viewportBase = UnsafeOpsHolder.U.getLong(viewport, UnsafeCopy.BB_ADDRESS_OFFSET) + viewportOffset * 8L;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.nio.DoubleBuffer unprojectInv_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && winCoords.hasArray() && winCoordsOffset >= 0 && winCoordsOffset <= winCoords.limit() - 2 && viewport.hasArray() && viewportOffset >= 0 && viewportOffset <= viewport.limit() - 4) {
            Double3x3Ops.unprojectInv(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, winCoords.array(), winCoords.arrayOffset() + winCoordsOffset, viewport.array(), viewport.arrayOffset() + viewportOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.unprojectInv_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(winCoords.duplicate().position(0)), winCoordsOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(viewport.duplicate().position(0)), viewportOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.unprojectInv_apiGet(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer unprojectInv_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_apiGet_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _viewportz = viewport.get(viewportOffset + 2);
        double _viewportw = viewport.get(viewportOffset + 3);
        double _self10 = src.get(srcOffset + 1);
        double _self11 = src.get(srcOffset + 4);
        double _self12 = src.get(srcOffset + 7);
        double _t8 = java.lang.Math.fma(2.0, winCoords.get(winCoordsOffset) - viewport.get(viewportOffset), -_viewportz) / _viewportz;
        double _t9 = java.lang.Math.fma(2.0, winCoords.get(winCoordsOffset + 1) - viewport.get(viewportOffset + 1), -_viewportw) / _viewportw;
        dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), _t8, java.lang.Math.fma(src.get(srcOffset + 3), _t9, src.get(srcOffset + 6))));
        dest.put(destOffset + 1, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer unprojectInv_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer winCoords, int winCoordsOffset, java.nio.DoubleBuffer viewport, int viewportOffset) {
        double _viewportz = viewport.get(viewportOffset + 2);
        double _viewportw = viewport.get(viewportOffset + 3);
        double _self10 = src.get(srcOffset + 1);
        double _self11 = src.get(srcOffset + 4);
        double _self12 = src.get(srcOffset + 7);
        double _t8 = (2.0 * (winCoords.get(winCoordsOffset) - viewport.get(viewportOffset)) - _viewportz) / _viewportz;
        double _t9 = (2.0 * (winCoords.get(winCoordsOffset + 1) - viewport.get(viewportOffset + 1)) - _viewportw) / _viewportw;
        dest.put(destOffset, src.get(srcOffset) * _t8 + (src.get(srcOffset + 3) * _t9 + src.get(srcOffset + 6)));
        dest.put(destOffset + 1, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.mulVec3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY, vZ);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mulVec3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY, vZ);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mulVec3_apiGet(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_apiGet_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset + 6), vZ, java.lang.Math.fma(src.get(srcOffset), vX, src.get(srcOffset + 3) * vY)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, vZ, java.lang.Math.fma(_self20, vX, _self21 * vY)));
        return dest;
    }

    /** {@code mulVec3_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mulVec3_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY, double vZ) {
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset + 6) * vZ + (src.get(srcOffset) * vX + src.get(srcOffset + 3) * vY));
        dest.put(destOffset + 1, _self12 * vZ + (_self10 * vX + _self11 * vY));
        dest.put(destOffset + 2, _self22 * vZ + (_self20 * vX + _self21 * vY));
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 3 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 3) {
            Double3x3Ops.mulVec3(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.mulVec3_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.mulVec3_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer mulVec3_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_apiGet_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset + 6), _vz, java.lang.Math.fma(src.get(srcOffset), _vx, src.get(srcOffset + 3) * _vy)));
        dest.put(destOffset + 1, java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy)));
        dest.put(destOffset + 2, java.lang.Math.fma(_self22, _vz, java.lang.Math.fma(_self20, _vx, _self21 * _vy)));
        return dest;
    }

    /** {@code mulVec3_apiGet} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.DoubleBuffer mulVec3_apiGet_mulAdd(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        double _vx = v.get(vOffset);
        double _vy = v.get(vOffset + 1);
        double _vz = v.get(vOffset + 2);
        double _self10 = src.get(srcOffset + 1);
        double _self20 = src.get(srcOffset + 2);
        double _self11 = src.get(srcOffset + 4);
        double _self21 = src.get(srcOffset + 5);
        double _self12 = src.get(srcOffset + 7);
        double _self22 = src.get(srcOffset + 8);
        dest.put(destOffset, src.get(srcOffset + 6) * _vz + (src.get(srcOffset) * _vx + src.get(srcOffset + 3) * _vy));
        dest.put(destOffset + 1, _self12 * _vz + (_self10 * _vx + _self11 * _vy));
        dest.put(destOffset + 2, _self22 * _vz + (_self20 * _vx + _self21 * _vy));
        return dest;
    }

    public static java.nio.DoubleBuffer transformDirection_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer transformDirection_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.transformDirection(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.transformDirection_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.transformDirection_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer transformDirection_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), vX, src.get(srcOffset + 3) * vY));
            dest.put(destOffset + 1, java.lang.Math.fma(_self10, vX, _self11 * vY));
            return dest;
        } else {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            dest.put(destOffset, src.get(srcOffset) * vX + src.get(srcOffset + 3) * vY);
            dest.put(destOffset + 1, _self10 * vX + _self11 * vY);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer transformDirection_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer transformDirection_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.transformDirection(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.transformDirection_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.transformDirection_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer transformDirection_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), _vx, src.get(srcOffset + 3) * _vy));
            dest.put(destOffset + 1, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
            return dest;
        } else {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            dest.put(destOffset, src.get(srcOffset) * _vx + src.get(srcOffset + 3) * _vy);
            dest.put(destOffset + 1, _self10 * _vx + _self11 * _vy);
            return dest;
        }
    }

    public static java.nio.DoubleBuffer transformPosition_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer transformPosition_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            Double3x3Ops.transformPosition(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, vX, vY);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.transformPosition_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, vX, vY);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.transformPosition_apiGet(dest, destOffset, src, srcOffset, vX, vY);
        return dest;
    }

    public static java.nio.DoubleBuffer transformPosition_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), vX, java.lang.Math.fma(src.get(srcOffset + 3), vY, src.get(srcOffset + 6))));
            dest.put(destOffset + 1, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
            return dest;
        } else {
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            dest.put(destOffset, src.get(srcOffset) * vX + (src.get(srcOffset + 3) * vY + src.get(srcOffset + 6)));
            dest.put(destOffset + 1, _self10 * vX + (_self11 * vY + _self12));
            return dest;
        }
    }

    public static java.nio.DoubleBuffer transformPosition_unsafe(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 8L;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 8L;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset * 8L;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.DoubleBuffer transformPosition_api(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 2 && src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 9 && v.hasArray() && vOffset >= 0 && vOffset <= v.limit() - 2) {
            Double3x3Ops.transformPosition(dest.array(), dest.arrayOffset() + destOffset, src.array(), src.arrayOffset() + srcOffset, v.array(), v.arrayOffset() + vOffset);
            return dest;
        }
        if (dest.order() == java.nio.ByteOrder.nativeOrder() && !dest.isReadOnly() && src.order() == java.nio.ByteOrder.nativeOrder() && v.order() == java.nio.ByteOrder.nativeOrder()) {
            Double3x3OpsKernelsSegment.transformPosition_api(java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0)), destOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0)), srcOffset * 8L, java.lang.foreign.MemorySegment.ofBuffer(v.duplicate().position(0)), vOffset * 8L);
            return dest;
        }
        Double3x3OpsKernelsTypedBuffer.transformPosition_apiGet(dest, destOffset, src, srcOffset, v, vOffset);
        return dest;
    }

    public static java.nio.DoubleBuffer transformPosition_apiGet(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, java.nio.DoubleBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            dest.put(destOffset, java.lang.Math.fma(src.get(srcOffset), _vx, java.lang.Math.fma(src.get(srcOffset + 3), _vy, src.get(srcOffset + 6))));
            dest.put(destOffset + 1, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
            return dest;
        } else {
            double _vx = v.get(vOffset);
            double _vy = v.get(vOffset + 1);
            double _self10 = src.get(srcOffset + 1);
            double _self11 = src.get(srcOffset + 4);
            double _self12 = src.get(srcOffset + 7);
            dest.put(destOffset, src.get(srcOffset) * _vx + (src.get(srcOffset + 3) * _vy + src.get(srcOffset + 6)));
            dest.put(destOffset + 1, _self10 * _vx + (_self11 * _vy + _self12));
            return dest;
        }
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

    /** Low part of a * (b*c - d*e), including the rounding of the corrected minor. */
    private static double detCold_termError(double a, double b, double c, double d, double e, double minor, double term) {
        double p = b * c, q = d * e, diff = p - q;
        double low = detCold_low(b, c, d, e, p, q, diff);
        return a * detCold_sumError(diff, low, minor) + detCold_productError(a, minor, term);
    }

    /** Recover the errors of all three minors, their multiplications and both additions.
     * Each float input widens exactly before the first product. */
    private static double detCold(double a, double b, double c, double d, double e, double f, double g, double h, double i) {
        double u = detCold(e, f, h, i), v = detCold(f, d, i, g), w = detCold(d, e, g, h);
        double x = a * u, y = b * v, z = c * w;
        double xy = x + y, sum = xy + z;
        double low = detCold_termError(a, e, i, f, h, u, x)
                + (detCold_termError(b, f, g, d, i, v, y) + detCold_sumError(x, y, xy))
                + (detCold_termError(c, d, h, e, g, w, z) + detCold_sumError(xy, z, sum));
        return sum + low;
    }

    /**
     * The power of two that brings max(|a|, |b|, |c|) into [1, 2), from the largest exponent
     * field: multiplying by it is exact. Clamped to [2^-1022, 2^1022], so zero and subnormal
     * values scale up without overflow and the largest doubles land in [2, 4).
     */
    private static double unitScale(double a, double b, double c) {
        long e = java.lang.Math.max(java.lang.Math.max(Double.doubleToRawLongBits(a) & 0x7FF0000000000000L,
                Double.doubleToRawLongBits(b) & 0x7FF0000000000000L), Double.doubleToRawLongBits(c) & 0x7FF0000000000000L);
        return Double.longBitsToDouble(0x7FE0000000000000L
                - java.lang.Math.min(java.lang.Math.max(e, 0x0010000000000000L), 0x7FD0000000000000L));
    }
}
