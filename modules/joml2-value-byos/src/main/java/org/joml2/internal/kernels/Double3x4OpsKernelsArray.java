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
 * Scalar/Unsafe kernel leaves of {@link Double3x4Ops} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3x4Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3x4OpsKernelsArray {
    private Double3x4OpsKernelsArray() {}

    public static double[] invNegativeX_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeX_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self10, _self11, _self12);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self10 * _t0;
        double _t9 = _self21 * _t1;
        double _t10 = _self11 * _t0;
        double _t11 = _self20 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self12 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invNegativeX_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invNegativeX_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self10, _self11, _self12);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self10 * _t0;
        double _t9 = _self21 * _t1;
        double _t10 = _self11 * _t0;
        double _t11 = _self20 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self12 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] invNegativeY_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeY_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self01 * _t0;
        double _t9 = _self20 * _t1;
        double _t10 = _self00 * _t0;
        double _t11 = _self21 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self02 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invNegativeY_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invNegativeY_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self01 * _t0;
        double _t9 = _self20 * _t1;
        double _t10 = _self00 * _t0;
        double _t11 = _self21 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self02 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] invNegativeZ_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeZ_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t8 = _self00 * _t0;
        double _t9 = _self11 * _t1;
        double _t10 = _self01 * _t0;
        double _t11 = _self10 * _t1;
        double _t12 = _self12 * _t1;
        double _t13 = _self02 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invNegativeZ_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invNegativeZ_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t8 = _self00 * _t0;
        double _t9 = _self11 * _t1;
        double _t10 = _self01 * _t0;
        double _t11 = _self10 * _t1;
        double _t12 = _self12 * _t1;
        double _t13 = _self02 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] invPositiveX_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveX_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self10, _self11, _self12);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self10 * _t0;
        double _t9 = _self21 * _t1;
        double _t10 = _self11 * _t0;
        double _t11 = _self20 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self12 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invPositiveX_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invPositiveX_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self10, _self11, _self12);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self10 * _t0;
        double _t9 = _self21 * _t1;
        double _t10 = _self11 * _t0;
        double _t11 = _self20 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self12 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] invPositiveY_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveY_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self01 * _t0;
        double _t9 = _self20 * _t1;
        double _t10 = _self00 * _t0;
        double _t11 = _self21 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self02 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t28 * _t32;
            dest[destOffset + 1] = _t27 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invPositiveY_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invPositiveY_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self20, _self21, _self22);
        double _t8 = _self01 * _t0;
        double _t9 = _self20 * _t1;
        double _t10 = _self00 * _t0;
        double _t11 = _self21 * _t1;
        double _t12 = _self22 * _t1;
        double _t13 = _self02 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t28 * _t32;
            dest[destOffset + 1] = _t27 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] invPositiveZ_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveZ_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t8 = _self00 * _t0;
        double _t9 = _self11 * _t1;
        double _t10 = _self01 * _t0;
        double _t11 = _self10 * _t1;
        double _t12 = _self12 * _t1;
        double _t13 = _self02 * _t0;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        double _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        double _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /** {@code invPositiveZ_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invPositiveZ_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t8 = _self00 * _t0;
        double _t9 = _self11 * _t1;
        double _t10 = _self01 * _t0;
        double _t11 = _self10 * _t1;
        double _t12 = _self12 * _t1;
        double _t13 = _self02 * _t0;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t10 * _t12 - _t13 * _t9;
        double _t28 = _t13 * _t11 - _t8 * _t12;
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double determinant_degenerate(double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        return detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static double[] invert_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invert_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t2 = unitScale(_self20, _self21, _self22);
        double _t15 = _self11 * _t1;
        double _t16 = _self12 * _t1;
        double _t17 = _self21 * _t2;
        double _t18 = _self22 * _t2;
        double _t19 = _self00 * _t0;
        double _t20 = _self01 * _t0;
        double _t21 = _self02 * _t0;
        double _t22 = _self10 * _t1;
        double _t23 = _self20 * _t2;
        return invert_degenerate_sa19c02d6_1_fma(dest, destOffset, _t0, _t1, _t2, _t15, _t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _self23 * _t2, _self03 * _t0, _self13 * _t1, detCold(_t15, _t16, _t17, _t18), detCold(_t20, _t21, _t17, _t18), detCold(_t20, _t21, _t15, _t16), detCold(_t22, _t16, _t23, _t18), detCold(_t19, _t21, _t23, _t18));
    }

    /** {@code invert_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invert_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = unitScale(_self00, _self01, _self02);
        double _t1 = unitScale(_self10, _self11, _self12);
        double _t2 = unitScale(_self20, _self21, _self22);
        double _t15 = _self11 * _t1;
        double _t16 = _self12 * _t1;
        double _t17 = _self21 * _t2;
        double _t18 = _self22 * _t2;
        double _t19 = _self00 * _t0;
        double _t20 = _self01 * _t0;
        double _t21 = _self02 * _t0;
        double _t22 = _self10 * _t1;
        double _t23 = _self20 * _t2;
        return invert_degenerate_sa19c02d6_1_mulAdd(dest, destOffset, _t0, _t1, _t2, _t15, _t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _self23 * _t2, _self03 * _t0, _self13 * _t1, detCold(_t15, _t16, _t17, _t18), detCold(_t20, _t21, _t17, _t18), detCold(_t20, _t21, _t15, _t16), detCold(_t22, _t16, _t23, _t18), detCold(_t19, _t21, _t23, _t18));
    }

    /** Piece 2 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invert_degenerate_sa19c02d6_1_fma(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31) {
        double _t32 = detCold(_t19, _t21, _t22, _t16);
        double _t33 = detCold(_t22, _t15, _t23, _t17);
        double _t34 = detCold(_t19, _t20, _t23, _t17);
        double _t35 = detCold(_t19, _t20, _t22, _t15);
        double _t36_inv = 1.0 / detCold(_t19, _t20, _t21, _t22, _t15, _t16, _t23, _t17, _t18);
        double _sp2 = _t2 * _t36_inv;
        double _sp1 = _t1 * _t36_inv;
        double _sp0 = _t0 * _t36_inv;
        dest[destOffset] = _sp0 * _t27;
        dest[destOffset + 1] = -_sp1 * _t28;
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = java.lang.Math.fma(_t24, _t29, java.lang.Math.fma(_t25, _t27, -_t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t24, _t32, java.lang.Math.fma(-_t26, _t31, _t25 * _t30)) * _t36_inv;
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -_sp1 * _t34;
        dest[destOffset + 10] = _sp2 * _t35;
        dest[destOffset + 11] = java.lang.Math.fma(_t24, _t35, java.lang.Math.fma(_t25, _t33, -_t26 * _t34)) * -_t36_inv;
        return dest;
    }

    /** Piece 2 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invert_degenerate_sa19c02d6_1_mulAdd(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31) {
        double _t32 = detCold(_t19, _t21, _t22, _t16);
        double _t33 = detCold(_t22, _t15, _t23, _t17);
        double _t34 = detCold(_t19, _t20, _t23, _t17);
        double _t35 = detCold(_t19, _t20, _t22, _t15);
        double _t36_inv = 1.0 / detCold(_t19, _t20, _t21, _t22, _t15, _t16, _t23, _t17, _t18);
        double _sp2 = _t2 * _t36_inv;
        double _sp1 = _t1 * _t36_inv;
        double _sp0 = _t0 * _t36_inv;
        dest[destOffset] = _sp0 * _t27;
        dest[destOffset + 1] = -_sp1 * _t28;
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = (_t24 * _t29 + (_t25 * _t27 - _t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = (_t24 * _t32 + (_t25 * _t30 - _t26 * _t31)) * _t36_inv;
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -_sp1 * _t34;
        dest[destOffset + 10] = _sp2 * _t35;
        dest[destOffset + 11] = (_t24 * _t35 + (_t25 * _t33 - _t26 * _t34)) * -_t36_inv;
        return dest;
    }

    public static double[] invertProduct_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _other00 = other[otherOffset];
        double _other01 = other[otherOffset + 1];
        double _other02 = other[otherOffset + 2];
        double _other10 = other[otherOffset + 4];
        double _other11 = other[otherOffset + 5];
        double _other12 = other[otherOffset + 6];
        double _other20 = other[otherOffset + 8];
        double _other21 = other[otherOffset + 9];
        double _other22 = other[otherOffset + 10];
        return invertProduct_degenerate_s13d521b0_1_fma(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _other00, _other01, _other02, other[otherOffset + 3], _other10, _other11, _other12, other[otherOffset + 7], _other20, _other21, _other22, other[otherOffset + 11], unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12), unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22));
    }

    /** {@code invertProduct_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] invertProduct_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _other00 = other[otherOffset];
        double _other01 = other[otherOffset + 1];
        double _other02 = other[otherOffset + 2];
        double _other10 = other[otherOffset + 4];
        double _other11 = other[otherOffset + 5];
        double _other12 = other[otherOffset + 6];
        double _other20 = other[otherOffset + 8];
        double _other21 = other[otherOffset + 9];
        double _other22 = other[otherOffset + 10];
        return invertProduct_degenerate_s13d521b0_1_mulAdd(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _other00, _other01, _other02, other[otherOffset + 3], _other10, _other11, _other12, other[otherOffset + 7], _other20, _other21, _other22, other[otherOffset + 11], unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12), unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other01, double _other02, double _other03, double _other10, double _other11, double _other12, double _other13, double _other20, double _other21, double _other22, double _other23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5) {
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
        return invertProduct_degenerate_s13d521b0_2_fma(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79);
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other01, double _other02, double _other03, double _other10, double _other11, double _other12, double _other13, double _other20, double _other21, double _other22, double _other23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5) {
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
        return invertProduct_degenerate_s13d521b0_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv, _t0 * detCold(_t24, _t25, _t26, _t27) / _t78, _t3 * detCold(_t33, _t34, _t35, _t36) / _t79);
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_fma(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _other03, double _other13, double _other23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99) {
        return invertProduct_degenerate_s13d521b0_3_fma(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t98, _t99, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _other03, double _other13, double _other23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t78, double _t78_inv, double _sp0, double _t79, double _t79_inv, double _sp1, double _t98, double _t99) {
        return invertProduct_degenerate_s13d521b0_3_mulAdd(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t98, _t99, _t1 * detCold(_t26, _t27, _t31, _t32) / _t78, _t3 * detCold(_t34, _t40, _t36, _t41) / _t79, _t4 * detCold(_t37, _t39, _t35, _t41) / _t79, _t5 * detCold(_t37, _t38, _t33, _t34) / _t79, _t5 * detCold(_t38, _t39, _t34, _t40) / _t79, _t2 * detCold(_t28, _t25, _t30, _t32) / _t78, _t0 * detCold(_t28, _t24, _t29, _t26) / _t78, _t1 * detCold(_t29, _t26, _t30, _t31) / _t78, -(_sp0 * detCold(_t24, _t25, _t31, _t32)), -(_t3 * detCold(_t33, _t40, _t35, _t41) * _t79_inv), -(_sp1 * detCold(_t37, _t38, _t35, _t36)), -(_sp1 * detCold(_t38, _t39, _t36, _t41)), -(_t5 * detCold(_t37, _t39, _t33, _t40) * _t79_inv), -(_t0 * detCold(_t28, _t25, _t29, _t27) * _t78_inv), -(_t1 * detCold(_t29, _t27, _t30, _t32) * _t78_inv), -(_sp0 * detCold(_t28, _t24, _t30, _t31)));
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_3_fma(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _other03, double _other13, double _other23, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        double _t135 = -java.lang.Math.fma(_self03, _t99, java.lang.Math.fma(_self13, _t118, java.lang.Math.fma(_self23, _t107, _other23)));
        double _t136 = -java.lang.Math.fma(_self03, _t103, java.lang.Math.fma(_self13, _t119, java.lang.Math.fma(_self23, _t109, _other03)));
        double _t138 = -java.lang.Math.fma(_self03, _t117, java.lang.Math.fma(_self13, _t105, java.lang.Math.fma(_self23, _t120, _other13)));
        dest[destOffset] = java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103));
        dest[destOffset + 1] = java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102));
        dest[destOffset + 2] = java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109));
        dest[destOffset + 3] = java.lang.Math.fma(_t135, _t98, java.lang.Math.fma(_t136, _t102, _t138 * _t116));
        dest[destOffset + 4] = java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112));
        dest[destOffset + 5] = java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105));
        dest[destOffset + 6] = java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112));
        dest[destOffset + 7] = java.lang.Math.fma(_t135, _t121, java.lang.Math.fma(_t136, _t122, _t138 * _t112));
        return invertProduct_degenerate_s13d521b0_4_fma(dest, destOffset, _t99, _t103, _t105, _t107, _t109, _t113, _t115, _t117, _t118, _t119, _t120, _t123, _t135, _t136, _t138);
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_3_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _other03, double _other13, double _other23, double _t98, double _t99, double _t102, double _t103, double _t105, double _t107, double _t109, double _t112, double _t113, double _t115, double _t116, double _t117, double _t118, double _t119, double _t120, double _t121, double _t122, double _t123) {
        double _t135 = -(_self03 * _t99 + (_self13 * _t118 + (_self23 * _t107 + _other23)));
        double _t136 = -(_self03 * _t103 + (_self13 * _t119 + (_self23 * _t109 + _other03)));
        double _t138 = -(_self03 * _t117 + (_self13 * _t105 + (_self23 * _t120 + _other13)));
        dest[destOffset] = _t98 * _t99 + (_t116 * _t117 + _t102 * _t103);
        dest[destOffset + 1] = _t118 * _t98 + (_t116 * _t105 + _t119 * _t102);
        dest[destOffset + 2] = _t98 * _t107 + (_t116 * _t120 + _t102 * _t109);
        dest[destOffset + 3] = _t135 * _t98 + (_t136 * _t102 + _t138 * _t116);
        dest[destOffset + 4] = _t121 * _t99 + (_t122 * _t103 + _t117 * _t112);
        dest[destOffset + 5] = _t121 * _t118 + (_t122 * _t119 + _t112 * _t105);
        dest[destOffset + 6] = _t121 * _t107 + (_t122 * _t109 + _t120 * _t112);
        dest[destOffset + 7] = _t135 * _t121 + (_t136 * _t122 + _t138 * _t112);
        return invertProduct_degenerate_s13d521b0_4_mulAdd(dest, destOffset, _t99, _t103, _t105, _t107, _t109, _t113, _t115, _t117, _t118, _t119, _t120, _t123, _t135, _t136, _t138);
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_4_fma(double[] dest, int destOffset, double _t99, double _t103, double _t105, double _t107, double _t109, double _t113, double _t115, double _t117, double _t118, double _t119, double _t120, double _t123, double _t135, double _t136, double _t138) {
        dest[destOffset + 8] = java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103));
        dest[destOffset + 9] = java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115));
        dest[destOffset + 10] = java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109));
        dest[destOffset + 11] = java.lang.Math.fma(_t135, _t113, java.lang.Math.fma(_t136, _t115, _t138 * _t123));
        return dest;
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_4_mulAdd(double[] dest, int destOffset, double _t99, double _t103, double _t105, double _t107, double _t109, double _t113, double _t115, double _t117, double _t118, double _t119, double _t120, double _t123, double _t135, double _t136, double _t138) {
        dest[destOffset + 8] = _t113 * _t99 + (_t123 * _t117 + _t115 * _t103);
        dest[destOffset + 9] = _t118 * _t113 + (_t123 * _t105 + _t119 * _t115);
        dest[destOffset + 10] = _t113 * _t107 + (_t123 * _t120 + _t115 * _t109);
        dest[destOffset + 11] = _t135 * _t113 + (_t136 * _t115 + _t138 * _t123);
        return dest;
    }

    public static double[] normal_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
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
        dest[destOffset] = _sp0 * detCold(_t12, _t13, _t14, _t15);
        dest[destOffset + 1] = -_sp1 * detCold(_t17, _t18, _t14, _t15);
        return normal_degenerate_s1987ae41_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _sp1, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] normal_degenerate_s1987ae41_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest[destOffset + 2] = _sp2 * detCold(_t17, _t18, _t12, _t13);
        dest[destOffset + 3] = _sp0 * -detCold(_t19, _t13, _t20, _t15);
        dest[destOffset + 4] = _sp1 * detCold(_t16, _t18, _t20, _t15);
        dest[destOffset + 5] = _sp2 * -detCold(_t16, _t18, _t19, _t13);
        dest[destOffset + 6] = _sp0 * detCold(_t19, _t12, _t20, _t14);
        dest[destOffset + 7] = -_sp1 * detCold(_t16, _t17, _t20, _t14);
        dest[destOffset + 8] = _sp2 * detCold(_t16, _t17, _t19, _t12);
        return dest;
    }

    public static double[] transpose_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] add_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = other[otherOffset + _i] + src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] mul_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = scalar * src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] negate_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = -src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] sub_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = src[srcOffset + _i] - other[otherOffset + _i];
        }
        return dest;
    }

    public static double[] set_scalar(double[] dest, int destOffset, double[] v, int vOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = v[vOffset + _i];
        }
        return dest;
    }

    public static double[] withTranslation_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double tX, double tY, double tZ) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = tX;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = tY;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = tZ;
        return dest;
    }

    public static double[] withTranslation_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] t, int tOffset) {
        double _tx = t[tOffset];
        double _ty = t[tOffset + 1];
        double _tz = t[tOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _tx;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _ty;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _tz;
        return dest;
    }

    public static double[] toRigid_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] toRigid_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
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
            dest[destOffset + 3] = _sp0 * _t170;
            dest[destOffset + 4] = _sp0 * _t189;
            dest[destOffset + 5] = _sp0 * _t190;
            dest[destOffset + 6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t196);
                dest[destOffset + 4] = _sp3 * _t187;
                dest[destOffset + 5] = _sp3 * _t188;
                dest[destOffset + 6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dest[destOffset + 3] = _sp1 * _t187;
                    dest[destOffset + 4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dest[destOffset + 5] = _sp1 * _t172;
                    dest[destOffset + 6] = _sp1 * _t189;
                } else {
                    dest[destOffset + 3] = _sp2 * _t188;
                    dest[destOffset + 4] = _sp2 * _t172;
                    dest[destOffset + 5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dest[destOffset + 6] = _sp2 * _t190;
                }
            }
        }
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        return dest;
    }

    /** {@code toRigid_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] toRigid_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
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
            dest[destOffset + 3] = _sp0 * _t170;
            dest[destOffset + 4] = _sp0 * _t189;
            dest[destOffset + 5] = _sp0 * _t190;
            dest[destOffset + 6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t196);
                dest[destOffset + 4] = _sp3 * _t187;
                dest[destOffset + 5] = _sp3 * _t188;
                dest[destOffset + 6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dest[destOffset + 3] = _sp1 * _t187;
                    dest[destOffset + 4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dest[destOffset + 5] = _sp1 * _t172;
                    dest[destOffset + 6] = _sp1 * _t189;
                } else {
                    dest[destOffset + 3] = _sp2 * _t188;
                    dest[destOffset + 4] = _sp2 * _t172;
                    dest[destOffset + 5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dest[destOffset + 6] = _sp2 * _t190;
                }
            }
        }
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        return dest;
    }

    public static double[] toTransform_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] toTransform_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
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
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dest[destOffset + 4] = _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dest[destOffset + 5] = _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201);
        dest[destOffset + 6] = _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dest[destOffset + 7] = _t184 < 0.0 ? -_t50 : _t50;
        dest[destOffset + 8] = _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    /** {@code toTransform_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] toTransform_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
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
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t197 > 0.0 ? _sp0 * _t173 : _t185 > _t174 ? 0.5 * java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dest[destOffset + 4] = _t197 > 0.0 ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5 * java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dest[destOffset + 5] = _t197 > 0.0 ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5 * java.lang.Math.sqrt(_t201);
        dest[destOffset + 6] = _t197 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dest[destOffset + 7] = _t184 < 0.0 ? -_t50 : _t50;
        dest[destOffset + 8] = _t27 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    public static double[] lerp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 12; _i++) {
                double _eself = src[srcOffset + _i];
                dest[destOffset + _i] = java.lang.Math.fma(t, other[otherOffset + _i] - _eself, _eself);
            }
            return dest;
        } else {
            for (int _i = 0; _i < 12; _i++) {
                double _eself = src[srcOffset + _i];
                dest[destOffset + _i] = t * (other[otherOffset + _i] - _eself) + _eself;
            }
            return dest;
        }
    }

    public static double[] mul_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_scalar_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _right00 = right[rightOffset];
        double _right01 = right[rightOffset + 1];
        double _right02 = right[rightOffset + 2];
        double _right03 = right[rightOffset + 3];
        double _right10 = right[rightOffset + 4];
        double _right11 = right[rightOffset + 5];
        double _right12 = right[rightOffset + 6];
        double _right13 = right[rightOffset + 7];
        double _right20 = right[rightOffset + 8];
        double _right21 = right[rightOffset + 9];
        double _right22 = right[rightOffset + 10];
        double _right23 = right[rightOffset + 11];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = java.lang.Math.fma(_right20, _eself2, java.lang.Math.fma(_right00, _eself0, _right10 * _eself1));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_right21, _eself2, java.lang.Math.fma(_right01, _eself0, _right11 * _eself1));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_right22, _eself2, java.lang.Math.fma(_right02, _eself0, _right12 * _eself1));
            dest[destOffset + _lo + 3] = java.lang.Math.fma(_right03, _eself0, java.lang.Math.fma(_right13, _eself1, java.lang.Math.fma(_right23, _eself2, _eself3)));
        }
        return dest;
    }

    /** {@code mul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] mul_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        double _right00 = right[rightOffset];
        double _right01 = right[rightOffset + 1];
        double _right02 = right[rightOffset + 2];
        double _right03 = right[rightOffset + 3];
        double _right10 = right[rightOffset + 4];
        double _right11 = right[rightOffset + 5];
        double _right12 = right[rightOffset + 6];
        double _right13 = right[rightOffset + 7];
        double _right20 = right[rightOffset + 8];
        double _right21 = right[rightOffset + 9];
        double _right22 = right[rightOffset + 10];
        double _right23 = right[rightOffset + 11];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = _right20 * _eself2 + (_right00 * _eself0 + _right10 * _eself1);
            dest[destOffset + _lo + 1] = _right21 * _eself2 + (_right01 * _eself0 + _right11 * _eself1);
            dest[destOffset + _lo + 2] = _right22 * _eself2 + (_right02 * _eself0 + _right12 * _eself1);
            dest[destOffset + _lo + 3] = _right03 * _eself0 + (_right13 * _eself1 + (_right23 * _eself2 + _eself3));
        }
        return dest;
    }

    public static double[] mulMat2x3_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_scalar_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _right00 = right[rightOffset];
        double _right10 = right[rightOffset + 1];
        double _right01 = right[rightOffset + 2];
        double _right11 = right[rightOffset + 3];
        double _right02 = right[rightOffset + 4];
        double _right12 = right[rightOffset + 5];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = java.lang.Math.fma(_right00, _eself0, _right10 * _eself1);
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_right01, _eself0, _right11 * _eself1);
            dest[destOffset + _lo + 2] = _eself2;
            dest[destOffset + _lo + 3] = java.lang.Math.fma(_right02, _eself0, java.lang.Math.fma(_right12, _eself1, _eself3));
        }
        return dest;
    }

    /** {@code mulMat2x3_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] mulMat2x3_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        double _right00 = right[rightOffset];
        double _right10 = right[rightOffset + 1];
        double _right01 = right[rightOffset + 2];
        double _right11 = right[rightOffset + 3];
        double _right02 = right[rightOffset + 4];
        double _right12 = right[rightOffset + 5];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = _right00 * _eself0 + _right10 * _eself1;
            dest[destOffset + _lo + 1] = _right01 * _eself0 + _right11 * _eself1;
            dest[destOffset + _lo + 2] = _eself2;
            dest[destOffset + _lo + 3] = _right02 * _eself0 + (_right12 * _eself1 + _eself3);
        }
        return dest;
    }

    public static double[] mulMat3x3_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat3x3_scalar_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _right00 = right[rightOffset];
        double _right10 = right[rightOffset + 1];
        double _right20 = right[rightOffset + 2];
        double _right01 = right[rightOffset + 3];
        double _right11 = right[rightOffset + 4];
        double _right21 = right[rightOffset + 5];
        double _right02 = right[rightOffset + 6];
        double _right12 = right[rightOffset + 7];
        double _right22 = right[rightOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = java.lang.Math.fma(_right20, _eself2, java.lang.Math.fma(_right00, _eself0, _right10 * _eself1));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_right21, _eself2, java.lang.Math.fma(_right01, _eself0, _right11 * _eself1));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_right22, _eself2, java.lang.Math.fma(_right02, _eself0, _right12 * _eself1));
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    /** {@code mulMat3x3_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] mulMat3x3_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        double _right00 = right[rightOffset];
        double _right10 = right[rightOffset + 1];
        double _right20 = right[rightOffset + 2];
        double _right01 = right[rightOffset + 3];
        double _right11 = right[rightOffset + 4];
        double _right21 = right[rightOffset + 5];
        double _right02 = right[rightOffset + 6];
        double _right12 = right[rightOffset + 7];
        double _right22 = right[rightOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself0 = src[srcOffset + _lo];
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = _right20 * _eself2 + (_right00 * _eself0 + _right10 * _eself1);
            dest[destOffset + _lo + 1] = _right21 * _eself2 + (_right01 * _eself0 + _right11 * _eself1);
            dest[destOffset + _lo + 2] = _right22 * _eself2 + (_right02 * _eself0 + _right12 * _eself1);
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] mulMat4x4_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat4x4_scalar_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        for (int _l = 0; _l < 4; _l++) {
            int _lo = _l * 4;
            double _eright0 = right[rightOffset + _lo];
            double _eright1 = right[rightOffset + _lo + 1];
            double _eright2 = right[rightOffset + _lo + 2];
            double _eright3 = right[rightOffset + _lo + 3];
            dest[destOffset + _lo] = java.lang.Math.fma(_eright3, _self03, java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01)));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_eright3, _self13, java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11)));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_eright3, _self23, java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21)));
            dest[destOffset + _lo + 3] = _eright3;
        }
        return dest;
    }

    /** {@code mulMat4x4_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] mulMat4x4_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        for (int _l = 0; _l < 4; _l++) {
            int _lo = _l * 4;
            double _eright0 = right[rightOffset + _lo];
            double _eright1 = right[rightOffset + _lo + 1];
            double _eright2 = right[rightOffset + _lo + 2];
            double _eright3 = right[rightOffset + _lo + 3];
            dest[destOffset + _lo] = _eright3 * _self03 + (_eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01));
            dest[destOffset + _lo + 1] = _eright3 * _self13 + (_eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11));
            dest[destOffset + _lo + 2] = _eright3 * _self23 + (_eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21));
            dest[destOffset + _lo + 3] = _eright3;
        }
        return dest;
    }

    public static double[] preMul_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eother0 = other[otherOffset + _lo];
            double _eother1 = other[otherOffset + _lo + 1];
            double _eother2 = other[otherOffset + _lo + 2];
            double _eother3 = other[otherOffset + _lo + 3];
            dest[destOffset + _lo] = java.lang.Math.fma(_eother2, _self20, java.lang.Math.fma(_eother0, _self00, _eother1 * _self10));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_eother2, _self21, java.lang.Math.fma(_eother0, _self01, _eother1 * _self11));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_eother2, _self22, java.lang.Math.fma(_eother0, _self02, _eother1 * _self12));
            dest[destOffset + _lo + 3] = java.lang.Math.fma(_eother0, _self03, java.lang.Math.fma(_eother1, _self13, java.lang.Math.fma(_eother2, _self23, _eother3)));
        }
        return dest;
    }

    /** {@code preMul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMul_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eother0 = other[otherOffset + _lo];
            double _eother1 = other[otherOffset + _lo + 1];
            double _eother2 = other[otherOffset + _lo + 2];
            double _eother3 = other[otherOffset + _lo + 3];
            dest[destOffset + _lo] = _eother2 * _self20 + (_eother0 * _self00 + _eother1 * _self10);
            dest[destOffset + _lo + 1] = _eother2 * _self21 + (_eother0 * _self01 + _eother1 * _self11);
            dest[destOffset + _lo + 2] = _eother2 * _self22 + (_eother0 * _self02 + _eother1 * _self12);
            dest[destOffset + _lo + 3] = _eother0 * _self03 + (_eother1 * _self13 + (_eother2 * _self23 + _eother3));
        }
        return dest;
    }

    public static double[] preMulMat2x2_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x2_scalar_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat2x2_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code preMulMat2x2_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat2x2_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        dest[destOffset] = java.lang.Math.fma(_other00, _self00, _other01 * _self10);
        dest[destOffset + 1] = java.lang.Math.fma(_other00, _self01, _other01 * _self11);
        dest[destOffset + 2] = java.lang.Math.fma(_other00, _self02, _other01 * _self12);
        dest[destOffset + 3] = java.lang.Math.fma(_other00, _self03, _other01 * _self13);
        dest[destOffset + 4] = java.lang.Math.fma(_other10, _self00, _other11 * _self10);
        dest[destOffset + 5] = java.lang.Math.fma(_other10, _self01, _other11 * _self11);
        dest[destOffset + 6] = java.lang.Math.fma(_other10, _self02, _other11 * _self12);
        dest[destOffset + 7] = java.lang.Math.fma(_other10, _self03, _other11 * _self13);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** {@code preMulMat2x2_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat2x2_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        dest[destOffset] = _other00 * _self00 + _other01 * _self10;
        dest[destOffset + 1] = _other00 * _self01 + _other01 * _self11;
        dest[destOffset + 2] = _other00 * _self02 + _other01 * _self12;
        dest[destOffset + 3] = _other00 * _self03 + _other01 * _self13;
        dest[destOffset + 4] = _other10 * _self00 + _other11 * _self10;
        dest[destOffset + 5] = _other10 * _self01 + _other11 * _self11;
        dest[destOffset + 6] = _other10 * _self02 + _other11 * _self12;
        dest[destOffset + 7] = _other10 * _self03 + _other11 * _self13;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] preMulMat2x3_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_scalar_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat2x3_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@code preMulMat2x3_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat2x3_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _other02 = other[otherOffset + 4];
        double _other12 = other[otherOffset + 5];
        dest[destOffset] = java.lang.Math.fma(_other00, _self00, _other01 * _self10);
        dest[destOffset + 1] = java.lang.Math.fma(_other00, _self01, _other01 * _self11);
        dest[destOffset + 2] = java.lang.Math.fma(_other00, _self02, _other01 * _self12);
        dest[destOffset + 3] = java.lang.Math.fma(_other00, _self03, java.lang.Math.fma(_other01, _self13, _other02));
        dest[destOffset + 4] = java.lang.Math.fma(_other10, _self00, _other11 * _self10);
        dest[destOffset + 5] = java.lang.Math.fma(_other10, _self01, _other11 * _self11);
        dest[destOffset + 6] = java.lang.Math.fma(_other10, _self02, _other11 * _self12);
        return preMulMat2x3_scalar_fma_sd14ba55c_1(dest, destOffset, _self03, _self13, _self20, _self21, _self22, _self23, _other10, _other11, _other12);
    }

    /** Piece 2 of {@code preMulMat2x3_scalar_fma}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat2x3_scalar_fma_sd14ba55c_1(double[] dest, int destOffset, double _self03, double _self13, double _self20, double _self21, double _self22, double _self23, double _other10, double _other11, double _other12) {
        dest[destOffset + 7] = java.lang.Math.fma(_other10, _self03, java.lang.Math.fma(_other11, _self13, _other12));
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** {@code preMulMat2x3_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat2x3_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other01 = other[otherOffset + 2];
        double _other11 = other[otherOffset + 3];
        double _other02 = other[otherOffset + 4];
        double _other12 = other[otherOffset + 5];
        dest[destOffset] = _other00 * _self00 + _other01 * _self10;
        dest[destOffset + 1] = _other00 * _self01 + _other01 * _self11;
        dest[destOffset + 2] = _other00 * _self02 + _other01 * _self12;
        dest[destOffset + 3] = _other00 * _self03 + (_other01 * _self13 + _other02);
        dest[destOffset + 4] = _other10 * _self00 + _other11 * _self10;
        dest[destOffset + 5] = _other10 * _self01 + _other11 * _self11;
        dest[destOffset + 6] = _other10 * _self02 + _other11 * _self12;
        dest[destOffset + 7] = _other10 * _self03 + (_other11 * _self13 + _other12);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] preMulMat3x3_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat3x3_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other20 = other[otherOffset + 2];
        double _other01 = other[otherOffset + 3];
        double _other11 = other[otherOffset + 4];
        double _other21 = other[otherOffset + 5];
        double _other02 = other[otherOffset + 6];
        double _other12 = other[otherOffset + 7];
        double _other22 = other[otherOffset + 8];
        dest[destOffset] = java.lang.Math.fma(_other02, _self20, java.lang.Math.fma(_other00, _self00, _other01 * _self10));
        dest[destOffset + 1] = java.lang.Math.fma(_other02, _self21, java.lang.Math.fma(_other00, _self01, _other01 * _self11));
        dest[destOffset + 2] = java.lang.Math.fma(_other02, _self22, java.lang.Math.fma(_other00, _self02, _other01 * _self12));
        return preMulMat3x3_scalar_se8539c5a_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** {@code preMulMat3x3_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat3x3_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other20 = other[otherOffset + 2];
        double _other01 = other[otherOffset + 3];
        double _other11 = other[otherOffset + 4];
        double _other21 = other[otherOffset + 5];
        double _other02 = other[otherOffset + 6];
        double _other12 = other[otherOffset + 7];
        double _other22 = other[otherOffset + 8];
        dest[destOffset] = _other02 * _self20 + (_other00 * _self00 + _other01 * _self10);
        dest[destOffset + 1] = _other02 * _self21 + (_other00 * _self01 + _other01 * _self11);
        dest[destOffset + 2] = _other02 * _self22 + (_other00 * _self02 + _other01 * _self12);
        return preMulMat3x3_scalar_se8539c5a_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22);
    }

    /** Piece 2 of {@code preMulMat3x3_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat3x3_scalar_se8539c5a_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22) {
        dest[destOffset + 3] = java.lang.Math.fma(_other02, _self23, java.lang.Math.fma(_other00, _self03, _other01 * _self13));
        dest[destOffset + 4] = java.lang.Math.fma(_other12, _self20, java.lang.Math.fma(_other10, _self00, _other11 * _self10));
        dest[destOffset + 5] = java.lang.Math.fma(_other12, _self21, java.lang.Math.fma(_other10, _self01, _other11 * _self11));
        dest[destOffset + 6] = java.lang.Math.fma(_other12, _self22, java.lang.Math.fma(_other10, _self02, _other11 * _self12));
        dest[destOffset + 7] = java.lang.Math.fma(_other12, _self23, java.lang.Math.fma(_other10, _self03, _other11 * _self13));
        dest[destOffset + 8] = java.lang.Math.fma(_other22, _self20, java.lang.Math.fma(_other20, _self00, _other21 * _self10));
        dest[destOffset + 9] = java.lang.Math.fma(_other22, _self21, java.lang.Math.fma(_other20, _self01, _other21 * _self11));
        dest[destOffset + 10] = java.lang.Math.fma(_other22, _self22, java.lang.Math.fma(_other20, _self02, _other21 * _self12));
        dest[destOffset + 11] = java.lang.Math.fma(_other22, _self23, java.lang.Math.fma(_other20, _self03, _other21 * _self13));
        return dest;
    }

    /** Piece 2 of {@code preMulMat3x3_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat3x3_scalar_se8539c5a_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21, double _other02, double _other12, double _other22) {
        dest[destOffset + 3] = _other02 * _self23 + (_other00 * _self03 + _other01 * _self13);
        dest[destOffset + 4] = _other12 * _self20 + (_other10 * _self00 + _other11 * _self10);
        dest[destOffset + 5] = _other12 * _self21 + (_other10 * _self01 + _other11 * _self11);
        dest[destOffset + 6] = _other12 * _self22 + (_other10 * _self02 + _other11 * _self12);
        dest[destOffset + 7] = _other12 * _self23 + (_other10 * _self03 + _other11 * _self13);
        dest[destOffset + 8] = _other22 * _self20 + (_other20 * _self00 + _other21 * _self10);
        dest[destOffset + 9] = _other22 * _self21 + (_other20 * _self01 + _other21 * _self11);
        dest[destOffset + 10] = _other22 * _self22 + (_other20 * _self02 + _other21 * _self12);
        dest[destOffset + 11] = _other22 * _self23 + (_other20 * _self03 + _other21 * _self13);
        return dest;
    }

    public static double[] preMulMat4x4_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat4x4_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat4x4_scalar_s94908bf2_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], other[otherOffset], other[otherOffset + 1], other[otherOffset + 2], other[otherOffset + 3], other[otherOffset + 4], other[otherOffset + 5], other[otherOffset + 6], other[otherOffset + 7], other[otherOffset + 8], other[otherOffset + 9], other[otherOffset + 10], other[otherOffset + 11], other[otherOffset + 12], other[otherOffset + 13], other[otherOffset + 14], other[otherOffset + 15]);
    }

    /** {@code preMulMat4x4_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preMulMat4x4_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        return preMulMat4x4_scalar_s94908bf2_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], other[otherOffset], other[otherOffset + 1], other[otherOffset + 2], other[otherOffset + 3], other[otherOffset + 4], other[otherOffset + 5], other[otherOffset + 6], other[otherOffset + 7], other[otherOffset + 8], other[otherOffset + 9], other[otherOffset + 10], other[otherOffset + 11], other[otherOffset + 12], other[otherOffset + 13], other[otherOffset + 14], other[otherOffset + 15]);
    }

    /** Piece 2 of {@code preMulMat4x4_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat4x4_scalar_s94908bf2_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other10, double _other20, double _other30, double _other01, double _other11, double _other21, double _other31, double _other02, double _other12, double _other22, double _other32, double _other03, double _other13, double _other23, double _other33) {
        dest[destOffset] = java.lang.Math.fma(_other02, _self20, java.lang.Math.fma(_other00, _self00, _other01 * _self10));
        dest[destOffset + 1] = java.lang.Math.fma(_other12, _self20, java.lang.Math.fma(_other10, _self00, _other11 * _self10));
        dest[destOffset + 2] = java.lang.Math.fma(_other22, _self20, java.lang.Math.fma(_other20, _self00, _other21 * _self10));
        dest[destOffset + 3] = java.lang.Math.fma(_other32, _self20, java.lang.Math.fma(_other30, _self00, _other31 * _self10));
        dest[destOffset + 4] = java.lang.Math.fma(_other02, _self21, java.lang.Math.fma(_other00, _self01, _other01 * _self11));
        dest[destOffset + 5] = java.lang.Math.fma(_other12, _self21, java.lang.Math.fma(_other10, _self01, _other11 * _self11));
        dest[destOffset + 6] = java.lang.Math.fma(_other22, _self21, java.lang.Math.fma(_other20, _self01, _other21 * _self11));
        dest[destOffset + 7] = java.lang.Math.fma(_other32, _self21, java.lang.Math.fma(_other30, _self01, _other31 * _self11));
        dest[destOffset + 8] = java.lang.Math.fma(_other02, _self22, java.lang.Math.fma(_other00, _self02, _other01 * _self12));
        dest[destOffset + 9] = java.lang.Math.fma(_other12, _self22, java.lang.Math.fma(_other10, _self02, _other11 * _self12));
        return preMulMat4x4_scalar_s94908bf2_2_fma(dest, destOffset, _self02, _self03, _self12, _self13, _self22, _self23, _other00, _other10, _other20, _other30, _other01, _other11, _other21, _other31, _other02, _other12, _other22, _other32, _other03, _other13, _other23, _other33);
    }

    /** Piece 2 of {@code preMulMat4x4_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat4x4_scalar_s94908bf2_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other10, double _other20, double _other30, double _other01, double _other11, double _other21, double _other31, double _other02, double _other12, double _other22, double _other32, double _other03, double _other13, double _other23, double _other33) {
        dest[destOffset] = _other02 * _self20 + (_other00 * _self00 + _other01 * _self10);
        dest[destOffset + 1] = _other12 * _self20 + (_other10 * _self00 + _other11 * _self10);
        dest[destOffset + 2] = _other22 * _self20 + (_other20 * _self00 + _other21 * _self10);
        dest[destOffset + 3] = _other32 * _self20 + (_other30 * _self00 + _other31 * _self10);
        dest[destOffset + 4] = _other02 * _self21 + (_other00 * _self01 + _other01 * _self11);
        dest[destOffset + 5] = _other12 * _self21 + (_other10 * _self01 + _other11 * _self11);
        dest[destOffset + 6] = _other22 * _self21 + (_other20 * _self01 + _other21 * _self11);
        dest[destOffset + 7] = _other32 * _self21 + (_other30 * _self01 + _other31 * _self11);
        dest[destOffset + 8] = _other02 * _self22 + (_other00 * _self02 + _other01 * _self12);
        dest[destOffset + 9] = _other12 * _self22 + (_other10 * _self02 + _other11 * _self12);
        return preMulMat4x4_scalar_s94908bf2_2_mulAdd(dest, destOffset, _self02, _self03, _self12, _self13, _self22, _self23, _other00, _other10, _other20, _other30, _other01, _other11, _other21, _other31, _other02, _other12, _other22, _other32, _other03, _other13, _other23, _other33);
    }

    /** Piece 3 of {@code preMulMat4x4_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat4x4_scalar_s94908bf2_2_fma(double[] dest, int destOffset, double _self02, double _self03, double _self12, double _self13, double _self22, double _self23, double _other00, double _other10, double _other20, double _other30, double _other01, double _other11, double _other21, double _other31, double _other02, double _other12, double _other22, double _other32, double _other03, double _other13, double _other23, double _other33) {
        dest[destOffset + 10] = java.lang.Math.fma(_other22, _self22, java.lang.Math.fma(_other20, _self02, _other21 * _self12));
        dest[destOffset + 11] = java.lang.Math.fma(_other32, _self22, java.lang.Math.fma(_other30, _self02, _other31 * _self12));
        dest[destOffset + 12] = java.lang.Math.fma(_other00, _self03, java.lang.Math.fma(_other01, _self13, java.lang.Math.fma(_other02, _self23, _other03)));
        dest[destOffset + 13] = java.lang.Math.fma(_other10, _self03, java.lang.Math.fma(_other11, _self13, java.lang.Math.fma(_other12, _self23, _other13)));
        dest[destOffset + 14] = java.lang.Math.fma(_other20, _self03, java.lang.Math.fma(_other21, _self13, java.lang.Math.fma(_other22, _self23, _other23)));
        dest[destOffset + 15] = java.lang.Math.fma(_other30, _self03, java.lang.Math.fma(_other31, _self13, java.lang.Math.fma(_other32, _self23, _other33)));
        return dest;
    }

    /** Piece 3 of {@code preMulMat4x4_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preMulMat4x4_scalar_s94908bf2_2_mulAdd(double[] dest, int destOffset, double _self02, double _self03, double _self12, double _self13, double _self22, double _self23, double _other00, double _other10, double _other20, double _other30, double _other01, double _other11, double _other21, double _other31, double _other02, double _other12, double _other22, double _other32, double _other03, double _other13, double _other23, double _other33) {
        dest[destOffset + 10] = _other22 * _self22 + (_other20 * _self02 + _other21 * _self12);
        dest[destOffset + 11] = _other32 * _self22 + (_other30 * _self02 + _other31 * _self12);
        dest[destOffset + 12] = _other00 * _self03 + (_other01 * _self13 + (_other02 * _self23 + _other03));
        dest[destOffset + 13] = _other10 * _self03 + (_other11 * _self13 + (_other12 * _self23 + _other13));
        dest[destOffset + 14] = _other20 * _self03 + (_other21 * _self13 + (_other22 * _self23 + _other23));
        dest[destOffset + 15] = _other30 * _self03 + (_other31 * _self13 + (_other32 * _self23 + _other33));
        return dest;
    }

    public static double[] addScaled_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 12; _i++) {
                dest[destOffset + _i] = java.lang.Math.fma(weight, other[otherOffset + _i], src[srcOffset + _i]);
            }
            return dest;
        } else {
            for (int _i = 0; _i < 12; _i++) {
                dest[destOffset + _i] = weight * other[otherOffset + _i] + src[srcOffset + _i];
            }
            return dest;
        }
    }

    public static double[] composeTRSMul_scalar(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return composeTRSMul_scalar_mulAdd(dest, destOffset, m, mOffset, translationX, translationY, translationZ, rotationX, rotationY, rotationZ, rotationW, scaleX, scaleY, scaleZ);
        double _t0 = scaleZ + scaleZ;
        double _t1 = scaleX + scaleX;
        double _t2 = scaleY + scaleY;
        double _t3 = rotationY * rotationW;
        double _t4 = rotationZ * rotationZ;
        double _t5 = rotationZ * rotationW;
        double _t6 = rotationX * rotationW;
        return composeTRSMul_scalar_s68e9003e_1_fma(dest, destOffset, translationX, translationY, translationZ, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], java.lang.Math.fma(rotationX, rotationZ, _t3) * _t0, java.lang.Math.fma(rotationX, rotationY, _t5) * _t1, java.lang.Math.fma(rotationY, rotationZ, _t6) * _t2, java.lang.Math.fma(rotationX, rotationY, -_t5) * _t2, java.lang.Math.fma(rotationY, rotationZ, -_t6) * _t0, java.lang.Math.fma(rotationX, rotationZ, -_t3) * _t1, java.lang.Math.fma(-java.lang.Math.fma(rotationY, rotationY, _t4), _t1, scaleX), java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, _t4), _t2, scaleY), java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, rotationY * rotationY), _t0, scaleZ));
    }

    /** {@code composeTRSMul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] composeTRSMul_scalar_mulAdd(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        double _t0 = scaleZ + scaleZ;
        double _t1 = scaleX + scaleX;
        double _t2 = scaleY + scaleY;
        double _t3 = rotationY * rotationW;
        double _t4 = rotationZ * rotationZ;
        double _t5 = rotationZ * rotationW;
        double _t6 = rotationX * rotationW;
        return composeTRSMul_scalar_s68e9003e_1_mulAdd(dest, destOffset, translationX, translationY, translationZ, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], (rotationX * rotationZ + _t3) * _t0, (rotationX * rotationY + _t5) * _t1, (rotationY * rotationZ + _t6) * _t2, (rotationX * rotationY - _t5) * _t2, (rotationY * rotationZ - _t6) * _t0, (rotationX * rotationZ - _t3) * _t1, scaleX - (rotationY * rotationY + _t4) * _t1, scaleY - (rotationX * rotationX + _t4) * _t2, scaleZ - (rotationX * rotationX + rotationY * rotationY) * _t0);
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_s68e9003e_1_fma(double[] dest, int destOffset, double translationX, double translationY, double translationZ, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28) {
        dest[destOffset] = java.lang.Math.fma(_m20, _t20, java.lang.Math.fma(_m00, _t26, _m10 * _t23));
        dest[destOffset + 1] = java.lang.Math.fma(_m21, _t20, java.lang.Math.fma(_m01, _t26, _m11 * _t23));
        dest[destOffset + 2] = java.lang.Math.fma(_m22, _t20, java.lang.Math.fma(_m02, _t26, _m12 * _t23));
        dest[destOffset + 3] = java.lang.Math.fma(_m03, _t26, java.lang.Math.fma(_m13, _t23, java.lang.Math.fma(_m23, _t20, translationX)));
        dest[destOffset + 4] = java.lang.Math.fma(_m20, _t24, java.lang.Math.fma(_m00, _t21, _m10 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_m21, _t24, java.lang.Math.fma(_m01, _t21, _m11 * _t27));
        dest[destOffset + 6] = java.lang.Math.fma(_m22, _t24, java.lang.Math.fma(_m02, _t21, _m12 * _t27));
        dest[destOffset + 7] = java.lang.Math.fma(_m03, _t21, java.lang.Math.fma(_m13, _t27, java.lang.Math.fma(_m23, _t24, translationY)));
        dest[destOffset + 8] = java.lang.Math.fma(_m20, _t28, java.lang.Math.fma(_m00, _t25, _m10 * _t22));
        dest[destOffset + 9] = java.lang.Math.fma(_m21, _t28, java.lang.Math.fma(_m01, _t25, _m11 * _t22));
        dest[destOffset + 10] = java.lang.Math.fma(_m22, _t28, java.lang.Math.fma(_m02, _t25, _m12 * _t22));
        dest[destOffset + 11] = java.lang.Math.fma(_m03, _t25, java.lang.Math.fma(_m13, _t22, java.lang.Math.fma(_m23, _t28, translationZ)));
        return dest;
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_s68e9003e_1_mulAdd(double[] dest, int destOffset, double translationX, double translationY, double translationZ, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26, double _t27, double _t28) {
        dest[destOffset] = _m20 * _t20 + (_m00 * _t26 + _m10 * _t23);
        dest[destOffset + 1] = _m21 * _t20 + (_m01 * _t26 + _m11 * _t23);
        dest[destOffset + 2] = _m22 * _t20 + (_m02 * _t26 + _m12 * _t23);
        dest[destOffset + 3] = _m03 * _t26 + (_m13 * _t23 + (_m23 * _t20 + translationX));
        dest[destOffset + 4] = _m20 * _t24 + (_m00 * _t21 + _m10 * _t27);
        dest[destOffset + 5] = _m21 * _t24 + (_m01 * _t21 + _m11 * _t27);
        dest[destOffset + 6] = _m22 * _t24 + (_m02 * _t21 + _m12 * _t27);
        dest[destOffset + 7] = _m03 * _t21 + (_m13 * _t27 + (_m23 * _t24 + translationY));
        dest[destOffset + 8] = _m20 * _t28 + (_m00 * _t25 + _m10 * _t22);
        dest[destOffset + 9] = _m21 * _t28 + (_m01 * _t25 + _m11 * _t22);
        dest[destOffset + 10] = _m22 * _t28 + (_m02 * _t25 + _m12 * _t22);
        dest[destOffset + 11] = _m03 * _t25 + (_m13 * _t22 + (_m23 * _t28 + translationZ));
        return dest;
    }

    public static double[] composeTRSMul_scalar(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return composeTRSMul_scalar_mulAdd(dest, destOffset, translation, translationOffset, rotation, rotationOffset, scale, scaleOffset, m, mOffset);
        double _rotationx = rotation[rotationOffset];
        double _rotationy = rotation[rotationOffset + 1];
        double _rotationz = rotation[rotationOffset + 2];
        double _rotationw = rotation[rotationOffset + 3];
        double _scalex = scale[scaleOffset];
        double _scaley = scale[scaleOffset + 1];
        double _scalez = scale[scaleOffset + 2];
        double _t0 = _scalez + _scalez;
        double _t1 = _scalex + _scalex;
        double _t2 = _scaley + _scaley;
        double _t3 = _rotationy * _rotationw;
        double _t5 = _rotationz * _rotationw;
        double _t6 = _rotationx * _rotationw;
        return composeTRSMul_scalar_sa5f27970_1_fma(dest, destOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], _rotationx, _rotationy, _rotationz, _scalex, _scaley, _scalez, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], _t0, _t1, _t2, _t3, _rotationz * _rotationz, _t5, _t6, java.lang.Math.fma(_rotationx, _rotationz, _t3) * _t0, java.lang.Math.fma(_rotationx, _rotationy, _t5) * _t1, java.lang.Math.fma(_rotationy, _rotationz, _t6) * _t2);
    }

    /** {@code composeTRSMul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] composeTRSMul_scalar_mulAdd(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        double _rotationx = rotation[rotationOffset];
        double _rotationy = rotation[rotationOffset + 1];
        double _rotationz = rotation[rotationOffset + 2];
        double _rotationw = rotation[rotationOffset + 3];
        double _scalex = scale[scaleOffset];
        double _scaley = scale[scaleOffset + 1];
        double _scalez = scale[scaleOffset + 2];
        double _t0 = _scalez + _scalez;
        double _t1 = _scalex + _scalex;
        double _t2 = _scaley + _scaley;
        double _t3 = _rotationy * _rotationw;
        double _t5 = _rotationz * _rotationw;
        double _t6 = _rotationx * _rotationw;
        return composeTRSMul_scalar_sa5f27970_1_mulAdd(dest, destOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], _rotationx, _rotationy, _rotationz, _scalex, _scaley, _scalez, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], _t0, _t1, _t2, _t3, _rotationz * _rotationz, _t5, _t6, (_rotationx * _rotationz + _t3) * _t0, (_rotationx * _rotationy + _t5) * _t1, (_rotationy * _rotationz + _t6) * _t2);
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_1_fma(double[] dest, int destOffset, double _translationx, double _translationy, double _translationz, double _rotationx, double _rotationy, double _rotationz, double _scalex, double _scaley, double _scalez, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t20, double _t21, double _t22) {
        double _t23 = java.lang.Math.fma(_rotationx, _rotationy, -_t5) * _t2;
        double _t24 = java.lang.Math.fma(_rotationy, _rotationz, -_t6) * _t0;
        double _t26 = java.lang.Math.fma(-java.lang.Math.fma(_rotationy, _rotationy, _t4), _t1, _scalex);
        double _t27 = java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _t4), _t2, _scaley);
        dest[destOffset] = java.lang.Math.fma(_m20, _t20, java.lang.Math.fma(_m00, _t26, _m10 * _t23));
        dest[destOffset + 1] = java.lang.Math.fma(_m21, _t20, java.lang.Math.fma(_m01, _t26, _m11 * _t23));
        dest[destOffset + 2] = java.lang.Math.fma(_m22, _t20, java.lang.Math.fma(_m02, _t26, _m12 * _t23));
        dest[destOffset + 3] = java.lang.Math.fma(_m03, _t26, java.lang.Math.fma(_m13, _t23, java.lang.Math.fma(_m23, _t20, _translationx)));
        dest[destOffset + 4] = java.lang.Math.fma(_m20, _t24, java.lang.Math.fma(_m00, _t21, _m10 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_m21, _t24, java.lang.Math.fma(_m01, _t21, _m11 * _t27));
        return composeTRSMul_scalar_sa5f27970_2_fma(dest, destOffset, _translationy, _translationz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t21, _t22, _t24, java.lang.Math.fma(_rotationx, _rotationz, -_t3) * _t1, _t27, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _rotationy * _rotationy), _t0, _scalez));
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_1_mulAdd(double[] dest, int destOffset, double _translationx, double _translationy, double _translationz, double _rotationx, double _rotationy, double _rotationz, double _scalex, double _scaley, double _scalez, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t20, double _t21, double _t22) {
        double _t23 = (_rotationx * _rotationy - _t5) * _t2;
        double _t24 = (_rotationy * _rotationz - _t6) * _t0;
        double _t26 = _scalex - (_rotationy * _rotationy + _t4) * _t1;
        double _t27 = _scaley - (_rotationx * _rotationx + _t4) * _t2;
        dest[destOffset] = _m20 * _t20 + (_m00 * _t26 + _m10 * _t23);
        dest[destOffset + 1] = _m21 * _t20 + (_m01 * _t26 + _m11 * _t23);
        dest[destOffset + 2] = _m22 * _t20 + (_m02 * _t26 + _m12 * _t23);
        dest[destOffset + 3] = _m03 * _t26 + (_m13 * _t23 + (_m23 * _t20 + _translationx));
        dest[destOffset + 4] = _m20 * _t24 + (_m00 * _t21 + _m10 * _t27);
        dest[destOffset + 5] = _m21 * _t24 + (_m01 * _t21 + _m11 * _t27);
        return composeTRSMul_scalar_sa5f27970_2_mulAdd(dest, destOffset, _translationy, _translationz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t21, _t22, _t24, (_rotationx * _rotationz - _t3) * _t1, _t27, _scalez - (_rotationx * _rotationx + _rotationy * _rotationy) * _t0);
    }

    /** Piece 3 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_2_fma(double[] dest, int destOffset, double _translationy, double _translationz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t21, double _t22, double _t24, double _t25, double _t27, double _t28) {
        dest[destOffset + 6] = java.lang.Math.fma(_m22, _t24, java.lang.Math.fma(_m02, _t21, _m12 * _t27));
        dest[destOffset + 7] = java.lang.Math.fma(_m03, _t21, java.lang.Math.fma(_m13, _t27, java.lang.Math.fma(_m23, _t24, _translationy)));
        dest[destOffset + 8] = java.lang.Math.fma(_m20, _t28, java.lang.Math.fma(_m00, _t25, _m10 * _t22));
        dest[destOffset + 9] = java.lang.Math.fma(_m21, _t28, java.lang.Math.fma(_m01, _t25, _m11 * _t22));
        dest[destOffset + 10] = java.lang.Math.fma(_m22, _t28, java.lang.Math.fma(_m02, _t25, _m12 * _t22));
        dest[destOffset + 11] = java.lang.Math.fma(_m03, _t25, java.lang.Math.fma(_m13, _t22, java.lang.Math.fma(_m23, _t28, _translationz)));
        return dest;
    }

    /** Piece 3 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_2_mulAdd(double[] dest, int destOffset, double _translationy, double _translationz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t21, double _t22, double _t24, double _t25, double _t27, double _t28) {
        dest[destOffset + 6] = _m22 * _t24 + (_m02 * _t21 + _m12 * _t27);
        dest[destOffset + 7] = _m03 * _t21 + (_m13 * _t27 + (_m23 * _t24 + _translationy));
        dest[destOffset + 8] = _m20 * _t28 + (_m00 * _t25 + _m10 * _t22);
        dest[destOffset + 9] = _m21 * _t28 + (_m01 * _t25 + _m11 * _t22);
        dest[destOffset + 10] = _m22 * _t28 + (_m02 * _t25 + _m12 * _t22);
        dest[destOffset + 11] = _m03 * _t25 + (_m13 * _t22 + (_m23 * _t28 + _translationz));
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
        return Double3x4OpsKernelsArray.lookAlong_lh_scalar(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /**
     * Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_scalar_s963f2943_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        double _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        double _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_scalar_s963f2943_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t13 * _t27 - _t14 * _t28;
        double _t36 = _t14 * _t26 - _t12 * _t27;
        double _t37 = _t12 * _t28 - _t13 * _t26;
        dest[destOffset] = _self02 * _t12 + (_self00 * _t26 + _self01 * _t35);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t28 + _self01 * _t36);
        dest[destOffset + 2] = _self02 * _t14 + (_self00 * _t27 + _self01 * _t37);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t12 + (_self10 * _t26 + _self11 * _t35);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t28 + _self11 * _t36);
        dest[destOffset + 6] = _self12 * _t14 + (_self10 * _t27 + _self11 * _t37);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t12 + (_self20 * _t26 + _self21 * _t35);
        dest[destOffset + 9] = _self22 * _t13 + (_self20 * _t28 + _self21 * _t36);
        dest[destOffset + 10] = _self22 * _t14 + (_self20 * _t27 + _self21 * _t37);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
        return Double3x4OpsKernelsArray.lookAlong_rh_scalar(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_rh_scalar_sfca7d279_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_rh_scalar_sfca7d279_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
    }

    /**
     * Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_sfca7d279_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31) {
        double _t38 = java.lang.Math.fma(_t16, _t30, -(_t17 * _t31));
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest[destOffset] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_sfca7d279_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31) {
        double _t38 = _t16 * _t30 - _t17 * _t31;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest[destOffset] = _t0 * _t15 + (_self00 * _t29 + _self01 * _t38);
        dest[destOffset + 1] = _t0 * _t17 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 2] = _t0 * _t16 + (_self00 * _t31 + _self01 * _t40);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t15 + (_self10 * _t29 + _self11 * _t38);
        dest[destOffset + 5] = _t1 * _t17 + (_self10 * _t30 + _self11 * _t39);
        dest[destOffset + 6] = _t1 * _t16 + (_self10 * _t31 + _self11 * _t40);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t15 + (_self20 * _t29 + _self21 * _t38);
        dest[destOffset + 9] = _t2 * _t17 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 10] = _t2 * _t16 + (_self20 * _t31 + _self21 * _t40);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_lh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code lookAlong_rh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self23 = src[srcOffset + 11];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        return lookAlong_rh_scalar_s77f351b7_2_fma(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21, _t22, _t23, lookAlong_rh_scalar_s77f351b7_1_fma(_upx, _upy, _upz, _t21, _t22, _t23));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self23 = src[srcOffset + 11];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        return lookAlong_rh_scalar_s77f351b7_2_mulAdd(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21, _t22, _t23, lookAlong_rh_scalar_s77f351b7_1_mulAdd(_upx, _upy, _upz, _t21, _t22, _t23));
    }

    /** Part 1 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_scalar_s77f351b7_1_fma(double _upx, double _upy, double _upz, double _t21, double _t22, double _t23) {
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
    }

    /** Part 1 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_scalar_s77f351b7_1_mulAdd(double _upx, double _upy, double _upz, double _t21, double _t22, double _t23) {
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
    }

    /**
     * Part 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_s77f351b7_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = java.lang.Math.fma(_t16, _t30, -(_t17 * _t31));
        double _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        double _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest[destOffset] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Part 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_s77f351b7_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = _t16 * _t30 - _t17 * _t31;
        double _t39 = _t15 * _t31 - _t16 * _t29;
        double _t40 = _t17 * _t29 - _t15 * _t30;
        dest[destOffset] = _t0 * _t15 + (_self00 * _t29 + _self01 * _t38);
        dest[destOffset + 1] = _t0 * _t17 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 2] = _t0 * _t16 + (_self00 * _t31 + _self01 * _t40);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t15 + (_self10 * _t29 + _self11 * _t38);
        dest[destOffset + 5] = _t1 * _t17 + (_self10 * _t30 + _self11 * _t39);
        dest[destOffset + 6] = _t1 * _t16 + (_self10 * _t31 + _self11 * _t40);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t15 + (_self20 * _t29 + _self21 * _t38);
        dest[destOffset + 9] = _t2 * _t17 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 10] = _t2 * _t16 + (_self20 * _t31 + _self21 * _t40);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAlong_lh_scalar(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAlong_rh_scalar(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_rh_scalar_sfca7d279_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(dirY, dirZ, upY, upZ) * _t14;
        double _t22 = detCold(dirX, dirY, upX, upY) * _t14;
        double _t23 = detCold(dirZ, dirX, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        return lookAlong_rh_scalar_sfca7d279_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_lh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return lookAlong_lh_scalar_s963f2943_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code lookAlong_rh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self23 = src[srcOffset + 11];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        return lookAlong_rh_scalar_s77f351b7_2_fma(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21, _t22, _t23, lookAlong_rh_scalar_s46abafa4_1_fma(epsilon, _upx, _upy, _upz, _t21, _t22, _t23));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self23 = src[srcOffset + 11];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t14 = _t10 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t10) : 0.0;
        double _t21 = detCold(_diry, _dirz, _upy, _upz) * _t14;
        double _t22 = detCold(_dirx, _diry, _upx, _upy) * _t14;
        double _t23 = detCold(_dirz, _dirx, _upz, _upx) * _t14;
        return lookAlong_rh_scalar_s77f351b7_2_mulAdd(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21, _t22, _t23, lookAlong_rh_scalar_s46abafa4_1_mulAdd(epsilon, _upx, _upy, _upz, _t21, _t22, _t23));
    }

    /** Part 1 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_scalar_s46abafa4_1_fma(double epsilon, double _upx, double _upy, double _upz, double _t21, double _t22, double _t23) {
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
    }

    /** Part 1 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double lookAlong_rh_scalar_s46abafa4_1_mulAdd(double epsilon, double _upx, double _upy, double _upz, double _t21, double _t22, double _t23) {
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        return lookAt_lh_sd1cc022f_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26)));
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        return lookAt_lh_sd1cc022f_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, _t25 * _t25 + (_t24 * _t24 + _t26 * _t26));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sd1cc022f_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t29) {
        double _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        double _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        double _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        return lookAt_lh_sd1cc022f_2_fma(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41)), java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)), java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41)), java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42)), java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sd1cc022f_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t29) {
        double _t31 = _t29 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = _t19 * _t33 - _t20 * _t34;
        double _t42 = _t20 * _t32 - _t18 * _t33;
        double _t43 = _t18 * _t34 - _t19 * _t32;
        return lookAt_lh_sd1cc022f_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _self02 * _t18 + (_self00 * _t32 + _self01 * _t41), _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43), _self22 * _t18 + (_self20 * _t32 + _self21 * _t41), _self22 * _t19 + (_self20 * _t34 + _self21 * _t42), _self22 * _t20 + (_self20 * _t33 + _self21 * _t43));
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_sd1cc022f_2_fma(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _t0, double _t1, double _t2, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70) {
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t62, java.lang.Math.fma(_t1, _t63, java.lang.Math.fma(_t2, _t64, _self03)));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = java.lang.Math.fma(_t0, _t65, java.lang.Math.fma(_t1, _t66, java.lang.Math.fma(_t2, _t67, _self13)));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = java.lang.Math.fma(_t0, _t68, java.lang.Math.fma(_t1, _t69, java.lang.Math.fma(_t2, _t70, _self23)));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_sd1cc022f_2_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _t0, double _t1, double _t2, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70) {
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = _t0 * _t62 + (_t1 * _t63 + (_t2 * _t64 + _self03));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = _t0 * _t65 + (_t1 * _t66 + (_t2 * _t67 + _self13));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = _t0 * _t68 + (_t1 * _t69 + (_t2 * _t70 + _self23));
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = centerX - eyeX;
        double _t7 = centerZ - eyeZ;
        double _t8 = centerY - eyeY;
        double _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        double _t27 = detCold(_t8, _t7, upY, upZ) * _t20;
        double _t28 = detCold(_t6, _t8, upX, upY) * _t20;
        double _t29 = detCold(_t7, _t6, upZ, upX) * _t20;
        return lookAt_rh_s32404a0d_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29)));
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = centerX - eyeX;
        double _t7 = centerZ - eyeZ;
        double _t8 = centerY - eyeY;
        double _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        double _t27 = detCold(_t8, _t7, upY, upZ) * _t20;
        double _t28 = detCold(_t6, _t8, upX, upY) * _t20;
        double _t29 = detCold(_t7, _t6, upZ, upX) * _t20;
        return lookAt_rh_s32404a0d_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, _t28 * _t28 + (_t27 * _t27 + _t29 * _t29));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_s32404a0d_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t27, double _t28, double _t29, double _t32) {
        double _t34 = _t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        double _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        double _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_lh_sd1cc022f_2_fma(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)), java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46)), java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44)), java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45)), java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_s32404a0d_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t27, double _t28, double _t29, double _t32) {
        double _t34 = _t32 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = _t22 * _t36 - _t23 * _t37;
        double _t45 = _t21 * _t37 - _t22 * _t35;
        double _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_lh_sd1cc022f_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45), _t4 * _t22 + (_self10 * _t37 + _self11 * _t46), _t5 * _t21 + (_self20 * _t35 + _self21 * _t44), _t5 * _t23 + (_self20 * _t36 + _self21 * _t45), _t5 * _t22 + (_self20 * _t37 + _self21 * _t46));
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        return lookAt_lh_s2812e005_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3 * _t17, _t5 * _t17, _t4 * _t17, detCold(_upy, _upz, _t5, _t4) * _t17, detCold(_upx, _upy, _t3, _t5) * _t17, detCold(_upz, _upx, _t4, _t3) * _t17);
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        return lookAt_lh_s2812e005_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3 * _t17, _t5 * _t17, _t4 * _t17, detCold(_upy, _upz, _t5, _t4) * _t17, detCold(_upx, _upy, _t3, _t5) * _t17, detCold(_upz, _upx, _t4, _t3) * _t17);
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_s2812e005_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26) {
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        double _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        double _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        return lookAt_lh_s2812e005_2_fma(dest, destOffset, _self03, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t19, _t20, _t33, _t34, _t42, _t43, java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41)), java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)), java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_s2812e005_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26) {
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = _t19 * _t33 - _t20 * _t34;
        double _t42 = _t20 * _t32 - _t18 * _t33;
        double _t43 = _t18 * _t34 - _t19 * _t32;
        return lookAt_lh_s2812e005_2_mulAdd(dest, destOffset, _self03, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t19, _t20, _t33, _t34, _t42, _t43, _self02 * _t18 + (_self00 * _t32 + _self01 * _t41), _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43), _self22 * _t18 + (_self20 * _t32 + _self21 * _t41));
    }

    /** Piece 3 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_s2812e005_2_fma(double[] dest, int destOffset, double _self03, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t19, double _t20, double _t33, double _t34, double _t42, double _t43, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68) {
        double _t69 = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42));
        double _t70 = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43));
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t62, java.lang.Math.fma(_t1, _t63, java.lang.Math.fma(_t2, _t64, _self03)));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = java.lang.Math.fma(_t0, _t65, java.lang.Math.fma(_t1, _t66, java.lang.Math.fma(_t2, _t67, _self13)));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = java.lang.Math.fma(_t0, _t68, java.lang.Math.fma(_t1, _t69, java.lang.Math.fma(_t2, _t70, _self23)));
        return dest;
    }

    /** Piece 3 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_s2812e005_2_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t19, double _t20, double _t33, double _t34, double _t42, double _t43, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68) {
        double _t69 = _self22 * _t19 + (_self20 * _t34 + _self21 * _t42);
        double _t70 = _self22 * _t20 + (_self20 * _t33 + _self21 * _t43);
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = _t0 * _t62 + (_t1 * _t63 + (_t2 * _t64 + _self03));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = _t0 * _t65 + (_t1 * _t66 + (_t2 * _t67 + _self13));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = _t0 * _t68 + (_t1 * _t69 + (_t2 * _t70 + _self23));
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = center[centerOffset] - _eyex;
        double _t7 = center[centerOffset + 2] - _eyez;
        double _t8 = center[centerOffset + 1] - _eyey;
        double _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        return lookAt_rh_sdbe11fb_1_fma(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, detCold(_t8, _t7, _upy, _upz) * _t20);
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = center[centerOffset] - _eyex;
        double _t7 = center[centerOffset + 2] - _eyez;
        double _t8 = center[centerOffset + 1] - _eyey;
        double _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        return lookAt_rh_sdbe11fb_1_mulAdd(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, detCold(_t8, _t7, _upy, _upz) * _t20);
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sdbe11fb_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t20, double _t21, double _t22, double _t23, double _t27) {
        double _t28 = detCold(_t6, _t8, _upx, _upy) * _t20;
        double _t29 = detCold(_t7, _t6, _upz, _upx) * _t20;
        double _t32 = java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29));
        double _t34 = _t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        double _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        double _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_rh_sdbe11fb_2_fma(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sdbe11fb_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t20, double _t21, double _t22, double _t23, double _t27) {
        double _t28 = detCold(_t6, _t8, _upx, _upy) * _t20;
        double _t29 = detCold(_t7, _t6, _upz, _upx) * _t20;
        double _t32 = _t28 * _t28 + (_t27 * _t27 + _t29 * _t29);
        double _t34 = _t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = _t22 * _t36 - _t23 * _t37;
        double _t45 = _t21 * _t37 - _t22 * _t35;
        double _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_rh_sdbe11fb_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45));
    }

    /**
     * Piece 3 of {@code lookAt_rh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_sdbe11fb_2_fma(double[] dest, int destOffset, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t35, double _t36, double _t37, double _t44, double _t45, double _t46, double _t65, double _t66, double _t67, double _t68, double _t69) {
        double _t70 = java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        double _t71 = java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44));
        double _t72 = java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45));
        double _t73 = java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
        dest[destOffset] = _t65;
        dest[destOffset + 1] = _t66;
        dest[destOffset + 2] = _t67;
        dest[destOffset + 3] = java.lang.Math.fma(_t1, _t65, java.lang.Math.fma(_t2, _t66, java.lang.Math.fma(_t3, _t67, _self03)));
        dest[destOffset + 4] = _t68;
        dest[destOffset + 5] = _t69;
        dest[destOffset + 6] = _t70;
        dest[destOffset + 7] = java.lang.Math.fma(_t1, _t68, java.lang.Math.fma(_t2, _t69, java.lang.Math.fma(_t3, _t70, _self13)));
        dest[destOffset + 8] = _t71;
        dest[destOffset + 9] = _t72;
        dest[destOffset + 10] = _t73;
        dest[destOffset + 11] = java.lang.Math.fma(_t1, _t71, java.lang.Math.fma(_t2, _t72, java.lang.Math.fma(_t3, _t73, _self23)));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAt_rh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_sdbe11fb_2_mulAdd(double[] dest, int destOffset, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t35, double _t36, double _t37, double _t44, double _t45, double _t46, double _t65, double _t66, double _t67, double _t68, double _t69) {
        double _t70 = _t4 * _t22 + (_self10 * _t37 + _self11 * _t46);
        double _t71 = _t5 * _t21 + (_self20 * _t35 + _self21 * _t44);
        double _t72 = _t5 * _t23 + (_self20 * _t36 + _self21 * _t45);
        double _t73 = _t5 * _t22 + (_self20 * _t37 + _self21 * _t46);
        dest[destOffset] = _t65;
        dest[destOffset + 1] = _t66;
        dest[destOffset + 2] = _t67;
        dest[destOffset + 3] = _t1 * _t65 + (_t2 * _t66 + (_t3 * _t67 + _self03));
        dest[destOffset + 4] = _t68;
        dest[destOffset + 5] = _t69;
        dest[destOffset + 6] = _t70;
        dest[destOffset + 7] = _t1 * _t68 + (_t2 * _t69 + (_t3 * _t70 + _self13));
        dest[destOffset + 8] = _t71;
        dest[destOffset + 9] = _t72;
        dest[destOffset + 10] = _t73;
        dest[destOffset + 11] = _t1 * _t71 + (_t2 * _t72 + (_t3 * _t73 + _self23));
        return dest;
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        return lookAt_lh_se3a360cc_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26)));
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        return lookAt_lh_se3a360cc_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, _t25 * _t25 + (_t24 * _t24 + _t26 * _t26));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_se3a360cc_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t29) {
        double _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        double _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        double _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        double _t62 = java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41));
        dest[destOffset] = _t62;
        return lookAt_lh_se3a360cc_2_fma(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)), java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41)), java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42)), java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_se3a360cc_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t29) {
        double _t31 = _t29 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = _t19 * _t33 - _t20 * _t34;
        double _t42 = _t20 * _t32 - _t18 * _t33;
        double _t43 = _t18 * _t34 - _t19 * _t32;
        double _t62 = _self02 * _t18 + (_self00 * _t32 + _self01 * _t41);
        dest[destOffset] = _t62;
        return lookAt_lh_se3a360cc_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43), _self22 * _t18 + (_self20 * _t32 + _self21 * _t41), _self22 * _t19 + (_self20 * _t34 + _self21 * _t42), _self22 * _t20 + (_self20 * _t33 + _self21 * _t43));
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_se3a360cc_2_fma(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _t0, double _t1, double _t2, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70) {
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t62, java.lang.Math.fma(_t1, _t63, java.lang.Math.fma(_t2, _t64, _self03)));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = java.lang.Math.fma(_t0, _t65, java.lang.Math.fma(_t1, _t66, java.lang.Math.fma(_t2, _t67, _self13)));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = java.lang.Math.fma(_t0, _t68, java.lang.Math.fma(_t1, _t69, java.lang.Math.fma(_t2, _t70, _self23)));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_se3a360cc_2_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self23, double _t0, double _t1, double _t2, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70) {
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = _t0 * _t62 + (_t1 * _t63 + (_t2 * _t64 + _self03));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = _t0 * _t65 + (_t1 * _t66 + (_t2 * _t67 + _self13));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = _t0 * _t68 + (_t1 * _t69 + (_t2 * _t70 + _self23));
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = centerX - eyeX;
        double _t7 = centerZ - eyeZ;
        double _t8 = centerY - eyeY;
        double _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        double _t27 = detCold(_t8, _t7, upY, upZ) * _t20;
        double _t28 = detCold(_t6, _t8, upX, upY) * _t20;
        double _t29 = detCold(_t7, _t6, upZ, upX) * _t20;
        return lookAt_rh_sdccca1ae_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29)));
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = centerX - eyeX;
        double _t7 = centerZ - eyeZ;
        double _t8 = centerY - eyeY;
        double _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        double _t27 = detCold(_t8, _t7, upY, upZ) * _t20;
        double _t28 = detCold(_t6, _t8, upX, upY) * _t20;
        double _t29 = detCold(_t7, _t6, upZ, upX) * _t20;
        return lookAt_rh_sdccca1ae_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, _t28 * _t28 + (_t27 * _t27 + _t29 * _t29));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sdccca1ae_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t27, double _t28, double _t29, double _t32) {
        double _t34 = _t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        double _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        double _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        double _t65 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44));
        dest[destOffset] = _t65;
        return lookAt_lh_se3a360cc_2_fma(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, _t65, java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)), java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46)), java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44)), java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45)), java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sdccca1ae_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t21, double _t22, double _t23, double _t27, double _t28, double _t29, double _t32) {
        double _t34 = _t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = _t22 * _t36 - _t23 * _t37;
        double _t45 = _t21 * _t37 - _t22 * _t35;
        double _t46 = _t23 * _t35 - _t21 * _t36;
        double _t65 = _t0 * _t21 + (_self00 * _t35 + _self01 * _t44);
        dest[destOffset] = _t65;
        return lookAt_lh_se3a360cc_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, _t65, _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45), _t4 * _t22 + (_self10 * _t37 + _self11 * _t46), _t5 * _t21 + (_self20 * _t35 + _self21 * _t44), _t5 * _t23 + (_self20 * _t36 + _self21 * _t45), _t5 * _t22 + (_self20 * _t37 + _self21 * _t46));
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        return lookAt_lh_sbc945876_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, detCold(_upy, _upz, _t5, _t4) * _t17, detCold(_upx, _upy, _t3, _t5) * _t17);
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        return lookAt_lh_sbc945876_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, detCold(_upy, _upz, _t5, _t4) * _t17, detCold(_upx, _upy, _t3, _t5) * _t17);
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sbc945876_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t17, double _t18, double _t19, double _t20, double _t24, double _t25) {
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        double _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        double _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        return lookAt_lh_sbc945876_2_fma(dest, destOffset, _self03, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41)), java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sbc945876_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t17, double _t18, double _t19, double _t20, double _t24, double _t25) {
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        double _t41 = _t19 * _t33 - _t20 * _t34;
        double _t42 = _t20 * _t32 - _t18 * _t33;
        double _t43 = _t18 * _t34 - _t19 * _t32;
        return lookAt_lh_sbc945876_2_mulAdd(dest, destOffset, _self03, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, _self02 * _t18 + (_self00 * _t32 + _self01 * _t41), _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43));
    }

    /** Piece 3 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sbc945876_2_fma(double[] dest, int destOffset, double _self03, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t32, double _t33, double _t34, double _t41, double _t42, double _t43, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67) {
        double _t68 = java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41));
        double _t69 = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42));
        double _t70 = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43));
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = java.lang.Math.fma(_t0, _t62, java.lang.Math.fma(_t1, _t63, java.lang.Math.fma(_t2, _t64, _self03)));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = java.lang.Math.fma(_t0, _t65, java.lang.Math.fma(_t1, _t66, java.lang.Math.fma(_t2, _t67, _self13)));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = java.lang.Math.fma(_t0, _t68, java.lang.Math.fma(_t1, _t69, java.lang.Math.fma(_t2, _t70, _self23)));
        return dest;
    }

    /** Piece 3 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_sbc945876_2_mulAdd(double[] dest, int destOffset, double _self03, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t18, double _t19, double _t20, double _t32, double _t33, double _t34, double _t41, double _t42, double _t43, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67) {
        double _t68 = _self22 * _t18 + (_self20 * _t32 + _self21 * _t41);
        double _t69 = _self22 * _t19 + (_self20 * _t34 + _self21 * _t42);
        double _t70 = _self22 * _t20 + (_self20 * _t33 + _self21 * _t43);
        dest[destOffset] = _t62;
        dest[destOffset + 1] = _t63;
        dest[destOffset + 2] = _t64;
        dest[destOffset + 3] = _t0 * _t62 + (_t1 * _t63 + (_t2 * _t64 + _self03));
        dest[destOffset + 4] = _t65;
        dest[destOffset + 5] = _t66;
        dest[destOffset + 6] = _t67;
        dest[destOffset + 7] = _t0 * _t65 + (_t1 * _t66 + (_t2 * _t67 + _self13));
        dest[destOffset + 8] = _t68;
        dest[destOffset + 9] = _t69;
        dest[destOffset + 10] = _t70;
        dest[destOffset + 11] = _t0 * _t68 + (_t1 * _t69 + (_t2 * _t70 + _self23));
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = center[centerOffset] - _eyex;
        double _t7 = center[centerOffset + 2] - _eyez;
        double _t8 = center[centerOffset + 1] - _eyey;
        double _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        return lookAt_rh_sa5dbbe98_1_fma(dest, destOffset, epsilon, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, detCold(_t8, _t7, _upy, _upz) * _t20);
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t6 = center[centerOffset] - _eyex;
        double _t7 = center[centerOffset + 2] - _eyez;
        double _t8 = center[centerOffset + 1] - _eyey;
        double _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        double _t20 = _t18 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t18) : 0.0;
        return lookAt_rh_sa5dbbe98_1_mulAdd(dest, destOffset, epsilon, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, detCold(_t8, _t7, _upy, _upz) * _t20);
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sa5dbbe98_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t20, double _t21, double _t22, double _t23, double _t27) {
        double _t28 = detCold(_t6, _t8, _upx, _upy) * _t20;
        double _t29 = detCold(_t7, _t6, _upz, _upx) * _t20;
        double _t32 = java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29));
        double _t34 = _t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        double _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        double _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_rh_sdbe11fb_2_fma(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_sa5dbbe98_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t20, double _t21, double _t22, double _t23, double _t27) {
        double _t28 = detCold(_t6, _t8, _upx, _upy) * _t20;
        double _t29 = detCold(_t7, _t6, _upz, _upx) * _t20;
        double _t32 = _t28 * _t28 + (_t27 * _t27 + _t29 * _t29);
        double _t34 = _t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t32) : 0.0;
        double _t35 = _t27 * _t34;
        double _t36 = _t29 * _t34;
        double _t37 = _t28 * _t34;
        double _t44 = _t22 * _t36 - _t23 * _t37;
        double _t45 = _t21 * _t37 - _t22 * _t35;
        double _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_rh_sdbe11fb_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45));
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t0 * _t14;
        double _t16 = _t1 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(upY, upZ, _t0, _t1) * _t14;
        double _t22 = detCold(upX, upY, _t2, _t0) * _t14;
        double _t23 = detCold(upZ, upX, _t1, _t2) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_lh_sb695d1e4_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, java.lang.Math.fma(_t15, _t31, -(_t16 * _t30)), java.lang.Math.fma(_t16, _t29, -(_t17 * _t31)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t0 * _t14;
        double _t16 = _t1 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(upY, upZ, _t0, _t1) * _t14;
        double _t22 = detCold(upX, upY, _t2, _t0) * _t14;
        double _t23 = detCold(upZ, upX, _t1, _t2) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_lh_sb695d1e4_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, _t15 * _t31 - _t16 * _t30, _t16 * _t29 - _t17 * _t31);
    }

    /**
     * Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_lh_sb695d1e4_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31, double _t38, double _t39) {
        double _t40 = java.lang.Math.fma(_t17, _t30, -(_t15 * _t29));
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t31, java.lang.Math.fma(eyeX, _t29, eyeY * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t40, java.lang.Math.fma(eyeX, _t38, eyeY * _t39));
        dest[destOffset + 8] = _t17;
        dest[destOffset + 9] = _t15;
        dest[destOffset + 10] = _t16;
        dest[destOffset + 11] = -java.lang.Math.fma(eyeZ, _t16, java.lang.Math.fma(eyeX, _t17, eyeY * _t15));
        return dest;
    }

    /**
     * Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_lh_sb695d1e4_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31, double _t38, double _t39) {
        double _t40 = _t17 * _t30 - _t15 * _t29;
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -(eyeZ * _t31 + (eyeX * _t29 + eyeY * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -(eyeZ * _t40 + (eyeX * _t38 + eyeY * _t39));
        dest[destOffset + 8] = _t17;
        dest[destOffset + 9] = _t15;
        dest[destOffset + 10] = _t16;
        dest[destOffset + 11] = -(eyeZ * _t16 + (eyeX * _t17 + eyeY * _t15));
        return dest;
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t1 * _t14;
        double _t16 = _t0 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(_t0, _t1, upY, upZ) * _t14;
        double _t22 = detCold(_t2, _t0, upX, upY) * _t14;
        double _t23 = detCold(_t1, _t2, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_rh_s1f6e482a_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, java.lang.Math.fma(_t15, _t30, -(_t16 * _t31)), java.lang.Math.fma(_t17, _t31, -(_t15 * _t29)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t1 * _t14;
        double _t16 = _t0 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(_t0, _t1, upY, upZ) * _t14;
        double _t22 = detCold(_t2, _t0, upX, upY) * _t14;
        double _t23 = detCold(_t1, _t2, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_rh_s1f6e482a_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, _t15 * _t30 - _t16 * _t31, _t17 * _t31 - _t15 * _t29);
    }

    /**
     * Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_rh_s1f6e482a_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31, double _t38, double _t39) {
        double _t40 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t30));
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t31, java.lang.Math.fma(eyeX, _t29, eyeY * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t40, java.lang.Math.fma(eyeX, _t38, eyeY * _t39));
        dest[destOffset + 8] = -_t17;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t15;
        dest[destOffset + 11] = java.lang.Math.fma(eyeZ, _t15, java.lang.Math.fma(eyeX, _t17, eyeY * _t16));
        return dest;
    }

    /**
     * Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_rh_s1f6e482a_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double _t15, double _t16, double _t17, double _t29, double _t30, double _t31, double _t38, double _t39) {
        double _t40 = _t16 * _t29 - _t17 * _t30;
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -(eyeZ * _t31 + (eyeX * _t29 + eyeY * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -(eyeZ * _t40 + (eyeX * _t38 + eyeY * _t39));
        dest[destOffset + 8] = -_t17;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t15;
        dest[destOffset + 11] = eyeZ * _t15 + (eyeX * _t17 + eyeY * _t16);
        return dest;
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_upy, _upz, _t0, _t1) * _t14;
        double _t22 = detCold(_upx, _upy, _t2, _t0) * _t14;
        double _t23 = detCold(_upz, _upx, _t1, _t2) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return makeLookAt_lh_scc2c3ffe_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_upy, _upz, _t0, _t1) * _t14;
        double _t22 = detCold(_upx, _upy, _t2, _t0) * _t14;
        double _t23 = detCold(_upz, _upx, _t1, _t2) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return makeLookAt_lh_scc2c3ffe_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /**
     * Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_lh_scc2c3ffe_1_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t30));
        double _t39 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t31));
        double _t40 = java.lang.Math.fma(_t17, _t30, -(_t15 * _t29));
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t31, java.lang.Math.fma(_eyex, _t29, _eyey * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t40, java.lang.Math.fma(_eyex, _t38, _eyey * _t39));
        dest[destOffset + 8] = _t17;
        dest[destOffset + 9] = _t15;
        dest[destOffset + 10] = _t16;
        dest[destOffset + 11] = -java.lang.Math.fma(_eyez, _t16, java.lang.Math.fma(_eyex, _t17, _eyey * _t15));
        return dest;
    }

    /**
     * Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_lh_scc2c3ffe_1_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = _t15 * _t31 - _t16 * _t30;
        double _t39 = _t16 * _t29 - _t17 * _t31;
        double _t40 = _t17 * _t30 - _t15 * _t29;
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -(_eyez * _t31 + (_eyex * _t29 + _eyey * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -(_eyez * _t40 + (_eyex * _t38 + _eyey * _t39));
        dest[destOffset + 8] = _t17;
        dest[destOffset + 9] = _t15;
        dest[destOffset + 10] = _t16;
        dest[destOffset + 11] = -(_eyez * _t16 + (_eyex * _t17 + _eyey * _t15));
        return dest;
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_t0, _t1, _upy, _upz) * _t14;
        double _t22 = detCold(_t2, _t0, _upx, _upy) * _t14;
        double _t23 = detCold(_t1, _t2, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return makeLookAt_rh_s7db9b09c_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_t0, _t1, _upy, _upz) * _t14;
        double _t22 = detCold(_t2, _t0, _upx, _upy) * _t14;
        double _t23 = detCold(_t1, _t2, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return makeLookAt_rh_s7db9b09c_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /**
     * Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_rh_s7db9b09c_1_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = java.lang.Math.fma(_t15, _t30, -(_t16 * _t31));
        double _t39 = java.lang.Math.fma(_t17, _t31, -(_t15 * _t29));
        double _t40 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t30));
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t31, java.lang.Math.fma(_eyex, _t29, _eyey * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t40, java.lang.Math.fma(_eyex, _t38, _eyey * _t39));
        dest[destOffset + 8] = -_t17;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t15;
        dest[destOffset + 11] = java.lang.Math.fma(_eyez, _t15, java.lang.Math.fma(_eyex, _t17, _eyey * _t16));
        return dest;
    }

    /**
     * Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static double[] makeLookAt_rh_s7db9b09c_1_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _t28) {
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        double _t38 = _t15 * _t30 - _t16 * _t31;
        double _t39 = _t17 * _t31 - _t15 * _t29;
        double _t40 = _t16 * _t29 - _t17 * _t30;
        dest[destOffset] = _t29;
        dest[destOffset + 1] = _t30;
        dest[destOffset + 2] = _t31;
        dest[destOffset + 3] = -(_eyez * _t31 + (_eyex * _t29 + _eyey * _t30));
        dest[destOffset + 4] = _t38;
        dest[destOffset + 5] = _t39;
        dest[destOffset + 6] = _t40;
        dest[destOffset + 7] = -(_eyez * _t40 + (_eyex * _t38 + _eyey * _t39));
        dest[destOffset + 8] = -_t17;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t15;
        dest[destOffset + 11] = _eyez * _t15 + (_eyex * _t17 + _eyey * _t16);
        return dest;
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t0 * _t14;
        double _t16 = _t1 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(upY, upZ, _t0, _t1) * _t14;
        double _t22 = detCold(upX, upY, _t2, _t0) * _t14;
        double _t23 = detCold(upZ, upX, _t1, _t2) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_lh_sb695d1e4_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, java.lang.Math.fma(_t15, _t31, -(_t16 * _t30)), java.lang.Math.fma(_t16, _t29, -(_t17 * _t31)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t0 * _t14;
        double _t16 = _t1 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(upY, upZ, _t0, _t1) * _t14;
        double _t22 = detCold(upX, upY, _t2, _t0) * _t14;
        double _t23 = detCold(upZ, upX, _t1, _t2) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_lh_sb695d1e4_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, _t15 * _t31 - _t16 * _t30, _t16 * _t29 - _t17 * _t31);
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t1 * _t14;
        double _t16 = _t0 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(_t0, _t1, upY, upZ) * _t14;
        double _t22 = detCold(_t2, _t0, upX, upY) * _t14;
        double _t23 = detCold(_t1, _t2, upZ, upX) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        double _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_rh_s1f6e482a_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, java.lang.Math.fma(_t15, _t30, -(_t16 * _t31)), java.lang.Math.fma(_t17, _t31, -(_t15 * _t29)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = centerY - eyeY;
        double _t1 = centerZ - eyeZ;
        double _t2 = centerX - eyeX;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t15 = _t1 * _t14;
        double _t16 = _t0 * _t14;
        double _t17 = _t2 * _t14;
        double _t21 = detCold(_t0, _t1, upY, upZ) * _t14;
        double _t22 = detCold(_t2, _t0, upX, upY) * _t14;
        double _t23 = detCold(_t1, _t2, upZ, upX) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        double _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0;
        double _t29 = _t21 * _t28;
        double _t30 = _t23 * _t28;
        double _t31 = _t22 * _t28;
        return makeLookAt_rh_s1f6e482a_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t17, _t29, _t30, _t31, _t15 * _t30 - _t16 * _t31, _t17 * _t31 - _t15 * _t29);
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_upy, _upz, _t0, _t1) * _t14;
        double _t22 = detCold(_upx, _upy, _t2, _t0) * _t14;
        double _t23 = detCold(_upz, _upx, _t1, _t2) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return makeLookAt_lh_scc2c3ffe_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_upy, _upz, _t0, _t1) * _t14;
        double _t22 = detCold(_upx, _upy, _t2, _t0) * _t14;
        double _t23 = detCold(_upz, _upx, _t1, _t2) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return makeLookAt_lh_scc2c3ffe_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_t0, _t1, _upy, _upz) * _t14;
        double _t22 = detCold(_t2, _t0, _upx, _upy) * _t14;
        double _t23 = detCold(_t1, _t2, _upz, _upx) * _t14;
        double _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return makeLookAt_rh_s7db9b09c_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 1] - _eyey;
        double _t1 = center[centerOffset + 2] - _eyez;
        double _t2 = center[centerOffset] - _eyex;
        double _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        double _t14 = _t12 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t12) : 0.0;
        double _t21 = detCold(_t0, _t1, _upy, _upz) * _t14;
        double _t22 = detCold(_t2, _t0, _upx, _upy) * _t14;
        double _t23 = detCold(_t1, _t2, _upz, _upx) * _t14;
        double _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return makeLookAt_rh_s7db9b09c_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t26) : 0.0);
    }

    public static double[] makeOrtho_no_lh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = _t2_inv + _t2_inv;
        dest[destOffset + 11] = -(zFar + zNear) * _t2_inv;
        return dest;
    }

    public static double[] makeOrtho_no_rh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = -2.0 * _t2_inv;
        dest[destOffset + 11] = -(zFar + zNear) * _t2_inv;
        return dest;
    }

    public static double[] makeOrtho_no(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Double3x4OpsKernelsArray.makeOrtho_no_lh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Double3x4OpsKernelsArray.makeOrtho_no_rh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static double[] makeOrtho_zo_lh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = _t2_inv;
        dest[destOffset + 11] = -(zNear * _t2_inv);
        return dest;
    }

    public static double[] makeOrtho_zo_rh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = -_t2_inv;
        dest[destOffset + 11] = -(zNear * _t2_inv);
        return dest;
    }

    public static double[] makeOrtho_zo(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Double3x4OpsKernelsArray.makeOrtho_zo_lh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Double3x4OpsKernelsArray.makeOrtho_zo_rh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static double[] makeOrtho2D_no_lh(double[] dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = 1.0;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeOrtho2D_no_rh(double[] dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = -1.0;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeOrtho2D_no(double[] dest, int destOffset, double left, double right, double bottom, double top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Double3x4OpsKernelsArray.makeOrtho2D_no_lh(dest, destOffset, left, right, bottom, top); }
            default -> { return Double3x4OpsKernelsArray.makeOrtho2D_no_rh(dest, destOffset, left, right, bottom, top); }
        }
    }

    public static double[] makeOrtho2D_zo_lh(double[] dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = 0.5;
        dest[destOffset + 11] = 0.5;
        return dest;
    }

    public static double[] makeOrtho2D_zo_rh(double[] dest, int destOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = -0.5;
        dest[destOffset + 11] = 0.5;
        return dest;
    }

    public static double[] makeOrtho2D_zo(double[] dest, int destOffset, double left, double right, double bottom, double top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Double3x4OpsKernelsArray.makeOrtho2D_zo_lh(dest, destOffset, left, right, bottom, top); }
            default -> { return Double3x4OpsKernelsArray.makeOrtho2D_zo_rh(dest, destOffset, left, right, bottom, top); }
        }
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_fma(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        return makeRotationLookAlong_lh_fma_s2d2590be_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_fma_s2d2590be_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27) {
        dest[destOffset + 6] = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        dest[destOffset + 5] = _t13 * _t26 - _t14 * _t28;
        dest[destOffset + 6] = _t14 * _t27 - _t12 * _t26;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationLookAlong_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_fma(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -_t12 * _t26);
        return makeRotationLookAlong_rh_fma_sc454f3c4_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_fma_sc454f3c4_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27) {
        dest[destOffset + 6] = java.lang.Math.fma(_t13, _t26, -_t14 * _t27);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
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
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_fma(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        dest[destOffset + 6] = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_mulAdd(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        dest[destOffset + 5] = _t13 * _t26 - _t14 * _t28;
        dest[destOffset + 6] = _t14 * _t27 - _t12 * _t26;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_fma(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -_t12 * _t26);
        dest[destOffset + 6] = java.lang.Math.fma(_t13, _t26, -_t14 * _t27);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_mulAdd(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_fma(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        return makeRotationLookAlong_lh_fma_scc1f7cc5_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_fma_scc1f7cc5_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27) {
        dest[destOffset + 6] = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        dest[destOffset + 5] = _t13 * _t26 - _t14 * _t28;
        dest[destOffset + 6] = _t14 * _t27 - _t12 * _t26;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationLookAlong_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_fma(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -_t12 * _t26);
        return makeRotationLookAlong_rh_fma_se74a5ec7_1(dest, destOffset, _t12, _t13, _t14, _t26, _t27);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_fma_se74a5ec7_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t26, double _t27) {
        dest[destOffset + 6] = java.lang.Math.fma(_t13, _t26, -_t14 * _t27);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_diry, _dirz, _upy, _upz) * _t11;
        double _t19 = detCold(_dirx, _diry, _upx, _upy) * _t11;
        double _t20 = detCold(_dirz, _dirx, _upz, _upx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        double _t26 = _t18 * _t25;
        double _t27 = _t20 * _t25;
        double _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0;
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t28);
    }

    public static double[] makeScaling_scalar(double[] dest, int destOffset, double vX, double vY, double vZ) {
        dest[destOffset] = vX;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = vY;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = vZ;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeScaling_scalar(double[] dest, int destOffset, double[] v, int vOffset) {
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        dest[destOffset] = v[vOffset];
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = _vy;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = _vz;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeScaling_scalar(double[] dest, int destOffset, double s) {
        dest[destOffset] = s;
        dest[destOffset + 1] = 0.0;
        dest[destOffset + 2] = 0.0;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = 0.0;
        dest[destOffset + 5] = s;
        dest[destOffset + 6] = 0.0;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = 0.0;
        dest[destOffset + 9] = 0.0;
        dest[destOffset + 10] = s;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] mapXYZ_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] mapXYnZ_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = src[srcOffset + _lo];
            dest[destOffset + _lo + 1] = _eself1;
            dest[destOffset + _lo + 2] = -_eself2;
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] mapXnYZ_scalar(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = src[srcOffset + _lo];
            dest[destOffset + _lo + 1] = -_eself1;
            dest[destOffset + _lo + 2] = _eself2;
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] ortho_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            return Double3x4OpsSimd.ortho_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        }
        return Double3x4OpsKernelsArray.ortho_no_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_no_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_no_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp2 = _t2_inv + _t2_inv;
        double _sp3 = _t0_inv * (left + right);
        double _sp4 = _t1_inv * (bottom + top);
        double _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self02, -_sp5, java.lang.Math.fma(_self01, -_sp4, java.lang.Math.fma(-_self00, _sp3, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_scalar_sb4a9a003_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /** {@code ortho_no_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho_no_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp2 = _t2_inv + _t2_inv;
        double _sp3 = _t0_inv * (left + right);
        double _sp4 = _t1_inv * (bottom + top);
        double _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp3 - _self01 * _sp4 - _self02 * _sp5;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_scalar_sb4a9a003_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /**
     * Piece 2 of {@code ortho_no_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code ortho}; reached only through it.
     */
    private static double[] ortho_no_lh_scalar_sb4a9a003_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3, double _sp4, double _sp5) {
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self12, -_sp5, java.lang.Math.fma(_self11, -_sp4, java.lang.Math.fma(-_self10, _sp3, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _sp2 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self22, -_sp5, java.lang.Math.fma(_self21, -_sp4, java.lang.Math.fma(-_self20, _sp3, _self23)));
        return dest;
    }

    /**
     * Piece 2 of {@code ortho_no_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code ortho}; reached only through it.
     */
    private static double[] ortho_no_lh_scalar_sb4a9a003_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3, double _sp4, double _sp5) {
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = _self13 - _self10 * _sp3 - _self11 * _sp4 - _self12 * _sp5;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _sp2 * _self22;
        dest[destOffset + 11] = _self23 - _self20 * _sp3 - _self21 * _sp4 - _self22 * _sp5;
        return dest;
    }

    public static double[] ortho_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            return Double3x4OpsSimd.ortho_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        }
        return Double3x4OpsKernelsArray.ortho_no_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_no_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_no_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp2 = -2.0 * _t2_inv;
        double _sp3 = _t0_inv * (left + right);
        double _sp4 = _t1_inv * (bottom + top);
        double _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self02, -_sp5, java.lang.Math.fma(_self01, -_sp4, java.lang.Math.fma(-_self00, _sp3, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_scalar_sb4a9a003_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /** {@code ortho_no_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho_no_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp2 = -2.0 * _t2_inv;
        double _sp3 = _t0_inv * (left + right);
        double _sp4 = _t1_inv * (bottom + top);
        double _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp3 - _self01 * _sp4 - _self02 * _sp5;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_scalar_sb4a9a003_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    public static double[] ortho_no(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                    return Double3x4OpsSimd.ortho_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                }
                return Double3x4OpsKernelsArray.ortho_no_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            }
            default -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                    return Double3x4OpsSimd.ortho_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                }
                return Double3x4OpsKernelsArray.ortho_no_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            }
        }
    }

    public static double[] ortho_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            return Double3x4OpsSimd.ortho_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        }
        return Double3x4OpsKernelsArray.ortho_zo_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_zo_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_zo_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp4 = _t2_inv * zNear;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * _t2_inv;
        dest[destOffset + 3] = java.lang.Math.fma(-_sp4, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12 * _t2_inv;
        return ortho_zo_lh_scalar_s53af1d47_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** {@code ortho_zo_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho_zo_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp4 = _t2_inv * zNear;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * _t2_inv;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3 - _sp4 * _self02;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12 * _t2_inv;
        return ortho_zo_lh_scalar_s53af1d47_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_lh_scalar_s53af1d47_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(-_sp4, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * _t2_inv;
        dest[destOffset + 11] = java.lang.Math.fma(-_sp4, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho_zo_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_lh_scalar_s53af1d47_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3 - _sp4 * _self12;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * _t2_inv;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3 - _sp4 * _self22;
        return dest;
    }

    public static double[] ortho_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            return Double3x4OpsSimd.ortho_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        }
        return Double3x4OpsKernelsArray.ortho_zo_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_zo_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_zo_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp4 = _t2_inv * zNear;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * -_t2_inv;
        dest[destOffset + 3] = java.lang.Math.fma(-_sp4, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_zo_rh_scalar_s374d3f31_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** {@code ortho_zo_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho_zo_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _t2_inv = 1.0 / (zFar - zNear);
        double _sp4 = _t2_inv * zNear;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * -_t2_inv;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3 - _sp4 * _self02;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_zo_rh_scalar_s374d3f31_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_rh_scalar_s374d3f31_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 6] = _self12 * -_t2_inv;
        dest[destOffset + 7] = java.lang.Math.fma(-_sp4, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * -_t2_inv;
        dest[destOffset + 11] = java.lang.Math.fma(-_sp4, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho_zo_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_rh_scalar_s374d3f31_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 6] = _self12 * -_t2_inv;
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3 - _sp4 * _self12;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * -_t2_inv;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3 - _sp4 * _self22;
        return dest;
    }

    public static double[] ortho_zo(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                    return Double3x4OpsSimd.ortho_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                }
                return Double3x4OpsKernelsArray.ortho_zo_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            }
            default -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                    return Double3x4OpsSimd.ortho_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
                }
                return Double3x4OpsKernelsArray.ortho_zo_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
            }
        }
    }

    public static double[] ortho2D_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_no_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23));
        return dest;
    }

    /** {@code ortho2D_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3;
        return dest;
    }

    public static double[] ortho2D_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_no_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -_self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -_self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -_self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23));
        return dest;
    }

    /** {@code ortho2D_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -_self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -_self12;
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -_self22;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3;
        return dest;
    }

    public static double[] ortho2D_no(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> {
                if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                return ortho2D_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
            }
            default -> {
                if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                return ortho2D_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
            }
        }
    }

    public static double[] ortho2D_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
            return Double3x4OpsSimd.ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        }
        return Double3x4OpsKernelsArray.ortho2D_zo_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = 0.5 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(0.5, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = 0.5 * _self12;
        return ortho2D_zo_lh_scalar_sb65b5e92_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** {@code ortho2D_zo_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = 0.5 * _self02;
        dest[destOffset + 3] = 0.5 * _self02 + (_self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = 0.5 * _self12;
        return ortho2D_zo_lh_scalar_sb65b5e92_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_sb65b5e92_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(0.5, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = 0.5 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho2D_zo_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_sb65b5e92_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 7] = 0.5 * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = 0.5 * _self22;
        dest[destOffset + 11] = 0.5 * _self22 + (_self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static double[] ortho2D_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
            return Double3x4OpsSimd.ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        }
        return Double3x4OpsKernelsArray.ortho2D_zo_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -0.5 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(0.5, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -0.5 * _self12;
        return ortho2D_zo_rh_scalar_s47a6ec9c_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** {@code ortho2D_zo_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -0.5 * _self02;
        dest[destOffset + 3] = 0.5 * _self02 + (_self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -0.5 * _self12;
        return ortho2D_zo_rh_scalar_s47a6ec9c_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_s47a6ec9c_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(0.5, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -0.5 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho2D_zo_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_s47a6ec9c_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 7] = 0.5 * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -0.5 * _self22;
        dest[destOffset + 11] = 0.5 * _self22 + (_self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static double[] ortho2D_zo(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                    return Double3x4OpsSimd.ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
                }
                return Double3x4OpsKernelsArray.ortho2D_zo_lh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top);
            }
            default -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                    return Double3x4OpsSimd.ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
                }
                return Double3x4OpsKernelsArray.ortho2D_zo_rh_scalar(dest, destOffset, src, srcOffset, left, right, bottom, top);
            }
        }
    }

    public static double[] preRotateAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_scalar_fma(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
        return preRotateAround_scalar_mulAdd(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
    }

    /** {@code preRotateAround_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAround_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = rotX + rotX;
        double _t5 = rotY + rotY;
        double _t6 = rotZ + rotZ;
        double _t7 = rotW * _t5;
        double _t8 = rotW * _t6;
        double _t10 = rotW * _t4;
        return preRotateAround_scalar_sd55bc0f7_2_fma(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t4, _t5, java.lang.Math.fma(rotZ, _t5, _t10), java.lang.Math.fma(rotZ, _t4, -_t7), preRotateAround_scalar_sd55bc0f7_1_fma(dest, destOffset, rotX, rotY, pivotX, pivotY, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -rotY, -pivotZ, -rotX, _t4, _t5, rotZ * _t6, java.lang.Math.fma(-rotZ, _t6, 1.0), java.lang.Math.fma(rotZ, _t4, _t7), java.lang.Math.fma(rotY, _t4, _t8), java.lang.Math.fma(rotY, _t4, -_t8), java.lang.Math.fma(rotZ, _t5, -_t10)));
    }

    /** {@code preRotateAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = rotX + rotX;
        double _t5 = rotY + rotY;
        double _t6 = rotZ + rotZ;
        double _t7 = rotW * _t5;
        double _t8 = rotW * _t6;
        double _t10 = rotW * _t4;
        return preRotateAround_scalar_sd55bc0f7_2_mulAdd(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t4, _t5, rotZ * _t5 + _t10, rotZ * _t4 - _t7, preRotateAround_scalar_sd55bc0f7_1_mulAdd(dest, destOffset, rotX, rotY, pivotX, pivotY, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -rotY, -pivotZ, -rotX, _t4, _t5, rotZ * _t6, 1.0 - rotZ * _t6, rotZ * _t4 + _t7, rotY * _t4 + _t8, rotY * _t4 - _t8, rotZ * _t5 - _t10));
    }

    /** Part 1 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double preRotateAround_scalar_sd55bc0f7_1_fma(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t11, double _t13, double _t14, double _t16, double _t17) {
        double _t19 = java.lang.Math.fma(_t0, _t5, _t11);
        double _t20 = java.lang.Math.fma(_t3, _t4, _t11);
        dest[destOffset] = java.lang.Math.fma(_self20, _t13, java.lang.Math.fma(_self00, _t19, _self10 * _t16));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t13, java.lang.Math.fma(_self01, _t19, _self11 * _t16));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self02, _t19, _self12 * _t16));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t13, java.lang.Math.fma(_self03, _t19, _self13 * _t16)) + java.lang.Math.fma(_t2, _t13, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t5, _t9), -pivotY * _t16));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t17, java.lang.Math.fma(_self00, _t14, _self10 * _t20));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t17, java.lang.Math.fma(_self01, _t14, _self11 * _t20));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self02, _t14, _self12 * _t20));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t17, java.lang.Math.fma(_self03, _t14, _self13 * _t20)) + java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t4, _t9), -pivotX * _t14));
        return java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0));
    }

    /** Part 1 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double preRotateAround_scalar_sd55bc0f7_1_mulAdd(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t11, double _t13, double _t14, double _t16, double _t17) {
        double _t19 = _t0 * _t5 + _t11;
        double _t20 = _t3 * _t4 + _t11;
        dest[destOffset] = _self20 * _t13 + (_self00 * _t19 + _self10 * _t16);
        dest[destOffset + 1] = _self21 * _t13 + (_self01 * _t19 + _self11 * _t16);
        dest[destOffset + 2] = _self22 * _t13 + (_self02 * _t19 + _self12 * _t16);
        dest[destOffset + 3] = _self23 * _t13 + (_self03 * _t19 + _self13 * _t16) + (_t2 * _t13 + (pivotX * (rotY * _t5 + _t9) - pivotY * _t16));
        dest[destOffset + 4] = _self20 * _t17 + (_self00 * _t14 + _self10 * _t20);
        dest[destOffset + 5] = _self21 * _t17 + (_self01 * _t14 + _self11 * _t20);
        dest[destOffset + 6] = _self22 * _t17 + (_self02 * _t14 + _self12 * _t20);
        dest[destOffset + 7] = _self23 * _t17 + (_self03 * _t14 + _self13 * _t20) + (_t2 * _t17 + (pivotY * (rotX * _t4 + _t9) - pivotX * _t14));
        return _t3 * _t4 + (_t0 * _t5 + 1.0);
    }

    /** Part 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sd55bc0f7_2_fma(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t4, double _t5, double _t15, double _t18, double _t21) {
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t21, java.lang.Math.fma(_self00, _t18, _self10 * _t15));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t21, java.lang.Math.fma(_self01, _t18, _self11 * _t15));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self02, _t18, _self12 * _t15));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t21, java.lang.Math.fma(_self03, _t18, _self13 * _t15)) + java.lang.Math.fma(-pivotY, _t15, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t4, rotY * _t5), -pivotX * _t18));
        return dest;
    }

    /** Part 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sd55bc0f7_2_mulAdd(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t4, double _t5, double _t15, double _t18, double _t21) {
        dest[destOffset + 8] = _self20 * _t21 + (_self00 * _t18 + _self10 * _t15);
        dest[destOffset + 9] = _self21 * _t21 + (_self01 * _t18 + _self11 * _t15);
        dest[destOffset + 10] = _self22 * _t21 + (_self02 * _t18 + _self12 * _t15);
        dest[destOffset + 11] = _self23 * _t21 + (_self03 * _t18 + _self13 * _t15) + (pivotZ * (rotX * _t4 + rotY * _t5) - pivotX * _t18 - pivotY * _t15);
        return dest;
    }

    public static double[] preRotateAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_scalar_mulAdd(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
        double _rotx = rot[rotOffset];
        double _roty = rot[rotOffset + 1];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = -_roty;
        double _t4 = _rotx + _rotx;
        double _t5 = _roty + _roty;
        double _t6 = _rotz + _rotz;
        double _t7 = _rotw * _t5;
        double _t8 = _rotw * _t6;
        double _t10 = _rotw * _t4;
        double _t11 = java.lang.Math.fma(-_rotz, _t6, 1.0);
        return preRotateAround_scalar_sae33137_1_fma(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_pivotz, -_rotx, _t4, _t5, _rotz * _t6, _t11, java.lang.Math.fma(_rotz, _t4, _t7), java.lang.Math.fma(_roty, _t4, _t8), java.lang.Math.fma(_rotz, _t5, _t10), java.lang.Math.fma(_roty, _t4, -_t8), java.lang.Math.fma(_rotz, _t5, -_t10), java.lang.Math.fma(_rotz, _t4, -_t7), java.lang.Math.fma(_t0, _t5, _t11));
    }

    /** {@code preRotateAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _rotx = rot[rotOffset];
        double _roty = rot[rotOffset + 1];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = -_roty;
        double _t4 = _rotx + _rotx;
        double _t5 = _roty + _roty;
        double _t6 = _rotz + _rotz;
        double _t7 = _rotw * _t5;
        double _t8 = _rotw * _t6;
        double _t10 = _rotw * _t4;
        double _t11 = 1.0 - _rotz * _t6;
        return preRotateAround_scalar_sae33137_1_mulAdd(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_pivotz, -_rotx, _t4, _t5, _rotz * _t6, _t11, _rotz * _t4 + _t7, _roty * _t4 + _t8, _rotz * _t5 + _t10, _roty * _t4 - _t8, _rotz * _t5 - _t10, _rotz * _t4 - _t7, _t0 * _t5 + _t11);
    }

    /** Piece 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_1_fma(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t11, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = java.lang.Math.fma(_t3, _t4, _t11);
        dest[destOffset] = java.lang.Math.fma(_self20, _t13, java.lang.Math.fma(_self00, _t19, _self10 * _t16));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t13, java.lang.Math.fma(_self01, _t19, _self11 * _t16));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self02, _t19, _self12 * _t16));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t13, java.lang.Math.fma(_self03, _t19, _self13 * _t16)) + java.lang.Math.fma(_t2, _t13, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t5, _t9), -_pivoty * _t16));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t17, java.lang.Math.fma(_self00, _t14, _self10 * _t20));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t17, java.lang.Math.fma(_self01, _t14, _self11 * _t20));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self02, _t14, _self12 * _t20));
        return preRotateAround_scalar_sae33137_2_fma(dest, destOffset, _rotx, _roty, _pivotx, _pivoty, _pivotz, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t2, _t4, _t5, _t9, _t14, _t15, _t17, _t18, _t20, java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0)));
    }

    /** Piece 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_1_mulAdd(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t11, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = _t3 * _t4 + _t11;
        dest[destOffset] = _self20 * _t13 + (_self00 * _t19 + _self10 * _t16);
        dest[destOffset + 1] = _self21 * _t13 + (_self01 * _t19 + _self11 * _t16);
        dest[destOffset + 2] = _self22 * _t13 + (_self02 * _t19 + _self12 * _t16);
        dest[destOffset + 3] = _self23 * _t13 + (_self03 * _t19 + _self13 * _t16) + (_t2 * _t13 + (_pivotx * (_roty * _t5 + _t9) - _pivoty * _t16));
        dest[destOffset + 4] = _self20 * _t17 + (_self00 * _t14 + _self10 * _t20);
        dest[destOffset + 5] = _self21 * _t17 + (_self01 * _t14 + _self11 * _t20);
        dest[destOffset + 6] = _self22 * _t17 + (_self02 * _t14 + _self12 * _t20);
        return preRotateAround_scalar_sae33137_2_mulAdd(dest, destOffset, _rotx, _roty, _pivotx, _pivoty, _pivotz, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t2, _t4, _t5, _t9, _t14, _t15, _t17, _t18, _t20, _t3 * _t4 + (_t0 * _t5 + 1.0));
    }

    /** Piece 3 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_2_fma(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t2, double _t4, double _t5, double _t9, double _t14, double _t15, double _t17, double _t18, double _t20, double _t21) {
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t17, java.lang.Math.fma(_self03, _t14, _self13 * _t20)) + java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t4, _t9), -_pivotx * _t14));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t21, java.lang.Math.fma(_self00, _t18, _self10 * _t15));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t21, java.lang.Math.fma(_self01, _t18, _self11 * _t15));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self02, _t18, _self12 * _t15));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t21, java.lang.Math.fma(_self03, _t18, _self13 * _t15)) + java.lang.Math.fma(-_pivoty, _t15, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t4, _roty * _t5), -_pivotx * _t18));
        return dest;
    }

    /** Piece 3 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_2_mulAdd(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t2, double _t4, double _t5, double _t9, double _t14, double _t15, double _t17, double _t18, double _t20, double _t21) {
        dest[destOffset + 7] = _self23 * _t17 + (_self03 * _t14 + _self13 * _t20) + (_t2 * _t17 + (_pivoty * (_rotx * _t4 + _t9) - _pivotx * _t14));
        dest[destOffset + 8] = _self20 * _t21 + (_self00 * _t18 + _self10 * _t15);
        dest[destOffset + 9] = _self21 * _t21 + (_self01 * _t18 + _self11 * _t15);
        dest[destOffset + 10] = _self22 * _t21 + (_self02 * _t18 + _self12 * _t15);
        dest[destOffset + 11] = _self23 * _t21 + (_self03 * _t18 + _self13 * _t15) + (_pivotz * (_rotx * _t4 + _roty * _t5) - _pivotx * _t18 - _pivoty * _t15);
        return dest;
    }

    public static double[] preRotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return preRotateAxis_scalar_sbea7a0a6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisZ, _t14, -_t8));
    }

    /** {@code preRotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        return preRotateAxis_scalar_sbea7a0a6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], axisX * _t14 + _t0, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, axisZ * _t14 + _t8, axisY * _t14 + _t9, axisZ * _t15 + _t10, axisY * _t14 - _t9, axisZ * _t15 - _t10, axisZ * _t14 - _t8);
    }

    /**
     * Piece 2 of {@code preRotateAxis_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateAxis}; reached only through it.
     */
    private static double[] preRotateAxis_scalar_sbea7a0a6_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest[destOffset] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t20, java.lang.Math.fma(_self03, _t17, _self13 * _t23));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t24, java.lang.Math.fma(_self03, _t21, _self13 * _t18));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t19, java.lang.Math.fma(_self03, _t25, _self13 * _t22));
        return dest;
    }

    /**
     * Piece 2 of {@code preRotateAxis_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateAxis}; reached only through it.
     */
    private static double[] preRotateAxis_scalar_sbea7a0a6_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest[destOffset] = _self20 * _t20 + (_self00 * _t17 + _self10 * _t23);
        dest[destOffset + 1] = _self21 * _t20 + (_self01 * _t17 + _self11 * _t23);
        dest[destOffset + 2] = _self22 * _t20 + (_self02 * _t17 + _self12 * _t23);
        dest[destOffset + 3] = _self23 * _t20 + (_self03 * _t17 + _self13 * _t23);
        dest[destOffset + 4] = _self20 * _t24 + (_self00 * _t21 + _self10 * _t18);
        dest[destOffset + 5] = _self21 * _t24 + (_self01 * _t21 + _self11 * _t18);
        dest[destOffset + 6] = _self22 * _t24 + (_self02 * _t21 + _self12 * _t18);
        dest[destOffset + 7] = _self23 * _t24 + (_self03 * _t21 + _self13 * _t18);
        dest[destOffset + 8] = _self20 * _t19 + (_self00 * _t25 + _self10 * _t22);
        dest[destOffset + 9] = _self21 * _t19 + (_self01 * _t25 + _self11 * _t22);
        dest[destOffset + 10] = _self22 * _t19 + (_self02 * _t25 + _self12 * _t22);
        dest[destOffset + 11] = _self23 * _t19 + (_self03 * _t25 + _self13 * _t22);
        return dest;
    }

    public static double[] preRotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_scalar_sbea7a0a6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10), java.lang.Math.fma(_axisz, _t14, -_t8));
    }

    /** {@code preRotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return preRotateAxis_scalar_sbea7a0a6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisz * _t14 + _t8, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisy * _t14 - _t9, _axisz * _t15 - _t10, _axisz * _t14 - _t8);
    }

    public static double[] preRotateQuat_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateQuat_scalar_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        double _t6 = qW * _t4;
        double _t7 = qW * _t5;
        double _t8 = qW * _t3;
        double _t9 = java.lang.Math.fma(-qZ, _t5, 1.0);
        return preRotateQuat_scalar_sdbf598b9_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(qZ, _t3, _t6), java.lang.Math.fma(qY, _t3, _t7), java.lang.Math.fma(qZ, _t4, _t8), java.lang.Math.fma(qY, _t3, -_t7), java.lang.Math.fma(qZ, _t4, -_t8), java.lang.Math.fma(qZ, _t3, -_t6), java.lang.Math.fma(_t0, _t4, _t9), java.lang.Math.fma(_t2, _t3, _t9), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
    }

    /** {@code preRotateQuat_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateQuat_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        double _t6 = qW * _t4;
        double _t7 = qW * _t5;
        double _t8 = qW * _t3;
        double _t9 = 1.0 - qZ * _t5;
        return preRotateQuat_scalar_sdbf598b9_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], qZ * _t3 + _t6, qY * _t3 + _t7, qZ * _t4 + _t8, qY * _t3 - _t7, qZ * _t4 - _t8, qZ * _t3 - _t6, _t0 * _t4 + _t9, _t2 * _t3 + _t9, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    /**
     * Piece 2 of {@code preRotateQuat_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateQuat}; reached only through it.
     */
    private static double[] preRotateQuat_scalar_sdbf598b9_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        dest[destOffset] = java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t17, _self10 * _t14));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t17, _self11 * _t14));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t17, _self12 * _t14));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t11, java.lang.Math.fma(_self03, _t17, _self13 * _t14));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t15, java.lang.Math.fma(_self00, _t12, _self10 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t15, java.lang.Math.fma(_self01, _t12, _self11 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self02, _t12, _self12 * _t18));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t15, java.lang.Math.fma(_self03, _t12, _self13 * _t18));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t16, _self10 * _t13));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t16, _self11 * _t13));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t16, _self12 * _t13));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t19, java.lang.Math.fma(_self03, _t16, _self13 * _t13));
        return dest;
    }

    /**
     * Piece 2 of {@code preRotateQuat_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateQuat}; reached only through it.
     */
    private static double[] preRotateQuat_scalar_sdbf598b9_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        dest[destOffset] = _self20 * _t11 + (_self00 * _t17 + _self10 * _t14);
        dest[destOffset + 1] = _self21 * _t11 + (_self01 * _t17 + _self11 * _t14);
        dest[destOffset + 2] = _self22 * _t11 + (_self02 * _t17 + _self12 * _t14);
        dest[destOffset + 3] = _self23 * _t11 + (_self03 * _t17 + _self13 * _t14);
        dest[destOffset + 4] = _self20 * _t15 + (_self00 * _t12 + _self10 * _t18);
        dest[destOffset + 5] = _self21 * _t15 + (_self01 * _t12 + _self11 * _t18);
        dest[destOffset + 6] = _self22 * _t15 + (_self02 * _t12 + _self12 * _t18);
        dest[destOffset + 7] = _self23 * _t15 + (_self03 * _t12 + _self13 * _t18);
        dest[destOffset + 8] = _self20 * _t19 + (_self00 * _t16 + _self10 * _t13);
        dest[destOffset + 9] = _self21 * _t19 + (_self01 * _t16 + _self11 * _t13);
        dest[destOffset + 10] = _self22 * _t19 + (_self02 * _t16 + _self12 * _t13);
        dest[destOffset + 11] = _self23 * _t19 + (_self03 * _t16 + _self13 * _t13);
        return dest;
    }

    public static double[] preRotateQuat_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateQuat_scalar_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
        double _qx = q[qOffset];
        double _qy = q[qOffset + 1];
        double _qz = q[qOffset + 2];
        double _qw = q[qOffset + 3];
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t5;
        double _t8 = _qw * _t3;
        double _t9 = java.lang.Math.fma(-_qz, _t5, 1.0);
        return preRotateQuat_scalar_sdbf598b9_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_qz, _t3, _t6), java.lang.Math.fma(_qy, _t3, _t7), java.lang.Math.fma(_qz, _t4, _t8), java.lang.Math.fma(_qy, _t3, -_t7), java.lang.Math.fma(_qz, _t4, -_t8), java.lang.Math.fma(_qz, _t3, -_t6), java.lang.Math.fma(_t0, _t4, _t9), java.lang.Math.fma(_t2, _t3, _t9), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
    }

    /** {@code preRotateQuat_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateQuat_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qx = q[qOffset];
        double _qy = q[qOffset + 1];
        double _qz = q[qOffset + 2];
        double _qw = q[qOffset + 3];
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t5;
        double _t8 = _qw * _t3;
        double _t9 = 1.0 - _qz * _t5;
        return preRotateQuat_scalar_sdbf598b9_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _qz * _t3 + _t6, _qy * _t3 + _t7, _qz * _t4 + _t8, _qy * _t3 - _t7, _qz * _t4 - _t8, _qz * _t3 - _t6, _t0 * _t4 + _t9, _t2 * _t3 + _t9, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    public static double[] preRotateX_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_scalar_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self10, _t0, -(_self20 * _t1));
        dest[destOffset + 5] = java.lang.Math.fma(_self11, _t0, -(_self21 * _t1));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t0, -(_self22 * _t1));
        dest[destOffset + 7] = java.lang.Math.fma(_self13, _t0, -(_self23 * _t1));
        dest[destOffset + 8] = java.lang.Math.fma(_self10, _t1, _self20 * _t0);
        dest[destOffset + 9] = java.lang.Math.fma(_self11, _t1, _self21 * _t0);
        dest[destOffset + 10] = java.lang.Math.fma(_self12, _t1, _self22 * _t0);
        dest[destOffset + 11] = java.lang.Math.fma(_self13, _t1, _self23 * _t0);
        return dest;
    }

    /** {@code preRotateX_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateX_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self10 * _t0 - _self20 * _t1;
        dest[destOffset + 5] = _self11 * _t0 - _self21 * _t1;
        dest[destOffset + 6] = _self12 * _t0 - _self22 * _t1;
        dest[destOffset + 7] = _self13 * _t0 - _self23 * _t1;
        dest[destOffset + 8] = _self10 * _t1 + _self20 * _t0;
        dest[destOffset + 9] = _self11 * _t1 + _self21 * _t0;
        dest[destOffset + 10] = _self12 * _t1 + _self22 * _t0;
        dest[destOffset + 11] = _self13 * _t1 + _self23 * _t0;
        return dest;
    }

    public static double[] preRotateY_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_scalar_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, _self20 * _t1);
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t0, _self21 * _t1);
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t0, _self22 * _t1);
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t0, _self23 * _t1);
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t0, -(_self00 * _t1));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t0, -(_self01 * _t1));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t0, -(_self02 * _t1));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t0, -(_self03 * _t1));
        return dest;
    }

    /** {@code preRotateY_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateY_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 + _self20 * _t1;
        dest[destOffset + 1] = _self01 * _t0 + _self21 * _t1;
        dest[destOffset + 2] = _self02 * _t0 + _self22 * _t1;
        dest[destOffset + 3] = _self03 * _t0 + _self23 * _t1;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self20 * _t0 - _self00 * _t1;
        dest[destOffset + 9] = _self21 * _t0 - _self01 * _t1;
        dest[destOffset + 10] = _self22 * _t0 - _self02 * _t1;
        dest[destOffset + 11] = _self23 * _t0 - _self03 * _t1;
        return dest;
    }

    public static double[] preRotateZ_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateZ_scalar_mulAdd(dest, destOffset, src, srcOffset, angle);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, -(_self10 * _t1));
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t0, -(_self11 * _t1));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t0, -(_self12 * _t1));
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t0, -(_self13 * _t1));
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _t1, _self10 * _t0);
        dest[destOffset + 5] = java.lang.Math.fma(_self01, _t1, _self11 * _t0);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t1, _self12 * _t0);
        dest[destOffset + 7] = java.lang.Math.fma(_self03, _t1, _self13 * _t0);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** {@code preRotateZ_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateZ_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 - _self10 * _t1;
        dest[destOffset + 1] = _self01 * _t0 - _self11 * _t1;
        dest[destOffset + 2] = _self02 * _t0 - _self12 * _t1;
        dest[destOffset + 3] = _self03 * _t0 - _self13 * _t1;
        dest[destOffset + 4] = _self00 * _t1 + _self10 * _t0;
        dest[destOffset + 5] = _self01 * _t1 + _self11 * _t0;
        dest[destOffset + 6] = _self02 * _t1 + _self12 * _t0;
        dest[destOffset + 7] = _self03 * _t1 + _self13 * _t0;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] preScale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = src[srcOffset] * vX;
        dest[destOffset + 1] = _self01 * vX;
        dest[destOffset + 2] = _self02 * vX;
        dest[destOffset + 3] = _self03 * vX;
        dest[destOffset + 4] = _self10 * vY;
        dest[destOffset + 5] = _self11 * vY;
        dest[destOffset + 6] = _self12 * vY;
        dest[destOffset + 7] = _self13 * vY;
        dest[destOffset + 8] = _self20 * vZ;
        dest[destOffset + 9] = _self21 * vZ;
        dest[destOffset + 10] = _self22 * vZ;
        dest[destOffset + 11] = _self23 * vZ;
        return dest;
    }

    public static double[] preScale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = src[srcOffset] * _vx;
        dest[destOffset + 1] = _self01 * _vx;
        dest[destOffset + 2] = _self02 * _vx;
        dest[destOffset + 3] = _self03 * _vx;
        dest[destOffset + 4] = _self10 * _vy;
        dest[destOffset + 5] = _self11 * _vy;
        dest[destOffset + 6] = _self12 * _vy;
        dest[destOffset + 7] = _self13 * _vy;
        dest[destOffset + 8] = _self20 * _vz;
        dest[destOffset + 9] = _self21 * _vz;
        dest[destOffset + 10] = _self22 * _vz;
        dest[destOffset + 11] = _self23 * _vz;
        return dest;
    }

    public static double[] preScale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double s) {
        for (int _i = 0; _i < 12; _i++) {
            dest[destOffset + _i] = s * src[srcOffset + _i];
        }
        return dest;
    }

    public static double[] preScaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        dest[destOffset] = s * src[srcOffset];
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(s, _self03, pivotX * _t0);
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(s, _self13, pivotY * _t0);
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(s, _self23, pivotZ * _t0);
        return dest;
    }

    /** {@code preScaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preScaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        dest[destOffset] = s * src[srcOffset];
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = s * _self03 + pivotX * _t0;
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = s * _self13 + pivotY * _t0;
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = s * _self23 + pivotZ * _t0;
        return dest;
    }

    public static double[] preScaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        dest[destOffset] = s * src[srcOffset];
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(s, _self03, _pivotx * _t0);
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(s, _self13, _pivoty * _t0);
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(s, _self23, _pivotz * _t0);
        return dest;
    }

    /** {@code preScaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preScaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        dest[destOffset] = s * src[srcOffset];
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = s * _self03 + _pivotx * _t0;
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = s * _self13 + _pivoty * _t0;
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = s * _self23 + _pivotz * _t0;
        return dest;
    }

    public static double[] preScaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = sX * src[srcOffset];
        dest[destOffset + 1] = sX * _self01;
        dest[destOffset + 2] = sX * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(pivotX, 1.0 - sX, sX * _self03);
        dest[destOffset + 4] = sY * _self10;
        dest[destOffset + 5] = sY * _self11;
        dest[destOffset + 6] = sY * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(pivotY, 1.0 - sY, sY * _self13);
        dest[destOffset + 8] = sZ * _self20;
        dest[destOffset + 9] = sZ * _self21;
        dest[destOffset + 10] = sZ * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(pivotZ, 1.0 - sZ, sZ * _self23);
        return dest;
    }

    /** {@code preScaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preScaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = sX * src[srcOffset];
        dest[destOffset + 1] = sX * _self01;
        dest[destOffset + 2] = sX * _self02;
        dest[destOffset + 3] = pivotX * (1.0 - sX) + sX * _self03;
        dest[destOffset + 4] = sY * _self10;
        dest[destOffset + 5] = sY * _self11;
        dest[destOffset + 6] = sY * _self12;
        dest[destOffset + 7] = pivotY * (1.0 - sY) + sY * _self13;
        dest[destOffset + 8] = sZ * _self20;
        dest[destOffset + 9] = sZ * _self21;
        dest[destOffset + 10] = sZ * _self22;
        dest[destOffset + 11] = pivotZ * (1.0 - sZ) + sZ * _self23;
        return dest;
    }

    public static double[] preScaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_scalar_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@code preScaleAround_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preScaleAround_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = _sx * src[srcOffset];
        dest[destOffset + 1] = _sx * _self01;
        dest[destOffset + 2] = _sx * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_pivotx, 1.0 - _sx, _sx * _self03);
        dest[destOffset + 4] = _sy * _self10;
        dest[destOffset + 5] = _sy * _self11;
        dest[destOffset + 6] = _sy * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_pivoty, 1.0 - _sy, _sy * _self13);
        dest[destOffset + 8] = _sz * _self20;
        dest[destOffset + 9] = _sz * _self21;
        dest[destOffset + 10] = _sz * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_pivotz, 1.0 - _sz, _sz * _self23);
        return dest;
    }

    /** {@code preScaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preScaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = _sx * src[srcOffset];
        dest[destOffset + 1] = _sx * _self01;
        dest[destOffset + 2] = _sx * _self02;
        dest[destOffset + 3] = _pivotx * (1.0 - _sx) + _sx * _self03;
        dest[destOffset + 4] = _sy * _self10;
        dest[destOffset + 5] = _sy * _self11;
        dest[destOffset + 6] = _sy * _self12;
        dest[destOffset + 7] = _pivoty * (1.0 - _sy) + _sy * _self13;
        dest[destOffset + 8] = _sz * _self20;
        dest[destOffset + 9] = _sz * _self21;
        dest[destOffset + 10] = _sz * _self22;
        dest[destOffset + 11] = _pivotz * (1.0 - _sz) + _sz * _self23;
        return dest;
    }

    public static double[] preTranslate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self03 + vX;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13 + vY;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23 + vZ;
        return dest;
    }

    public static double[] preTranslate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self03 + _vx;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13 + _vy;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23 + _vz;
        return dest;
    }

    public static double[] reflect_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return reflect_scalar_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = -2.0 * normalX;
        double _t1 = -2.0 * normalY;
        double _t3 = normalZ * _t0;
        double _t4 = normalY * _t0;
        double _t5 = normalZ * _t1;
        double _t6 = java.lang.Math.fma(normalX, _t0, 1.0);
        double _t7 = java.lang.Math.fma(normalY, _t1, 1.0);
        double _t8 = java.lang.Math.fma(normalZ, -2.0 * normalZ, 1.0);
        dest[destOffset] = java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self00, _t6, _self01 * _t4));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t5, java.lang.Math.fma(_self00, _t4, _self01 * _t7));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t3, _self01 * _t5));
        dest[destOffset + 3] = _self03;
        return reflect_scalar_s966b1270_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5, _t6, _t7, _t8);
    }

    /** {@code reflect_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] reflect_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = -2.0 * normalX;
        double _t1 = -2.0 * normalY;
        double _t3 = normalZ * _t0;
        double _t4 = normalY * _t0;
        double _t5 = normalZ * _t1;
        double _t6 = normalX * _t0 + 1.0;
        double _t7 = normalY * _t1 + 1.0;
        double _t8 = normalZ * (-2.0 * normalZ) + 1.0;
        dest[destOffset] = _self02 * _t3 + (_self00 * _t6 + _self01 * _t4);
        dest[destOffset + 1] = _self02 * _t5 + (_self00 * _t4 + _self01 * _t7);
        dest[destOffset + 2] = _self02 * _t8 + (_self00 * _t3 + _self01 * _t5);
        dest[destOffset + 3] = _self03;
        return reflect_scalar_s966b1270_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5, _t6, _t7, _t8);
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s966b1270_1_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8) {
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self10, _t6, _self11 * _t4));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t5, java.lang.Math.fma(_self10, _t4, _self11 * _t7));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t3, _self11 * _t5));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self20, _t6, _self21 * _t4));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t5, java.lang.Math.fma(_self20, _t4, _self21 * _t7));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t3, _self21 * _t5));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s966b1270_1_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8) {
        dest[destOffset + 4] = _self12 * _t3 + (_self10 * _t6 + _self11 * _t4);
        dest[destOffset + 5] = _self12 * _t5 + (_self10 * _t4 + _self11 * _t7);
        dest[destOffset + 6] = _self12 * _t8 + (_self10 * _t3 + _self11 * _t5);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t3 + (_self20 * _t6 + _self21 * _t4);
        dest[destOffset + 9] = _self22 * _t5 + (_self20 * _t4 + _self21 * _t7);
        dest[destOffset + 10] = _self22 * _t8 + (_self20 * _t3 + _self21 * _t5);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] reflect_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return reflect_scalar_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset);
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _normalz = normal[normalOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = -2.0 * _normalx;
        double _t1 = -2.0 * _normaly;
        double _t3 = _normalz * _t0;
        double _t4 = _normaly * _t0;
        double _t5 = _normalz * _t1;
        double _t6 = java.lang.Math.fma(_normalx, _t0, 1.0);
        double _t7 = java.lang.Math.fma(_normaly, _t1, 1.0);
        dest[destOffset] = java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self00, _t6, _self01 * _t4));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t5, java.lang.Math.fma(_self00, _t4, _self01 * _t7));
        return reflect_scalar_s3742c39c_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5, _t6, _t7, java.lang.Math.fma(_normalz, -2.0 * _normalz, 1.0));
    }

    /** {@code reflect_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] reflect_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _normalz = normal[normalOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = -2.0 * _normalx;
        double _t1 = -2.0 * _normaly;
        double _t3 = _normalz * _t0;
        double _t4 = _normaly * _t0;
        double _t5 = _normalz * _t1;
        double _t6 = _normalx * _t0 + 1.0;
        double _t7 = _normaly * _t1 + 1.0;
        dest[destOffset] = _self02 * _t3 + (_self00 * _t6 + _self01 * _t4);
        dest[destOffset + 1] = _self02 * _t5 + (_self00 * _t4 + _self01 * _t7);
        return reflect_scalar_s3742c39c_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5, _t6, _t7, _normalz * (-2.0 * _normalz) + 1.0);
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s3742c39c_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8) {
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t3, _self01 * _t5));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self10, _t6, _self11 * _t4));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t5, java.lang.Math.fma(_self10, _t4, _self11 * _t7));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t3, _self11 * _t5));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self20, _t6, _self21 * _t4));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t5, java.lang.Math.fma(_self20, _t4, _self21 * _t7));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t3, _self21 * _t5));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s3742c39c_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8) {
        dest[destOffset + 2] = _self02 * _t8 + (_self00 * _t3 + _self01 * _t5);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t3 + (_self10 * _t6 + _self11 * _t4);
        dest[destOffset + 5] = _self12 * _t5 + (_self10 * _t4 + _self11 * _t7);
        dest[destOffset + 6] = _self12 * _t8 + (_self10 * _t3 + _self11 * _t5);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t3 + (_self20 * _t6 + _self21 * _t4);
        dest[destOffset + 9] = _self22 * _t5 + (_self20 * _t4 + _self21 * _t7);
        dest[destOffset + 10] = _self22 * _t8 + (_self20 * _t3 + _self21 * _t5);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        double _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        return rotateAxis_scalar_s17fb56c1_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisZ, _t14, -_t8), java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10));
    }

    /** {@code rotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t8 = axisY * _t1;
        double _t9 = axisZ * _t1;
        double _t10 = axisX * _t1;
        double _t14 = axisX * (1 - _t0);
        double _t15 = axisY * (1 - _t0);
        return rotateAxis_scalar_s17fb56c1_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], axisX * _t14 + _t0, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, axisY * _t14 + _t9, axisZ * _t15 + _t10, axisZ * _t14 + _t8, axisZ * _t14 - _t8, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /**
     * Piece 2 of {@code rotateAxis_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateAxis}; reached only through it.
     */
    private static double[] rotateAxis_scalar_s17fb56c1_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest[destOffset] = java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code rotateAxis_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateAxis}; reached only through it.
     */
    private static double[] rotateAxis_scalar_s17fb56c1_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25) {
        dest[destOffset] = _self02 * _t23 + (_self00 * _t17 + _self01 * _t20);
        dest[destOffset + 1] = _self02 * _t21 + (_self00 * _t24 + _self01 * _t18);
        dest[destOffset + 2] = _self02 * _t19 + (_self00 * _t22 + _self01 * _t25);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t23 + (_self10 * _t17 + _self11 * _t20);
        dest[destOffset + 5] = _self12 * _t21 + (_self10 * _t24 + _self11 * _t18);
        dest[destOffset + 6] = _self12 * _t19 + (_self10 * _t22 + _self11 * _t25);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t23 + (_self20 * _t17 + _self21 * _t20);
        dest[destOffset + 9] = _self22 * _t21 + (_self20 * _t24 + _self21 * _t18);
        dest[destOffset + 10] = _self22 * _t19 + (_self20 * _t22 + _self21 * _t25);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        double _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_scalar_s17fb56c1_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisz, _t14, -_t8), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10));
    }

    /** {@code rotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t8 = _axisy * _t1;
        double _t9 = _axisz * _t1;
        double _t10 = _axisx * _t1;
        double _t14 = _axisx * (1 - _t0);
        double _t15 = _axisy * (1 - _t0);
        return rotateAxis_scalar_s17fb56c1_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisz * _t14 + _t8, _axisz * _t14 - _t8, _axisy * _t14 - _t9, _axisz * _t15 - _t10);
    }

    public static double[] rotateQuat_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateQuat_scalar_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        double _t6 = qW * _t4;
        double _t7 = qW * _t5;
        double _t8 = qW * _t3;
        double _t9 = java.lang.Math.fma(-qZ, _t5, 1.0);
        return rotateQuat_scalar_se37743d6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(qY, _t3, _t7), java.lang.Math.fma(qZ, _t4, _t8), java.lang.Math.fma(qZ, _t3, _t6), java.lang.Math.fma(qZ, _t3, -_t6), java.lang.Math.fma(qY, _t3, -_t7), java.lang.Math.fma(qZ, _t4, -_t8), java.lang.Math.fma(_t0, _t4, _t9), java.lang.Math.fma(_t2, _t3, _t9), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
    }

    /** {@code rotateQuat_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateQuat_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t0 = -qY;
        double _t2 = -qX;
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        double _t6 = qW * _t4;
        double _t7 = qW * _t5;
        double _t8 = qW * _t3;
        double _t9 = 1.0 - qZ * _t5;
        return rotateQuat_scalar_se37743d6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], qY * _t3 + _t7, qZ * _t4 + _t8, qZ * _t3 + _t6, qZ * _t3 - _t6, qY * _t3 - _t7, qZ * _t4 - _t8, _t0 * _t4 + _t9, _t2 * _t3 + _t9, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    /**
     * Piece 2 of {@code rotateQuat_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateQuat}; reached only through it.
     */
    private static double[] rotateQuat_scalar_se37743d6_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        dest[destOffset] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t17, _self01 * _t11));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t15, _self01 * _t18));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t13, _self01 * _t16));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t17, _self11 * _t11));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t15, _self11 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t13, _self11 * _t16));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t17, _self21 * _t11));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t15, _self21 * _t18));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t13, _self21 * _t16));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code rotateQuat_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateQuat}; reached only through it.
     */
    private static double[] rotateQuat_scalar_se37743d6_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19) {
        dest[destOffset] = _self02 * _t14 + (_self00 * _t17 + _self01 * _t11);
        dest[destOffset + 1] = _self02 * _t12 + (_self00 * _t15 + _self01 * _t18);
        dest[destOffset + 2] = _self02 * _t19 + (_self00 * _t13 + _self01 * _t16);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t14 + (_self10 * _t17 + _self11 * _t11);
        dest[destOffset + 5] = _self12 * _t12 + (_self10 * _t15 + _self11 * _t18);
        dest[destOffset + 6] = _self12 * _t19 + (_self10 * _t13 + _self11 * _t16);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t17 + _self21 * _t11);
        dest[destOffset + 9] = _self22 * _t12 + (_self20 * _t15 + _self21 * _t18);
        dest[destOffset + 10] = _self22 * _t19 + (_self20 * _t13 + _self21 * _t16);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateQuat_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateQuat_scalar_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
        double _qx = q[qOffset];
        double _qy = q[qOffset + 1];
        double _qz = q[qOffset + 2];
        double _qw = q[qOffset + 3];
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t5;
        double _t8 = _qw * _t3;
        double _t9 = java.lang.Math.fma(-_qz, _t5, 1.0);
        return rotateQuat_scalar_se37743d6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_qy, _t3, _t7), java.lang.Math.fma(_qz, _t4, _t8), java.lang.Math.fma(_qz, _t3, _t6), java.lang.Math.fma(_qz, _t3, -_t6), java.lang.Math.fma(_qy, _t3, -_t7), java.lang.Math.fma(_qz, _t4, -_t8), java.lang.Math.fma(_t0, _t4, _t9), java.lang.Math.fma(_t2, _t3, _t9), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
    }

    /** {@code rotateQuat_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateQuat_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qx = q[qOffset];
        double _qy = q[qOffset + 1];
        double _qz = q[qOffset + 2];
        double _qw = q[qOffset + 3];
        double _t0 = -_qy;
        double _t2 = -_qx;
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        double _t6 = _qw * _t4;
        double _t7 = _qw * _t5;
        double _t8 = _qw * _t3;
        double _t9 = 1.0 - _qz * _t5;
        return rotateQuat_scalar_se37743d6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _qy * _t3 + _t7, _qz * _t4 + _t8, _qz * _t3 + _t6, _qz * _t3 - _t6, _qy * _t3 - _t7, _qz * _t4 - _t8, _t0 * _t4 + _t9, _t2 * _t3 + _t9, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /**
     * Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code rotateTowards}; reached only through it.
     */
    private static double[] rotateTowards_scalar_s1d7f1555_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        double _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        double _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code rotateTowards}; reached only through it.
     */
    private static double[] rotateTowards_scalar_s1d7f1555_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        double _t35 = _t12 * _t28 - _t13 * _t27;
        double _t36 = _t13 * _t26 - _t14 * _t28;
        double _t37 = _t14 * _t27 - _t12 * _t26;
        dest[destOffset] = _self02 * _t26 + (_self00 * _t27 + _self01 * _t28);
        dest[destOffset + 1] = _self02 * _t35 + (_self00 * _t36 + _self01 * _t37);
        dest[destOffset + 2] = _self02 * _t14 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t26 + (_self10 * _t27 + _self11 * _t28);
        dest[destOffset + 5] = _self12 * _t35 + (_self10 * _t36 + _self11 * _t37);
        dest[destOffset + 6] = _self12 * _t14 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t26 + (_self20 * _t27 + _self21 * _t28);
        dest[destOffset + 9] = _self22 * _t35 + (_self20 * _t36 + _self21 * _t37);
        dest[destOffset + 10] = _self22 * _t14 + (_self20 * _t12 + _self21 * _t13);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code rotateTowards_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code rotateTowards_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t19 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        return rotateTowards_scalar_s1d7f1555_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static double[] scale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = src[srcOffset + _lo] * vX;
            dest[destOffset + _lo + 1] = _eself1 * vY;
            dest[destOffset + _lo + 2] = _eself2 * vZ;
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] scale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = src[srcOffset + _lo] * _vx;
            dest[destOffset + _lo + 1] = _eself1 * _vy;
            dest[destOffset + _lo + 2] = _eself2 * _vz;
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] scale_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 4;
            double _eself1 = src[srcOffset + _lo + 1];
            double _eself2 = src[srcOffset + _lo + 2];
            double _eself3 = src[srcOffset + _lo + 3];
            dest[destOffset + _lo] = s * src[srcOffset + _lo];
            dest[destOffset + _lo + 1] = s * _eself1;
            dest[destOffset + _lo + 2] = s * _eself2;
            dest[destOffset + _lo + 3] = _eself3;
        }
        return dest;
    }

    public static double[] scaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_scalar_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
        return scaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
    }

    /** {@code scaleAround_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        double _t3 = pivotZ * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, java.lang.Math.fma(_self02, _t3, _self03)));
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, java.lang.Math.fma(_self12, _t3, _self13)));
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, java.lang.Math.fma(_self22, _t3, _self23)));
        return dest;
    }

    /** {@code scaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        double _t3 = pivotZ * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = _self00 * _t1 + (_self01 * _t2 + (_self02 * _t3 + _self03));
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = _self10 * _t1 + (_self11 * _t2 + (_self12 * _t3 + _self13));
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = _self20 * _t1 + (_self21 * _t2 + (_self22 * _t3 + _self23));
        return dest;
    }

    public static double[] scaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_scalar_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return scaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@code scaleAround_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        double _t1 = pivot[pivotOffset] * _t0;
        double _t2 = pivot[pivotOffset + 1] * _t0;
        double _t3 = pivot[pivotOffset + 2] * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, java.lang.Math.fma(_self02, _t3, _self03)));
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, java.lang.Math.fma(_self12, _t3, _self13)));
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, java.lang.Math.fma(_self22, _t3, _self23)));
        return dest;
    }

    /** {@code scaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t0 = 1.0 - s;
        double _t1 = pivot[pivotOffset] * _t0;
        double _t2 = pivot[pivotOffset + 1] * _t0;
        double _t3 = pivot[pivotOffset + 2] * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self01;
        dest[destOffset + 2] = s * _self02;
        dest[destOffset + 3] = _self00 * _t1 + (_self01 * _t2 + (_self02 * _t3 + _self03));
        dest[destOffset + 4] = s * _self10;
        dest[destOffset + 5] = s * _self11;
        dest[destOffset + 6] = s * _self12;
        dest[destOffset + 7] = _self10 * _t1 + (_self11 * _t2 + (_self12 * _t3 + _self13));
        dest[destOffset + 8] = s * _self20;
        dest[destOffset + 9] = s * _self21;
        dest[destOffset + 10] = s * _self22;
        dest[destOffset + 11] = _self20 * _t1 + (_self21 * _t2 + (_self22 * _t3 + _self23));
        return dest;
    }

    public static double[] scaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_scalar_fma(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        return scaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
    }

    /** {@code scaleAround_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t3 = java.lang.Math.fma(-pivotX, sX, pivotX);
        double _t4 = java.lang.Math.fma(-pivotY, sY, pivotY);
        double _t5 = java.lang.Math.fma(-pivotZ, sZ, pivotZ);
        dest[destOffset] = sX * _self00;
        dest[destOffset + 1] = sY * _self01;
        dest[destOffset + 2] = sZ * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t3, java.lang.Math.fma(_self01, _t4, java.lang.Math.fma(_self02, _t5, _self03)));
        dest[destOffset + 4] = sX * _self10;
        dest[destOffset + 5] = sY * _self11;
        dest[destOffset + 6] = sZ * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t3, java.lang.Math.fma(_self11, _t4, java.lang.Math.fma(_self12, _t5, _self13)));
        dest[destOffset + 8] = sX * _self20;
        dest[destOffset + 9] = sY * _self21;
        dest[destOffset + 10] = sZ * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t3, java.lang.Math.fma(_self21, _t4, java.lang.Math.fma(_self22, _t5, _self23)));
        return dest;
    }

    /** {@code scaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t3 = pivotX * (1 - sX);
        double _t4 = pivotY * (1 - sY);
        double _t5 = pivotZ * (1 - sZ);
        dest[destOffset] = sX * _self00;
        dest[destOffset + 1] = sY * _self01;
        dest[destOffset + 2] = sZ * _self02;
        dest[destOffset + 3] = _self00 * _t3 + (_self01 * _t4 + (_self02 * _t5 + _self03));
        dest[destOffset + 4] = sX * _self10;
        dest[destOffset + 5] = sY * _self11;
        dest[destOffset + 6] = sZ * _self12;
        dest[destOffset + 7] = _self10 * _t3 + (_self11 * _t4 + (_self12 * _t5 + _self13));
        dest[destOffset + 8] = sX * _self20;
        dest[destOffset + 9] = sY * _self21;
        dest[destOffset + 10] = sZ * _self22;
        dest[destOffset + 11] = _self20 * _t3 + (_self21 * _t4 + (_self22 * _t5 + _self23));
        return dest;
    }

    public static double[] scaleAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_scalar_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t3 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        double _t4 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        double _t5 = java.lang.Math.fma(-_pivotz, _sz, _pivotz);
        dest[destOffset] = _sx * _self00;
        dest[destOffset + 1] = _sy * _self01;
        dest[destOffset + 2] = _sz * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t3, java.lang.Math.fma(_self01, _t4, java.lang.Math.fma(_self02, _t5, _self03)));
        dest[destOffset + 4] = _sx * _self10;
        dest[destOffset + 5] = _sy * _self11;
        return scaleAround_scalar_s738c02f7_1_fma(dest, destOffset, _sx, _sy, _sz, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5);
    }

    /** {@code scaleAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] scaleAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t3 = pivot[pivotOffset] * (1 - _sx);
        double _t4 = pivot[pivotOffset + 1] * (1 - _sy);
        double _t5 = pivot[pivotOffset + 2] * (1 - _sz);
        dest[destOffset] = _sx * _self00;
        dest[destOffset + 1] = _sy * _self01;
        dest[destOffset + 2] = _sz * _self02;
        dest[destOffset + 3] = _self00 * _t3 + (_self01 * _t4 + (_self02 * _t5 + _self03));
        dest[destOffset + 4] = _sx * _self10;
        dest[destOffset + 5] = _sy * _self11;
        return scaleAround_scalar_s738c02f7_1_mulAdd(dest, destOffset, _sx, _sy, _sz, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t3, _t4, _t5);
    }

    /** Piece 2 of {@code scaleAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] scaleAround_scalar_s738c02f7_1_fma(double[] dest, int destOffset, double _sx, double _sy, double _sz, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5) {
        dest[destOffset + 6] = _sz * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t3, java.lang.Math.fma(_self11, _t4, java.lang.Math.fma(_self12, _t5, _self13)));
        dest[destOffset + 8] = _sx * _self20;
        dest[destOffset + 9] = _sy * _self21;
        dest[destOffset + 10] = _sz * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t3, java.lang.Math.fma(_self21, _t4, java.lang.Math.fma(_self22, _t5, _self23)));
        return dest;
    }

    /** Piece 2 of {@code scaleAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] scaleAround_scalar_s738c02f7_1_mulAdd(double[] dest, int destOffset, double _sx, double _sy, double _sz, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t4, double _t5) {
        dest[destOffset + 6] = _sz * _self12;
        dest[destOffset + 7] = _self10 * _t3 + (_self11 * _t4 + (_self12 * _t5 + _self13));
        dest[destOffset + 8] = _sx * _self20;
        dest[destOffset + 9] = _sy * _self21;
        dest[destOffset + 10] = _sz * _self22;
        dest[destOffset + 11] = _self20 * _t3 + (_self21 * _t4 + (_self22 * _t5 + _self23));
        return dest;
    }

    public static double[] translate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 4;
                double _eself0 = src[srcOffset + _lo];
                double _eself1 = src[srcOffset + _lo + 1];
                double _eself2 = src[srcOffset + _lo + 2];
                double _eself3 = src[srcOffset + _lo + 3];
                dest[destOffset + _lo] = _eself0;
                dest[destOffset + _lo + 1] = _eself1;
                dest[destOffset + _lo + 2] = _eself2;
                dest[destOffset + _lo + 3] = java.lang.Math.fma(_eself0, vX, java.lang.Math.fma(_eself1, vY, java.lang.Math.fma(_eself2, vZ, _eself3)));
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 4;
                double _eself0 = src[srcOffset + _lo];
                double _eself1 = src[srcOffset + _lo + 1];
                double _eself2 = src[srcOffset + _lo + 2];
                double _eself3 = src[srcOffset + _lo + 3];
                dest[destOffset + _lo] = _eself0;
                dest[destOffset + _lo + 1] = _eself1;
                dest[destOffset + _lo + 2] = _eself2;
                dest[destOffset + _lo + 3] = _eself0 * vX + (_eself1 * vY + (_eself2 * vZ + _eself3));
            }
            return dest;
        }
    }

    public static double[] translate_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _vx = v[vOffset];
            double _vy = v[vOffset + 1];
            double _vz = v[vOffset + 2];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 4;
                double _eself0 = src[srcOffset + _lo];
                double _eself1 = src[srcOffset + _lo + 1];
                double _eself2 = src[srcOffset + _lo + 2];
                double _eself3 = src[srcOffset + _lo + 3];
                dest[destOffset + _lo] = _eself0;
                dest[destOffset + _lo + 1] = _eself1;
                dest[destOffset + _lo + 2] = _eself2;
                dest[destOffset + _lo + 3] = java.lang.Math.fma(_eself0, _vx, java.lang.Math.fma(_eself1, _vy, java.lang.Math.fma(_eself2, _vz, _eself3)));
            }
            return dest;
        } else {
            double _vx = v[vOffset];
            double _vy = v[vOffset + 1];
            double _vz = v[vOffset + 2];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 4;
                double _eself0 = src[srcOffset + _lo];
                double _eself1 = src[srcOffset + _lo + 1];
                double _eself2 = src[srcOffset + _lo + 2];
                double _eself3 = src[srcOffset + _lo + 3];
                dest[destOffset + _lo] = _eself0;
                dest[destOffset + _lo + 1] = _eself1;
                dest[destOffset + _lo + 2] = _eself2;
                dest[destOffset + _lo + 3] = _eself0 * _vx + (_eself1 * _vy + (_eself2 * _vz + _eself3));
            }
            return dest;
        }
    }

    public static double[] unproject_no(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_fma(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
    }

    /** {@code unproject_no} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_no_fma(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t9 = -_self01 * _self10;
        double _t10 = -_self02 * _self11;
        double _t11 = -(_self00 * _self12);
        double _t32 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - src[srcOffset + 7];
        return unproject_no_s79cc5d5d_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, java.lang.Math.fma(2.0, winCoordsZ, -1.0 - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - _self03, _t32, -_self01 * _t32, -_self02 * _t32, -(_self00 * _t32), java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9), java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10), java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11));
    }

    /** {@code unproject_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s79cc5d5d_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, 2.0 * winCoordsZ + (-1.0 - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - _self03, (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - src[srcOffset + 7], _self00 * _self11 - _self01 * _self10, _self01 * _self12 - _self02 * _self11, _self02 * _self10 - _self00 * _self12);
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s79cc5d5d_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t24, double _t31, double _t32, double _t37, double _t38, double _t39, double _t40, double _t41, double _t42) {
        double _t51 = java.lang.Math.fma(_self22, _t40, java.lang.Math.fma(_self20, _t41, _self21 * _t42));
        double _t52 = java.lang.Math.abs(_t51);
        double _t53 = java.lang.Math.fma(_self11, _t31, _t37) - java.lang.Math.fma(_self01, _t32, _t37);
        double _t54 = java.lang.Math.fma(_self12, _t31, _t38) - java.lang.Math.fma(_self02, _t32, _t38);
        double _t55 = java.lang.Math.fma(_self10, _t31, _t39) - java.lang.Math.fma(_self00, _t32, _t39);
        double _t56_inv = 1.0 / (_t52 > _t24 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22));
        if (_t52 > _t24) {
            dest[destOffset] = java.lang.Math.fma(_t41, _t15, java.lang.Math.fma(_self22, _t53, -(_self21 * _t54))) * _t56_inv;
            dest[destOffset + 1] = java.lang.Math.fma(_t42, _t15, java.lang.Math.fma(_self20, _t54, -(_self22 * _t55))) * _t56_inv;
            dest[destOffset + 2] = java.lang.Math.fma(_t40, _t15, java.lang.Math.fma(_self21, _t55, -(_self20 * _t53))) * _t56_inv;
        } else {
            dest[destOffset] = detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s79cc5d5d_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t24, double _t31, double _t32, double _t40, double _t41, double _t42) {
        double _t51 = _self22 * _t40 + (_self20 * _t41 + _self21 * _t42);
        double _t52 = java.lang.Math.abs(_t51);
        double _t53 = _self11 * _t31 - _self01 * _t32;
        double _t54 = _self12 * _t31 - _self02 * _t32;
        double _t55 = _self10 * _t31 - _self00 * _t32;
        double _t56_inv = 1.0 / (_t52 > _t24 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22));
        if (_t52 > _t24) {
            dest[destOffset] = (_t41 * _t15 + (_self22 * _t53 - _self21 * _t54)) * _t56_inv;
            dest[destOffset + 1] = (_t42 * _t15 + (_self20 * _t54 - _self22 * _t55)) * _t56_inv;
            dest[destOffset + 2] = (_t40 * _t15 + (_self21 * _t55 - _self20 * _t53)) * _t56_inv;
        } else {
            dest[destOffset] = detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    public static double[] unproject_zo(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_zo_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t9 = -_self01 * _self10;
        double _t10 = -_self02 * _self11;
        double _t11 = -(_self00 * _self12);
        double _t31 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW - src[srcOffset + 7];
        return unproject_no_s79cc5d5d_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, winCoordsZ - _self23, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ - _self03, _t31, -_self01 * _t31, -_self02 * _t31, -(_self00 * _t31), java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9), java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10), java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11));
    }

    /** {@code unproject_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s79cc5d5d_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, winCoordsZ - _self23, java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ - _self03, (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW - src[srcOffset + 7], _self00 * _self11 - _self01 * _self10, _self01 * _self12 - _self02 * _self11, _self02 * _self10 - _self00 * _self12);
    }

    public static double[] unproject_no(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsx = winCoords[winCoordsOffset];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportx = viewport[viewportOffset];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t32 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw - src[srcOffset + 7];
        return unproject_no_s644e92b1_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, -_self01 * _self10, -_self02 * _self11, -(_self00 * _self12), java.lang.Math.fma(2.0, _winCoordsz, -1.0 - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), java.lang.Math.fma(2.0, _winCoordsx - _viewportx, -_viewportz) / _viewportz - _self03, _t32, -_self01 * _t32, -_self02 * _t32, -(_self00 * _t32));
    }

    /** {@code unproject_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsx = winCoords[winCoordsOffset];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportx = viewport[viewportOffset];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s644e92b1_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, 2.0 * _winCoordsz + (-1.0 - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, (2.0 * (_winCoordsx - _viewportx) - _viewportz) / _viewportz - _self03, (2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw - src[srcOffset + 7]);
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s644e92b1_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t9, double _t10, double _t11, double _t15, double _t24, double _t31, double _t32, double _t37, double _t38, double _t39) {
        double _t40 = java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9);
        double _t41 = java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10);
        double _t42 = java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11);
        double _t51 = java.lang.Math.fma(_self22, _t40, java.lang.Math.fma(_self20, _t41, _self21 * _t42));
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s644e92b1_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, java.lang.Math.fma(_self11, _t31, _t37) - java.lang.Math.fma(_self01, _t32, _t37), java.lang.Math.fma(_self12, _t31, _t38) - java.lang.Math.fma(_self02, _t32, _t38), java.lang.Math.fma(_self10, _t31, _t39) - java.lang.Math.fma(_self00, _t32, _t39), 1.0 / (_t52 > _t24 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s644e92b1_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t24, double _t31, double _t32) {
        double _t40 = _self00 * _self11 - _self01 * _self10;
        double _t41 = _self01 * _self12 - _self02 * _self11;
        double _t42 = _self02 * _self10 - _self00 * _self12;
        double _t51 = _self22 * _t40 + (_self20 * _t41 + _self21 * _t42);
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s644e92b1_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, _self11 * _t31 - _self01 * _t32, _self12 * _t31 - _self02 * _t32, _self10 * _t31 - _self00 * _t32, 1.0 / (_t52 > _t24 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s644e92b1_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t24, double _t31, double _t32, double _t40, double _t41, double _t42, double _t52, double _t53, double _t54, double _t55, double _t56_inv) {
        if (_t52 > _t24) {
            dest[destOffset] = java.lang.Math.fma(_t41, _t15, java.lang.Math.fma(_self22, _t53, -(_self21 * _t54))) * _t56_inv;
            dest[destOffset + 1] = java.lang.Math.fma(_t42, _t15, java.lang.Math.fma(_self20, _t54, -(_self22 * _t55))) * _t56_inv;
            dest[destOffset + 2] = java.lang.Math.fma(_t40, _t15, java.lang.Math.fma(_self21, _t55, -(_self20 * _t53))) * _t56_inv;
        } else {
            dest[destOffset] = detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s644e92b1_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t24, double _t31, double _t32, double _t40, double _t41, double _t42, double _t52, double _t53, double _t54, double _t55, double _t56_inv) {
        if (_t52 > _t24) {
            dest[destOffset] = (_t41 * _t15 + (_self22 * _t53 - _self21 * _t54)) * _t56_inv;
            dest[destOffset + 1] = (_t42 * _t15 + (_self20 * _t54 - _self22 * _t55)) * _t56_inv;
            dest[destOffset + 2] = (_t40 * _t15 + (_self21 * _t55 - _self20 * _t53)) * _t56_inv;
        } else {
            dest[destOffset] = detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    public static double[] unproject_zo(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsx = winCoords[winCoordsOffset];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportx = viewport[viewportOffset];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t31 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw - src[srcOffset + 7];
        return unproject_no_s644e92b1_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, -_self01 * _self10, -_self02 * _self11, -(_self00 * _self12), _winCoordsz - _self23, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), java.lang.Math.fma(2.0, _winCoordsx - _viewportx, -_viewportz) / _viewportz - _self03, _t31, -_self01 * _t31, -_self02 * _t31, -(_self00 * _t31));
    }

    /** {@code unproject_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsx = winCoords[winCoordsOffset];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportx = viewport[viewportOffset];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s644e92b1_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, _winCoordsz - _self23, java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, (2.0 * (_winCoordsx - _viewportx) - _viewportz) / _viewportz - _self03, (2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw - src[srcOffset + 7]);
    }

    public static double[] unprojectInv_no(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_no_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = java.lang.Math.fma(2.0, winCoordsZ, -1.0);
        double _t9 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
        double _t10 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t9, java.lang.Math.fma(src[srcOffset + 1], _t10, java.lang.Math.fma(src[srcOffset + 2], _t4, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t9, java.lang.Math.fma(_self11, _t10, java.lang.Math.fma(_self12, _t4, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t9, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self22, _t4, _self23)));
        return dest;
    }

    /** {@code unprojectInv_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = 2.0 * winCoordsZ - 1.0;
        double _t9 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        double _t10 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
        dest[destOffset] = src[srcOffset] * _t9 + (src[srcOffset + 1] * _t10 + (src[srcOffset + 2] * _t4 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t9 + (_self11 * _t10 + (_self12 * _t4 + _self13));
        dest[destOffset + 2] = _self20 * _t9 + (_self21 * _t10 + (_self22 * _t4 + _self23));
        return dest;
    }

    public static double[] unprojectInv_zo(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_zo_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t8 = java.lang.Math.fma(2.0, winCoordsX - viewportX, -viewportZ) / viewportZ;
        double _t9 = java.lang.Math.fma(2.0, winCoordsY - viewportY, -viewportW) / viewportW;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 1], _t9, java.lang.Math.fma(src[srcOffset + 2], winCoordsZ, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, java.lang.Math.fma(_self12, winCoordsZ, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t8, java.lang.Math.fma(_self21, _t9, java.lang.Math.fma(_self22, winCoordsZ, _self23)));
        return dest;
    }

    /** {@code unprojectInv_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double winCoordsX, double winCoordsY, double winCoordsZ, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t8 = (2.0 * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        double _t9 = (2.0 * (winCoordsY - viewportY) - viewportW) / viewportW;
        dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 1] * _t9 + (src[srcOffset + 2] * winCoordsZ + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + (_self12 * winCoordsZ + _self13));
        dest[destOffset + 2] = _self20 * _t8 + (_self21 * _t9 + (_self22 * winCoordsZ + _self23));
        return dest;
    }

    public static double[] unprojectInv_no(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 2], -1.0);
        double _t9 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz;
        double _t10 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t9, java.lang.Math.fma(src[srcOffset + 1], _t10, java.lang.Math.fma(src[srcOffset + 2], _t4, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t9, java.lang.Math.fma(_self11, _t10, java.lang.Math.fma(_self12, _t4, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t9, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self22, _t4, _self23)));
        return dest;
    }

    /** {@code unprojectInv_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t4 = 2.0 * winCoords[winCoordsOffset + 2] - 1.0;
        double _t9 = (2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz;
        double _t10 = (2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw;
        dest[destOffset] = src[srcOffset] * _t9 + (src[srcOffset + 1] * _t10 + (src[srcOffset + 2] * _t4 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t9 + (_self11 * _t10 + (_self12 * _t4 + _self13));
        dest[destOffset + 2] = _self20 * _t9 + (_self21 * _t10 + (_self22 * _t4 + _self23));
        return dest;
    }

    public static double[] unprojectInv_zo(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t8 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz;
        double _t9 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 1], _t9, java.lang.Math.fma(src[srcOffset + 2], _winCoordsz, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, java.lang.Math.fma(_self12, _winCoordsz, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t8, java.lang.Math.fma(_self21, _t9, java.lang.Math.fma(_self22, _winCoordsz, _self23)));
        return dest;
    }

    /** {@code unprojectInv_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewportz = viewport[viewportOffset + 2];
        double _viewportw = viewport[viewportOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t8 = (2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz;
        double _t9 = (2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw;
        dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 1] * _t9 + (src[srcOffset + 2] * _winCoordsz + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + (_self12 * _winCoordsz + _self13));
        dest[destOffset + 2] = _self20 * _t8 + (_self21 * _t9 + (_self22 * _winCoordsz + _self23));
        return dest;
    }

    public static double[] withLookAtUp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return withLookAtUp_scalar_mulAdd(dest, destOffset, src, srcOffset, upX, upY, upZ);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t6 = java.lang.Math.fma(_self02, upZ, java.lang.Math.fma(_self00, upX, _self01 * upY));
        double _t7 = java.lang.Math.fma(_self12, upZ, java.lang.Math.fma(_self10, upX, _self11 * upY));
        double _t8 = java.lang.Math.fma(_self22, upZ, java.lang.Math.fma(_self20, upX, _self21 * upY));
        double _t10 = java.lang.Math.fma(_t6, _t6, _t7 * _t7);
        double _t11 = 1.0 / java.lang.Math.sqrt(_t10);
        double _t16, _t17;
        if (_t10 > java.lang.Math.fma(_t8, _t8, _t10) * 5.048709793414476E-29) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0;
            _t17 = 0.0;
        }
        dest[destOffset] = java.lang.Math.fma(_self00, _t16, -(_self10 * _t17));
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t16, -(_self11 * _t17));
        return withLookAtUp_scalar_s9f0629c2_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t16, _t17);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t6 = _self02 * upZ + (_self00 * upX + _self01 * upY);
        double _t7 = _self12 * upZ + (_self10 * upX + _self11 * upY);
        double _t8 = _self22 * upZ + (_self20 * upX + _self21 * upY);
        double _t10 = _t6 * _t6 + _t7 * _t7;
        double _t11 = 1.0 / java.lang.Math.sqrt(_t10);
        double _t16, _t17;
        if (_t10 > (_t8 * _t8 + _t10) * 5.048709793414476E-29) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0;
            _t17 = 0.0;
        }
        dest[destOffset] = _self00 * _t16 - _self10 * _t17;
        dest[destOffset + 1] = _self01 * _t16 - _self11 * _t17;
        return withLookAtUp_scalar_s9f0629c2_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t16, _t17);
    }

    /** Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] withLookAtUp_scalar_s9f0629c2_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t16, double _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t16, -(_self12 * _t17));
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t16, -(_self13 * _t17));
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _t17, _self10 * _t16);
        dest[destOffset + 5] = java.lang.Math.fma(_self01, _t17, _self11 * _t16);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t17, _self12 * _t16);
        dest[destOffset + 7] = java.lang.Math.fma(_self03, _t17, _self13 * _t16);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] withLookAtUp_scalar_s9f0629c2_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t16, double _t17) {
        dest[destOffset + 2] = _self02 * _t16 - _self12 * _t17;
        dest[destOffset + 3] = _self03 * _t16 - _self13 * _t17;
        dest[destOffset + 4] = _self00 * _t17 + _self10 * _t16;
        dest[destOffset + 5] = _self01 * _t17 + _self11 * _t16;
        dest[destOffset + 6] = _self02 * _t17 + _self12 * _t16;
        dest[destOffset + 7] = _self03 * _t17 + _self13 * _t16;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] withLookAtUp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return withLookAtUp_scalar_mulAdd(dest, destOffset, src, srcOffset, up, upOffset);
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t6 = java.lang.Math.fma(_self02, _upz, java.lang.Math.fma(_self00, _upx, _self01 * _upy));
        double _t7 = java.lang.Math.fma(_self12, _upz, java.lang.Math.fma(_self10, _upx, _self11 * _upy));
        double _t8 = java.lang.Math.fma(_self22, _upz, java.lang.Math.fma(_self20, _upx, _self21 * _upy));
        double _t10 = java.lang.Math.fma(_t6, _t6, _t7 * _t7);
        double _t11 = 1.0 / java.lang.Math.sqrt(_t10);
        double _t16, _t17;
        if (_t10 > java.lang.Math.fma(_t8, _t8, _t10) * 5.048709793414476E-29) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0;
            _t17 = 0.0;
        }
        return withLookAtUp_scalar_s7c45f18c_1_fma(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t16, _t17);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] up, int upOffset) {
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t6 = _self02 * _upz + (_self00 * _upx + _self01 * _upy);
        double _t7 = _self12 * _upz + (_self10 * _upx + _self11 * _upy);
        double _t8 = _self22 * _upz + (_self20 * _upx + _self21 * _upy);
        double _t10 = _t6 * _t6 + _t7 * _t7;
        double _t11 = 1.0 / java.lang.Math.sqrt(_t10);
        double _t16, _t17;
        if (_t10 > (_t8 * _t8 + _t10) * 5.048709793414476E-29) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0;
            _t17 = 0.0;
        }
        return withLookAtUp_scalar_s7c45f18c_1_mulAdd(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t16, _t17);
    }

    /**
     * Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code withLookAtUp}; reached only through it.
     */
    private static double[] withLookAtUp_scalar_s7c45f18c_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t16, double _t17) {
        dest[destOffset] = java.lang.Math.fma(_self00, _t16, -(_self10 * _t17));
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t16, -(_self11 * _t17));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t16, -(_self12 * _t17));
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t16, -(_self13 * _t17));
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _t17, _self10 * _t16);
        dest[destOffset + 5] = java.lang.Math.fma(_self01, _t17, _self11 * _t16);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t17, _self12 * _t16);
        dest[destOffset + 7] = java.lang.Math.fma(_self03, _t17, _self13 * _t16);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code withLookAtUp}; reached only through it.
     */
    private static double[] withLookAtUp_scalar_s7c45f18c_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t16, double _t17) {
        dest[destOffset] = _self00 * _t16 - _self10 * _t17;
        dest[destOffset + 1] = _self01 * _t16 - _self11 * _t17;
        dest[destOffset + 2] = _self02 * _t16 - _self12 * _t17;
        dest[destOffset + 3] = _self03 * _t16 - _self13 * _t17;
        dest[destOffset + 4] = _self00 * _t17 + _self10 * _t16;
        dest[destOffset + 5] = _self01 * _t17 + _self11 * _t16;
        dest[destOffset + 6] = _self02 * _t17 + _self12 * _t16;
        dest[destOffset + 7] = _self03 * _t17 + _self13 * _t16;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] withLookAtUp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return withLookAtUp_scalar_mulAdd(dest, destOffset, src, srcOffset, upX, upY, upZ, epsilon);
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t7 = java.lang.Math.fma(_self02, upZ, java.lang.Math.fma(_self00, upX, _self01 * upY));
        double _t8 = java.lang.Math.fma(_self12, upZ, java.lang.Math.fma(_self10, upX, _self11 * upY));
        double _t9 = java.lang.Math.fma(_self22, upZ, java.lang.Math.fma(_self20, upX, _self21 * upY));
        double _t11 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t11);
        double _t17, _t18;
        if (_t11 > java.lang.Math.fma(_t9, _t9, _t11) * Math.max(epsilon, 7.888609052210118E-31)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0;
            _t18 = 0.0;
        }
        dest[destOffset] = java.lang.Math.fma(_self00, _t17, -(_self10 * _t18));
        return withLookAtUp_scalar_s5686909_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t17, _t18);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ, double epsilon) {
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self03 = src[srcOffset + 3];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t7 = _self02 * upZ + (_self00 * upX + _self01 * upY);
        double _t8 = _self12 * upZ + (_self10 * upX + _self11 * upY);
        double _t9 = _self22 * upZ + (_self20 * upX + _self21 * upY);
        double _t11 = _t7 * _t7 + _t8 * _t8;
        double _t12 = 1.0 / java.lang.Math.sqrt(_t11);
        double _t17, _t18;
        if (_t11 > (_t9 * _t9 + _t11) * Math.max(epsilon, 7.888609052210118E-31)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0;
            _t18 = 0.0;
        }
        dest[destOffset] = _self00 * _t17 - _self10 * _t18;
        return withLookAtUp_scalar_s5686909_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t17, _t18);
    }

    /** Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] withLookAtUp_scalar_s5686909_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18) {
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t17, -(_self11 * _t18));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t17, -(_self12 * _t18));
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t17, -(_self13 * _t18));
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _t18, _self10 * _t17);
        dest[destOffset + 5] = java.lang.Math.fma(_self01, _t18, _self11 * _t17);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t18, _self12 * _t17);
        dest[destOffset + 7] = java.lang.Math.fma(_self03, _t18, _self13 * _t17);
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] withLookAtUp_scalar_s5686909_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18) {
        dest[destOffset + 1] = _self01 * _t17 - _self11 * _t18;
        dest[destOffset + 2] = _self02 * _t17 - _self12 * _t18;
        dest[destOffset + 3] = _self03 * _t17 - _self13 * _t18;
        dest[destOffset + 4] = _self00 * _t18 + _self10 * _t17;
        dest[destOffset + 5] = _self01 * _t18 + _self11 * _t17;
        dest[destOffset + 6] = _self02 * _t18 + _self12 * _t17;
        dest[destOffset + 7] = _self03 * _t18 + _self13 * _t17;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] withLookAtUp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return withLookAtUp_scalar_mulAdd(dest, destOffset, src, srcOffset, up, upOffset, epsilon);
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t7 = java.lang.Math.fma(_self02, _upz, java.lang.Math.fma(_self00, _upx, _self01 * _upy));
        double _t8 = java.lang.Math.fma(_self12, _upz, java.lang.Math.fma(_self10, _upx, _self11 * _upy));
        double _t9 = java.lang.Math.fma(_self22, _upz, java.lang.Math.fma(_self20, _upx, _self21 * _upy));
        double _t11 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t11);
        double _t17, _t18;
        if (_t11 > java.lang.Math.fma(_t9, _t9, _t11) * Math.max(epsilon, 7.888609052210118E-31)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0;
            _t18 = 0.0;
        }
        return withLookAtUp_scalar_s7c45f18c_1_fma(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t17, _t18);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] up, int upOffset, double epsilon) {
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t7 = _self02 * _upz + (_self00 * _upx + _self01 * _upy);
        double _t8 = _self12 * _upz + (_self10 * _upx + _self11 * _upy);
        double _t9 = _self22 * _upz + (_self20 * _upx + _self21 * _upy);
        double _t11 = _t7 * _t7 + _t8 * _t8;
        double _t12 = 1.0 / java.lang.Math.sqrt(_t11);
        double _t17, _t18;
        if (_t11 > (_t9 * _t9 + _t11) * Math.max(epsilon, 7.888609052210118E-31)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0;
            _t18 = 0.0;
        }
        return withLookAtUp_scalar_s7c45f18c_1_mulAdd(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t17, _t18);
    }

    public static double[] lerpComposeTRSMul_fma(double[] dest, int destOffset, double[] t1, int t1Offset, double[] t2, int t2Offset, double[] q1, int q1Offset, double[] q2, int q2Offset, double[] s1, int s1Offset, double[] s2, int s2Offset, double[] m, int mOffset, double alpha, int count) {
        double _wa = 1.0 - alpha;
        for (int _i = 0; _i < count; _i++) {
            int _t1o = t1Offset + _i * 3;
            int _t2o = t2Offset + _i * 3;
            int _q1o = q1Offset + _i * 4;
            int _q2o = q2Offset + _i * 4;
            int _s1o = s1Offset + _i * 3;
            int _s2o = s2Offset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            double _ax = t1[_t1o], _ay = t1[_t1o + 1], _az = t1[_t1o + 2];
            double _tx = java.lang.Math.fma(alpha, t2[_t2o] - _ax, _ax);
            double _ty = java.lang.Math.fma(alpha, t2[_t2o + 1] - _ay, _ay);
            double _tz = java.lang.Math.fma(alpha, t2[_t2o + 2] - _az, _az);
            double _bx = s1[_s1o], _by = s1[_s1o + 1], _bz = s1[_s1o + 2];
            double _sx = java.lang.Math.fma(alpha, s2[_s2o] - _bx, _bx);
            double _sy = java.lang.Math.fma(alpha, s2[_s2o + 1] - _by, _by);
            double _sz = java.lang.Math.fma(alpha, s2[_s2o + 2] - _bz, _bz);
            double _ux = q1[_q1o], _uy = q1[_q1o + 1], _uz = q1[_q1o + 2], _uw = q1[_q1o + 3];
            double _vx = q2[_q2o], _vy = q2[_q2o + 1], _vz = q2[_q2o + 2], _vw = q2[_q2o + 3];
            double _dot = java.lang.Math.fma(_uw, _vw, java.lang.Math.fma(_uz, _vz, java.lang.Math.fma(_ux, _vx, _uy * _vy)));
            double _wb = _dot < 0.0 ? -alpha : alpha;
            double _qx = java.lang.Math.fma(_vx, _wb, _ux * _wa);
            double _qy = java.lang.Math.fma(_vy, _wb, _uy * _wa);
            double _qz = java.lang.Math.fma(_vz, _wb, _uz * _wa);
            double _qw = java.lang.Math.fma(_vw, _wb, _uw * _wa);
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _xxyy = java.lang.Math.fma(_qx, _qx, _yy);
            double _len2 = _xxyy + java.lang.Math.fma(_qw, _qw, _zz) + 1.0E-250;
            double _k = 2.0 / _len2;
            double _sx2 = _sx * _k, _sy2 = _sy * _k, _sz2 = _sz * _k;
            double _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
            double _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
            double _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-_xxyy, _sz2, _sz);
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03)) + _tx;
            double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03)) + _ty;
            double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03)) + _tz;
            dest[_do] = _e00;
            dest[_do + 1] = _e01;
            dest[_do + 2] = _e02;
            dest[_do + 3] = _e03;
            dest[_do + 4] = _e10;
            dest[_do + 5] = _e11;
            dest[_do + 6] = _e12;
            dest[_do + 7] = _e13;
            dest[_do + 8] = _e20;
            dest[_do + 9] = _e21;
            dest[_do + 10] = _e22;
            dest[_do + 11] = _e23;
        }
        return dest;
    }

    public static double[] lerpComposeTRSMul_mulAdd(double[] dest, int destOffset, double[] t1, int t1Offset, double[] t2, int t2Offset, double[] q1, int q1Offset, double[] q2, int q2Offset, double[] s1, int s1Offset, double[] s2, int s2Offset, double[] m, int mOffset, double alpha, int count) {
        double _wa = 1.0 - alpha;
        for (int _i = 0; _i < count; _i++) {
            int _t1o = t1Offset + _i * 3;
            int _t2o = t2Offset + _i * 3;
            int _q1o = q1Offset + _i * 4;
            int _q2o = q2Offset + _i * 4;
            int _s1o = s1Offset + _i * 3;
            int _s2o = s2Offset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            double _ax = t1[_t1o], _ay = t1[_t1o + 1], _az = t1[_t1o + 2];
            double _bx = s1[_s1o], _by = s1[_s1o + 1], _bz = s1[_s1o + 2];
            double _sx = alpha * (s2[_s2o] - _bx) + _bx;
            double _sy = alpha * (s2[_s2o + 1] - _by) + _by;
            double _sz = alpha * (s2[_s2o + 2] - _bz) + _bz;
            double _ux = q1[_q1o], _uy = q1[_q1o + 1], _uz = q1[_q1o + 2], _uw = q1[_q1o + 3];
            double _vx = q2[_q2o], _vy = q2[_q2o + 1], _vz = q2[_q2o + 2], _vw = q2[_q2o + 3];
            double _dot = _uw * _vw + (_uz * _vz + (_ux * _vx + _uy * _vy));
            double _wb = _dot < 0.0 ? -alpha : alpha;
            double _qx = _vx * _wb + _ux * _wa;
            double _qy = _vy * _wb + _uy * _wa;
            double _qz = _vz * _wb + _uz * _wa;
            double _qw = _vw * _wb + _uw * _wa;
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _xxyy = _qx * _qx + _yy;
            double _len2 = _xxyy + (_qw * _qw + _zz) + 1.0E-250;
            double _k = 2.0 / _len2;
            double _sx2 = _sx * _k, _sy2 = _sy * _k, _sz2 = _sz * _k;
            double _t00 = _sx - (_qy * _qy + _zz) * _sx2, _t01 = (_qx * _qy - _zw) * _sy2, _t02 = (_qx * _qz + _yw) * _sz2;
            double _t10 = (_qx * _qy + _zw) * _sx2, _t11 = _sy - (_qx * _qx + _zz) * _sy2, _t12 = (_qy * _qz - _xw) * _sz2;
            double _t20 = (_qx * _qz - _yw) * _sx2, _t21 = (_qy * _qz + _xw) * _sy2, _t22 = _sz - _xxyy * _sz2;
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = _t02 * _m20 + (_t01 * _m10 + _t00 * _m00), _e01 = _t02 * _m21 + (_t01 * _m11 + _t00 * _m01), _e02 = _t02 * _m22 + (_t01 * _m12 + _t00 * _m02), _e03 = _t02 * _m23 + (_t01 * _m13 + _t00 * _m03) + (alpha * (t2[_t2o] - _ax) + _ax);
            double _e10 = _t12 * _m20 + (_t11 * _m10 + _t10 * _m00), _e11 = _t12 * _m21 + (_t11 * _m11 + _t10 * _m01), _e12 = _t12 * _m22 + (_t11 * _m12 + _t10 * _m02), _e13 = _t12 * _m23 + (_t11 * _m13 + _t10 * _m03) + (alpha * (t2[_t2o + 1] - _ay) + _ay);
            double _e20 = _t22 * _m20 + (_t21 * _m10 + _t20 * _m00), _e21 = _t22 * _m21 + (_t21 * _m11 + _t20 * _m01), _e22 = _t22 * _m22 + (_t21 * _m12 + _t20 * _m02), _e23 = _t22 * _m23 + (_t21 * _m13 + _t20 * _m03) + (alpha * (t2[_t2o + 2] - _az) + _az);
            dest[_do] = _e00;
            dest[_do + 1] = _e01;
            dest[_do + 2] = _e02;
            dest[_do + 3] = _e03;
            dest[_do + 4] = _e10;
            dest[_do + 5] = _e11;
            dest[_do + 6] = _e12;
            dest[_do + 7] = _e13;
            dest[_do + 8] = _e20;
            dest[_do + 9] = _e21;
            dest[_do + 10] = _e22;
            dest[_do + 11] = _e23;
        }
        return dest;
    }

    public static double[] composeTRSMul_fma(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset, int count) {
        for (int _i = 0; _i < count; _i++) {
            int _translationo = translationOffset + _i * 3;
            int _rotationo = rotationOffset + _i * 4;
            int _scaleo = scaleOffset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            double _tx = translation[_translationo], _ty = translation[_translationo + 1], _tz = translation[_translationo + 2];
            double _sx = scale[_scaleo], _sy = scale[_scaleo + 1], _sz = scale[_scaleo + 2];
            double _qx = rotation[_rotationo], _qy = rotation[_rotationo + 1], _qz = rotation[_rotationo + 2], _qw = rotation[_rotationo + 3];
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
            double _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
            double _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
            double _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _yy), _sz2, _sz);
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03)) + _tx;
            double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03)) + _ty;
            double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03)) + _tz;
            dest[_do] = _e00;
            dest[_do + 1] = _e01;
            dest[_do + 2] = _e02;
            dest[_do + 3] = _e03;
            dest[_do + 4] = _e10;
            dest[_do + 5] = _e11;
            dest[_do + 6] = _e12;
            dest[_do + 7] = _e13;
            dest[_do + 8] = _e20;
            dest[_do + 9] = _e21;
            dest[_do + 10] = _e22;
            dest[_do + 11] = _e23;
        }
        return dest;
    }

    public static double[] composeTRSMul_mulAdd(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset, int count) {
        for (int _i = 0; _i < count; _i++) {
            int _translationo = translationOffset + _i * 3;
            int _rotationo = rotationOffset + _i * 4;
            int _scaleo = scaleOffset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            double _tx = translation[_translationo], _ty = translation[_translationo + 1], _tz = translation[_translationo + 2];
            double _sx = scale[_scaleo], _sy = scale[_scaleo + 1], _sz = scale[_scaleo + 2];
            double _qx = rotation[_rotationo], _qy = rotation[_rotationo + 1], _qz = rotation[_rotationo + 2], _qw = rotation[_rotationo + 3];
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
            double _t00 = (0.5 - (_qy * _qy + _zz)) * _sx2, _t01 = (_qx * _qy - _zw) * _sy2, _t02 = (_qx * _qz + _yw) * _sz2;
            double _t10 = (_qx * _qy + _zw) * _sx2, _t11 = (0.5 - (_qx * _qx + _zz)) * _sy2, _t12 = (_qy * _qz - _xw) * _sz2;
            double _t20 = (_qx * _qz - _yw) * _sx2, _t21 = (_qy * _qz + _xw) * _sy2, _t22 = (0.5 - (_qx * _qx + _yy)) * _sz2;
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = _t02 * _m20 + (_t01 * _m10 + _t00 * _m00), _e01 = _t02 * _m21 + (_t01 * _m11 + _t00 * _m01), _e02 = _t02 * _m22 + (_t01 * _m12 + _t00 * _m02), _e03 = _t02 * _m23 + (_t01 * _m13 + _t00 * _m03) + _tx;
            double _e10 = _t12 * _m20 + (_t11 * _m10 + _t10 * _m00), _e11 = _t12 * _m21 + (_t11 * _m11 + _t10 * _m01), _e12 = _t12 * _m22 + (_t11 * _m12 + _t10 * _m02), _e13 = _t12 * _m23 + (_t11 * _m13 + _t10 * _m03) + _ty;
            double _e20 = _t22 * _m20 + (_t21 * _m10 + _t20 * _m00), _e21 = _t22 * _m21 + (_t21 * _m11 + _t20 * _m01), _e22 = _t22 * _m22 + (_t21 * _m12 + _t20 * _m02), _e23 = _t22 * _m23 + (_t21 * _m13 + _t20 * _m03) + _tz;
            dest[_do] = _e00;
            dest[_do + 1] = _e01;
            dest[_do + 2] = _e02;
            dest[_do + 3] = _e03;
            dest[_do + 4] = _e10;
            dest[_do + 5] = _e11;
            dest[_do + 6] = _e12;
            dest[_do + 7] = _e13;
            dest[_do + 8] = _e20;
            dest[_do + 9] = _e21;
            dest[_do + 10] = _e22;
            dest[_do + 11] = _e23;
        }
        return dest;
    }

    public static double[] composeTRSMulPadded_fma(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        double _qx = rotation[rotationOffset], _qy = rotation[rotationOffset + 1], _qz = rotation[rotationOffset + 2], _qw = rotation[rotationOffset + 3];
        double _tx = translation[translationOffset], _ty = translation[translationOffset + 1], _tz = translation[translationOffset + 2];
        double _sx = scale[scaleOffset], _sy = scale[scaleOffset + 1], _sz = scale[scaleOffset + 2];
        double _m00 = m[mOffset], _m01 = m[mOffset + 1], _m02 = m[mOffset + 2], _m03 = m[mOffset + 3];
        double _m10 = m[mOffset + 4], _m11 = m[mOffset + 5], _m12 = m[mOffset + 6], _m13 = m[mOffset + 7];
        double _m20 = m[mOffset + 8], _m21 = m[mOffset + 9], _m22 = m[mOffset + 10], _m23 = m[mOffset + 11];
        double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
        return composeTRSMulPadded_fma_s2cd83ccc_1(dest, destOffset, _qx, _qy, _qz, _tx, _ty, _tz, _sx, _sy, _sz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _yy, _zz, _xw, _yw, _zw);
    }

    /** Piece 2 of {@code composeTRSMulPadded_fma}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_fma_s2cd83ccc_1(double[] dest, int destOffset, double _qx, double _qy, double _qz, double _tx, double _ty, double _tz, double _sx, double _sy, double _sz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _yy, double _zz, double _xw, double _yw, double _zw) {
        double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
        double _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
        double _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
        double _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _yy), _sz2, _sz);
        double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03)) + _tx;
        return composeTRSMulPadded_fma_s2cd83ccc_2(dest, destOffset, _ty, _tz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t10, _t11, _t12, _t20, _t21, _t22, _e00, _e01, _e02, _e03);
    }

    /** Piece 3 of {@code composeTRSMulPadded_fma}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_fma_s2cd83ccc_2(double[] dest, int destOffset, double _ty, double _tz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t10, double _t11, double _t12, double _t20, double _t21, double _t22, double _e00, double _e01, double _e02, double _e03) {
        double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03)) + _ty;
        double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03)) + _tz;
        dest[destOffset] = _e00;
        dest[destOffset + 1] = _e01;
        dest[destOffset + 2] = _e02;
        dest[destOffset + 3] = _e03;
        dest[destOffset + 4] = _e10;
        dest[destOffset + 5] = _e11;
        dest[destOffset + 6] = _e12;
        dest[destOffset + 7] = _e13;
        dest[destOffset + 8] = _e20;
        dest[destOffset + 9] = _e21;
        dest[destOffset + 10] = _e22;
        dest[destOffset + 11] = _e23;
        return dest;
    }

    public static double[] composeTRSMulPadded_mulAdd(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        double _qx = rotation[rotationOffset], _qy = rotation[rotationOffset + 1], _qz = rotation[rotationOffset + 2], _qw = rotation[rotationOffset + 3];
        double _tx = translation[translationOffset], _ty = translation[translationOffset + 1], _tz = translation[translationOffset + 2];
        double _sx = scale[scaleOffset], _sy = scale[scaleOffset + 1], _sz = scale[scaleOffset + 2];
        double _m00 = m[mOffset], _m01 = m[mOffset + 1], _m02 = m[mOffset + 2], _m03 = m[mOffset + 3];
        double _m10 = m[mOffset + 4], _m11 = m[mOffset + 5], _m12 = m[mOffset + 6], _m13 = m[mOffset + 7];
        double _m20 = m[mOffset + 8], _m21 = m[mOffset + 9], _m22 = m[mOffset + 10], _m23 = m[mOffset + 11];
        double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
        double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
        return composeTRSMulPadded_mulAdd_s4adeac6f_1(dest, destOffset, _qx, _qy, _qz, _tx, _ty, _tz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _yy, _zz, _xw, _yw, _zw, _sx2, _sy2, _sz2);
    }

    /** Piece 2 of {@code composeTRSMulPadded_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_mulAdd_s4adeac6f_1(double[] dest, int destOffset, double _qx, double _qy, double _qz, double _tx, double _ty, double _tz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _yy, double _zz, double _xw, double _yw, double _zw, double _sx2, double _sy2, double _sz2) {
        double _t00 = (0.5 - (_qy * _qy + _zz)) * _sx2, _t01 = (_qx * _qy - _zw) * _sy2, _t02 = (_qx * _qz + _yw) * _sz2;
        double _t10 = (_qx * _qy + _zw) * _sx2, _t11 = (0.5 - (_qx * _qx + _zz)) * _sy2, _t12 = (_qy * _qz - _xw) * _sz2;
        double _t20 = (_qx * _qz - _yw) * _sx2, _t21 = (_qy * _qz + _xw) * _sy2, _t22 = (0.5 - (_qx * _qx + _yy)) * _sz2;
        double _e00 = _t02 * _m20 + (_t01 * _m10 + _t00 * _m00), _e01 = _t02 * _m21 + (_t01 * _m11 + _t00 * _m01), _e02 = _t02 * _m22 + (_t01 * _m12 + _t00 * _m02), _e03 = _t02 * _m23 + (_t01 * _m13 + _t00 * _m03) + _tx;
        return composeTRSMulPadded_mulAdd_s4adeac6f_2(dest, destOffset, _ty, _tz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t10, _t11, _t12, _t20, _t21, _t22, _e00, _e01, _e02, _e03);
    }

    /** Piece 3 of {@code composeTRSMulPadded_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_mulAdd_s4adeac6f_2(double[] dest, int destOffset, double _ty, double _tz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t10, double _t11, double _t12, double _t20, double _t21, double _t22, double _e00, double _e01, double _e02, double _e03) {
        double _e10 = _t12 * _m20 + (_t11 * _m10 + _t10 * _m00), _e11 = _t12 * _m21 + (_t11 * _m11 + _t10 * _m01), _e12 = _t12 * _m22 + (_t11 * _m12 + _t10 * _m02), _e13 = _t12 * _m23 + (_t11 * _m13 + _t10 * _m03) + _ty;
        double _e20 = _t22 * _m20 + (_t21 * _m10 + _t20 * _m00), _e21 = _t22 * _m21 + (_t21 * _m11 + _t20 * _m01), _e22 = _t22 * _m22 + (_t21 * _m12 + _t20 * _m02), _e23 = _t22 * _m23 + (_t21 * _m13 + _t20 * _m03) + _tz;
        dest[destOffset] = _e00;
        dest[destOffset + 1] = _e01;
        dest[destOffset + 2] = _e02;
        dest[destOffset + 3] = _e03;
        dest[destOffset + 4] = _e10;
        dest[destOffset + 5] = _e11;
        dest[destOffset + 6] = _e12;
        dest[destOffset + 7] = _e13;
        dest[destOffset + 8] = _e20;
        dest[destOffset + 9] = _e21;
        dest[destOffset + 10] = _e22;
        dest[destOffset + 11] = _e23;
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
