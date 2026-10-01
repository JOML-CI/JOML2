// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3x3Ops} whose leading storage
 * parameter is a raw {@code long} native address (the shared Unsafe kernels). Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3x3OpsKernelsAddress {
    private Double3x3OpsKernelsAddress() {}

    public static long getColumn_unsafe(long dest, long src, int col) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (col) {
            case 0: _idxSw0 = _self00; _idxSw1 = _self10; _idxSw2 = _self20; break;
            case 1: _idxSw0 = _self01; _idxSw1 = _self11; _idxSw2 = _self21; break;
            case 2: _idxSw0 = _self02; _idxSw1 = _self12; _idxSw2 = _self22; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        UnsafeOpsHolder.U.putDouble(dest, _idxSw0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _idxSw1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _idxSw2);
        return dest;
    }

    public static long getEulerAnglesXYZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_unsafe_mulAdd(dest, src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self02, _self02, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXYZ_unsafe_mulAdd(long dest, long src) {
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= (_self02 * _self02 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesXYZ_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_unsafe_mulAdd(dest, src, epsilon);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self02, _self02, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXYZ_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= epsilon * (_self02 * _self02 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesXZY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_unsafe_mulAdd(dest, src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= java.lang.Math.fma(_self01, _self01, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXZY_unsafe_mulAdd(long dest, long src) {
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= (_self01 * _self01 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesXZY_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_unsafe_mulAdd(dest, src, epsilon);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= epsilon * java.lang.Math.fma(_self01, _self01, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesXZY_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= epsilon * (_self01 * _self01 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, _self11));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesYXZ_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_unsafe_mulAdd(dest, src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self12, _self12, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYXZ_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= (_self12 * _self12 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesYXZ_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_unsafe_mulAdd(dest, src, epsilon);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self12, _self12, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYXZ_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= epsilon * (_self12 * _self12 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
            UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesYZX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_unsafe_mulAdd(dest, src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= java.lang.Math.fma(_self10, _self10, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYZX_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= (_self10 * _self10 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesYZX_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_unsafe_mulAdd(dest, src, epsilon);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= epsilon * java.lang.Math.fma(_self10, _self10, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesYZX_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= epsilon * (_self10 * _self10 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02, _self22));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesZXY_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_unsafe_mulAdd(dest, src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= java.lang.Math.fma(_self21, _self21, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZXY_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= (_self21 * _self21 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesZXY_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_unsafe_mulAdd(dest, src, epsilon);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= epsilon * java.lang.Math.fma(_self21, _self21, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZXY_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= epsilon * (_self21 * _self21 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        }
        UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesZYX_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_unsafe_mulAdd(dest, src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= java.lang.Math.fma(_self20, _self20, _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZYX_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= (_self20 * _self20 + _t1) * 7.888609052210118E-31) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getEulerAnglesZYX_unsafe(long dest, long src, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_unsafe_mulAdd(dest, src, epsilon);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= epsilon * java.lang.Math.fma(_self20, _self20, _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getEulerAnglesZYX_unsafe_mulAdd(long dest, long src, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= epsilon * (_self20 * _self20 + _t1)) {
            UnsafeOpsHolder.U.putDouble(dest, 0.0);
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(-_self01, _self11));
        } else {
            UnsafeOpsHolder.U.putDouble(dest, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            UnsafeOpsHolder.U.putDouble(dest + 16L, Math.atan2(_self10, _self00));
        }
        UnsafeOpsHolder.U.putDouble(dest + 8L, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static long getNormalizedRotation_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getNormalizedRotation_unsafe_fma(dest, src);
        return getNormalizedRotation_unsafe_mulAdd(dest, src);
    }

    /** {@code getNormalizedRotation_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getNormalizedRotation_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        double _t7 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        double _t8 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_unsafe_fma_s451db3c2_1(dest, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long getNormalizedRotation_unsafe_fma_s451db3c2_1(long dest, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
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
        return getNormalizedRotation_unsafe_fma_s451db3c2_2(dest, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long getNormalizedRotation_unsafe_fma_s451db3c2_2(long dest, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t30);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t54);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t55);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t51);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t53);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t51);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t33);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t54);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t53);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t33);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    /** {@code getNormalizedRotation_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getNormalizedRotation_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        double _t7 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        double _t8 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_unsafe_mulAdd_s4ddaf603_1(dest, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long getNormalizedRotation_unsafe_mulAdd_s4ddaf603_1(long dest, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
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
        return getNormalizedRotation_unsafe_mulAdd_s4ddaf603_2(dest, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long getNormalizedRotation_unsafe_mulAdd_s4ddaf603_2(long dest, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t30);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t54);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t55);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t61));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t51);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t53);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t51);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t62));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t33);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t54);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t53);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t33);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t63));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    public static long getRow_unsafe(long dest, long src, int row) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (row) {
            case 0: _idxSw0 = _self00; _idxSw1 = _self01; _idxSw2 = _self02; break;
            case 1: _idxSw0 = _self10; _idxSw1 = _self11; _idxSw2 = _self12; break;
            case 2: _idxSw0 = _self20; _idxSw1 = _self21; _idxSw2 = _self22; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        UnsafeOpsHolder.U.putDouble(dest, _idxSw0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _idxSw1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _idxSw2);
        return dest;
    }

    public static long getScale_unsafe(long dest, long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getScale_unsafe_mulAdd(dest, src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10))));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.sqrt(java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11))));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.sqrt(java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12))));
        return dest;
    }

    /** {@code getScale_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long getScale_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.sqrt(_self21 * _self21 + (_self01 * _self01 + _self11 * _self11)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.sqrt(_self22 * _self22 + (_self02 * _self02 + _self12 * _self12)));
        return dest;
    }

    public static long getTranslation_unsafe(long dest, long src) {
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        UnsafeOpsHolder.U.putDouble(dest, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12);
        return dest;
    }

    public static long getUnnormalizedRotation_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = _self00 + _self11;
        double _t10 = _self22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_self00 - (_self11 + _self22));
        double _t16 = 1.0 + (_self11 - (_self00 + _self22));
        double _t17 = 1.0 + (_self22 - _t0);
        return getUnnormalizedRotation_unsafe_sd9cfa7f4_1(dest, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code getUnnormalizedRotation_unsafe}, split to fit the inline budget; reached only through it. */
    private static long getUnnormalizedRotation_unsafe_sd9cfa7f4_1(long dest, double _self00, double _self11, double _self22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t1);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t7);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t9);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t15));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t4);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t6);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t1);
            } else {
                if (_self11 > _self22) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t4);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t16));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t8);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t7);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t6);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t8);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t17));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static long cofactor_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return cofactor_unsafe_fma(dest, src);
        return cofactor_unsafe_mulAdd(dest, src);
    }

    /** {@code cofactor_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long cofactor_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = -_self12 * _self21;
        double _t12 = -(_self01 * _self22);
        double _t15 = _self02 * -_self11;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self11, _self22, _t9) - java.lang.Math.fma(_self12, _self21, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self02, _self21, _t12) - java.lang.Math.fma(_self01, _self22, _t12));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self01, _self12, _t15) - java.lang.Math.fma(_self02, _self11, _t15));
        return cofactor_unsafe_fma_s48a7b02a_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self10 * _self22, -_self11 * _self20, -(_self02 * _self20), -(_self00 * _self21), _self00 * -_self12, _self01 * -_self10);
    }

    /** Piece 2 of {@code cofactor_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long cofactor_unsafe_fma_s48a7b02a_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t13, double _t14, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self12, _self20, _t10) - java.lang.Math.fma(_self10, _self22, _t10));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self00, _self22, _t13) - java.lang.Math.fma(_self02, _self20, _t13));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self01, _self20, _t14) - java.lang.Math.fma(_self00, _self21, _t14));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self00, _self11, _t17) - java.lang.Math.fma(_self01, _self10, _t17));
        return dest;
    }

    /** {@code cofactor_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long cofactor_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self11 * _self22 - _self12 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self02 * _self21 - _self01 * _self22);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self01 * _self12 - _self02 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self12 * _self20 - _self10 * _self22);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self00 * _self22 - _self02 * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self02 * _self10 - _self00 * _self12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self10 * _self21 - _self11 * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self01 * _self20 - _self00 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self00 * _self11 - _self01 * _self10);
        return dest;
    }

    public static double determinant_unsafe(long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return determinant_unsafe_mulAdd(src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t3 = -(_self11 * _self20);
        double _t4 = -_self12 * _self21;
        double _t5 = -_self12 * _self20;
        double _ct0 = java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(src + 48L), java.lang.Math.fma(_self10, _self21, _t3) - java.lang.Math.fma(_self11, _self20, _t3), java.lang.Math.fma(_self00, java.lang.Math.fma(_self11, _self22, _t4) - java.lang.Math.fma(_self12, _self21, _t4), UnsafeOpsHolder.U.getDouble(src + 24L) * (java.lang.Math.fma(_self12, _self20, _t5) - java.lang.Math.fma(_self10, _self22, _t5))));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.determinant_degenerate(src);
        return _ct0;
    }

    /** {@code determinant_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double determinant_unsafe_mulAdd(long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _ct0 = UnsafeOpsHolder.U.getDouble(src + 48L) * (_self10 * _self21 - _self11 * _self20) + (_self00 * (_self11 * _self22 - _self12 * _self21) + UnsafeOpsHolder.U.getDouble(src + 24L) * (_self12 * _self20 - _self10 * _self22));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.determinant_degenerate(src);
        return _ct0;
    }

    public static double determinant_degenerate(long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.determinant_degenerate_unsafe(src);
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && VirtualMemoryHolder.virtualMemory().asSlice(src, 72L).isNative()) return Double3x3OpsKernelsSegment.determinant_degenerate_unsafe(VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
        return Double3x3OpsKernelsSegment.determinant_degenerate_api(VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
    }

    public static double determinant_degenerate_unsafe(long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        return detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static double frobeniusNorm_unsafe(long src) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return frobeniusNorm_unsafe_mulAdd(src);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        return java.lang.Math.sqrt(java.lang.Math.fma(_self00, _self00, _self01 * _self01) + java.lang.Math.fma(_self02, _self02, _self10 * _self10) + (java.lang.Math.fma(_self11, _self11, _self12 * _self12) + java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self21, _self21, _self22 * _self22))));
    }

    /** {@code frobeniusNorm_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double frobeniusNorm_unsafe_mulAdd(long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        return java.lang.Math.sqrt(_self00 * _self00 + _self01 * _self01 + (_self02 * _self02 + _self10 * _self10) + (_self11 * _self11 + _self12 * _self12 + (_self20 * _self20 + (_self21 * _self21 + _self22 * _self22))));
    }

    public static long invert_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invert_unsafe_fma(dest, src);
        return invert_unsafe_mulAdd(dest, src);
    }

    /** {@code invert_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invert_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        return invert_unsafe_fma_s33065879_1(dest, src, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self11, -_self02 * _self20, -_self00 * _self12, -_self00 * _self21, -_self01 * _self10, _t28, _t29, _t30, java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30))));
    }

    /** Piece 2 of {@code invert_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invert_unsafe_fma_s33065879_1(long dest, long src, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invert_degenerate(dest, src);
        double _t35_inv = 1.0 / _t35;
        UnsafeOpsHolder.U.putDouble(dest, _t28 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_t30 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t29 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 24L, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 32L, (java.lang.Math.fma(_self00, _self22, _t15) - java.lang.Math.fma(_self02, _self20, _t15)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 40L, (java.lang.Math.fma(_self01, _self20, _t17) - java.lang.Math.fma(_self00, _self21, _t17)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 48L, (java.lang.Math.fma(_self01, _self12, _t14) - java.lang.Math.fma(_self02, _self11, _t14)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 56L, (java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 64L, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code invert_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invert_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invert_degenerate(dest, src);
        double _t35_inv = 1.0 / _t35;
        UnsafeOpsHolder.U.putDouble(dest, _t28 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_t30 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t29 * _t35_inv);
        return invert_unsafe_mulAdd_s80da8f62_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t35_inv);
    }

    /** Piece 2 of {@code invert_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invert_unsafe_mulAdd_s80da8f62_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t35_inv) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 32L, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 40L, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 48L, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 56L, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 64L, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static long invert_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.invert_degenerate_unsafe(dest, src);
        Double3x3OpsKernelsSegment.invert_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
        return dest;
    }

    public static long invert_degenerate_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        UnsafeOpsHolder.U.putDouble(dest, _sp0 * detCold(_t12, _t13, _t14, _t15));
        return invert_degenerate_unsafe_sbf3b0613_1(dest, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code invert_degenerate_unsafe}, split to fit the inline budget; reached only through it. */
    private static long invert_degenerate_unsafe_sbf3b0613_1(long dest, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * detCold(_t19, _t12, _t20, _t14));
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sp1 * detCold(_t16, _t18, _t20, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _sp2 * detCold(_t17, _t18, _t12, _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static long invertProduct_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_unsafe_fma(dest, src, other);
        return invertProduct_unsafe_mulAdd(dest, src, other);
    }

    /** {@code invertProduct_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_fma(long dest, long src, long other) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        return invertProduct_unsafe_fma_saeb649aa_1(dest, src, other, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, -_other02 * _other11, -(_other11 * _other20), -_other12 * _other21, -_other12 * _other20);
    }

    /** Piece 2 of {@code invertProduct_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_fma_saeb649aa_1(long dest, long src, long other, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t21, double _t22, double _t23) {
        double _t24 = -(_self11 * _self20);
        double _t25 = -(_self12 * _self21);
        double _t26 = -(_self10 * _self22);
        double _t81 = java.lang.Math.fma(_other10, _other21, _t21) - java.lang.Math.fma(_other11, _other20, _t21);
        double _t82 = java.lang.Math.fma(_other11, _other22, _t22) - java.lang.Math.fma(_other12, _other21, _t22);
        double _t83 = java.lang.Math.fma(_other10, _other22, _t23) - java.lang.Math.fma(_other12, _other20, _t23);
        return invertProduct_unsafe_fma_saeb649aa_2(dest, src, other, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t20, -_other01 * _other22, -_self00 * _self21, -_self02 * _self20, -_self01 * _self22, -_self01 * _self10, -_self00 * _self12, -_self02 * _self11, -_other00 * _other12, -_other02 * _other20, -_other01 * _other10, -_other00 * _other21, _t81, _t82, _t83, java.lang.Math.fma(_self10, _self21, _t24) - java.lang.Math.fma(_self11, _self20, _t24), java.lang.Math.fma(_self11, _self22, _t25) - java.lang.Math.fma(_self12, _self21, _t25), java.lang.Math.fma(_self12, _self20, _t26) - java.lang.Math.fma(_self10, _self22, _t26), java.lang.Math.fma(_other02, _t81, java.lang.Math.fma(_other00, _t82, -(_other01 * _t83))));
    }

    /** Piece 3 of {@code invertProduct_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_fma_saeb649aa_2(long dest, long src, long other, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86, double _ct0) {
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_other00 * _other11 * _other22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        double _t109 = 1.0 / _ct0;
        double _ct1 = java.lang.Math.fma(_self02, _t84, java.lang.Math.fma(_self00, _t85, _self01 * _t86));
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        return invertProduct_unsafe_fma_saeb649aa_3(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other20, _other01, _other21, _t28, _t29, _t30, _t31, _t32, _t33, _t37, _t81, _t83, _t84, _t85, _t86, _t109, 1.0 / _ct1, (java.lang.Math.fma(_other01, _other12, _t20) - java.lang.Math.fma(_other02, _other11, _t20)) * _t109, (java.lang.Math.fma(_other02, _other21, _t27) - java.lang.Math.fma(_other01, _other22, _t27)) * _t109, _t82 * _t109, (java.lang.Math.fma(_other02, _other10, _t34) - java.lang.Math.fma(_other00, _other12, _t34)) * _t109, (java.lang.Math.fma(_other00, _other22, _t35) - java.lang.Math.fma(_other02, _other20, _t35)) * _t109, (java.lang.Math.fma(_other00, _other11, _t36) - java.lang.Math.fma(_other01, _other10, _t36)) * _t109);
    }

    /** Piece 4 of {@code invertProduct_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_fma_saeb649aa_3(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other20, double _other01, double _other21, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t37, double _t81, double _t83, double _t84, double _t85, double _t86, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135) {
        double _t136 = (java.lang.Math.fma(_other01, _other20, _t37) - java.lang.Math.fma(_other00, _other21, _t37)) * _t109;
        double _t137 = _t81 * _t109;
        double _t138 = _t84 * _t111;
        double _t139 = _t86 * _t111;
        double _t140 = _t85 * _t111;
        double _t147 = -_t83 * _t109;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t120, _t138, java.lang.Math.fma(_t122, _t139, _t124 * _t140)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t132, _t138, java.lang.Math.fma(_t133, _t139, _t147 * _t140)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t135, _t138, java.lang.Math.fma(_t136, _t139, _t137 * _t140)));
        return invertProduct_unsafe_fma_saeb649aa_4(dest, _t120, _t122, _t124, _t132, _t133, _t135, _t136, _t137, (java.lang.Math.fma(_self01, _self20, _t28) - java.lang.Math.fma(_self00, _self21, _t28)) * _t111, (java.lang.Math.fma(_self00, _self22, _t29) - java.lang.Math.fma(_self02, _self20, _t29)) * _t111, (java.lang.Math.fma(_self02, _self21, _t30) - java.lang.Math.fma(_self01, _self22, _t30)) * _t111, (java.lang.Math.fma(_self00, _self11, _t31) - java.lang.Math.fma(_self01, _self10, _t31)) * _t111, (java.lang.Math.fma(_self02, _self10, _t32) - java.lang.Math.fma(_self00, _self12, _t32)) * _t111, (java.lang.Math.fma(_self01, _self12, _t33) - java.lang.Math.fma(_self02, _self11, _t33)) * _t111, _t147);
    }

    /** Piece 5 of {@code invertProduct_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_fma_saeb649aa_4(long dest, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t141, double _t142, double _t143, double _t144, double _t145, double _t146, double _t147) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t120, _t141, java.lang.Math.fma(_t122, _t142, _t124 * _t143)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t132, _t141, java.lang.Math.fma(_t133, _t142, _t147 * _t143)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t135, _t141, java.lang.Math.fma(_t136, _t142, _t137 * _t143)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t120, _t144, java.lang.Math.fma(_t122, _t145, _t124 * _t146)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t132, _t144, java.lang.Math.fma(_t133, _t145, _t147 * _t146)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t135, _t144, java.lang.Math.fma(_t136, _t145, _t137 * _t146)));
        return dest;
    }

    /** {@code invertProduct_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_unsafe_mulAdd(long dest, long src, long other) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        return invertProduct_unsafe_mulAdd_s7f31bc6f_1(dest, src, other, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _other10 * _other21 - _other11 * _other20, _other11 * _other22 - _other12 * _other21);
    }

    /** Piece 2 of {@code invertProduct_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_mulAdd_s7f31bc6f_1(long dest, long src, long other, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t81, double _t82) {
        double _t83 = _other10 * _other22 - _other12 * _other20;
        double _t84 = _self10 * _self21 - _self11 * _self20;
        double _t85 = _self11 * _self22 - _self12 * _self21;
        double _t86 = _self12 * _self20 - _self10 * _self22;
        double _ct0 = _other02 * _t81 + (_other00 * _t82 - _other01 * _t83);
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_other00 * _other11 * _other22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        double _t109 = 1.0 / _ct0;
        double _ct1 = _self02 * _t84 + (_self00 * _t85 + _self01 * _t86);
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.invertProduct_degenerate(dest, src, other);
        return invertProduct_unsafe_mulAdd_s7f31bc6f_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _t81, _t83, _t84, _t85, _t86, _t109, 1.0 / _ct1, (_other01 * _other12 - _other02 * _other11) * _t109, (_other02 * _other21 - _other01 * _other22) * _t109, _t82 * _t109, (_other02 * _other10 - _other00 * _other12) * _t109, (_other00 * _other22 - _other02 * _other20) * _t109);
    }

    /** Piece 3 of {@code invertProduct_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_mulAdd_s7f31bc6f_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _t81, double _t83, double _t84, double _t85, double _t86, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133) {
        double _t135 = (_other00 * _other11 - _other01 * _other10) * _t109;
        double _t136 = (_other01 * _other20 - _other00 * _other21) * _t109;
        double _t137 = _t81 * _t109;
        double _t138 = _t84 * _t111;
        double _t139 = _t86 * _t111;
        double _t140 = _t85 * _t111;
        double _t141 = (_self01 * _self20 - _self00 * _self21) * _t111;
        double _t142 = (_self00 * _self22 - _self02 * _self20) * _t111;
        double _t143 = (_self02 * _self21 - _self01 * _self22) * _t111;
        double _t147 = -_t83 * _t109;
        UnsafeOpsHolder.U.putDouble(dest, _t120 * _t138 + (_t122 * _t139 + _t124 * _t140));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t132 * _t138 + (_t133 * _t139 + _t147 * _t140));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t135 * _t138 + (_t136 * _t139 + _t137 * _t140));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t120 * _t141 + (_t122 * _t142 + _t124 * _t143));
        return invertProduct_unsafe_mulAdd_s7f31bc6f_3(dest, _t120, _t122, _t124, _t132, _t133, _t135, _t136, _t137, _t141, _t142, _t143, (_self00 * _self11 - _self01 * _self10) * _t111, (_self02 * _self10 - _self00 * _self12) * _t111, (_self01 * _self12 - _self02 * _self11) * _t111, _t147);
    }

    /** Piece 4 of {@code invertProduct_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_unsafe_mulAdd_s7f31bc6f_3(long dest, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t141, double _t142, double _t143, double _t144, double _t145, double _t146, double _t147) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t132 * _t141 + (_t133 * _t142 + _t147 * _t143));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t135 * _t141 + (_t136 * _t142 + _t137 * _t143));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t120 * _t144 + (_t122 * _t145 + _t124 * _t146));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t132 * _t144 + (_t133 * _t145 + _t147 * _t146));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t135 * _t144 + (_t136 * _t145 + _t137 * _t146));
        return dest;
    }

    public static long invertProduct_degenerate(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.invertProduct_degenerate_unsafe(dest, src, other);
        Double3x3OpsKernelsSegment.invertProduct_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(other, 72L), 0L);
        return dest;
    }

    public static long invertProduct_degenerate_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_unsafe_fma(dest, src, other);
        return invertProduct_degenerate_unsafe_mulAdd(dest, src, other);
    }

    /** {@code invertProduct_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma(long dest, long src, long other) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        return invertProduct_degenerate_unsafe_fma_see1ccc65_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12));
    }

    /** Piece 2 of {@code invertProduct_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma_see1ccc65_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t0, double _t1, double _t2) {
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
        return invertProduct_degenerate_unsafe_fma_see1ccc65_2(dest, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78);
    }

    /** Piece 3 of {@code invertProduct_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma_see1ccc65_2(long dest, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98) {
        return invertProduct_degenerate_unsafe_fma_see1ccc65_3(dest, _t98, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_fma_see1ccc65_3(long dest, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109)));
        return dest;
    }

    /** {@code invertProduct_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd(long dest, long src, long other) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        return invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12));
    }

    /** Piece 2 of {@code invertProduct_degenerate_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t0, double _t1, double _t2) {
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
        return invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_2(dest, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78);
    }

    /** Piece 3 of {@code invertProduct_degenerate_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_2(long dest, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98) {
        return invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_3(dest, _t98, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long invertProduct_degenerate_unsafe_mulAdd_s373ec3ce_3(long dest, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        UnsafeOpsHolder.U.putDouble(dest, _t98 * _t99 + (_t116 * _t117 + _t102 * _t103));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t121 * _t99 + (_t122 * _t103 + _t117 * _t112));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t113 * _t99 + (_t123 * _t117 + _t115 * _t103));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t118 * _t98 + (_t116 * _t105 + _t119 * _t102));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t121 * _t118 + (_t122 * _t119 + _t112 * _t105));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t118 * _t113 + (_t123 * _t105 + _t119 * _t115));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t98 * _t107 + (_t116 * _t120 + _t102 * _t109));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t121 * _t107 + (_t122 * _t109 + _t120 * _t112));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t113 * _t107 + (_t123 * _t120 + _t115 * _t109));
        return dest;
    }

    public static long normal_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return normal_unsafe_fma(dest, src);
        return normal_unsafe_mulAdd(dest, src);
    }

    /** {@code normal_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long normal_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        return normal_unsafe_fma_s8eda2bc0_1(dest, src, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self20, -_self00 * _self21, -_self02 * _self11, -_self00 * _self12, -_self01 * _self10, _t28, _t29, _t30, java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30))));
    }

    /** Piece 2 of {@code normal_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long normal_unsafe_fma_s8eda2bc0_1(long dest, long src, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.normal_degenerate(dest, src);
        double _t35_inv = 1.0 / _t35;
        UnsafeOpsHolder.U.putDouble(dest, _t28 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 16L, (java.lang.Math.fma(_self01, _self12, _t16) - java.lang.Math.fma(_self02, _self11, _t16)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_t30 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 32L, (java.lang.Math.fma(_self00, _self22, _t14) - java.lang.Math.fma(_self02, _self20, _t14)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 40L, (java.lang.Math.fma(_self02, _self10, _t17) - java.lang.Math.fma(_self00, _self12, _t17)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t29 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 56L, (java.lang.Math.fma(_self01, _self20, _t15) - java.lang.Math.fma(_self00, _self21, _t15)) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 64L, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code normal_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long normal_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsAddress.normal_degenerate(dest, src);
        double _t35_inv = 1.0 / _t35;
        UnsafeOpsHolder.U.putDouble(dest, _t28 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        return normal_unsafe_mulAdd_sa1c3a121_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t30, _t35_inv);
    }

    /** Piece 2 of {@code normal_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long normal_unsafe_mulAdd_sa1c3a121_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t30, double _t35_inv) {
        UnsafeOpsHolder.U.putDouble(dest + 16L, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_t30 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 32L, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 40L, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t29 * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 56L, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        UnsafeOpsHolder.U.putDouble(dest + 64L, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static long normal_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.normal_degenerate_unsafe(dest, src);
        Double3x3OpsKernelsSegment.normal_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
        return dest;
    }

    public static long normal_degenerate_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        UnsafeOpsHolder.U.putDouble(dest, _sp0 * detCold(_t12, _t13, _t14, _t15));
        return normal_degenerate_unsafe_s315aaff8_1(dest, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate_unsafe}, split to fit the inline budget; reached only through it. */
    private static long normal_degenerate_unsafe_s315aaff8_1(long dest, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sp2 * detCold(_t17, _t18, _t12, _t13));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sp1 * detCold(_t16, _t18, _t20, _t15));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _sp0 * detCold(_t19, _t12, _t20, _t14));
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static double trace_unsafe(long src) {
        return UnsafeOpsHolder.U.getDouble(src + 64L) + (UnsafeOpsHolder.U.getDouble(src) + UnsafeOpsHolder.U.getDouble(src + 32L));
    }

    public static long transpose_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long add_unsafe(long dest, long src, long other) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
            double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _i * 8L, _eother + _eself);
        }
        return dest;
    }

    public static long mul_unsafe(long dest, long src, double scalar) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _i * 8L, scalar * _eself);
        }
        return dest;
    }

    public static long negate_unsafe(long dest, long src) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _i * 8L, -_eself);
        }
        return dest;
    }

    public static long sub_unsafe(long dest, long src, long other) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
            double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _i * 8L, _eself - _eother);
        }
        return dest;
    }

    public static long set_unsafe(long dest, long v) {
        for (int _i = 0; _i < 9; _i++) {
            double _ev = UnsafeOpsHolder.U.getDouble(v + _i * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _i * 8L, _ev);
        }
        return dest;
    }

    public static long setMat2x2_unsafe(long dest, long m) {
        double _m00 = UnsafeOpsHolder.U.getDouble(m);
        double _m10 = UnsafeOpsHolder.U.getDouble(m + 8L);
        double _m01 = UnsafeOpsHolder.U.getDouble(m + 16L);
        double _m11 = UnsafeOpsHolder.U.getDouble(m + 24L);
        UnsafeOpsHolder.U.putDouble(dest, _m00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _m10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _m01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _m11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long setMat2x3_unsafe(long dest, long m) {
        double _m00 = UnsafeOpsHolder.U.getDouble(m);
        double _m10 = UnsafeOpsHolder.U.getDouble(m + 8L);
        double _m01 = UnsafeOpsHolder.U.getDouble(m + 16L);
        double _m11 = UnsafeOpsHolder.U.getDouble(m + 24L);
        double _m02 = UnsafeOpsHolder.U.getDouble(m + 32L);
        double _m12 = UnsafeOpsHolder.U.getDouble(m + 40L);
        UnsafeOpsHolder.U.putDouble(dest, _m00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _m10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _m01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _m11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _m02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _m12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long setMat3x4_unsafe(long dest, long m) {
        double _m00 = UnsafeOpsHolder.U.getDouble(m);
        double _m01 = UnsafeOpsHolder.U.getDouble(m + 8L);
        double _m02 = UnsafeOpsHolder.U.getDouble(m + 16L);
        double _m10 = UnsafeOpsHolder.U.getDouble(m + 32L);
        double _m11 = UnsafeOpsHolder.U.getDouble(m + 40L);
        double _m12 = UnsafeOpsHolder.U.getDouble(m + 48L);
        double _m20 = UnsafeOpsHolder.U.getDouble(m + 64L);
        double _m21 = UnsafeOpsHolder.U.getDouble(m + 72L);
        double _m22 = UnsafeOpsHolder.U.getDouble(m + 80L);
        UnsafeOpsHolder.U.putDouble(dest, _m00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _m10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _m20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _m01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _m11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _m21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _m02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _m12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _m22);
        return dest;
    }

    public static long setMat4x4_unsafe(long dest, long m) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            int _lom = _l * 4;
            double _em0 = UnsafeOpsHolder.U.getDouble(m + _lom * 8L);
            double _em1 = UnsafeOpsHolder.U.getDouble(m + (_lom + 1) * 8L);
            double _em2 = UnsafeOpsHolder.U.getDouble(m + (_lom + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _em0);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _em1);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _em2);
        }
        return dest;
    }

    public static long withTranslation_unsafe(long dest, long src, double tX, double tY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, tX);
        UnsafeOpsHolder.U.putDouble(dest + 56L, tY);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long withTranslation_unsafe(long dest, long src, long t) {
        double _tx = UnsafeOpsHolder.U.getDouble(t);
        double _ty = UnsafeOpsHolder.U.getDouble(t + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _tx);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _ty);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long makeFromRigid_unsafe(long dest, double rRX, double rRY, double rRZ, double rRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_unsafe_mulAdd(dest, rRX, rRY, rRZ, rRW);
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = java.lang.Math.fma(-rRZ, _t4, 1.0);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(rRY, _t5, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(rRZ, _t5, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(rRY, _t5, -_t6));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(rRZ, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(rRZ, _t5, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(rRZ, _t3, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /**
     * {@code makeFromRigid_unsafe} with plain multiply-adds ({@code joml.useFma}). Shared by the
     * identical private paths of {@code makeFromRigid} and {@code makeFromDualQuat}; reached only
     * through them.
     */
    private static long makeFromRigid_unsafe_mulAdd(long dest, double rRX, double rRY, double rRZ, double rRW) {
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = 1.0 - rRZ * _t4;
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 8L, rRY * _t5 + _t6);
        UnsafeOpsHolder.U.putDouble(dest + 16L, rRZ * _t5 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 24L, rRY * _t5 - _t6);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 40L, rRZ * _t3 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 48L, rRZ * _t5 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 56L, rRZ * _t3 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static long makeFromTransform_unsafe(long dest, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromTransform_unsafe_mulAdd(dest, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(-java.lang.Math.fma(tRY, tRY, _t3), _t0, tSX));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(tRX, tRY, _t4) * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(tRX, tRZ, -_t5) * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(tRX, tRY, -_t4) * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, _t3), _t1, tSY));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(tRY, tRZ, _t6) * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(tRX, tRZ, _t5) * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(tRY, tRZ, -_t6) * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, tRY * tRY), _t2, tSZ));
        return dest;
    }

    /** {@code makeFromTransform_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeFromTransform_unsafe_mulAdd(long dest, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        UnsafeOpsHolder.U.putDouble(dest, tSX - (tRY * tRY + _t3) * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (tRX * tRY + _t4) * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, (tRX * tRZ - _t5) * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, (tRX * tRY - _t4) * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, tSY - (tRX * tRX + _t3) * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, (tRY * tRZ + _t6) * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, (tRX * tRZ + _t5) * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 56L, (tRY * tRZ - _t6) * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, tSZ - (tRX * tRX + tRY * tRY) * _t2);
        return dest;
    }

    public static long to2x2_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self11);
        return dest;
    }

    public static long to2x3_unsafe(long dest, long src) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _loself = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _loself * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_loself + 1) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eself0);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eself1);
        }
        return dest;
    }

    public static long to3x4_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 72L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 80L, _self22);
        UnsafeOpsHolder.U.putDouble(dest + 88L, 0.0);
        return dest;
    }

    public static long to4x4_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 72L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 80L, _self22);
        UnsafeOpsHolder.U.putDouble(dest + 88L, 0.0);
        return to4x4_unsafe_s575d5859_1(dest);
    }

    /** Piece 2 of {@code to4x4_unsafe}, split to fit the inline budget; reached only through it. */
    private static long to4x4_unsafe_s575d5859_1(long dest) {
        UnsafeOpsHolder.U.putDouble(dest + 96L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 104L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 112L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 120L, 1.0);
        return dest;
    }

    public static long toDualQuat_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t1 = 1.0 - _self00;
        double _t13 = _self22 + (_self00 + _self11);
        double _t14 = 1.0 + _t13;
        double _t15 = _self00 + (1.0 - _self11 - _self22);
        double _t16 = _self11 + (_t1 - _self22);
        double _t17 = _self22 + (_t1 - _self11);
        return toDualQuat_unsafe_s9f6c0bda_1(dest, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code toDualQuat_unsafe}, split to fit the inline budget; reached only through it. */
    private static long toDualQuat_unsafe_s9f6c0bda_1(long dest, double _self00, double _self11, double _self22, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t13 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t3);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t7);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t9);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t15));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t5);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t6);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t3);
            } else {
                if (_self11 > _self22) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t5);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t16));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t8);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t7);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t6);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t8);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t17));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t9);
                }
            }
        }
        return toDualQuat_unsafe_s9f6c0bda_2(dest);
    }

    /** Piece 3 of {@code toDualQuat_unsafe}, split to fit the inline budget; reached only through it. */
    private static long toDualQuat_unsafe_s9f6c0bda_2(long dest) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        return dest;
    }

    public static long toRigid_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_unsafe_fma(dest, src);
        return toRigid_unsafe_mulAdd(dest, src);
    }

    /** {@code toRigid_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toRigid_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = -_self11;
        double _t1 = -_self22;
        double _ct0 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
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
            UnsafeOpsHolder.U.putDouble(dest + 24L, _sp0 * _t31);
            UnsafeOpsHolder.U.putDouble(dest + 32L, _sp0 * _t51);
            UnsafeOpsHolder.U.putDouble(dest + 40L, _sp0 * _t52);
            UnsafeOpsHolder.U.putDouble(dest + 48L, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t62));
                UnsafeOpsHolder.U.putDouble(dest + 32L, _sp3 * _t49);
                UnsafeOpsHolder.U.putDouble(dest + 40L, _sp3 * _t50);
                UnsafeOpsHolder.U.putDouble(dest + 48L, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t49);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, 0.5 * java.lang.Math.sqrt(_t60));
                    UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _t27);
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp1 * _t51);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, _sp2 * _t27);
                    UnsafeOpsHolder.U.putDouble(dest + 40L, 0.5 * java.lang.Math.sqrt(_t61));
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp2 * _t52);
                }
            }
        }
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        return dest;
    }

    /** {@code toRigid_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toRigid_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = -_self11;
        double _t1 = -_self22;
        double _ct0 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toRigid_degenerate(dest, src);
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
            UnsafeOpsHolder.U.putDouble(dest + 24L, _sp0 * _t31);
            UnsafeOpsHolder.U.putDouble(dest + 32L, _sp0 * _t51);
            UnsafeOpsHolder.U.putDouble(dest + 40L, _sp0 * _t52);
            UnsafeOpsHolder.U.putDouble(dest + 48L, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t62));
                UnsafeOpsHolder.U.putDouble(dest + 32L, _sp3 * _t49);
                UnsafeOpsHolder.U.putDouble(dest + 40L, _sp3 * _t50);
                UnsafeOpsHolder.U.putDouble(dest + 48L, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t49);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, 0.5 * java.lang.Math.sqrt(_t60));
                    UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _t27);
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp1 * _t51);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t50);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, _sp2 * _t27);
                    UnsafeOpsHolder.U.putDouble(dest + 40L, 0.5 * java.lang.Math.sqrt(_t61));
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp2 * _t52);
                }
            }
        }
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        return dest;
    }

    public static long toRigid_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.toRigid_degenerate_unsafe(dest, src);
        Double3x3OpsKernelsSegment.toRigid_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 56L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
        return dest;
    }

    public static long toRigid_degenerate_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_unsafe_fma(dest, src);
        return toRigid_degenerate_unsafe_mulAdd(dest, src);
    }

    /** {@code toRigid_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toRigid_degenerate_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
            UnsafeOpsHolder.U.putDouble(dest + 24L, _sp0 * _t170);
            UnsafeOpsHolder.U.putDouble(dest + 32L, _sp0 * _t189);
            UnsafeOpsHolder.U.putDouble(dest + 40L, _sp0 * _t190);
            UnsafeOpsHolder.U.putDouble(dest + 48L, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t196));
                UnsafeOpsHolder.U.putDouble(dest + 32L, _sp3 * _t187);
                UnsafeOpsHolder.U.putDouble(dest + 40L, _sp3 * _t188);
                UnsafeOpsHolder.U.putDouble(dest + 48L, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t187);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, 0.5 * java.lang.Math.sqrt(_t197));
                    UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _t172);
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp1 * _t189);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t188);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, _sp2 * _t172);
                    UnsafeOpsHolder.U.putDouble(dest + 40L, 0.5 * java.lang.Math.sqrt(_t198));
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp2 * _t190);
                }
            }
        }
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        return dest;
    }

    /** {@code toRigid_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toRigid_degenerate_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
            UnsafeOpsHolder.U.putDouble(dest + 24L, _sp0 * _t170);
            UnsafeOpsHolder.U.putDouble(dest + 32L, _sp0 * _t189);
            UnsafeOpsHolder.U.putDouble(dest + 40L, _sp0 * _t190);
            UnsafeOpsHolder.U.putDouble(dest + 48L, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t196));
                UnsafeOpsHolder.U.putDouble(dest + 32L, _sp3 * _t187);
                UnsafeOpsHolder.U.putDouble(dest + 40L, _sp3 * _t188);
                UnsafeOpsHolder.U.putDouble(dest + 48L, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t187);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, 0.5 * java.lang.Math.sqrt(_t197));
                    UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _t172);
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp1 * _t189);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t188);
                    UnsafeOpsHolder.U.putDouble(dest + 32L, _sp2 * _t172);
                    UnsafeOpsHolder.U.putDouble(dest + 40L, 0.5 * java.lang.Math.sqrt(_t198));
                    UnsafeOpsHolder.U.putDouble(dest + 48L, _sp2 * _t190);
                }
            }
        }
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        return dest;
    }

    public static long toTransform_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_unsafe_fma(dest, src);
        return toTransform_unsafe_mulAdd(dest, src);
    }

    /** {@code toTransform_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toTransform_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t12 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t13 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t14 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t18 = java.lang.Math.sqrt(_t14);
        return toTransform_unsafe_fma_sdc3b4542_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), 1.0 / java.lang.Math.sqrt(_t13), _t18, 1.0 / _t18);
    }

    /** Piece 2 of {@code toTransform_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_fma_sdc3b4542_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17) {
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
        double _t47 = 1.0 + _t44;
        double _t59 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t47));
        return toTransform_unsafe_fma_sdc3b4542_2(dest, _self11, _self22, _t0, _t1, _t12, _t13, _t15, _t16, _t18, _t20, _t25, java.lang.Math.fma(_self12, _t16, _t24), java.lang.Math.fma(_self21, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, _t47, 1.0 - _t44, java.lang.Math.fma(_self01, _t15, _t45), java.lang.Math.fma(_self02, _t16, _t46), java.lang.Math.fma(_self02, _t16, -_t46), java.lang.Math.fma(-_self01, _t15, _t45), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t44)), _t59, 0.5 / java.lang.Math.sqrt(_t59));
    }

    /** Piece 3 of {@code toTransform_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_fma_sdc3b4542_2(long dest, double _self11, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t47, double _t48, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0) {
        double _t61 = java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t48));
        double _t62 = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t48));
        double _t63 = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        return toTransform_unsafe_fma_sdc3b4542_3(dest, _t12, _t13, _t18, _t20, _t25, _t28, _t32, _t33, _t43, _t44, _t51, _t52, _t53, _t58, _t59, _sp0, _t62, _sp1, _sp2, _sp3);
    }

    /** Piece 4 of {@code toTransform_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_fma_sdc3b4542_3(long dest, double _t12, double _t13, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t62, double _sp1, double _sp2, double _sp3) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t43 < 0.0 ? -_t18 : _t18);
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.sqrt(_t12));
        UnsafeOpsHolder.U.putDouble(dest + 72L, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** {@code toTransform_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toTransform_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t12 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t13 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t14 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsAddress.toTransform_degenerate(dest, src);
        double _t18 = java.lang.Math.sqrt(_t14);
        return toTransform_unsafe_mulAdd_sf9411683_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), 1.0 / java.lang.Math.sqrt(_t13), _t18, 1.0 / _t18);
    }

    /** Piece 2 of {@code toTransform_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_mulAdd_sf9411683_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17) {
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
        double _t47 = 1.0 + _t44;
        double _t48 = 1.0 - _t44;
        double _t59 = _self11 * _t15 + (_self22 * _t16 + _t47);
        return toTransform_unsafe_mulAdd_sf9411683_2(dest, _t12, _t13, _t18, _t20, _t25, _self12 * _t16 + _t24, _self21 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, _self01 * _t15 + _t45, _self02 * _t16 + _t46, _self02 * _t16 - _t46, _t45 - _self01 * _t15, _self11 * _t15 + (_self22 * _t16 + _t44), _t59, 0.5 / java.lang.Math.sqrt(_t59), _self11 * _t15 + (_t1 * _t16 + _t48), _self22 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47));
    }

    /** Piece 3 of {@code toTransform_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_mulAdd_sf9411683_2(long dest, double _t12, double _t13, double _t18, double _t20, double _t25, double _t28, double _t32, double _t33, double _t43, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _t63) {
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        return toTransform_unsafe_mulAdd_sf9411683_3(dest, _t12, _t13, _t18, _t20, _t25, _t32, _t33, _t43, _t44, _t52, _t53, _t58, _t59, _sp1, _sp2, _sp3);
    }

    /** Piece 4 of {@code toTransform_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long toTransform_unsafe_mulAdd_sf9411683_3(long dest, double _t12, double _t13, double _t18, double _t20, double _t25, double _t32, double _t33, double _t43, double _t44, double _t52, double _t53, double _t58, double _t59, double _sp1, double _sp2, double _sp3) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t43 < 0.0 ? -_t18 : _t18);
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.sqrt(_t12));
        UnsafeOpsHolder.U.putDouble(dest + 72L, java.lang.Math.sqrt(_t13));
        return dest;
    }

    public static long toTransform_degenerate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.toTransform_degenerate_unsafe(dest, src);
        Double3x3OpsKernelsSegment.toTransform_degenerate(VirtualMemoryHolder.virtualMemory().asSlice(dest, 80L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L);
        return dest;
    }

    public static long toTransform_degenerate_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_unsafe_fma(dest, src);
        return toTransform_degenerate_unsafe_mulAdd(dest, src);
    }

    /** {@code toTransform_degenerate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toTransform_degenerate_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t184 < 0.0 ? -_t50 : _t50);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        UnsafeOpsHolder.U.putDouble(dest + 72L, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    /** {@code toTransform_degenerate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long toTransform_degenerate_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        UnsafeOpsHolder.U.putDouble(dest, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t184 < 0.0 ? -_t50 : _t50);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        UnsafeOpsHolder.U.putDouble(dest + 72L, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    public static long decomposeRotation_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeRotation_unsafe_fma(dest, src);
        return decomposeRotation_unsafe_mulAdd(dest, src);
    }

    /** {@code decomposeRotation_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeRotation_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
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
        return decomposeRotation_unsafe_fma_s5297f7fa_1(dest, src, _self00 * _t9, _self10 * _t9, _self20 * _t9, _t38 * _t34, _t38 * _t33, _t38 * _t32);
    }

    /** Piece 2 of {@code decomposeRotation_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeRotation_unsafe_fma_s5297f7fa_1(long dest, long src, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44) {
        double _t51 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t43));
        double _t52 = java.lang.Math.fma(_t15, _t44, -(_t16 * _t42));
        double _t53 = java.lang.Math.fma(_t16, _t43, -(_t14 * _t44));
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(src + 64L), _t51, java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(src + 48L), _t52, UnsafeOpsHolder.U.getDouble(src + 56L) * _t53)) < 0.0) {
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
        return decomposeRotation_unsafe_fma_s5297f7fa_2(dest, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeRotation_unsafe_fma_s5297f7fa_2(long dest, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t66);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t72);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t62);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t78));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t61);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t71);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t61);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t79));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t69);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t72);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t71);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t69);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t80));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    /** {@code decomposeRotation_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeRotation_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -_self20;
        double _t1 = -_self00;
        double _t2 = -_self10;
        double _t9 = 1.0 / java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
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
        return decomposeRotation_unsafe_mulAdd_s6da5ce1b_1(dest, src, _self00 * _t9, _self10 * _t9, _self20 * _t9, _t38 * _t34, _t38 * _t33, _t38 * _t32);
    }

    /** Piece 2 of {@code decomposeRotation_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeRotation_unsafe_mulAdd_s6da5ce1b_1(long dest, long src, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44) {
        double _t51 = _t14 * _t42 - _t15 * _t43;
        double _t52 = _t15 * _t44 - _t16 * _t42;
        double _t53 = _t16 * _t43 - _t14 * _t44;
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (UnsafeOpsHolder.U.getDouble(src + 64L) * _t51 + (UnsafeOpsHolder.U.getDouble(src + 48L) * _t52 + UnsafeOpsHolder.U.getDouble(src + 56L) * _t53) < 0.0) {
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
        return decomposeRotation_unsafe_mulAdd_s6da5ce1b_2(dest, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeRotation_unsafe_mulAdd_s6da5ce1b_2(long dest, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            UnsafeOpsHolder.U.putDouble(dest, _sp0 * _t66);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _t72);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _t62);
            UnsafeOpsHolder.U.putDouble(dest + 24L, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                UnsafeOpsHolder.U.putDouble(dest, 0.5 * java.lang.Math.sqrt(_t78));
                UnsafeOpsHolder.U.putDouble(dest + 8L, _sp3 * _t61);
                UnsafeOpsHolder.U.putDouble(dest + 16L, _sp3 * _t71);
                UnsafeOpsHolder.U.putDouble(dest + 24L, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    UnsafeOpsHolder.U.putDouble(dest, _sp1 * _t61);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, 0.5 * java.lang.Math.sqrt(_t79));
                    UnsafeOpsHolder.U.putDouble(dest + 16L, _sp1 * _t69);
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _t72);
                } else {
                    UnsafeOpsHolder.U.putDouble(dest, _sp2 * _t71);
                    UnsafeOpsHolder.U.putDouble(dest + 8L, _sp2 * _t69);
                    UnsafeOpsHolder.U.putDouble(dest + 16L, 0.5 * java.lang.Math.sqrt(_t80));
                    UnsafeOpsHolder.U.putDouble(dest + 24L, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    public static long decomposeScale_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeScale_unsafe_fma(dest, src);
        return decomposeScale_unsafe_mulAdd(dest, src);
    }

    /** {@code decomposeScale_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeScale_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        return decomposeScale_unsafe_fma_s340113d2_1(dest, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, java.lang.Math.fma(_t1, _t24, _self21), java.lang.Math.fma(_t2, _t24, _self01), java.lang.Math.fma(_t0, _t24, _self11), -java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t18, _self12 * _t19)));
    }

    /** Piece 2 of {@code decomposeScale_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeScale_unsafe_fma_s340113d2_1(long dest, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t33) {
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
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t61)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t62, -(_t20 * _t60)), _self12 * java.lang.Math.fma(_t20, _t61, -(_t18 * _t62)))) < 0.0 ? -_t10 : _t10);
        return decomposeScale_unsafe_fma_s340113d2_2(dest, _t53, java.lang.Math.fma(_t66, _t62, _t37), java.lang.Math.fma(_t66, _t61, _t38), java.lang.Math.fma(_t66, _t60, _t39));
    }

    /** Piece 3 of {@code decomposeScale_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeScale_unsafe_fma_s340113d2_2(long dest, double _t53, double _t70, double _t71, double _t72) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t53);
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, _t72 * _t72))));
        return dest;
    }

    /** {@code decomposeScale_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeScale_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        return decomposeScale_unsafe_mulAdd_sadcb9cd3_1(dest, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, _t1 * _t24 + _self21, _t2 * _t24 + _self01, _t0 * _t24 + _self11, _t33, _t33 * _t20 + _self22);
    }

    /** Piece 2 of {@code decomposeScale_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeScale_unsafe_mulAdd_sadcb9cd3_1(long dest, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t33, double _t37) {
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
        double _t70 = _t66 * _t62 + _t37;
        double _t71 = _t66 * _t61 + _t38;
        double _t72 = _t66 * _t60 + _t39;
        UnsafeOpsHolder.U.putDouble(dest, _self22 * (_t18 * _t60 - _t19 * _t61) + (_self02 * (_t19 * _t62 - _t20 * _t60) + _self12 * (_t20 * _t61 - _t18 * _t62)) < 0.0 ? -_t10 : _t10);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t53);
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + _t72 * _t72)));
        return dest;
    }

    public static long decomposeScale_degenerate(long dest, long src) {
        return Double3x3Ops.decomposeScale(dest, src);
    }

    public static long decomposeSkew_unsafe(long dest, long src) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSkew_unsafe_fma(dest, src);
        return decomposeSkew_unsafe_mulAdd(dest, src);
    }

    /** {@code decomposeSkew_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSkew_unsafe_fma(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        return decomposeSkew_unsafe_fma_s6539706a_1(dest, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, java.lang.Math.fma(_t0, _t24, _self21), java.lang.Math.fma(_t1, _t24, _self01), java.lang.Math.fma(_t2, _t24, _self11), _t32, java.lang.Math.fma(-_t32, _t17, _self22));
    }

    /** Piece 2 of {@code decomposeSkew_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeSkew_unsafe_fma_s6539706a_1(long dest, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30, double _t32, double _t36) {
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
        return decomposeSkew_unsafe_fma_s6539706a_2(dest, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t79, _t79, _t80 * _t80))));
    }

    /** Piece 3 of {@code decomposeSkew_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long decomposeSkew_unsafe_fma_s6539706a_2(long dest, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t59)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t58, -(_t17 * _t60)), _self12 * java.lang.Math.fma(_t17, _t59, -(_t18 * _t58)))) < 0.0) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, _t85 * -_t32);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _t54 * -_t21);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, _t85 * _t32);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _t54 * _t21);
        }
        UnsafeOpsHolder.U.putDouble(dest, _t73 * _t85);
        return dest;
    }

    /** {@code decomposeSkew_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long decomposeSkew_unsafe_mulAdd(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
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
        double _t32 = _self22 * _t17 + (_self02 * _t18 + _self12 * _t19);
        return decomposeSkew_unsafe_mulAdd_s4970e4cb_1(dest, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, _t0 * _t24 + _self21, _t1 * _t24 + _self01, _t2 * _t24 + _self11, _t32, _self22 - _t32 * _t17, _self02 - _t32 * _t18);
    }

    /** Piece 2 of {@code decomposeSkew_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeSkew_unsafe_mulAdd_s4970e4cb_1(long dest, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30, double _t32, double _t36, double _t37) {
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
        return decomposeSkew_unsafe_mulAdd_s4970e4cb_2(dest, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(_t78 * _t78 + (_t79 * _t79 + _t80 * _t80)));
    }

    /** Piece 3 of {@code decomposeSkew_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long decomposeSkew_unsafe_mulAdd_s4970e4cb_2(long dest, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (_self22 * (_t18 * _t60 - _t19 * _t59) + (_self02 * (_t19 * _t58 - _t17 * _t60) + _self12 * (_t17 * _t59 - _t18 * _t58)) < 0.0) {
            UnsafeOpsHolder.U.putDouble(dest + 8L, _t85 * -_t32);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _t54 * -_t21);
        } else {
            UnsafeOpsHolder.U.putDouble(dest + 8L, _t85 * _t32);
            UnsafeOpsHolder.U.putDouble(dest + 16L, _t54 * _t21);
        }
        UnsafeOpsHolder.U.putDouble(dest, _t73 * _t85);
        return dest;
    }

    public static long makeIdentity_unsafe(long dest) {
        UnsafeOpsHolder.U.putDouble(dest, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long lerp_unsafe(long dest, long src, long other, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
                double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _i * 8L, java.lang.Math.fma(t, _eother - _eself, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
                double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _i * 8L, t * (_eother - _eself) + _eself);
            }
            return dest;
        }
    }

    public static long mul_unsafe(long dest, long src, long right) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mul_unsafe_fma(dest, src, right);
        return mul_unsafe_mulAdd(dest, src, right);
    }

    /** {@code mul_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_fma(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = UnsafeOpsHolder.U.getDouble(right + _lo * 8L);
            double _eright1 = UnsafeOpsHolder.U.getDouble(right + (_lo + 1) * 8L);
            double _eright2 = UnsafeOpsHolder.U.getDouble(right + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21)));
        }
        return dest;
    }

    /** {@code mul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mul_unsafe_mulAdd(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = UnsafeOpsHolder.U.getDouble(right + _lo * 8L);
            double _eright1 = UnsafeOpsHolder.U.getDouble(right + (_lo + 1) * 8L);
            double _eright2 = UnsafeOpsHolder.U.getDouble(right + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21));
        }
        return dest;
    }

    public static long mulMat2x2_unsafe(long dest, long src, long right) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_unsafe_fma(dest, src, right);
        return mulMat2x2_unsafe_mulAdd(dest, src, right);
    }

    /** {@code mulMat2x2_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat2x2_unsafe_fma(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _right00 = UnsafeOpsHolder.U.getDouble(right);
        double _right10 = UnsafeOpsHolder.U.getDouble(right + 8L);
        double _right01 = UnsafeOpsHolder.U.getDouble(right + 16L);
        double _right11 = UnsafeOpsHolder.U.getDouble(right + 24L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        return mulMat2x2_unsafe_fma_s63e69d83_1(dest, _self20, _self21, _self02, _self12, _self22, _right01, _right11);
    }

    /** Piece 2 of {@code mulMat2x2_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long mulMat2x2_unsafe_fma_s63e69d83_1(long dest, double _self20, double _self21, double _self02, double _self12, double _self22, double _right01, double _right11) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code mulMat2x2_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat2x2_unsafe_mulAdd(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _right00 = UnsafeOpsHolder.U.getDouble(right);
        double _right10 = UnsafeOpsHolder.U.getDouble(right + 8L);
        double _right01 = UnsafeOpsHolder.U.getDouble(right + 16L);
        double _right11 = UnsafeOpsHolder.U.getDouble(right + 24L);
        UnsafeOpsHolder.U.putDouble(dest, _right00 * _self00 + _right10 * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _right00 * _self10 + _right10 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _right00 * _self20 + _right10 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _right01 * _self00 + _right11 * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _right01 * _self10 + _right11 * _self11);
        return mulMat2x2_unsafe_mulAdd_sc377e3cc_1(dest, _self20, _self21, _self02, _self12, _self22, _right01, _right11);
    }

    /** Piece 2 of {@code mulMat2x2_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long mulMat2x2_unsafe_mulAdd_sc377e3cc_1(long dest, double _self20, double _self21, double _self02, double _self12, double _self22, double _right01, double _right11) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _right01 * _self20 + _right11 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long mulMat2x3_unsafe(long dest, long src, long right) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_unsafe_fma(dest, src, right);
        return mulMat2x3_unsafe_mulAdd(dest, src, right);
    }

    /** {@code mulMat2x3_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat2x3_unsafe_fma(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _right00 = UnsafeOpsHolder.U.getDouble(right);
        double _right10 = UnsafeOpsHolder.U.getDouble(right + 8L);
        double _right01 = UnsafeOpsHolder.U.getDouble(right + 16L);
        double _right11 = UnsafeOpsHolder.U.getDouble(right + 24L);
        double _right02 = UnsafeOpsHolder.U.getDouble(right + 32L);
        double _right12 = UnsafeOpsHolder.U.getDouble(right + 40L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        return mulMat2x3_unsafe_fma_s34c7aaaa_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right01, _right11, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long mulMat2x3_unsafe_fma_s34c7aaaa_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right01, double _right11, double _right02, double _right12) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_right02, _self20, java.lang.Math.fma(_right12, _self21, _self22)));
        return dest;
    }

    /** {@code mulMat2x3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulMat2x3_unsafe_mulAdd(long dest, long src, long right) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _right00 = UnsafeOpsHolder.U.getDouble(right);
        double _right10 = UnsafeOpsHolder.U.getDouble(right + 8L);
        double _right01 = UnsafeOpsHolder.U.getDouble(right + 16L);
        double _right11 = UnsafeOpsHolder.U.getDouble(right + 24L);
        double _right02 = UnsafeOpsHolder.U.getDouble(right + 32L);
        double _right12 = UnsafeOpsHolder.U.getDouble(right + 40L);
        UnsafeOpsHolder.U.putDouble(dest, _right00 * _self00 + _right10 * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _right00 * _self10 + _right10 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _right00 * _self20 + _right10 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _right01 * _self00 + _right11 * _self01);
        return mulMat2x3_unsafe_mulAdd_sc856cc7_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right01, _right11, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long mulMat2x3_unsafe_mulAdd_sc856cc7_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right01, double _right11, double _right02, double _right12) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, _right01 * _self10 + _right11 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _right01 * _self20 + _right11 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _right02 * _self00 + (_right12 * _self01 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _right02 * _self10 + (_right12 * _self11 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _right02 * _self20 + (_right12 * _self21 + _self22));
        return dest;
    }

    public static long preMul_unsafe(long dest, long src, long other) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMul_unsafe_fma(dest, src, other);
        return preMul_unsafe_mulAdd(dest, src, other);
    }

    /** {@code preMul_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_fma(long dest, long src, long other) {
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, java.lang.Math.fma(_other22, _eself2, java.lang.Math.fma(_other20, _eself0, _other21 * _eself1)));
        }
        return dest;
    }

    /** {@code preMul_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMul_unsafe_mulAdd(long dest, long src, long other) {
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other20 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other21 = UnsafeOpsHolder.U.getDouble(other + 40L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 48L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 56L);
        double _other22 = UnsafeOpsHolder.U.getDouble(other + 64L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _other22 * _eself2 + (_other20 * _eself0 + _other21 * _eself1));
        }
        return dest;
    }

    public static long preMulMat2x2_unsafe(long dest, long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_unsafe_mulAdd(dest, src, other);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 24L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x2_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMulMat2x2_unsafe_mulAdd(long dest, long src, long other) {
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 24L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _other00 * _eself0 + _other01 * _eself1);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _other10 * _eself0 + _other11 * _eself1);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long preMulMat2x3_unsafe(long dest, long src, long other) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_unsafe_mulAdd(dest, src, other);
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 40L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preMulMat2x3_unsafe_mulAdd(long dest, long src, long other) {
        double _other00 = UnsafeOpsHolder.U.getDouble(other);
        double _other10 = UnsafeOpsHolder.U.getDouble(other + 8L);
        double _other01 = UnsafeOpsHolder.U.getDouble(other + 16L);
        double _other11 = UnsafeOpsHolder.U.getDouble(other + 24L);
        double _other02 = UnsafeOpsHolder.U.getDouble(other + 32L);
        double _other12 = UnsafeOpsHolder.U.getDouble(other + 40L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long addScaled_unsafe(long dest, long src, long other, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
                double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _i * 8L, java.lang.Math.fma(weight, _eother, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = UnsafeOpsHolder.U.getDouble(src + _i * 8L);
                double _eother = UnsafeOpsHolder.U.getDouble(other + _i * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _i * 8L, weight * _eother + _eself);
            }
            return dest;
        }
    }

    public static long makeOuterProduct_unsafe(long dest, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        UnsafeOpsHolder.U.putDouble(dest, colX * rowX);
        UnsafeOpsHolder.U.putDouble(dest + 8L, colY * rowX);
        UnsafeOpsHolder.U.putDouble(dest + 16L, colZ * rowX);
        UnsafeOpsHolder.U.putDouble(dest + 24L, colX * rowY);
        UnsafeOpsHolder.U.putDouble(dest + 32L, colY * rowY);
        UnsafeOpsHolder.U.putDouble(dest + 40L, colZ * rowY);
        UnsafeOpsHolder.U.putDouble(dest + 48L, colX * rowZ);
        UnsafeOpsHolder.U.putDouble(dest + 56L, colY * rowZ);
        UnsafeOpsHolder.U.putDouble(dest + 64L, colZ * rowZ);
        return dest;
    }

    public static long makeOuterProduct_unsafe(long dest, long col, long row) {
        double _colx = UnsafeOpsHolder.U.getDouble(col);
        double _coly = UnsafeOpsHolder.U.getDouble(col + 8L);
        double _colz = UnsafeOpsHolder.U.getDouble(col + 16L);
        double _rowx = UnsafeOpsHolder.U.getDouble(row);
        double _rowy = UnsafeOpsHolder.U.getDouble(row + 8L);
        double _rowz = UnsafeOpsHolder.U.getDouble(row + 16L);
        UnsafeOpsHolder.U.putDouble(dest, _colx * _rowx);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _coly * _rowx);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _colz * _rowx);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _colx * _rowy);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _coly * _rowy);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _colz * _rowy);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _colx * _rowz);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _coly * _rowz);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _colz * _rowz);
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        Double3x3OpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t25 = lookAlong_lh_unsafe_fma_sdf0896b4_1(upX, upY, upZ, _t18, _t19, _t20);
        lookAlong_lh_unsafe_fma_sdf0896b4_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    /** Part 1 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_unsafe_fma_sdf0896b4_1(double upX, double upY, double upZ, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        return _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static void lookAlong_lh_unsafe_fma_sdf0896b4_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return lookAlong_lh_unsafe_mulAdd_sfb4f7db7_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_sfb4f7db7_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        Double3x3OpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_fma_s5d422ade_2(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_fma_s5d422ade_1(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_fma_s5d422ade_1(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s5d422ade_2(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_mulAdd_sa8b101a1_2(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_mulAdd_sa8b101a1_1(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_mulAdd_sa8b101a1_1(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sa8b101a1_2(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dir, up);
        Double3x3OpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dir, up);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dir, up);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_unsafe_fma_s96ce96ea_1(dest, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s96ce96ea_1(long dest, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        return lookAlong_lh_unsafe_fma_s96ce96ea_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s96ce96ea_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_unsafe_mulAdd_se2d36c15_1(dest, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_se2d36c15_1(long dest, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        return lookAlong_lh_unsafe_mulAdd_se2d36c15_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_se2d36c15_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dir, up);
        Double3x3OpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dir, up);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dir, up);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_fma_s5403cc14_2(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_fma_s5403cc14_1(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_fma_s5403cc14_1(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s5403cc14_2(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_mulAdd_sfcfb9957_2(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_mulAdd_sfcfb9957_1(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_mulAdd_sfcfb9957_1(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_sfcfb9957_2(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        Double3x3OpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t25 = lookAlong_lh_unsafe_fma_sf304bc97_1(upX, upY, upZ, epsilon, _t18, _t19, _t20);
        lookAlong_lh_unsafe_fma_sf304bc97_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    /** Part 1 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_unsafe_fma_sf304bc97_1(double upX, double upY, double upZ, double epsilon, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        return _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static void lookAlong_lh_unsafe_fma_sf304bc97_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return lookAlong_lh_unsafe_mulAdd_s136adba4_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s136adba4_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        Double3x3OpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_fma_s8ac55e65_2(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_fma_s8ac55e65_1(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_fma_s8ac55e65_1(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s8ac55e65_2(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_mulAdd_s3d7cbd42_2(dest, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_mulAdd_s3d7cbd42_1(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_mulAdd_s3d7cbd42_1(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s3d7cbd42_2(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static long lookAlong_lh(long dest, long src, long dir, long up, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(dest, src, dir, up, epsilon);
        Double3x3OpsKernelsSegment.lookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L, epsilon);
        return dest;
    }

    public static long lookAlong_lh_unsafe(long dest, long src, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_unsafe_fma(dest, src, dir, up, epsilon);
        return lookAlong_lh_unsafe_mulAdd(dest, src, dir, up, epsilon);
    }

    /** {@code lookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_fma(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_unsafe_fma_s13a9f121_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s13a9f121_1(long dest, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18) {
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        return lookAlong_lh_unsafe_fma_s13a9f121_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, java.lang.Math.fma(_t14, _t26, -(_t12 * _t27)), java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_fma_s13a9f121_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_unsafe_mulAdd_s1044c1e6_1(dest, epsilon, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s1044c1e6_1(long dest, double epsilon, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        return lookAlong_lh_unsafe_mulAdd_s1044c1e6_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, _t12 * _t28 - _t13 * _t26);
    }

    /** Piece 3 of {@code lookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_lh_unsafe_mulAdd_s1044c1e6_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static long lookAlong_rh(long dest, long src, long dir, long up, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(dest, src, dir, up, epsilon);
        Double3x3OpsKernelsSegment.lookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(src, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L, epsilon);
        return dest;
    }

    public static long lookAlong_rh_unsafe(long dest, long src, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_unsafe_fma(dest, src, dir, up, epsilon);
        return lookAlong_rh_unsafe_mulAdd(dest, src, dir, up, epsilon);
    }

    /** {@code lookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_fma(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        return lookAlong_rh_unsafe_fma_s7c0d0f7_3(dest, src, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_fma_s7c0d0f7_1(long dest, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s7c0d0f7_2(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** Piece 2 of {@code lookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_fma_s7c0d0f7_3(long dest, long src, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21) {
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_fma_s7c0d0f7_2(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_fma_s7c0d0f7_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** {@code lookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _t0 = -UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t1 = -UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t2 = -UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_unsafe_mulAdd_s8bb0b544_2(dest, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_unsafe_mulAdd_s8bb0b544_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_unsafe_mulAdd_s8bb0b544_1(long dest, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long lookAlong_rh_unsafe_mulAdd_s8bb0b544_2(long dest, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static long makeFromDualQuat_unsafe(long dest, double dqRX, double dqRY, double dqRZ, double dqRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_unsafe_mulAdd(dest, dqRX, dqRY, dqRZ, dqRW);
        double _t0 = -dqRY;
        double _t2 = -dqRX;
        double _t3 = dqRY + dqRY;
        double _t4 = dqRZ + dqRZ;
        double _t5 = dqRX + dqRX;
        double _t6 = dqRW * _t4;
        double _t7 = dqRW * _t3;
        double _t8 = dqRW * _t5;
        double _t9 = java.lang.Math.fma(-dqRZ, _t4, 1.0);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(dqRY, _t5, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(dqRZ, _t5, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(dqRY, _t5, -_t6));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(dqRZ, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(dqRZ, _t5, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(dqRZ, _t3, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    public static long makeOrtho_unsafe(long dest, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        UnsafeOpsHolder.U.putDouble(dest, _t0_inv + _t0_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t1_inv + _t1_inv);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, -(left + right) * _t0_inv);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -(bottom + top) * _t1_inv);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeRotation_unsafe(long dest, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putDouble(dest, _t0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeRotationAxis_unsafe(long dest, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_unsafe_mulAdd(dest, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t13 = java.lang.Math.fma(-axisY, _t0, axisY);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(axisX, _t12, _t0));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(axisY, _t12, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(axisZ, _t12, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(axisY, _t12, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(axisY, _t13, _t0));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(axisZ, _t13, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(axisZ, _t12, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(axisZ, _t13, -_t9));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationAxis_unsafe_mulAdd(long dest, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = axisX * (1 - _t0);
        double _t13 = axisY * (1 - _t0);
        UnsafeOpsHolder.U.putDouble(dest, axisX * _t12 + _t0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, axisY * _t12 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 16L, axisZ * _t12 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 24L, axisY * _t12 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 32L, axisY * _t13 + _t0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, axisZ * _t13 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 48L, axisZ * _t12 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 56L, axisZ * _t13 - _t9);
        UnsafeOpsHolder.U.putDouble(dest + 64L, axisZ * (axisZ * (1 - _t0)) + _t0);
        return dest;
    }

    public static long makeRotationAxis_unsafe(long dest, long axis, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_unsafe_mulAdd(dest, axis, angle);
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t13 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_axisx, _t12, _t0));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_axisy, _t12, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_axisz, _t12, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_axisy, _t12, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_axisy, _t13, _t0));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_axisz, _t13, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_axisz, _t12, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_axisz, _t13, -_t9));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationAxis_unsafe_mulAdd(long dest, long axis, double angle) {
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = _axisx * (1 - _t0);
        double _t13 = _axisy * (1 - _t0);
        UnsafeOpsHolder.U.putDouble(dest, _axisx * _t12 + _t0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _axisy * _t12 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _axisz * _t12 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _axisy * _t12 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _axisy * _t13 + _t0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _axisz * _t13 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _axisz * _t12 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _axisz * _t13 - _t9);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _axisz * (_axisz * (1 - _t0)) + _t0);
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        return makeRotationLookAlong_lh_unsafe_fma_s1ac5f254_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma_s1ac5f254_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t28 - _t13 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        return makeRotationLookAlong_lh_unsafe_mulAdd_s1fb56b27_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd_s1fb56b27_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t14 * _t27 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        return makeRotationLookAlong_rh_unsafe_fma_s528c9166_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma_s528c9166_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        return makeRotationLookAlong_rh_unsafe_mulAdd_s3a18c539_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd_s3a18c539_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dir, up);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dir, up);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dir, up);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_lh_unsafe_fma_s61209f8a_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma_s61209f8a_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_lh_unsafe_mulAdd_sbd37ae05_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd_sbd37ae05_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t28 - _t13 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t14 * _t27 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dir, up);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dir, up);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dir, up);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_rh_unsafe_fma_sf11f4e7c_1(dest, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma_sf11f4e7c_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_rh_unsafe_mulAdd_s24c40fcf_1(dest, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd_s24c40fcf_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        return makeRotationLookAlong_lh_unsafe_fma_s4464a5b7_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma_s4464a5b7_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t28 - _t13 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        return makeRotationLookAlong_lh_unsafe_mulAdd_s111723f4_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd_s111723f4_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t14 * _t27 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        return makeRotationLookAlong_rh_unsafe_fma_se775cc5d_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma_se775cc5d_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        return makeRotationLookAlong_rh_unsafe_mulAdd_s9d84302a_1(dest, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd_s9d84302a_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    public static long makeRotationLookAlong_lh(long dest, long dir, long up, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(dest, dir, up, epsilon);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_lh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_lh_unsafe(long dest, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_unsafe_fma(dest, dir, up, epsilon);
        return makeRotationLookAlong_lh_unsafe_mulAdd(dest, dir, up, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_lh_unsafe_fma_sd8be2141_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_fma_sd8be2141_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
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
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t28 - _t13 * _t27);
        return makeRotationLookAlong_lh_unsafe_mulAdd_s8588a676_1(dest, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_lh_unsafe_mulAdd_s8588a676_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t14 * _t27 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationLookAlong_rh(long dest, long dir, long up, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(dest, dir, up, epsilon);
        Double3x3OpsKernelsSegment.makeRotationLookAlong_rh(VirtualMemoryHolder.virtualMemory().asSlice(dest, 72L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(dir, 24L), 0L, VirtualMemoryHolder.virtualMemory().asSlice(up, 24L), 0L, epsilon);
        return dest;
    }

    public static long makeRotationLookAlong_rh_unsafe(long dest, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_unsafe_fma(dest, dir, up, epsilon);
        return makeRotationLookAlong_rh_unsafe_mulAdd(dest, dir, up, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        return makeRotationLookAlong_rh_unsafe_fma_s6ae5b88f_1(dest, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t20 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_fma_s6ae5b88f_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t12 * _t27 - _t13 * _t28);
        return makeRotationLookAlong_rh_unsafe_mulAdd_sa724bb6c_1(dest, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationLookAlong_rh_unsafe_mulAdd_sa724bb6c_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t14);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_t13);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_t12);
        return dest;
    }

    public static long makeRotationQuat_unsafe(long dest, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_unsafe_mulAdd(dest, qX, qY, qZ, qW);
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = java.lang.Math.fma(-qZ, _t4, 1.0);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(qY, _t5, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(qZ, _t5, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(qY, _t5, -_t6));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(qZ, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(qZ, _t5, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(qZ, _t3, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationQuat_unsafe_mulAdd(long dest, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = 1.0 - qZ * _t4;
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 8L, qY * _t5 + _t6);
        UnsafeOpsHolder.U.putDouble(dest + 16L, qZ * _t5 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 24L, qY * _t5 - _t6);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 40L, qZ * _t3 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 48L, qZ * _t5 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 56L, qZ * _t3 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static long makeRotationQuat_unsafe(long dest, long q) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_unsafe_fma(dest, q);
        return makeRotationQuat_unsafe_mulAdd(dest, q);
    }

    /** {@code makeRotationQuat_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationQuat_unsafe_fma(long dest, long q) {
        double _qx = UnsafeOpsHolder.U.getDouble(q);
        double _qy = UnsafeOpsHolder.U.getDouble(q + 8L);
        double _qz = UnsafeOpsHolder.U.getDouble(q + 16L);
        double _qw = UnsafeOpsHolder.U.getDouble(q + 24L);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = java.lang.Math.fma(-_qz, _t4, 1.0);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t0, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_qy, _t5, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_qz, _t5, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_qy, _t5, -_t6));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t2, _t5, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_qz, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_qz, _t5, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_qz, _t3, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationQuat_unsafe_mulAdd(long dest, long q) {
        double _qx = UnsafeOpsHolder.U.getDouble(q);
        double _qy = UnsafeOpsHolder.U.getDouble(q + 8L);
        double _qz = UnsafeOpsHolder.U.getDouble(q + 16L);
        double _qw = UnsafeOpsHolder.U.getDouble(q + 24L);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = 1.0 - _qz * _t4;
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t3 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _qy * _t5 + _t6);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _qz * _t5 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _qy * _t5 - _t6);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t2 * _t5 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _qz * _t3 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _qz * _t5 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _qz * _t3 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static long makeRotationTowards_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationTowards_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_unsafe_fma_s8a5730a7_1(dest, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_fma_s8a5730a7_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_unsafe_mulAdd_sc37f517e_1(dest, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd_sc37f517e_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationTowards_unsafe(long dest, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_unsafe_fma(dest, dir, up);
        return makeRotationTowards_unsafe_mulAdd(dest, dir, up);
    }

    /** {@code makeRotationTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_fma(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t28 = _t20 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        return makeRotationTowards_unsafe_fma_se4ab2385_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_fma_se4ab2385_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd(long dest, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        return makeRotationTowards_unsafe_mulAdd_s1180c334_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd_s1180c334_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationTowards_unsafe(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_unsafe_fma(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationTowards_unsafe_mulAdd(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_fma(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_unsafe_fma_s7ef54974_1(dest, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_fma_s7ef54974_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd(long dest, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_unsafe_mulAdd_sfa0a4f05_1(dest, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd_sfa0a4f05_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationTowards_unsafe(long dest, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_unsafe_fma(dest, dir, up, epsilon);
        return makeRotationTowards_unsafe_mulAdd(dest, dir, up, epsilon);
    }

    /** {@code makeRotationTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_fma(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t28 = _t20 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        return makeRotationTowards_unsafe_fma_sf0047bf6_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t19 * _t25, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_fma_sf0047bf6_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd(long dest, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, _t26);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t28);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t27);
        return makeRotationTowards_unsafe_mulAdd_s9ba10917_1(dest, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long makeRotationTowards_unsafe_mulAdd_s9ba10917_1(long dest, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t12 * _t27 - _t13 * _t28);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t13 * _t26 - _t14 * _t27);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t14 * _t28 - _t12 * _t26);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t14);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t13);
        return dest;
    }

    public static long makeRotationX_unsafe(long dest, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putDouble(dest, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t0);
        return dest;
    }

    public static long makeRotationXYZ_unsafe(long dest, double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_unsafe_mulAdd(dest, angleX, angleY, angleZ);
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t6, _t3, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t9, -_t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t2 * -_t0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t8, -_t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t7, _t3, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t3);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t4 * -_t0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationXYZ_unsafe_mulAdd(long dest, double angleX, double angleY, double angleZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t6 * _t3 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t8 - _t9 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t2 * -_t0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t9 - _t8 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t7 * _t3 + _t6);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t3);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t4 * -_t0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t0);
        return dest;
    }

    public static long makeRotationXZY_unsafe(long dest, double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_unsafe_mulAdd(dest, angleX, angleZ, angleY);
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t6, _t2, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t9, _t2, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_t2);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t4 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t5 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t3 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t8, _t2, -_t9));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t7, _t2, _t6));
        return dest;
    }

    /** {@code makeRotationXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationXZY_unsafe_mulAdd(long dest, double angleX, double angleZ, double angleY) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t6 * _t2 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t9 * _t2 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_t2);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t4 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t5 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t3 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t8 * _t2 - _t9);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t7 * _t2 + _t6);
        return dest;
    }

    public static long makeRotationY_unsafe(long dest, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        UnsafeOpsHolder.U.putDouble(dest, _t0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t0);
        return dest;
    }

    public static long makeRotationYXZ_unsafe(long dest, double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_unsafe_mulAdd(dest, angleY, angleX, angleZ);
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
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t6, _t2, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t5);
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_t9, _t2, -_t8));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t8, _t2, -_t9));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t5 * _t4);
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t7, _t2, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t5);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationYXZ_unsafe_mulAdd(long dest, double angleY, double angleX, double angleZ) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t6 * _t2 + _t7);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t1 * _t5);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t9 * _t2 - _t8);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t8 * _t2 - _t9);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t5 * _t4);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t7 * _t2 + _t6);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t0 * _t5);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t3);
        return dest;
    }

    public static long makeRotationYZX_unsafe(long dest, double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_unsafe_mulAdd(dest, angleY, angleZ, angleX);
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t3);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t5 * -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t6, -_t3, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t2 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_t9, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t8, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t4 * -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_t7, -_t3, _t6));
        return dest;
    }

    /** {@code makeRotationYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationYZX_unsafe_mulAdd(long dest, double angleY, double angleZ, double angleX) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t3);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t5 * -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t7 - _t6 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t2 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t9 * _t3 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t8 * _t3 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t4 * -_t1);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t6 - _t7 * _t3);
        return dest;
    }

    public static long makeRotationZXY_unsafe(long dest, double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_unsafe_mulAdd(dest, angleZ, angleX, angleY);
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
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_t6, -_t2, _t7));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_t9, _t2, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t0 * -_t5);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t1 * -_t5);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t5 * _t4);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t8, _t2, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t7, -_t2, _t6));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationZXY_unsafe_mulAdd(long dest, double angleZ, double angleX, double angleY) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t7 - _t6 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t9 * _t2 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _t0 * -_t5);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t1 * -_t5);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t5 * _t4);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t8 * _t2 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t6 - _t7 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t3);
        return dest;
    }

    public static long makeRotationZYX_unsafe(long dest, double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_unsafe_mulAdd(dest, angleZ, angleY, angleX);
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t4 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t3);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_t6, _t3, -_t7));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_t9, _t3, _t8));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_t8, _t3, _t9));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_t7, _t3, -_t6));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long makeRotationZYX_unsafe_mulAdd(long dest, double angleZ, double angleY, double angleX) {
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
        UnsafeOpsHolder.U.putDouble(dest, _t0 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _t4 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_t3);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _t6 * _t3 - _t7);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _t9 * _t3 + _t8);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _t2 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _t8 * _t3 + _t9);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _t7 * _t3 - _t6);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _t5 * _t0);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, double vX, double vY) {
        UnsafeOpsHolder.U.putDouble(dest, vX);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, vY);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        UnsafeOpsHolder.U.putDouble(dest, _vx);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _vy);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeScaling_unsafe(long dest, double s) {
        UnsafeOpsHolder.U.putDouble(dest, s);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeTranslation_unsafe(long dest, double vX, double vY) {
        UnsafeOpsHolder.U.putDouble(dest, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, vX);
        UnsafeOpsHolder.U.putDouble(dest + 56L, vY);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long makeTranslation_unsafe(long dest, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        UnsafeOpsHolder.U.putDouble(dest, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 8L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 32L, 1.0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, 0.0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _vx);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _vy);
        UnsafeOpsHolder.U.putDouble(dest + 64L, 1.0);
        return dest;
    }

    public static long ortho_unsafe(long dest, long src, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho_unsafe_fma(dest, src, left, right, bottom, top);
        return ortho_unsafe_mulAdd(dest, src, left, right, bottom, top);
    }

    /** {@code ortho_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long ortho_unsafe_fma(long dest, long src, double left, double right, double bottom, double top) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        UnsafeOpsHolder.U.putDouble(dest, _sp0 * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sp1 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02)));
        return ortho_unsafe_fma_sb90e73f8_1(dest, _self10, _self20, _self11, _self21, _self12, _self22, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long ortho_unsafe_fma_sb90e73f8_1(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _sp2, double _sp3) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self22)));
        return dest;
    }

    /** {@code ortho_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long ortho_unsafe_mulAdd(long dest, long src, double left, double right, double bottom, double top) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        UnsafeOpsHolder.U.putDouble(dest, _sp0 * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sp0 * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sp0 * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sp1 * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sp1 * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _sp1 * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 - _self00 * _sp2 - _self01 * _sp3);
        return ortho_unsafe_mulAdd_sf843c983_1(dest, _self10, _self20, _self11, _self21, _self12, _self22, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long ortho_unsafe_mulAdd_sf843c983_1(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _sp2, double _sp3) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 - _self10 * _sp2 - _self11 * _sp3);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static long preRotate_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_unsafe_fma(dest, src, angle);
        return preRotate_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code preRotate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotate_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preRotate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotate_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self00 * _t1 + _self10 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 - _self11 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self01 * _t1 + _self11 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t0 - _self12 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self02 * _t1 + _self12 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preRotateAround_unsafe(long dest, long src, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_unsafe_fma(dest, src, angle, pivotX, pivotY);
        return preRotateAround_unsafe_mulAdd(dest, src, angle, pivotX, pivotY);
    }

    /** {@code preRotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_fma(long dest, long src, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        double _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        return preRotateAround_unsafe_fma_sb37d9cd5_1(dest, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preRotateAround_unsafe_fma_sb37d9cd5_1(long dest, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preRotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_mulAdd(long dest, long src, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        UnsafeOpsHolder.U.putDouble(dest, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        return preRotateAround_unsafe_mulAdd_sd62d2a04_1(dest, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preRotateAround_unsafe_mulAdd_sd62d2a04_1(long dest, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preRotateAround_unsafe(long dest, long src, long pivot, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_unsafe_fma(dest, src, pivot, angle);
        return preRotateAround_unsafe_mulAdd(dest, src, pivot, angle);
    }

    /** {@code preRotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_fma(long dest, long src, long pivot, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1);
        double _t11 = java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        return preRotateAround_unsafe_fma_seabe97b2_1(dest, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preRotateAround_unsafe_fma_seabe97b2_1(long dest, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preRotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAround_unsafe_mulAdd(long dest, long src, long pivot, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = _pivotx * _t9 + _pivoty * _t1;
        double _t11 = _pivoty * _t9 - _pivotx * _t1;
        UnsafeOpsHolder.U.putDouble(dest, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        return preRotateAround_unsafe_mulAdd_s3294ded7_1(dest, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preRotateAround_unsafe_mulAdd_s3294ded7_1(long dest, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preRotateAxis_unsafe(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_unsafe_fma(dest, src, angle, axisX, axisY, axisZ);
        return preRotateAxis_unsafe_mulAdd(dest, src, angle, axisX, axisY, axisZ);
    }

    /** {@code preRotateAxis_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAxis_unsafe_fma(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return preRotateAxis_unsafe_fma_sa20b47db_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisZ, _t14, -_t8));
    }

    /** Piece 2 of {@code preRotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preRotateAxis_unsafe_fma_sa20b47db_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAxis_unsafe_mulAdd(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t20 = axisZ * _t14 + _t8;
        double _t23 = axisY * _t14 - _t9;
        UnsafeOpsHolder.U.putDouble(dest, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        return preRotateAxis_unsafe_mulAdd_sedc0982_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisY * _t14 + _t9, axisZ * _t15 + _t10, _t23, axisZ * _t15 - _t10, axisZ * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preRotateAxis_unsafe_mulAdd_sedc0982_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static long preRotateAxis_unsafe(long dest, long src, long axis, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_unsafe_fma(dest, src, axis, angle);
        return preRotateAxis_unsafe_mulAdd(dest, src, axis, angle);
    }

    /** {@code preRotateAxis_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAxis_unsafe_fma(long dest, long src, long axis, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_unsafe_fma_sfee34b8f_1(dest, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t9, _axisx * _t1, _t14, _t15, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisy, _t14, _t9));
    }

    /** Piece 2 of {@code preRotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preRotateAxis_unsafe_fma_sfee34b8f_1(long dest, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19, double _t20, double _t21) {
        double _t22 = java.lang.Math.fma(_axisz, _t15, _t10);
        double _t23 = java.lang.Math.fma(_axisy, _t14, -_t9);
        double _t24 = java.lang.Math.fma(_axisz, _t15, -_t10);
        double _t25 = java.lang.Math.fma(_axisz, _t14, -_t8);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        return preRotateAxis_unsafe_fma_sfee34b8f_2(dest, _self02, _self12, _self22, _t18, _t19, _t21, _t22, _t24, _t25);
    }

    /** Piece 3 of {@code preRotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preRotateAxis_unsafe_fma_sfee34b8f_2(long dest, double _self02, double _self12, double _self22, double _t18, double _t19, double _t21, double _t22, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateAxis_unsafe_mulAdd(long dest, long src, long axis, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return preRotateAxis_unsafe_mulAdd_sb5a4803c_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisz * _t14 + _t8, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisy * _t14 - _t9, _axisz * _t15 - _t10, _axisz * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preRotateAxis_unsafe_mulAdd_sb5a4803c_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static long preRotateX_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_unsafe_fma(dest, src, angle);
        return preRotateX_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code preRotateX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateX_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t0, -(_self20 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self10, _t1, _self20 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self11, _t0, -(_self21 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self11, _t1, _self21 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t0, -(_self22 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self12, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code preRotateX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateX_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t0 - _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self10 * _t1 + _self20 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _t0 - _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self11 * _t1 + _self21 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t0 - _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self12 * _t1 + _self22 * _t0);
        return dest;
    }

    public static long preRotateY_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_unsafe_fma(dest, src, angle);
        return preRotateY_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code preRotateY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateY_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, _self20 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, _self21 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t0, -(_self01 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t0, _self22 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t0, -(_self02 * _t1)));
        return dest;
    }

    /** {@code preRotateY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preRotateY_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 + _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 + _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t0 - _self01 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t0 + _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t0 - _self02 * _t1);
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, double vX, double vY) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eself0 * vX);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eself1 * vY);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eself0 * _vx);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eself1 * _vy);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long preScale_unsafe(long dest, long src, double s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, s * _eself0);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, s * _eself1);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, double s, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_fma(dest, src, s, pivotX, pivotY);
        return preScaleAround_unsafe_mulAdd(dest, src, s, pivotX, pivotY);
    }

    /** {@code preScaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_fma(long dest, long src, double s, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(s, _self00, _self20 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(s, _self10, _self20 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(s, _self01, _self21 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(s, _self11, _self21 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(s, _self02, _self22 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(s, _self12, _self22 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, double s, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00 + _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10 + _self20 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01 + _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11 + _self21 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, s * _self02 + _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, s * _self12 + _self22 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, long pivot, double s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_fma(dest, src, pivot, s);
        return preScaleAround_unsafe_mulAdd(dest, src, pivot, s);
    }

    /** {@code preScaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_fma(long dest, long src, long pivot, double s) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = UnsafeOpsHolder.U.getDouble(pivot) * _t0;
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * _t0;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(s, _self00, _self20 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(s, _self10, _self20 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(s, _self01, _self21 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(s, _self11, _self21 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        return preScaleAround_unsafe_fma_s8b31814b_1(dest, s, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preScaleAround_unsafe_fma_s8b31814b_1(long dest, double s, double _self02, double _self12, double _self22, double _t1, double _t2) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(s, _self02, _self22 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(s, _self12, _self22 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, long pivot, double s) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = UnsafeOpsHolder.U.getDouble(pivot) * _t0;
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00 + _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10 + _self20 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01 + _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11 + _self21 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        return preScaleAround_unsafe_mulAdd_s77633410_1(dest, s, _self02, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code preScaleAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preScaleAround_unsafe_mulAdd_s77633410_1(long dest, double s, double _self02, double _self12, double _self22, double _t1, double _t2) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, s * _self02 + _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, s * _self12 + _self22 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_fma(dest, src, sX, sY, pivotX, pivotY);
        return preScaleAround_unsafe_mulAdd(dest, src, sX, sY, pivotX, pivotY);
    }

    /** {@code preScaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_fma(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(sX, _self00, _self20 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(sY, _self10, _self20 * _t3));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(sX, _self01, _self21 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(sY, _self11, _self21 * _t3));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        return preScaleAround_unsafe_fma_sbbe6dad3_1(dest, sX, sY, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preScaleAround_unsafe_fma_sbbe6dad3_1(long dest, double sX, double sY, double _self02, double _self12, double _self22, double _t2, double _t3) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(sX, _self02, _self22 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(sY, _self12, _self22 * _t3));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        UnsafeOpsHolder.U.putDouble(dest, sX * _self00 + _self20 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 8L, sY * _self10 + _self20 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, sX * _self01 + _self21 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 32L, sY * _self11 + _self21 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, sX * _self02 + _self22 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 56L, sY * _self12 + _self22 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preScaleAround_unsafe(long dest, long src, long s, long pivot) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_unsafe_fma(dest, src, s, pivot);
        return preScaleAround_unsafe_mulAdd(dest, src, s, pivot);
    }

    /** {@code preScaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_fma(long dest, long src, long s, long pivot) {
        double _sx = UnsafeOpsHolder.U.getDouble(s);
        double _sy = UnsafeOpsHolder.U.getDouble(s + 8L);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_sx, _self00, _self20 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_sy, _self10, _self20 * _t3));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_sx, _self01, _self21 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_sy, _self11, _self21 * _t3));
        return preScaleAround_unsafe_fma_s7c75a1cc_1(dest, _sx, _sy, _self21, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long preScaleAround_unsafe_fma_s7c75a1cc_1(long dest, double _sx, double _sy, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_sx, _self02, _self22 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_sy, _self12, _self22 * _t3));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code preScaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preScaleAround_unsafe_mulAdd(long dest, long src, long s, long pivot) {
        double _sx = UnsafeOpsHolder.U.getDouble(s);
        double _sy = UnsafeOpsHolder.U.getDouble(s + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot) * (1 - _sx);
        double _t3 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * (1 - _sy);
        UnsafeOpsHolder.U.putDouble(dest, _sx * _self00 + _self20 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sy * _self10 + _self20 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sx * _self01 + _self21 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sy * _self11 + _self21 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        return preScaleAround_unsafe_mulAdd_sf66134d7_1(dest, _sx, _sy, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long preScaleAround_unsafe_mulAdd_sf66134d7_1(long dest, double _sx, double _sy, double _self02, double _self12, double _self22, double _t2, double _t3) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, _sx * _self02 + _self22 * _t2);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _sy * _self12 + _self22 * _t3);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long preTranslate_unsafe(long dest, long src, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
                double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
                double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_eself2, vX, _eself0));
                UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_eself2, vY, _eself1));
                UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
                double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
                double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
                UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eself2 * vX + _eself0);
                UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eself2 * vY + _eself1);
                UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
            }
            return dest;
        }
    }

    public static long preTranslate_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preTranslate_unsafe_mulAdd(dest, src, v);
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, java.lang.Math.fma(_eself2, _vx, _eself0));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, java.lang.Math.fma(_eself2, _vy, _eself1));
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    /** {@code preTranslate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long preTranslate_unsafe_mulAdd(long dest, long src, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = UnsafeOpsHolder.U.getDouble(src + _lo * 8L);
            double _eself1 = UnsafeOpsHolder.U.getDouble(src + (_lo + 1) * 8L);
            double _eself2 = UnsafeOpsHolder.U.getDouble(src + (_lo + 2) * 8L);
            UnsafeOpsHolder.U.putDouble(dest + _lo * 8L, _eself2 * _vx + _eself0);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 1) * 8L, _eself2 * _vy + _eself1);
            UnsafeOpsHolder.U.putDouble(dest + (_lo + 2) * 8L, _eself2);
        }
        return dest;
    }

    public static long rotate_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotate_unsafe_fma(dest, src, angle);
        return rotate_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code rotate_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotate_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    /** {@code rotate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotate_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t0 + _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t0 - _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long rotateAround_unsafe(long dest, long src, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_unsafe_fma(dest, src, angle, pivotX, pivotY);
        return rotateAround_unsafe_mulAdd(dest, src, angle, pivotX, pivotY);
    }

    /** {@code rotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_fma(long dest, long src, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        return rotateAround_unsafe_fma_s1a448398_1(dest, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(pivotX, _t9, pivotY * _t1), java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1)));
    }

    /** Piece 2 of {@code rotateAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAround_unsafe_fma_s1a448398_1(long dest, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_mulAdd(long dest, long src, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t0 + _self21 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _t0 - _self10 * _t1);
        return rotateAround_unsafe_mulAdd_s5f2cf13_1(dest, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * _t9 + pivotY * _t1, pivotY * _t9 - pivotX * _t1);
    }

    /** Piece 2 of {@code rotateAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateAround_unsafe_mulAdd_s5f2cf13_1(long dest, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t0 - _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t10 + (_self01 * _t11 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t10 + (_self11 * _t11 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static long rotateAround_unsafe(long dest, long src, long pivot, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_unsafe_fma(dest, src, pivot, angle);
        return rotateAround_unsafe_mulAdd(dest, src, pivot, angle);
    }

    /** {@code rotateAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_fma(long dest, long src, long pivot, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        return rotateAround_unsafe_fma_s2dc3d2bb_1(dest, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1), java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code rotateAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAround_unsafe_fma_s2dc3d2bb_1(long dest, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAround_unsafe_mulAdd(long dest, long src, long pivot, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 + _self01 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t0 + _self11 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t0 + _self21 * _t1);
        return rotateAround_unsafe_mulAdd_sc89c27f4_1(dest, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _pivotx * _t9 + _pivoty * _t1, _pivoty * _t9 - _pivotx * _t1);
    }

    /** Piece 2 of {@code rotateAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateAround_unsafe_mulAdd_sc89c27f4_1(long dest, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 - _self00 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _t0 - _self10 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t0 - _self20 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t10 + (_self01 * _t11 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t10 + (_self11 * _t11 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static long rotateAxis_unsafe(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_unsafe_fma(dest, src, angle, axisX, axisY, axisZ);
        return rotateAxis_unsafe_mulAdd(dest, src, angle, axisX, axisY, axisZ);
    }

    /** {@code rotateAxis_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_fma(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return rotateAxis_unsafe_fma_sc14cface_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisZ, _t14, -_t8), java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10));
    }

    /** Piece 2 of {@code rotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAxis_unsafe_fma_sc14cface_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_mulAdd(long dest, long src, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t20 = axisY * _t14 + _t9;
        double _t23 = axisZ * _t14 - _t8;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        return rotateAxis_unsafe_mulAdd_s23863f49_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisZ * _t15 + _t10, axisZ * _t14 + _t8, _t23, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateAxis_unsafe_mulAdd_s23863f49_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static long rotateAxis_unsafe(long dest, long src, long axis, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_unsafe_fma(dest, src, axis, angle);
        return rotateAxis_unsafe_mulAdd(dest, src, axis, angle);
    }

    /** {@code rotateAxis_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_fma(long dest, long src, long axis, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_unsafe_fma_s17f9f718_1(dest, _axisy, _axisz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisy * _t1, _t9, _t10, _t14, _t15, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10));
    }

    /** Piece 2 of {@code rotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAxis_unsafe_fma_s17f9f718_1(long dest, double _axisy, double _axisz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t9, double _t10, double _t14, double _t15, double _t17, double _t18, double _t19, double _t20, double _t21) {
        double _t22 = java.lang.Math.fma(_axisz, _t14, _t8);
        double _t23 = java.lang.Math.fma(_axisz, _t14, -_t8);
        double _t24 = java.lang.Math.fma(_axisy, _t14, -_t9);
        double _t25 = java.lang.Math.fma(_axisz, _t15, -_t10);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        return rotateAxis_unsafe_fma_s17f9f718_2(dest, _self10, _self20, _self11, _self21, _self12, _self22, _t19, _t22, _t25);
    }

    /** Piece 3 of {@code rotateAxis_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateAxis_unsafe_fma_s17f9f718_2(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t19, double _t22, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateAxis_unsafe_mulAdd(long dest, long src, long axis, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = UnsafeOpsHolder.U.getDouble(axis);
        double _axisy = UnsafeOpsHolder.U.getDouble(axis + 8L);
        double _axisz = UnsafeOpsHolder.U.getDouble(axis + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return rotateAxis_unsafe_mulAdd_s8dac881_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisz * _t14 + _t8, _axisz * _t14 - _t8, _axisy * _t14 - _t9, _axisz * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateAxis_unsafe_mulAdd_s8dac881_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirX * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirZ * _t11;
        rotateTowards_unsafe_fma_s69b37eea_1(dest, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, detCold(upX, upY, dirX, dirY) * _t11, detCold(upY, upZ, dirY, dirZ) * _t11, detCold(upZ, upX, dirZ, dirX) * _t11);
        return rotateTowards_unsafe_fma_s69b37eea_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14);
    }

    /** Part 1 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static void rotateTowards_unsafe_fma_s69b37eea_1(long dest, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
    }

    /** Part 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s69b37eea_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        return rotateTowards_unsafe_mulAdd_s4f71c3bd_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s4f71c3bd_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, long dir, long up) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, dir, up);
        return rotateTowards_unsafe_mulAdd(dest, src, dir, up);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_unsafe_fma_s1a0a8f90_1(dest, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s1a0a8f90_1(long dest, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        return rotateTowards_unsafe_fma_s1a0a8f90_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s1a0a8f90_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, long dir, long up) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_unsafe_mulAdd_s601ef8e3_1(dest, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s601ef8e3_1(long dest, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        return rotateTowards_unsafe_mulAdd_s601ef8e3_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s601ef8e3_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_unsafe_mulAdd(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = dirX * _t11;
        double _t13 = dirY * _t11;
        double _t14 = dirZ * _t11;
        rotateTowards_unsafe_fma_s5598d921_1(dest, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, detCold(upX, upY, dirX, dirY) * _t11, detCold(upY, upZ, dirY, dirZ) * _t11, detCold(upZ, upX, dirZ, dirX) * _t11);
        return rotateTowards_unsafe_fma_s5598d921_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14);
    }

    /** Part 1 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static void rotateTowards_unsafe_fma_s5598d921_1(long dest, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
    }

    /** Part 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s5598d921_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        return rotateTowards_unsafe_mulAdd_s9241c3be_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18, _t19, _t20, _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s9241c3be_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static long rotateTowards_unsafe(long dest, long src, long dir, long up, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_unsafe_fma(dest, src, dir, up, epsilon);
        return rotateTowards_unsafe_mulAdd(dest, src, dir, up, epsilon);
    }

    /** {@code rotateTowards_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_fma(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_unsafe_fma_s322c2cb3_1(dest, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s322c2cb3_1(long dest, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18) {
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        return rotateTowards_unsafe_fma_s322c2cb3_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)), java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)), java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
    }

    /** Piece 3 of {@code rotateTowards_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_fma_s322c2cb3_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateTowards_unsafe_mulAdd(long dest, long src, long dir, long up, double epsilon) {
        double _dirx = UnsafeOpsHolder.U.getDouble(dir);
        double _diry = UnsafeOpsHolder.U.getDouble(dir + 8L);
        double _dirz = UnsafeOpsHolder.U.getDouble(dir + 16L);
        double _upx = UnsafeOpsHolder.U.getDouble(up);
        double _upy = UnsafeOpsHolder.U.getDouble(up + 8L);
        double _upz = UnsafeOpsHolder.U.getDouble(up + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_unsafe_mulAdd_s46a61b30_1(dest, epsilon, _dirx, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t11, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s46a61b30_1(long dest, double epsilon, double _dirx, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t12, double _t13, double _t14, double _t18, double _t19) {
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        return rotateTowards_unsafe_mulAdd_s46a61b30_2(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateTowards_unsafe_mulAdd_s46a61b30_2(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static long rotateX_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_unsafe_fma(dest, src, angle);
        return rotateX_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code rotateX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateX_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self01, _t0, _self02 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self11, _t0, _self12 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self21, _t0, _self22 * _t1));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t0, -(_self01 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t0, -(_self11 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t0, -(_self21 * _t1)));
        return dest;
    }

    /** {@code rotateX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateX_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _t0 + _self02 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _t0 + _self12 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _t0 + _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t0 - _self01 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t0 - _self11 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t0 - _self21 * _t1);
        return dest;
    }

    public static long rotateX180_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, -_self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, -_self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_self22);
        return dest;
    }

    public static long rotateX270_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_self02);
        UnsafeOpsHolder.U.putDouble(dest + 32L, -_self12);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_self22);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self21);
        return dest;
    }

    public static long rotateX90_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22);
        UnsafeOpsHolder.U.putDouble(dest + 48L, -_self01);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_self11);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_self21);
        return dest;
    }

    public static long rotateXYZ_unsafe(long dest, long src, double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_unsafe_fma(dest, src, angleX, angleY, angleZ);
        return rotateXYZ_unsafe_mulAdd(dest, src, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXYZ_unsafe_fma(long dest, long src, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, -_t2, _t7);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        return rotateXYZ_unsafe_fma_sd7cb3c3a_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, -_t2, _t6));
    }

    /** Piece 2 of {@code rotateXYZ_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateXYZ_unsafe_fma_sd7cb3c3a_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self01, _t17, -(_self00 * _t11))));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self11, _t17, -(_self10 * _t11))));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self21, _t17, -(_self20 * _t11))));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t2, -(_self01 * _t13))));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t2, -(_self11 * _t13))));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t2, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateXYZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXYZ_unsafe_mulAdd(long dest, long src, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t7 - _t6 * _t2;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        return rotateXYZ_unsafe_mulAdd_s47b2086b_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t6 - _t7 * _t2);
    }

    /** Piece 2 of {@code rotateXYZ_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateXYZ_unsafe_mulAdd_s47b2086b_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t15 + (_self01 * _t17 - _self00 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t15 + (_self11 * _t17 - _self10 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t15 + (_self21 * _t17 - _self20 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t12 + (_self00 * _t2 - _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t12 + (_self10 * _t2 - _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t12 + (_self20 * _t2 - _self21 * _t13));
        return dest;
    }

    public static long rotateXZY_unsafe(long dest, long src, double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_unsafe_fma(dest, src, angleX, angleZ, angleY);
        return rotateXZY_unsafe_mulAdd(dest, src, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXZY_unsafe_fma(long dest, long src, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        return rotateXZY_unsafe_fma_sa958745e_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateXZY_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateXZY_unsafe_fma_sa958745e_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self01, _t12, -(_self00 * _t2))));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self11, _t12, -(_self10 * _t2))));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self21, _t12, -(_self20 * _t2))));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t13, _self01 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t13, _self11 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t13, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateXZY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateXZY_unsafe_mulAdd(long dest, long src, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t6 * _t2 - _t7;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        return rotateXZY_unsafe_mulAdd_sf480cfa7_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateXZY_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateXZY_unsafe_mulAdd_sf480cfa7_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t11 + (_self01 * _t12 - _self00 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t11 + (_self11 * _t12 - _self10 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t11 + (_self21 * _t12 - _self20 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t15 + (_self00 * _t13 + _self01 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t15 + (_self10 * _t13 + _self11 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t15 + (_self20 * _t13 + _self21 * _t17));
        return dest;
    }

    public static long rotateY_unsafe(long dest, long src, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_unsafe_fma(dest, src, angle);
        return rotateY_unsafe_mulAdd(dest, src, angle);
    }

    /** {@code rotateY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateY_unsafe_fma(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t0, -(_self02 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t0, -(_self12 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self20, _t0, -(_self22 * _t1)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t1, _self02 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t1, _self12 * _t0));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code rotateY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateY_unsafe_mulAdd(long dest, long src, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t0 - _self02 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t0 - _self12 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t0 - _self22 * _t1);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t1 + _self02 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t1 + _self12 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t1 + _self22 * _t0);
        return dest;
    }

    public static long rotateY180_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, -_self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, -_self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_self22);
        return dest;
    }

    public static long rotateY270_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, -_self00);
        UnsafeOpsHolder.U.putDouble(dest + 56L, -_self10);
        UnsafeOpsHolder.U.putDouble(dest + 64L, -_self20);
        return dest;
    }

    public static long rotateY90_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, -_self02);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_self12);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_self22);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20);
        return dest;
    }

    public static long rotateYXZ_unsafe(long dest, long src, double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_unsafe_fma(dest, src, angleY, angleX, angleZ);
        return rotateYXZ_unsafe_mulAdd(dest, src, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYXZ_unsafe_fma(long dest, long src, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = java.lang.Math.fma(_t8, _t2, _t9);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t14, _self01 * _t10)));
        return rotateYXZ_unsafe_fma_s9e7c9846_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, java.lang.Math.fma(_t9, _t2, _t8), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateYXZ_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateYXZ_unsafe_fma_s9e7c9846_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t14, _self11 * _t10)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t14, _self21 * _t10)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t17, _self01 * _t11)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t17, _self11 * _t11)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t17, _self21 * _t11)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t13, -(_self01 * _t2))));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t13, -(_self11 * _t2))));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t13, -(_self21 * _t2))));
        return dest;
    }

    /** {@code rotateYXZ_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYXZ_unsafe_mulAdd(long dest, long src, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = _t8 * _t2 + _t9;
        double _t16 = _t6 * _t2 - _t7;
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _t16 + (_self00 * _t14 + _self01 * _t10));
        return rotateYXZ_unsafe_mulAdd_s88dbf03b_1(dest, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, _t9 * _t2 + _t8, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateYXZ_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateYXZ_unsafe_mulAdd_s88dbf03b_1(long dest, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _t16 + (_self10 * _t14 + _self11 * _t10));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _t16 + (_self20 * _t14 + _self21 * _t10));
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t15 + (_self00 * _t17 + _self01 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t15 + (_self10 * _t17 + _self11 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t15 + (_self20 * _t17 + _self21 * _t11));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t12 + (_self00 * _t13 - _self01 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t12 + (_self10 * _t13 - _self11 * _t2));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t12 + (_self20 * _t13 - _self21 * _t2));
        return dest;
    }

    public static long rotateYZX_unsafe(long dest, long src, double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_unsafe_fma(dest, src, angleY, angleZ, angleX);
        return rotateYZX_unsafe_mulAdd(dest, src, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYZX_unsafe_fma(long dest, long src, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t7, _self01 * _t3)));
        return rotateYZX_unsafe_fma_sed0e3746_1(dest, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t8, _t3, _t9), java.lang.Math.fma(_t9, _t3, _t8), java.lang.Math.fma(_t10, -_t3, _t11), java.lang.Math.fma(_t11, -_t3, _t10));
    }

    /** Piece 2 of {@code rotateYZX_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateYZX_unsafe_fma_sed0e3746_1(long dest, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t7, _self11 * _t3)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t7, _self21 * _t3)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t16, _self01 * _t12)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t16, _self11 * _t12)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t16, _self21 * _t12)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t15, -(_self01 * _t13))));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t15, -(_self11 * _t13))));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t15, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateYZX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateYZX_unsafe_mulAdd(long dest, long src, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t7 + _self01 * _t3 - _self02 * _t6);
        return rotateYZX_unsafe_mulAdd_s628a647f_1(dest, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t8 * _t3 + _t9, _t9 * _t3 + _t8, _t11 - _t10 * _t3, _t10 - _t11 * _t3);
    }

    /** Piece 2 of {@code rotateYZX_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateYZX_unsafe_mulAdd_s628a647f_1(long dest, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t7 + _self11 * _t3 - _self12 * _t6);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t7 + _self21 * _t3 - _self22 * _t6);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t14 + (_self00 * _t16 + _self01 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t14 + (_self10 * _t16 + _self11 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t14 + (_self20 * _t16 + _self21 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t17 + (_self00 * _t15 - _self01 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t17 + (_self10 * _t15 - _self11 * _t13));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t17 + (_self20 * _t15 - _self21 * _t13));
        return dest;
    }

    public static long rotateZ180_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, -_self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, -_self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long rotateZ270_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, -_self01);
        UnsafeOpsHolder.U.putDouble(dest + 8L, -_self11);
        UnsafeOpsHolder.U.putDouble(dest + 16L, -_self21);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long rotateZ90_unsafe(long dest, long src) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 24L, -_self00);
        UnsafeOpsHolder.U.putDouble(dest + 32L, -_self10);
        UnsafeOpsHolder.U.putDouble(dest + 40L, -_self20);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long rotateZXY_unsafe(long dest, long src, double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_unsafe_fma(dest, src, angleZ, angleX, angleY);
        return rotateZXY_unsafe_mulAdd(dest, src, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZXY_unsafe_fma(long dest, long src, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = java.lang.Math.fma(_t9, _t3, _t10);
        double _t16 = java.lang.Math.fma(_t7, -_t3, _t8);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        return rotateZXY_unsafe_fma_s8382a436_1(dest, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, java.lang.Math.fma(_t10, _t3, _t9), _t16, java.lang.Math.fma(_t8, -_t3, _t7));
    }

    /** Piece 2 of {@code rotateZXY_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateZXY_unsafe_fma_s8382a436_1(long dest, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self01, _t11, -(_self00 * _t12))));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self11, _t11, -(_self10 * _t12))));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self21, _t11, -(_self20 * _t12))));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZXY_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZXY_unsafe_mulAdd(long dest, long src, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = _t9 * _t3 + _t10;
        double _t16 = _t8 - _t7 * _t3;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t16 + _self01 * _t14 - _self02 * _t6);
        return rotateZXY_unsafe_mulAdd_sef63e53b_1(dest, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, _t10 * _t3 + _t9, _t16, _t7 - _t8 * _t3);
    }

    /** Piece 2 of {@code rotateZXY_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateZXY_unsafe_mulAdd_sef63e53b_1(long dest, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t16 + _self11 * _t14 - _self12 * _t6);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t16 + _self21 * _t14 - _self22 * _t6);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t3 + (_self01 * _t11 - _self00 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t3 + (_self11 * _t11 - _self10 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t3 + (_self21 * _t11 - _self20 * _t12));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static long rotateZYX_unsafe(long dest, long src, double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_unsafe_fma(dest, src, angleZ, angleY, angleX);
        return rotateZYX_unsafe_mulAdd(dest, src, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZYX_unsafe_fma(long dest, long src, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, -_t0, java.lang.Math.fma(_self00, _t6, _self01 * _t7)));
        return rotateZYX_unsafe_fma_s1d3346aa_1(dest, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t11, _t0, _t12), java.lang.Math.fma(_t12, _t0, _t11), java.lang.Math.fma(_t9, _t0, -_t10), java.lang.Math.fma(_t10, _t0, -_t9));
    }

    /** Piece 2 of {@code rotateZYX_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long rotateZYX_unsafe_fma_s1d3346aa_1(long dest, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, -_t0, java.lang.Math.fma(_self10, _t6, _self11 * _t7)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, -_t0, java.lang.Math.fma(_self20, _t6, _self21 * _t7)));
        UnsafeOpsHolder.U.putDouble(dest + 24L, java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 32L, java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 40L, java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZYX_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long rotateZYX_unsafe_mulAdd(long dest, long src, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t6 + _self01 * _t7 - _self02 * _t0);
        return rotateZYX_unsafe_mulAdd_s20ba1663_1(dest, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t11 * _t0 + _t12, _t12 * _t0 + _t11, _t9 * _t0 - _t10, _t10 * _t0 - _t9);
    }

    /** Piece 2 of {@code rotateZYX_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long rotateZYX_unsafe_mulAdd_s20ba1663_1(long dest, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t6 + _self11 * _t7 - _self12 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _t6 + _self21 * _t7 - _self22 * _t0);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self02 * _t8 + (_self00 * _t16 + _self01 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self12 * _t8 + (_self10 * _t16 + _self11 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self22 * _t8 + (_self20 * _t16 + _self21 * _t14));
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static long scale_unsafe(long dest, long src, double vX, double vY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * vX);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * vX);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * vX);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * vY);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * vY);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * vY);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long scale_unsafe(long dest, long src, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _vx);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _vx);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20 * _vx);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01 * _vy);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11 * _vy);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21 * _vy);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long scale_unsafe(long dest, long src, double s) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, s * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, s * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, s * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self02);
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self12);
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self22);
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, double s, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_fma(dest, src, s, pivotX, pivotY);
        return scaleAround_unsafe_mulAdd(dest, src, s, pivotX, pivotY);
    }

    /** {@code scaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_fma(long dest, long src, double s, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, s * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, s * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, double s, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, s * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, s * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t1 + (_self01 * _t2 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t1 + (_self11 * _t2 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, long pivot, double s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_fma(dest, src, pivot, s);
        return scaleAround_unsafe_mulAdd(dest, src, pivot, s);
    }

    /** {@code scaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_fma(long dest, long src, long pivot, double s) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = UnsafeOpsHolder.U.getDouble(pivot) * _t0;
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, s * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, s * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        return scaleAround_unsafe_fma_sff6efae4_1(dest, _self10, _self20, _self11, _self21, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code scaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long scaleAround_unsafe_fma_sff6efae4_1(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t1, double _t2) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, long pivot, double s) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t0 = 1.0 - s;
        double _t1 = UnsafeOpsHolder.U.getDouble(pivot) * _t0;
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * _t0;
        UnsafeOpsHolder.U.putDouble(dest, s * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, s * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, s * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, s * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, s * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, s * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t1 + (_self01 * _t2 + _self02));
        return scaleAround_unsafe_mulAdd_scb691d51_1(dest, _self10, _self20, _self11, _self21, _self12, _self22, _t1, _t2);
    }

    /** Piece 2 of {@code scaleAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long scaleAround_unsafe_mulAdd_scb691d51_1(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t1, double _t2) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t1 + (_self11 * _t2 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_fma(dest, src, sX, sY, pivotX, pivotY);
        return scaleAround_unsafe_mulAdd(dest, src, sX, sY, pivotX, pivotY);
    }

    /** {@code scaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_fma(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        UnsafeOpsHolder.U.putDouble(dest, sX * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, sX * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, sX * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, sY * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, sY * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, sY * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        return scaleAround_unsafe_fma_s4acbad88_1(dest, _self10, _self20, _self11, _self21, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code scaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long scaleAround_unsafe_fma_s4acbad88_1(long dest, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t2, double _t3) {
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        UnsafeOpsHolder.U.putDouble(dest, sX * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, sX * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, sX * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, sY * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, sY * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, sY * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t2 + (_self01 * _t3 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t2 + (_self11 * _t3 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static long scaleAround_unsafe(long dest, long src, long s, long pivot) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_unsafe_fma(dest, src, s, pivot);
        return scaleAround_unsafe_mulAdd(dest, src, s, pivot);
    }

    /** {@code scaleAround_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_fma(long dest, long src, long s, long pivot) {
        double _sx = UnsafeOpsHolder.U.getDouble(s);
        double _sy = UnsafeOpsHolder.U.getDouble(s + 8L);
        double _pivotx = UnsafeOpsHolder.U.getDouble(pivot);
        double _pivoty = UnsafeOpsHolder.U.getDouble(pivot + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _sx * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sx * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sx * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sy * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sy * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _sy * _self21);
        return scaleAround_unsafe_fma_s5aa5823_1(dest, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(-_pivotx, _sx, _pivotx), java.lang.Math.fma(-_pivoty, _sy, _pivoty));
    }

    /** Piece 2 of {@code scaleAround_unsafe_fma}, split to fit the inline budget; reached only through it. */
    private static long scaleAround_unsafe_fma_s5aa5823_1(long dest, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t2, double _t3) {
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long scaleAround_unsafe_mulAdd(long dest, long src, long s, long pivot) {
        double _sx = UnsafeOpsHolder.U.getDouble(s);
        double _sy = UnsafeOpsHolder.U.getDouble(s + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        return scaleAround_unsafe_mulAdd_s22bc750e_1(dest, pivot, _sx, _sy, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22);
    }

    /** Piece 2 of {@code scaleAround_unsafe_mulAdd}, split to fit the inline budget; reached only through it. */
    private static long scaleAround_unsafe_mulAdd_s22bc750e_1(long dest, long pivot, double _sx, double _sy, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22) {
        double _t2 = UnsafeOpsHolder.U.getDouble(pivot) * (1 - _sx);
        double _t3 = UnsafeOpsHolder.U.getDouble(pivot + 8L) * (1 - _sy);
        UnsafeOpsHolder.U.putDouble(dest, _sx * _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _sx * _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _sx * _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _sy * _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _sy * _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _sy * _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _t2 + (_self01 * _t3 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _t2 + (_self11 * _t3 + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static long translate_unsafe(long dest, long src, double vX, double vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_unsafe_mulAdd(dest, src, vX, vY);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22)));
        return dest;
    }

    /** {@code translate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long translate_unsafe_mulAdd(long dest, long src, double vX, double vY) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * vX + (_self01 * vY + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * vX + (_self11 * vY + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * vX + (_self21 * vY + _self22));
        return dest;
    }

    public static long translate_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_unsafe_mulAdd(dest, src, v);
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 56L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        UnsafeOpsHolder.U.putDouble(dest + 64L, java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22)));
        return dest;
    }

    /** {@code translate_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long translate_unsafe_mulAdd(long dest, long src, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self00);
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10);
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self20);
        UnsafeOpsHolder.U.putDouble(dest + 24L, _self01);
        UnsafeOpsHolder.U.putDouble(dest + 32L, _self11);
        UnsafeOpsHolder.U.putDouble(dest + 40L, _self21);
        UnsafeOpsHolder.U.putDouble(dest + 48L, _self00 * _vx + (_self01 * _vy + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 56L, _self10 * _vx + (_self11 * _vy + _self12));
        UnsafeOpsHolder.U.putDouble(dest + 64L, _self20 * _vx + (_self21 * _vy + _self22));
        return dest;
    }

    public static long unproject_unsafe(long dest, long src, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_unsafe_mulAdd(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t17 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        UnsafeOpsHolder.U.putDouble(dest, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_mulAdd(long dest, long src, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _t16 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t17 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        UnsafeOpsHolder.U.putDouble(dest, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static long unproject_unsafe(long dest, long src, long winCoords, long viewport) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return unproject_unsafe_fma(dest, src, winCoords, viewport);
        return unproject_unsafe_mulAdd(dest, src, winCoords, viewport);
    }

    /** {@code unproject_unsafe} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_fma(long dest, long src, long winCoords, long viewport) {
        double _viewportz = UnsafeOpsHolder.U.getDouble(viewport + 16L);
        double _viewportw = UnsafeOpsHolder.U.getDouble(viewport + 24L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, UnsafeOpsHolder.U.getDouble(winCoords) - UnsafeOpsHolder.U.getDouble(viewport), -_viewportz) / _viewportz - UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t17 = java.lang.Math.fma(2.0, UnsafeOpsHolder.U.getDouble(winCoords + 8L) - UnsafeOpsHolder.U.getDouble(viewport + 8L), -_viewportw) / _viewportw - UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        UnsafeOpsHolder.U.putDouble(dest, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unproject_unsafe_mulAdd(long dest, long src, long winCoords, long viewport) {
        double _viewportz = UnsafeOpsHolder.U.getDouble(viewport + 16L);
        double _viewportw = UnsafeOpsHolder.U.getDouble(viewport + 24L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _t16 = (2.0 * (UnsafeOpsHolder.U.getDouble(winCoords) - UnsafeOpsHolder.U.getDouble(viewport)) - _viewportz) / _viewportz - UnsafeOpsHolder.U.getDouble(src + 48L);
        double _t17 = (2.0 * (UnsafeOpsHolder.U.getDouble(winCoords + 8L) - UnsafeOpsHolder.U.getDouble(viewport + 8L)) - _viewportw) / _viewportw - UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        UnsafeOpsHolder.U.putDouble(dest, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        UnsafeOpsHolder.U.putDouble(dest + 8L, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static long unprojectInv_unsafe(long dest, long src, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_unsafe_mulAdd(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t8 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
        double _t9 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unprojectInv_unsafe_mulAdd(long dest, long src, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t8 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        double _t9 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t8 + (_self01 * _t9 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static long unprojectInv_unsafe(long dest, long src, long winCoords, long viewport) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_unsafe_mulAdd(dest, src, winCoords, viewport);
        double _viewportz = UnsafeOpsHolder.U.getDouble(viewport + 16L);
        double _viewportw = UnsafeOpsHolder.U.getDouble(viewport + 24L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t8 = java.lang.Math.fma(2.0, UnsafeOpsHolder.U.getDouble(winCoords) - UnsafeOpsHolder.U.getDouble(viewport), -_viewportz) / _viewportz;
        double _t9 = java.lang.Math.fma(2.0, UnsafeOpsHolder.U.getDouble(winCoords + 8L) - UnsafeOpsHolder.U.getDouble(viewport + 8L), -_viewportw) / _viewportw;
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long unprojectInv_unsafe_mulAdd(long dest, long src, long winCoords, long viewport) {
        double _viewportz = UnsafeOpsHolder.U.getDouble(viewport + 16L);
        double _viewportw = UnsafeOpsHolder.U.getDouble(viewport + 24L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _t8 = (2.0 * (UnsafeOpsHolder.U.getDouble(winCoords) - UnsafeOpsHolder.U.getDouble(viewport)) - _viewportz) / _viewportz;
        double _t9 = (2.0 * (UnsafeOpsHolder.U.getDouble(winCoords + 8L) - UnsafeOpsHolder.U.getDouble(viewport + 8L)) - _viewportw) / _viewportw;
        UnsafeOpsHolder.U.putDouble(dest, _self00 * _t8 + (_self01 * _t9 + _self02));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static long mulVec3_unsafe(long dest, long src, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_unsafe_mulAdd(dest, src, vX, vY, vZ);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, vZ, java.lang.Math.fma(_self00, vX, _self01 * vY)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, vZ, java.lang.Math.fma(_self20, vX, _self21 * vY)));
        return dest;
    }

    /** {@code mulVec3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulVec3_unsafe_mulAdd(long dest, long src, double vX, double vY, double vZ) {
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self02 * vZ + (_self00 * vX + _self01 * vY));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * vZ + (_self10 * vX + _self11 * vY));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * vZ + (_self20 * vX + _self21 * vY));
        return dest;
    }

    public static long mulVec3_unsafe(long dest, long src, long v) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_unsafe_mulAdd(dest, src, v);
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        double _vz = UnsafeOpsHolder.U.getDouble(v + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self02, _vz, java.lang.Math.fma(_self00, _vx, _self01 * _vy)));
        UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy)));
        UnsafeOpsHolder.U.putDouble(dest + 16L, java.lang.Math.fma(_self22, _vz, java.lang.Math.fma(_self20, _vx, _self21 * _vy)));
        return dest;
    }

    /** {@code mulVec3_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static long mulVec3_unsafe_mulAdd(long dest, long src, long v) {
        double _vx = UnsafeOpsHolder.U.getDouble(v);
        double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
        double _vz = UnsafeOpsHolder.U.getDouble(v + 16L);
        double _self00 = UnsafeOpsHolder.U.getDouble(src);
        double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
        double _self20 = UnsafeOpsHolder.U.getDouble(src + 16L);
        double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
        double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
        double _self21 = UnsafeOpsHolder.U.getDouble(src + 40L);
        double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
        double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
        double _self22 = UnsafeOpsHolder.U.getDouble(src + 64L);
        UnsafeOpsHolder.U.putDouble(dest, _self02 * _vz + (_self00 * _vx + _self01 * _vy));
        UnsafeOpsHolder.U.putDouble(dest + 8L, _self12 * _vz + (_self10 * _vx + _self11 * _vy));
        UnsafeOpsHolder.U.putDouble(dest + 16L, _self22 * _vz + (_self20 * _vx + _self21 * _vy));
        return dest;
    }

    public static long transformDirection_unsafe(long dest, long src, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, vX, _self01 * vY));
            UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, vX, _self11 * vY));
            return dest;
        } else {
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            UnsafeOpsHolder.U.putDouble(dest, _self00 * vX + _self01 * vY);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * vX + _self11 * vY);
            return dest;
        }
    }

    public static long transformDirection_unsafe(long dest, long src, long v) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = UnsafeOpsHolder.U.getDouble(v);
            double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _vx, _self01 * _vy));
            UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
            return dest;
        } else {
            double _vx = UnsafeOpsHolder.U.getDouble(v);
            double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            UnsafeOpsHolder.U.putDouble(dest, _self00 * _vx + _self01 * _vy);
            UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _vx + _self11 * _vy);
            return dest;
        }
    }

    public static long transformPosition_unsafe(long dest, long src, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
            double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
            UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
            UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
            return dest;
        } else {
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
            double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
            UnsafeOpsHolder.U.putDouble(dest, _self00 * vX + (_self01 * vY + _self02));
            UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * vX + (_self11 * vY + _self12));
            return dest;
        }
    }

    public static long transformPosition_unsafe(long dest, long src, long v) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = UnsafeOpsHolder.U.getDouble(v);
            double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
            double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
            UnsafeOpsHolder.U.putDouble(dest, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
            UnsafeOpsHolder.U.putDouble(dest + 8L, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
            return dest;
        } else {
            double _vx = UnsafeOpsHolder.U.getDouble(v);
            double _vy = UnsafeOpsHolder.U.getDouble(v + 8L);
            double _self00 = UnsafeOpsHolder.U.getDouble(src);
            double _self10 = UnsafeOpsHolder.U.getDouble(src + 8L);
            double _self01 = UnsafeOpsHolder.U.getDouble(src + 24L);
            double _self11 = UnsafeOpsHolder.U.getDouble(src + 32L);
            double _self02 = UnsafeOpsHolder.U.getDouble(src + 48L);
            double _self12 = UnsafeOpsHolder.U.getDouble(src + 56L);
            UnsafeOpsHolder.U.putDouble(dest, _self00 * _vx + (_self01 * _vy + _self02));
            UnsafeOpsHolder.U.putDouble(dest + 8L, _self10 * _vx + (_self11 * _vy + _self12));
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
