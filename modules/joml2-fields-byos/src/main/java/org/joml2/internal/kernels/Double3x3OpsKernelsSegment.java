// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3x3Ops} whose leading storage
 * parameter is a {@link java.lang.foreign.MemorySegment}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3x3OpsKernelsSegment {
    private Double3x3OpsKernelsSegment() {}

    public static java.lang.foreign.MemorySegment getColumn_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int col) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getColumn_unsafe(_destBase, _srcBase, col);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getColumn_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int col) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        switch (col) {
            case 0: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L); break;
            case 1: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L); break;
            case 2: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _idxSw0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _idxSw1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _idxSw2);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXYZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self02, _self02, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesXYZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= (_self02 * _self02 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXYZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXYZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self02, _self02, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesXYZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= epsilon * (_self02 * _self02 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXZY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXZY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= java.lang.Math.fma(_self01, _self01, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesXZY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= (_self01 * _self01 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXZY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesXZY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= epsilon * java.lang.Math.fma(_self01, _self01, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesXZY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= epsilon * (_self01 * _self01 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYXZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self12, _self12, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesYXZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= (_self12 * _self12 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYXZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYXZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self12, _self12, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesYXZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= epsilon * (_self12 * _self12 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYZX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYZX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= java.lang.Math.fma(_self10, _self10, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesYZX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= (_self10 * _self10 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYZX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesYZX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= epsilon * java.lang.Math.fma(_self10, _self10, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesYZX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= epsilon * (_self10 * _self10 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02, _self22));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZXY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZXY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= java.lang.Math.fma(_self21, _self21, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesZXY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= (_self21 * _self21 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZXY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZXY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= epsilon * java.lang.Math.fma(_self21, _self21, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesZXY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= epsilon * (_self21 * _self21 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZYX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZYX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= java.lang.Math.fma(_self20, _self20, _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesZYX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= (_self20 * _self20 + _t1) * 7.888609052210118E-31) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZYX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(_destBase, _srcBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getEulerAnglesZYX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= epsilon * java.lang.Math.fma(_self20, _self20, _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getEulerAnglesZYX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= epsilon * (_self20 * _self20 + _t1)) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(-_self01, _self11));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, Math.atan2(_self10, _self00));
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getNormalizedRotation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getNormalizedRotation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getNormalizedRotation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getNormalizedRotation_api_fma(dest, destOffset, src, srcOffset);
        return getNormalizedRotation_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code getNormalizedRotation_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getNormalizedRotation_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        double _t7 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        double _t8 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t14 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = _self01 * _t12;
        double _t22 = _self12 * _t13;
        double _t23 = _self02 * _t13;
        double _t24 = _self11 * _t12;
        double _t25 = _self22 * _t13;
        double _t26 = _self21 * _t12;
        double _t30 = _t26 - _t22;
        double _t33 = _t22 + _t26;
        double _t43 = java.lang.Math.fma(_self20, java.lang.Math.fma(_t21, _t22, -(_t23 * _t24)), java.lang.Math.fma(_self00, java.lang.Math.fma(_t24, _t25, -(_t22 * _t26)), _self10 * java.lang.Math.fma(_t23, _t26, -(_t21 * _t25)))) < 0.0 ? -_t14 : _t14;
        double _t47 = _self00 * _t43;
        double _t48 = _self10 * _t43;
        double _t49 = _self20 * _t43;
        double _t50 = _t47 + _t24;
        double _t51 = _t21 + _t48;
        double _t53 = _t23 + _t49;
        double _t54 = _t23 - _t49;
        double _t55 = _t48 - _t21;
        double _t56 = _t50 + _t25;
        double _t60 = 1.0 + _t56;
        double _t61 = 1.0 + (_t47 - (_t24 + _t25));
        double _t62 = 1.0 + (_t24 - (_t47 + _t25));
        double _t63 = 1.0 + (_t25 - _t50);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t63);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t61);
        if (_t56 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t30);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t54);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t55);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t51);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t53);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t51);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t33);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t54);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t53);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t33);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    /** {@code getNormalizedRotation_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getNormalizedRotation_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        double _t7 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        double _t8 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t14 = _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0;
        double _t21 = _self01 * _t12;
        double _t22 = _self12 * _t13;
        double _t23 = _self02 * _t13;
        double _t24 = _self11 * _t12;
        double _t25 = _self22 * _t13;
        double _t26 = _self21 * _t12;
        double _t30 = _t26 - _t22;
        double _t33 = _t22 + _t26;
        double _t43 = _self20 * (_t21 * _t22 - _t23 * _t24) + (_self00 * (_t24 * _t25 - _t22 * _t26) + _self10 * (_t23 * _t26 - _t21 * _t25)) < 0.0 ? -_t14 : _t14;
        double _t47 = _self00 * _t43;
        double _t48 = _self10 * _t43;
        double _t49 = _self20 * _t43;
        double _t50 = _t47 + _t24;
        double _t51 = _t21 + _t48;
        double _t53 = _t23 + _t49;
        double _t54 = _t23 - _t49;
        double _t55 = _t48 - _t21;
        double _t56 = _t50 + _t25;
        double _t60 = 1.0 + _t56;
        double _t61 = 1.0 + (_t47 - (_t24 + _t25));
        double _t62 = 1.0 + (_t24 - (_t47 + _t25));
        double _t63 = 1.0 + (_t25 - _t50);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t63);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t61);
        if (_t56 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t30);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t54);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t55);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t51);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t53);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t51);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t33);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t54);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t53);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t33);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment getRow_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int row) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getRow_unsafe(_destBase, _srcBase, row);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getRow_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int row) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        switch (row) {
            case 0: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L); break;
            case 1: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L); break;
            case 2: _idxSw0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L); _idxSw1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L); _idxSw2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _idxSw0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _idxSw1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _idxSw2);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getScale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getScale_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getScale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getScale_api_mulAdd(dest, destOffset, src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.sqrt(java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.sqrt(java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12))));
        return dest;
    }

    /** {@code getScale_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment getScale_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.sqrt(_self21 * _self21 + (_self01 * _self01 + _self11 * _self11)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.sqrt(_self22 * _self22 + (_self02 * _self02 + _self12 * _self12)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment getTranslation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getTranslation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getTranslation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _self12 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 48L));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getUnnormalizedRotation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.getUnnormalizedRotation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment getUnnormalizedRotation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = _self00 + _self11;
        double _t1 = _self21 - _self12;
        double _t4 = _self01 + _self10;
        double _t6 = _self02 + _self20;
        double _t7 = _self02 - _self20;
        double _t8 = _self12 + _self21;
        double _t9 = _self10 - _self01;
        double _t10 = _self22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_self00 - (_self11 + _self22));
        double _t16 = 1.0 + (_self11 - (_self00 + _self22));
        double _t17 = 1.0 + (_self22 - _t0);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t15);
        if (_t10 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t9);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t4);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t6);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t1);
            } else {
                if (_self11 > _self22) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t4);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t8);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t7);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t6);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t8);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment cofactor_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.cofactor_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment cofactor_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return cofactor_api_fma(dest, destOffset, src, srcOffset);
        return cofactor_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code cofactor_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment cofactor_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = -_self12 * _self21;
        double _t12 = -(_self01 * _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self11, _self22, _t9) - java.lang.Math.fma(_self12, _self21, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self02, _self21, _t12) - java.lang.Math.fma(_self01, _self22, _t12));
        return cofactor_api_fma_s988402ce_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self10 * _self22, -_self11 * _self20, -(_self02 * _self20), -(_self00 * _self21), _self02 * -_self11, _self00 * -_self12, _self01 * -_self10);
    }

    /** Piece 2 of {@code cofactor_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment cofactor_api_fma_s988402ce_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self01, _self12, _t15) - java.lang.Math.fma(_self02, _self11, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self12, _self20, _t10) - java.lang.Math.fma(_self10, _self22, _t10));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self00, _self22, _t13) - java.lang.Math.fma(_self02, _self20, _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self01, _self20, _t14) - java.lang.Math.fma(_self00, _self21, _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self00, _self11, _t17) - java.lang.Math.fma(_self01, _self10, _t17));
        return dest;
    }

    /** {@code cofactor_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment cofactor_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self11 * _self22 - _self12 * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self02 * _self21 - _self01 * _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self01 * _self12 - _self02 * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self12 * _self20 - _self10 * _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self00 * _self22 - _self02 * _self20);
        return cofactor_api_mulAdd_s3a20e72d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12);
    }

    /** Piece 2 of {@code cofactor_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment cofactor_api_mulAdd_s3a20e72d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self02 * _self10 - _self00 * _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self10 * _self21 - _self11 * _self20);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self01 * _self20 - _self00 * _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self00 * _self11 - _self01 * _self10);
        return dest;
    }

    public static double determinant_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double3x3OpsKernelsAddress.determinant_unsafe(_srcBase);
    }

    public static double determinant_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return determinant_api_mulAdd(src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t3 = -(_self11 * _self20);
        double _t4 = -_self12 * _self21;
        double _t5 = -_self12 * _self20;
        double _ct0 = java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L), java.lang.Math.fma(_self10, _self21, _t3) - java.lang.Math.fma(_self11, _self20, _t3), java.lang.Math.fma(_self00, java.lang.Math.fma(_self11, _self22, _t4) - java.lang.Math.fma(_self12, _self21, _t4), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * (java.lang.Math.fma(_self12, _self20, _t5) - java.lang.Math.fma(_self10, _self22, _t5))));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.determinant_degenerate(src, srcOffset);
        return _ct0;
    }

    /** {@code determinant_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double determinant_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _ct0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L) * (_self10 * _self21 - _self11 * _self20) + (_self00 * (_self11 * _self22 - _self12 * _self21) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * (_self12 * _self20 - _self10 * _self22));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.determinant_degenerate(src, srcOffset);
        return _ct0;
    }

    public static double determinant_degenerate(java.lang.foreign.MemorySegment src, long srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double3x3OpsKernelsSegment.determinant_degenerate_unsafe(src, srcOffset);
        return Double3x3OpsKernelsSegment.determinant_degenerate_api(src, srcOffset);
    }

    public static double determinant_degenerate_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double3x3OpsKernelsAddress.determinant_degenerate_unsafe(_srcBase);
    }

    public static double determinant_degenerate_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static double frobeniusNorm_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double3x3OpsKernelsAddress.frobeniusNorm_unsafe(_srcBase);
    }

    public static double frobeniusNorm_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return frobeniusNorm_api_mulAdd(src, srcOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return java.lang.Math.sqrt(java.lang.Math.fma(_self00, _self00, _self01 * _self01) + java.lang.Math.fma(_self02, _self02, _self10 * _self10) + (java.lang.Math.fma(_self11, _self11, _self12 * _self12) + java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self21, _self21, _self22 * _self22))));
    }

    /** {@code frobeniusNorm_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double frobeniusNorm_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return java.lang.Math.sqrt(_self00 * _self00 + _self01 * _self01 + (_self02 * _self02 + _self10 * _self10) + (_self11 * _self11 + _self12 * _self12 + (_self20 * _self20 + (_self21 * _self21 + _self22 * _self22))));
    }

    public static java.lang.foreign.MemorySegment invert_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.invert_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment invert_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invert_api_fma(dest, destOffset, src, srcOffset);
        return invert_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code invert_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invert_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        return invert_api_fma_s1fc3f9d_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self11, -_self02 * _self20, -_self00 * _self12, -_self00 * _self21, -_self01 * _self10, java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10), java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11), java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12));
    }

    /** Piece 2 of {@code invert_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invert_api_fma_s1fc3f9d_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30) {
        double _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invert_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t28 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_t30 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t29 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, (java.lang.Math.fma(_self00, _self22, _t15) - java.lang.Math.fma(_self02, _self20, _t15)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, (java.lang.Math.fma(_self01, _self20, _t17) - java.lang.Math.fma(_self00, _self21, _t17)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, (java.lang.Math.fma(_self01, _self12, _t14) - java.lang.Math.fma(_self02, _self11, _t14)) * _t35_inv);
        return invert_api_fma_s1fc3f9d_2(dest, destOffset, _self00, _self10, _self01, _self11, _self02, _self12, _t16, _t18, _t35_inv);
    }

    /** Piece 3 of {@code invert_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invert_api_fma_s1fc3f9d_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self01, double _self11, double _self02, double _self12, double _t16, double _t18, double _t35_inv) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, (java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16)) * _t35_inv);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code invert_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invert_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invert_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t28 * _t35_inv);
        return invert_api_mulAdd_sc0f983d4_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t30, _t35_inv);
    }

    /** Piece 2 of {@code invert_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invert_api_mulAdd_sc0f983d4_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t30, double _t35_inv) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_t30 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t29 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.lang.foreign.MemorySegment invert_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.invert_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsSegment.invert_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.lang.foreign.MemorySegment invert_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.invert_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment invert_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
        return invert_degenerate_api_sadb6d9d_1(dest, destOffset, _t0, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t21_inv, _t2 * _t21_inv, _t1 * _t21_inv);
    }

    /** Piece 2 of {@code invert_degenerate_api}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invert_degenerate_api_sadb6d9d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21_inv, double _sp2, double _sp1) {
        double _sp0 = _t0 * _t21_inv;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment invertProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.invertProduct_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment invertProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        return invertProduct_api_fma_sf85da39d_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21);
    }

    /** Piece 2 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_fma_sf85da39d_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        double _other02 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        double _t21 = -(_other11 * _other20);
        double _t22 = -_other12 * _other21;
        double _t23 = -_other12 * _other20;
        double _t24 = -(_self11 * _self20);
        return invertProduct_api_fma_sf85da39d_2(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, -_other02 * _other11, -(_self12 * _self21), -(_self10 * _self22), -_other01 * _other22, -_self00 * _self21, -_self02 * _self20, -_self01 * _self22, -_self01 * _self10, -_self00 * _self12, -_self02 * _self11, -_other00 * _other12, -_other02 * _other20, -_other01 * _other10, -_other00 * _other21, java.lang.Math.fma(_other10, _other21, _t21) - java.lang.Math.fma(_other11, _other20, _t21), java.lang.Math.fma(_other11, _other22, _t22) - java.lang.Math.fma(_other12, _other21, _t22), java.lang.Math.fma(_other10, _other22, _t23) - java.lang.Math.fma(_other12, _other20, _t23), java.lang.Math.fma(_self10, _self21, _t24) - java.lang.Math.fma(_self11, _self20, _t24));
    }

    /** Piece 3 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_fma_sf85da39d_2(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t81, double _t82, double _t83, double _t84) {
        double _t85 = java.lang.Math.fma(_self11, _self22, _t25) - java.lang.Math.fma(_self12, _self21, _t25);
        double _t86 = java.lang.Math.fma(_self12, _self20, _t26) - java.lang.Math.fma(_self10, _self22, _t26);
        double _ct0 = java.lang.Math.fma(_other02, _t81, java.lang.Math.fma(_other00, _t82, -(_other01 * _t83)));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_other00 * _other11 * _other22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t109 = 1.0 / _ct0;
        double _ct1 = java.lang.Math.fma(_self02, _t84, java.lang.Math.fma(_self00, _t85, _self01 * _t86));
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_api_fma_sf85da39d_3(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t81, _t82, _t83, _t84, _t85, _t86, _t109, 1.0 / _ct1, (java.lang.Math.fma(_other01, _other12, _t20) - java.lang.Math.fma(_other02, _other11, _t20)) * _t109);
    }

    /** Piece 4 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_fma_sf85da39d_3(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86, double _t109, double _t111, double _t120) {
        return invertProduct_api_fma_sf85da39d_4(dest, destOffset, _t120, (java.lang.Math.fma(_other02, _other21, _t27) - java.lang.Math.fma(_other01, _other22, _t27)) * _t109, _t82 * _t109, (java.lang.Math.fma(_other02, _other10, _t34) - java.lang.Math.fma(_other00, _other12, _t34)) * _t109, (java.lang.Math.fma(_other00, _other22, _t35) - java.lang.Math.fma(_other02, _other20, _t35)) * _t109, (java.lang.Math.fma(_other00, _other11, _t36) - java.lang.Math.fma(_other01, _other10, _t36)) * _t109, (java.lang.Math.fma(_other01, _other20, _t37) - java.lang.Math.fma(_other00, _other21, _t37)) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (java.lang.Math.fma(_self01, _self20, _t28) - java.lang.Math.fma(_self00, _self21, _t28)) * _t111, (java.lang.Math.fma(_self00, _self22, _t29) - java.lang.Math.fma(_self02, _self20, _t29)) * _t111, (java.lang.Math.fma(_self02, _self21, _t30) - java.lang.Math.fma(_self01, _self22, _t30)) * _t111, (java.lang.Math.fma(_self00, _self11, _t31) - java.lang.Math.fma(_self01, _self10, _t31)) * _t111, (java.lang.Math.fma(_self02, _self10, _t32) - java.lang.Math.fma(_self00, _self12, _t32)) * _t111, (java.lang.Math.fma(_self01, _self12, _t33) - java.lang.Math.fma(_self02, _self11, _t33)) * _t111, -_t83 * _t109);
    }

    /** Piece 5 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_fma_sf85da39d_4(java.lang.foreign.MemorySegment dest, long destOffset, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141, double _t142, double _t143, double _t144, double _t145, double _t146, double _t147) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t120, _t138, java.lang.Math.fma(_t122, _t139, _t124 * _t140)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t132, _t138, java.lang.Math.fma(_t133, _t139, _t147 * _t140)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t135, _t138, java.lang.Math.fma(_t136, _t139, _t137 * _t140)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t120, _t141, java.lang.Math.fma(_t122, _t142, _t124 * _t143)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t132, _t141, java.lang.Math.fma(_t133, _t142, _t147 * _t143)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t135, _t141, java.lang.Math.fma(_t136, _t142, _t137 * _t143)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t120, _t144, java.lang.Math.fma(_t122, _t145, _t124 * _t146)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t132, _t144, java.lang.Math.fma(_t133, _t145, _t147 * _t146)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t135, _t144, java.lang.Math.fma(_t136, _t145, _t137 * _t146)));
        return dest;
    }

    /** {@code invertProduct_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        return invertProduct_api_mulAdd_s89cb024c_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21);
    }

    /** Piece 2 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_mulAdd_s89cb024c_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        double _other02 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        double _t81 = _other10 * _other21 - _other11 * _other20;
        double _t82 = _other11 * _other22 - _other12 * _other21;
        double _t83 = _other10 * _other22 - _other12 * _other20;
        double _t84 = _self10 * _self21 - _self11 * _self20;
        double _t85 = _self11 * _self22 - _self12 * _self21;
        double _t86 = _self12 * _self20 - _self10 * _self22;
        double _ct0 = _other02 * _t81 + (_other00 * _t82 - _other01 * _t83);
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_other00 * _other11 * _other22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_api_mulAdd_s89cb024c_2(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t81, _t82, _t83, _t84, _t85, _t86, 1.0 / _ct0, _self02 * _t84 + (_self00 * _t85 + _self01 * _t86));
    }

    /** Piece 3 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_mulAdd_s89cb024c_2(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86, double _t109, double _ct1) {
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t111 = 1.0 / _ct1;
        return invertProduct_api_mulAdd_s89cb024c_3(dest, destOffset, (_other01 * _other12 - _other02 * _other11) * _t109, (_other02 * _other21 - _other01 * _other22) * _t109, _t82 * _t109, (_other02 * _other10 - _other00 * _other12) * _t109, (_other00 * _other22 - _other02 * _other20) * _t109, (_other00 * _other11 - _other01 * _other10) * _t109, (_other01 * _other20 - _other00 * _other21) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (_self01 * _self20 - _self00 * _self21) * _t111, (_self00 * _self22 - _self02 * _self20) * _t111, (_self02 * _self21 - _self01 * _self22) * _t111, (_self00 * _self11 - _self01 * _self10) * _t111, (_self02 * _self10 - _self00 * _self12) * _t111, (_self01 * _self12 - _self02 * _self11) * _t111, -_t83 * _t109);
    }

    /** Piece 4 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_api_mulAdd_s89cb024c_3(java.lang.foreign.MemorySegment dest, long destOffset, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141, double _t142, double _t143, double _t144, double _t145, double _t146, double _t147) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t120 * _t138 + (_t122 * _t139 + _t124 * _t140));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t132 * _t138 + (_t133 * _t139 + _t147 * _t140));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t135 * _t138 + (_t136 * _t139 + _t137 * _t140));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t120 * _t141 + (_t122 * _t142 + _t124 * _t143));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t132 * _t141 + (_t133 * _t142 + _t147 * _t143));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t135 * _t141 + (_t136 * _t142 + _t137 * _t143));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t120 * _t144 + (_t122 * _t145 + _t124 * _t146));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t132 * _t144 + (_t133 * _t145 + _t147 * _t146));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t135 * _t144 + (_t136 * _t145 + _t137 * _t146));
        return dest;
    }

    public static java.lang.foreign.MemorySegment invertProduct_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && other.isNative()) return Double3x3OpsKernelsSegment.invertProduct_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static java.lang.foreign.MemorySegment invertProduct_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.invertProduct_degenerate_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment invertProduct_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        return invertProduct_degenerate_api_fma_s41aecf50_1(dest, destOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21);
    }

    /** Piece 2 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_fma_s41aecf50_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        double _other02 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        double _t0 = unitScale(_other20, _other21, _other22);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        double _t3 = unitScale(_self00, _self01, _self02);
        double _t4 = unitScale(_self10, _self11, _self12);
        double _t5 = unitScale(_self20, _self21, _self22);
        double _t24 = _other01 * _t1;
        double _t25 = _other02 * _t1;
        double _t26 = _other11 * _t2;
        double _t27 = _other12 * _t2;
        double _t28 = _other00 * _t1;
        double _t29 = _other10 * _t2;
        double _t30 = _other20 * _t0;
        double _t31 = _other21 * _t0;
        double _t32 = _other22 * _t0;
        double _t78 = detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        double _t78_inv = 1.0 / _t78;
        return invertProduct_degenerate_api_fma_s41aecf50_2(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _self10 * _t4, _self11 * _t4, _self20 * _t5, _self21 * _t5, _self00 * _t3, _self01 * _t3, _self02 * _t3, _self12 * _t4, _self22 * _t5, _t78, _t78_inv, _t2 * _t78_inv);
    }

    /** Piece 3 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_fma_s41aecf50_2(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0) {
        double _t79 = detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        double _t79_inv = 1.0 / _t79;
        double _sp1 = _t4 * _t79_inv;
        return invertProduct_degenerate_api_fma_s41aecf50_3(dest, destOffset, _t0, _t1, _t5, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t37, _t39, _t40, _t78_inv, _sp0, _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_fma_s41aecf50_3(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _t5, double _t24, double _t25, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t39, double _t40, double _t78_inv, double _sp0, double _t79_inv, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119) {
        double _t121 = -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv);
        double _t122 = -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv);
        double _t123 = -(_sp0 * detCold(_t28, _t24, _t30, _t31));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115)));
        return invertProduct_degenerate_api_fma_s41aecf50_4(dest, destOffset, _t98, _t102, _t107, _t109, _t112, _t113, _t115, _t116, -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), _t121, _t122, _t123);
    }

    /** Piece 5 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_fma_s41aecf50_4(java.lang.foreign.MemorySegment dest, long destOffset, double _t98, double _t102, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t120, double _t121, double _t122, double _t123) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109)));
        return dest;
    }

    /** {@code invertProduct_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        return invertProduct_degenerate_api_mulAdd_s5cf93ceb_1(dest, destOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21);
    }

    /** Piece 2 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_mulAdd_s5cf93ceb_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment other, long otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        double _other02 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        double _t0 = unitScale(_other20, _other21, _other22);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        double _t3 = unitScale(_self00, _self01, _self02);
        double _t4 = unitScale(_self10, _self11, _self12);
        double _t5 = unitScale(_self20, _self21, _self22);
        double _t24 = _other01 * _t1;
        double _t25 = _other02 * _t1;
        double _t26 = _other11 * _t2;
        double _t27 = _other12 * _t2;
        double _t28 = _other00 * _t1;
        double _t29 = _other10 * _t2;
        double _t30 = _other20 * _t0;
        double _t31 = _other21 * _t0;
        double _t32 = _other22 * _t0;
        double _t78 = detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        double _t78_inv = 1.0 / _t78;
        return invertProduct_degenerate_api_mulAdd_s5cf93ceb_2(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _self10 * _t4, _self11 * _t4, _self20 * _t5, _self21 * _t5, _self00 * _t3, _self01 * _t3, _self02 * _t3, _self12 * _t4, _self22 * _t5, _t78, _t78_inv, _t2 * _t78_inv);
    }

    /** Piece 3 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_mulAdd_s5cf93ceb_2(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0) {
        double _t79 = detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        double _t79_inv = 1.0 / _t79;
        double _sp1 = _t4 * _t79_inv;
        return invertProduct_degenerate_api_mulAdd_s5cf93ceb_3(dest, destOffset, _t0, _t1, _t5, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t37, _t39, _t40, _t78_inv, _sp0, _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_mulAdd_s5cf93ceb_3(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _t5, double _t24, double _t25, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t39, double _t40, double _t78_inv, double _sp0, double _t79_inv, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119) {
        double _t121 = -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv);
        double _t122 = -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv);
        double _t123 = -(_sp0 * detCold(_t28, _t24, _t30, _t31));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t98 * _t99 + (_t116 * _t117 + _t102 * _t103));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t121 * _t99 + (_t122 * _t103 + _t117 * _t112));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t113 * _t99 + (_t123 * _t117 + _t115 * _t103));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t118 * _t98 + (_t116 * _t105 + _t119 * _t102));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t121 * _t118 + (_t122 * _t119 + _t112 * _t105));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t118 * _t113 + (_t123 * _t105 + _t119 * _t115));
        return invertProduct_degenerate_api_mulAdd_s5cf93ceb_4(dest, destOffset, _t98, _t102, _t107, _t109, _t112, _t113, _t115, _t116, -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), _t121, _t122, _t123);
    }

    /** Piece 5 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment invertProduct_degenerate_api_mulAdd_s5cf93ceb_4(java.lang.foreign.MemorySegment dest, long destOffset, double _t98, double _t102, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t120, double _t121, double _t122, double _t123) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t98 * _t107 + (_t116 * _t120 + _t102 * _t109));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t121 * _t107 + (_t122 * _t109 + _t120 * _t112));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t113 * _t107 + (_t123 * _t120 + _t115 * _t109));
        return dest;
    }

    public static java.lang.foreign.MemorySegment normal_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.normal_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normal_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return normal_api_fma(dest, destOffset, src, srcOffset);
        return normal_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code normal_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment normal_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        return normal_api_fma_s2c1f1020_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self20, -_self00 * _self21, -_self02 * _self11, -_self00 * _self12, -_self01 * _self10, java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10), java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11), java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12));
    }

    /** Piece 2 of {@code normal_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment normal_api_fma_s2c1f1020_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30) {
        double _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.normal_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t28 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, (java.lang.Math.fma(_self01, _self12, _t16) - java.lang.Math.fma(_self02, _self11, _t16)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_t30 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, (java.lang.Math.fma(_self00, _self22, _t14) - java.lang.Math.fma(_self02, _self20, _t14)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, (java.lang.Math.fma(_self02, _self10, _t17) - java.lang.Math.fma(_self00, _self12, _t17)) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t29 * _t35_inv);
        return normal_api_fma_s2c1f1020_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _t15, _t18, _t35_inv);
    }

    /** Piece 3 of {@code normal_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment normal_api_fma_s2c1f1020_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t15, double _t18, double _t35_inv) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, (java.lang.Math.fma(_self01, _self20, _t15) - java.lang.Math.fma(_self00, _self21, _t15)) * _t35_inv);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code normal_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment normal_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsSegment.normal_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t28 * _t35_inv);
        return normal_api_mulAdd_sea5f4e7_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t30, _t35_inv);
    }

    /** Piece 2 of {@code normal_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment normal_api_mulAdd_sea5f4e7_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t30, double _t35_inv) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_t30 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t29 * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normal_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.normal_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsSegment.normal_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.lang.foreign.MemorySegment normal_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.normal_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normal_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
        return normal_degenerate_api_s112b22de_1(dest, destOffset, _t0, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t21_inv, _t2 * _t21_inv, _t1 * _t21_inv);
    }

    /** Piece 2 of {@code normal_degenerate_api}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment normal_degenerate_api_s112b22de_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21_inv, double _sp2, double _sp1) {
        double _sp0 = _t0 * _t21_inv;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static double trace_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double3x3OpsKernelsAddress.trace_unsafe(_srcBase);
    }

    public static double trace_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        return src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L) + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L));
    }

    public static java.lang.foreign.MemorySegment transpose_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.transpose_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment transpose_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L) + src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        for (int _i = 0; _i < 9; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, scalar * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L) - other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, v.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, vOffset + _i * 8L));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat2x2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        long _destBase = dest.address() + destOffset;
        long _mBase = m.address() + mOffset;
        Double3x3OpsKernelsAddress.setMat2x2_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat2x2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _m10 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 8L);
        double _m01 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 16L);
        double _m11 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 24L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, m.get(_JAVA_DOUBLE_UNALIGNED, mOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _m10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _m01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _m11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        long _destBase = dest.address() + destOffset;
        long _mBase = m.address() + mOffset;
        Double3x3OpsKernelsAddress.setMat2x3_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _m10 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 8L);
        double _m01 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 16L);
        double _m11 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 24L);
        double _m02 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 32L);
        double _m12 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 40L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, m.get(_JAVA_DOUBLE_UNALIGNED, mOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _m10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _m01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _m11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _m02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _m12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat3x4_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        long _destBase = dest.address() + destOffset;
        long _mBase = m.address() + mOffset;
        Double3x3OpsKernelsAddress.setMat3x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat3x4_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _m01 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 8L);
        double _m02 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 16L);
        double _m10 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 32L);
        double _m11 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 40L);
        double _m12 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 48L);
        double _m20 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 64L);
        double _m21 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 72L);
        double _m22 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + 80L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, m.get(_JAVA_DOUBLE_UNALIGNED, mOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _m10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _m20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _m01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _m11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _m21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _m02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _m12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _m22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat4x4_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        long _destBase = dest.address() + destOffset;
        long _mBase = m.address() + mOffset;
        Double3x3OpsKernelsAddress.setMat4x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment setMat4x4_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment m, long mOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            int _lom = _l * 4;
            double _em1 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + (_lom + 1) * 8L);
            double _em2 = m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + (_lom + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, m.get(_JAVA_DOUBLE_UNALIGNED, mOffset + _lom * 8L));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _em1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _em2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment withTranslation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double tX, double tY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, tX, tY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment withTranslation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double tX, double tY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, tX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, tY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment withTranslation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _tBase = t.address() + tOffset;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, _tBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment withTranslation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _tx = t.get(_JAVA_DOUBLE_UNALIGNED, tOffset);
        double _ty = t.get(_JAVA_DOUBLE_UNALIGNED, tOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _tx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _ty);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeFromRigid_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double rRX, double rRY, double rRZ, double rRW) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeFromRigid_unsafe(_destBase, rRX, rRY, rRZ, rRW);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeFromRigid_api(java.lang.foreign.MemorySegment dest, long destOffset, double rRX, double rRY, double rRZ, double rRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_api_mulAdd(dest, destOffset, rRX, rRY, rRZ, rRW);
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = java.lang.Math.fma(-rRZ, _t4, 1.0);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(rRY, _t5, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(rRZ, _t5, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(rRY, _t5, -_t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(rRZ, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(rRZ, _t5, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(rRZ, _t3, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /**
     * {@code makeFromRigid_api} with plain multiply-adds ({@code joml.useFma}). Shared by the
     * identical private paths of {@code makeFromRigid} and {@code makeFromDualQuat}; reached only
     * through them.
     */
    private static java.lang.foreign.MemorySegment makeFromRigid_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double rRX, double rRY, double rRZ, double rRW) {
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = 1.0 - rRZ * _t4;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t3 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, rRY * _t5 + _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, rRZ * _t5 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, rRY * _t5 - _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t2 * _t5 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, rRZ * _t3 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, rRZ * _t5 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, rRZ * _t3 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeFromTransform_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeFromTransform_unsafe(_destBase, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeFromTransform_api(java.lang.foreign.MemorySegment dest, long destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeFromTransform_api_fma(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return makeFromTransform_api_mulAdd(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
    }

    /** {@code makeFromTransform_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeFromTransform_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-java.lang.Math.fma(tRY, tRY, _t3), _t0, tSX));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(tRX, tRY, _t4) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(tRX, tRZ, -_t5) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(tRX, tRY, -_t4) * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, _t3), _t1, tSY));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(tRY, tRZ, _t6) * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(tRX, tRZ, _t5) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(tRY, tRZ, -_t6) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, tRY * tRY), _t2, tSZ));
        return dest;
    }

    /** {@code makeFromTransform_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeFromTransform_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, tSX - (tRY * tRY + _t3) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (tRX * tRY + _t4) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, (tRX * tRZ - _t5) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, (tRX * tRY - _t4) * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, tSY - (tRX * tRX + _t3) * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, (tRY * tRZ + _t6) * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, (tRX * tRZ + _t5) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, (tRY * tRZ - _t6) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, tSZ - (tRX * tRX + tRY * tRY) * _t2);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to2x2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.to2x2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to2x2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self11);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.to2x3_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _loself = _l * 3;
            double _eself1 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + (_loself + 1) * 8L);
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _loself * 8L));
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eself1);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment to3x4_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.to3x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to3x4_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20);
        return to3x4_api_s6bac1064_1(dest, destOffset, _self21, _self22);
    }

    /** Piece 2 of {@code to3x4_api}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment to3x4_api_s6bac1064_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self21, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 72L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 80L, _self22);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 88L, 0.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to4x4_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.to4x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment to4x4_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 72L, _self12);
        return to4x4_api_s4e2d311f_1(dest, destOffset, _self22);
    }

    /** Piece 2 of {@code to4x4_api}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment to4x4_api_s4e2d311f_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 80L, _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 88L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 96L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 104L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 112L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 120L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toDualQuat_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.toDualQuat_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toDualQuat_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = 1.0 - _self00;
        double _t3 = _self21 - _self12;
        double _t5 = _self01 + _self10;
        double _t6 = _self02 + _self20;
        double _t7 = _self02 - _self20;
        double _t8 = _self12 + _self21;
        double _t9 = _self10 - _self01;
        double _t13 = _self22 + (_self00 + _self11);
        double _t14 = 1.0 + _t13;
        double _t15 = _self00 + (1.0 - _self11 - _self22);
        double _t16 = _self11 + (_t1 - _self22);
        double _t17 = _self22 + (_t1 - _self11);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t15);
        if (_t13 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t3);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t9);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t5);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t6);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t3);
            } else {
                if (_self11 > _self22) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t5);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t8);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t7);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t6);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t8);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t9);
                }
            }
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toRigid_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.toRigid_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toRigid_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toRigid_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = -_self11;
        double _t1 = -_self22;
        double _ct0 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        double _t18 = _self10 * _t17;
        double _t19 = _self22 * _t16;
        double _t20 = _self12 * _t16;
        double _t21 = _self20 * _t17;
        double _t23 = _self21 * _t15;
        double _t24 = _self11 * _t15;
        double _t26 = _self00 * _t17;
        double _t27 = java.lang.Math.fma(_self12, _t16, _t23);
        double _t31 = java.lang.Math.fma(_self21, _t15, -_t20);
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
        double _t49 = java.lang.Math.fma(_self01, _t15, _t44);
        double _t50 = java.lang.Math.fma(_self02, _t16, _t45);
        double _t51 = java.lang.Math.fma(_self02, _t16, -_t45);
        double _t52 = java.lang.Math.fma(-_self01, _t15, _t44);
        double _t58 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t46));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t58);
        double _t60 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t47));
        double _t61 = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t47));
        double _t62 = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t46));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t62);
        if (java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t43)) > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp0 * _t31);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp0 * _t51);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp0 * _t52);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t62));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp3 * _t49);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp3 * _t50);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t49);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _t27);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp1 * _t51);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t50);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp2 * _t27);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp2 * _t52);
                }
            }
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        return dest;
    }

    /** {@code toRigid_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toRigid_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = -_self11;
        double _t1 = -_self22;
        double _ct0 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        double _t18 = _self10 * _t17;
        double _t19 = _self22 * _t16;
        double _t20 = _self12 * _t16;
        double _t21 = _self20 * _t17;
        double _t23 = _self21 * _t15;
        double _t24 = _self11 * _t15;
        double _t26 = _self00 * _t17;
        double _t27 = _self12 * _t16 + _t23;
        double _t31 = _self21 * _t15 - _t20;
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
        double _t49 = _self01 * _t15 + _t44;
        double _t50 = _self02 * _t16 + _t45;
        double _t51 = _self02 * _t16 - _t45;
        double _t52 = _t44 - _self01 * _t15;
        double _t58 = _self11 * _t15 + (_self22 * _t16 + _t46);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t58);
        double _t60 = _self11 * _t15 + (_t1 * _t16 + _t47);
        double _t61 = _self22 * _t16 + (_t0 * _t15 + _t47);
        double _t62 = _t0 * _t15 + (_t1 * _t16 + _t46);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t62);
        if (_self11 * _t15 + (_self22 * _t16 + _t43) > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp0 * _t31);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp0 * _t51);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp0 * _t52);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t62));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp3 * _t49);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp3 * _t50);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t49);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _t27);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp1 * _t51);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t50);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp2 * _t27);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp2 * _t52);
                }
            }
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toRigid_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.toRigid_degenerate_unsafe(dest, destOffset, src, srcOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    public static java.lang.foreign.MemorySegment toRigid_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.toRigid_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toRigid_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toRigid_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp0 * _t170);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp0 * _t189);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp0 * _t190);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t196));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp3 * _t187);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp3 * _t188);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t187);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _t172);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp1 * _t189);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t188);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp2 * _t172);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp2 * _t190);
                }
            }
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        return dest;
    }

    /** {@code toRigid_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toRigid_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp0 * _t170);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp0 * _t189);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp0 * _t190);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t196));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp3 * _t187);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp3 * _t188);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t187);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _t172);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp1 * _t189);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t188);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp2 * _t172);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sp2 * _t190);
                }
            }
        }
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toTransform_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.toTransform_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toTransform_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t12 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        return toTransform_api_fma_s3f983bc6_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
    }

    /** Piece 2 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_fma_s3f983bc6_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t14) {
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t12);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        double _t19 = _self10 * _t17;
        double _t20 = _self22 * _t16;
        double _t21 = _self12 * _t16;
        double _t22 = _self20 * _t17;
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = java.lang.Math.fma(java.lang.Math.fma(-_t19, _t20, _t21 * _t22), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t19, _t24, -(_t25 * _t22)), _self02 * _t16, java.lang.Math.fma(_t25, _t20, -(_t21 * _t24)) * _t27));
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
        return toTransform_api_fma_s3f983bc6_2(dest, destOffset, _self11, _self22, _t0, _t1, _t12, _t13, _t15, _t16, _t18, _t20, _t25, java.lang.Math.fma(_self12, _t16, _t24), java.lang.Math.fma(_self21, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, 1.0 + _t44, 1.0 - _t44, java.lang.Math.fma(_self01, _t15, _t45), java.lang.Math.fma(_self02, _t16, _t46), java.lang.Math.fma(_self02, _t16, -_t46), java.lang.Math.fma(-_self01, _t15, _t45));
    }

    /** Piece 3 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_fma_s3f983bc6_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self11, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t47, double _t48, double _t50, double _t51, double _t52, double _t53) {
        double _t58 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t44));
        double _t59 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t47));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t59);
        double _t61 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t48));
        double _t62 = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t48));
        double _t63 = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        return toTransform_api_fma_s3f983bc6_3(dest, destOffset, _t12, _t13, _t18, _t20, _t25, _t28, _t32, _t33, _t43, _t44, _t50, _t51, _t52, _t53, _t58, _t59, _sp0, _t61, _t62, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 4 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_fma_s3f983bc6_3(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _sp1, double _sp2, double _sp3) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t43 < 0.0 ? -_t18 : _t18);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.sqrt(_t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 72L, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** {@code toTransform_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t12 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        return toTransform_api_mulAdd_s560b0485_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, _self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
    }

    /** Piece 2 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_mulAdd_s560b0485_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t14) {
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsSegment.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t12);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        double _t19 = _self10 * _t17;
        double _t20 = _self22 * _t16;
        double _t21 = _self12 * _t16;
        double _t22 = _self20 * _t17;
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = (_t21 * _t22 - _t19 * _t20) * (_self01 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_self02 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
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
        return toTransform_api_mulAdd_s560b0485_2(dest, destOffset, _self11, _self22, _t0, _t1, _t12, _t13, _t15, _t16, _t18, _t20, _t25, _self12 * _t16 + _t24, _self21 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, 1.0 + _t44, 1.0 - _t44, _self01 * _t15 + _t45, _self02 * _t16 + _t46, _self02 * _t16 - _t46, _t45 - _self01 * _t15, _self11 * _t15 + (_self22 * _t16 + _t44));
    }

    /** Piece 3 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_mulAdd_s560b0485_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self11, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t47, double _t48, double _t50, double _t51, double _t52, double _t53, double _t58) {
        double _t59 = _self11 * _t15 + (_self22 * _t16 + _t47);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t59);
        double _t61 = _self11 * _t15 + (_t1 * _t16 + _t48);
        double _t62 = _self22 * _t16 + (_t0 * _t15 + _t48);
        double _t63 = _t0 * _t15 + (_t1 * _t16 + _t47);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        return toTransform_api_mulAdd_s560b0485_3(dest, destOffset, _t12, _t13, _t18, _t20, _t25, _t28, _t32, _t33, _t43, _t44, _t50, _t51, _t52, _t53, _t58, _t59, _sp0, _t61, _t62, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t63));
    }

    /** Piece 4 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_api_mulAdd_s560b0485_3(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _sp1, double _sp2, double _sp3) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t43 < 0.0 ? -_t18 : _t18);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.sqrt(_t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 72L, java.lang.Math.sqrt(_t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment toTransform_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.toTransform_degenerate_unsafe(dest, destOffset, src, srcOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    public static java.lang.foreign.MemorySegment toTransform_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.toTransform_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment toTransform_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t184 < 0.0 ? -_t50 : _t50);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 72L, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    /** {@code toTransform_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment toTransform_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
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
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t184 < 0.0 ? -_t50 : _t50);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 72L, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeRotation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.decomposeRotation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeRotation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeRotation_api_fma(dest, destOffset, src, srcOffset);
        return decomposeRotation_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeRotation_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeRotation_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        double _t14 = _self00 * _t9;
        double _t15 = _self10 * _t9;
        double _t16 = _self20 * _t9;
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
        double _t44 = _t38 * _t32;
        double _t51 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t43));
        double _t52 = java.lang.Math.fma(_t15, _t44, -(_t16 * _t42));
        double _t53 = java.lang.Math.fma(_t16, _t43, -(_t14 * _t44));
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L), _t51, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L), _t52, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L) * _t53)) < 0.0) {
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
        double _t61 = _t43 + _t58;
        double _t62 = _t58 - _t43;
        double _t66 = _t44 - _t64;
        double _t69 = _t44 + _t64;
        double _t71 = _t59 + _t65;
        double _t72 = _t65 - _t59;
        double _t73 = _t60 + _t63;
        double _t77 = 1.0 + _t73;
        double _t78 = 1.0 + (_t57 - (_t42 + _t63));
        double _t79 = 1.0 + (_t42 - (_t57 + _t63));
        double _t80 = 1.0 + (_t63 - _t60);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t77);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t79);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t80);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t78);
        if (_t73 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t66);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t72);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t62);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t61);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t71);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t61);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t69);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t72);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t71);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t69);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    /** {@code decomposeRotation_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeRotation_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        double _t14 = _self00 * _t9;
        double _t15 = _self10 * _t9;
        double _t16 = _self20 * _t9;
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
        double _t44 = _t38 * _t32;
        double _t51 = _t14 * _t42 - _t15 * _t43;
        double _t52 = _t15 * _t44 - _t16 * _t42;
        double _t53 = _t16 * _t43 - _t14 * _t44;
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L) * _t51 + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L) * _t52 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L) * _t53) < 0.0) {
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
        double _t61 = _t43 + _t58;
        double _t62 = _t58 - _t43;
        double _t66 = _t44 - _t64;
        double _t69 = _t44 + _t64;
        double _t71 = _t59 + _t65;
        double _t72 = _t65 - _t59;
        double _t73 = _t60 + _t63;
        double _t77 = 1.0 + _t73;
        double _t78 = 1.0 + (_t57 - (_t42 + _t63));
        double _t79 = 1.0 + (_t42 - (_t57 + _t63));
        double _t80 = 1.0 + (_t63 - _t60);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t77);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t79);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t80);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t78);
        if (_t73 > 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _t66);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _t72);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _t62);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp3 * _t61);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp3 * _t71);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp1 * _t61);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp1 * _t69);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _t72);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp2 * _t71);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp2 * _t69);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeScale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.decomposeScale_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeScale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeScale_api_fma(dest, destOffset, src, srcOffset);
        return decomposeScale_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeScale_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t1 = -_self20;
        double _t2 = -_self00;
        double _t7 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t10 = java.lang.Math.sqrt(_t7);
        double _t13 = _t7 != 0.0 ? 1.0 / _t10 : 0.0;
        double _t22 = _t13 * _t13;
        double _t24 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11)) * _t22;
        return decomposeScale_api_fma_scc58aeb6_1(dest, destOffset, _self00, _self10, _self20, _self11, _self02, _self12, _self22, -_self10, _t1, _t2, _t10, _self00 * _t13, _self10 * _t13, _self20 * _t13, _t22, _t24, java.lang.Math.fma(_t1, _t24, _self21), java.lang.Math.fma(_t2, _t24, _self01));
    }

    /** Piece 2 of {@code decomposeScale_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_fma_scc58aeb6_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self11, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t24, double _t28, double _t29) {
        double _t30 = java.lang.Math.fma(_t0, _t24, _self11);
        double _t33 = -java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        double _t37 = java.lang.Math.fma(_t33, _t20, _self22);
        double _t38 = java.lang.Math.fma(_t33, _t18, _self02);
        double _t39 = java.lang.Math.fma(_t33, _t19, _self12);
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
        return decomposeScale_api_fma_scc58aeb6_2(dest, destOffset, _self02, _self12, _self22, _t10, _t18, _t19, _t20, _t53, _t60, _t61, _t62, java.lang.Math.fma(_t66, _t62, _t37), java.lang.Math.fma(_t66, _t61, _t38), java.lang.Math.fma(_t66, _t60, _t39));
    }

    /** Piece 3 of {@code decomposeScale_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_fma_scc58aeb6_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22, double _t10, double _t18, double _t19, double _t20, double _t53, double _t60, double _t61, double _t62, double _t70, double _t71, double _t72) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t61)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t62, -(_t20 * _t60)), _self12 * java.lang.Math.fma(_t20, _t61, -(_t18 * _t62)))) < 0.0 ? -_t10 : _t10);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t53);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, _t72 * _t72))));
        return dest;
    }

    /** {@code decomposeScale_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = -_self10;
        double _t1 = -_self20;
        double _t2 = -_self00;
        double _t7 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t10 = java.lang.Math.sqrt(_t7);
        double _t13 = _t7 != 0.0 ? 1.0 / _t10 : 0.0;
        double _t22 = _t13 * _t13;
        double _t24 = (_self20 * _self21 + (_self00 * _self01 + _self10 * _self11)) * _t22;
        return decomposeScale_api_mulAdd_sbd9016b5_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _self00 * _t13, _self10 * _t13, _self20 * _t13, _t22, _t1 * _t24 + _self21, _t2 * _t24 + _self01, _t0 * _t24 + _self11);
    }

    /** Piece 2 of {@code decomposeScale_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_mulAdd_sbd9016b5_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30) {
        double _t33 = -(_self22 * _t20 + (_self02 * _t18 + _self12 * _t19));
        double _t37 = _t33 * _t20 + _self22;
        double _t38 = _t33 * _t18 + _self02;
        double _t39 = _t33 * _t19 + _self12;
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self22 * (_t18 * _t60 - _t19 * _t61) + (_self02 * (_t19 * _t62 - _t20 * _t60) + _self12 * (_t20 * _t61 - _t18 * _t62)) < 0.0 ? -_t10 : _t10);
        return decomposeScale_api_mulAdd_sbd9016b5_2(dest, destOffset, _t53, _t66 * _t62 + _t37, _t66 * _t61 + _t38, _t66 * _t60 + _t39);
    }

    /** Piece 3 of {@code decomposeScale_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeScale_api_mulAdd_sbd9016b5_2(java.lang.foreign.MemorySegment dest, long destOffset, double _t53, double _t70, double _t71, double _t72) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t53);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + _t72 * _t72)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeScale_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        return Double3x3Ops.decomposeScale(dest, destOffset, src, srcOffset);
    }

    public static java.lang.foreign.MemorySegment decomposeSkew_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.decomposeSkew_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment decomposeSkew_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSkew_api_fma(dest, destOffset, src, srcOffset);
        return decomposeSkew_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeSkew_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t8 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11));
        double _t12 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        double _t22 = _t12 * _t12;
        double _t24 = _t8 * _t22;
        return decomposeSkew_api_fma_sf3d9630e_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _self20 * _t12, _self00 * _t12, _self10 * _t12, _t8 * _t12, _t22, java.lang.Math.fma(_t0, _t24, _self21), java.lang.Math.fma(_t1, _t24, _self01), java.lang.Math.fma(_t2, _t24, _self11));
    }

    /** Piece 2 of {@code decomposeSkew_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_fma_sf3d9630e_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30) {
        double _t32 = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        double _t36 = java.lang.Math.fma(-_t32, _t17, _self22);
        double _t37 = java.lang.Math.fma(-_t32, _t18, _self02);
        double _t38 = java.lang.Math.fma(-_t32, _t19, _self12);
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
        return decomposeSkew_api_fma_sf3d9630e_2(dest, destOffset, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t79, _t79, _t80 * _t80))));
    }

    /** Piece 3 of {@code decomposeSkew_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_fma_sf3d9630e_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t59)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t58, -(_t17 * _t60)), _self12 * java.lang.Math.fma(_t17, _t59, -(_t18 * _t58)))) < 0.0) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t85 * -_t32);
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t54 * -_t21);
        } else {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t85 * _t32);
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t54 * _t21);
        }
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t73 * _t85);
        return dest;
    }

    /** {@code decomposeSkew_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t8 = _self20 * _self21 + (_self00 * _self01 + _self10 * _self11);
        double _t12 = 1.0 / java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        double _t22 = _t12 * _t12;
        double _t24 = _t8 * _t22;
        return decomposeSkew_api_mulAdd_s74e2436d_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _self20 * _t12, _self00 * _t12, _self10 * _t12, _t8 * _t12, _t22, _t0 * _t24 + _self21, _t1 * _t24 + _self01, _t2 * _t24 + _self11);
    }

    /** Piece 2 of {@code decomposeSkew_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_mulAdd_s74e2436d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30) {
        double _t32 = _self22 * _t17 + (_self02 * _t18 + _self12 * _t19);
        double _t36 = _self22 - _t32 * _t17;
        double _t37 = _self02 - _t32 * _t18;
        double _t38 = _self12 - _t32 * _t19;
        double _t41 = (_self20 * _t28 + (_self00 * _t29 + _self10 * _t30)) * _t22;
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
        return decomposeSkew_api_mulAdd_s74e2436d_2(dest, destOffset, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(_t78 * _t78 + (_t79 * _t79 + _t80 * _t80)));
    }

    /** Piece 3 of {@code decomposeSkew_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment decomposeSkew_api_mulAdd_s74e2436d_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (_self22 * (_t18 * _t60 - _t19 * _t59) + (_self02 * (_t19 * _t58 - _t17 * _t60) + _self12 * (_t17 * _t59 - _t18 * _t58)) < 0.0) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t85 * -_t32);
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t54 * -_t21);
        } else {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t85 * _t32);
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t54 * _t21);
        }
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t73 * _t85);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeIdentity_unsafe(java.lang.foreign.MemorySegment dest, long destOffset) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeIdentity_unsafe(_destBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeIdentity_api(java.lang.foreign.MemorySegment dest, long destOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, java.lang.Math.fma(t, other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L) - _eself, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, t * (other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L) - _eself) + _eself);
            }
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment mul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _rightBase = right.address() + rightOffset;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mul_api_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mul_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@code mul_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mul_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return mul_api_fma_sc13e49cc_1(dest, destOffset, right, rightOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code mul_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mul_api_fma_sc13e49cc_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment right, long rightOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + _lo * 8L);
            double _eright1 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + (_lo + 1) * 8L);
            double _eright2 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21)));
        }
        return dest;
    }

    /** {@code mul_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mul_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return mul_api_mulAdd_s52eea597_1(dest, destOffset, right, rightOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code mul_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mul_api_mulAdd_s52eea597_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment right, long rightOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + _lo * 8L);
            double _eright1 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + (_lo + 1) * 8L);
            double _eright2 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulMat2x2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _rightBase = right.address() + rightOffset;
        Double3x3OpsKernelsAddress.mulMat2x2_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulMat2x2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_api_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x2_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@code mulMat2x2_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x2_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _right00 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset);
        double _right10 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 8L);
        double _right01 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 16L);
        double _right11 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 24L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        return mulMat2x2_api_fma_s2cd17dea_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right00, _right10, _right01, _right11);
    }

    /** Piece 2 of {@code mulMat2x2_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x2_api_fma_s2cd17dea_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right00, double _right10, double _right01, double _right11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code mulMat2x2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x2_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _right00 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset);
        double _right10 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 8L);
        double _right01 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 16L);
        double _right11 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 24L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _right00 * _self00 + _right10 * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _right00 * _self10 + _right10 * _self11);
        return mulMat2x2_api_mulAdd_s1270916d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right00, _right10, _right01, _right11);
    }

    /** Piece 2 of {@code mulMat2x2_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x2_api_mulAdd_s1270916d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right00, double _right10, double _right01, double _right11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _right00 * _self20 + _right10 * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _right01 * _self00 + _right11 * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _right01 * _self10 + _right11 * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _right01 * _self20 + _right11 * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulMat2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _rightBase = right.address() + rightOffset;
        Double3x3OpsKernelsAddress.mulMat2x3_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulMat2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_api_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@code mulMat2x3_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x3_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _right00 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset);
        double _right10 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 8L);
        double _right01 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 16L);
        double _right11 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 24L);
        double _right02 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 32L);
        double _right12 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 40L);
        return mulMat2x3_api_fma_s1aa3010d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right00, _right10, _right01, _right11, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x3_api_fma_s1aa3010d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right00, double _right10, double _right01, double _right11, double _right02, double _right12) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_right02, _self20, java.lang.Math.fma(_right12, _self21, _self22)));
        return dest;
    }

    /** {@code mulMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment right, long rightOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _right00 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset);
        double _right10 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 8L);
        double _right01 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 16L);
        double _right11 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 24L);
        double _right02 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 32L);
        double _right12 = right.get(_JAVA_DOUBLE_UNALIGNED, rightOffset + 40L);
        return mulMat2x3_api_mulAdd_s27b96504_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right00, _right10, _right01, _right11, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment mulMat2x3_api_mulAdd_s27b96504_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right00, double _right10, double _right01, double _right11, double _right02, double _right12) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _right00 * _self00 + _right10 * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _right00 * _self10 + _right10 * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _right00 * _self20 + _right10 * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _right01 * _self00 + _right11 * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _right01 * _self10 + _right11 * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _right01 * _self20 + _right11 * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _right02 * _self00 + (_right12 * _self01 + _self02));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _right02 * _self10 + (_right12 * _self11 + _self12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _right02 * _self20 + (_right12 * _self21 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMul_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMul_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code preMul_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMul_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        double _other02 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        return preMul_api_fma_s79ceae4d_1(dest, destOffset, src, srcOffset, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** Piece 2 of {@code preMul_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preMul_api_fma_s79ceae4d_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, java.lang.Math.fma(_other22, _eself2, java.lang.Math.fma(_other20, _eself0, _other21 * _eself1)));
        }
        return dest;
    }

    /** {@code preMul_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMul_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other20 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other21 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        double _other02 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 48L);
        double _other12 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 56L);
        double _other22 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 64L);
        return preMul_api_mulAdd_see9ba77c_1(dest, destOffset, src, srcOffset, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** Piece 2 of {@code preMul_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preMul_api_mulAdd_see9ba77c_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _other22 * _eself2 + (_other20 * _eself0 + _other21 * _eself1));
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulMat2x2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.preMulMat2x2_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulMat2x2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulMat2x2_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _other00 * _eself0 + _other01 * _eself1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _other10 * _eself0 + _other11 * _eself1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulMat2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.preMulMat2x3_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulMat2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code preMulMat2x3_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulMat2x3_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other02 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other12 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulMat2x3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _other00 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _other10 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _other01 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 16L);
        double _other11 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 24L);
        double _other02 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 32L);
        double _other12 = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 40L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L);
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double weight) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double3x3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _otherBase, weight);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double weight) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, java.lang.Math.fma(weight, other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L)));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, weight * other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + _i * 8L) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
            }
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment makeOuterProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, colX, colY, colZ, rowX, rowY, rowZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeOuterProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, colX * rowX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, colY * rowX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, colZ * rowX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, colX * rowY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, colY * rowY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, colZ * rowY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, colX * rowZ);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, colY * rowZ);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, colZ * rowZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeOuterProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment col, long colOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        long _destBase = dest.address() + destOffset;
        long _colBase = col.address() + colOffset;
        long _rowBase = row.address() + rowOffset;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, _colBase, _rowBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeOuterProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment col, long colOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _colx = col.get(_JAVA_DOUBLE_UNALIGNED, colOffset);
        double _coly = col.get(_JAVA_DOUBLE_UNALIGNED, colOffset + 8L);
        double _colz = col.get(_JAVA_DOUBLE_UNALIGNED, colOffset + 16L);
        double _rowx = row.get(_JAVA_DOUBLE_UNALIGNED, rowOffset);
        double _rowy = row.get(_JAVA_DOUBLE_UNALIGNED, rowOffset + 8L);
        double _rowz = row.get(_JAVA_DOUBLE_UNALIGNED, rowOffset + 16L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _colx * _rowx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _coly * _rowx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _colz * _rowx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _colx * _rowy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _coly * _rowy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _colz * _rowy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _colx * _rowz);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _coly * _rowz);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _colz * _rowz);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return lookAlong_lh_api_fma_sa9a468f0_1(dest, destOffset, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20)));
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_sa9a468f0_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        return lookAlong_lh_api_fma_sa9a468f0_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_sa9a468f0_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return lookAlong_lh_api_mulAdd_s38f9c5c1_1(dest, destOffset, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t19 * _t19 + (_t18 * _t18 + _t20 * _t20));
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s38f9c5c1_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        return lookAlong_lh_api_mulAdd_s38f9c5c1_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s38f9c5c1_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_s8afa0b96_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_s8afa0b96_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_s8afa0b96_1(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_s8afa0b96_2(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_sf8d2b8f7_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_sf8d2b8f7_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_sf8d2b8f7_1(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_sf8d2b8f7_2(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return lookAlong_lh_api_fma_s10d093be_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry)));
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_s10d093be_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        return lookAlong_lh_api_fma_s10d093be_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t35, java.lang.Math.fma(_t14, _t26, -(_t12 * _t27)), java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_s10d093be_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return lookAlong_lh_api_mulAdd_s6c5cea49_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirz * _dirz + (_dirx * _dirx + _diry * _diry));
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s6c5cea49_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        return lookAlong_lh_api_mulAdd_s6c5cea49_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t14 * _t26 - _t12 * _t27, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s6c5cea49_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        return lookAlong_rh_api_fma_sda371304_3(dest, destOffset, src, srcOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_sda371304_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_sda371304_2(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** Piece 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_sda371304_3(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21) {
        double _t0 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_sda371304_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_sda371304_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        return lookAlong_rh_api_mulAdd_s8f09fa97_3(dest, destOffset, src, srcOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_s8f09fa97_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_s8f09fa97_2(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    /** Piece 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_s8f09fa97_3(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21) {
        double _t0 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_s8f09fa97_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_s8f09fa97_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_api_fma_sfa121c93_1(dest, destOffset, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, detCold(upY, upZ, dirY, dirZ) * _t11, detCold(upX, upY, dirX, dirY) * _t11, detCold(upZ, upX, dirZ, dirX) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_sfa121c93_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        return lookAlong_lh_api_fma_sfa121c93_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_sfa121c93_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return lookAlong_lh_api_mulAdd_s52737562_1(dest, destOffset, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t19 * _t19 + (_t18 * _t18 + _t20 * _t20));
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s52737562_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        return lookAlong_lh_api_mulAdd_s52737562_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_s52737562_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double3x3OpsKernelsSegment.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_s2549f32d_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_s2549f32d_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_s2549f32d_1(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_s2549f32d_2(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _t0 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_s78beb664_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_s78beb664_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_s78beb664_1(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_s78beb664_2(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return lookAlong_lh_api_fma_s83113fc5_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry)));
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_s83113fc5_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        return lookAlong_lh_api_fma_s83113fc5_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t35, java.lang.Math.fma(_t14, _t26, -(_t12 * _t27)), java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_fma_s83113fc5_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return lookAlong_lh_api_mulAdd_se851ae9a_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirz * _dirz + (_dirx * _dirx + _diry * _diry));
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_se851ae9a_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        return lookAlong_lh_api_mulAdd_se851ae9a_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t14 * _t26 - _t12 * _t27, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_lh_api_mulAdd_se851ae9a_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        return lookAlong_rh_api_fma_sace4e787_3(dest, destOffset, src, srcOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_sace4e787_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_sace4e787_2(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** Piece 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_fma_sace4e787_3(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21) {
        double _t0 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_sace4e787_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_sace4e787_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        return lookAlong_rh_api_mulAdd_sd8f2de04_3(dest, destOffset, src, srcOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_sd8f2de04_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_sd8f2de04_2(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    /** Piece 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment lookAlong_rh_api_mulAdd_sd8f2de04_3(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21) {
        double _t0 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t1 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t2 = -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_sd8f2de04_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_sd8f2de04_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    public static java.lang.foreign.MemorySegment makeFromDualQuat_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeFromDualQuat_unsafe(_destBase, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeFromDualQuat_api(java.lang.foreign.MemorySegment dest, long destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_api_mulAdd(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        double _t0 = -dqRY;
        double _t2 = -dqRX;
        double _t3 = dqRY + dqRY;
        double _t4 = dqRZ + dqRZ;
        double _t5 = dqRX + dqRX;
        double _t6 = dqRW * _t4;
        double _t7 = dqRW * _t3;
        double _t8 = dqRW * _t5;
        double _t9 = java.lang.Math.fma(-dqRZ, _t4, 1.0);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(dqRY, _t5, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(dqRZ, _t5, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(dqRY, _t5, -_t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(dqRZ, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(dqRZ, _t5, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(dqRZ, _t3, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeOrtho_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double left, double right, double bottom, double top) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeOrtho_unsafe(_destBase, left, right, bottom, top);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeOrtho_api(java.lang.foreign.MemorySegment dest, long destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0_inv + _t0_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t1_inv + _t1_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, -(left + right) * _t0_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -(bottom + top) * _t1_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotation_unsafe(_destBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotation_api(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_api_mulAdd(dest, destOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t13 = java.lang.Math.fma(-axisY, _t0, axisY);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(axisX, _t12, _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(axisY, _t12, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(axisZ, _t12, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(axisY, _t12, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(axisY, _t13, _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(axisZ, _t13, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(axisZ, _t12, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(axisZ, _t13, -_t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = axisX * (1 - _t0);
        double _t13 = axisY * (1 - _t0);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, axisX * _t12 + _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, axisY * _t12 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, axisZ * _t12 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, axisY * _t12 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, axisY * _t13 + _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, axisZ * _t13 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, axisZ * _t12 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, axisZ * _t13 - _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, axisZ * (axisZ * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _axisBase = axis.address() + axisOffset;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, _axisBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_api_fma(dest, destOffset, axis, axisOffset, angle);
        return makeRotationAxis_api_mulAdd(dest, destOffset, axis, axisOffset, angle);
    }

    /** {@code makeRotationAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationAxis_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t13 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_axisx, _t12, _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_axisy, _t12, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_axisz, _t12, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_axisy, _t12, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_axisy, _t13, _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_axisz, _t13, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_axisz, _t12, _t8));
        return makeRotationAxis_api_fma_sba8c7b12_1(dest, destOffset, _t0, _axisz, _t9, _t13);
    }

    /** Piece 2 of {@code makeRotationAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationAxis_api_fma_sba8c7b12_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _axisz, double _t9, double _t13) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_axisz, _t13, -_t9));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = _axisx * (1 - _t0);
        double _t13 = _axisy * (1 - _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _axisx * _t12 + _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _axisy * _t12 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _axisz * _t12 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _axisy * _t12 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _axisy * _t13 + _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _axisz * _t13 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _axisz * _t12 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _axisz * _t13 - _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _axisz * (_axisz * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        return makeRotationLookAlong_lh_api_fma_s729d0333_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma_s729d0333_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t28 - _t13 * _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t28);
        return makeRotationLookAlong_lh_api_mulAdd_sf791f3c4_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd_sf791f3c4_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t14 * _t27 - _t12 * _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        return makeRotationLookAlong_rh_api_fma_s6d8e0d7d_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma_s6d8e0d7d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t27 - _t13 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t14 * _t28 - _t12 * _t26);
        return makeRotationLookAlong_rh_api_mulAdd_sa9341b66_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd_sa9341b66_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t13 * _t26 - _t14 * _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_lh_api_fma_sa7bf1d3b_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma_sa7bf1d3b_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_lh_api_mulAdd_sa2237a3a_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd_sa2237a3a_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t28 - _t13 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t14 * _t27 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_rh_api_fma_s92d845d_1(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma_s92d845d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_rh_api_mulAdd_s2b733054_1(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd_s2b733054_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t27 - _t13 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t14 * _t28 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t13 * _t26 - _t14 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        return makeRotationLookAlong_lh_api_fma_sf82a420_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma_sf82a420_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t28 - _t13 * _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t28);
        return makeRotationLookAlong_lh_api_mulAdd_se3c75ec7_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd_se3c75ec7_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t14 * _t27 - _t12 * _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        return makeRotationLookAlong_rh_api_fma_s225ccefe_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma_s225ccefe_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t27 - _t13 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t14 * _t28 - _t12 * _t26);
        return makeRotationLookAlong_rh_api_mulAdd_sa13d65d_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd_sa13d65d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t13 * _t26 - _t14 * _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_lh_api_fma_s3388b758_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_fma_s3388b758_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_lh_api_mulAdd_s8401fa51_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_lh_api_mulAdd_s8401fa51_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t28 - _t13 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t14 * _t27 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && dir.isNative() && up.isNative()) return Double3x3OpsKernelsSegment.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_rh_api_fma_s182d0d5e_1(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_fma_s182d0d5e_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationLookAlong_rh_api_mulAdd_s83dd63b7_1(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationLookAlong_rh_api_mulAdd_s83dd63b7_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t12 * _t27 - _t13 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t14 * _t28 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_t13);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t13 * _t26 - _t14 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_t12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationQuat_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double qX, double qY, double qZ, double qW) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, qX, qY, qZ, qW);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationQuat_api(java.lang.foreign.MemorySegment dest, long destOffset, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_api_mulAdd(dest, destOffset, qX, qY, qZ, qW);
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = java.lang.Math.fma(-qZ, _t4, 1.0);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(qY, _t5, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(qZ, _t5, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(qY, _t5, -_t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(qZ, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(qZ, _t5, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(qZ, _t3, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationQuat_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = 1.0 - qZ * _t4;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t3 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, qY * _t5 + _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, qZ * _t5 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, qY * _t5 - _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t2 * _t5 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, qZ * _t3 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, qZ * _t5 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, qZ * _t3 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationQuat_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment q, long qOffset) {
        long _destBase = dest.address() + destOffset;
        long _qBase = q.address() + qOffset;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, _qBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationQuat_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment q, long qOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_api_fma(dest, destOffset, q, qOffset);
        return makeRotationQuat_api_mulAdd(dest, destOffset, q, qOffset);
    }

    /** {@code makeRotationQuat_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationQuat_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment q, long qOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _qx = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset);
        double _qy = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 8L);
        double _qz = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 16L);
        double _qw = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 24L);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = java.lang.Math.fma(-_qz, _t4, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_qy, _t5, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_qz, _t5, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_qy, _t5, -_t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_qz, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_qz, _t5, _t7));
        return makeRotationQuat_api_fma_s30468784_1(dest, destOffset, _qz, _t0, _t2, _t3, _t5, _t8);
    }

    /** Piece 2 of {@code makeRotationQuat_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationQuat_api_fma_s30468784_1(java.lang.foreign.MemorySegment dest, long destOffset, double _qz, double _t0, double _t2, double _t3, double _t5, double _t8) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_qz, _t3, -_t8));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationQuat_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment q, long qOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _qx = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset);
        double _qy = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 8L);
        double _qz = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 16L);
        double _qw = q.get(_JAVA_DOUBLE_UNALIGNED, qOffset + 24L);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = 1.0 - _qz * _t4;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t3 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _qy * _t5 + _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _qz * _t5 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _qy * _t5 - _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t2 * _t5 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _qz * _t3 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _qz * _t5 + _t7);
        return makeRotationQuat_api_mulAdd_s659eae53_1(dest, destOffset, _qz, _t0, _t2, _t3, _t5, _t8);
    }

    /** Piece 2 of {@code makeRotationQuat_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationQuat_api_mulAdd_s659eae53_1(java.lang.foreign.MemorySegment dest, long destOffset, double _qz, double _t0, double _t2, double _t3, double _t5, double _t8) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _qz * _t3 - _t8);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_api_fma_s78d14fe6_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma_s78d14fe6_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t12 * _t27 - _t13 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_api_mulAdd_sde10d52f_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd_sde10d52f_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t14 * _t28 - _t12 * _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationTowards_api_fma_s61ea3dd4_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma_s61ea3dd4_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationTowards_api_mulAdd_s2dc3932f_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd_s2dc3932f_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t12 * _t27 - _t13 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t14 * _t28 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_api_fma_s3f272add_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma_s3f272add_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t12 * _t27 - _t13 * _t28);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_api_mulAdd_sf542f3cc_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd_sf542f3cc_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t14 * _t28 - _t12 * _t26);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationTowards_api_fma_s9972d137_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_fma_s9972d137_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t26);
        return makeRotationTowards_api_mulAdd_s802131cc_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationTowards_api_mulAdd_s802131cc_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t12 * _t27 - _t13 * _t28);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t13 * _t26 - _t14 * _t27);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t14 * _t28 - _t12 * _t26);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t14);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t13);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationX_unsafe(_destBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationX_api(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationXYZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleY, double angleZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationXYZ_unsafe(_destBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationXYZ_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_api_mulAdd(dest, destOffset, angleX, angleY, angleZ);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t6, _t3, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t9, -_t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t2 * -_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t8, -_t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t7, _t3, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t4 * -_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationXYZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleY, double angleZ) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t6 * _t3 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t8 - _t9 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t2 * -_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t9 - _t8 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t7 * _t3 + _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t4 * -_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationXZY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleZ, double angleY) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationXZY_unsafe(_destBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationXZY_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_api_mulAdd(dest, destOffset, angleX, angleZ, angleY);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t6, _t2, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t4 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t5 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t3 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t7, _t2, _t6));
        return dest;
    }

    /** {@code makeRotationXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationXZY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleX, double angleZ, double angleY) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t6 * _t2 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t9 * _t2 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t4 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t5 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t3 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t8 * _t2 - _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t7 * _t2 + _t6);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationY_unsafe(_destBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationY_api(java.lang.foreign.MemorySegment dest, long destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationYXZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleX, double angleZ) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationYXZ_unsafe(_destBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationYXZ_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_api_mulAdd(dest, destOffset, angleY, angleX, angleZ);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t6, _t2, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t5 * _t4);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t7, _t2, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationYXZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleX, double angleZ) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t6 * _t2 + _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * _t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t9 * _t2 - _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t8 * _t2 - _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t5 * _t4);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t7 * _t2 + _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t0 * _t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t3);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationYZX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleZ, double angleX) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationYZX_unsafe(_destBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationYZX_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_api_mulAdd(dest, destOffset, angleY, angleZ, angleX);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t5 * -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t6, -_t3, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t2 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_t9, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t8, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t4 * -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_t7, -_t3, _t6));
        return dest;
    }

    /** {@code makeRotationYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationYZX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleY, double angleZ, double angleX) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t5 * -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t7 - _t6 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t2 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t9 * _t3 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t8 * _t3 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t4 * -_t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t6 - _t7 * _t3);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationZXY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleX, double angleY) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationZXY_unsafe(_destBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationZXY_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_api_mulAdd(dest, destOffset, angleZ, angleX, angleY);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t6, -_t2, _t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t9, _t2, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t0 * -_t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t1 * -_t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t5 * _t4);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t8, _t2, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t7, -_t2, _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationZXY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleX, double angleY) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t7 - _t6 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t9 * _t2 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _t0 * -_t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t1 * -_t5);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t5 * _t4);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t8 * _t2 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t6 - _t7 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t3);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationZYX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleY, double angleX) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeRotationZYX_unsafe(_destBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeRotationZYX_api(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_api_mulAdd(dest, destOffset, angleZ, angleY, angleX);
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t4 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_t6, _t3, -_t7));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_t9, _t3, _t8));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_t8, _t3, _t9));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_t7, _t3, -_t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment makeRotationZYX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, double angleZ, double angleY, double angleX) {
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
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t0 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t4 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _t6 * _t3 - _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _t9 * _t3 + _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _t2 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _t8 * _t3 + _t9);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _t7 * _t3 - _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _t5 * _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_api(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, vX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, vY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, v.get(_JAVA_DOUBLE_UNALIGNED, vOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _vy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double s) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeScaling_api(java.lang.foreign.MemorySegment dest, long destOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeTranslation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeTranslation_api(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, vX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, vY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeTranslation_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeTranslation_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, 0.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _vx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _vy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment ortho_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double left, double right, double bottom, double top) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.ortho_unsafe(_destBase, _srcBase, left, right, bottom, top);
        return dest;
    }

    public static java.lang.foreign.MemorySegment ortho_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho_api_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho_api_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment ortho_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double left, double right, double bottom, double top) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _self01);
        return ortho_api_fma_s8c36337c_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _sp1, _t0_inv * (left + right), _t1_inv * (bottom + top));
    }

    /** Piece 2 of {@code ortho_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment ortho_api_fma_s8c36337c_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _sp1, double _sp2, double _sp3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp1 * _self11);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self22)));
        return dest;
    }

    /** {@code ortho_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment ortho_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double left, double right, double bottom, double top) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sp0 * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sp0 * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sp0 * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sp1 * _self01);
        return ortho_api_mulAdd_scb9a651_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _sp1, _t0_inv * (left + right), _t1_inv * (bottom + top));
    }

    /** Piece 2 of {@code ortho_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment ortho_api_mulAdd_scb9a651_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _sp1, double _sp2, double _sp3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sp1 * _self11);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sp1 * _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 - _self00 * _sp2 - _self01 * _sp3);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 - _self10 * _sp2 - _self11 * _sp3);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preRotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_api_fma(dest, destOffset, src, srcOffset, angle);
        return preRotate_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code preRotate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        return preRotate_api_fma_s4a3a524b_1(dest, destOffset, _t0, _t1, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotate_api_fma_s4a3a524b_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preRotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 - _self10 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self00 * _t1 + _self10 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 - _self11 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self01 * _t1 + _self11 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        return preRotate_api_mulAdd_sa27b1fa_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotate_api_mulAdd_sa27b1fa_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t0 - _self12 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self02 * _t1 + _self12 * _t0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_api_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return preRotateAround_api_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code preRotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        return preRotateAround_api_fma_s1a6ee7e1_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1)));
    }

    /** Piece 2 of {@code preRotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_fma_s1a6ee7e1_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preRotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        return preRotateAround_api_mulAdd_sf8fce8b6_1(dest, destOffset, _t0, _t1, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_mulAdd_sf8fce8b6_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return preRotateAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code preRotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        return preRotateAround_api_fma_s6dc57443_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code preRotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_fma_s6dc57443_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preRotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = _pivotx * _t9 + _pivoty * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        return preRotateAround_api_mulAdd_s94a5bc62_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _pivoty * _t9 - _pivotx * _t1);
    }

    /** Piece 2 of {@code preRotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAround_api_mulAdd_s94a5bc62_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_api_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return preRotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code preRotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return preRotateAxis_api_fma_se97396b7_1(dest, destOffset, axisY, axisZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t9, _t10, _t14, _t15, java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10));
    }

    /** Piece 2 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma_se97396b7_1(java.lang.foreign.MemorySegment dest, long destOffset, double axisY, double axisZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        double _t23 = java.lang.Math.fma(axisY, _t14, -_t9);
        double _t24 = java.lang.Math.fma(axisZ, _t15, -_t10);
        double _t25 = java.lang.Math.fma(axisZ, _t14, -_t8);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        return preRotateAxis_api_fma_se97396b7_2(dest, destOffset, _self02, _self12, _self22, _t18, _t19, _t21, _t22, _t24, _t25);
    }

    /** Piece 3 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma_se97396b7_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22, double _t18, double _t19, double _t21, double _t22, double _t24, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        return preRotateAxis_api_mulAdd_sd016055c_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, axisX * _t14 + _t0, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, axisZ * _t14 + _t8, axisY * _t14 + _t9, axisZ * _t15 + _t10, axisY * _t14 - _t9, axisZ * _t15 - _t10, axisZ * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_mulAdd_sd016055c_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _axisBase = axis.address() + axisOffset;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_api_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return preRotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code preRotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_api_fma_s2a793601_1(dest, destOffset, _t0, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisy * _t1, _axisz * _t1, _axisx * _t1, _t14, _t15, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0));
    }

    /** Piece 2 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma_s2a793601_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18) {
        double _t19 = java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0);
        double _t20 = java.lang.Math.fma(_axisz, _t14, _t8);
        double _t21 = java.lang.Math.fma(_axisy, _t14, _t9);
        double _t22 = java.lang.Math.fma(_axisz, _t15, _t10);
        double _t23 = java.lang.Math.fma(_axisy, _t14, -_t9);
        double _t24 = java.lang.Math.fma(_axisz, _t15, -_t10);
        double _t25 = java.lang.Math.fma(_axisz, _t14, -_t8);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        return preRotateAxis_api_fma_s2a793601_2(dest, destOffset, _self01, _self11, _self21, _self02, _self12, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t24, _t25);
    }

    /** Piece 3 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_fma_s2a793601_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return preRotateAxis_api_mulAdd_s18cc34e4_1(dest, destOffset, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisy * _t1, _axisz * _t1, _axisx * _t1, _t14, _t15, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0);
    }

    /** Piece 2 of {@code preRotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_mulAdd_s18cc34e4_1(java.lang.foreign.MemorySegment dest, long destOffset, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19) {
        double _t20 = _axisz * _t14 + _t8;
        double _t21 = _axisy * _t14 + _t9;
        double _t22 = _axisz * _t15 + _t10;
        double _t23 = _axisy * _t14 - _t9;
        double _t24 = _axisz * _t15 - _t10;
        double _t25 = _axisz * _t14 - _t8;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        return preRotateAxis_api_mulAdd_s18cc34e4_2(dest, destOffset, _self02, _self12, _self22, _t18, _t19, _t21, _t22, _t24, _t25);
    }

    /** Piece 3 of {@code preRotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateAxis_api_mulAdd_s18cc34e4_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22, double _t18, double _t19, double _t21, double _t22, double _t24, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preRotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_api_fma(dest, destOffset, src, srcOffset, angle);
        return preRotateX_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code preRotateX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateX_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t0, -(_self20 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self10, _t1, _self20 * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self11, _t0, -(_self21 * _t1)));
        return preRotateX_api_fma_s3209890d_1(dest, destOffset, _t0, _t1, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotateX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateX_api_fma_s3209890d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self11, _t1, _self21 * _t0));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t0, -(_self22 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self12, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code preRotateX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t0 - _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self10 * _t1 + _self20 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _t0 - _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self11 * _t1 + _self21 * _t0);
        return preRotateX_api_mulAdd_sef41482c_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotateX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateX_api_mulAdd_sef41482c_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t0 - _self22 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self12 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preRotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preRotateY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_api_fma(dest, destOffset, src, srcOffset, angle);
        return preRotateY_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code preRotateY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateY_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, _self20 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t0, -(_self00 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, _self21 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        return preRotateY_api_fma_sbd84665c_1(dest, destOffset, _t0, _t1, _self01, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotateY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateY_api_fma_sbd84665c_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self01, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t0, -(_self01 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t0, _self22 * _t1));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t0, -(_self02 * _t1)));
        return dest;
    }

    /** {@code preRotateY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 + _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t0 - _self00 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 + _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t0 - _self01 * _t1);
        return preRotateY_api_mulAdd_s354b6783_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code preRotateY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preRotateY_api_mulAdd_s354b6783_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t0 + _self22 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t0 - _self02 * _t1);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L) * vX);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eself1 * vY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L) * _vx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eself1 * _vy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, s * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, s * _eself1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@code preScaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(s, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _self20 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(s, _self01, _self21 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(s, _self11, _self21 * _t2));
        return preScaleAround_api_fma_sb2d7a504_1(dest, destOffset, s, _self21, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma_sb2d7a504_1(java.lang.foreign.MemorySegment dest, long destOffset, double s, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10 + _self20 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01 + _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11 + _self21 * _t2);
        return preScaleAround_api_mulAdd_s38dc77cd_1(dest, destOffset, s, _self21, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd_s38dc77cd_1(java.lang.foreign.MemorySegment dest, long destOffset, double s, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, s * _self02 + _self22 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, s * _self12 + _self22 * _t2);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@code preScaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * _t0;
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(s, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _self20 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(s, _self01, _self21 * _t1));
        return preScaleAround_api_fma_sbe2f5c68_1(dest, destOffset, s, _self11, _self21, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma_sbe2f5c68_1(java.lang.foreign.MemorySegment dest, long destOffset, double s, double _self11, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(s, _self11, _self21 * _t2));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * _t0;
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10 + _self20 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01 + _self21 * _t1);
        return preScaleAround_api_mulAdd_s4f38c897_1(dest, destOffset, s, _self11, _self21, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd_s4f38c897_1(java.lang.foreign.MemorySegment dest, long destOffset, double s, double _self11, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11 + _self21 * _t2);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, s * _self02 + _self22 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, s * _self12 + _self22 * _t2);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_fma(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@code preScaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(sX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _self20 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(sY, _self10, _self20 * _t3));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(sX, _self01, _self21 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(sY, _self11, _self21 * _t3));
        return preScaleAround_api_fma_sf397864f_1(dest, destOffset, sX, sY, _self21, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma_sf397864f_1(java.lang.foreign.MemorySegment dest, long destOffset, double sX, double sY, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(sX, _self02, _self22 * _t2));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(sY, _self12, _self22 * _t3));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, sX * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _self20 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, sY * _self10 + _self20 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, sX * _self01 + _self21 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, sY * _self11 + _self21 * _t3);
        return preScaleAround_api_mulAdd_s1888305e_1(dest, destOffset, sX, sY, _self21, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd_s1888305e_1(java.lang.foreign.MemorySegment dest, long destOffset, double sX, double sY, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, sX * _self02 + _self22 * _t2);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, sY * _self12 + _self22 * _t3);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _sBase = s.address() + sOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preScaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code preScaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _sx = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset);
        double _sy = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset + 8L);
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_sx, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _self20 * _t2));
        return preScaleAround_api_fma_s8ce117c7_1(dest, destOffset, _sx, _sy, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t2, java.lang.Math.fma(-_pivoty, _sy, _pivoty));
    }

    /** Piece 2 of {@code preScaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_fma_s8ce117c7_1(java.lang.foreign.MemorySegment dest, long destOffset, double _sx, double _sy, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_sy, _self10, _self20 * _t3));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_sx, _self01, _self21 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_sy, _self11, _self21 * _t3));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_sx, _self02, _self22 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_sy, _self12, _self22 * _t3));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _sx = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset);
        double _sy = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * (1 - _sx);
        double _t3 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * (1 - _sy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sx * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _self20 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sy * _self10 + _self20 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        return preScaleAround_api_mulAdd_s17d1dcea_1(dest, destOffset, _sx, _sy, _self01, _self11, _self21, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment preScaleAround_api_mulAdd_s17d1dcea_1(java.lang.foreign.MemorySegment dest, long destOffset, double _sx, double _sy, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sx * _self01 + _self21 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sy * _self11 + _self21 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _sx * _self02 + _self22 * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _sy * _self12 + _self22 * _t3);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preTranslate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preTranslate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preTranslate_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_eself2, vX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_eself2, vY, _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preTranslate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preTranslate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _eself2 * vX + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eself2 * vY + _eself1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment preTranslate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preTranslate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preTranslate_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, java.lang.Math.fma(_eself2, _vx, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, java.lang.Math.fma(_eself2, _vy, _eself1));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preTranslate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preTranslate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 1) * 8L);
            double _eself2 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + (_lo + 2) * 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + _lo * 8L, _eself2 * _vx + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + _lo * 8L));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 1) * 8L, _eself2 * _vy + _eself1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotate_api_fma(dest, destOffset, src, srcOffset, angle);
        return rotate_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code rotate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        return rotate_api_fma_se173354a_1(dest, destOffset, _t0, _t1, _self10, _self20, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotate_api_fma_se173354a_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self10, double _self20, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    /** {@code rotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 + _self01 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t0 + _self11 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t0 + _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 - _self00 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _t0 - _self10 * _t1);
        return rotate_api_mulAdd_s6b751821_1(dest, destOffset, _t0, _t1, _self20, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotate_api_mulAdd_s6b751821_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self20, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t0 - _self20 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code rotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        return rotateAround_api_fma_s28f8e8a0_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(pivotX, _t9, pivotY * _t1), java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1)));
    }

    /** Piece 2 of {@code rotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_fma_s28f8e8a0_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 + _self01 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t0 + _self11 * _t1);
        return rotateAround_api_mulAdd_sc2809e21_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * _t9 + pivotY * _t1, pivotY * _t9 - pivotX * _t1);
    }

    /** Piece 2 of {@code rotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_mulAdd_sc2809e21_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t0 + _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 - _self00 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _t0 - _self10 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t0 - _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t10 + (_self01 * _t11 + _self02));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code rotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        return rotateAround_api_fma_sfc495708_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1), java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code rotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_fma_sfc495708_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 + _self01 * _t1);
        return rotateAround_api_mulAdd_s4045ad03_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _pivotx * _t9 + _pivoty * _t1, _pivoty * _t9 - _pivotx * _t1);
    }

    /** Piece 2 of {@code rotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_mulAdd_s4045ad03_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t0 + _self11 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t0 + _self21 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 - _self00 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _t0 - _self10 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t0 - _self20 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t10 + (_self01 * _t11 + _self02));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code rotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return rotateAxis_api_fma_s3d46f336_1(dest, destOffset, axisY, axisZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t9, _t10, _t14, _t15, java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8));
    }

    /** Piece 2 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma_s3d46f336_1(java.lang.foreign.MemorySegment dest, long destOffset, double axisY, double axisZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        double _t23 = java.lang.Math.fma(axisZ, _t14, -_t8);
        double _t24 = java.lang.Math.fma(axisY, _t14, -_t9);
        double _t25 = java.lang.Math.fma(axisZ, _t15, -_t10);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        return rotateAxis_api_fma_s3d46f336_2(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t19, _t22, _t25);
    }

    /** Piece 3 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma_s3d46f336_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t19, double _t22, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        return rotateAxis_api_mulAdd_sfb24d5bf_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, axisX * _t14 + _t0, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, axisY * _t14 + _t9, axisZ * _t15 + _t10, axisZ * _t14 + _t8, axisZ * _t14 - _t8, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_mulAdd_sfb24d5bf_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAxis_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _axisBase = axis.address() + axisOffset;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAxis_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code rotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_api_fma_s122590f2_1(dest, destOffset, _t0, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisy * _t1, _axisz * _t1, _axisx * _t1, _t14, _t15, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0));
    }

    /** Piece 2 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma_s122590f2_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18) {
        double _t20 = java.lang.Math.fma(_axisy, _t14, _t9);
        double _t21 = java.lang.Math.fma(_axisz, _t15, _t10);
        double _t23 = java.lang.Math.fma(_axisz, _t14, -_t8);
        double _t24 = java.lang.Math.fma(_axisy, _t14, -_t9);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        return rotateAxis_api_fma_s122590f2_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisz, _t15, -_t10));
    }

    /** Piece 3 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_fma_s122590f2_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t19, double _t22, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment axis, long axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _axisx = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset);
        double _axisy = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 8L);
        double _axisz = axis.get(_JAVA_DOUBLE_UNALIGNED, axisOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return rotateAxis_api_mulAdd_s242fae29_1(dest, destOffset, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisy * _t1, _axisz * _t1, _axisx * _t1, _t14, _t15, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0);
    }

    /** Piece 2 of {@code rotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_mulAdd_s242fae29_1(java.lang.foreign.MemorySegment dest, long destOffset, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19) {
        double _t20 = _axisy * _t14 + _t9;
        double _t21 = _axisz * _t15 + _t10;
        double _t22 = _axisz * _t14 + _t8;
        double _t23 = _axisz * _t14 - _t8;
        double _t24 = _axisy * _t14 - _t9;
        double _t25 = _axisz * _t15 - _t10;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        return rotateAxis_api_mulAdd_s242fae29_2(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t19, _t22, _t25);
    }

    /** Piece 3 of {@code rotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAxis_api_mulAdd_s242fae29_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t19, double _t22, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return rotateTowards_api_fma_s19e3362a_1(dest, destOffset, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20)));
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s19e3362a_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        return rotateTowards_api_fma_s19e3362a_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s19e3362a_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return rotateTowards_api_mulAdd_s611968db_1(dest, destOffset, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_s611968db_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        return rotateTowards_api_mulAdd_s611968db_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_s611968db_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return rotateTowards_api_fma_sf6dd6e00_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry)));
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_sf6dd6e00_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        return rotateTowards_api_fma_sf6dd6e00_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)), java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)), java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_sf6dd6e00_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return rotateTowards_api_mulAdd_s7e047ee3_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirz * _dirz + (_dirx * _dirx + _diry * _diry));
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_s7e047ee3_1(java.lang.foreign.MemorySegment dest, long destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        return rotateTowards_api_mulAdd_s7e047ee3_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t12 * _t28 - _t13 * _t27, _t13 * _t26 - _t14 * _t28, _t14 * _t27 - _t12 * _t26);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_s7e047ee3_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_api_fma_s8de105e1_1(dest, destOffset, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, detCold(upX, upY, dirX, dirY) * _t11, detCold(upY, upZ, dirY, dirZ) * _t11, detCold(upZ, upX, dirZ, dirX) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s8de105e1_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        return rotateTowards_api_fma_s8de105e1_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s8de105e1_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        return rotateTowards_api_mulAdd_se96afdf8_1(dest, destOffset, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_se96afdf8_1(java.lang.foreign.MemorySegment dest, long destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        return rotateTowards_api_mulAdd_se96afdf8_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_se96afdf8_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _dirBase = dir.address() + dirOffset;
        long _upBase = up.address() + upOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateTowards_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return rotateTowards_api_fma_s4bfd6003_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry)));
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s4bfd6003_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        return rotateTowards_api_fma_s4bfd6003_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)), java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)), java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_fma_s4bfd6003_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment dir, long dirOffset, java.lang.foreign.MemorySegment up, long upOffset, double epsilon) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _dirx = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset);
        double _diry = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 8L);
        double _dirz = dir.get(_JAVA_DOUBLE_UNALIGNED, dirOffset + 16L);
        double _upx = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset);
        double _upy = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 8L);
        double _upz = up.get(_JAVA_DOUBLE_UNALIGNED, upOffset + 16L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return rotateTowards_api_mulAdd_sdf92130_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirz * _dirz + (_dirx * _dirx + _diry * _diry));
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_sdf92130_1(java.lang.foreign.MemorySegment dest, long destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t7) {
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirx * _t11;
        double _t13 = _diry * _t11;
        double _t14 = _dirz * _t11;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        return rotateTowards_api_mulAdd_sdf92130_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t26, _t27, _t28, _t12 * _t28 - _t13 * _t27, _t13 * _t26 - _t14 * _t28, _t14 * _t27 - _t12 * _t26);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateTowards_api_mulAdd_sdf92130_2(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28, double _t35, double _t36, double _t37) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_api_fma(dest, destOffset, src, srcOffset, angle);
        return rotateX_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code rotateX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateX_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self01, _t0, _self02 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self11, _t0, _self12 * _t1));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self21, _t0, _self22 * _t1));
        return rotateX_api_fma_sfbe69ff6_1(dest, destOffset, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotateX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateX_api_fma_sfbe69ff6_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t0, -(_self01 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t0, -(_self11 * _t1)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t0, -(_self21 * _t1)));
        return dest;
    }

    /** {@code rotateX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _t0 + _self02 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _t0 + _self12 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _t0 + _self22 * _t1);
        return rotateX_api_mulAdd_s6c1309ad_1(dest, destOffset, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotateX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateX_api_mulAdd_s6c1309ad_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t0 - _self01 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t0 - _self11 * _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t0 - _self21 * _t1);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX180_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateX180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX180_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, -_self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, -_self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX270_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateX270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX270_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, -_self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self21);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX90_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateX90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateX90_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, -_self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_self21);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateXYZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleY, double angleZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateXYZ_unsafe(_destBase, _srcBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateXYZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_api_fma(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return rotateXYZ_api_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXYZ_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        return rotateXYZ_api_fma_sdaf658ee_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t5 * _t1, _t4 * _t5, _t0 * _t5, _t3 * _t5, java.lang.Math.fma(_t9, _t2, _t10), java.lang.Math.fma(_t10, _t2, _t9), java.lang.Math.fma(_t6, -_t2, _t7), java.lang.Math.fma(_t7, -_t2, _t6));
    }

    /** Piece 2 of {@code rotateXYZ_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXYZ_api_fma_sdaf658ee_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self01, _t17, -(_self00 * _t11))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self11, _t17, -(_self10 * _t11))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self21, _t17, -(_self20 * _t11))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t2, -(_self01 * _t13))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t2, -(_self11 * _t13))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t2, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXYZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        return rotateXYZ_api_mulAdd_s9142253d_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t5 * _t1, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t9 * _t2 + _t10, _t10 * _t2 + _t9, _t7 - _t6 * _t2, _t6 - _t7 * _t2);
    }

    /** Piece 2 of {@code rotateXYZ_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXYZ_api_mulAdd_s9142253d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t15 + (_self01 * _t17 - _self00 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t15 + (_self11 * _t17 - _self10 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t15 + (_self21 * _t17 - _self20 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t12 + (_self00 * _t2 - _self01 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t12 + (_self10 * _t2 - _self11 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t12 + (_self20 * _t2 - _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateXZY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleZ, double angleY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateXZY_unsafe(_destBase, _srcBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateXZY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_api_fma(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return rotateXZY_api_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXZY_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        return rotateXZY_api_fma_s8037e806_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t1 * _t5, _t0 * _t5, _t4 * _t5, _t3 * _t5, java.lang.Math.fma(_t9, _t2, _t10), java.lang.Math.fma(_t10, _t2, _t9), java.lang.Math.fma(_t6, _t2, -_t7), java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateXZY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXZY_api_fma_s8037e806_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self01, _t12, -(_self00 * _t2))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self11, _t12, -(_self10 * _t2))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self21, _t12, -(_self20 * _t2))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t13, _self01 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t13, _self11 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t13, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXZY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        return rotateXZY_api_mulAdd_s2981b645_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t1 * _t5, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t9 * _t2 + _t10, _t10 * _t2 + _t9, _t6 * _t2 - _t7, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateXZY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateXZY_api_mulAdd_s2981b645_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t11 + (_self01 * _t12 - _self00 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t11 + (_self11 * _t12 - _self10 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t11 + (_self21 * _t12 - _self20 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t15 + (_self00 * _t13 + _self01 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t15 + (_self10 * _t13 + _self11 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t15 + (_self20 * _t13 + _self21 * _t17));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_api_fma(dest, destOffset, src, srcOffset, angle);
        return rotateY_api_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    /** {@code rotateY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateY_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self00, _t0, -(_self02 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t0, -(_self12 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self20, _t0, -(_self22 * _t1)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        return rotateY_api_fma_s7c5ee6af_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotateY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateY_api_fma_s7c5ee6af_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t1, _self02 * _t0));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t1, _self12 * _t0));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code rotateY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t0 - _self02 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t0 - _self12 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t0 - _self22 * _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        return rotateY_api_mulAdd_s4ad51dfe_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code rotateY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateY_api_mulAdd_s4ad51dfe_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t1 + _self02 * _t0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t1 + _self12 * _t0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY180_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateY180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY180_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, -_self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY270_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateY270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY270_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, -_self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, -_self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, -_self20);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY90_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateY90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateY90_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_self22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateYXZ_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleX, double angleZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateYXZ_unsafe(_destBase, _srcBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateYXZ_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_api_fma(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return rotateYXZ_api_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYXZ_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        return rotateYXZ_api_fma_s113e0366_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t5, _t5 * _t4, _t5 * _t1, _t3 * _t5, java.lang.Math.fma(_t8, _t2, _t9), java.lang.Math.fma(_t9, _t2, _t8), java.lang.Math.fma(_t6, _t2, -_t7), java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateYXZ_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYXZ_api_fma_s113e0366_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t14, _self01 * _t10)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t14, _self11 * _t10)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t14, _self21 * _t10)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t17, _self01 * _t11)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t17, _self11 * _t11)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t17, _self21 * _t11)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t13, -(_self01 * _t2))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t13, -(_self11 * _t2))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t13, -(_self21 * _t2))));
        return dest;
    }

    /** {@code rotateYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYXZ_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        return rotateYXZ_api_mulAdd_sebcf4e41_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t5, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t8 * _t2 + _t9, _t9 * _t2 + _t8, _t6 * _t2 - _t7, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateYXZ_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYXZ_api_mulAdd_sebcf4e41_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self02 * _t16 + (_self00 * _t14 + _self01 * _t10));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _t16 + (_self10 * _t14 + _self11 * _t10));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _t16 + (_self20 * _t14 + _self21 * _t10));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t15 + (_self00 * _t17 + _self01 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t15 + (_self10 * _t17 + _self11 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t15 + (_self20 * _t17 + _self21 * _t11));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t12 + (_self00 * _t13 - _self01 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t12 + (_self10 * _t13 - _self11 * _t2));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t12 + (_self20 * _t13 - _self21 * _t2));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateYZX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleZ, double angleX) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateYZX_unsafe(_destBase, _srcBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateYZX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_api_fma(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return rotateYZX_api_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYZX_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        return rotateYZX_api_fma_s99777586_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t1, _t2 * _t1, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t8, _t3, _t9), java.lang.Math.fma(_t9, _t3, _t8), java.lang.Math.fma(_t10, -_t3, _t11), java.lang.Math.fma(_t11, -_t3, _t10));
    }

    /** Piece 2 of {@code rotateYZX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYZX_api_fma_s99777586_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t7, _self01 * _t3)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t7, _self11 * _t3)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t7, _self21 * _t3)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t16, _self01 * _t12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t16, _self11 * _t12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t16, _self21 * _t12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t15, -(_self01 * _t13))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t15, -(_self11 * _t13))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t15, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYZX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        return rotateYZX_api_mulAdd_sf4f437d_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t1, _t2 * _t1, _t4 * _t1, _t5 * _t1, _t8 * _t3 + _t9, _t9 * _t3 + _t8, _t11 - _t10 * _t3, _t10 - _t11 * _t3);
    }

    /** Piece 2 of {@code rotateYZX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateYZX_api_mulAdd_sf4f437d_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t7 + _self01 * _t3 - _self02 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t7 + _self11 * _t3 - _self12 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t7 + _self21 * _t3 - _self22 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t14 + (_self00 * _t16 + _self01 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t14 + (_self10 * _t16 + _self11 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t14 + (_self20 * _t16 + _self21 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t17 + (_self00 * _t15 - _self01 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t17 + (_self10 * _t15 - _self11 * _t13));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t17 + (_self20 * _t15 - _self21 * _t13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ180_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ180_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, -_self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ270_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ270_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, -src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, -_self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ90_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZ90_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, -_self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, -_self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, -_self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZXY_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleX, double angleY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateZXY_unsafe(_destBase, _srcBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZXY_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_api_fma(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return rotateZXY_api_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZXY_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        return rotateZXY_api_fma_s9fed0556_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t1, _t1 * _t5, _t2 * _t1, _t1 * _t4, java.lang.Math.fma(_t9, _t3, _t10), java.lang.Math.fma(_t10, _t3, _t9), java.lang.Math.fma(_t7, -_t3, _t8), java.lang.Math.fma(_t8, -_t3, _t7));
    }

    /** Piece 2 of {@code rotateZXY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZXY_api_fma_s9fed0556_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self01, _t11, -(_self00 * _t12))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self11, _t11, -(_self10 * _t12))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self21, _t11, -(_self20 * _t12))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZXY_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        return rotateZXY_api_mulAdd_s84641501_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t0 * _t1, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t9 * _t3 + _t10, _t10 * _t3 + _t9, _t8 - _t7 * _t3, _t7 - _t8 * _t3);
    }

    /** Piece 2 of {@code rotateZXY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZXY_api_mulAdd_s84641501_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t16 + _self01 * _t14 - _self02 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t16 + _self11 * _t14 - _self12 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t16 + _self21 * _t14 - _self22 * _t6);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t3 + (_self01 * _t11 - _self00 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t3 + (_self11 * _t11 - _self10 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t3 + (_self21 * _t11 - _self20 * _t12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZYX_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleY, double angleX) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.rotateZYX_unsafe(_destBase, _srcBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateZYX_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_api_fma(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return rotateZYX_api_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZYX_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        return rotateZYX_api_fma_s61731c56_1(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t1 * _t2, _t3 * _t1, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t11, _t0, _t12), java.lang.Math.fma(_t12, _t0, _t11), java.lang.Math.fma(_t9, _t0, -_t10), java.lang.Math.fma(_t10, _t0, -_t9));
    }

    /** Piece 2 of {@code rotateZYX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZYX_api_fma_s61731c56_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_self02, -_t0, java.lang.Math.fma(_self00, _t6, _self01 * _t7)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, -_t0, java.lang.Math.fma(_self10, _t6, _self11 * _t7)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, -_t0, java.lang.Math.fma(_self20, _t6, _self21 * _t7)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZYX_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        return rotateZYX_api_mulAdd_s819ccfe5_1(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t1 * _t2, _t3 * _t1, _t4 * _t1, _t5 * _t1, _t11 * _t0 + _t12, _t12 * _t0 + _t11, _t9 * _t0 - _t10, _t10 * _t0 - _t9);
    }

    /** Piece 2 of {@code rotateZYX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment rotateZYX_api_mulAdd_s819ccfe5_1(java.lang.foreign.MemorySegment dest, long destOffset, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00 * _t6 + _self01 * _t7 - _self02 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t6 + _self11 * _t7 - _self12 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _t6 + _self21 * _t7 - _self22 * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self02 * _t8 + (_self00 * _t16 + _self01 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self12 * _t8 + (_self10 * _t16 + _self11 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self22 * _t8 + (_self20 * _t16 + _self21 * _t14));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * vX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * vX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * vX);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * vY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * vY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * vY);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _vx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _vx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20 * _vx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01 * _vy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11 * _vy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21 * _vy);
        return scale_api_sf1c5038f_1(dest, destOffset, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code scale_api}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scale_api_sf1c5038f_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, s * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, s * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self02);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self12);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self22);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@code scaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, s * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, s * _self21);
        return scaleAround_api_fma_sa06204cf_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * _t0, pivotY * _t0);
    }

    /** Piece 2 of {@code scaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma_sa06204cf_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        double _t0 = 1.0 - s;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, s * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, s * _self21);
        return scaleAround_api_mulAdd_s77b9ed8_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * _t0, pivotY * _t0);
    }

    /** Piece 2 of {@code scaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd_s77b9ed8_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t1, double _t2) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@code scaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return scaleAround_api_fma_s6da48765_1(dest, destOffset, pivot, pivotOffset, s, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, 1.0 - s);
    }

    /** Piece 2 of {@code scaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma_s6da48765_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _t1 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * _t0;
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, s * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, s * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return scaleAround_api_mulAdd_s3512efdc_1(dest, destOffset, pivot, pivotOffset, s, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, 1.0 - s);
    }

    /** Piece 2 of {@code scaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd_s3512efdc_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double s, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _t1 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * _t0;
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, s * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, s * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, s * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, s * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, s * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_fma(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@code scaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, sX * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, sX * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, sX * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, sY * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, sY * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, sY * _self21);
        return scaleAround_api_fma_se1fbd9c_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(-pivotX, sX, pivotX), java.lang.Math.fma(-pivotY, sY, pivotY));
    }

    /** Piece 2 of {@code scaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma_se1fbd9c_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sX, double sY, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, sX * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, sX * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, sX * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, sY * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, sY * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, sY * _self21);
        return scaleAround_api_mulAdd_sc07f7eb3_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * (1 - sX), pivotY * (1 - sY));
    }

    /** Piece 2 of {@code scaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd_sc07f7eb3_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _sBase = s.address() + sOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment scaleAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code scaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _sx = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset);
        double _sy = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset + 8L);
        double _pivotx = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _pivoty = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sx * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sx * _self10);
        return scaleAround_api_fma_sf0698318_1(dest, destOffset, _sx, _sy, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(-_pivotx, _sx, _pivotx), java.lang.Math.fma(-_pivoty, _sy, _pivoty));
    }

    /** Piece 2 of {@code scaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_fma_sf0698318_1(java.lang.foreign.MemorySegment dest, long destOffset, double _sx, double _sy, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sx * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sy * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sy * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sy * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment s, long sOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _sx = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset);
        double _sy = s.get(_JAVA_DOUBLE_UNALIGNED, sOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        return scaleAround_api_mulAdd_s9e3b2eab_1(dest, destOffset, pivot, pivotOffset, _sx, _sy, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code scaleAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment scaleAround_api_mulAdd_s9e3b2eab_1(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double _sx, double _sy, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _t2 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset) * (1 - _sx);
        double _t3 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) * (1 - _sy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _sx * _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _sx * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _sx * _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _sy * _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _sy * _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _sy * _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment translate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment translate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return translate_api_fma(dest, destOffset, src, srcOffset, vX, vY);
        return translate_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@code translate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
        return translate_api_fma_s4582c3d0_1(dest, destOffset, vX, vY, _self10, _self20, _self11, _self21, _self12, _self22);
    }

    /** Piece 2 of {@code translate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_fma_s4582c3d0_1(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22)));
        return dest;
    }

    /** {@code translate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * vX + (_self01 * vY + _self02));
        return translate_api_mulAdd_sb542f7f5_1(dest, destOffset, vX, vY, _self10, _self20, _self11, _self21, _self12, _self22);
    }

    /** Piece 2 of {@code translate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_mulAdd_sb542f7f5_1(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * vX + (_self11 * vY + _self12));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * vX + (_self21 * vY + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment translate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment translate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return translate_api_fma(dest, destOffset, src, srcOffset, v, vOffset);
        return translate_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@code translate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        return translate_api_fma_s650cc8a8_1(dest, destOffset, _vx, _vy, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code translate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_fma_s650cc8a8_1(java.lang.foreign.MemorySegment dest, long destOffset, double _vx, double _vy, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22)));
        return dest;
    }

    /** {@code translate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self02 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _self00);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self20);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _self01);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 32L, _self11);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 40L, _self21);
        return translate_api_mulAdd_sd24e22b_1(dest, destOffset, _vx, _vy, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code translate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment translate_api_mulAdd_sd24e22b_1(java.lang.foreign.MemorySegment dest, long destOffset, double _vx, double _vy, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 48L, _self00 * _vx + (_self01 * _vy + _self02));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 56L, _self10 * _vx + (_self11 * _vy + _self12));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 64L, _self20 * _vx + (_self21 * _vy + _self22));
        return dest;
    }

    public static java.lang.foreign.MemorySegment unproject_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unproject_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_api_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t17 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unproject_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _t16 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t17 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unproject_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _winCoordsBase = winCoords.address() + winCoordsOffset;
        long _viewportBase = viewport.address() + viewportOffset;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unproject_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return unproject_api_fma(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return unproject_api_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@code unproject_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unproject_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _viewportz = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 16L);
        double _viewportw = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 24L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset), -_viewportz) / _viewportz - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t17 = java.lang.Math.fma(2.0, winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset + 8L) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 8L), -_viewportw) / _viewportw - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        return unproject_api_fma_sfd35a4b5_1(dest, destOffset, _self00, _self10, _self01, _self11, _t16, _t17, -(_self01 * _t17), -(_self10 * _t16), 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5)));
    }

    /** Piece 2 of {@code unproject_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment unproject_api_fma_sfd35a4b5_1(java.lang.foreign.MemorySegment dest, long destOffset, double _self00, double _self10, double _self01, double _self11, double _t16, double _t17, double _t20, double _t21, double _t22_inv) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unproject_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _viewportz = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 16L);
        double _viewportw = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 24L);
        double _self00 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self01 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _t16 = (2.0 * (winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset)) - _viewportz) / _viewportz - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L);
        double _t17 = (2.0 * (winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset + 8L) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 8L)) - _viewportw) / _viewportw - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unprojectInv_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unprojectInv_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_api_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t8 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
        double _t9 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t8, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), _t9, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unprojectInv_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t8 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        double _t9 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t8 + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _t9 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment unprojectInv_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _winCoordsBase = winCoords.address() + winCoordsOffset;
        long _viewportBase = viewport.address() + viewportOffset;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment unprojectInv_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_api_fma(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return unprojectInv_api_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@code unprojectInv_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unprojectInv_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _viewportz = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 16L);
        double _viewportw = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 24L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t8 = java.lang.Math.fma(2.0, winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset), -_viewportz) / _viewportz;
        double _t9 = java.lang.Math.fma(2.0, winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset + 8L) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 8L), -_viewportw) / _viewportw;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t8, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), _t9, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment unprojectInv_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment winCoords, long winCoordsOffset, java.lang.foreign.MemorySegment viewport, long viewportOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _viewportz = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 16L);
        double _viewportw = viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 24L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _t8 = (2.0 * (winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset)) - _viewportz) / _viewportz;
        double _t9 = (2.0 * (winCoords.get(_JAVA_DOUBLE_UNALIGNED, winCoordsOffset + 8L) - viewport.get(_JAVA_DOUBLE_UNALIGNED, viewportOffset + 8L)) - _viewportw) / _viewportw;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t8 + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _t9 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulVec3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY, double vZ) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, vX, vY, vZ);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulVec3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L), vZ, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), vX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * vY)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, vZ, java.lang.Math.fma(_self20, vX, _self21 * vY)));
        return dest;
    }

    /** {@code mulVec3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulVec3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY, double vZ) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L) * vZ + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * vX + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * vY));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * vZ + (_self10 * vX + _self11 * vY));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * vZ + (_self20 * vX + _self21 * vY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulVec3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mulVec3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_api_fma(dest, destOffset, src, srcOffset, v, vOffset);
        return mulVec3_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@code mulVec3_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulVec3_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _vz = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 16L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L), _vz, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _vx, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _vy)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, java.lang.Math.fma(_self22, _vz, java.lang.Math.fma(_self20, _vx, _self21 * _vy)));
        return dest;
    }

    /** {@code mulVec3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment mulVec3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _vz = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 16L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self20 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self21 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 40L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        double _self22 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 64L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L) * _vz + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _vx + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _vy));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self12 * _vz + (_self10 * _vx + _self11 * _vy));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _self22 * _vz + (_self20 * _vx + _self21 * _vy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformDirection_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformDirection_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), vX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * vY));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, vX, _self11 * vY));
            return dest;
        } else {
            double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * vX + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * vY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * vX + _self11 * vY);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment transformDirection_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformDirection_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
            double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
            double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _vx, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _vy));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
            return dest;
        } else {
            double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
            double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
            double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _vx + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _vy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _vx + _self11 * _vy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment transformPosition_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformPosition_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformPosition_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), vX, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), vY, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        return dest;
    }

    /** {@code transformPosition_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment transformPosition_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double vX, double vY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * vX + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * vY + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * vX + (_self11 * vY + _self12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformPosition_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _vBase = v.address() + vOffset;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment transformPosition_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return transformPosition_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _vx, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), _vy, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        return dest;
    }

    /** {@code transformPosition_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment transformPosition_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _vx = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset);
        double _vy = v.get(_JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        double _self10 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _self11 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 32L);
        double _self12 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _vx + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) * _vy + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 48L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _self10 * _vx + (_self11 * _vy + _self12));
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
