// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3x3Ops} whose leading storage
 * parameter is a {@link java.nio.ByteBuffer}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3x3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3x3OpsKernelsByteBuffer {
    private Double3x3OpsKernelsByteBuffer() {}

    public static java.nio.ByteBuffer getColumn_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int col) {
        Double3x3OpsKernelsAddress.getColumn_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, col);
        return dest;
    }

    public static java.nio.ByteBuffer getColumn_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int col) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (col) {
            case 0: _idxSw0 = src.getDouble(srcOffset); _idxSw1 = src.getDouble(srcOffset + 8); _idxSw2 = src.getDouble(srcOffset + 16); break;
            case 1: _idxSw0 = src.getDouble(srcOffset + 24); _idxSw1 = src.getDouble(srcOffset + 32); _idxSw2 = src.getDouble(srcOffset + 40); break;
            case 2: _idxSw0 = src.getDouble(srcOffset + 48); _idxSw1 = src.getDouble(srcOffset + 56); _idxSw2 = src.getDouble(srcOffset + 64); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dest.putDouble(destOffset, _idxSw0);
        dest.putDouble(destOffset + 8, _idxSw1);
        dest.putDouble(destOffset + 16, _idxSw2);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXYZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXYZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self02, _self02, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.putDouble(destOffset + 8, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesXYZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= (_self02 * _self02 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.putDouble(destOffset + 8, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXYZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXYZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self02, _self02, _t1)) {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.putDouble(destOffset + 8, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesXYZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= epsilon * (_self02 * _self02 + _t1)) {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.putDouble(destOffset + 8, Math.atan2(_self02, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXZY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXZY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= java.lang.Math.fma(_self01, _self01, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 8, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 8, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.putDouble(destOffset + 16, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesXZY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= (_self01 * _self01 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 8, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 8, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.putDouble(destOffset + 16, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXZY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesXZY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= epsilon * java.lang.Math.fma(_self01, _self01, _t1)) {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 8, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 8, Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21)));
        }
        dest.putDouble(destOffset + 16, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesXZY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= epsilon * (_self01 * _self01 + _t1)) {
            dest.putDouble(destOffset, Math.atan2(-_self12, _self22));
            dest.putDouble(destOffset + 8, 0.0);
        } else {
            dest.putDouble(destOffset, Math.atan2(_self21, _self11));
            dest.putDouble(destOffset + 8, Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21));
        }
        dest.putDouble(destOffset + 16, Math.atan2(-_self01, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYXZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYXZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self12, _self12, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.putDouble(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesYXZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= (_self12 * _self12 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.putDouble(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYXZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYXZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.getDouble(srcOffset);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self12, _self12, _t1)) {
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
        }
        dest.putDouble(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesYXZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= epsilon * (_self12 * _self12 + _t1)) {
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
            dest.putDouble(destOffset + 16, Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20));
        }
        dest.putDouble(destOffset, Math.atan2(-_self12, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYZX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYZX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= java.lang.Math.fma(_self10, _self10, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
        } else {
            dest.putDouble(destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
        }
        dest.putDouble(destOffset + 16, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesYZX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= (_self10 * _self10 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
        } else {
            dest.putDouble(destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
        }
        dest.putDouble(destOffset + 16, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYZX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesYZX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= epsilon * java.lang.Math.fma(_self10, _self10, _t1)) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
        } else {
            dest.putDouble(destOffset, Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20)));
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
        }
        dest.putDouble(destOffset + 16, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesYZX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= epsilon * (_self10 * _self10 + _t1)) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, Math.atan2(_self02, _self22));
        } else {
            dest.putDouble(destOffset, Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20));
            dest.putDouble(destOffset + 8, Math.atan2(-_self20, _self00));
        }
        dest.putDouble(destOffset + 16, Math.atan2(_self10, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZXY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZXY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= java.lang.Math.fma(_self21, _self21, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        }
        dest.putDouble(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesZXY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= (_self21 * _self21 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        }
        dest.putDouble(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZXY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZXY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= epsilon * java.lang.Math.fma(_self21, _self21, _t1)) {
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        }
        dest.putDouble(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesZXY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= epsilon * (_self21 * _self21 + _t1)) {
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        } else {
            dest.putDouble(destOffset + 8, Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        }
        dest.putDouble(destOffset, Math.atan2(_self21, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZYX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZYX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= java.lang.Math.fma(_self20, _self20, _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        } else {
            dest.putDouble(destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        }
        dest.putDouble(destOffset + 8, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesZYX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= (_self20 * _self20 + _t1) * 7.888609052210118E-31) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        } else {
            dest.putDouble(destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        }
        dest.putDouble(destOffset + 8, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZYX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        Double3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer getEulerAnglesZYX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_api_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= epsilon * java.lang.Math.fma(_self20, _self20, _t1)) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        } else {
            dest.putDouble(destOffset, Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10)));
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        }
        dest.putDouble(destOffset + 8, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    /** {@code getEulerAnglesZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getEulerAnglesZYX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= epsilon * (_self20 * _self20 + _t1)) {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 16, Math.atan2(-_self01, _self11));
        } else {
            dest.putDouble(destOffset, Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10));
            dest.putDouble(destOffset + 16, Math.atan2(_self10, _self00));
        }
        dest.putDouble(destOffset + 8, Math.atan2(-_self20, java.lang.Math.sqrt(_t1)));
        return dest;
    }

    public static java.nio.ByteBuffer getNormalizedRotation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getNormalizedRotation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getNormalizedRotation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return getNormalizedRotation_api_fma(dest, destOffset, src, srcOffset);
        return getNormalizedRotation_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code getNormalizedRotation_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        double _t7 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        double _t8 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_api_fma_sfeef3f82_1(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_fma_sfeef3f82_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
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
        return getNormalizedRotation_api_fma_sfeef3f82_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_fma_sfeef3f82_2(java.nio.ByteBuffer dest, int destOffset, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t30);
            dest.putDouble(destOffset + 8, _sp0 * _t54);
            dest.putDouble(destOffset + 16, _sp0 * _t55);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.putDouble(destOffset + 8, _sp3 * _t51);
                dest.putDouble(destOffset + 16, _sp3 * _t53);
                dest.putDouble(destOffset + 24, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.putDouble(destOffset, _sp1 * _t51);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.putDouble(destOffset + 16, _sp1 * _t33);
                    dest.putDouble(destOffset + 24, _sp1 * _t54);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t53);
                    dest.putDouble(destOffset + 8, _sp2 * _t33);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.putDouble(destOffset + 24, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    /** {@code getNormalizedRotation_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        double _t7 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        double _t8 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        double _t12 = _t6 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t6) : 0.0;
        double _t13 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t22 = _self12 * _t13;
        double _t26 = _self21 * _t12;
        return getNormalizedRotation_api_mulAdd_sc7b493e1_1(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t8) : 0.0, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_mulAdd_sc7b493e1_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _t14, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t30, double _t33) {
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
        return getNormalizedRotation_api_mulAdd_sc7b493e1_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t62), 0.5 / java.lang.Math.sqrt(_t63), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer getNormalizedRotation_api_mulAdd_sc7b493e1_2(java.nio.ByteBuffer dest, int destOffset, double _t24, double _t25, double _t30, double _t33, double _t47, double _t51, double _t53, double _t54, double _t55, double _t56, double _t60, double _t61, double _t62, double _t63, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t56 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t30);
            dest.putDouble(destOffset + 8, _sp0 * _t54);
            dest.putDouble(destOffset + 16, _sp0 * _t55);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t60));
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t61));
                dest.putDouble(destOffset + 8, _sp3 * _t51);
                dest.putDouble(destOffset + 16, _sp3 * _t53);
                dest.putDouble(destOffset + 24, _sp3 * _t30);
            } else {
                if (_t24 > _t25) {
                    dest.putDouble(destOffset, _sp1 * _t51);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t62));
                    dest.putDouble(destOffset + 16, _sp1 * _t33);
                    dest.putDouble(destOffset + 24, _sp1 * _t54);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t53);
                    dest.putDouble(destOffset + 8, _sp2 * _t33);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t63));
                    dest.putDouble(destOffset + 24, _sp2 * _t55);
                }
            }
        }
        return dest;
    }

    public static java.nio.ByteBuffer getRow_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int row) {
        Double3x3OpsKernelsAddress.getRow_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, row);
        return dest;
    }

    public static java.nio.ByteBuffer getRow_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int row) {
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        switch (row) {
            case 0: _idxSw0 = src.getDouble(srcOffset); _idxSw1 = src.getDouble(srcOffset + 24); _idxSw2 = src.getDouble(srcOffset + 48); break;
            case 1: _idxSw0 = src.getDouble(srcOffset + 8); _idxSw1 = src.getDouble(srcOffset + 32); _idxSw2 = src.getDouble(srcOffset + 56); break;
            case 2: _idxSw0 = src.getDouble(srcOffset + 16); _idxSw1 = src.getDouble(srcOffset + 40); _idxSw2 = src.getDouble(srcOffset + 64); break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dest.putDouble(destOffset, _idxSw0);
        dest.putDouble(destOffset + 8, _idxSw1);
        dest.putDouble(destOffset + 16, _idxSw2);
        return dest;
    }

    public static java.nio.ByteBuffer getScale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getScale_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getScale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getScale_api_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10))));
        dest.putDouble(destOffset + 8, java.lang.Math.sqrt(java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11))));
        dest.putDouble(destOffset + 16, java.lang.Math.sqrt(java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12))));
        return dest;
    }

    /** {@code getScale_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer getScale_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10)));
        dest.putDouble(destOffset + 8, java.lang.Math.sqrt(_self21 * _self21 + (_self01 * _self01 + _self11 * _self11)));
        dest.putDouble(destOffset + 16, java.lang.Math.sqrt(_self22 * _self22 + (_self02 * _self02 + _self12 * _self12)));
        return dest;
    }

    public static java.nio.ByteBuffer getTranslation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getTranslation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getTranslation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        dest.putDouble(destOffset, _self02);
        dest.putDouble(destOffset + 8, _self12);
        return dest;
    }

    public static java.nio.ByteBuffer getUnnormalizedRotation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        Double3x3OpsKernelsAddress.getUnnormalizedRotation_unsafe(UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer getUnnormalizedRotation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = _self00 + _self11;
        double _t10 = _self22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_self00 - (_self11 + _self22));
        double _t16 = 1.0 + (_self11 - (_self00 + _self22));
        double _t17 = 1.0 + (_self22 - _t0);
        return getUnnormalizedRotation_api_s9cd1b5fe_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t10, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code getUnnormalizedRotation_api}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer getUnnormalizedRotation_api_s9cd1b5fe_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self11, double _self22, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t10 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t1);
            dest.putDouble(destOffset + 8, _sp0 * _t7);
            dest.putDouble(destOffset + 16, _sp0 * _t9);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.putDouble(destOffset + 8, _sp3 * _t4);
                dest.putDouble(destOffset + 16, _sp3 * _t6);
                dest.putDouble(destOffset + 24, _sp3 * _t1);
            } else {
                if (_self11 > _self22) {
                    dest.putDouble(destOffset, _sp1 * _t4);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.putDouble(destOffset + 16, _sp1 * _t8);
                    dest.putDouble(destOffset + 24, _sp1 * _t7);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t6);
                    dest.putDouble(destOffset + 8, _sp2 * _t8);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.putDouble(destOffset + 24, _sp2 * _t9);
                }
            }
        }
        return dest;
    }

    public static java.nio.ByteBuffer cofactor_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.cofactor_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer cofactor_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return cofactor_api_fma(dest, destOffset, src, srcOffset);
        return cofactor_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code cofactor_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer cofactor_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = -_self12 * _self21;
        double _t10 = -_self10 * _self22;
        double _t12 = -(_self01 * _self22);
        double _t15 = _self02 * -_self11;
        dest.putDouble(destOffset, java.lang.Math.fma(_self11, _self22, _t9) - java.lang.Math.fma(_self12, _self21, _t9));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self02, _self21, _t12) - java.lang.Math.fma(_self01, _self22, _t12));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self01, _self12, _t15) - java.lang.Math.fma(_self02, _self11, _t15));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self12, _self20, _t10) - java.lang.Math.fma(_self10, _self22, _t10));
        return cofactor_api_fma_s2b430baa_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11 * _self20, -(_self02 * _self20), -(_self00 * _self21), _self00 * -_self12, _self01 * -_self10);
    }

    /** Piece 2 of {@code cofactor_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer cofactor_api_fma_s2b430baa_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t11, double _t13, double _t14, double _t16, double _t17) {
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self00, _self22, _t13) - java.lang.Math.fma(_self02, _self20, _t13));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self01, _self20, _t14) - java.lang.Math.fma(_self00, _self21, _t14));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self00, _self11, _t17) - java.lang.Math.fma(_self01, _self10, _t17));
        return dest;
    }

    /** {@code cofactor_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer cofactor_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self11 * _self22 - _self12 * _self21);
        dest.putDouble(destOffset + 8, _self02 * _self21 - _self01 * _self22);
        dest.putDouble(destOffset + 16, _self01 * _self12 - _self02 * _self11);
        dest.putDouble(destOffset + 24, _self12 * _self20 - _self10 * _self22);
        dest.putDouble(destOffset + 32, _self00 * _self22 - _self02 * _self20);
        dest.putDouble(destOffset + 40, _self02 * _self10 - _self00 * _self12);
        dest.putDouble(destOffset + 48, _self10 * _self21 - _self11 * _self20);
        dest.putDouble(destOffset + 56, _self01 * _self20 - _self00 * _self21);
        dest.putDouble(destOffset + 64, _self00 * _self11 - _self01 * _self10);
        return dest;
    }

    public static double determinant_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3x3OpsKernelsAddress.determinant_unsafe(_srcBase);
    }

    public static double determinant_api(java.nio.ByteBuffer src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return determinant_api_mulAdd(src, srcOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t3 = -(_self11 * _self20);
        double _t4 = -_self12 * _self21;
        double _t5 = -_self12 * _self20;
        double _ct0 = java.lang.Math.fma(src.getDouble(srcOffset + 48), java.lang.Math.fma(_self10, _self21, _t3) - java.lang.Math.fma(_self11, _self20, _t3), java.lang.Math.fma(_self00, java.lang.Math.fma(_self11, _self22, _t4) - java.lang.Math.fma(_self12, _self21, _t4), src.getDouble(srcOffset + 24) * (java.lang.Math.fma(_self12, _self20, _t5) - java.lang.Math.fma(_self10, _self22, _t5))));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.determinant_degenerate_unsafe(src, srcOffset);
            return Double3x3OpsKernelsByteBuffer.determinant_degenerate_api(src, srcOffset);
        }
        return _ct0;
    }

    /** {@code determinant_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double determinant_api_mulAdd(java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _ct0 = src.getDouble(srcOffset + 48) * (_self10 * _self21 - _self11 * _self20) + (_self00 * (_self11 * _self22 - _self12 * _self21) + src.getDouble(srcOffset + 24) * (_self12 * _self20 - _self10 * _self22));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.determinant_degenerate_unsafe(src, srcOffset);
            return Double3x3OpsKernelsByteBuffer.determinant_degenerate_api(src, srcOffset);
        }
        return _ct0;
    }

    public static double determinant_degenerate(java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.determinant_degenerate_unsafe(src, srcOffset);
        return Double3x3OpsKernelsByteBuffer.determinant_degenerate_api(src, srcOffset);
    }

    public static double determinant_degenerate_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3x3OpsKernelsAddress.determinant_degenerate_unsafe(_srcBase);
    }

    public static double determinant_degenerate_api(java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        return detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static double frobeniusNorm_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3x3OpsKernelsAddress.frobeniusNorm_unsafe(_srcBase);
    }

    public static double frobeniusNorm_api(java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self20 = src.getDouble(srcOffset + 16);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self21 = src.getDouble(srcOffset + 40);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            double _self22 = src.getDouble(srcOffset + 64);
            return java.lang.Math.sqrt(java.lang.Math.fma(_self00, _self00, _self01 * _self01) + java.lang.Math.fma(_self02, _self02, _self10 * _self10) + (java.lang.Math.fma(_self11, _self11, _self12 * _self12) + java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self21, _self21, _self22 * _self22))));
        } else {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self20 = src.getDouble(srcOffset + 16);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self21 = src.getDouble(srcOffset + 40);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            double _self22 = src.getDouble(srcOffset + 64);
            return java.lang.Math.sqrt(_self00 * _self00 + _self01 * _self01 + (_self02 * _self02 + _self10 * _self10) + (_self11 * _self11 + _self12 * _self12 + (_self20 * _self20 + (_self21 * _self21 + _self22 * _self22))));
        }
    }

    public static java.nio.ByteBuffer invert_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.invert_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer invert_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invert_api_fma(dest, destOffset, src, srcOffset);
        return invert_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code invert_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invert_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        return invert_api_fma_s8d266039_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self11, -_self02 * _self20, -_self00 * _self12, -_self00 * _self21, -_self01 * _self10, _t28, _t29, _t30, java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30))));
    }

    /** Piece 2 of {@code invert_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invert_api_fma_s8d266039_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invert_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.putDouble(destOffset, _t28 * _t35_inv);
        dest.putDouble(destOffset + 8, -_t30 * _t35_inv);
        dest.putDouble(destOffset + 16, _t29 * _t35_inv);
        dest.putDouble(destOffset + 24, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.putDouble(destOffset + 32, (java.lang.Math.fma(_self00, _self22, _t15) - java.lang.Math.fma(_self02, _self20, _t15)) * _t35_inv);
        dest.putDouble(destOffset + 40, (java.lang.Math.fma(_self01, _self20, _t17) - java.lang.Math.fma(_self00, _self21, _t17)) * _t35_inv);
        dest.putDouble(destOffset + 48, (java.lang.Math.fma(_self01, _self12, _t14) - java.lang.Math.fma(_self02, _self11, _t14)) * _t35_inv);
        dest.putDouble(destOffset + 56, (java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16)) * _t35_inv);
        dest.putDouble(destOffset + 64, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code invert_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invert_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invert_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.putDouble(destOffset, _t28 * _t35_inv);
        dest.putDouble(destOffset + 8, -_t30 * _t35_inv);
        dest.putDouble(destOffset + 16, _t29 * _t35_inv);
        dest.putDouble(destOffset + 24, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        return invert_api_mulAdd_s68293728_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t35_inv);
    }

    /** Piece 2 of {@code invert_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invert_api_mulAdd_s68293728_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t35_inv) {
        dest.putDouble(destOffset + 32, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        dest.putDouble(destOffset + 40, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.putDouble(destOffset + 48, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.putDouble(destOffset + 56, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.putDouble(destOffset + 64, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.nio.ByteBuffer invert_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.invert_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsByteBuffer.invert_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.ByteBuffer invert_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.invert_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer invert_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        dest.putDouble(destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.putDouble(destOffset + 8, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        return invert_degenerate_api_sbb651e39_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code invert_degenerate_api}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invert_degenerate_api_sbb651e39_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest.putDouble(destOffset + 16, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.putDouble(destOffset + 24, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        dest.putDouble(destOffset + 32, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.putDouble(destOffset + 40, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.putDouble(destOffset + 48, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.putDouble(destOffset + 56, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.putDouble(destOffset + 64, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static java.nio.ByteBuffer invertProduct_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.invertProduct_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer invertProduct_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        return invertProduct_api_fma_s2dc24fa2_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, -_other02 * _other11, -(_other11 * _other20), -_other12 * _other21, -_other12 * _other20, -(_self11 * _self20), -(_self12 * _self21), -(_self10 * _self22), -_other01 * _other22, -_self00 * _self21, -_self02 * _self20, -_self01 * _self22);
    }

    /** Piece 2 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_fma_s2dc24fa2_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30) {
        double _t81 = java.lang.Math.fma(_other10, _other21, _t21) - java.lang.Math.fma(_other11, _other20, _t21);
        double _t82 = java.lang.Math.fma(_other11, _other22, _t22) - java.lang.Math.fma(_other12, _other21, _t22);
        double _t83 = java.lang.Math.fma(_other10, _other22, _t23) - java.lang.Math.fma(_other12, _other20, _t23);
        double _ct0 = java.lang.Math.fma(_other02, _t81, java.lang.Math.fma(_other00, _t82, -(_other01 * _t83)));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_other00 * _other11 * _other22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_api_fma_s2dc24fa2_2(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t20, _t27, _t28, _t29, _t30, -_self01 * _self10, -_self00 * _self12, -_self02 * _self11, -_other00 * _other12, -_other02 * _other20, -_other01 * _other10, -_other00 * _other21, _t81, _t82, _t83, java.lang.Math.fma(_self10, _self21, _t24) - java.lang.Math.fma(_self11, _self20, _t24), java.lang.Math.fma(_self11, _self22, _t25) - java.lang.Math.fma(_self12, _self21, _t25), java.lang.Math.fma(_self12, _self20, _t26) - java.lang.Math.fma(_self10, _self22, _t26), 1.0 / _ct0);
    }

    /** Piece 3 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_fma_s2dc24fa2_2(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t20, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86, double _t109) {
        double _ct1 = java.lang.Math.fma(_self02, _t84, java.lang.Math.fma(_self00, _t85, _self01 * _t86));
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t111 = 1.0 / _ct1;
        return invertProduct_api_fma_s2dc24fa2_3(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t30, _t31, _t32, _t33, _t83, _t109, _t111, (java.lang.Math.fma(_other01, _other12, _t20) - java.lang.Math.fma(_other02, _other11, _t20)) * _t109, (java.lang.Math.fma(_other02, _other21, _t27) - java.lang.Math.fma(_other01, _other22, _t27)) * _t109, _t82 * _t109, (java.lang.Math.fma(_other02, _other10, _t34) - java.lang.Math.fma(_other00, _other12, _t34)) * _t109, (java.lang.Math.fma(_other00, _other22, _t35) - java.lang.Math.fma(_other02, _other20, _t35)) * _t109, (java.lang.Math.fma(_other00, _other11, _t36) - java.lang.Math.fma(_other01, _other10, _t36)) * _t109, (java.lang.Math.fma(_other01, _other20, _t37) - java.lang.Math.fma(_other00, _other21, _t37)) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (java.lang.Math.fma(_self01, _self20, _t28) - java.lang.Math.fma(_self00, _self21, _t28)) * _t111);
    }

    /** Piece 4 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_fma_s2dc24fa2_3(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t30, double _t31, double _t32, double _t33, double _t83, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141) {
        double _t142 = (java.lang.Math.fma(_self00, _self22, _t29) - java.lang.Math.fma(_self02, _self20, _t29)) * _t111;
        double _t143 = (java.lang.Math.fma(_self02, _self21, _t30) - java.lang.Math.fma(_self01, _self22, _t30)) * _t111;
        double _t147 = -_t83 * _t109;
        dest.putDouble(destOffset, java.lang.Math.fma(_t120, _t138, java.lang.Math.fma(_t122, _t139, _t124 * _t140)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t132, _t138, java.lang.Math.fma(_t133, _t139, _t147 * _t140)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t135, _t138, java.lang.Math.fma(_t136, _t139, _t137 * _t140)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t120, _t141, java.lang.Math.fma(_t122, _t142, _t124 * _t143)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t132, _t141, java.lang.Math.fma(_t133, _t142, _t147 * _t143)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t135, _t141, java.lang.Math.fma(_t136, _t142, _t137 * _t143)));
        return invertProduct_api_fma_s2dc24fa2_4(dest, destOffset, _t120, _t122, _t124, _t132, _t133, _t135, _t136, _t137, (java.lang.Math.fma(_self00, _self11, _t31) - java.lang.Math.fma(_self01, _self10, _t31)) * _t111, (java.lang.Math.fma(_self02, _self10, _t32) - java.lang.Math.fma(_self00, _self12, _t32)) * _t111, (java.lang.Math.fma(_self01, _self12, _t33) - java.lang.Math.fma(_self02, _self11, _t33)) * _t111, _t147);
    }

    /** Piece 5 of {@code invertProduct_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_fma_s2dc24fa2_4(java.nio.ByteBuffer dest, int destOffset, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t144, double _t145, double _t146, double _t147) {
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t120, _t144, java.lang.Math.fma(_t122, _t145, _t124 * _t146)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t132, _t144, java.lang.Math.fma(_t133, _t145, _t147 * _t146)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t135, _t144, java.lang.Math.fma(_t136, _t145, _t137 * _t146)));
        return dest;
    }

    /** {@code invertProduct_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        return invertProduct_api_mulAdd_s234a47a5_1(dest, destOffset, src, srcOffset, other, otherOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _other10 * _other21 - _other11 * _other20, _other11 * _other22 - _other12 * _other21, _other10 * _other22 - _other12 * _other20, _self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21, _self12 * _self20 - _self10 * _self22);
    }

    /** Piece 2 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_mulAdd_s234a47a5_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22, double _t81, double _t82, double _t83, double _t84, double _t85, double _t86) {
        double _ct0 = _other02 * _t81 + (_other00 * _t82 - _other01 * _t83);
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_other00 * _other11 * _other22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t109 = 1.0 / _ct0;
        double _ct1 = _self02 * _t84 + (_self00 * _t85 + _self01 * _t86);
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        double _t111 = 1.0 / _ct1;
        return invertProduct_api_mulAdd_s234a47a5_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t83, _t109, _t111, (_other01 * _other12 - _other02 * _other11) * _t109, (_other02 * _other21 - _other01 * _other22) * _t109, _t82 * _t109, (_other02 * _other10 - _other00 * _other12) * _t109, (_other00 * _other22 - _other02 * _other20) * _t109, (_other00 * _other11 - _other01 * _other10) * _t109, (_other01 * _other20 - _other00 * _other21) * _t109, _t81 * _t109, _t84 * _t111, _t86 * _t111, _t85 * _t111, (_self01 * _self20 - _self00 * _self21) * _t111);
    }

    /** Piece 3 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_mulAdd_s234a47a5_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t83, double _t109, double _t111, double _t120, double _t122, double _t124, double _t132, double _t133, double _t135, double _t136, double _t137, double _t138, double _t139, double _t140, double _t141) {
        double _t142 = (_self00 * _self22 - _self02 * _self20) * _t111;
        double _t143 = (_self02 * _self21 - _self01 * _self22) * _t111;
        double _t144 = (_self00 * _self11 - _self01 * _self10) * _t111;
        double _t145 = (_self02 * _self10 - _self00 * _self12) * _t111;
        double _t146 = (_self01 * _self12 - _self02 * _self11) * _t111;
        double _t147 = -_t83 * _t109;
        dest.putDouble(destOffset, _t120 * _t138 + (_t122 * _t139 + _t124 * _t140));
        dest.putDouble(destOffset + 8, _t132 * _t138 + (_t133 * _t139 + _t147 * _t140));
        dest.putDouble(destOffset + 16, _t135 * _t138 + (_t136 * _t139 + _t137 * _t140));
        dest.putDouble(destOffset + 24, _t120 * _t141 + (_t122 * _t142 + _t124 * _t143));
        dest.putDouble(destOffset + 32, _t132 * _t141 + (_t133 * _t142 + _t147 * _t143));
        dest.putDouble(destOffset + 40, _t135 * _t141 + (_t136 * _t142 + _t137 * _t143));
        dest.putDouble(destOffset + 48, _t120 * _t144 + (_t122 * _t145 + _t124 * _t146));
        return invertProduct_api_mulAdd_s234a47a5_3(dest, destOffset, _t132, _t133, _t135, _t136, _t137, _t144, _t145, _t146, _t147);
    }

    /** Piece 4 of {@code invertProduct_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_api_mulAdd_s234a47a5_3(java.nio.ByteBuffer dest, int destOffset, double _t132, double _t133, double _t135, double _t136, double _t137, double _t144, double _t145, double _t146, double _t147) {
        dest.putDouble(destOffset + 56, _t132 * _t144 + (_t133 * _t145 + _t147 * _t146));
        dest.putDouble(destOffset + 64, _t135 * _t144 + (_t136 * _t145 + _t137 * _t146));
        return dest;
    }

    public static java.nio.ByteBuffer invertProduct_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.invertProduct_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static java.nio.ByteBuffer invertProduct_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.invertProduct_degenerate_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer invertProduct_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return invertProduct_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code invertProduct_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        return invertProduct_degenerate_api_fma_sdbea5e19_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other21, _other22, unitScale(_other20, _other21, _other22), _t1, _t2, unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2);
    }

    /** Piece 2 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_fma_sdbea5e19_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other21, double _other22, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27) {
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
        return invertProduct_degenerate_api_fma_sdbea5e19_2(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_fma_sdbea5e19_2(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99, double _t102, double _t103) {
        double _t116 = -(_sp0 * detCold(_t24, _t25, _t31, _t32));
        double _t117 = -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv);
        dest.putDouble(destOffset, java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103)));
        return invertProduct_degenerate_api_fma_sdbea5e19_3(dest, destOffset, _t98, _t99, _t102, _t103, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, _t116, _t117, -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_fma_sdbea5e19_3(java.nio.ByteBuffer dest, int destOffset, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109)));
        return dest;
    }

    /** {@code invertProduct_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        double _t1 = unitScale(_other00, _other01, _other02);
        double _t2 = unitScale(_other10, _other11, _other12);
        return invertProduct_degenerate_api_mulAdd_s913a584c_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other21, _other22, unitScale(_other20, _other21, _other22), _t1, _t2, unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22), _other01 * _t1, _other02 * _t1, _other11 * _t2, _other12 * _t2);
    }

    /** Piece 2 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_mulAdd_s913a584c_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _other00, double _other10, double _other20, double _other21, double _other22, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27) {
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
        return invertProduct_degenerate_api_mulAdd_s913a584c_2(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_mulAdd_s913a584c_2(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99, double _t102, double _t103) {
        double _t116 = -(_sp0 * detCold(_t24, _t25, _t31, _t32));
        double _t117 = -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv);
        dest.putDouble(destOffset, _t98 * _t99 + (_t116 * _t117 + _t102 * _t103));
        return invertProduct_degenerate_api_mulAdd_s913a584c_3(dest, destOffset, _t98, _t99, _t102, _t103, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, _t116, _t117, -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer invertProduct_degenerate_api_mulAdd_s913a584c_3(java.nio.ByteBuffer dest, int destOffset, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        dest.putDouble(destOffset + 8, _t121 * _t99 + (_t122 * _t103 + _t117 * _t112));
        dest.putDouble(destOffset + 16, _t113 * _t99 + (_t123 * _t117 + _t115 * _t103));
        dest.putDouble(destOffset + 24, _t118 * _t98 + (_t116 * _t105 + _t119 * _t102));
        dest.putDouble(destOffset + 32, _t121 * _t118 + (_t122 * _t119 + _t112 * _t105));
        dest.putDouble(destOffset + 40, _t118 * _t113 + (_t123 * _t105 + _t119 * _t115));
        dest.putDouble(destOffset + 48, _t98 * _t107 + (_t116 * _t120 + _t102 * _t109));
        dest.putDouble(destOffset + 56, _t121 * _t107 + (_t122 * _t109 + _t120 * _t112));
        dest.putDouble(destOffset + 64, _t113 * _t107 + (_t123 * _t120 + _t115 * _t109));
        return dest;
    }

    public static java.nio.ByteBuffer normal_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.normal_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer normal_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return normal_api_fma(dest, destOffset, src, srcOffset);
        return normal_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code normal_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer normal_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t10 = -_self12 * _self21;
        double _t11 = -(_self11 * _self20);
        double _t12 = -_self12 * _self20;
        double _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        double _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        double _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        return normal_api_fma_sa6461d64_1(dest, destOffset, src, srcOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self20, -_self00 * _self21, -_self02 * _self11, -_self00 * _self12, -_self01 * _self10, _t28, _t29, _t30, java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30))));
    }

    /** Piece 2 of {@code normal_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer normal_api_fma_sa6461d64_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t28, double _t29, double _t30, double _t35) {
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308) && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.normal_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.putDouble(destOffset, _t28 * _t35_inv);
        dest.putDouble(destOffset + 8, (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv);
        dest.putDouble(destOffset + 16, (java.lang.Math.fma(_self01, _self12, _t16) - java.lang.Math.fma(_self02, _self11, _t16)) * _t35_inv);
        dest.putDouble(destOffset + 24, -_t30 * _t35_inv);
        dest.putDouble(destOffset + 32, (java.lang.Math.fma(_self00, _self22, _t14) - java.lang.Math.fma(_self02, _self20, _t14)) * _t35_inv);
        dest.putDouble(destOffset + 40, (java.lang.Math.fma(_self02, _self10, _t17) - java.lang.Math.fma(_self00, _self12, _t17)) * _t35_inv);
        dest.putDouble(destOffset + 48, _t29 * _t35_inv);
        dest.putDouble(destOffset + 56, (java.lang.Math.fma(_self01, _self20, _t15) - java.lang.Math.fma(_self00, _self21, _t15)) * _t35_inv);
        dest.putDouble(destOffset + 64, (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv);
        return dest;
    }

    /** {@code normal_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer normal_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t28 = _self11 * _self22 - _self12 * _self21;
        double _t29 = _self10 * _self21 - _self11 * _self20;
        double _t30 = _self10 * _self22 - _self12 * _self20;
        double _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308 && java.lang.Math.abs(_t35) < 4.49423283715579E307)) return Double3x3OpsKernelsByteBuffer.normal_degenerate(dest, destOffset, src, srcOffset);
        double _t35_inv = 1.0 / _t35;
        dest.putDouble(destOffset, _t28 * _t35_inv);
        dest.putDouble(destOffset + 8, (_self02 * _self21 - _self01 * _self22) * _t35_inv);
        dest.putDouble(destOffset + 16, (_self01 * _self12 - _self02 * _self11) * _t35_inv);
        dest.putDouble(destOffset + 24, -_t30 * _t35_inv);
        return normal_api_mulAdd_sddc059ab_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t29, _t35_inv);
    }

    /** Piece 2 of {@code normal_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer normal_api_mulAdd_sddc059ab_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t29, double _t35_inv) {
        dest.putDouble(destOffset + 32, (_self00 * _self22 - _self02 * _self20) * _t35_inv);
        dest.putDouble(destOffset + 40, (_self02 * _self10 - _self00 * _self12) * _t35_inv);
        dest.putDouble(destOffset + 48, _t29 * _t35_inv);
        dest.putDouble(destOffset + 56, (_self01 * _self20 - _self00 * _self21) * _t35_inv);
        dest.putDouble(destOffset + 64, (_self00 * _self11 - _self01 * _self10) * _t35_inv);
        return dest;
    }

    public static java.nio.ByteBuffer normal_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.normal_degenerate_unsafe(dest, destOffset, src, srcOffset);
        return Double3x3OpsKernelsByteBuffer.normal_degenerate_api(dest, destOffset, src, srcOffset);
    }

    public static java.nio.ByteBuffer normal_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.normal_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer normal_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        dest.putDouble(destOffset, _sp0 * detCold(_t12, _t13, _t14, _t15));
        dest.putDouble(destOffset + 8, -_sp1 * detCold(_t17, _t18, _t14, _t15));
        return normal_degenerate_api_s6b87b93a_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _sp1, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate_api}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer normal_degenerate_api_s6b87b93a_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest.putDouble(destOffset + 16, _sp2 * detCold(_t17, _t18, _t12, _t13));
        dest.putDouble(destOffset + 24, _sp0 * -detCold(_t19, _t13, _t20, _t15));
        dest.putDouble(destOffset + 32, _sp1 * detCold(_t16, _t18, _t20, _t15));
        dest.putDouble(destOffset + 40, _sp2 * -detCold(_t16, _t18, _t19, _t13));
        dest.putDouble(destOffset + 48, _sp0 * detCold(_t19, _t12, _t20, _t14));
        dest.putDouble(destOffset + 56, -_sp1 * detCold(_t16, _t17, _t20, _t14));
        dest.putDouble(destOffset + 64, _sp2 * detCold(_t16, _t17, _t19, _t12));
        return dest;
    }

    public static double trace_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3x3OpsKernelsAddress.trace_unsafe(_srcBase);
    }

    public static double trace_api(java.nio.ByteBuffer src, int srcOffset) {
        return src.getDouble(srcOffset + 64) + (src.getDouble(srcOffset) + src.getDouble(srcOffset + 32));
    }

    public static java.nio.ByteBuffer transpose_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.transpose_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer transpose_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self01);
        dest.putDouble(destOffset + 16, _self02);
        dest.putDouble(destOffset + 24, _self10);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self12);
        dest.putDouble(destOffset + 48, _self20);
        dest.putDouble(destOffset + 56, _self21);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer add_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer add_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = src.getDouble(srcOffset + _i * 8);
            double _eother = other.getDouble(otherOffset + _i * 8);
            dest.putDouble(destOffset + _i * 8, _eother + _eself);
        }
        return dest;
    }

    public static java.nio.ByteBuffer mul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer mul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = src.getDouble(srcOffset + _i * 8);
            dest.putDouble(destOffset + _i * 8, scalar * _eself);
        }
        return dest;
    }

    public static java.nio.ByteBuffer negate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer negate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = src.getDouble(srcOffset + _i * 8);
            dest.putDouble(destOffset + _i * 8, -_eself);
        }
        return dest;
    }

    public static java.nio.ByteBuffer sub_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer sub_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            double _eself = src.getDouble(srcOffset + _i * 8);
            double _eother = other.getDouble(otherOffset + _i * 8);
            dest.putDouble(destOffset + _i * 8, _eself - _eother);
        }
        return dest;
    }

    public static java.nio.ByteBuffer set_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer set_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        for (int _i = 0; _i < 9; _i++) {
            double _ev = v.getDouble(vOffset + _i * 8);
            dest.putDouble(destOffset + _i * 8, _ev);
        }
        return dest;
    }

    public static java.nio.ByteBuffer setMat2x2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset;
        Double3x3OpsKernelsAddress.setMat2x2_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.ByteBuffer setMat2x2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        double _m00 = m.getDouble(mOffset);
        double _m10 = m.getDouble(mOffset + 8);
        double _m01 = m.getDouble(mOffset + 16);
        double _m11 = m.getDouble(mOffset + 24);
        dest.putDouble(destOffset, _m00);
        dest.putDouble(destOffset + 8, _m10);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _m01);
        dest.putDouble(destOffset + 32, _m11);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer setMat2x3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset;
        Double3x3OpsKernelsAddress.setMat2x3_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.ByteBuffer setMat2x3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        double _m00 = m.getDouble(mOffset);
        double _m10 = m.getDouble(mOffset + 8);
        double _m01 = m.getDouble(mOffset + 16);
        double _m11 = m.getDouble(mOffset + 24);
        double _m02 = m.getDouble(mOffset + 32);
        double _m12 = m.getDouble(mOffset + 40);
        dest.putDouble(destOffset, _m00);
        dest.putDouble(destOffset + 8, _m10);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _m01);
        dest.putDouble(destOffset + 32, _m11);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, _m02);
        dest.putDouble(destOffset + 56, _m12);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer setMat3x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset;
        Double3x3OpsKernelsAddress.setMat3x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.ByteBuffer setMat3x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        double _m00 = m.getDouble(mOffset);
        double _m01 = m.getDouble(mOffset + 8);
        double _m02 = m.getDouble(mOffset + 16);
        double _m10 = m.getDouble(mOffset + 32);
        double _m11 = m.getDouble(mOffset + 40);
        double _m12 = m.getDouble(mOffset + 48);
        double _m20 = m.getDouble(mOffset + 64);
        double _m21 = m.getDouble(mOffset + 72);
        double _m22 = m.getDouble(mOffset + 80);
        dest.putDouble(destOffset, _m00);
        dest.putDouble(destOffset + 8, _m10);
        dest.putDouble(destOffset + 16, _m20);
        dest.putDouble(destOffset + 24, _m01);
        dest.putDouble(destOffset + 32, _m11);
        dest.putDouble(destOffset + 40, _m21);
        dest.putDouble(destOffset + 48, _m02);
        dest.putDouble(destOffset + 56, _m12);
        dest.putDouble(destOffset + 64, _m22);
        return dest;
    }

    public static java.nio.ByteBuffer setMat4x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _mBase = UnsafeOpsHolder.U.getLong(m, UnsafeCopy.BB_ADDRESS_OFFSET) + mOffset;
        Double3x3OpsKernelsAddress.setMat4x4_unsafe(_destBase, _mBase);
        return dest;
    }

    public static java.nio.ByteBuffer setMat4x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            int _lom = _l * 4;
            double _em0 = m.getDouble(mOffset + _lom * 8);
            double _em1 = m.getDouble(mOffset + (_lom + 1) * 8);
            double _em2 = m.getDouble(mOffset + (_lom + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _em0);
            dest.putDouble(destOffset + (_lo + 1) * 8, _em1);
            dest.putDouble(destOffset + (_lo + 2) * 8, _em2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer withTranslation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double tX, double tY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, tX, tY);
        return dest;
    }

    public static java.nio.ByteBuffer withTranslation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double tX, double tY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, tX);
        dest.putDouble(destOffset + 56, tY);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer withTranslation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t, int tOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _tBase = UnsafeOpsHolder.U.getLong(t, UnsafeCopy.BB_ADDRESS_OFFSET) + tOffset;
        Double3x3OpsKernelsAddress.withTranslation_unsafe(_destBase, _srcBase, _tBase);
        return dest;
    }

    public static java.nio.ByteBuffer withTranslation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t, int tOffset) {
        double _tx = t.getDouble(tOffset);
        double _ty = t.getDouble(tOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _tx);
        dest.putDouble(destOffset + 56, _ty);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer makeFromRigid_unsafe(java.nio.ByteBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeFromRigid_unsafe(_destBase, rRX, rRY, rRZ, rRW);
        return dest;
    }

    public static java.nio.ByteBuffer makeFromRigid_api(java.nio.ByteBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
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
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(rRY, _t5, _t6));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(rRZ, _t5, -_t7));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(rRY, _t5, -_t6));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t2, _t5, _t9));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(rRZ, _t3, _t8));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(rRZ, _t5, _t7));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(rRZ, _t3, -_t8));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /**
     * {@code makeFromRigid_api} with plain multiply-adds ({@code joml.useFma}). Shared by the
     * identical private paths of {@code makeFromRigid} and {@code makeFromDualQuat}; reached only
     * through them.
     */
    private static java.nio.ByteBuffer makeFromRigid_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double rRX, double rRY, double rRZ, double rRW) {
        double _t0 = -rRY;
        double _t2 = -rRX;
        double _t3 = rRY + rRY;
        double _t4 = rRZ + rRZ;
        double _t5 = rRX + rRX;
        double _t6 = rRW * _t4;
        double _t7 = rRW * _t3;
        double _t8 = rRW * _t5;
        double _t9 = 1.0 - rRZ * _t4;
        dest.putDouble(destOffset, _t0 * _t3 + _t9);
        dest.putDouble(destOffset + 8, rRY * _t5 + _t6);
        dest.putDouble(destOffset + 16, rRZ * _t5 - _t7);
        dest.putDouble(destOffset + 24, rRY * _t5 - _t6);
        dest.putDouble(destOffset + 32, _t2 * _t5 + _t9);
        dest.putDouble(destOffset + 40, rRZ * _t3 + _t8);
        dest.putDouble(destOffset + 48, rRZ * _t5 + _t7);
        dest.putDouble(destOffset + 56, rRZ * _t3 - _t8);
        dest.putDouble(destOffset + 64, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.ByteBuffer makeFromTransform_unsafe(java.nio.ByteBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeFromTransform_unsafe(_destBase, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeFromTransform_api(java.nio.ByteBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromTransform_api_mulAdd(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        dest.putDouble(destOffset, java.lang.Math.fma(-java.lang.Math.fma(tRY, tRY, _t3), _t0, tSX));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(tRX, tRY, _t4) * _t0);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(tRX, tRZ, -_t5) * _t0);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(tRX, tRY, -_t4) * _t1);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, _t3), _t1, tSY));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(tRY, tRZ, _t6) * _t1);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(tRX, tRZ, _t5) * _t2);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(tRY, tRZ, -_t6) * _t2);
        dest.putDouble(destOffset + 64, java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, tRY * tRY), _t2, tSZ));
        return dest;
    }

    /** {@code makeFromTransform_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeFromTransform_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double _t0 = tSX + tSX;
        double _t1 = tSY + tSY;
        double _t2 = tSZ + tSZ;
        double _t3 = tRZ * tRZ;
        double _t4 = tRZ * tRW;
        double _t5 = tRY * tRW;
        double _t6 = tRX * tRW;
        dest.putDouble(destOffset, tSX - (tRY * tRY + _t3) * _t0);
        dest.putDouble(destOffset + 8, (tRX * tRY + _t4) * _t0);
        dest.putDouble(destOffset + 16, (tRX * tRZ - _t5) * _t0);
        dest.putDouble(destOffset + 24, (tRX * tRY - _t4) * _t1);
        dest.putDouble(destOffset + 32, tSY - (tRX * tRX + _t3) * _t1);
        dest.putDouble(destOffset + 40, (tRY * tRZ + _t6) * _t1);
        dest.putDouble(destOffset + 48, (tRX * tRZ + _t5) * _t2);
        dest.putDouble(destOffset + 56, (tRY * tRZ - _t6) * _t2);
        dest.putDouble(destOffset + 64, tSZ - (tRX * tRX + tRY * tRY) * _t2);
        return dest;
    }

    public static java.nio.ByteBuffer to2x2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.to2x2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer to2x2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self01);
        dest.putDouble(destOffset + 24, _self11);
        return dest;
    }

    public static java.nio.ByteBuffer to2x3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.to2x3_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer to2x3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _loself = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _loself * 8);
            double _eself1 = src.getDouble(srcOffset + (_loself + 1) * 8);
            dest.putDouble(destOffset + _lo * 8, _eself0);
            dest.putDouble(destOffset + (_lo + 1) * 8, _eself1);
        }
        return dest;
    }

    public static java.nio.ByteBuffer to3x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.to3x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer to3x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self01);
        dest.putDouble(destOffset + 16, _self02);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, _self10);
        dest.putDouble(destOffset + 40, _self11);
        dest.putDouble(destOffset + 48, _self12);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, _self20);
        dest.putDouble(destOffset + 72, _self21);
        dest.putDouble(destOffset + 80, _self22);
        dest.putDouble(destOffset + 88, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer to4x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.to4x4_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer to4x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, _self01);
        dest.putDouble(destOffset + 40, _self11);
        dest.putDouble(destOffset + 48, _self21);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, _self02);
        dest.putDouble(destOffset + 72, _self12);
        dest.putDouble(destOffset + 80, _self22);
        dest.putDouble(destOffset + 88, 0.0);
        dest.putDouble(destOffset + 96, 0.0);
        dest.putDouble(destOffset + 104, 0.0);
        dest.putDouble(destOffset + 112, 0.0);
        dest.putDouble(destOffset + 120, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer toDualQuat_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.toDualQuat_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer toDualQuat_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t1 = 1.0 - _self00;
        double _t13 = _self22 + (_self00 + _self11);
        double _t14 = 1.0 + _t13;
        double _t15 = _self00 + (1.0 - _self11 - _self22);
        double _t16 = _self11 + (_t1 - _self22);
        double _t17 = _self22 + (_t1 - _self11);
        return toDualQuat_api_s7675600_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code toDualQuat_api}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toDualQuat_api_s7675600_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self11, double _self22, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t13 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t3);
            dest.putDouble(destOffset + 8, _sp0 * _t7);
            dest.putDouble(destOffset + 16, _sp0 * _t9);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t14));
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t15));
                dest.putDouble(destOffset + 8, _sp3 * _t5);
                dest.putDouble(destOffset + 16, _sp3 * _t6);
                dest.putDouble(destOffset + 24, _sp3 * _t3);
            } else {
                if (_self11 > _self22) {
                    dest.putDouble(destOffset, _sp1 * _t5);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t16));
                    dest.putDouble(destOffset + 16, _sp1 * _t8);
                    dest.putDouble(destOffset + 24, _sp1 * _t7);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t6);
                    dest.putDouble(destOffset + 8, _sp2 * _t8);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t17));
                    dest.putDouble(destOffset + 24, _sp2 * _t9);
                }
            }
        }
        dest.putDouble(destOffset + 32, 0.0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer toRigid_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.toRigid_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer toRigid_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _ct0 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _ct1 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        return toRigid_api_fma_se91a3fa7_1(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, 1.0 / java.lang.Math.sqrt(_ct0), _t16, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** Piece 2 of {@code toRigid_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_fma_se91a3fa7_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21) {
        double _t23 = _self21 * _t15;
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
        return toRigid_api_fma_se91a3fa7_2(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, java.lang.Math.fma(_self12, _t16, _t23), java.lang.Math.fma(_self21, _t15, -_t20), _t43, java.lang.Math.fma(_self01, _t15, _t44), java.lang.Math.fma(_self02, _t16, _t45), java.lang.Math.fma(_self02, _t16, -_t45), java.lang.Math.fma(-_self01, _t15, _t44), _t58, 0.5 / java.lang.Math.sqrt(_t58), _t60, _t61, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t46)), 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code toRigid_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_fma_se91a3fa7_2(java.nio.ByteBuffer dest, int destOffset, double _self11, double _self22, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0, double _t60, double _t61, double _t62, double _sp1, double _sp2) {
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t62);
        if (java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t43)) > 0.0) {
            dest.putDouble(destOffset + 24, _sp0 * _t31);
            dest.putDouble(destOffset + 32, _sp0 * _t51);
            dest.putDouble(destOffset + 40, _sp0 * _t52);
            dest.putDouble(destOffset + 48, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t62));
                dest.putDouble(destOffset + 32, _sp3 * _t49);
                dest.putDouble(destOffset + 40, _sp3 * _t50);
                dest.putDouble(destOffset + 48, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.putDouble(destOffset + 24, _sp1 * _t49);
                    dest.putDouble(destOffset + 32, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.putDouble(destOffset + 40, _sp1 * _t27);
                    dest.putDouble(destOffset + 48, _sp1 * _t51);
                } else {
                    dest.putDouble(destOffset + 24, _sp2 * _t50);
                    dest.putDouble(destOffset + 32, _sp2 * _t27);
                    dest.putDouble(destOffset + 40, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.putDouble(destOffset + 48, _sp2 * _t52);
                }
            }
        }
        return toRigid_api_fma_se91a3fa7_3(dest, destOffset);
    }

    /** Piece 4 of {@code toRigid_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_fma_se91a3fa7_3(java.nio.ByteBuffer dest, int destOffset) {
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        return dest;
    }

    /** {@code toRigid_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _ct0 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _ct1 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _ct2 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate(dest, destOffset, src, srcOffset);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        return toRigid_api_mulAdd_sc991057e_1(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t15, _t16, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17, _self21 * _t15);
    }

    /** Piece 2 of {@code toRigid_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_mulAdd_sc991057e_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t23) {
        double _t24 = _self11 * _t15;
        double _t26 = _self00 * _t17;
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
        return toRigid_api_mulAdd_sc991057e_2(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, _self12 * _t16 + _t23, _self21 * _t15 - _t20, _t43, _self01 * _t15 + _t44, _self02 * _t16 + _t45, _self02 * _t16 - _t45, _t44 - _self01 * _t15, _t58, 0.5 / java.lang.Math.sqrt(_t58), _t60, _t61, _t62, 0.5 / java.lang.Math.sqrt(_t60), 0.5 / java.lang.Math.sqrt(_t61), 0.5 / java.lang.Math.sqrt(_t62));
    }

    /** Piece 3 of {@code toRigid_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_mulAdd_sc991057e_2(java.nio.ByteBuffer dest, int destOffset, double _self11, double _self22, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0, double _t60, double _t61, double _t62, double _sp1, double _sp2, double _sp3) {
        if (_self11 * _t15 + (_self22 * _t16 + _t43) > 0.0) {
            dest.putDouble(destOffset + 24, _sp0 * _t31);
            dest.putDouble(destOffset + 32, _sp0 * _t51);
            dest.putDouble(destOffset + 40, _sp0 * _t52);
            dest.putDouble(destOffset + 48, 0.5 * java.lang.Math.sqrt(_t58));
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t62));
                dest.putDouble(destOffset + 32, _sp3 * _t49);
                dest.putDouble(destOffset + 40, _sp3 * _t50);
                dest.putDouble(destOffset + 48, _sp3 * _t31);
            } else {
                if (_t24 > _t19) {
                    dest.putDouble(destOffset + 24, _sp1 * _t49);
                    dest.putDouble(destOffset + 32, 0.5 * java.lang.Math.sqrt(_t60));
                    dest.putDouble(destOffset + 40, _sp1 * _t27);
                    dest.putDouble(destOffset + 48, _sp1 * _t51);
                } else {
                    dest.putDouble(destOffset + 24, _sp2 * _t50);
                    dest.putDouble(destOffset + 32, _sp2 * _t27);
                    dest.putDouble(destOffset + 40, 0.5 * java.lang.Math.sqrt(_t61));
                    dest.putDouble(destOffset + 48, _sp2 * _t52);
                }
            }
        }
        return toRigid_api_mulAdd_sc991057e_3(dest, destOffset);
    }

    /** Piece 4 of {@code toRigid_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toRigid_api_mulAdd_sc991057e_3(java.nio.ByteBuffer dest, int destOffset) {
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer toRigid_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.toRigid_degenerate_unsafe(dest, destOffset, src, srcOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    public static java.nio.ByteBuffer toRigid_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.toRigid_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer toRigid_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toRigid_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
            dest.putDouble(destOffset + 24, _sp0 * _t170);
            dest.putDouble(destOffset + 32, _sp0 * _t189);
            dest.putDouble(destOffset + 40, _sp0 * _t190);
            dest.putDouble(destOffset + 48, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t196));
                dest.putDouble(destOffset + 32, _sp3 * _t187);
                dest.putDouble(destOffset + 40, _sp3 * _t188);
                dest.putDouble(destOffset + 48, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.putDouble(destOffset + 24, _sp1 * _t187);
                    dest.putDouble(destOffset + 32, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.putDouble(destOffset + 40, _sp1 * _t172);
                    dest.putDouble(destOffset + 48, _sp1 * _t189);
                } else {
                    dest.putDouble(destOffset + 24, _sp2 * _t188);
                    dest.putDouble(destOffset + 32, _sp2 * _t172);
                    dest.putDouble(destOffset + 40, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.putDouble(destOffset + 48, _sp2 * _t190);
                }
            }
        }
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        return dest;
    }

    /** {@code toRigid_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toRigid_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
            dest.putDouble(destOffset + 24, _sp0 * _t170);
            dest.putDouble(destOffset + 32, _sp0 * _t189);
            dest.putDouble(destOffset + 40, _sp0 * _t190);
            dest.putDouble(destOffset + 48, 0.5 * java.lang.Math.sqrt(_t195));
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t196));
                dest.putDouble(destOffset + 32, _sp3 * _t187);
                dest.putDouble(destOffset + 40, _sp3 * _t188);
                dest.putDouble(destOffset + 48, _sp3 * _t170);
            } else {
                if (_t158 > _t162) {
                    dest.putDouble(destOffset + 24, _sp1 * _t187);
                    dest.putDouble(destOffset + 32, 0.5 * java.lang.Math.sqrt(_t197));
                    dest.putDouble(destOffset + 40, _sp1 * _t172);
                    dest.putDouble(destOffset + 48, _sp1 * _t189);
                } else {
                    dest.putDouble(destOffset + 24, _sp2 * _t188);
                    dest.putDouble(destOffset + 32, _sp2 * _t172);
                    dest.putDouble(destOffset + 40, 0.5 * java.lang.Math.sqrt(_t198));
                    dest.putDouble(destOffset + 48, _sp2 * _t190);
                }
            }
        }
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer toTransform_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.toTransform_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer toTransform_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t12 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t14 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        return toTransform_api_fma_sc11e3d02_4(dest, destOffset, _self00, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16);
    }

    /** Part 1 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static double toTransform_api_fma_sc11e3d02_1(double _self01, double _self02, double _t15, double _t16, double _t19, double _t20, double _t21, double _t22, double _t24, double _t25, double _t27) {
        return java.lang.Math.fma(java.lang.Math.fma(-_t19, _t20, _t21 * _t22), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t19, _t24, -(_t25 * _t22)), _self02 * _t16, java.lang.Math.fma(_t25, _t20, -(_t21 * _t24)) * _t27));
    }

    /** Part 2 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static void toTransform_api_fma_sc11e3d02_2(java.nio.ByteBuffer dest, int destOffset, double _t20, double _t25, double _t28, double _t32, double _t33, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        dest.putDouble(destOffset + 32, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.putDouble(destOffset + 40, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.putDouble(destOffset + 48, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
    }

    /** Part 3 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_fma_sc11e3d02_3(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t18, double _t43) {
        dest.putDouble(destOffset + 56, _t43 < 0.0 ? -_t18 : _t18);
        dest.putDouble(destOffset + 64, java.lang.Math.sqrt(_t12));
        dest.putDouble(destOffset + 72, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** Piece 2 of {@code toTransform_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_fma_sc11e3d02_4(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17, double _t19, double _t20) {
        double _t21 = _self12 * _t16;
        double _t22 = _self20 * _t17;
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = toTransform_api_fma_sc11e3d02_1(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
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
        toTransform_api_fma_sc11e3d02_2(dest, destOffset, _t20, _t25, java.lang.Math.fma(_self12, _t16, _t24), java.lang.Math.fma(_self21, _t15, -_t21), Math.max(_t25, _t20), _t44, java.lang.Math.fma(_self01, _t15, _t45), java.lang.Math.fma(_self02, _t16, _t46), java.lang.Math.fma(_self02, _t16, -_t46), java.lang.Math.fma(-_self01, _t15, _t45), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t44)), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)), 0.5 / java.lang.Math.sqrt(_t61));
        return toTransform_api_fma_sc11e3d02_3(dest, destOffset, _t12, _t13, _t18, _t43);
    }

    /** {@code toTransform_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t12 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_t12 > 2.2250738585072014E-308 && _t12 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t13 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_t13 > 2.2250738585072014E-308 && _t13 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t14 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_t14 > 2.2250738585072014E-308 && _t14 < Double.POSITIVE_INFINITY)) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate(dest, destOffset, src, srcOffset);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t13);
        double _t18 = java.lang.Math.sqrt(_t14);
        double _t17 = 1.0 / _t18;
        return toTransform_api_mulAdd_s47b95861_4(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0 / java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** Part 1 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double toTransform_api_mulAdd_s47b95861_1(double _self01, double _self02, double _t15, double _t16, double _t19, double _t20, double _t21, double _t22, double _t24, double _t25, double _t27) {
        return (_t21 * _t22 - _t19 * _t20) * (_self01 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_self02 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
    }

    /** Part 2 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static void toTransform_api_mulAdd_s47b95861_2(java.nio.ByteBuffer dest, int destOffset, double _t20, double _t25, double _t28, double _t32, double _t33, double _t44, double _t50, double _t51, double _t52, double _t53, double _t58, double _t59, double _sp0, double _t61, double _t62, double _t63, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t62);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t63);
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _t58 > 0.0 ? _sp0 * _t32 : _t44 > _t33 ? 0.5 * java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51);
        dest.putDouble(destOffset + 32, _t58 > 0.0 ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5 * java.lang.Math.sqrt(_t61) : _sp2 * _t28);
        dest.putDouble(destOffset + 40, _t58 > 0.0 ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5 * java.lang.Math.sqrt(_t62));
        dest.putDouble(destOffset + 48, _t58 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53);
    }

    /** Part 3 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_mulAdd_s47b95861_3(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t18, double _t43) {
        dest.putDouble(destOffset + 56, _t43 < 0.0 ? -_t18 : _t18);
        dest.putDouble(destOffset + 64, java.lang.Math.sqrt(_t12));
        dest.putDouble(destOffset + 72, java.lang.Math.sqrt(_t13));
        return dest;
    }

    /** Piece 2 of {@code toTransform_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer toTransform_api_mulAdd_s47b95861_4(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t0, double _t1, double _t12, double _t13, double _t15, double _t16, double _t18, double _t17, double _t19, double _t20, double _t21, double _t22) {
        double _t24 = _self21 * _t15;
        double _t25 = _self11 * _t15;
        double _t27 = _self00 * _t17;
        double _t43 = toTransform_api_mulAdd_s47b95861_1(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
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
        toTransform_api_mulAdd_s47b95861_2(dest, destOffset, _t20, _t25, _self12 * _t16 + _t24, _self21 * _t15 - _t21, Math.max(_t25, _t20), _t44, _self01 * _t15 + _t45, _self02 * _t16 + _t46, _self02 * _t16 - _t46, _t45 - _self01 * _t15, _self11 * _t15 + (_self22 * _t16 + _t44), _t59, 0.5 / java.lang.Math.sqrt(_t59), _t61, _self22 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47), 0.5 / java.lang.Math.sqrt(_t61));
        return toTransform_api_mulAdd_s47b95861_3(dest, destOffset, _t12, _t13, _t18, _t43);
    }

    public static java.nio.ByteBuffer toTransform_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.toTransform_degenerate_unsafe(dest, destOffset, src, srcOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    public static java.nio.ByteBuffer toTransform_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.toTransform_degenerate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer toTransform_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_api_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toTransform_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.putDouble(destOffset + 32, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.putDouble(destOffset + 40, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.putDouble(destOffset + 48, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.putDouble(destOffset + 56, _t184 < 0.0 ? -_t50 : _t50);
        dest.putDouble(destOffset + 64, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.putDouble(destOffset + 72, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    /** {@code toTransform_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer toTransform_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191);
        dest.putDouble(destOffset + 32, _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175);
        dest.putDouble(destOffset + 40, _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201));
        dest.putDouble(destOffset + 48, _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193);
        dest.putDouble(destOffset + 56, _t184 < 0.0 ? -_t50 : _t50);
        dest.putDouble(destOffset + 64, _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0);
        dest.putDouble(destOffset + 72, _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1);
        return dest;
    }

    public static java.nio.ByteBuffer decomposeRotation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.decomposeRotation_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer decomposeRotation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeRotation_api_fma(dest, destOffset, src, srcOffset);
        return decomposeRotation_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeRotation_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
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
        return decomposeRotation_api_fma_sf6399b1a_1(dest, destOffset, src, srcOffset, _self00 * _t9, _self10 * _t9, _self20 * _t9, _t38 * _t34, _t38 * _t33, _t38 * _t32);
    }

    /** Piece 2 of {@code decomposeRotation_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_fma_sf6399b1a_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44) {
        double _t51 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t43));
        double _t52 = java.lang.Math.fma(_t15, _t44, -(_t16 * _t42));
        double _t53 = java.lang.Math.fma(_t16, _t43, -(_t14 * _t44));
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (java.lang.Math.fma(src.getDouble(srcOffset + 64), _t51, java.lang.Math.fma(src.getDouble(srcOffset + 48), _t52, src.getDouble(srcOffset + 56) * _t53)) < 0.0) {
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
        return decomposeRotation_api_fma_sf6399b1a_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_fma_sf6399b1a_2(java.nio.ByteBuffer dest, int destOffset, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t66);
            dest.putDouble(destOffset + 8, _sp0 * _t72);
            dest.putDouble(destOffset + 16, _sp0 * _t62);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.putDouble(destOffset + 8, _sp3 * _t61);
                dest.putDouble(destOffset + 16, _sp3 * _t71);
                dest.putDouble(destOffset + 24, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.putDouble(destOffset, _sp1 * _t61);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.putDouble(destOffset + 16, _sp1 * _t69);
                    dest.putDouble(destOffset + 24, _sp1 * _t72);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t71);
                    dest.putDouble(destOffset + 8, _sp2 * _t69);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.putDouble(destOffset + 24, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    /** {@code decomposeRotation_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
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
        return decomposeRotation_api_mulAdd_s90d6c139_1(dest, destOffset, src, srcOffset, _t14, _t15, _self20 * _t9, _t42, _t43, _t38 * _t32, _t14 * _t42 - _t15 * _t43);
    }

    /** Piece 2 of {@code decomposeRotation_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_mulAdd_s90d6c139_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double _t14, double _t15, double _t16, double _t42, double _t43, double _t44, double _t51) {
        double _t52 = _t15 * _t44 - _t16 * _t42;
        double _t53 = _t16 * _t43 - _t14 * _t44;
        double _t57, _t58, _t59, _t63, _t64, _t65;
        if (src.getDouble(srcOffset + 64) * _t51 + (src.getDouble(srcOffset + 48) * _t52 + src.getDouble(srcOffset + 56) * _t53) < 0.0) {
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
        return decomposeRotation_api_mulAdd_s90d6c139_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5 / java.lang.Math.sqrt(_t77), 0.5 / java.lang.Math.sqrt(_t79), 0.5 / java.lang.Math.sqrt(_t80), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeRotation_api_mulAdd_s90d6c139_2(java.nio.ByteBuffer dest, int destOffset, double _t42, double _t57, double _t63, double _t61, double _t62, double _t66, double _t69, double _t71, double _t72, double _t73, double _t77, double _t78, double _t79, double _t80, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t73 > 0.0) {
            dest.putDouble(destOffset, _sp0 * _t66);
            dest.putDouble(destOffset + 8, _sp0 * _t72);
            dest.putDouble(destOffset + 16, _sp0 * _t62);
            dest.putDouble(destOffset + 24, 0.5 * java.lang.Math.sqrt(_t77));
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest.putDouble(destOffset, 0.5 * java.lang.Math.sqrt(_t78));
                dest.putDouble(destOffset + 8, _sp3 * _t61);
                dest.putDouble(destOffset + 16, _sp3 * _t71);
                dest.putDouble(destOffset + 24, _sp3 * _t66);
            } else {
                if (_t42 > _t63) {
                    dest.putDouble(destOffset, _sp1 * _t61);
                    dest.putDouble(destOffset + 8, 0.5 * java.lang.Math.sqrt(_t79));
                    dest.putDouble(destOffset + 16, _sp1 * _t69);
                    dest.putDouble(destOffset + 24, _sp1 * _t72);
                } else {
                    dest.putDouble(destOffset, _sp2 * _t71);
                    dest.putDouble(destOffset + 8, _sp2 * _t69);
                    dest.putDouble(destOffset + 16, 0.5 * java.lang.Math.sqrt(_t80));
                    dest.putDouble(destOffset + 24, _sp2 * _t62);
                }
            }
        }
        return dest;
    }

    public static java.nio.ByteBuffer decomposeScale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.decomposeScale_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer decomposeScale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeScale_api_fma(dest, destOffset, src, srcOffset);
        return decomposeScale_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeScale_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeScale_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        return decomposeScale_api_fma_scab348b2_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, java.lang.Math.fma(_t1, _t24, _self21), java.lang.Math.fma(_t2, _t24, _self01), java.lang.Math.fma(_t0, _t24, _self11), _t33, java.lang.Math.fma(_t33, _t20, _self22), java.lang.Math.fma(_t33, _t18, _self02));
    }

    /** Piece 2 of {@code decomposeScale_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeScale_api_fma_scab348b2_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t33, double _t37, double _t38) {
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
        double _t70 = java.lang.Math.fma(_t66, _t62, _t37);
        double _t71 = java.lang.Math.fma(_t66, _t61, _t38);
        double _t72 = java.lang.Math.fma(_t66, _t60, _t39);
        dest.putDouble(destOffset, java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t61)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t62, -(_t20 * _t60)), _self12 * java.lang.Math.fma(_t20, _t61, -(_t18 * _t62)))) < 0.0 ? -_t10 : _t10);
        dest.putDouble(destOffset + 8, _t53);
        dest.putDouble(destOffset + 16, java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, _t72 * _t72))));
        return dest;
    }

    /** {@code decomposeScale_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeScale_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        return decomposeScale_api_mulAdd_sf0e64bd1_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, _t1 * _t24 + _self21, _t2 * _t24 + _self01, _t0 * _t24 + _self11, _t33 * _t20 + _self22, _t33 * _t18 + _self02, _t33 * _t19 + _self12);
    }

    /** Piece 2 of {@code decomposeScale_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeScale_api_mulAdd_sf0e64bd1_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t10, double _t18, double _t19, double _t20, double _t22, double _t28, double _t29, double _t30, double _t37, double _t38, double _t39) {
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
        dest.putDouble(destOffset, _self22 * (_t18 * _t60 - _t19 * _t61) + (_self02 * (_t19 * _t62 - _t20 * _t60) + _self12 * (_t20 * _t61 - _t18 * _t62)) < 0.0 ? -_t10 : _t10);
        dest.putDouble(destOffset + 8, _t53);
        dest.putDouble(destOffset + 16, java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + _t72 * _t72)));
        return dest;
    }

    public static java.nio.ByteBuffer decomposeScale_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        return Double3x3Ops.decomposeScale(dest, destOffset, src, srcOffset);
    }

    public static java.nio.ByteBuffer decomposeSkew_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.decomposeSkew_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer decomposeSkew_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSkew_api_fma(dest, destOffset, src, srcOffset);
        return decomposeSkew_api_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code decomposeSkew_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeSkew_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        return decomposeSkew_api_fma_sdc543dea_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, java.lang.Math.fma(_t0, _t24, _self21), java.lang.Math.fma(_t1, _t24, _self01), java.lang.Math.fma(_t2, _t24, _self11), _t32, java.lang.Math.fma(-_t32, _t17, _self22), java.lang.Math.fma(-_t32, _t18, _self02), java.lang.Math.fma(-_t32, _t19, _self12));
    }

    /** Piece 2 of {@code decomposeSkew_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeSkew_api_fma_sdc543dea_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30, double _t32, double _t36, double _t37, double _t38) {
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
        return decomposeSkew_api_fma_sdc543dea_2(dest, destOffset, _self02, _self12, _self22, _t17, _t18, _t19, _t21, _t32, _t54, _t58, _t59, _t60, _t73, 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t79, _t79, _t80 * _t80))));
    }

    /** Piece 3 of {@code decomposeSkew_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeSkew_api_fma_sdc543dea_2(java.nio.ByteBuffer dest, int destOffset, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t21, double _t32, double _t54, double _t58, double _t59, double _t60, double _t73, double _t85) {
        if (java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t59)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t58, -(_t17 * _t60)), _self12 * java.lang.Math.fma(_t17, _t59, -(_t18 * _t58)))) < 0.0) {
            dest.putDouble(destOffset + 8, _t85 * -_t32);
            dest.putDouble(destOffset + 16, _t54 * -_t21);
        } else {
            dest.putDouble(destOffset + 8, _t85 * _t32);
            dest.putDouble(destOffset + 16, _t54 * _t21);
        }
        dest.putDouble(destOffset, _t73 * _t85);
        return dest;
    }

    /** {@code decomposeSkew_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer decomposeSkew_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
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
        return decomposeSkew_api_mulAdd_sc0f25c09_1(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, _t0 * _t24 + _self21, _t1 * _t24 + _self01, _t2 * _t24 + _self11, _t32, _self22 - _t32 * _t17, _self02 - _t32 * _t18, _self12 - _t32 * _t19);
    }

    /** Piece 2 of {@code decomposeSkew_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer decomposeSkew_api_mulAdd_sc0f25c09_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self02, double _self12, double _self22, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t21, double _t22, double _t28, double _t29, double _t30, double _t32, double _t36, double _t37, double _t38) {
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
        double _t85 = 1.0 / java.lang.Math.sqrt(_t78 * _t78 + (_t79 * _t79 + _t80 * _t80));
        if (_self22 * (_t18 * _t60 - _t19 * _t59) + (_self02 * (_t19 * _t58 - _t17 * _t60) + _self12 * (_t17 * _t59 - _t18 * _t58)) < 0.0) {
            dest.putDouble(destOffset + 8, _t85 * -_t32);
            dest.putDouble(destOffset + 16, _t54 * -_t21);
        } else {
            dest.putDouble(destOffset + 8, _t85 * _t32);
            dest.putDouble(destOffset + 16, _t54 * _t21);
        }
        dest.putDouble(destOffset, _t73 * _t85);
        return dest;
    }

    public static java.nio.ByteBuffer makeIdentity_unsafe(java.nio.ByteBuffer dest, int destOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeIdentity_unsafe(_destBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeIdentity_api(java.nio.ByteBuffer dest, int destOffset) {
        dest.putDouble(destOffset, 1.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, 1.0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.getDouble(srcOffset + _i * 8);
                double _eother = other.getDouble(otherOffset + _i * 8);
                dest.putDouble(destOffset + _i * 8, java.lang.Math.fma(t, _eother - _eself, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.getDouble(srcOffset + _i * 8);
                double _eother = other.getDouble(otherOffset + _i * 8);
                dest.putDouble(destOffset + _i * 8, t * (_eother - _eself) + _eself);
            }
            return dest;
        }
    }

    public static java.nio.ByteBuffer mul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset;
        Double3x3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.ByteBuffer mul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.getDouble(rightOffset + _lo * 8);
            double _eright1 = right.getDouble(rightOffset + (_lo + 1) * 8);
            double _eright2 = right.getDouble(rightOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            dest.putDouble(destOffset + (_lo + 2) * 8, java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21)));
        }
        return dest;
    }

    /** {@code mul_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mul_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eright0 = right.getDouble(rightOffset + _lo * 8);
            double _eright1 = right.getDouble(rightOffset + (_lo + 1) * 8);
            double _eright2 = right.getDouble(rightOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            dest.putDouble(destOffset + (_lo + 1) * 8, _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            dest.putDouble(destOffset + (_lo + 2) * 8, _eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21));
        }
        return dest;
    }

    public static java.nio.ByteBuffer mulMat2x2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset;
        Double3x3OpsKernelsAddress.mulMat2x2_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.ByteBuffer mulMat2x2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _right00 = right.getDouble(rightOffset);
        double _right10 = right.getDouble(rightOffset + 8);
        double _right01 = right.getDouble(rightOffset + 16);
        double _right11 = right.getDouble(rightOffset + 24);
        dest.putDouble(destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code mulMat2x2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mulMat2x2_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _right00 = right.getDouble(rightOffset);
        double _right10 = right.getDouble(rightOffset + 8);
        double _right01 = right.getDouble(rightOffset + 16);
        double _right11 = right.getDouble(rightOffset + 24);
        dest.putDouble(destOffset, _right00 * _self00 + _right10 * _self01);
        dest.putDouble(destOffset + 8, _right00 * _self10 + _right10 * _self11);
        dest.putDouble(destOffset + 16, _right00 * _self20 + _right10 * _self21);
        dest.putDouble(destOffset + 24, _right01 * _self00 + _right11 * _self01);
        dest.putDouble(destOffset + 32, _right01 * _self10 + _right11 * _self11);
        dest.putDouble(destOffset + 40, _right01 * _self20 + _right11 * _self21);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer mulMat2x3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _rightBase = UnsafeOpsHolder.U.getLong(right, UnsafeCopy.BB_ADDRESS_OFFSET) + rightOffset;
        Double3x3OpsKernelsAddress.mulMat2x3_unsafe(_destBase, _srcBase, _rightBase);
        return dest;
    }

    public static java.nio.ByteBuffer mulMat2x3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_api_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@code mulMat2x3_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mulMat2x3_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _right00 = right.getDouble(rightOffset);
        double _right10 = right.getDouble(rightOffset + 8);
        double _right01 = right.getDouble(rightOffset + 16);
        double _right11 = right.getDouble(rightOffset + 24);
        double _right02 = right.getDouble(rightOffset + 32);
        double _right12 = right.getDouble(rightOffset + 40);
        dest.putDouble(destOffset, java.lang.Math.fma(_right00, _self00, _right10 * _self01));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_right00, _self10, _right10 * _self11));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_right00, _self20, _right10 * _self21));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_right01, _self00, _right11 * _self01));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_right01, _self10, _right11 * _self11));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_right01, _self20, _right11 * _self21));
        return mulMat2x3_api_fma_se9bb1c32_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer mulMat2x3_api_fma_se9bb1c32_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right02, double _right12) {
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_right02, _self20, java.lang.Math.fma(_right12, _self21, _self22)));
        return dest;
    }

    /** {@code mulMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mulMat2x3_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _right00 = right.getDouble(rightOffset);
        double _right10 = right.getDouble(rightOffset + 8);
        double _right01 = right.getDouble(rightOffset + 16);
        double _right11 = right.getDouble(rightOffset + 24);
        double _right02 = right.getDouble(rightOffset + 32);
        double _right12 = right.getDouble(rightOffset + 40);
        dest.putDouble(destOffset, _right00 * _self00 + _right10 * _self01);
        dest.putDouble(destOffset + 8, _right00 * _self10 + _right10 * _self11);
        dest.putDouble(destOffset + 16, _right00 * _self20 + _right10 * _self21);
        dest.putDouble(destOffset + 24, _right01 * _self00 + _right11 * _self01);
        dest.putDouble(destOffset + 32, _right01 * _self10 + _right11 * _self11);
        dest.putDouble(destOffset + 40, _right01 * _self20 + _right11 * _self21);
        return mulMat2x3_api_mulAdd_sa5480ad5_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _right02, _right12);
    }

    /** Piece 2 of {@code mulMat2x3_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer mulMat2x3_api_mulAdd_sa5480ad5_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _right02, double _right12) {
        dest.putDouble(destOffset + 48, _right02 * _self00 + (_right12 * _self01 + _self02));
        dest.putDouble(destOffset + 56, _right02 * _self10 + (_right12 * _self11 + _self12));
        dest.putDouble(destOffset + 64, _right02 * _self20 + (_right12 * _self21 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer preMul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.putDouble(destOffset + (_lo + 2) * 8, java.lang.Math.fma(_other22, _eself2, java.lang.Math.fma(_other20, _eself0, _other21 * _eself1)));
        }
        return dest;
    }

    /** {@code preMul_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMul_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other20 = other.getDouble(otherOffset + 16);
        double _other01 = other.getDouble(otherOffset + 24);
        double _other11 = other.getDouble(otherOffset + 32);
        double _other21 = other.getDouble(otherOffset + 40);
        double _other02 = other.getDouble(otherOffset + 48);
        double _other12 = other.getDouble(otherOffset + 56);
        double _other22 = other.getDouble(otherOffset + 64);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.putDouble(destOffset + (_lo + 1) * 8, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.putDouble(destOffset + (_lo + 2) * 8, _other22 * _eself2 + (_other20 * _eself0 + _other21 * _eself1));
        }
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.preMulMat2x2_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other01 = other.getDouble(otherOffset + 16);
        double _other11 = other.getDouble(otherOffset + 24);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulMat2x2_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other01 = other.getDouble(otherOffset + 16);
        double _other11 = other.getDouble(otherOffset + 24);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _other00 * _eself0 + _other01 * _eself1);
            dest.putDouble(destOffset + (_lo + 1) * 8, _other10 * _eself0 + _other11 * _eself1);
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.preMulMat2x3_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other01 = other.getDouble(otherOffset + 16);
        double _other11 = other.getDouble(otherOffset + 24);
        double _other02 = other.getDouble(otherOffset + 32);
        double _other12 = other.getDouble(otherOffset + 40);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1)));
            dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1)));
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    /** {@code preMulMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulMat2x3_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _other00 = other.getDouble(otherOffset);
        double _other10 = other.getDouble(otherOffset + 8);
        double _other01 = other.getDouble(otherOffset + 16);
        double _other11 = other.getDouble(otherOffset + 24);
        double _other02 = other.getDouble(otherOffset + 32);
        double _other12 = other.getDouble(otherOffset + 40);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1));
            dest.putDouble(destOffset + (_lo + 1) * 8, _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1));
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double weight) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3x3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _otherBase, weight);
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.getDouble(srcOffset + _i * 8);
                double _eother = other.getDouble(otherOffset + _i * 8);
                dest.putDouble(destOffset + _i * 8, java.lang.Math.fma(weight, _eother, _eself));
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                double _eself = src.getDouble(srcOffset + _i * 8);
                double _eother = other.getDouble(otherOffset + _i * 8);
                dest.putDouble(destOffset + _i * 8, weight * _eother + _eself);
            }
            return dest;
        }
    }

    public static java.nio.ByteBuffer makeOuterProduct_unsafe(java.nio.ByteBuffer dest, int destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, colX, colY, colZ, rowX, rowY, rowZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeOuterProduct_api(java.nio.ByteBuffer dest, int destOffset, double colX, double colY, double colZ, double rowX, double rowY, double rowZ) {
        dest.putDouble(destOffset, colX * rowX);
        dest.putDouble(destOffset + 8, colY * rowX);
        dest.putDouble(destOffset + 16, colZ * rowX);
        dest.putDouble(destOffset + 24, colX * rowY);
        dest.putDouble(destOffset + 32, colY * rowY);
        dest.putDouble(destOffset + 40, colZ * rowY);
        dest.putDouble(destOffset + 48, colX * rowZ);
        dest.putDouble(destOffset + 56, colY * rowZ);
        dest.putDouble(destOffset + 64, colZ * rowZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeOuterProduct_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer col, int colOffset, java.nio.ByteBuffer row, int rowOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _colBase = UnsafeOpsHolder.U.getLong(col, UnsafeCopy.BB_ADDRESS_OFFSET) + colOffset;
        long _rowBase = UnsafeOpsHolder.U.getLong(row, UnsafeCopy.BB_ADDRESS_OFFSET) + rowOffset;
        Double3x3OpsKernelsAddress.makeOuterProduct_unsafe(_destBase, _colBase, _rowBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeOuterProduct_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer col, int colOffset, java.nio.ByteBuffer row, int rowOffset) {
        double _colx = col.getDouble(colOffset);
        double _coly = col.getDouble(colOffset + 8);
        double _colz = col.getDouble(colOffset + 16);
        double _rowx = row.getDouble(rowOffset);
        double _rowy = row.getDouble(rowOffset + 8);
        double _rowz = row.getDouble(rowOffset + 16);
        dest.putDouble(destOffset, _colx * _rowx);
        dest.putDouble(destOffset + 8, _coly * _rowx);
        dest.putDouble(destOffset + 16, _colz * _rowx);
        dest.putDouble(destOffset + 24, _colx * _rowy);
        dest.putDouble(destOffset + 32, _coly * _rowy);
        dest.putDouble(destOffset + 40, _colz * _rowy);
        dest.putDouble(destOffset + 48, _colx * _rowz);
        dest.putDouble(destOffset + 56, _coly * _rowz);
        dest.putDouble(destOffset + 64, _colz * _rowz);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.ByteBuffer lookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_api_fma_sb3012894_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb3012894_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_api_mulAdd_s5ebb6655_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd_s5ebb6655_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.putDouble(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.putDouble(destOffset + 8, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.putDouble(destOffset + 16, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.putDouble(destOffset + 24, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.putDouble(destOffset + 32, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.putDouble(destOffset + 40, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.ByteBuffer lookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_sf558d4e2_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_sf558d4e2_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_sf558d4e2_1(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma_sf558d4e2_2(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_s36ebbd63_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_s36ebbd63_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_s36ebbd63_1(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.putDouble(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.putDouble(destOffset + 8, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.putDouble(destOffset + 16, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd_s36ebbd63_2(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.putDouble(destOffset + 24, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.putDouble(destOffset + 32, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.putDouble(destOffset + 40, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.putDouble(destOffset + 48, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.putDouble(destOffset + 56, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.putDouble(destOffset + 64, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.ByteBuffer lookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_api_fma_sb591f666_1(dest, destOffset, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upz, _upx, _dirz, _dirx) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb591f666_1(java.nio.ByteBuffer dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        return lookAlong_lh_api_fma_sb591f666_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb591f666_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_api_mulAdd_sc04bd8c5_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_api_mulAdd_sc04bd8c5_1(_upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_api_mulAdd_sc04bd8c5_1(double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd_sc04bd8c5_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.putDouble(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.putDouble(destOffset + 8, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.putDouble(destOffset + 16, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.putDouble(destOffset + 24, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.putDouble(destOffset + 32, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.putDouble(destOffset + 40, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.ByteBuffer lookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_se523af34_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_se523af34_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_se523af34_1(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma_se523af34_2(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_s9643727b_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_s9643727b_1(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_s9643727b_1(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.putDouble(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.putDouble(destOffset + 8, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.putDouble(destOffset + 16, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd_s9643727b_2(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.putDouble(destOffset + 24, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.putDouble(destOffset + 32, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.putDouble(destOffset + 40, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.putDouble(destOffset + 48, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.putDouble(destOffset + 56, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.putDouble(destOffset + 64, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.ByteBuffer lookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_api_fma_sb08e4d77_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb08e4d77_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_api_mulAdd_s9160dca6_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd_s9160dca6_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.putDouble(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.putDouble(destOffset + 8, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.putDouble(destOffset + 16, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.putDouble(destOffset + 24, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.putDouble(destOffset + 32, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.putDouble(destOffset + 40, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.ByteBuffer lookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_s66fbaba9_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_s66fbaba9_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_s66fbaba9_1(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(dirZ * _t14, _t23 * _t28, -(dirY * _t14 * (_t22 * _t28)));
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma_s66fbaba9_2(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_sa5ecffb0_2(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_sa5ecffb0_1(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_sa5ecffb0_1(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = dirX * _t14;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = dirZ * _t14 * (_t23 * _t28) - dirY * _t14 * (_t22 * _t28);
        dest.putDouble(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.putDouble(destOffset + 8, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.putDouble(destOffset + 16, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd_sa5ecffb0_2(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = dirX * _t14;
        double _t16 = dirZ * _t14;
        double _t17 = dirY * _t14;
        double _t29 = detCold(dirY, dirZ, upY, upZ) * _t14 * _t28;
        double _t30 = detCold(dirZ, dirX, upZ, upX) * _t14 * _t28;
        double _t31 = detCold(dirX, dirY, upX, upY) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.putDouble(destOffset + 24, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.putDouble(destOffset + 32, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.putDouble(destOffset + 40, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.putDouble(destOffset + 48, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.putDouble(destOffset + 56, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.putDouble(destOffset + 64, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_lh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.ByteBuffer lookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_lh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return lookAlong_lh_api_fma_sb01e715d_1(dest, destOffset, epsilon, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upz, _upx, _dirz, _dirx) * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb01e715d_1(java.nio.ByteBuffer dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36)));
        return lookAlong_lh_api_fma_sb01e715d_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t13, _t14, _t27, _t28, _t36, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
    }

    /** Piece 3 of {@code lookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_fma_sb01e715d_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t13, double _t14, double _t27, double _t28, double _t36, double _t37) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37)));
        return dest;
    }

    /** {@code lookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return lookAlong_lh_api_mulAdd_sb74a88b6_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, lookAlong_lh_api_mulAdd_sb74a88b6_1(epsilon, _upx, _upy, _upz, _t18, _t19, _t20));
    }

    /** Part 1 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_lh_api_mulAdd_sb74a88b6_1(double epsilon, double _upx, double _upy, double _upz, double _t18, double _t19, double _t20) {
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        return _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
    }

    /** Part 2 of {@code lookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_lh_api_mulAdd_sb74a88b6_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t25) {
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest.putDouble(destOffset, _self02 * _t12 + (_self00 * _t26 + _self01 * _t35));
        dest.putDouble(destOffset + 8, _self12 * _t12 + (_self10 * _t26 + _self11 * _t35));
        dest.putDouble(destOffset + 16, _self22 * _t12 + (_self20 * _t26 + _self21 * _t35));
        dest.putDouble(destOffset + 24, _self02 * _t13 + (_self00 * _t28 + _self01 * _t36));
        dest.putDouble(destOffset + 32, _self12 * _t13 + (_self10 * _t28 + _self11 * _t36));
        dest.putDouble(destOffset + 40, _self22 * _t13 + (_self20 * _t28 + _self21 * _t36));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t27 + _self01 * _t37));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t27 + _self11 * _t37));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t27 + _self21 * _t37));
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.lookAlong_rh_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.ByteBuffer lookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.lookAlong_rh_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer lookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_fma_sf7d6f517_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_fma_sf7d6f517_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_fma_sf7d6f517_1(java.nio.ByteBuffer dest, int destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = java.lang.Math.fma(_dirz * _t14, _t23 * _t28, -(_diry * _t14 * (_t22 * _t28)));
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38)));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_fma_sf7d6f517_2(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40)));
        return dest;
    }

    /** {@code lookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _t0 = -src.getDouble(srcOffset + 48);
        double _t1 = -src.getDouble(srcOffset + 56);
        double _t2 = -src.getDouble(srcOffset + 64);
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        return lookAlong_rh_api_mulAdd_s583a3f18_2(dest, destOffset, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14, lookAlong_rh_api_mulAdd_s583a3f18_1(dest, destOffset, epsilon, _dirx, _diry, _dirz, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _t0, _t1, _t2, _t14));
    }

    /** Part 1 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_api_mulAdd_s583a3f18_1(java.nio.ByteBuffer dest, int destOffset, double epsilon, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14) {
        double _t15 = _dirx * _t14;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t38 = _dirz * _t14 * (_t23 * _t28) - _diry * _t14 * (_t22 * _t28);
        dest.putDouble(destOffset, _t0 * _t15 + (_self00 * _t29 + _self01 * _t38));
        dest.putDouble(destOffset + 8, _t1 * _t15 + (_self10 * _t29 + _self11 * _t38));
        dest.putDouble(destOffset + 16, _t2 * _t15 + (_self20 * _t29 + _self21 * _t38));
        return _t28;
    }

    /** Part 2 of {@code lookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer lookAlong_rh_api_mulAdd_s583a3f18_2(java.nio.ByteBuffer dest, int destOffset, double _dirx, double _diry, double _dirz, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _t0, double _t1, double _t2, double _t14, double _t28) {
        double _t15 = _dirx * _t14;
        double _t16 = _dirz * _t14;
        double _t17 = _diry * _t14;
        double _t29 = detCold(_diry, _dirz, _upy, _upz) * _t14 * _t28;
        double _t30 = detCold(_dirz, _dirx, _upz, _upx) * _t14 * _t28;
        double _t31 = detCold(_dirx, _diry, _upx, _upy) * _t14 * _t28;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest.putDouble(destOffset + 24, _t0 * _t17 + (_self00 * _t30 + _self01 * _t39));
        dest.putDouble(destOffset + 32, _t1 * _t17 + (_self10 * _t30 + _self11 * _t39));
        dest.putDouble(destOffset + 40, _t2 * _t17 + (_self20 * _t30 + _self21 * _t39));
        dest.putDouble(destOffset + 48, _t0 * _t16 + (_self00 * _t31 + _self01 * _t40));
        dest.putDouble(destOffset + 56, _t1 * _t16 + (_self10 * _t31 + _self11 * _t40));
        dest.putDouble(destOffset + 64, _t2 * _t16 + (_self20 * _t31 + _self21 * _t40));
        return dest;
    }

    public static java.nio.ByteBuffer makeFromDualQuat_unsafe(java.nio.ByteBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeFromDualQuat_unsafe(_destBase, dqRX, dqRY, dqRZ, dqRW);
        return dest;
    }

    public static java.nio.ByteBuffer makeFromDualQuat_api(java.nio.ByteBuffer dest, int destOffset, double dqRX, double dqRY, double dqRZ, double dqRW) {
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
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(dqRY, _t5, _t6));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(dqRZ, _t5, -_t7));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(dqRY, _t5, -_t6));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t2, _t5, _t9));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(dqRZ, _t3, _t8));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(dqRZ, _t5, _t7));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(dqRZ, _t3, -_t8));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    public static java.nio.ByteBuffer makeOrtho_unsafe(java.nio.ByteBuffer dest, int destOffset, double left, double right, double bottom, double top) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeOrtho_unsafe(_destBase, left, right, bottom, top);
        return dest;
    }

    public static java.nio.ByteBuffer makeOrtho_api(java.nio.ByteBuffer dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest.putDouble(destOffset, _t0_inv + _t0_inv);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, _t1_inv + _t1_inv);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, -(left + right) * _t0_inv);
        dest.putDouble(destOffset + 56, -(bottom + top) * _t1_inv);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotation_unsafe(java.nio.ByteBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotation_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotation_api(java.nio.ByteBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _t0);
        dest.putDouble(destOffset + 8, _t1);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, -_t1);
        dest.putDouble(destOffset + 32, _t0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationAxis_api(java.nio.ByteBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_api_mulAdd(dest, destOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t13 = java.lang.Math.fma(-axisY, _t0, axisY);
        dest.putDouble(destOffset, java.lang.Math.fma(axisX, _t12, _t0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(axisY, _t12, _t7));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(axisZ, _t12, -_t8));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(axisY, _t12, -_t7));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(axisY, _t13, _t0));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(axisZ, _t13, _t9));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(axisZ, _t12, _t8));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(axisZ, _t13, -_t9));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = axisZ * _t1;
        double _t8 = axisY * _t1;
        double _t9 = axisX * _t1;
        double _t12 = axisX * (1 - _t0);
        double _t13 = axisY * (1 - _t0);
        dest.putDouble(destOffset, axisX * _t12 + _t0);
        dest.putDouble(destOffset + 8, axisY * _t12 + _t7);
        dest.putDouble(destOffset + 16, axisZ * _t12 - _t8);
        dest.putDouble(destOffset + 24, axisY * _t12 - _t7);
        dest.putDouble(destOffset + 32, axisY * _t13 + _t0);
        dest.putDouble(destOffset + 40, axisZ * _t13 + _t9);
        dest.putDouble(destOffset + 48, axisZ * _t12 + _t8);
        dest.putDouble(destOffset + 56, axisZ * _t13 - _t9);
        dest.putDouble(destOffset + 64, axisZ * (axisZ * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset;
        Double3x3OpsKernelsAddress.makeRotationAxis_unsafe(_destBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_api_mulAdd(dest, destOffset, axis, axisOffset, angle);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t13 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        dest.putDouble(destOffset, java.lang.Math.fma(_axisx, _t12, _t0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_axisy, _t12, _t7));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_axisz, _t12, -_t8));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_axisy, _t12, -_t7));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_axisy, _t13, _t0));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_axisz, _t13, _t9));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_axisz, _t12, _t8));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_axisz, _t13, -_t9));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        return dest;
    }

    /** {@code makeRotationAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t7 = _axisz * _t1;
        double _t8 = _axisy * _t1;
        double _t9 = _axisx * _t1;
        double _t12 = _axisx * (1 - _t0);
        double _t13 = _axisy * (1 - _t0);
        dest.putDouble(destOffset, _axisx * _t12 + _t0);
        dest.putDouble(destOffset + 8, _axisy * _t12 + _t7);
        dest.putDouble(destOffset + 16, _axisz * _t12 - _t8);
        dest.putDouble(destOffset + 24, _axisy * _t12 - _t7);
        dest.putDouble(destOffset + 32, _axisy * _t13 + _t0);
        dest.putDouble(destOffset + 40, _axisz * _t13 + _t9);
        dest.putDouble(destOffset + 48, _axisz * _t12 + _t8);
        dest.putDouble(destOffset + 56, _axisz * _t13 - _t9);
        dest.putDouble(destOffset + 64, _axisz * (_axisz * (1 - _t0)) + _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.putDouble(destOffset + 40, _t12);
        return makeRotationLookAlong_lh_api_fma_s3f97fbc8_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma_s3f97fbc8_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t28 - _t13 * _t27);
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t28);
        return makeRotationLookAlong_lh_api_mulAdd_se21d4cf9_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd_se21d4cf9_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t14 * _t27 - _t12 * _t26);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.putDouble(destOffset + 40, -_t13);
        return makeRotationLookAlong_rh_api_fma_s48e198b6_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma_s48e198b6_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 40, -_t13);
        return makeRotationLookAlong_rh_api_mulAdd_s75d14d6f_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd_s75d14d6f_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        return makeRotationLookAlong_lh_api_fma_sef1062f2_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma_sef1062f2_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _diry * _t11;
        double _t13 = _dirz * _t11;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t28 - _t13 * _t27);
        return makeRotationLookAlong_lh_api_mulAdd_s434491b1_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd_s434491b1_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t28);
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t14 * _t27 - _t12 * _t26);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        return makeRotationLookAlong_rh_api_fma_s4a7ddb90_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma_s4a7ddb90_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.putDouble(destOffset + 40, -_t13);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t12 = _dirz * _t11;
        double _t13 = _diry * _t11;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t27 - _t13 * _t28);
        return makeRotationLookAlong_rh_api_mulAdd_s24d9588f_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd_s24d9588f_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 40, -_t13);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.putDouble(destOffset + 40, _t12);
        return makeRotationLookAlong_lh_api_fma_s3960771b_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma_s3960771b_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t28 - _t13 * _t27);
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t28);
        return makeRotationLookAlong_lh_api_mulAdd_s769baa6a_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd_s769baa6a_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t14 * _t27 - _t12 * _t26);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.putDouble(destOffset + 40, -_t13);
        return makeRotationLookAlong_rh_api_fma_s30114dcd_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma_s30114dcd_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 40, -_t13);
        return makeRotationLookAlong_rh_api_mulAdd_saf09d8c_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd_saf09d8c_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_lh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_lh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_lh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_lh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27)));
        return makeRotationLookAlong_lh_api_fma_sbf22fc99_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_fma_sbf22fc99_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, _t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28)));
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)));
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationLookAlong_lh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t28 - _t13 * _t27);
        dest.putDouble(destOffset + 16, _t14);
        return makeRotationLookAlong_lh_api_mulAdd_s57c6b232_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_lh_api_mulAdd_s57c6b232_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t28);
        dest.putDouble(destOffset + 40, _t12);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t14 * _t27 - _t12 * _t26);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Double3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationLookAlong_rh_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationLookAlong_rh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationLookAlong_rh_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationLookAlong_rh_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t12, _t27, -_t13 * _t28));
        return makeRotationLookAlong_rh_api_fma_s100a78b3_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_fma_s100a78b3_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t14, _t28, -_t12 * _t26));
        dest.putDouble(destOffset + 40, -_t13);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t13, _t26, -_t14 * _t27));
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    /** {@code makeRotationLookAlong_rh_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t12 * _t27 - _t13 * _t28);
        return makeRotationLookAlong_rh_api_mulAdd_sfb3028ac_1(dest, destOffset, _t12, _t13, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationLookAlong_rh_api_mulAdd_sfb3028ac_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 16, -_t14);
        dest.putDouble(destOffset + 24, _t27);
        dest.putDouble(destOffset + 32, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 40, -_t13);
        dest.putDouble(destOffset + 48, _t28);
        dest.putDouble(destOffset + 56, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 64, -_t12);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationQuat_unsafe(java.nio.ByteBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, qX, qY, qZ, qW);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationQuat_api(java.nio.ByteBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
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
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(qY, _t5, _t6));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(qZ, _t5, -_t7));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(qY, _t5, -_t6));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t2, _t5, _t9));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(qZ, _t3, _t8));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(qZ, _t5, _t7));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(qZ, _t3, -_t8));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationQuat_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qY + qY;
        double _t4 = qZ + qZ;
        double _t5 = qX + qX;
        double _t6 = qW * _t4;
        double _t7 = qW * _t3;
        double _t8 = qW * _t5;
        double _t9 = 1.0 - qZ * _t4;
        dest.putDouble(destOffset, _t0 * _t3 + _t9);
        dest.putDouble(destOffset + 8, qY * _t5 + _t6);
        dest.putDouble(destOffset + 16, qZ * _t5 - _t7);
        dest.putDouble(destOffset + 24, qY * _t5 - _t6);
        dest.putDouble(destOffset + 32, _t2 * _t5 + _t9);
        dest.putDouble(destOffset + 40, qZ * _t3 + _t8);
        dest.putDouble(destOffset + 48, qZ * _t5 + _t7);
        dest.putDouble(destOffset + 56, qZ * _t3 - _t8);
        dest.putDouble(destOffset + 64, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationQuat_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer q, int qOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _qBase = UnsafeOpsHolder.U.getLong(q, UnsafeCopy.BB_ADDRESS_OFFSET) + qOffset;
        Double3x3OpsKernelsAddress.makeRotationQuat_unsafe(_destBase, _qBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationQuat_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_api_mulAdd(dest, destOffset, q, qOffset);
        double _qx = q.getDouble(qOffset);
        double _qy = q.getDouble(qOffset + 8);
        double _qz = q.getDouble(qOffset + 16);
        double _qw = q.getDouble(qOffset + 24);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = java.lang.Math.fma(-_qz, _t4, 1.0);
        dest.putDouble(destOffset, java.lang.Math.fma(_t0, _t3, _t9));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_qy, _t5, _t6));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_qz, _t5, -_t7));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_qy, _t5, -_t6));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t2, _t5, _t9));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_qz, _t3, _t8));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_qz, _t5, _t7));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_qz, _t3, -_t8));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)));
        return dest;
    }

    /** {@code makeRotationQuat_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationQuat_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer q, int qOffset) {
        double _qx = q.getDouble(qOffset);
        double _qy = q.getDouble(qOffset + 8);
        double _qz = q.getDouble(qOffset + 16);
        double _qw = q.getDouble(qOffset + 24);
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qy + _qy;
        double _t4 = _qz + _qz;
        double _t5 = _qx + _qx;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t3;
        double _t8 = _qw * _t5;
        double _t9 = 1.0 - _qz * _t4;
        dest.putDouble(destOffset, _t0 * _t3 + _t9);
        dest.putDouble(destOffset + 8, _qy * _t5 + _t6);
        dest.putDouble(destOffset + 16, _qz * _t5 - _t7);
        dest.putDouble(destOffset + 24, _qy * _t5 - _t6);
        dest.putDouble(destOffset + 32, _t2 * _t5 + _t9);
        dest.putDouble(destOffset + 40, _qz * _t3 + _t8);
        dest.putDouble(destOffset + 48, _qz * _t5 + _t7);
        dest.putDouble(destOffset + 56, _qz * _t3 - _t8);
        dest.putDouble(destOffset + 64, _t2 * _t5 + (_t0 * _t3 + 1.0));
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_api_fma_s7d31ceef_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma_s7d31ceef_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        dest.putDouble(destOffset + 24, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_api_mulAdd_s2f4ec874_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd_s2f4ec874_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.putDouble(destOffset + 40, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dir, dirOffset, up, upOffset);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        return makeRotationTowards_api_fma_s21abc90f_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma_s21abc90f_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        return makeRotationTowards_api_mulAdd_s3d769cc6_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd_s3d769cc6_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 24, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 40, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_api(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        return makeRotationTowards_api_fma_sf4b47f0c_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma_sf4b47f0c_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        dest.putDouble(destOffset + 24, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t27);
        return makeRotationTowards_api_mulAdd_s53220cd7_1(dest, destOffset, _t12, _t13, _t14, _t26, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd_s53220cd7_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t28) {
        dest.putDouble(destOffset + 40, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.makeRotationTowards_unsafe(_destBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_api_fma(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return makeRotationTowards_api_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code makeRotationTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        return makeRotationTowards_api_fma_s73fb92c_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_fma_s73fb92c_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t12, _t27, -(_t13 * _t28)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t13, _t26, -(_t14 * _t27)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t14, _t28, -(_t12 * _t26)));
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    /** {@code makeRotationTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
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
        dest.putDouble(destOffset, _t26);
        dest.putDouble(destOffset + 8, _t28);
        dest.putDouble(destOffset + 16, _t27);
        return makeRotationTowards_api_mulAdd_sefeca3bd_1(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer makeRotationTowards_api_mulAdd_sefeca3bd_1(java.nio.ByteBuffer dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest.putDouble(destOffset + 24, _t12 * _t27 - _t13 * _t28);
        dest.putDouble(destOffset + 32, _t13 * _t26 - _t14 * _t27);
        dest.putDouble(destOffset + 40, _t14 * _t28 - _t12 * _t26);
        dest.putDouble(destOffset + 48, _t14);
        dest.putDouble(destOffset + 56, _t12);
        dest.putDouble(destOffset + 64, _t13);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationX_unsafe(java.nio.ByteBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationX_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationX_api(java.nio.ByteBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, 1.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, _t0);
        dest.putDouble(destOffset + 40, _t1);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, -_t1);
        dest.putDouble(destOffset + 64, _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationXYZ_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationXYZ_unsafe(_destBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationXYZ_api(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t6, _t3, _t7));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t9, -_t3, _t8));
        dest.putDouble(destOffset + 24, _t2 * -_t0);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t8, -_t3, _t9));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t7, _t3, _t6));
        dest.putDouble(destOffset + 48, _t3);
        dest.putDouble(destOffset + 56, _t4 * -_t0);
        dest.putDouble(destOffset + 64, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationXYZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleY, double angleZ) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t6 * _t3 + _t7);
        dest.putDouble(destOffset + 16, _t8 - _t9 * _t3);
        dest.putDouble(destOffset + 24, _t2 * -_t0);
        dest.putDouble(destOffset + 32, _t9 - _t8 * _t3);
        dest.putDouble(destOffset + 40, _t7 * _t3 + _t6);
        dest.putDouble(destOffset + 48, _t3);
        dest.putDouble(destOffset + 56, _t4 * -_t0);
        dest.putDouble(destOffset + 64, _t5 * _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationXZY_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationXZY_unsafe(_destBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationXZY_api(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t6, _t2, _t7));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.putDouble(destOffset + 24, -_t2);
        dest.putDouble(destOffset + 32, _t4 * _t1);
        dest.putDouble(destOffset + 40, _t5 * _t1);
        dest.putDouble(destOffset + 48, _t3 * _t1);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t7, _t2, _t6));
        return dest;
    }

    /** {@code makeRotationXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationXZY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleX, double angleZ, double angleY) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t6 * _t2 + _t7);
        dest.putDouble(destOffset + 16, _t9 * _t2 - _t8);
        dest.putDouble(destOffset + 24, -_t2);
        dest.putDouble(destOffset + 32, _t4 * _t1);
        dest.putDouble(destOffset + 40, _t5 * _t1);
        dest.putDouble(destOffset + 48, _t3 * _t1);
        dest.putDouble(destOffset + 56, _t8 * _t2 - _t9);
        dest.putDouble(destOffset + 64, _t7 * _t2 + _t6);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationY_unsafe(java.nio.ByteBuffer dest, int destOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationY_unsafe(_destBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationY_api(java.nio.ByteBuffer dest, int destOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _t0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, -_t1);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, 1.0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, _t1);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationYXZ_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationYXZ_unsafe(_destBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationYXZ_api(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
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
        dest.putDouble(destOffset, java.lang.Math.fma(_t6, _t2, _t7));
        dest.putDouble(destOffset + 8, _t1 * _t5);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t9, _t2, -_t8));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t8, _t2, -_t9));
        dest.putDouble(destOffset + 32, _t5 * _t4);
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t7, _t2, _t6));
        dest.putDouble(destOffset + 48, _t0 * _t5);
        dest.putDouble(destOffset + 56, -_t2);
        dest.putDouble(destOffset + 64, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationYXZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleX, double angleZ) {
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
        dest.putDouble(destOffset, _t6 * _t2 + _t7);
        dest.putDouble(destOffset + 8, _t1 * _t5);
        dest.putDouble(destOffset + 16, _t9 * _t2 - _t8);
        dest.putDouble(destOffset + 24, _t8 * _t2 - _t9);
        dest.putDouble(destOffset + 32, _t5 * _t4);
        dest.putDouble(destOffset + 40, _t7 * _t2 + _t6);
        dest.putDouble(destOffset + 48, _t0 * _t5);
        dest.putDouble(destOffset + 56, -_t2);
        dest.putDouble(destOffset + 64, _t5 * _t3);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationYZX_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationYZX_unsafe(_destBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationYZX_api(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t3);
        dest.putDouble(destOffset + 16, _t5 * -_t1);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t6, -_t3, _t7));
        dest.putDouble(destOffset + 32, _t2 * _t1);
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_t9, _t3, _t8));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t8, _t3, _t9));
        dest.putDouble(destOffset + 56, _t4 * -_t1);
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_t7, -_t3, _t6));
        return dest;
    }

    /** {@code makeRotationYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationYZX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleY, double angleZ, double angleX) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t3);
        dest.putDouble(destOffset + 16, _t5 * -_t1);
        dest.putDouble(destOffset + 24, _t7 - _t6 * _t3);
        dest.putDouble(destOffset + 32, _t2 * _t1);
        dest.putDouble(destOffset + 40, _t9 * _t3 + _t8);
        dest.putDouble(destOffset + 48, _t8 * _t3 + _t9);
        dest.putDouble(destOffset + 56, _t4 * -_t1);
        dest.putDouble(destOffset + 64, _t6 - _t7 * _t3);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationZXY_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationZXY_unsafe(_destBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationZXY_api(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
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
        dest.putDouble(destOffset, java.lang.Math.fma(_t6, -_t2, _t7));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t9, _t2, _t8));
        dest.putDouble(destOffset + 16, _t0 * -_t5);
        dest.putDouble(destOffset + 24, _t1 * -_t5);
        dest.putDouble(destOffset + 32, _t5 * _t4);
        dest.putDouble(destOffset + 40, _t2);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t8, _t2, _t9));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t7, -_t2, _t6));
        dest.putDouble(destOffset + 64, _t5 * _t3);
        return dest;
    }

    /** {@code makeRotationZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationZXY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleX, double angleY) {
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
        dest.putDouble(destOffset, _t7 - _t6 * _t2);
        dest.putDouble(destOffset + 8, _t9 * _t2 + _t8);
        dest.putDouble(destOffset + 16, _t0 * -_t5);
        dest.putDouble(destOffset + 24, _t1 * -_t5);
        dest.putDouble(destOffset + 32, _t5 * _t4);
        dest.putDouble(destOffset + 40, _t2);
        dest.putDouble(destOffset + 48, _t8 * _t2 + _t9);
        dest.putDouble(destOffset + 56, _t6 - _t7 * _t2);
        dest.putDouble(destOffset + 64, _t5 * _t3);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationZYX_unsafe(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeRotationZYX_unsafe(_destBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.ByteBuffer makeRotationZYX_api(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t4 * _t0);
        dest.putDouble(destOffset + 16, -_t3);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_t6, _t3, -_t7));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_t9, _t3, _t8));
        dest.putDouble(destOffset + 40, _t2 * _t0);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_t8, _t3, _t9));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_t7, _t3, -_t6));
        dest.putDouble(destOffset + 64, _t5 * _t0);
        return dest;
    }

    /** {@code makeRotationZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer makeRotationZYX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, double angleZ, double angleY, double angleX) {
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
        dest.putDouble(destOffset, _t0 * _t1);
        dest.putDouble(destOffset + 8, _t4 * _t0);
        dest.putDouble(destOffset + 16, -_t3);
        dest.putDouble(destOffset + 24, _t6 * _t3 - _t7);
        dest.putDouble(destOffset + 32, _t9 * _t3 + _t8);
        dest.putDouble(destOffset + 40, _t2 * _t0);
        dest.putDouble(destOffset + 48, _t8 * _t3 + _t9);
        dest.putDouble(destOffset + 56, _t7 * _t3 - _t6);
        dest.putDouble(destOffset + 64, _t5 * _t0);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_unsafe(java.nio.ByteBuffer dest, int destOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_api(java.nio.ByteBuffer dest, int destOffset, double vX, double vY) {
        dest.putDouble(destOffset, vX);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, vY);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        dest.putDouble(destOffset, _vx);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, _vy);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_unsafe(java.nio.ByteBuffer dest, int destOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeScaling_unsafe(_destBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer makeScaling_api(java.nio.ByteBuffer dest, int destOffset, double s) {
        dest.putDouble(destOffset, s);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, s);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, 0.0);
        dest.putDouble(destOffset + 56, 0.0);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeTranslation_unsafe(java.nio.ByteBuffer dest, int destOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer makeTranslation_api(java.nio.ByteBuffer dest, int destOffset, double vX, double vY) {
        dest.putDouble(destOffset, 1.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, 1.0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, vX);
        dest.putDouble(destOffset + 56, vY);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer makeTranslation_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.makeTranslation_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeTranslation_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        dest.putDouble(destOffset, 1.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        dest.putDouble(destOffset + 24, 0.0);
        dest.putDouble(destOffset + 32, 1.0);
        dest.putDouble(destOffset + 40, 0.0);
        dest.putDouble(destOffset + 48, _vx);
        dest.putDouble(destOffset + 56, _vy);
        dest.putDouble(destOffset + 64, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer ortho_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.ortho_unsafe(_destBase, _srcBase, left, right, bottom, top);
        return dest;
    }

    public static java.nio.ByteBuffer ortho_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho_api_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho_api_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer ortho_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest.putDouble(destOffset, _sp0 * _self00);
        dest.putDouble(destOffset + 8, _sp0 * _self10);
        dest.putDouble(destOffset + 16, _sp0 * _self20);
        dest.putDouble(destOffset + 24, _sp1 * _self01);
        dest.putDouble(destOffset + 32, _sp1 * _self11);
        dest.putDouble(destOffset + 40, _sp1 * _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self22)));
        return dest;
    }

    /** {@code ortho_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer ortho_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest.putDouble(destOffset, _sp0 * _self00);
        dest.putDouble(destOffset + 8, _sp0 * _self10);
        dest.putDouble(destOffset + 16, _sp0 * _self20);
        dest.putDouble(destOffset + 24, _sp1 * _self01);
        dest.putDouble(destOffset + 32, _sp1 * _self11);
        dest.putDouble(destOffset + 40, _sp1 * _self21);
        dest.putDouble(destOffset + 48, _self02 - _self00 * _sp2 - _self01 * _sp3);
        dest.putDouble(destOffset + 56, _self12 - _self10 * _sp2 - _self11 * _sp3);
        dest.putDouble(destOffset + 64, _self22 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static java.nio.ByteBuffer preRotate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preRotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer preRotate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preRotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00 * _t0 - _self10 * _t1);
        dest.putDouble(destOffset + 8, _self00 * _t1 + _self10 * _t0);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01 * _t0 - _self11 * _t1);
        dest.putDouble(destOffset + 32, _self01 * _t1 + _self11 * _t0);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self02 * _t0 - _self12 * _t1);
        dest.putDouble(destOffset + 56, _self02 * _t1 + _self12 * _t0);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_api_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return preRotateAround_api_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code preRotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        double _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        dest.putDouble(destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        return preRotateAround_api_fma_s8239c84d_1(dest, destOffset, _t0, _t1, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_fma_s8239c84d_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preRotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        dest.putDouble(destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        dest.putDouble(destOffset + 8, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.putDouble(destOffset + 32, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        dest.putDouble(destOffset + 40, _self21);
        return preRotateAround_api_mulAdd_s4a4c5012_1(dest, destOffset, _t0, _t1, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_mulAdd_s4a4c5012_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 48, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.putDouble(destOffset + 56, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.preRotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return preRotateAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code preRotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1);
        double _t11 = java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1));
        dest.putDouble(destOffset, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0)));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1))));
        return preRotateAround_api_fma_s3fb203cc_1(dest, destOffset, _t0, _t1, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_fma_s3fb203cc_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0)));
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1))));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0)));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preRotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = _pivotx * _t9 + _pivoty * _t1;
        double _t11 = _pivoty * _t9 - _pivotx * _t1;
        dest.putDouble(destOffset, _self20 * _t10 + (_self00 * _t0 - _self10 * _t1));
        dest.putDouble(destOffset + 8, _self20 * _t11 + (_self00 * _t1 + _self10 * _t0));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self21 * _t10 + (_self01 * _t0 - _self11 * _t1));
        dest.putDouble(destOffset + 32, _self21 * _t11 + (_self01 * _t1 + _self11 * _t0));
        return preRotateAround_api_mulAdd_s56cb368f_1(dest, destOffset, _t0, _t1, _self21, _self02, _self12, _self22, _t10, _t11);
    }

    /** Piece 2 of {@code preRotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAround_api_mulAdd_s56cb368f_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self22 * _t10 + (_self02 * _t0 - _self12 * _t1));
        dest.putDouble(destOffset + 56, _self22 * _t11 + (_self02 * _t1 + _self12 * _t0));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_api_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return preRotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code preRotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        double _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        double _t20 = java.lang.Math.fma(axisZ, _t14, _t8);
        double _t23 = java.lang.Math.fma(axisY, _t14, -_t9);
        dest.putDouble(destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        return preRotateAxis_api_fma_s8d9cb893_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), _t23, java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisZ, _t14, -_t8));
    }

    /** Piece 2 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_fma_s8d9cb893_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t20 = axisZ * _t14 + _t8;
        double _t23 = axisY * _t14 - _t9;
        dest.putDouble(destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        return preRotateAxis_api_mulAdd_sc9670598_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisY * _t14 + _t9, axisZ * _t15 + _t10, _t23, axisZ * _t15 - _t10, axisZ * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_mulAdd_sc9670598_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset + 8, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        dest.putDouble(destOffset + 16, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.putDouble(destOffset + 24, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.putDouble(destOffset + 32, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.putDouble(destOffset + 40, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.putDouble(destOffset + 48, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        dest.putDouble(destOffset + 56, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.putDouble(destOffset + 64, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset;
        Double3x3OpsKernelsAddress.preRotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_api_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return preRotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code preRotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_api_fma_sce522dca_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10), java.lang.Math.fma(_axisz, _t14, -_t8));
    }

    /** Piece 2 of {@code preRotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_fma_sce522dca_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset, java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22)));
        return dest;
    }

    /** {@code preRotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return preRotateAxis_api_mulAdd_sc2603c55_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisz * _t14 + _t8, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisy * _t14 - _t9, _axisz * _t15 - _t10, _axisz * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preRotateAxis_api_mulAdd_sc2603c55_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset, _self20 * _t20 + (_self00 * _t17 + _self10 * _t23));
        dest.putDouble(destOffset + 8, _self20 * _t24 + (_self00 * _t21 + _self10 * _t18));
        dest.putDouble(destOffset + 16, _self20 * _t19 + (_self00 * _t25 + _self10 * _t22));
        dest.putDouble(destOffset + 24, _self21 * _t20 + (_self01 * _t17 + _self11 * _t23));
        dest.putDouble(destOffset + 32, _self21 * _t24 + (_self01 * _t21 + _self11 * _t18));
        dest.putDouble(destOffset + 40, _self21 * _t19 + (_self01 * _t25 + _self11 * _t22));
        dest.putDouble(destOffset + 48, _self22 * _t20 + (_self02 * _t17 + _self12 * _t23));
        dest.putDouble(destOffset + 56, _self22 * _t24 + (_self02 * _t21 + _self12 * _t18));
        dest.putDouble(destOffset + 64, _self22 * _t19 + (_self02 * _t25 + _self12 * _t22));
        return dest;
    }

    public static java.nio.ByteBuffer preRotateX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preRotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t0, -(_self20 * _t1)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self10, _t1, _self20 * _t0));
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self11, _t0, -(_self21 * _t1)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self11, _t1, _self21 * _t0));
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t0, -(_self22 * _t1)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self12, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code preRotateX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10 * _t0 - _self20 * _t1);
        dest.putDouble(destOffset + 16, _self10 * _t1 + _self20 * _t0);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11 * _t0 - _self21 * _t1);
        dest.putDouble(destOffset + 40, _self11 * _t1 + _self21 * _t0);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12 * _t0 - _self22 * _t1);
        dest.putDouble(destOffset + 64, _self12 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preRotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer preRotateY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, _self20 * _t1));
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t0, -(_self00 * _t1)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, _self21 * _t1));
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t0, -(_self01 * _t1)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t0, _self22 * _t1));
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t0, -(_self02 * _t1)));
        return dest;
    }

    /** {@code preRotateY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preRotateY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00 * _t0 + _self20 * _t1);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20 * _t0 - _self00 * _t1);
        dest.putDouble(destOffset + 24, _self01 * _t0 + _self21 * _t1);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21 * _t0 - _self01 * _t1);
        dest.putDouble(destOffset + 48, _self02 * _t0 + _self22 * _t1);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22 * _t0 - _self02 * _t1);
        return dest;
    }

    public static java.nio.ByteBuffer preScale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer preScale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _eself0 * vX);
            dest.putDouble(destOffset + (_lo + 1) * 8, _eself1 * vY);
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer preScale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer preScale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, _eself0 * _vx);
            dest.putDouble(destOffset + (_lo + 1) * 8, _eself1 * _vy);
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer preScale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preScale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer preScale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            double _eself0 = src.getDouble(srcOffset + _lo * 8);
            double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
            double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
            dest.putDouble(destOffset + _lo * 8, s * _eself0);
            dest.putDouble(destOffset + (_lo + 1) * 8, s * _eself1);
            dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
        }
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(s, _self00, _self20 * _t1));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(s, _self01, _self21 * _t1));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(s, _self11, _self21 * _t2));
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.putDouble(destOffset, s * _self00 + _self20 * _t1);
        dest.putDouble(destOffset + 8, s * _self10 + _self20 * _t2);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, s * _self01 + _self21 * _t1);
        dest.putDouble(destOffset + 32, s * _self11 + _self21 * _t2);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, s * _self02 + _self22 * _t1);
        dest.putDouble(destOffset + 56, s * _self12 + _self22 * _t2);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivot.getDouble(pivotOffset) * _t0;
        double _t2 = pivot.getDouble(pivotOffset + 8) * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(s, _self00, _self20 * _t1));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(s, _self10, _self20 * _t2));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(s, _self01, _self21 * _t1));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(s, _self11, _self21 * _t2));
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(s, _self02, _self22 * _t1));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(s, _self12, _self22 * _t2));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivot.getDouble(pivotOffset) * _t0;
        double _t2 = pivot.getDouble(pivotOffset + 8) * _t0;
        dest.putDouble(destOffset, s * _self00 + _self20 * _t1);
        dest.putDouble(destOffset + 8, s * _self10 + _self20 * _t2);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, s * _self01 + _self21 * _t1);
        dest.putDouble(destOffset + 32, s * _self11 + _self21 * _t2);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, s * _self02 + _self22 * _t1);
        dest.putDouble(destOffset + 56, s * _self12 + _self22 * _t2);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest.putDouble(destOffset, java.lang.Math.fma(sX, _self00, _self20 * _t2));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(sY, _self10, _self20 * _t3));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(sX, _self01, _self21 * _t2));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(sY, _self11, _self21 * _t3));
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(sX, _self02, _self22 * _t2));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(sY, _self12, _self22 * _t3));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        dest.putDouble(destOffset, sX * _self00 + _self20 * _t2);
        dest.putDouble(destOffset + 8, sY * _self10 + _self20 * _t3);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, sX * _self01 + _self21 * _t2);
        dest.putDouble(destOffset + 32, sY * _self11 + _self21 * _t3);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, sX * _self02 + _self22 * _t2);
        dest.putDouble(destOffset + 56, sY * _self12 + _self22 * _t3);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _sBase = UnsafeOpsHolder.U.getLong(s, UnsafeCopy.BB_ADDRESS_OFFSET) + sOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.preScaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.nio.ByteBuffer preScaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_api_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code preScaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        double _sx = s.getDouble(sOffset);
        double _sy = s.getDouble(sOffset + 8);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest.putDouble(destOffset, java.lang.Math.fma(_sx, _self00, _self20 * _t2));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_sy, _self10, _self20 * _t3));
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_sx, _self01, _self21 * _t2));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_sy, _self11, _self21 * _t3));
        dest.putDouble(destOffset + 40, _self21);
        return preScaleAround_api_fma_s86e5a21f_1(dest, destOffset, _sx, _sy, _self02, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code preScaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_fma_s86e5a21f_1(java.nio.ByteBuffer dest, int destOffset, double _sx, double _sy, double _self02, double _self12, double _self22, double _t2, double _t3) {
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_sx, _self02, _self22 * _t2));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_sy, _self12, _self22 * _t3));
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code preScaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preScaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        double _sx = s.getDouble(sOffset);
        double _sy = s.getDouble(sOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = pivot.getDouble(pivotOffset) * (1 - _sx);
        double _t3 = pivot.getDouble(pivotOffset + 8) * (1 - _sy);
        dest.putDouble(destOffset, _sx * _self00 + _self20 * _t2);
        dest.putDouble(destOffset + 8, _sy * _self10 + _self20 * _t3);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _sx * _self01 + _self21 * _t2);
        dest.putDouble(destOffset + 32, _sy * _self11 + _self21 * _t3);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _sx * _self02 + _self22 * _t2);
        dest.putDouble(destOffset + 56, _sy * _self12 + _self22 * _t3);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer preTranslate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer preTranslate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = src.getDouble(srcOffset + _lo * 8);
                double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
                double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
                dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_eself2, vX, _eself0));
                dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_eself2, vY, _eself1));
                dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = src.getDouble(srcOffset + _lo * 8);
                double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
                double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
                dest.putDouble(destOffset + _lo * 8, _eself2 * vX + _eself0);
                dest.putDouble(destOffset + (_lo + 1) * 8, _eself2 * vY + _eself1);
                dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
            }
            return dest;
        }
    }

    public static java.nio.ByteBuffer preTranslate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.preTranslate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer preTranslate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = src.getDouble(srcOffset + _lo * 8);
                double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
                double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
                dest.putDouble(destOffset + _lo * 8, java.lang.Math.fma(_eself2, _vx, _eself0));
                dest.putDouble(destOffset + (_lo + 1) * 8, java.lang.Math.fma(_eself2, _vy, _eself1));
                dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
            }
            return dest;
        } else {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                double _eself0 = src.getDouble(srcOffset + _lo * 8);
                double _eself1 = src.getDouble(srcOffset + (_lo + 1) * 8);
                double _eself2 = src.getDouble(srcOffset + (_lo + 2) * 8);
                dest.putDouble(destOffset + _lo * 8, _eself2 * _vx + _eself0);
                dest.putDouble(destOffset + (_lo + 1) * 8, _eself2 * _vy + _eself1);
                dest.putDouble(destOffset + (_lo + 2) * 8, _eself2);
            }
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    /** {@code rotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.putDouble(destOffset + 8, _self10 * _t0 + _self11 * _t1);
        dest.putDouble(destOffset + 16, _self20 * _t0 + _self21 * _t1);
        dest.putDouble(destOffset + 24, _self01 * _t0 - _self00 * _t1);
        dest.putDouble(destOffset + 32, _self11 * _t0 - _self10 * _t1);
        dest.putDouble(destOffset + 40, _self21 * _t0 - _self20 * _t1);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code rotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        return rotateAround_api_fma_sd4405654_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(pivotX, _t9, pivotY * _t1), java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1)));
    }

    /** Piece 2 of {@code rotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_fma_sd4405654_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.putDouble(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.putDouble(destOffset + 8, _self10 * _t0 + _self11 * _t1);
        dest.putDouble(destOffset + 16, _self20 * _t0 + _self21 * _t1);
        dest.putDouble(destOffset + 24, _self01 * _t0 - _self00 * _t1);
        dest.putDouble(destOffset + 32, _self11 * _t0 - _self10 * _t1);
        dest.putDouble(destOffset + 40, _self21 * _t0 - _self20 * _t1);
        return rotateAround_api_mulAdd_s93d028d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, pivotX * _t9 + pivotY * _t1, pivotY * _t9 - pivotX * _t1);
    }

    /** Piece 2 of {@code rotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd_s93d028d_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 48, _self00 * _t10 + (_self01 * _t11 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@code rotateAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, _self01 * _t1));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t0, _self11 * _t1));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t0, _self21 * _t1));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, -(_self00 * _t1)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self11, _t0, -(_self10 * _t1)));
        return rotateAround_api_fma_s61a58619_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_pivotx, _t9, _pivoty * _t1), java.lang.Math.fma(_pivoty, _t9, -(_pivotx * _t1)));
    }

    /** Piece 2 of {@code rotateAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_fma_s61a58619_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t0, -(_self20 * _t1)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22)));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        dest.putDouble(destOffset, _self00 * _t0 + _self01 * _t1);
        dest.putDouble(destOffset + 8, _self10 * _t0 + _self11 * _t1);
        dest.putDouble(destOffset + 16, _self20 * _t0 + _self21 * _t1);
        dest.putDouble(destOffset + 24, _self01 * _t0 - _self00 * _t1);
        dest.putDouble(destOffset + 32, _self11 * _t0 - _self10 * _t1);
        return rotateAround_api_mulAdd_s14481c0c_1(dest, destOffset, _t0, _t1, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _pivotx * _t9 + _pivoty * _t1, _pivoty * _t9 - _pivotx * _t1);
    }

    /** Piece 2 of {@code rotateAround_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd_s14481c0c_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _t1, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11) {
        dest.putDouble(destOffset + 40, _self21 * _t0 - _self20 * _t1);
        dest.putDouble(destOffset + 48, _self00 * _t10 + (_self01 * _t11 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t10 + (_self11 * _t11 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t10 + (_self21 * _t11 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@code rotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        double _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        double _t20 = java.lang.Math.fma(axisY, _t14, _t9);
        double _t23 = java.lang.Math.fma(axisZ, _t14, -_t8);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        return rotateAxis_api_fma_sefd7ac9a_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8), _t23, java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10));
    }

    /** Piece 2 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_fma_sefd7ac9a_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        double _t17 = axisX * _t14 + _t0;
        double _t20 = axisY * _t14 + _t9;
        double _t23 = axisZ * _t14 - _t8;
        dest.putDouble(destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        dest.putDouble(destOffset + 8, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        return rotateAxis_api_mulAdd_se051f3b_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisZ * _t15 + _t10, axisZ * _t14 + _t8, _t23, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd_se051f3b_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset + 16, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.putDouble(destOffset + 24, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.putDouble(destOffset + 32, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.putDouble(destOffset + 40, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.putDouble(destOffset + 48, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        dest.putDouble(destOffset + 56, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.putDouble(destOffset + 64, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset;
        Double3x3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@code rotateAxis_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_api_fma_s42453b27_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisz, _t14, -_t8), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10));
    }

    /** Piece 2 of {@code rotateAxis_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_fma_s42453b27_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return rotateAxis_api_mulAdd_s2fc0bf52_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisz * _t14 + _t8, _axisz * _t14 - _t8, _axisy * _t14 - _t9, _axisz * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd_s2fc0bf52_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest.putDouble(destOffset, _self02 * _t23 + (_self00 * _t17 + _self01 * _t20));
        dest.putDouble(destOffset + 8, _self12 * _t23 + (_self10 * _t17 + _self11 * _t20));
        dest.putDouble(destOffset + 16, _self22 * _t23 + (_self20 * _t17 + _self21 * _t20));
        dest.putDouble(destOffset + 24, _self02 * _t21 + (_self00 * _t24 + _self01 * _t18));
        dest.putDouble(destOffset + 32, _self12 * _t21 + (_self10 * _t24 + _self11 * _t18));
        dest.putDouble(destOffset + 40, _self22 * _t21 + (_self20 * _t24 + _self21 * _t18));
        dest.putDouble(destOffset + 48, _self02 * _t19 + (_self00 * _t22 + _self01 * _t25));
        dest.putDouble(destOffset + 56, _self12 * _t19 + (_self10 * _t22 + _self11 * _t25));
        dest.putDouble(destOffset + 64, _self22 * _t19 + (_self20 * _t22 + _self21 * _t25));
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_api_fma_sddfa4cf6_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_sddfa4cf6_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_api_mulAdd_s77eccb67_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_s77eccb67_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.putDouble(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.putDouble(destOffset + 8, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.putDouble(destOffset + 16, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.putDouble(destOffset + 24, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.putDouble(destOffset + 32, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.putDouble(destOffset + 40, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_api_fma_s224fa7d0_1(dest, destOffset, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upz, _upx, _dirz, _dirx) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_s224fa7d0_1(java.nio.ByteBuffer dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        return rotateTowards_api_fma_s224fa7d0_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_s224fa7d0_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        return rotateTowards_api_mulAdd_sce791f87_1(dest, destOffset, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, _t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_sce791f87_1(java.nio.ByteBuffer dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20, double _t23) {
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.putDouble(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.putDouble(destOffset + 8, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.putDouble(destOffset + 16, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.putDouble(destOffset + 24, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.putDouble(destOffset + 32, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.putDouble(destOffset + 40, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        return rotateTowards_api_mulAdd_sce791f87_2(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t12, _t13, _t14);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_sce791f87_2(java.nio.ByteBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t12, double _t13, double _t14) {
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_api_fma_s68978d8d_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_s68978d8d_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_api_mulAdd_sb86cdfb4_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_sb86cdfb4_1(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.putDouble(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.putDouble(destOffset + 8, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.putDouble(destOffset + 16, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.putDouble(destOffset + 24, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.putDouble(destOffset + 32, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.putDouble(destOffset + 40, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _dirBase = UnsafeOpsHolder.U.getLong(dir, UnsafeCopy.BB_ADDRESS_OFFSET) + dirOffset;
        long _upBase = UnsafeOpsHolder.U.getLong(up, UnsafeCopy.BB_ADDRESS_OFFSET) + upOffset;
        Double3x3OpsKernelsAddress.rotateTowards_unsafe(_destBase, _srcBase, _dirBase, _upBase, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer rotateTowards_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_api_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_api_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code rotateTowards_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_api_fma_sb1148773_1(dest, destOffset, epsilon, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upz, _upx, _dirz, _dirx) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_sb1148773_1(java.nio.ByteBuffer dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37)));
        return rotateTowards_api_fma_sb1148773_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14, _t35, _t36, _t37);
    }

    /** Piece 3 of {@code rotateTowards_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_fma_sb1148773_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t35, double _t36, double _t37) {
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13)));
        return dest;
    }

    /** {@code rotateTowards_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, double epsilon) {
        double _dirx = dir.getDouble(dirOffset);
        double _diry = dir.getDouble(dirOffset + 8);
        double _dirz = dir.getDouble(dirOffset + 16);
        double _upx = up.getDouble(upOffset);
        double _upy = up.getDouble(upOffset + 8);
        double _upz = up.getDouble(upOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        return rotateTowards_api_mulAdd_s6c9d3854_1(dest, destOffset, epsilon, _upx, _upy, _upz, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _dirx * _t11, _diry * _t11, _dirz * _t11, detCold(_upx, _upy, _dirx, _diry) * _t11, detCold(_upy, _upz, _diry, _dirz) * _t11, detCold(_upz, _upx, _dirz, _dirx) * _t11);
    }

    /** Piece 2 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_s6c9d3854_1(java.nio.ByteBuffer dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14, double _t18, double _t19, double _t20) {
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t19 * _t25;
        double _t28 = _t20 * _t25;
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest.putDouble(destOffset, _self02 * _t26 + (_self00 * _t27 + _self01 * _t28));
        dest.putDouble(destOffset + 8, _self12 * _t26 + (_self10 * _t27 + _self11 * _t28));
        dest.putDouble(destOffset + 16, _self22 * _t26 + (_self20 * _t27 + _self21 * _t28));
        dest.putDouble(destOffset + 24, _self02 * _t35 + (_self00 * _t36 + _self01 * _t37));
        dest.putDouble(destOffset + 32, _self12 * _t35 + (_self10 * _t36 + _self11 * _t37));
        dest.putDouble(destOffset + 40, _self22 * _t35 + (_self20 * _t36 + _self21 * _t37));
        return rotateTowards_api_mulAdd_s6c9d3854_2(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, _t14);
    }

    /** Piece 3 of {@code rotateTowards_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateTowards_api_mulAdd_s6c9d3854_2(java.nio.ByteBuffer dest, int destOffset, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t12, double _t13, double _t14) {
        dest.putDouble(destOffset + 48, _self02 * _t14 + (_self00 * _t12 + _self01 * _t13));
        dest.putDouble(destOffset + 56, _self12 * _t14 + (_self10 * _t12 + _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t14 + (_self20 * _t12 + _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self01, _t0, _self02 * _t1));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self11, _t0, _self12 * _t1));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self21, _t0, _self22 * _t1));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t0, -(_self01 * _t1)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t0, -(_self11 * _t1)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t0, -(_self21 * _t1)));
        return dest;
    }

    /** {@code rotateX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01 * _t0 + _self02 * _t1);
        dest.putDouble(destOffset + 32, _self11 * _t0 + _self12 * _t1);
        dest.putDouble(destOffset + 40, _self21 * _t0 + _self22 * _t1);
        dest.putDouble(destOffset + 48, _self02 * _t0 - _self01 * _t1);
        dest.putDouble(destOffset + 56, _self12 * _t0 - _self11 * _t1);
        dest.putDouble(destOffset + 64, _self22 * _t0 - _self21 * _t1);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX180_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateX180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX180_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, -_self01);
        dest.putDouble(destOffset + 32, -_self11);
        dest.putDouble(destOffset + 40, -_self21);
        dest.putDouble(destOffset + 48, -_self02);
        dest.putDouble(destOffset + 56, -_self12);
        dest.putDouble(destOffset + 64, -_self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX270_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateX270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX270_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, -_self02);
        dest.putDouble(destOffset + 32, -_self12);
        dest.putDouble(destOffset + 40, -_self22);
        dest.putDouble(destOffset + 48, _self01);
        dest.putDouble(destOffset + 56, _self11);
        dest.putDouble(destOffset + 64, _self21);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX90_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateX90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX90_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self02);
        dest.putDouble(destOffset + 32, _self12);
        dest.putDouble(destOffset + 40, _self22);
        dest.putDouble(destOffset + 48, -_self01);
        dest.putDouble(destOffset + 56, -_self11);
        dest.putDouble(destOffset + 64, -_self21);
        return dest;
    }

    public static java.nio.ByteBuffer rotateXYZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateXYZ_unsafe(_destBase, _srcBase, angleX, angleY, angleZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateXYZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_api_fma(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return rotateXYZ_api_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@code rotateXYZ_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateXYZ_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, -_t2, _t7);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        return rotateXYZ_api_fma_see905d02_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, -_t2, _t6));
    }

    /** Piece 2 of {@code rotateXYZ_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateXYZ_api_fma_see905d02_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self01, _t17, -(_self00 * _t11))));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self11, _t17, -(_self10 * _t11))));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self21, _t17, -(_self20 * _t11))));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t2, -(_self01 * _t13))));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t2, -(_self11 * _t13))));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t2, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateXYZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateXYZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.sinWithCos(angleY);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        double _t5 = Math.cosWithSin(angleY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t5 * _t1;
        double _t9 = _t3 * _t1;
        double _t10 = _t4 * _t0;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t7 - _t6 * _t2;
        dest.putDouble(destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.putDouble(destOffset + 8, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        return rotateXYZ_api_mulAdd_s78b80749_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t6 - _t7 * _t2);
    }

    /** Piece 2 of {@code rotateXYZ_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateXYZ_api_mulAdd_s78b80749_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.putDouble(destOffset + 24, _self02 * _t15 + (_self01 * _t17 - _self00 * _t11));
        dest.putDouble(destOffset + 32, _self12 * _t15 + (_self11 * _t17 - _self10 * _t11));
        dest.putDouble(destOffset + 40, _self22 * _t15 + (_self21 * _t17 - _self20 * _t11));
        dest.putDouble(destOffset + 48, _self02 * _t12 + (_self00 * _t2 - _self01 * _t13));
        dest.putDouble(destOffset + 56, _self12 * _t12 + (_self10 * _t2 - _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t12 + (_self20 * _t2 - _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateXZY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateXZY_unsafe(_destBase, _srcBase, angleX, angleZ, angleY);
        return dest;
    }

    public static java.nio.ByteBuffer rotateXZY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_api_fma(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return rotateXZY_api_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@code rotateXZY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateXZY_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14)));
        return rotateXZY_api_fma_se99e10f2_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateXZY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateXZY_api_fma_se99e10f2_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self01, _t12, -(_self00 * _t2))));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self11, _t12, -(_self10 * _t2))));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self21, _t12, -(_self20 * _t2))));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t13, _self01 * _t17)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t13, _self11 * _t17)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t13, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateXZY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateXZY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t1 * _t5;
        double _t9 = _t4 * _t1;
        double _t10 = _t0 * _t3;
        double _t14 = _t9 * _t2 + _t10;
        double _t16 = _t6 * _t2 - _t7;
        dest.putDouble(destOffset, _self02 * _t16 + (_self00 * _t8 + _self01 * _t14));
        dest.putDouble(destOffset + 8, _self12 * _t16 + (_self10 * _t8 + _self11 * _t14));
        return rotateXZY_api_mulAdd_s6bf69a59_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateXZY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateXZY_api_mulAdd_s6bf69a59_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t8, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self22 * _t16 + (_self20 * _t8 + _self21 * _t14));
        dest.putDouble(destOffset + 24, _self02 * _t11 + (_self01 * _t12 - _self00 * _t2));
        dest.putDouble(destOffset + 32, _self12 * _t11 + (_self11 * _t12 - _self10 * _t2));
        dest.putDouble(destOffset + 40, _self22 * _t11 + (_self21 * _t12 - _self20 * _t2));
        dest.putDouble(destOffset + 48, _self02 * _t15 + (_self00 * _t13 + _self01 * _t17));
        dest.putDouble(destOffset + 56, _self12 * _t15 + (_self10 * _t13 + _self11 * _t17));
        dest.putDouble(destOffset + 64, _self22 * _t15 + (_self20 * _t13 + _self21 * _t17));
        return dest;
    }

    public static java.nio.ByteBuffer rotateY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_api_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t0, -(_self02 * _t1)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t0, -(_self12 * _t1)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self20, _t0, -(_self22 * _t1)));
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t1, _self02 * _t0));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t1, _self12 * _t0));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t1, _self22 * _t0));
        return dest;
    }

    /** {@code rotateY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest.putDouble(destOffset, _self00 * _t0 - _self02 * _t1);
        dest.putDouble(destOffset + 8, _self10 * _t0 - _self12 * _t1);
        dest.putDouble(destOffset + 16, _self20 * _t0 - _self22 * _t1);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self00 * _t1 + _self02 * _t0);
        dest.putDouble(destOffset + 56, _self10 * _t1 + _self12 * _t0);
        dest.putDouble(destOffset + 64, _self20 * _t1 + _self22 * _t0);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY180_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateY180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY180_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, -_self00);
        dest.putDouble(destOffset + 8, -_self10);
        dest.putDouble(destOffset + 16, -_self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, -_self02);
        dest.putDouble(destOffset + 56, -_self12);
        dest.putDouble(destOffset + 64, -_self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY270_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateY270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY270_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self02);
        dest.putDouble(destOffset + 8, _self12);
        dest.putDouble(destOffset + 16, _self22);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, -_self00);
        dest.putDouble(destOffset + 56, -_self10);
        dest.putDouble(destOffset + 64, -_self20);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY90_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateY90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY90_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, -_self02);
        dest.putDouble(destOffset + 8, -_self12);
        dest.putDouble(destOffset + 16, -_self22);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self00);
        dest.putDouble(destOffset + 56, _self10);
        dest.putDouble(destOffset + 64, _self20);
        return dest;
    }

    public static java.nio.ByteBuffer rotateYXZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateYXZ_unsafe(_destBase, _srcBase, angleY, angleX, angleZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateYXZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_api_fma(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return rotateYXZ_api_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@code rotateYXZ_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateYXZ_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = java.lang.Math.fma(_t8, _t2, _t9);
        double _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t14, _self01 * _t10)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t14, _self11 * _t10)));
        return rotateYXZ_api_fma_s544792f2_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, java.lang.Math.fma(_t9, _t2, _t8), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** Piece 2 of {@code rotateYXZ_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateYXZ_api_fma_s544792f2_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t14, _self21 * _t10)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t17, _self01 * _t11)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t17, _self11 * _t11)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t17, _self21 * _t11)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t13, -(_self01 * _t2))));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t13, -(_self11 * _t2))));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t13, -(_self21 * _t2))));
        return dest;
    }

    /** {@code rotateYXZ_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateYXZ_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t3 * _t4;
        double _t8 = _t3 * _t0;
        double _t9 = _t1 * _t4;
        double _t10 = _t0 * _t5;
        double _t14 = _t8 * _t2 + _t9;
        double _t16 = _t6 * _t2 - _t7;
        dest.putDouble(destOffset, _self02 * _t16 + (_self00 * _t14 + _self01 * _t10));
        dest.putDouble(destOffset + 8, _self12 * _t16 + (_self10 * _t14 + _self11 * _t10));
        return rotateYXZ_api_mulAdd_s152fcba5_1(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, _t9 * _t2 + _t8, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateYXZ_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateYXZ_api_mulAdd_s152fcba5_1(java.nio.ByteBuffer dest, int destOffset, double _t2, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self22 * _t16 + (_self20 * _t14 + _self21 * _t10));
        dest.putDouble(destOffset + 24, _self02 * _t15 + (_self00 * _t17 + _self01 * _t11));
        dest.putDouble(destOffset + 32, _self12 * _t15 + (_self10 * _t17 + _self11 * _t11));
        dest.putDouble(destOffset + 40, _self22 * _t15 + (_self20 * _t17 + _self21 * _t11));
        dest.putDouble(destOffset + 48, _self02 * _t12 + (_self00 * _t13 - _self01 * _t2));
        dest.putDouble(destOffset + 56, _self12 * _t12 + (_self10 * _t13 - _self11 * _t2));
        dest.putDouble(destOffset + 64, _self22 * _t12 + (_self20 * _t13 - _self21 * _t2));
        return dest;
    }

    public static java.nio.ByteBuffer rotateYZX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateYZX_unsafe(_destBase, _srcBase, angleY, angleZ, angleX);
        return dest;
    }

    public static java.nio.ByteBuffer rotateYZX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_api_fma(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return rotateYZX_api_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@code rotateYZX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateYZX_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t7, _self01 * _t3)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t7, _self11 * _t3)));
        return rotateYZX_api_fma_sa75c85b2_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t8, _t3, _t9), java.lang.Math.fma(_t9, _t3, _t8), java.lang.Math.fma(_t10, -_t3, _t11), java.lang.Math.fma(_t11, -_t3, _t10));
    }

    /** Piece 2 of {@code rotateYZX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateYZX_api_fma_sa75c85b2_1(java.nio.ByteBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t7, _self21 * _t3)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t16, _self01 * _t12)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t16, _self11 * _t12)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t16, _self21 * _t12)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t15, -(_self01 * _t13))));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t15, -(_self11 * _t13))));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t15, -(_self21 * _t13))));
        return dest;
    }

    /** {@code rotateYZX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateYZX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleZ);
        double _t2 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t2 * _t1;
        double _t8 = _t0 * _t4;
        double _t9 = _t5 * _t2;
        double _t10 = _t4 * _t2;
        double _t11 = _t5 * _t0;
        dest.putDouble(destOffset, _self00 * _t7 + _self01 * _t3 - _self02 * _t6);
        dest.putDouble(destOffset + 8, _self10 * _t7 + _self11 * _t3 - _self12 * _t6);
        return rotateYZX_api_mulAdd_scd14a6b1_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t8 * _t3 + _t9, _t9 * _t3 + _t8, _t11 - _t10 * _t3, _t10 - _t11 * _t3);
    }

    /** Piece 2 of {@code rotateYZX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateYZX_api_mulAdd_scd14a6b1_1(java.nio.ByteBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self20 * _t7 + _self21 * _t3 - _self22 * _t6);
        dest.putDouble(destOffset + 24, _self02 * _t14 + (_self00 * _t16 + _self01 * _t12));
        dest.putDouble(destOffset + 32, _self12 * _t14 + (_self10 * _t16 + _self11 * _t12));
        dest.putDouble(destOffset + 40, _self22 * _t14 + (_self20 * _t16 + _self21 * _t12));
        dest.putDouble(destOffset + 48, _self02 * _t17 + (_self00 * _t15 - _self01 * _t13));
        dest.putDouble(destOffset + 56, _self12 * _t17 + (_self10 * _t15 - _self11 * _t13));
        dest.putDouble(destOffset + 64, _self22 * _t17 + (_self20 * _t15 - _self21 * _t13));
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ180_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ180_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ180_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, -_self00);
        dest.putDouble(destOffset + 8, -_self10);
        dest.putDouble(destOffset + 16, -_self20);
        dest.putDouble(destOffset + 24, -_self01);
        dest.putDouble(destOffset + 32, -_self11);
        dest.putDouble(destOffset + 40, -_self21);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ270_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ270_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ270_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, -_self01);
        dest.putDouble(destOffset + 8, -_self11);
        dest.putDouble(destOffset + 16, -_self21);
        dest.putDouble(destOffset + 24, _self00);
        dest.putDouble(destOffset + 32, _self10);
        dest.putDouble(destOffset + 40, _self20);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ90_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateZ90_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ90_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self01);
        dest.putDouble(destOffset + 8, _self11);
        dest.putDouble(destOffset + 16, _self21);
        dest.putDouble(destOffset + 24, -_self00);
        dest.putDouble(destOffset + 32, -_self10);
        dest.putDouble(destOffset + 40, -_self20);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZXY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateZXY_unsafe(_destBase, _srcBase, angleZ, angleX, angleY);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZXY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_api_fma(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return rotateZXY_api_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@code rotateZXY_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateZXY_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = java.lang.Math.fma(_t9, _t3, _t10);
        double _t16 = java.lang.Math.fma(_t7, -_t3, _t8);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        return rotateZXY_api_fma_s9244902_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, java.lang.Math.fma(_t10, _t3, _t9), _t16, java.lang.Math.fma(_t8, -_t3, _t7));
    }

    /** Piece 2 of {@code rotateZXY_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateZXY_api_fma_s9244902_1(java.nio.ByteBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self01, _t11, -(_self00 * _t12))));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self11, _t11, -(_self10 * _t12))));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self21, _t11, -(_self20 * _t12))));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZXY_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateZXY_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t0 * _t1;
        double _t7 = _t0 * _t2;
        double _t8 = _t4 * _t5;
        double _t9 = _t0 * _t5;
        double _t10 = _t2 * _t4;
        double _t14 = _t9 * _t3 + _t10;
        double _t16 = _t8 - _t7 * _t3;
        dest.putDouble(destOffset, _self00 * _t16 + _self01 * _t14 - _self02 * _t6);
        dest.putDouble(destOffset + 8, _self10 * _t16 + _self11 * _t14 - _self12 * _t6);
        return rotateZXY_api_mulAdd_sf4200725_1(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, _t10 * _t3 + _t9, _t16, _t7 - _t8 * _t3);
    }

    /** Piece 2 of {@code rotateZXY_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateZXY_api_mulAdd_sf4200725_1(java.nio.ByteBuffer dest, int destOffset, double _t3, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self20 * _t16 + _self21 * _t14 - _self22 * _t6);
        dest.putDouble(destOffset + 24, _self02 * _t3 + (_self01 * _t11 - _self00 * _t12));
        dest.putDouble(destOffset + 32, _self12 * _t3 + (_self11 * _t11 - _self10 * _t12));
        dest.putDouble(destOffset + 40, _self22 * _t3 + (_self21 * _t11 - _self20 * _t12));
        dest.putDouble(destOffset + 48, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.putDouble(destOffset + 56, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.putDouble(destOffset + 64, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.nio.ByteBuffer rotateZYX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.rotateZYX_unsafe(_destBase, _srcBase, angleZ, angleY, angleX);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZYX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_api_fma(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return rotateZYX_api_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@code rotateZYX_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateZYX_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, -_t0, java.lang.Math.fma(_self00, _t6, _self01 * _t7)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, -_t0, java.lang.Math.fma(_self10, _t6, _self11 * _t7)));
        return rotateZYX_api_fma_s2ba94e2a_1(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t11, _t0, _t12), java.lang.Math.fma(_t12, _t0, _t11), java.lang.Math.fma(_t9, _t0, -_t10), java.lang.Math.fma(_t10, _t0, -_t9));
    }

    /** Piece 2 of {@code rotateZYX_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateZYX_api_fma_s2ba94e2a_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, -_t0, java.lang.Math.fma(_self20, _t6, _self21 * _t7)));
        dest.putDouble(destOffset + 24, java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t16, _self01 * _t14)));
        dest.putDouble(destOffset + 32, java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t16, _self11 * _t14)));
        dest.putDouble(destOffset + 40, java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t16, _self21 * _t14)));
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17)));
        return dest;
    }

    /** {@code rotateZYX_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateZYX_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t6 = _t1 * _t2;
        double _t7 = _t3 * _t1;
        double _t9 = _t4 * _t2;
        double _t10 = _t3 * _t5;
        double _t11 = _t4 * _t3;
        double _t12 = _t5 * _t2;
        dest.putDouble(destOffset, _self00 * _t6 + _self01 * _t7 - _self02 * _t0);
        dest.putDouble(destOffset + 8, _self10 * _t6 + _self11 * _t7 - _self12 * _t0);
        return rotateZYX_api_mulAdd_s41701511_1(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t11 * _t0 + _t12, _t12 * _t0 + _t11, _t9 * _t0 - _t10, _t10 * _t0 - _t9);
    }

    /** Piece 2 of {@code rotateZYX_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer rotateZYX_api_mulAdd_s41701511_1(java.nio.ByteBuffer dest, int destOffset, double _t0, double _self00, double _self10, double _self20, double _self01, double _self11, double _self21, double _self02, double _self12, double _self22, double _t6, double _t7, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17) {
        dest.putDouble(destOffset + 16, _self20 * _t6 + _self21 * _t7 - _self22 * _t0);
        dest.putDouble(destOffset + 24, _self02 * _t8 + (_self00 * _t16 + _self01 * _t14));
        dest.putDouble(destOffset + 32, _self12 * _t8 + (_self10 * _t16 + _self11 * _t14));
        dest.putDouble(destOffset + 40, _self22 * _t8 + (_self20 * _t16 + _self21 * _t14));
        dest.putDouble(destOffset + 48, _self02 * _t13 + (_self00 * _t15 + _self01 * _t17));
        dest.putDouble(destOffset + 56, _self12 * _t13 + (_self10 * _t15 + _self11 * _t17));
        dest.putDouble(destOffset + 64, _self22 * _t13 + (_self20 * _t15 + _self21 * _t17));
        return dest;
    }

    public static java.nio.ByteBuffer scale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer scale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00 * vX);
        dest.putDouble(destOffset + 8, _self10 * vX);
        dest.putDouble(destOffset + 16, _self20 * vX);
        dest.putDouble(destOffset + 24, _self01 * vY);
        dest.putDouble(destOffset + 32, _self11 * vY);
        dest.putDouble(destOffset + 40, _self21 * vY);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer scale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer scale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00 * _vx);
        dest.putDouble(destOffset + 8, _self10 * _vx);
        dest.putDouble(destOffset + 16, _self20 * _vx);
        dest.putDouble(destOffset + 24, _self01 * _vy);
        dest.putDouble(destOffset + 32, _self11 * _vy);
        dest.putDouble(destOffset + 40, _self21 * _vy);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer scale_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.scale_unsafe(_destBase, _srcBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer scale_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, s * _self00);
        dest.putDouble(destOffset + 8, s * _self10);
        dest.putDouble(destOffset + 16, s * _self20);
        dest.putDouble(destOffset + 24, s * _self01);
        dest.putDouble(destOffset + 32, s * _self11);
        dest.putDouble(destOffset + 40, s * _self21);
        dest.putDouble(destOffset + 48, _self02);
        dest.putDouble(destOffset + 56, _self12);
        dest.putDouble(destOffset + 64, _self22);
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, s, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.putDouble(destOffset, s * _self00);
        dest.putDouble(destOffset + 8, s * _self10);
        dest.putDouble(destOffset + 16, s * _self20);
        dest.putDouble(destOffset + 24, s * _self01);
        dest.putDouble(destOffset + 32, s * _self11);
        dest.putDouble(destOffset + 40, s * _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double s, double pivotX, double pivotY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        dest.putDouble(destOffset, s * _self00);
        dest.putDouble(destOffset + 8, s * _self10);
        dest.putDouble(destOffset + 16, s * _self20);
        dest.putDouble(destOffset + 24, s * _self01);
        dest.putDouble(destOffset + 32, s * _self11);
        dest.putDouble(destOffset + 40, s * _self21);
        dest.putDouble(destOffset + 48, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _pivotBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivot.getDouble(pivotOffset) * _t0;
        double _t2 = pivot.getDouble(pivotOffset + 8) * _t0;
        dest.putDouble(destOffset, s * _self00);
        dest.putDouble(destOffset + 8, s * _self10);
        dest.putDouble(destOffset + 16, s * _self20);
        dest.putDouble(destOffset + 24, s * _self01);
        dest.putDouble(destOffset + 32, s * _self11);
        dest.putDouble(destOffset + 40, s * _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double s) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t0 = 1.0 - s;
        double _t1 = pivot.getDouble(pivotOffset) * _t0;
        double _t2 = pivot.getDouble(pivotOffset + 8) * _t0;
        dest.putDouble(destOffset, s * _self00);
        dest.putDouble(destOffset + 8, s * _self10);
        dest.putDouble(destOffset + 16, s * _self20);
        dest.putDouble(destOffset + 24, s * _self01);
        dest.putDouble(destOffset + 32, s * _self11);
        dest.putDouble(destOffset + 40, s * _self21);
        dest.putDouble(destOffset + 48, _self00 * _t1 + (_self01 * _t2 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t1 + (_self11 * _t2 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t1 + (_self21 * _t2 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, sX, sY, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest.putDouble(destOffset, sX * _self00);
        dest.putDouble(destOffset + 8, sX * _self10);
        dest.putDouble(destOffset + 16, sX * _self20);
        dest.putDouble(destOffset + 24, sY * _self01);
        dest.putDouble(destOffset + 32, sY * _self11);
        dest.putDouble(destOffset + 40, sY * _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sX, double sY, double pivotX, double pivotY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = pivotX * (1 - sX);
        double _t3 = pivotY * (1 - sY);
        dest.putDouble(destOffset, sX * _self00);
        dest.putDouble(destOffset + 8, sX * _self10);
        dest.putDouble(destOffset + 16, sX * _self20);
        dest.putDouble(destOffset + 24, sY * _self01);
        dest.putDouble(destOffset + 32, sY * _self11);
        dest.putDouble(destOffset + 40, sY * _self21);
        dest.putDouble(destOffset + 48, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _sBase = UnsafeOpsHolder.U.getLong(s, UnsafeCopy.BB_ADDRESS_OFFSET) + sOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3x3OpsKernelsAddress.scaleAround_unsafe(_destBase, _srcBase, _sBase, _pivotBase);
        return dest;
    }

    public static java.nio.ByteBuffer scaleAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_api_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return scaleAround_api_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code scaleAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        double _sx = s.getDouble(sOffset);
        double _sy = s.getDouble(sOffset + 8);
        double _pivotx = pivot.getDouble(pivotOffset);
        double _pivoty = pivot.getDouble(pivotOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest.putDouble(destOffset, _sx * _self00);
        dest.putDouble(destOffset + 8, _sx * _self10);
        dest.putDouble(destOffset + 16, _sx * _self20);
        dest.putDouble(destOffset + 24, _sy * _self01);
        dest.putDouble(destOffset + 32, _sy * _self11);
        dest.putDouble(destOffset + 40, _sy * _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02)));
        return scaleAround_api_fma_sd831804_1(dest, destOffset, _self10, _self20, _self11, _self21, _self12, _self22, _t2, _t3);
    }

    /** Piece 2 of {@code scaleAround_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_fma_sd831804_1(java.nio.ByteBuffer dest, int destOffset, double _self10, double _self20, double _self11, double _self21, double _self12, double _self22, double _t2, double _t3) {
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22)));
        return dest;
    }

    /** {@code scaleAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer scaleAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        double _sx = s.getDouble(sOffset);
        double _sy = s.getDouble(sOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        double _t2 = pivot.getDouble(pivotOffset) * (1 - _sx);
        double _t3 = pivot.getDouble(pivotOffset + 8) * (1 - _sy);
        dest.putDouble(destOffset, _sx * _self00);
        dest.putDouble(destOffset + 8, _sx * _self10);
        dest.putDouble(destOffset + 16, _sx * _self20);
        dest.putDouble(destOffset + 24, _sy * _self01);
        dest.putDouble(destOffset + 32, _sy * _self11);
        dest.putDouble(destOffset + 40, _sy * _self21);
        dest.putDouble(destOffset + 48, _self00 * _t2 + (_self01 * _t3 + _self02));
        dest.putDouble(destOffset + 56, _self10 * _t2 + (_self11 * _t3 + _self12));
        dest.putDouble(destOffset + 64, _self20 * _t2 + (_self21 * _t3 + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer translate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer translate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22)));
        return dest;
    }

    /** {@code translate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer translate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self00 * vX + (_self01 * vY + _self02));
        dest.putDouble(destOffset + 56, _self10 * vX + (_self11 * vY + _self12));
        dest.putDouble(destOffset + 64, _self20 * vX + (_self21 * vY + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer translate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.translate_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer translate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
        dest.putDouble(destOffset + 56, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
        dest.putDouble(destOffset + 64, java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22)));
        return dest;
    }

    /** {@code translate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer translate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self00);
        dest.putDouble(destOffset + 8, _self10);
        dest.putDouble(destOffset + 16, _self20);
        dest.putDouble(destOffset + 24, _self01);
        dest.putDouble(destOffset + 32, _self11);
        dest.putDouble(destOffset + 40, _self21);
        dest.putDouble(destOffset + 48, _self00 * _vx + (_self01 * _vy + _self02));
        dest.putDouble(destOffset + 56, _self10 * _vx + (_self11 * _vy + _self12));
        dest.putDouble(destOffset + 64, _self20 * _vx + (_self21 * _vy + _self22));
        return dest;
    }

    public static java.nio.ByteBuffer unproject_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.ByteBuffer unproject_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_api_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - src.getDouble(srcOffset + 48);
        double _t17 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - src.getDouble(srcOffset + 56);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest.putDouble(destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.putDouble(destOffset + 8, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer unproject_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _t16 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - src.getDouble(srcOffset + 48);
        double _t17 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - src.getDouble(srcOffset + 56);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.putDouble(destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.putDouble(destOffset + 8, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.nio.ByteBuffer unproject_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _winCoordsBase = UnsafeOpsHolder.U.getLong(winCoords, UnsafeCopy.BB_ADDRESS_OFFSET) + winCoordsOffset;
        long _viewportBase = UnsafeOpsHolder.U.getLong(viewport, UnsafeCopy.BB_ADDRESS_OFFSET) + viewportOffset;
        Double3x3OpsKernelsAddress.unproject_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.nio.ByteBuffer unproject_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_api_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _viewportz = viewport.getDouble(viewportOffset + 16);
        double _viewportw = viewport.getDouble(viewportOffset + 24);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _t5 = -(_self01 * _self10);
        double _t16 = java.lang.Math.fma(2.0, winCoords.getDouble(winCoordsOffset) - viewport.getDouble(viewportOffset), -_viewportz) / _viewportz - src.getDouble(srcOffset + 48);
        double _t17 = java.lang.Math.fma(2.0, winCoords.getDouble(winCoordsOffset + 8) - viewport.getDouble(viewportOffset + 8), -_viewportw) / _viewportw - src.getDouble(srcOffset + 56);
        double _t20 = -(_self01 * _t17);
        double _t21 = -(_self10 * _t16);
        double _t22_inv = 1.0 / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest.putDouble(destOffset, (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv);
        dest.putDouble(destOffset + 8, (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv);
        return dest;
    }

    /** {@code unproject_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer unproject_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        double _viewportz = viewport.getDouble(viewportOffset + 16);
        double _viewportw = viewport.getDouble(viewportOffset + 24);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _t16 = (2.0 * (winCoords.getDouble(winCoordsOffset) - viewport.getDouble(viewportOffset)) - _viewportz) / _viewportz - src.getDouble(srcOffset + 48);
        double _t17 = (2.0 * (winCoords.getDouble(winCoordsOffset + 8) - viewport.getDouble(viewportOffset + 8)) - _viewportw) / _viewportw - src.getDouble(srcOffset + 56);
        double _t22_inv = 1.0 / (_self00 * _self11 - _self01 * _self10);
        dest.putDouble(destOffset, (_self11 * _t16 - _self01 * _t17) * _t22_inv);
        dest.putDouble(destOffset + 8, (_self00 * _t17 - _self10 * _t16) * _t22_inv);
        return dest;
    }

    public static java.nio.ByteBuffer unprojectInv_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return dest;
    }

    public static java.nio.ByteBuffer unprojectInv_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            double _t8 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
            double _t9 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
            dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
            return dest;
        } else {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            double _t8 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
            double _t9 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
            dest.putDouble(destOffset, _self00 * _t8 + (_self01 * _t9 + _self02));
            dest.putDouble(destOffset + 8, _self10 * _t8 + (_self11 * _t9 + _self12));
            return dest;
        }
    }

    public static java.nio.ByteBuffer unprojectInv_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _winCoordsBase = UnsafeOpsHolder.U.getLong(winCoords, UnsafeCopy.BB_ADDRESS_OFFSET) + winCoordsOffset;
        long _viewportBase = UnsafeOpsHolder.U.getLong(viewport, UnsafeCopy.BB_ADDRESS_OFFSET) + viewportOffset;
        Double3x3OpsKernelsAddress.unprojectInv_unsafe(_destBase, _srcBase, _winCoordsBase, _viewportBase);
        return dest;
    }

    public static java.nio.ByteBuffer unprojectInv_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_api_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _viewportz = viewport.getDouble(viewportOffset + 16);
        double _viewportw = viewport.getDouble(viewportOffset + 24);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t8 = java.lang.Math.fma(2.0, winCoords.getDouble(winCoordsOffset) - viewport.getDouble(viewportOffset), -_viewportz) / _viewportz;
        double _t9 = java.lang.Math.fma(2.0, winCoords.getDouble(winCoordsOffset + 8) - viewport.getDouble(viewportOffset + 8), -_viewportw) / _viewportw;
        dest.putDouble(destOffset, java.lang.Math.fma(_self00, _t8, java.lang.Math.fma(_self01, _t9, _self02)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12)));
        return dest;
    }

    /** {@code unprojectInv_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer unprojectInv_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        double _viewportz = viewport.getDouble(viewportOffset + 16);
        double _viewportw = viewport.getDouble(viewportOffset + 24);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _t8 = (2.0 * (winCoords.getDouble(winCoordsOffset) - viewport.getDouble(viewportOffset)) - _viewportz) / _viewportz;
        double _t9 = (2.0 * (winCoords.getDouble(winCoordsOffset + 8) - viewport.getDouble(viewportOffset + 8)) - _viewportw) / _viewportw;
        dest.putDouble(destOffset, _self00 * _t8 + (_self01 * _t9 + _self02));
        dest.putDouble(destOffset + 8, _self10 * _t8 + (_self11 * _t9 + _self12));
        return dest;
    }

    public static java.nio.ByteBuffer mulVec3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY, double vZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, vX, vY, vZ);
        return dest;
    }

    public static java.nio.ByteBuffer mulVec3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY, double vZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_api_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, vZ, java.lang.Math.fma(_self00, vX, _self01 * vY)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, vZ, java.lang.Math.fma(_self20, vX, _self21 * vY)));
        return dest;
    }

    /** {@code mulVec3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mulVec3_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY, double vZ) {
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self02 * vZ + (_self00 * vX + _self01 * vY));
        dest.putDouble(destOffset + 8, _self12 * vZ + (_self10 * vX + _self11 * vY));
        dest.putDouble(destOffset + 16, _self22 * vZ + (_self20 * vX + _self21 * vY));
        return dest;
    }

    public static java.nio.ByteBuffer mulVec3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.mulVec3_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer mulVec3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_api_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _vz = v.getDouble(vOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, java.lang.Math.fma(_self02, _vz, java.lang.Math.fma(_self00, _vx, _self01 * _vy)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_self22, _vz, java.lang.Math.fma(_self20, _vx, _self21 * _vy)));
        return dest;
    }

    /** {@code mulVec3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer mulVec3_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _vz = v.getDouble(vOffset + 16);
        double _self00 = src.getDouble(srcOffset);
        double _self10 = src.getDouble(srcOffset + 8);
        double _self20 = src.getDouble(srcOffset + 16);
        double _self01 = src.getDouble(srcOffset + 24);
        double _self11 = src.getDouble(srcOffset + 32);
        double _self21 = src.getDouble(srcOffset + 40);
        double _self02 = src.getDouble(srcOffset + 48);
        double _self12 = src.getDouble(srcOffset + 56);
        double _self22 = src.getDouble(srcOffset + 64);
        dest.putDouble(destOffset, _self02 * _vz + (_self00 * _vx + _self01 * _vy));
        dest.putDouble(destOffset + 8, _self12 * _vz + (_self10 * _vx + _self11 * _vy));
        dest.putDouble(destOffset + 16, _self22 * _vz + (_self20 * _vx + _self21 * _vy));
        return dest;
    }

    public static java.nio.ByteBuffer transformDirection_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer transformDirection_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            dest.putDouble(destOffset, java.lang.Math.fma(_self00, vX, _self01 * vY));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, vX, _self11 * vY));
            return dest;
        } else {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            dest.putDouble(destOffset, _self00 * vX + _self01 * vY);
            dest.putDouble(destOffset + 8, _self10 * vX + _self11 * vY);
            return dest;
        }
    }

    public static java.nio.ByteBuffer transformDirection_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.transformDirection_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer transformDirection_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            dest.putDouble(destOffset, java.lang.Math.fma(_self00, _vx, _self01 * _vy));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
            return dest;
        } else {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            dest.putDouble(destOffset, _self00 * _vx + _self01 * _vy);
            dest.putDouble(destOffset + 8, _self10 * _vx + _self11 * _vy);
            return dest;
        }
    }

    public static java.nio.ByteBuffer transformPosition_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, vX, vY);
        return dest;
    }

    public static java.nio.ByteBuffer transformPosition_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double vX, double vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            dest.putDouble(destOffset, java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12)));
            return dest;
        } else {
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            dest.putDouble(destOffset, _self00 * vX + (_self01 * vY + _self02));
            dest.putDouble(destOffset + 8, _self10 * vX + (_self11 * vY + _self12));
            return dest;
        }
    }

    public static java.nio.ByteBuffer transformPosition_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3x3OpsKernelsAddress.transformPosition_unsafe(_destBase, _srcBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer transformPosition_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            dest.putDouble(destOffset, java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12)));
            return dest;
        } else {
            double _vx = v.getDouble(vOffset);
            double _vy = v.getDouble(vOffset + 8);
            double _self00 = src.getDouble(srcOffset);
            double _self10 = src.getDouble(srcOffset + 8);
            double _self01 = src.getDouble(srcOffset + 24);
            double _self11 = src.getDouble(srcOffset + 32);
            double _self02 = src.getDouble(srcOffset + 48);
            double _self12 = src.getDouble(srcOffset + 56);
            dest.putDouble(destOffset, _self00 * _vx + (_self01 * _vy + _self02));
            dest.putDouble(destOffset + 8, _self10 * _vx + (_self11 * _vy + _self12));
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
