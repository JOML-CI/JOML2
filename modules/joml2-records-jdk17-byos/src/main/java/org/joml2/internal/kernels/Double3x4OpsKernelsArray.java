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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
        if (_t31 != 0.0) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = -0.0;
            dest[destOffset + 1] = -0.0;
            dest[destOffset + 2] = -0.0;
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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t13 * _t9);
        double _t19 = -(_t8 * _t12);
        double _t26 = _t8 * _t9 + _t17 - (_t10 * _t11 + _t17);
        double _t27 = _t10 * _t12 + _t18 - (_t13 * _t9 + _t18);
        double _t28 = _t13 * _t11 + _t19 - (_t8 * _t12 + _t19);
        double _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        double _t32 = (1.0 / java.lang.Math.sqrt(_t31));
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
        dest[destOffset + 1] = -(_sp1 * _t28);
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = java.lang.Math.fma(_t24, _t29, java.lang.Math.fma(_t25, _t27, -_t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t24, -_t32, java.lang.Math.fma(_t26, _t31, -(_t25 * _t30))) * -_t36_inv;
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -(_sp1 * _t34);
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
        dest[destOffset + 1] = -(_sp1 * _t28);
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = (_t24 * _t29 + (_t25 * _t27 - _t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = (_t26 * _t31 - _t25 * _t30 - _t24 * _t32) * -_t36_inv;
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -(_sp1 * _t34);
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
        double _t30 = _other01 * _t1;
        double _t31 = _other02 * _t1;
        double _t32 = _other11 * _t2;
        double _t33 = _other12 * _t2;
        double _t37 = _other21 * _t0;
        double _t38 = _other22 * _t0;
        double _t39 = _self10 * _t4;
        double _t40 = _self11 * _t4;
        double _t41 = _self20 * _t5;
        double _t42 = _self21 * _t5;
        double _t43 = _self00 * _t3;
        double _t44 = _self01 * _t3;
        double _t45 = _self02 * _t3;
        double _t46 = _self12 * _t4;
        double _t47 = _self22 * _t5;
        return invertProduct_degenerate_s13d521b0_2_fma(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t30, _t31, _t32, _t33, _other00 * _t1, _other10 * _t2, _other20 * _t0, _t37, _t38, _t39, _t40, _t41, _t42, _t43, _t44, _t45, _t46, _t47, _self23 * _t5, _self03 * _t3, _self13 * _t4, _other23 * _t0, _other03 * _t1, _other13 * _t2, detCold(_t30, _t31, _t32, _t33), detCold(_t39, _t40, _t41, _t42), detCold(_t30, _t31, _t37, _t38), detCold(_t39, _t46, _t41, _t47), detCold(_t32, _t33, _t37, _t38), detCold(_t40, _t46, _t42, _t47), detCold(_t43, _t44, _t41, _t42), detCold(_t43, _t45, _t41, _t47), detCold(_t44, _t45, _t42, _t47), detCold(_t43, _t44, _t39, _t40));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _other00, double _other01, double _other02, double _other03, double _other10, double _other11, double _other12, double _other13, double _other20, double _other21, double _other22, double _other23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5) {
        double _t30 = _other01 * _t1;
        double _t31 = _other02 * _t1;
        double _t32 = _other11 * _t2;
        double _t33 = _other12 * _t2;
        double _t37 = _other21 * _t0;
        double _t38 = _other22 * _t0;
        double _t39 = _self10 * _t4;
        double _t40 = _self11 * _t4;
        double _t41 = _self20 * _t5;
        double _t42 = _self21 * _t5;
        double _t43 = _self00 * _t3;
        double _t44 = _self01 * _t3;
        double _t45 = _self02 * _t3;
        double _t46 = _self12 * _t4;
        double _t47 = _self22 * _t5;
        return invertProduct_degenerate_s13d521b0_2_mulAdd(dest, destOffset, _t0, _t1, _t2, _t3, _t4, _t5, _t30, _t31, _t32, _t33, _other00 * _t1, _other10 * _t2, _other20 * _t0, _t37, _t38, _t39, _t40, _t41, _t42, _t43, _t44, _t45, _t46, _t47, _self23 * _t5, _self03 * _t3, _self13 * _t4, _other23 * _t0, _other03 * _t1, _other13 * _t2, detCold(_t30, _t31, _t32, _t33), detCold(_t39, _t40, _t41, _t42), detCold(_t30, _t31, _t37, _t38), detCold(_t39, _t46, _t41, _t47), detCold(_t32, _t33, _t37, _t38), detCold(_t40, _t46, _t42, _t47), detCold(_t43, _t44, _t41, _t42), detCold(_t43, _t45, _t41, _t47), detCold(_t44, _t45, _t42, _t47), detCold(_t43, _t44, _t39, _t40));
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_fma(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t55, double _t56, double _t57, double _t58, double _t59, double _t60, double _t61, double _t62, double _t63, double _t64) {
        double _t66 = detCold(_t44, _t45, _t40, _t46);
        double _t69 = detCold(_t34, _t31, _t36, _t38);
        double _t70 = detCold(_t34, _t30, _t35, _t32);
        double _t72 = detCold(_t35, _t32, _t36, _t37);
        double _t97 = detCold(_t34, _t30, _t31, _t35, _t32, _t33, _t36, _t37, _t38);
        double _t97_inv = 1.0 / _t97;
        double _t98 = detCold(_t43, _t44, _t45, _t39, _t40, _t46, _t41, _t42, _t47);
        double _t98_inv = 1.0 / _t98;
        return invertProduct_degenerate_s13d521b0_3_fma(dest, destOffset, _t0, _t1, _t3, _t5, _t48, _t49, _t50, _t51, _t52, _t53, _t55, _t56, _t57, _t58, _t59, _t60, _t61, _t62, _t63, _t64, detCold(_t43, _t45, _t39, _t46), _t66, detCold(_t34, _t31, _t35, _t33), detCold(_t35, _t33, _t36, _t38), _t69, _t70, detCold(_t34, _t30, _t36, _t37), _t72, _t97_inv, _t2 * _t97_inv, _t98_inv, _t4 * _t98_inv, _t0 * _t55 / _t97, _t3 * _t56 / _t98, _t1 * _t59 / _t97, _t3 * _t60 / _t98, _t4 * _t62 / _t98, _t5 * _t64 / _t98, _t5 * _t66 / _t98, _t2 * _t69 / _t97, _t0 * _t70 / _t97, _t1 * _t72 / _t97);
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_2_mulAdd(double[] dest, int destOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t30, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t55, double _t56, double _t57, double _t58, double _t59, double _t60, double _t61, double _t62, double _t63, double _t64) {
        double _t66 = detCold(_t44, _t45, _t40, _t46);
        double _t69 = detCold(_t34, _t31, _t36, _t38);
        double _t70 = detCold(_t34, _t30, _t35, _t32);
        double _t72 = detCold(_t35, _t32, _t36, _t37);
        double _t97 = detCold(_t34, _t30, _t31, _t35, _t32, _t33, _t36, _t37, _t38);
        double _t97_inv = 1.0 / _t97;
        double _t98 = detCold(_t43, _t44, _t45, _t39, _t40, _t46, _t41, _t42, _t47);
        double _t98_inv = 1.0 / _t98;
        return invertProduct_degenerate_s13d521b0_3_mulAdd(dest, destOffset, _t0, _t1, _t3, _t5, _t48, _t49, _t50, _t51, _t52, _t53, _t55, _t56, _t57, _t58, _t59, _t60, _t61, _t62, _t63, _t64, detCold(_t43, _t45, _t39, _t46), _t66, detCold(_t34, _t31, _t35, _t33), detCold(_t35, _t33, _t36, _t38), _t69, _t70, detCold(_t34, _t30, _t36, _t37), _t72, _t97_inv, _t2 * _t97_inv, _t98_inv, _t4 * _t98_inv, _t0 * _t55 / _t97, _t3 * _t56 / _t98, _t1 * _t59 / _t97, _t3 * _t60 / _t98, _t4 * _t62 / _t98, _t5 * _t64 / _t98, _t5 * _t66 / _t98, _t2 * _t69 / _t97, _t0 * _t70 / _t97, _t1 * _t72 / _t97);
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_3_fma(double[] dest, int destOffset, double _t0, double _t1, double _t3, double _t5, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t55, double _t56, double _t57, double _t58, double _t59, double _t60, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70, double _t71, double _t72, double _t97_inv, double _sp0, double _t98_inv, double _sp1, double _t120, double _t121, double _t124, double _t125, double _t127, double _t129, double _t131, double _t134, double _t135, double _t137) {
        double _t138 = -(_sp0 * _t57);
        double _t139 = -(_t3 * _t58 * _t98_inv);
        double _t140 = -(_sp1 * _t61);
        double _t141 = -(_sp1 * _t63);
        double _t142 = -(_t5 * _t65 * _t98_inv);
        dest[destOffset] = java.lang.Math.fma(_t120, _t121, java.lang.Math.fma(_t138, _t139, _t124 * _t125));
        dest[destOffset + 1] = java.lang.Math.fma(_t140, _t120, java.lang.Math.fma(_t138, _t127, _t141 * _t124));
        dest[destOffset + 2] = java.lang.Math.fma(_t120, _t129, java.lang.Math.fma(_t138, _t142, _t124 * _t131));
        return invertProduct_degenerate_s13d521b0_4_fma(dest, destOffset, _t51, _t52, _t53, _t55, _t57, _t59, _t67, _t68, _t69, _t70, _t71, _t72, _t97_inv, _t120, _t121, _t124, _t125, _t127, _t129, _t131, _t134, _t135, _t137, _t138, _t139, _t140, _t141, _t142, -(_t0 * _t67 * _t97_inv), -(_t1 * _t68 * _t97_inv), -(_sp0 * _t71), -(java.lang.Math.fma(_t48, _t66, java.lang.Math.fma(_t49, _t60, -_t50 * _t63)) * _t98_inv), -(java.lang.Math.fma(_t48, _t64, java.lang.Math.fma(_t49, _t56, -_t50 * _t61)) * _t98_inv), -(java.lang.Math.fma(-_t48, _t65, java.lang.Math.fma(_t50, _t62, -(_t49 * _t58))) * _t98_inv));
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_3_mulAdd(double[] dest, int destOffset, double _t0, double _t1, double _t3, double _t5, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t55, double _t56, double _t57, double _t58, double _t59, double _t60, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t67, double _t68, double _t69, double _t70, double _t71, double _t72, double _t97_inv, double _sp0, double _t98_inv, double _sp1, double _t120, double _t121, double _t124, double _t125, double _t127, double _t129, double _t131, double _t134, double _t135, double _t137) {
        double _t138 = -(_sp0 * _t57);
        double _t139 = -(_t3 * _t58 * _t98_inv);
        double _t140 = -(_sp1 * _t61);
        double _t141 = -(_sp1 * _t63);
        double _t142 = -(_t5 * _t65 * _t98_inv);
        dest[destOffset] = _t120 * _t121 + (_t138 * _t139 + _t124 * _t125);
        dest[destOffset + 1] = _t140 * _t120 + (_t138 * _t127 + _t141 * _t124);
        dest[destOffset + 2] = _t120 * _t129 + (_t138 * _t142 + _t124 * _t131);
        return invertProduct_degenerate_s13d521b0_4_mulAdd(dest, destOffset, _t51, _t52, _t53, _t55, _t57, _t59, _t67, _t68, _t69, _t70, _t71, _t72, _t97_inv, _t120, _t121, _t124, _t125, _t127, _t129, _t131, _t134, _t135, _t137, _t138, _t139, _t140, _t141, _t142, -(_t0 * _t67 * _t97_inv), -(_t1 * _t68 * _t97_inv), -(_sp0 * _t71), -((_t48 * _t66 + (_t49 * _t60 - _t50 * _t63)) * _t98_inv), -((_t48 * _t64 + (_t49 * _t56 - _t50 * _t61)) * _t98_inv), -((_t50 * _t62 - _t49 * _t58 - _t48 * _t65) * _t98_inv));
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_4_fma(double[] dest, int destOffset, double _t51, double _t52, double _t53, double _t55, double _t57, double _t59, double _t67, double _t68, double _t69, double _t70, double _t71, double _t72, double _t97_inv, double _t120, double _t121, double _t124, double _t125, double _t127, double _t129, double _t131, double _t134, double _t135, double _t137, double _t138, double _t139, double _t140, double _t141, double _t142, double _t143, double _t144, double _t145, double _t154, double _t156, double _t157) {
        dest[destOffset + 3] = java.lang.Math.fma(_t154, _t124, java.lang.Math.fma(_t157, _t138, java.lang.Math.fma(_t156, _t120, -(java.lang.Math.fma(_t51, _t55, java.lang.Math.fma(_t52, _t59, -_t53 * _t57)) * _t97_inv))));
        dest[destOffset + 4] = java.lang.Math.fma(_t143, _t121, java.lang.Math.fma(_t144, _t125, _t139 * _t134));
        dest[destOffset + 5] = java.lang.Math.fma(_t143, _t140, java.lang.Math.fma(_t144, _t141, _t134 * _t127));
        dest[destOffset + 6] = java.lang.Math.fma(_t143, _t129, java.lang.Math.fma(_t144, _t131, _t142 * _t134));
        dest[destOffset + 7] = java.lang.Math.fma(_t154, _t144, java.lang.Math.fma(_t157, _t134, java.lang.Math.fma(_t156, _t143, -(java.lang.Math.fma(-_t51, _t67, java.lang.Math.fma(_t53, _t69, -(_t52 * _t68))) * _t97_inv))));
        dest[destOffset + 8] = java.lang.Math.fma(_t135, _t121, java.lang.Math.fma(_t145, _t139, _t137 * _t125));
        dest[destOffset + 9] = java.lang.Math.fma(_t140, _t135, java.lang.Math.fma(_t145, _t127, _t141 * _t137));
        dest[destOffset + 10] = java.lang.Math.fma(_t135, _t129, java.lang.Math.fma(_t145, _t142, _t137 * _t131));
        dest[destOffset + 11] = java.lang.Math.fma(_t154, _t137, java.lang.Math.fma(_t157, _t145, java.lang.Math.fma(_t156, _t135, -(java.lang.Math.fma(_t51, _t70, java.lang.Math.fma(_t52, _t72, -_t53 * _t71)) * _t97_inv))));
        return dest;
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] invertProduct_degenerate_s13d521b0_4_mulAdd(double[] dest, int destOffset, double _t51, double _t52, double _t53, double _t55, double _t57, double _t59, double _t67, double _t68, double _t69, double _t70, double _t71, double _t72, double _t97_inv, double _t120, double _t121, double _t124, double _t125, double _t127, double _t129, double _t131, double _t134, double _t135, double _t137, double _t138, double _t139, double _t140, double _t141, double _t142, double _t143, double _t144, double _t145, double _t154, double _t156, double _t157) {
        dest[destOffset + 3] = _t154 * _t124 + (_t157 * _t138 + (_t156 * _t120 - (_t51 * _t55 + (_t52 * _t59 - _t53 * _t57)) * _t97_inv));
        dest[destOffset + 4] = _t143 * _t121 + (_t144 * _t125 + _t139 * _t134);
        dest[destOffset + 5] = _t143 * _t140 + (_t144 * _t141 + _t134 * _t127);
        dest[destOffset + 6] = _t143 * _t129 + (_t144 * _t131 + _t142 * _t134);
        dest[destOffset + 7] = _t154 * _t144 + (_t157 * _t134 + (_t156 * _t143 - (_t53 * _t69 - _t52 * _t68 - _t51 * _t67) * _t97_inv));
        dest[destOffset + 8] = _t135 * _t121 + (_t145 * _t139 + _t137 * _t125);
        dest[destOffset + 9] = _t140 * _t135 + (_t145 * _t127 + _t141 * _t137);
        dest[destOffset + 10] = _t135 * _t129 + (_t145 * _t142 + _t137 * _t131);
        dest[destOffset + 11] = _t154 * _t137 + (_t157 * _t145 + (_t156 * _t135 - (_t51 * _t70 + (_t52 * _t72 - _t53 * _t71)) * _t97_inv));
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
        dest[destOffset + 1] = _sp1 * -detCold(_t17, _t18, _t14, _t15);
        return normal_degenerate_s1987ae41_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _sp1, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] normal_degenerate_s1987ae41_1(double[] dest, int destOffset, double _t12, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp2, double _sp1, double _sp0) {
        dest[destOffset + 2] = _sp2 * detCold(_t17, _t18, _t12, _t13);
        dest[destOffset + 3] = _sp0 * -detCold(_t19, _t13, _t20, _t15);
        dest[destOffset + 4] = _sp1 * detCold(_t16, _t18, _t20, _t15);
        dest[destOffset + 5] = _sp2 * -detCold(_t16, _t18, _t19, _t13);
        dest[destOffset + 6] = _sp0 * detCold(_t19, _t12, _t20, _t14);
        dest[destOffset + 7] = _sp1 * -detCold(_t16, _t17, _t20, _t14);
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
        double _t30 = (1.0 / java.lang.Math.sqrt(_t29));
        double _t31 = (1.0 / java.lang.Math.sqrt(_t28));
        double _t32 = (1.0 / java.lang.Math.sqrt(_t27));
        double _t33 = _t30 * _t18;
        double _t34 = _t30 * _t19;
        double _t35 = _t30 * _t20;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t12;
        double _t41 = _t32 * _t14;
        double _t72, _t75, _t87;
        if (java.lang.Math.abs(_t33) < java.lang.Math.abs(_t34)) {
            _t72 = _t35;
            _t75 = 0.0;
            _t87 = -_t34;
        } else {
            _t72 = 0.0;
            _t75 = -_t35;
            _t87 = _t33;
        }
        double _t73, _t76, _t88;
        if (java.lang.Math.abs(_t37) < java.lang.Math.abs(_t38)) {
            _t73 = _t36;
            _t76 = 0.0;
            _t88 = -_t38;
        } else {
            _t73 = 0.0;
            _t76 = -_t36;
            _t88 = _t37;
        }
        double _t74, _t77, _t89;
        if (java.lang.Math.abs(_t40) < java.lang.Math.abs(_t39)) {
            _t74 = _t41;
            _t77 = 0.0;
            _t89 = -_t39;
        } else {
            _t74 = 0.0;
            _t77 = -_t41;
            _t89 = _t40;
        }
        double _t99 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t75, _t75, java.lang.Math.fma(_t87, _t87, _t72 * _t72))));
        double _t100 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t88, _t88, _t73 * _t73))));
        double _t101 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t89, _t89, _t74 * _t74))));
        double _t102 = _t99 * _t72;
        double _t103 = _t100 * _t73;
        double _t104 = _t101 * _t74;
        double _t105 = _t100 * _t76;
        double _t106 = _t99 * _t75;
        double _t107 = _t101 * _t77;
        double _t114 = _t100 * _t88;
        double _t115 = _t101 * _t89;
        double _t116 = _t99 * _t87;
        double _t165, _t167, _t170, _t166, _t168, _t171, _t169, _t172, _t173;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t165 = 0.0;
                    _t167 = 1.0;
                    _t170 = 0.0;
                    _t166 = 0.0;
                    _t168 = 0.0;
                    _t171 = 1.0;
                    _t169 = 0.0;
                    _t172 = 0.0;
                    _t173 = 1.0;
                } else {
                    _t165 = _t102;
                    _t167 = _t116;
                    _t170 = _t106;
                    _t166 = java.lang.Math.fma(_t33, _t102, -(_t34 * _t106));
                    _t168 = java.lang.Math.fma(_t35, _t106, -_t33 * _t116);
                    _t171 = java.lang.Math.fma(_t34, _t116, -(_t35 * _t102));
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t165 = java.lang.Math.fma(_t36, _t105, -_t37 * _t114);
                    _t167 = java.lang.Math.fma(_t37, _t103, -(_t38 * _t105));
                    _t170 = java.lang.Math.fma(_t38, _t114, -(_t36 * _t103));
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t105;
                    _t172 = _t114;
                    _t173 = _t103;
                } else {
                    _t165 = java.lang.Math.fma(_t33, _t36, _t35 * -_t37);
                    _t167 = java.lang.Math.fma(_t34, _t37, -_t33 * _t38);
                    _t170 = java.lang.Math.fma(_t35, _t38, -(_t34 * _t36));
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t115;
                    _t168 = _t104;
                    _t171 = _t107;
                    _t169 = java.lang.Math.fma(_t39, _t115, -(_t41 * _t104));
                    _t172 = java.lang.Math.fma(_t40, _t104, -(_t39 * _t107));
                    _t173 = java.lang.Math.fma(_t41, _t107, -_t40 * _t115);
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = java.lang.Math.fma(_t33, _t39, -(_t34 * _t40));
                    _t168 = java.lang.Math.fma(_t35, _t40, -_t33 * _t41);
                    _t171 = java.lang.Math.fma(_t34, _t41, -(_t35 * _t39));
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = java.lang.Math.fma(_t39, _t36, -(_t41 * _t38));
                    _t172 = java.lang.Math.fma(_t40, _t38, -(_t39 * _t37));
                    _t173 = java.lang.Math.fma(_t41, _t37, -_t40 * _t36);
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        }
        double _t182 = _t170 - _t166;
        double _t184 = _t170 + _t166;
        double _t194, _t195, _t196;
        if (java.lang.Math.fma(java.lang.Math.fma(_t165, _t166, -(_t167 * _t168)), _t169, java.lang.Math.fma(java.lang.Math.fma(_t170, _t168, -(_t165 * _t171)), _t172, java.lang.Math.fma(_t167, _t171, -(_t170 * _t166)) * _t173)) < 0.0) {
            _t194 = -_t173;
            _t195 = -_t172;
            _t196 = -_t169;
        } else {
            _t194 = _t173;
            _t195 = _t172;
            _t196 = _t169;
        }
        double _t199 = _t195 + _t165;
        double _t200 = _t196 + _t168;
        double _t201 = _t168 - _t196;
        double _t202 = _t195 - _t165;
        double _t206 = _t194 + _t167 + _t171;
        double _t207 = 1.0 + _t206;
        double _t208 = 1.0 + _t194 - _t167 - _t171;
        double _t209 = 1.0 + _t167 - _t194 - _t171;
        double _t210 = 1.0 + _t171 - _t194 - _t167;
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t207));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t209));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t210));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t208));
        if (_t206 > 0.0) {
            dest[destOffset + 3] = _sp0 * _t182;
            dest[destOffset + 4] = _sp0 * _t201;
            dest[destOffset + 5] = _sp0 * _t202;
            dest[destOffset + 6] = 0.5 * java.lang.Math.sqrt(_t207);
        } else {
            if (_t194 > Math.max(_t167, _t171)) {
                dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t208);
                dest[destOffset + 4] = _sp3 * _t199;
                dest[destOffset + 5] = _sp3 * _t200;
                dest[destOffset + 6] = _sp3 * _t182;
            } else {
                if (_t167 > _t171) {
                    dest[destOffset + 3] = _sp1 * _t199;
                    dest[destOffset + 4] = 0.5 * java.lang.Math.sqrt(_t209);
                    dest[destOffset + 5] = _sp1 * _t184;
                    dest[destOffset + 6] = _sp1 * _t201;
                } else {
                    dest[destOffset + 3] = _sp2 * _t200;
                    dest[destOffset + 4] = _sp2 * _t184;
                    dest[destOffset + 5] = 0.5 * java.lang.Math.sqrt(_t210);
                    dest[destOffset + 6] = _sp2 * _t202;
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
        double _t30 = (1.0 / java.lang.Math.sqrt(_t29));
        double _t31 = (1.0 / java.lang.Math.sqrt(_t28));
        double _t32 = (1.0 / java.lang.Math.sqrt(_t27));
        double _t33 = _t30 * _t18;
        double _t34 = _t30 * _t19;
        double _t35 = _t30 * _t20;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t12;
        double _t41 = _t32 * _t14;
        double _t72, _t75, _t87;
        if (java.lang.Math.abs(_t33) < java.lang.Math.abs(_t34)) {
            _t72 = _t35;
            _t75 = 0.0;
            _t87 = -_t34;
        } else {
            _t72 = 0.0;
            _t75 = -_t35;
            _t87 = _t33;
        }
        double _t73, _t76, _t88;
        if (java.lang.Math.abs(_t37) < java.lang.Math.abs(_t38)) {
            _t73 = _t36;
            _t76 = 0.0;
            _t88 = -_t38;
        } else {
            _t73 = 0.0;
            _t76 = -_t36;
            _t88 = _t37;
        }
        double _t74, _t77, _t89;
        if (java.lang.Math.abs(_t40) < java.lang.Math.abs(_t39)) {
            _t74 = _t41;
            _t77 = 0.0;
            _t89 = -_t39;
        } else {
            _t74 = 0.0;
            _t77 = -_t41;
            _t89 = _t40;
        }
        double _t99 = (1.0 / java.lang.Math.sqrt(_t75 * _t75 + (_t87 * _t87 + _t72 * _t72)));
        double _t100 = (1.0 / java.lang.Math.sqrt(_t76 * _t76 + (_t88 * _t88 + _t73 * _t73)));
        double _t101 = (1.0 / java.lang.Math.sqrt(_t77 * _t77 + (_t89 * _t89 + _t74 * _t74)));
        double _t102 = _t99 * _t72;
        double _t103 = _t100 * _t73;
        double _t104 = _t101 * _t74;
        double _t105 = _t100 * _t76;
        double _t106 = _t99 * _t75;
        double _t107 = _t101 * _t77;
        double _t114 = _t100 * _t88;
        double _t115 = _t101 * _t89;
        double _t116 = _t99 * _t87;
        double _t165, _t167, _t170, _t166, _t168, _t171, _t169, _t172, _t173;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t165 = 0.0;
                    _t167 = 1.0;
                    _t170 = 0.0;
                    _t166 = 0.0;
                    _t168 = 0.0;
                    _t171 = 1.0;
                    _t169 = 0.0;
                    _t172 = 0.0;
                    _t173 = 1.0;
                } else {
                    _t165 = _t102;
                    _t167 = _t116;
                    _t170 = _t106;
                    _t166 = _t33 * _t102 - _t34 * _t106;
                    _t168 = _t35 * _t106 - _t33 * _t116;
                    _t171 = _t34 * _t116 - _t35 * _t102;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t165 = _t36 * _t105 - _t37 * _t114;
                    _t167 = _t37 * _t103 - _t38 * _t105;
                    _t170 = _t38 * _t114 - _t36 * _t103;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t105;
                    _t172 = _t114;
                    _t173 = _t103;
                } else {
                    _t165 = _t33 * _t36 - _t35 * _t37;
                    _t167 = _t34 * _t37 - _t33 * _t38;
                    _t170 = _t35 * _t38 - _t34 * _t36;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t115;
                    _t168 = _t104;
                    _t171 = _t107;
                    _t169 = _t39 * _t115 - _t41 * _t104;
                    _t172 = _t40 * _t104 - _t39 * _t107;
                    _t173 = _t41 * _t107 - _t40 * _t115;
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t33 * _t39 - _t34 * _t40;
                    _t168 = _t35 * _t40 - _t33 * _t41;
                    _t171 = _t34 * _t41 - _t35 * _t39;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t39 * _t36 - _t41 * _t38;
                    _t172 = _t40 * _t38 - _t39 * _t37;
                    _t173 = _t41 * _t37 - _t40 * _t36;
                } else {
                    _t165 = _t39;
                    _t167 = _t41;
                    _t170 = _t40;
                    _t166 = _t36;
                    _t168 = _t38;
                    _t171 = _t37;
                    _t169 = _t33;
                    _t172 = _t35;
                    _t173 = _t34;
                }
            }
        }
        double _t182 = _t170 - _t166;
        double _t184 = _t170 + _t166;
        double _t194, _t195, _t196;
        if ((_t165 * _t166 - _t167 * _t168) * _t169 + ((_t170 * _t168 - _t165 * _t171) * _t172 + (_t167 * _t171 - _t170 * _t166) * _t173) < 0.0) {
            _t194 = -_t173;
            _t195 = -_t172;
            _t196 = -_t169;
        } else {
            _t194 = _t173;
            _t195 = _t172;
            _t196 = _t169;
        }
        double _t199 = _t195 + _t165;
        double _t200 = _t196 + _t168;
        double _t201 = _t168 - _t196;
        double _t202 = _t195 - _t165;
        double _t206 = _t194 + _t167 + _t171;
        double _t207 = 1.0 + _t206;
        double _t208 = 1.0 + _t194 - _t167 - _t171;
        double _t209 = 1.0 + _t167 - _t194 - _t171;
        double _t210 = 1.0 + _t171 - _t194 - _t167;
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t207));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t209));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t210));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t208));
        if (_t206 > 0.0) {
            dest[destOffset + 3] = _sp0 * _t182;
            dest[destOffset + 4] = _sp0 * _t201;
            dest[destOffset + 5] = _sp0 * _t202;
            dest[destOffset + 6] = 0.5 * java.lang.Math.sqrt(_t207);
        } else {
            if (_t194 > Math.max(_t167, _t171)) {
                dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t208);
                dest[destOffset + 4] = _sp3 * _t199;
                dest[destOffset + 5] = _sp3 * _t200;
                dest[destOffset + 6] = _sp3 * _t182;
            } else {
                if (_t167 > _t171) {
                    dest[destOffset + 3] = _sp1 * _t199;
                    dest[destOffset + 4] = 0.5 * java.lang.Math.sqrt(_t209);
                    dest[destOffset + 5] = _sp1 * _t184;
                    dest[destOffset + 6] = _sp1 * _t201;
                } else {
                    dest[destOffset + 3] = _sp2 * _t200;
                    dest[destOffset + 4] = _sp2 * _t184;
                    dest[destOffset + 5] = 0.5 * java.lang.Math.sqrt(_t210);
                    dest[destOffset + 6] = _sp2 * _t202;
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
        double _t30 = (1.0 / java.lang.Math.sqrt(_t29));
        double _t31 = (1.0 / java.lang.Math.sqrt(_t28));
        double _t32 = (1.0 / java.lang.Math.sqrt(_t27));
        double _t35 = _t30 * _t18;
        double _t36 = _t30 * _t19;
        double _t37 = _t30 * _t20;
        double _t38 = _t31 * _t17;
        double _t39 = _t31 * _t15;
        double _t40 = _t31 * _t16;
        double _t41 = _t32 * _t13;
        double _t42 = _t32 * _t12;
        double _t43 = _t32 * _t14;
        double _t56 = _t29 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t29) / _t2;
        double _t75, _t78, _t90;
        if (java.lang.Math.abs(_t35) < java.lang.Math.abs(_t36)) {
            _t75 = _t37;
            _t78 = 0.0;
            _t90 = -_t36;
        } else {
            _t75 = 0.0;
            _t78 = -_t37;
            _t90 = _t35;
        }
        double _t76, _t79, _t91;
        if (java.lang.Math.abs(_t39) < java.lang.Math.abs(_t40)) {
            _t76 = _t38;
            _t79 = 0.0;
            _t91 = -_t40;
        } else {
            _t76 = 0.0;
            _t79 = -_t38;
            _t91 = _t39;
        }
        double _t77, _t80, _t92;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t41)) {
            _t77 = _t43;
            _t80 = 0.0;
            _t92 = -_t41;
        } else {
            _t77 = 0.0;
            _t80 = -_t43;
            _t92 = _t42;
        }
        double _t102 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t90, _t90, _t75 * _t75))));
        double _t103 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t79, _t79, java.lang.Math.fma(_t91, _t91, _t76 * _t76))));
        double _t104 = (1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t80, _t80, java.lang.Math.fma(_t92, _t92, _t77 * _t77))));
        double _t105 = _t102 * _t75;
        double _t106 = _t103 * _t76;
        double _t107 = _t104 * _t77;
        double _t108 = _t103 * _t79;
        double _t109 = _t102 * _t78;
        double _t110 = _t104 * _t80;
        double _t117 = _t103 * _t91;
        double _t118 = _t104 * _t92;
        double _t119 = _t102 * _t90;
        double _t168, _t170, _t173, _t169, _t171, _t174, _t172, _t175, _t176;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t168 = 0.0;
                    _t170 = 1.0;
                    _t173 = 0.0;
                    _t169 = 0.0;
                    _t171 = 0.0;
                    _t174 = 1.0;
                    _t172 = 0.0;
                    _t175 = 0.0;
                    _t176 = 1.0;
                } else {
                    _t168 = _t105;
                    _t170 = _t119;
                    _t173 = _t109;
                    _t169 = java.lang.Math.fma(_t35, _t105, -(_t36 * _t109));
                    _t171 = java.lang.Math.fma(_t37, _t109, -_t35 * _t119);
                    _t174 = java.lang.Math.fma(_t36, _t119, -(_t37 * _t105));
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t168 = java.lang.Math.fma(_t38, _t108, -_t39 * _t117);
                    _t170 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t108));
                    _t173 = java.lang.Math.fma(_t40, _t117, -(_t38 * _t106));
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t108;
                    _t175 = _t117;
                    _t176 = _t106;
                } else {
                    _t168 = java.lang.Math.fma(_t35, _t38, _t37 * -_t39);
                    _t170 = java.lang.Math.fma(_t36, _t39, -_t35 * _t40);
                    _t173 = java.lang.Math.fma(_t37, _t40, -(_t36 * _t38));
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t118;
                    _t171 = _t107;
                    _t174 = _t110;
                    _t172 = java.lang.Math.fma(_t41, _t118, -(_t43 * _t107));
                    _t175 = java.lang.Math.fma(_t42, _t107, -(_t41 * _t110));
                    _t176 = java.lang.Math.fma(_t43, _t110, -_t42 * _t118);
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = java.lang.Math.fma(_t35, _t41, -(_t36 * _t42));
                    _t171 = java.lang.Math.fma(_t37, _t42, -_t35 * _t43);
                    _t174 = java.lang.Math.fma(_t36, _t43, -(_t37 * _t41));
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = java.lang.Math.fma(_t41, _t38, -(_t43 * _t40));
                    _t175 = java.lang.Math.fma(_t42, _t40, -(_t41 * _t39));
                    _t176 = java.lang.Math.fma(_t43, _t39, -_t42 * _t38);
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        }
        double _t185 = _t173 - _t169;
        double _t186 = Math.max(_t170, _t174);
        double _t187 = _t173 + _t169;
        double _t196 = java.lang.Math.fma(java.lang.Math.fma(_t168, _t169, -(_t170 * _t171)), _t172, java.lang.Math.fma(java.lang.Math.fma(_t173, _t171, -(_t168 * _t174)), _t175, java.lang.Math.fma(_t170, _t174, -(_t173 * _t169)) * _t176));
        double _t197, _t198, _t199;
        if (_t196 < 0.0) {
            _t197 = -_t176;
            _t198 = -_t175;
            _t199 = -_t172;
        } else {
            _t197 = _t176;
            _t198 = _t175;
            _t199 = _t172;
        }
        double _t202 = _t198 + _t168;
        double _t203 = _t199 + _t171;
        double _t204 = _t171 - _t199;
        double _t205 = _t198 - _t168;
        double _t209 = _t197 + _t170 + _t174;
        double _t210 = 1.0 + _t209;
        double _t211 = 1.0 + _t197 - _t170 - _t174;
        double _t212 = 1.0 + _t170 - _t197 - _t174;
        double _t213 = 1.0 + _t174 - _t197 - _t170;
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t210));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t212));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t213));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t211));
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t209 > 0.0 ? _sp0 * _t185 : _t197 > _t186 ? 0.5 * java.lang.Math.sqrt(_t211) : _t170 > _t174 ? _sp1 * _t202 : _sp2 * _t203;
        dest[destOffset + 4] = _t209 > 0.0 ? _sp0 * _t204 : _t197 > _t186 ? _sp3 * _t202 : _t170 > _t174 ? 0.5 * java.lang.Math.sqrt(_t212) : _sp2 * _t187;
        dest[destOffset + 5] = _t209 > 0.0 ? _sp0 * _t205 : _t197 > _t186 ? _sp3 * _t203 : _t170 > _t174 ? _sp1 * _t187 : 0.5 * java.lang.Math.sqrt(_t213);
        dest[destOffset + 6] = _t209 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t210) : _t197 > _t186 ? _sp3 * _t185 : _t170 > _t174 ? _sp1 * _t204 : _sp2 * _t205;
        dest[destOffset + 7] = _t196 < 0.0 ? -_t56 : _t56;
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
        double _t30 = (1.0 / java.lang.Math.sqrt(_t29));
        double _t31 = (1.0 / java.lang.Math.sqrt(_t28));
        double _t32 = (1.0 / java.lang.Math.sqrt(_t27));
        double _t35 = _t30 * _t18;
        double _t36 = _t30 * _t19;
        double _t37 = _t30 * _t20;
        double _t38 = _t31 * _t17;
        double _t39 = _t31 * _t15;
        double _t40 = _t31 * _t16;
        double _t41 = _t32 * _t13;
        double _t42 = _t32 * _t12;
        double _t43 = _t32 * _t14;
        double _t56 = _t29 <= 0.0 ? 0.0 : java.lang.Math.sqrt(_t29) / _t2;
        double _t75, _t78, _t90;
        if (java.lang.Math.abs(_t35) < java.lang.Math.abs(_t36)) {
            _t75 = _t37;
            _t78 = 0.0;
            _t90 = -_t36;
        } else {
            _t75 = 0.0;
            _t78 = -_t37;
            _t90 = _t35;
        }
        double _t76, _t79, _t91;
        if (java.lang.Math.abs(_t39) < java.lang.Math.abs(_t40)) {
            _t76 = _t38;
            _t79 = 0.0;
            _t91 = -_t40;
        } else {
            _t76 = 0.0;
            _t79 = -_t38;
            _t91 = _t39;
        }
        double _t77, _t80, _t92;
        if (java.lang.Math.abs(_t42) < java.lang.Math.abs(_t41)) {
            _t77 = _t43;
            _t80 = 0.0;
            _t92 = -_t41;
        } else {
            _t77 = 0.0;
            _t80 = -_t43;
            _t92 = _t42;
        }
        double _t102 = (1.0 / java.lang.Math.sqrt(_t78 * _t78 + (_t90 * _t90 + _t75 * _t75)));
        double _t103 = (1.0 / java.lang.Math.sqrt(_t79 * _t79 + (_t91 * _t91 + _t76 * _t76)));
        double _t104 = (1.0 / java.lang.Math.sqrt(_t80 * _t80 + (_t92 * _t92 + _t77 * _t77)));
        double _t105 = _t102 * _t75;
        double _t106 = _t103 * _t76;
        double _t107 = _t104 * _t77;
        double _t108 = _t103 * _t79;
        double _t109 = _t102 * _t78;
        double _t110 = _t104 * _t80;
        double _t117 = _t103 * _t91;
        double _t118 = _t104 * _t92;
        double _t119 = _t102 * _t90;
        double _t168, _t170, _t173, _t169, _t171, _t174, _t172, _t175, _t176;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t168 = 0.0;
                    _t170 = 1.0;
                    _t173 = 0.0;
                    _t169 = 0.0;
                    _t171 = 0.0;
                    _t174 = 1.0;
                    _t172 = 0.0;
                    _t175 = 0.0;
                    _t176 = 1.0;
                } else {
                    _t168 = _t105;
                    _t170 = _t119;
                    _t173 = _t109;
                    _t169 = _t35 * _t105 - _t36 * _t109;
                    _t171 = _t37 * _t109 - _t35 * _t119;
                    _t174 = _t36 * _t119 - _t37 * _t105;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t168 = _t38 * _t108 - _t39 * _t117;
                    _t170 = _t39 * _t106 - _t40 * _t108;
                    _t173 = _t40 * _t117 - _t38 * _t106;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t108;
                    _t175 = _t117;
                    _t176 = _t106;
                } else {
                    _t168 = _t35 * _t38 - _t37 * _t39;
                    _t170 = _t36 * _t39 - _t35 * _t40;
                    _t173 = _t37 * _t40 - _t36 * _t38;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t118;
                    _t171 = _t107;
                    _t174 = _t110;
                    _t172 = _t41 * _t118 - _t43 * _t107;
                    _t175 = _t42 * _t107 - _t41 * _t110;
                    _t176 = _t43 * _t110 - _t42 * _t118;
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t35 * _t41 - _t36 * _t42;
                    _t171 = _t37 * _t42 - _t35 * _t43;
                    _t174 = _t36 * _t43 - _t37 * _t41;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t41 * _t38 - _t43 * _t40;
                    _t175 = _t42 * _t40 - _t41 * _t39;
                    _t176 = _t43 * _t39 - _t42 * _t38;
                } else {
                    _t168 = _t41;
                    _t170 = _t43;
                    _t173 = _t42;
                    _t169 = _t38;
                    _t171 = _t40;
                    _t174 = _t39;
                    _t172 = _t35;
                    _t175 = _t37;
                    _t176 = _t36;
                }
            }
        }
        double _t185 = _t173 - _t169;
        double _t186 = Math.max(_t170, _t174);
        double _t187 = _t173 + _t169;
        double _t196 = (_t168 * _t169 - _t170 * _t171) * _t172 + ((_t173 * _t171 - _t168 * _t174) * _t175 + (_t170 * _t174 - _t173 * _t169) * _t176);
        double _t197, _t198, _t199;
        if (_t196 < 0.0) {
            _t197 = -_t176;
            _t198 = -_t175;
            _t199 = -_t172;
        } else {
            _t197 = _t176;
            _t198 = _t175;
            _t199 = _t172;
        }
        double _t202 = _t198 + _t168;
        double _t203 = _t199 + _t171;
        double _t204 = _t171 - _t199;
        double _t205 = _t198 - _t168;
        double _t209 = _t197 + _t170 + _t174;
        double _t210 = 1.0 + _t209;
        double _t211 = 1.0 + _t197 - _t170 - _t174;
        double _t212 = 1.0 + _t170 - _t197 - _t174;
        double _t213 = 1.0 + _t174 - _t197 - _t170;
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t210));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t212));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t213));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t211));
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t209 > 0.0 ? _sp0 * _t185 : _t197 > _t186 ? 0.5 * java.lang.Math.sqrt(_t211) : _t170 > _t174 ? _sp1 * _t202 : _sp2 * _t203;
        dest[destOffset + 4] = _t209 > 0.0 ? _sp0 * _t204 : _t197 > _t186 ? _sp3 * _t202 : _t170 > _t174 ? 0.5 * java.lang.Math.sqrt(_t212) : _sp2 * _t187;
        dest[destOffset + 5] = _t209 > 0.0 ? _sp0 * _t205 : _t197 > _t186 ? _sp3 * _t203 : _t170 > _t174 ? _sp1 * _t187 : 0.5 * java.lang.Math.sqrt(_t213);
        dest[destOffset + 6] = _t209 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t210) : _t197 > _t186 ? _sp3 * _t185 : _t170 > _t174 ? _sp1 * _t204 : _sp2 * _t205;
        dest[destOffset + 7] = _t196 < 0.0 ? -_t56 : _t56;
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
        return composeTRSMul_scalar_s68e9003e_1_fma(dest, destOffset, translationX, translationY, translationZ, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], java.lang.Math.fma(rotationX, rotationZ, _t3) * _t0, java.lang.Math.fma(rotationX, rotationY, _t5) * _t1, java.lang.Math.fma(rotationX, rotationW, rotationY * rotationZ) * _t2, java.lang.Math.fma(rotationX, rotationY, -_t5) * _t2, java.lang.Math.fma(rotationY, rotationZ, -(rotationX * rotationW)) * _t0, java.lang.Math.fma(rotationX, rotationZ, -_t3) * _t1, java.lang.Math.fma(-java.lang.Math.fma(rotationY, rotationY, _t4), _t1, scaleX), java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, _t4), _t2, scaleY), java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, rotationY * rotationY), _t0, scaleZ));
    }

    /** {@code composeTRSMul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] composeTRSMul_scalar_mulAdd(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        double _t0 = scaleZ + scaleZ;
        double _t1 = scaleX + scaleX;
        double _t2 = scaleY + scaleY;
        double _t3 = rotationY * rotationW;
        double _t4 = rotationZ * rotationZ;
        double _t5 = rotationZ * rotationW;
        return composeTRSMul_scalar_s68e9003e_1_mulAdd(dest, destOffset, translationX, translationY, translationZ, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], (rotationX * rotationZ + _t3) * _t0, (rotationX * rotationY + _t5) * _t1, (rotationX * rotationW + rotationY * rotationZ) * _t2, (rotationX * rotationY - _t5) * _t2, (rotationY * rotationZ - rotationX * rotationW) * _t0, (rotationX * rotationZ - _t3) * _t1, scaleX - (rotationY * rotationY + _t4) * _t1, scaleY - (rotationX * rotationX + _t4) * _t2, scaleZ - (rotationX * rotationX + rotationY * rotationY) * _t0);
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_s68e9003e_1_fma(double[] dest, int destOffset, double translationX, double translationY, double translationZ, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32) {
        dest[destOffset] = java.lang.Math.fma(_m20, _t24, java.lang.Math.fma(_m00, _t30, _m10 * _t27));
        dest[destOffset + 1] = java.lang.Math.fma(_m21, _t24, java.lang.Math.fma(_m01, _t30, _m11 * _t27));
        dest[destOffset + 2] = java.lang.Math.fma(_m22, _t24, java.lang.Math.fma(_m02, _t30, _m12 * _t27));
        dest[destOffset + 3] = java.lang.Math.fma(_m03, _t30, java.lang.Math.fma(_m13, _t27, java.lang.Math.fma(_m23, _t24, translationX)));
        dest[destOffset + 4] = java.lang.Math.fma(_m20, _t28, java.lang.Math.fma(_m00, _t25, _m10 * _t31));
        dest[destOffset + 5] = java.lang.Math.fma(_m21, _t28, java.lang.Math.fma(_m01, _t25, _m11 * _t31));
        dest[destOffset + 6] = java.lang.Math.fma(_m22, _t28, java.lang.Math.fma(_m02, _t25, _m12 * _t31));
        dest[destOffset + 7] = java.lang.Math.fma(_m03, _t25, java.lang.Math.fma(_m13, _t31, java.lang.Math.fma(_m23, _t28, translationY)));
        dest[destOffset + 8] = java.lang.Math.fma(_m20, _t32, java.lang.Math.fma(_m00, _t29, _m10 * _t26));
        dest[destOffset + 9] = java.lang.Math.fma(_m21, _t32, java.lang.Math.fma(_m01, _t29, _m11 * _t26));
        dest[destOffset + 10] = java.lang.Math.fma(_m22, _t32, java.lang.Math.fma(_m02, _t29, _m12 * _t26));
        dest[destOffset + 11] = java.lang.Math.fma(_m03, _t29, java.lang.Math.fma(_m13, _t26, java.lang.Math.fma(_m23, _t32, translationZ)));
        return dest;
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_s68e9003e_1_mulAdd(double[] dest, int destOffset, double translationX, double translationY, double translationZ, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32) {
        dest[destOffset] = _m20 * _t24 + (_m00 * _t30 + _m10 * _t27);
        dest[destOffset + 1] = _m21 * _t24 + (_m01 * _t30 + _m11 * _t27);
        dest[destOffset + 2] = _m22 * _t24 + (_m02 * _t30 + _m12 * _t27);
        dest[destOffset + 3] = _m03 * _t30 + (_m13 * _t27 + (_m23 * _t24 + translationX));
        dest[destOffset + 4] = _m20 * _t28 + (_m00 * _t25 + _m10 * _t31);
        dest[destOffset + 5] = _m21 * _t28 + (_m01 * _t25 + _m11 * _t31);
        dest[destOffset + 6] = _m22 * _t28 + (_m02 * _t25 + _m12 * _t31);
        dest[destOffset + 7] = _m03 * _t25 + (_m13 * _t31 + (_m23 * _t28 + translationY));
        dest[destOffset + 8] = _m20 * _t32 + (_m00 * _t29 + _m10 * _t26);
        dest[destOffset + 9] = _m21 * _t32 + (_m01 * _t29 + _m11 * _t26);
        dest[destOffset + 10] = _m22 * _t32 + (_m02 * _t29 + _m12 * _t26);
        dest[destOffset + 11] = _m03 * _t29 + (_m13 * _t26 + (_m23 * _t32 + translationZ));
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
        return composeTRSMul_scalar_sa5f27970_1_fma(dest, destOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], _rotationx, _rotationy, _rotationz, _rotationw, _scalex, _scaley, _scalez, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], _t0, _t1, _t2, _t3, _rotationz * _rotationz, java.lang.Math.fma(_rotationx, _rotationz, _t3) * _t0, java.lang.Math.fma(_rotationx, _rotationy, _t5) * _t1, java.lang.Math.fma(_rotationx, _rotationw, _rotationy * _rotationz) * _t2, java.lang.Math.fma(_rotationx, _rotationy, -_t5) * _t2);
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
        return composeTRSMul_scalar_sa5f27970_1_mulAdd(dest, destOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], _rotationx, _rotationy, _rotationz, _rotationw, _scalex, _scaley, _scalez, m[mOffset], m[mOffset + 1], m[mOffset + 2], m[mOffset + 3], m[mOffset + 4], m[mOffset + 5], m[mOffset + 6], m[mOffset + 7], m[mOffset + 8], m[mOffset + 9], m[mOffset + 10], m[mOffset + 11], _t0, _t1, _t2, _t3, _rotationz * _rotationz, (_rotationx * _rotationz + _t3) * _t0, (_rotationx * _rotationy + _t5) * _t1, (_rotationx * _rotationw + _rotationy * _rotationz) * _t2, (_rotationx * _rotationy - _t5) * _t2);
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_1_fma(double[] dest, int destOffset, double _translationx, double _translationy, double _translationz, double _rotationx, double _rotationy, double _rotationz, double _rotationw, double _scalex, double _scaley, double _scalez, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t24, double _t25, double _t26, double _t27) {
        double _t28 = java.lang.Math.fma(_rotationy, _rotationz, -(_rotationx * _rotationw)) * _t0;
        double _t30 = java.lang.Math.fma(-java.lang.Math.fma(_rotationy, _rotationy, _t4), _t1, _scalex);
        double _t31 = java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _t4), _t2, _scaley);
        dest[destOffset] = java.lang.Math.fma(_m20, _t24, java.lang.Math.fma(_m00, _t30, _m10 * _t27));
        dest[destOffset + 1] = java.lang.Math.fma(_m21, _t24, java.lang.Math.fma(_m01, _t30, _m11 * _t27));
        dest[destOffset + 2] = java.lang.Math.fma(_m22, _t24, java.lang.Math.fma(_m02, _t30, _m12 * _t27));
        dest[destOffset + 3] = java.lang.Math.fma(_m03, _t30, java.lang.Math.fma(_m13, _t27, java.lang.Math.fma(_m23, _t24, _translationx)));
        dest[destOffset + 4] = java.lang.Math.fma(_m20, _t28, java.lang.Math.fma(_m00, _t25, _m10 * _t31));
        dest[destOffset + 5] = java.lang.Math.fma(_m21, _t28, java.lang.Math.fma(_m01, _t25, _m11 * _t31));
        dest[destOffset + 6] = java.lang.Math.fma(_m22, _t28, java.lang.Math.fma(_m02, _t25, _m12 * _t31));
        return composeTRSMul_scalar_sa5f27970_2_fma(dest, destOffset, _translationy, _translationz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t25, _t26, _t28, java.lang.Math.fma(_rotationx, _rotationz, -_t3) * _t1, _t31, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _rotationy * _rotationy), _t0, _scalez));
    }

    /** Piece 2 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_1_mulAdd(double[] dest, int destOffset, double _translationx, double _translationy, double _translationz, double _rotationx, double _rotationy, double _rotationz, double _rotationw, double _scalex, double _scaley, double _scalez, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t0, double _t1, double _t2, double _t3, double _t4, double _t24, double _t25, double _t26, double _t27) {
        double _t28 = (_rotationy * _rotationz - _rotationx * _rotationw) * _t0;
        double _t30 = _scalex - (_rotationy * _rotationy + _t4) * _t1;
        double _t31 = _scaley - (_rotationx * _rotationx + _t4) * _t2;
        dest[destOffset] = _m20 * _t24 + (_m00 * _t30 + _m10 * _t27);
        dest[destOffset + 1] = _m21 * _t24 + (_m01 * _t30 + _m11 * _t27);
        dest[destOffset + 2] = _m22 * _t24 + (_m02 * _t30 + _m12 * _t27);
        dest[destOffset + 3] = _m03 * _t30 + (_m13 * _t27 + (_m23 * _t24 + _translationx));
        dest[destOffset + 4] = _m20 * _t28 + (_m00 * _t25 + _m10 * _t31);
        dest[destOffset + 5] = _m21 * _t28 + (_m01 * _t25 + _m11 * _t31);
        dest[destOffset + 6] = _m22 * _t28 + (_m02 * _t25 + _m12 * _t31);
        return composeTRSMul_scalar_sa5f27970_2_mulAdd(dest, destOffset, _translationy, _translationz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t25, _t26, _t28, (_rotationx * _rotationz - _t3) * _t1, _t31, _scalez - (_rotationx * _rotationx + _rotationy * _rotationy) * _t0);
    }

    /** Piece 3 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_2_fma(double[] dest, int destOffset, double _translationy, double _translationz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t25, double _t26, double _t28, double _t29, double _t31, double _t32) {
        dest[destOffset + 7] = java.lang.Math.fma(_m03, _t25, java.lang.Math.fma(_m13, _t31, java.lang.Math.fma(_m23, _t28, _translationy)));
        dest[destOffset + 8] = java.lang.Math.fma(_m20, _t32, java.lang.Math.fma(_m00, _t29, _m10 * _t26));
        dest[destOffset + 9] = java.lang.Math.fma(_m21, _t32, java.lang.Math.fma(_m01, _t29, _m11 * _t26));
        dest[destOffset + 10] = java.lang.Math.fma(_m22, _t32, java.lang.Math.fma(_m02, _t29, _m12 * _t26));
        dest[destOffset + 11] = java.lang.Math.fma(_m03, _t29, java.lang.Math.fma(_m13, _t26, java.lang.Math.fma(_m23, _t32, _translationz)));
        return dest;
    }

    /** Piece 3 of {@code composeTRSMul_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMul_scalar_sa5f27970_2_mulAdd(double[] dest, int destOffset, double _translationy, double _translationz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t25, double _t26, double _t28, double _t29, double _t31, double _t32) {
        dest[destOffset + 7] = _m03 * _t25 + (_m13 * _t31 + (_m23 * _t28 + _translationy));
        dest[destOffset + 8] = _m20 * _t32 + (_m00 * _t29 + _m10 * _t26);
        dest[destOffset + 9] = _m21 * _t32 + (_m01 * _t29 + _m11 * _t26);
        dest[destOffset + 10] = _m22 * _t32 + (_m02 * _t29 + _m12 * _t26);
        dest[destOffset + 11] = _m03 * _t29 + (_m13 * _t26 + (_m23 * _t32 + _translationz));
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
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirX * _t6;
            _t12 = dirZ * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t12, java.lang.Math.fma(upX, _t11, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t11, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t12, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t11));
        double _t28 = java.lang.Math.fma(_t19, _t12, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t11, -(_t18 * _t12));
        return lookAlong_lh_scalar_s963f2943_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t27, _t28, _t29, java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29)));
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirX * _t6;
            _t12 = dirZ * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t12 + (upX * _t11 + upY * _t13));
        double _t18 = _t17 * _t11 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t12 + upZ;
        double _t27 = _t18 * _t13 - _t19 * _t11;
        double _t28 = _t19 * _t12 - _t20 * _t13;
        double _t29 = _t20 * _t11 - _t18 * _t12;
        return lookAlong_lh_scalar_s963f2943_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t27, _t28, _t29, _t27 * _t27 + (_t28 * _t28 + _t29 * _t29));
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s963f2943_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32) {
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t38, _t13, -(_t39 * _t12));
        double _t47 = java.lang.Math.fma(_t37, _t12, -(_t38 * _t11));
        double _t48 = java.lang.Math.fma(_t39, _t11, -(_t37 * _t13));
        dest[destOffset] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t37, _self01 * _t46));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t39, _self01 * _t47));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t38, _self01 * _t48));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t39, _self11 * _t47));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t38, _self11 * _t48));
        return lookAlong_lh_scalar_s963f2943_2_fma(dest, destOffset, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s963f2943_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32) {
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t38 * _t13 - _t39 * _t12;
        double _t47 = _t37 * _t12 - _t38 * _t11;
        double _t48 = _t39 * _t11 - _t37 * _t13;
        dest[destOffset] = _self02 * _t11 + (_self00 * _t37 + _self01 * _t46);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t39 + _self01 * _t47);
        dest[destOffset + 2] = _self02 * _t12 + (_self00 * _t38 + _self01 * _t48);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t11 + (_self10 * _t37 + _self11 * _t46);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t39 + _self11 * _t47);
        dest[destOffset + 6] = _self12 * _t12 + (_self10 * _t38 + _self11 * _t48);
        return lookAlong_lh_scalar_s963f2943_2_mulAdd(dest, destOffset, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s963f2943_2_fma(double[] dest, int destOffset, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t39, _self21 * _t47));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t38, _self21 * _t48));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s963f2943_2_mulAdd(double[] dest, int destOffset, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t11 + (_self20 * _t37 + _self21 * _t46);
        dest[destOffset + 9] = _self22 * _t13 + (_self20 * _t39 + _self21 * _t47);
        dest[destOffset + 10] = _self22 * _t12 + (_self20 * _t38 + _self21 * _t48);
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
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = dirX * _t9;
            _t15 = dirZ * _t9;
            _t16 = dirY * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t15, java.lang.Math.fma(upX, _t14, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, upY);
        double _t22 = java.lang.Math.fma(_t20, _t14, upX);
        double _t23 = java.lang.Math.fma(_t20, _t15, upZ);
        return lookAlong_rh_scalar_sfca7d279_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t14, -(_t22 * _t16)), java.lang.Math.fma(_t22, _t15, -(_t23 * _t14)), java.lang.Math.fma(_t23, _t16, -(_t21 * _t15)));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = dirX * _t9;
            _t15 = dirZ * _t9;
            _t16 = dirY * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t15 + (upX * _t14 + upY * _t16));
        double _t21 = _t20 * _t16 + upY;
        double _t22 = _t20 * _t14 + upX;
        double _t23 = _t20 * _t15 + upZ;
        return lookAlong_rh_scalar_sfca7d279_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, _t21 * _t14 - _t22 * _t16, _t22 * _t15 - _t23 * _t14, _t23 * _t16 - _t21 * _t15);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_sfca7d279_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t15, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t14, -(_t40 * _t15));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t14));
        dest[destOffset] = java.lang.Math.fma(_t0, _t14, java.lang.Math.fma(_self00, _t40, _self01 * _t49));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t41, _self01 * _t50));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t42, _self01 * _t51));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_self10, _t40, _self11 * _t49));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t41, _self11 * _t50));
        return lookAlong_rh_scalar_sfca7d279_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_sfca7d279_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t15 - _t42 * _t16;
        double _t50 = _t42 * _t14 - _t40 * _t15;
        double _t51 = _t40 * _t16 - _t41 * _t14;
        dest[destOffset] = _t0 * _t14 + (_self00 * _t40 + _self01 * _t49);
        dest[destOffset + 1] = _t0 * _t16 + (_self00 * _t41 + _self01 * _t50);
        dest[destOffset + 2] = _t0 * _t15 + (_self00 * _t42 + _self01 * _t51);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t14 + (_self10 * _t40 + _self11 * _t49);
        dest[destOffset + 5] = _t1 * _t16 + (_self10 * _t41 + _self11 * _t50);
        return lookAlong_rh_scalar_sfca7d279_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /**
     * Piece 3 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_sfca7d279_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t14, double _t15, double _t16, double _t40, double _t41, double _t42, double _t49, double _t50, double _t51) {
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t42, _self11 * _t51));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t14, java.lang.Math.fma(_self20, _t40, _self21 * _t49));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t41, _self21 * _t50));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t42, _self21 * _t51));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_sfca7d279_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t14, double _t15, double _t16, double _t40, double _t41, double _t42, double _t49, double _t50, double _t51) {
        dest[destOffset + 6] = _t1 * _t15 + (_self10 * _t42 + _self11 * _t51);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t14 + (_self20 * _t40 + _self21 * _t49);
        dest[destOffset + 9] = _t2 * _t16 + (_self20 * _t41 + _self21 * _t50);
        dest[destOffset + 10] = _t2 * _t15 + (_self20 * _t42 + _self21 * _t51);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
        return Double3x4OpsKernelsArray.lookAlong_lh_scalar(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirx * _t6;
            _t12 = _dirz * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t12, java.lang.Math.fma(_upx, _t11, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t11, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        return lookAlong_lh_scalar_scaeb42c9_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, java.lang.Math.fma(_t17, _t12, _upz), java.lang.Math.fma(_t18, _t13, -(_t19 * _t11)));
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirx * _t6;
            _t12 = _dirz * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t12 + (_upx * _t11 + _upy * _t13));
        double _t18 = _t17 * _t11 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        return lookAlong_lh_scalar_scaeb42c9_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, _t17 * _t12 + _upz, _t18 * _t13 - _t19 * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_scaeb42c9_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = java.lang.Math.fma(_t19, _t12, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t11, -(_t18 * _t12));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t38, _t13, -(_t39 * _t12));
        double _t47 = java.lang.Math.fma(_t37, _t12, -(_t38 * _t11));
        double _t48 = java.lang.Math.fma(_t39, _t11, -(_t37 * _t13));
        dest[destOffset] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t37, _self01 * _t46));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t39, _self01 * _t47));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t38, _self01 * _t48));
        dest[destOffset + 3] = _self03;
        return lookAlong_lh_scalar_scaeb42c9_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_scaeb42c9_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = _t19 * _t12 - _t20 * _t13;
        double _t29 = _t20 * _t11 - _t18 * _t12;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t38 * _t13 - _t39 * _t12;
        double _t47 = _t37 * _t12 - _t38 * _t11;
        double _t48 = _t39 * _t11 - _t37 * _t13;
        dest[destOffset] = _self02 * _t11 + (_self00 * _t37 + _self01 * _t46);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t39 + _self01 * _t47);
        dest[destOffset + 2] = _self02 * _t12 + (_self00 * _t38 + _self01 * _t48);
        dest[destOffset + 3] = _self03;
        return lookAlong_lh_scalar_scaeb42c9_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /**
     * Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_scalar_scaeb42c9_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t39, _self11 * _t47));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t38, _self11 * _t48));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t39, _self21 * _t47));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t38, _self21 * _t48));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_scalar_scaeb42c9_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 4] = _self12 * _t11 + (_self10 * _t37 + _self11 * _t46);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t39 + _self11 * _t47);
        dest[destOffset + 6] = _self12 * _t12 + (_self10 * _t38 + _self11 * _t48);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t11 + (_self20 * _t37 + _self21 * _t46);
        dest[destOffset + 9] = _self22 * _t13 + (_self20 * _t39 + _self21 * _t47);
        dest[destOffset + 10] = _self22 * _t12 + (_self20 * _t38 + _self21 * _t48);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
        return Double3x4OpsKernelsArray.lookAlong_rh_scalar(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = _dirx * _t9;
            _t15 = _dirz * _t9;
            _t16 = _diry * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t15, java.lang.Math.fma(_upx, _t14, _upy * _t16));
        return lookAlong_rh_scalar_s77f351b7_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, java.lang.Math.fma(_t20, _t16, _upy), java.lang.Math.fma(_t20, _t14, _upx), java.lang.Math.fma(_t20, _t15, _upz));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = _dirx * _t9;
            _t15 = _dirz * _t9;
            _t16 = _diry * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t15 + (_upx * _t14 + _upy * _t16));
        return lookAlong_rh_scalar_s77f351b7_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, _t20 * _t16 + _upy, _t20 * _t14 + _upx, _t20 * _t15 + _upz);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s77f351b7_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t21, double _t22, double _t23) {
        double _t30 = java.lang.Math.fma(_t21, _t14, -(_t22 * _t16));
        double _t31 = java.lang.Math.fma(_t22, _t15, -(_t23 * _t14));
        double _t32 = java.lang.Math.fma(_t23, _t16, -(_t21 * _t15));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t15, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t14, -(_t40 * _t15));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t14));
        dest[destOffset] = java.lang.Math.fma(_t0, _t14, java.lang.Math.fma(_self00, _t40, _self01 * _t49));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t41, _self01 * _t50));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t42, _self01 * _t51));
        dest[destOffset + 3] = _self03;
        return lookAlong_rh_scalar_s77f351b7_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s77f351b7_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t21, double _t22, double _t23) {
        double _t30 = _t21 * _t14 - _t22 * _t16;
        double _t31 = _t22 * _t15 - _t23 * _t14;
        double _t32 = _t23 * _t16 - _t21 * _t15;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t15 - _t42 * _t16;
        double _t50 = _t42 * _t14 - _t40 * _t15;
        double _t51 = _t40 * _t16 - _t41 * _t14;
        dest[destOffset] = _t0 * _t14 + (_self00 * _t40 + _self01 * _t49);
        dest[destOffset + 1] = _t0 * _t16 + (_self00 * _t41 + _self01 * _t50);
        dest[destOffset + 2] = _t0 * _t15 + (_self00 * _t42 + _self01 * _t51);
        dest[destOffset + 3] = _self03;
        return lookAlong_rh_scalar_s77f351b7_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /**
     * Piece 3 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_s77f351b7_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t14, double _t15, double _t16, double _t40, double _t41, double _t42, double _t49, double _t50, double _t51) {
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_self10, _t40, _self11 * _t49));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t41, _self11 * _t50));
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t42, _self11 * _t51));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t14, java.lang.Math.fma(_self20, _t40, _self21 * _t49));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t41, _self21 * _t50));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t42, _self21 * _t51));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_scalar_s77f351b7_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t1, double _t2, double _t14, double _t15, double _t16, double _t40, double _t41, double _t42, double _t49, double _t50, double _t51) {
        dest[destOffset + 4] = _t1 * _t14 + (_self10 * _t40 + _self11 * _t49);
        dest[destOffset + 5] = _t1 * _t16 + (_self10 * _t41 + _self11 * _t50);
        dest[destOffset + 6] = _t1 * _t15 + (_self10 * _t42 + _self11 * _t51);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t14 + (_self20 * _t40 + _self21 * _t49);
        dest[destOffset + 9] = _t2 * _t16 + (_self20 * _t41 + _self21 * _t50);
        dest[destOffset + 10] = _t2 * _t15 + (_self20 * _t42 + _self21 * _t51);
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
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirX * _t6;
            _t12 = dirZ * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t12, java.lang.Math.fma(upX, _t11, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t11, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t12, upZ);
        return lookAlong_lh_scalar_s14b2fc10_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, java.lang.Math.fma(_t18, _t13, -(_t19 * _t11)), java.lang.Math.fma(_t19, _t12, -(_t20 * _t13)), java.lang.Math.fma(_t20, _t11, -(_t18 * _t12)));
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirX * _t6;
            _t12 = dirZ * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t12 + (upX * _t11 + upY * _t13));
        double _t18 = _t17 * _t11 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t12 + upZ;
        return lookAlong_lh_scalar_s14b2fc10_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18 * _t13 - _t19 * _t11, _t19 * _t12 - _t20 * _t13, _t20 * _t11 - _t18 * _t12);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s14b2fc10_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29) {
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t38, _t13, -(_t39 * _t12));
        double _t47 = java.lang.Math.fma(_t37, _t12, -(_t38 * _t11));
        double _t48 = java.lang.Math.fma(_t39, _t11, -(_t37 * _t13));
        dest[destOffset] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t37, _self01 * _t46));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t39, _self01 * _t47));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t38, _self01 * _t48));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t39, _self11 * _t47));
        return lookAlong_lh_scalar_s14b2fc10_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s14b2fc10_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29) {
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t38 * _t13 - _t39 * _t12;
        double _t47 = _t37 * _t12 - _t38 * _t11;
        double _t48 = _t39 * _t11 - _t37 * _t13;
        dest[destOffset] = _self02 * _t11 + (_self00 * _t37 + _self01 * _t46);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t39 + _self01 * _t47);
        dest[destOffset + 2] = _self02 * _t12 + (_self00 * _t38 + _self01 * _t48);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t11 + (_self10 * _t37 + _self11 * _t46);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t39 + _self11 * _t47);
        return lookAlong_lh_scalar_s14b2fc10_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s14b2fc10_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t38, _self11 * _t48));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t39, _self21 * _t47));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t38, _self21 * _t48));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 3 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_s14b2fc10_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 6] = _self12 * _t12 + (_self10 * _t38 + _self11 * _t48);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t11 + (_self20 * _t37 + _self21 * _t46);
        dest[destOffset + 9] = _self22 * _t13 + (_self20 * _t39 + _self21 * _t47);
        dest[destOffset + 10] = _self22 * _t12 + (_self20 * _t38 + _self21 * _t48);
        dest[destOffset + 11] = _self23;
        return dest;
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
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = dirX * _t9;
            _t15 = dirZ * _t9;
            _t16 = dirY * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t15, java.lang.Math.fma(upX, _t14, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, upY);
        double _t22 = java.lang.Math.fma(_t20, _t14, upX);
        double _t23 = java.lang.Math.fma(_t20, _t15, upZ);
        return lookAlong_rh_scalar_s128fea_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t14, -(_t22 * _t16)), java.lang.Math.fma(_t22, _t15, -(_t23 * _t14)), java.lang.Math.fma(_t23, _t16, -(_t21 * _t15)));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = dirX * _t9;
            _t15 = dirZ * _t9;
            _t16 = dirY * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t15 + (upX * _t14 + upY * _t16));
        double _t21 = _t20 * _t16 + upY;
        double _t22 = _t20 * _t14 + upX;
        double _t23 = _t20 * _t15 + upZ;
        return lookAlong_rh_scalar_s128fea_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, _t21 * _t14 - _t22 * _t16, _t22 * _t15 - _t23 * _t14, _t23 * _t16 - _t21 * _t15);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s128fea_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t15, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t14, -(_t40 * _t15));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t14));
        dest[destOffset] = java.lang.Math.fma(_t0, _t14, java.lang.Math.fma(_self00, _t40, _self01 * _t49));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t41, _self01 * _t50));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t42, _self01 * _t51));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_self10, _t40, _self11 * _t49));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t41, _self11 * _t50));
        return lookAlong_rh_scalar_sfca7d279_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s128fea_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t15 - _t42 * _t16;
        double _t50 = _t42 * _t14 - _t40 * _t15;
        double _t51 = _t40 * _t16 - _t41 * _t14;
        dest[destOffset] = _t0 * _t14 + (_self00 * _t40 + _self01 * _t49);
        dest[destOffset + 1] = _t0 * _t16 + (_self00 * _t41 + _self01 * _t50);
        dest[destOffset + 2] = _t0 * _t15 + (_self00 * _t42 + _self01 * _t51);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t14 + (_self10 * _t40 + _self11 * _t49);
        dest[destOffset + 5] = _t1 * _t16 + (_self10 * _t41 + _self11 * _t50);
        return lookAlong_rh_scalar_sfca7d279_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAlong_lh_scalar(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirx * _t6;
            _t12 = _dirz * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t12, java.lang.Math.fma(_upx, _t11, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t11, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        return lookAlong_lh_scalar_sa8e7271a_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, java.lang.Math.fma(_t17, _t12, _upz), java.lang.Math.fma(_t18, _t13, -(_t19 * _t11)));
    }

    /** {@code lookAlong_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirx * _t6;
            _t12 = _dirz * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t12 + (_upx * _t11 + _upy * _t13));
        double _t18 = _t17 * _t11 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        return lookAlong_lh_scalar_sa8e7271a_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, _t17 * _t12 + _upz, _t18 * _t13 - _t19 * _t11);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_sa8e7271a_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = java.lang.Math.fma(_t19, _t12, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t11, -(_t18 * _t12));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t38, _t13, -(_t39 * _t12));
        double _t47 = java.lang.Math.fma(_t37, _t12, -(_t38 * _t11));
        double _t48 = java.lang.Math.fma(_t39, _t11, -(_t37 * _t13));
        dest[destOffset] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t37, _self01 * _t46));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t39, _self01 * _t47));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t38, _self01 * _t48));
        dest[destOffset + 3] = _self03;
        return lookAlong_lh_scalar_scaeb42c9_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code lookAlong_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_scalar_sa8e7271a_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = _t19 * _t12 - _t20 * _t13;
        double _t29 = _t20 * _t11 - _t18 * _t12;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t27 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t38 * _t13 - _t39 * _t12;
        double _t47 = _t37 * _t12 - _t38 * _t11;
        double _t48 = _t39 * _t11 - _t37 * _t13;
        dest[destOffset] = _self02 * _t11 + (_self00 * _t37 + _self01 * _t46);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t39 + _self01 * _t47);
        dest[destOffset + 2] = _self02 * _t12 + (_self00 * _t38 + _self01 * _t48);
        dest[destOffset + 3] = _self03;
        return lookAlong_lh_scalar_scaeb42c9_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAlong_rh_scalar(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = _dirx * _t9;
            _t15 = _dirz * _t9;
            _t16 = _diry * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t15, java.lang.Math.fma(_upx, _t14, _upy * _t16));
        return lookAlong_rh_scalar_s46abafa4_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, java.lang.Math.fma(_t20, _t16, _upy), java.lang.Math.fma(_t20, _t14, _upx), java.lang.Math.fma(_t20, _t15, _upz));
    }

    /** {@code lookAlong_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = (1.0 / java.lang.Math.sqrt(_t7));
        double _t14, _t15, _t16;
        if (_t7 != 0.0) {
            _t14 = _dirx * _t9;
            _t15 = _dirz * _t9;
            _t16 = _diry * _t9;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t15 + (_upx * _t14 + _upy * _t16));
        return lookAlong_rh_scalar_s46abafa4_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _t14, _t15, _t16, _t20 * _t16 + _upy, _t20 * _t14 + _upx, _t20 * _t15 + _upz);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s46abafa4_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t21, double _t22, double _t23) {
        double _t30 = java.lang.Math.fma(_t21, _t14, -(_t22 * _t16));
        double _t31 = java.lang.Math.fma(_t22, _t15, -(_t23 * _t14));
        double _t32 = java.lang.Math.fma(_t23, _t16, -(_t21 * _t15));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t15, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t14, -(_t40 * _t15));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t14));
        dest[destOffset] = java.lang.Math.fma(_t0, _t14, java.lang.Math.fma(_self00, _t40, _self01 * _t49));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t41, _self01 * _t50));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t42, _self01 * _t51));
        dest[destOffset + 3] = _self03;
        return lookAlong_rh_scalar_s77f351b7_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    /** Piece 2 of {@code lookAlong_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_scalar_s46abafa4_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self03, double _self10, double _self11, double _self13, double _self20, double _self21, double _self23, double _t0, double _t1, double _t2, double _t14, double _t15, double _t16, double _t21, double _t22, double _t23) {
        double _t30 = _t21 * _t14 - _t22 * _t16;
        double _t31 = _t22 * _t15 - _t23 * _t14;
        double _t32 = _t23 * _t16 - _t21 * _t15;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t15 - _t42 * _t16;
        double _t50 = _t42 * _t14 - _t40 * _t15;
        double _t51 = _t40 * _t16 - _t41 * _t14;
        dest[destOffset] = _t0 * _t14 + (_self00 * _t40 + _self01 * _t49);
        dest[destOffset + 1] = _t0 * _t16 + (_self00 * _t41 + _self01 * _t50);
        dest[destOffset + 2] = _t0 * _t15 + (_self00 * _t42 + _self01 * _t51);
        dest[destOffset + 3] = _self03;
        return lookAlong_rh_scalar_s77f351b7_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t14, _t15, _t16, _t40, _t41, _t42, _t49, _t50, _t51);
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_lh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
            return Double3x4OpsSimd.lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        }
        return Double3x4OpsKernelsArray.lookAt_lh_scalar(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
    }

    public static double[] lookAt_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t23 = -java.lang.Math.fma(upZ, _t15, java.lang.Math.fma(upX, _t14, upY * _t16));
        double _t24 = java.lang.Math.fma(_t23, _t14, upX);
        double _t25 = java.lang.Math.fma(_t23, _t16, upY);
        return lookAt_lh_scalar_s12764612_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, java.lang.Math.fma(eyeZ, _t15, java.lang.Math.fma(eyeX, _t14, eyeY * _t16)), _t24, _t25, java.lang.Math.fma(_t23, _t15, upZ), java.lang.Math.fma(_t24, _t16, -(_t25 * _t14)));
    }

    /** {@code lookAt_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t23 = -(upZ * _t15 + (upX * _t14 + upY * _t16));
        double _t24 = _t23 * _t14 + upX;
        double _t25 = _t23 * _t16 + upY;
        return lookAt_lh_scalar_s12764612_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, eyeZ * _t15 + (eyeX * _t14 + eyeY * _t16), _t24, _t25, _t23 * _t15 + upZ, _t24 * _t16 - _t25 * _t14);
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s12764612_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t24, double _t25, double _t26, double _t33) {
        double _t34 = java.lang.Math.fma(_t25, _t15, -(_t26 * _t16));
        double _t35 = java.lang.Math.fma(_t26, _t14, -(_t24 * _t15));
        double _t38 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35));
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t54 = java.lang.Math.fma(_t44, _t16, -(_t45 * _t15));
        double _t55 = java.lang.Math.fma(_t43, _t15, -(_t44 * _t14));
        double _t56 = java.lang.Math.fma(_t45, _t14, -(_t43 * _t16));
        dest[destOffset] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t43, _self01 * _t54));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t45, _self01 * _t55));
        return lookAt_lh_scalar_s12764612_2_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t14, _t15, _t16, _t22, _t43, _t44, _t45, _t54, _t55, _t56, java.lang.Math.fma(eyeZ, _t44, java.lang.Math.fma(eyeX, _t43, eyeY * _t45)), java.lang.Math.fma(eyeZ, _t56, java.lang.Math.fma(eyeX, _t54, eyeY * _t55)));
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s12764612_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t24, double _t25, double _t26, double _t33) {
        double _t34 = _t25 * _t15 - _t26 * _t16;
        double _t35 = _t26 * _t14 - _t24 * _t15;
        double _t38 = _t33 * _t33 + (_t34 * _t34 + _t35 * _t35);
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t54 = _t44 * _t16 - _t45 * _t15;
        double _t55 = _t43 * _t15 - _t44 * _t14;
        double _t56 = _t45 * _t14 - _t43 * _t16;
        dest[destOffset] = _self02 * _t14 + (_self00 * _t43 + _self01 * _t54);
        dest[destOffset + 1] = _self02 * _t16 + (_self00 * _t45 + _self01 * _t55);
        return lookAt_lh_scalar_s12764612_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t14, _t15, _t16, _t22, _t43, _t44, _t45, _t54, _t55, _t56, eyeZ * _t44 + (eyeX * _t43 + eyeY * _t45), eyeZ * _t56 + (eyeX * _t54 + eyeY * _t55));
    }

    /**
     * Piece 3 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_scalar_s12764612_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t43, double _t44, double _t45, double _t54, double _t55, double _t56, double _t58, double _t60) {
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t44, _self01 * _t56));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, -_t58, java.lang.Math.fma(-_self01, _t60, java.lang.Math.fma(-_self02, _t22, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t43, _self11 * _t54));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t45, _self11 * _t55));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t44, _self11 * _t56));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, -_t58, java.lang.Math.fma(-_self11, _t60, java.lang.Math.fma(-_self12, _t22, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t43, _self21 * _t54));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t45, _self21 * _t55));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t44, _self21 * _t56));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, -_t58, java.lang.Math.fma(-_self21, _t60, java.lang.Math.fma(-_self22, _t22, _self23)));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_scalar_s12764612_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t43, double _t44, double _t45, double _t54, double _t55, double _t56, double _t58, double _t60) {
        dest[destOffset + 2] = _self02 * _t15 + (_self00 * _t44 + _self01 * _t56);
        dest[destOffset + 3] = _self03 - _self02 * _t22 - _self01 * _t60 - _self00 * _t58;
        dest[destOffset + 4] = _self12 * _t14 + (_self10 * _t43 + _self11 * _t54);
        dest[destOffset + 5] = _self12 * _t16 + (_self10 * _t45 + _self11 * _t55);
        dest[destOffset + 6] = _self12 * _t15 + (_self10 * _t44 + _self11 * _t56);
        dest[destOffset + 7] = _self13 - _self12 * _t22 - _self11 * _t60 - _self10 * _t58;
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t43 + _self21 * _t54);
        dest[destOffset + 9] = _self22 * _t16 + (_self20 * _t45 + _self21 * _t55);
        dest[destOffset + 10] = _self22 * _t15 + (_self20 * _t44 + _self21 * _t56);
        dest[destOffset + 11] = _self23 - _self22 * _t22 - _self21 * _t60 - _self20 * _t58;
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_rh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
            return Double3x4OpsSimd.lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        }
        return Double3x4OpsKernelsArray.lookAt_rh_scalar(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
    }

    public static double[] lookAt_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t3 = centerZ - eyeZ;
        double _t4 = centerX - eyeX;
        double _t5 = centerY - eyeY;
        double _t12 = java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _t26 = -java.lang.Math.fma(upZ, _t18, java.lang.Math.fma(upX, _t17, upY * _t19));
        return lookAt_rh_scalar_s129e8284_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], _self02, src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], _self12, src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], _self22, src[srcOffset + 11], -_self02, -_self12, -_self22, _t17, _t18, _t19, java.lang.Math.fma(eyeZ, _t18, java.lang.Math.fma(eyeX, _t17, eyeY * _t19)), java.lang.Math.fma(_t26, _t19, upY), java.lang.Math.fma(_t26, _t17, upX), java.lang.Math.fma(_t26, _t18, upZ));
    }

    /** {@code lookAt_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t3 = centerZ - eyeZ;
        double _t4 = centerX - eyeX;
        double _t5 = centerY - eyeY;
        double _t12 = _t3 * _t3 + (_t4 * _t4 + _t5 * _t5);
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _t26 = -(upZ * _t18 + (upX * _t17 + upY * _t19));
        return lookAt_rh_scalar_s129e8284_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], _self02, src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], _self12, src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], _self22, src[srcOffset + 11], -_self02, -_self12, -_self22, _t17, _t18, _t19, eyeZ * _t18 + (eyeX * _t17 + eyeY * _t19), _t26 * _t19 + upY, _t26 * _t17 + upX, _t26 * _t18 + upZ);
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s129e8284_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t27, double _t28, double _t29) {
        double _t36 = java.lang.Math.fma(_t27, _t17, -(_t28 * _t19));
        double _t37 = java.lang.Math.fma(_t28, _t18, -(_t29 * _t17));
        double _t38 = java.lang.Math.fma(_t29, _t19, -(_t27 * _t18));
        double _t41 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = java.lang.Math.fma(_t47, _t18, -(_t48 * _t19));
        double _t58 = java.lang.Math.fma(_t48, _t17, -(_t46 * _t18));
        double _t59 = java.lang.Math.fma(_t46, _t19, -(_t47 * _t17));
        dest[destOffset] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t46, _self01 * _t57));
        return lookAt_rh_scalar_s129e8284_2_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t17, _t18, _t19, _t25, _t46, _t47, _t48, _t57, _t58, _t59, java.lang.Math.fma(eyeZ, _t48, java.lang.Math.fma(eyeX, _t46, eyeY * _t47)), java.lang.Math.fma(eyeZ, _t59, java.lang.Math.fma(eyeX, _t57, eyeY * _t58)));
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s129e8284_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t27, double _t28, double _t29) {
        double _t36 = _t27 * _t17 - _t28 * _t19;
        double _t37 = _t28 * _t18 - _t29 * _t17;
        double _t38 = _t29 * _t19 - _t27 * _t18;
        double _t41 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = _t47 * _t18 - _t48 * _t19;
        double _t58 = _t48 * _t17 - _t46 * _t18;
        double _t59 = _t46 * _t19 - _t47 * _t17;
        dest[destOffset] = _t0 * _t17 + (_self00 * _t46 + _self01 * _t57);
        return lookAt_rh_scalar_s129e8284_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t17, _t18, _t19, _t25, _t46, _t47, _t48, _t57, _t58, _t59, eyeZ * _t48 + (eyeX * _t46 + eyeY * _t47), eyeZ * _t59 + (eyeX * _t57 + eyeY * _t58));
    }

    /**
     * Piece 3 of {@code lookAt_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_scalar_s129e8284_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t46, double _t47, double _t48, double _t57, double _t58, double _t59, double _t61, double _t63) {
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t19, java.lang.Math.fma(_self00, _t47, _self01 * _t58));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t18, java.lang.Math.fma(_self00, _t48, _self01 * _t59));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, -_t61, java.lang.Math.fma(-_self01, _t63, java.lang.Math.fma(_self02, _t25, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t46, _self11 * _t57));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t19, java.lang.Math.fma(_self10, _t47, _self11 * _t58));
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t18, java.lang.Math.fma(_self10, _t48, _self11 * _t59));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, -_t61, java.lang.Math.fma(-_self11, _t63, java.lang.Math.fma(_self12, _t25, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t46, _self21 * _t57));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t19, java.lang.Math.fma(_self20, _t47, _self21 * _t58));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t18, java.lang.Math.fma(_self20, _t48, _self21 * _t59));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, -_t61, java.lang.Math.fma(-_self21, _t63, java.lang.Math.fma(_self22, _t25, _self23)));
        return dest;
    }

    /**
     * Piece 3 of {@code lookAt_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_scalar_s129e8284_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t46, double _t47, double _t48, double _t57, double _t58, double _t59, double _t61, double _t63) {
        dest[destOffset + 1] = _t0 * _t19 + (_self00 * _t47 + _self01 * _t58);
        dest[destOffset + 2] = _t0 * _t18 + (_self00 * _t48 + _self01 * _t59);
        dest[destOffset + 3] = _self02 * _t25 + _self03 - _self01 * _t63 - _self00 * _t61;
        dest[destOffset + 4] = _t1 * _t17 + (_self10 * _t46 + _self11 * _t57);
        dest[destOffset + 5] = _t1 * _t19 + (_self10 * _t47 + _self11 * _t58);
        dest[destOffset + 6] = _t1 * _t18 + (_self10 * _t48 + _self11 * _t59);
        dest[destOffset + 7] = _self12 * _t25 + _self13 - _self11 * _t63 - _self10 * _t61;
        dest[destOffset + 8] = _t2 * _t17 + (_self20 * _t46 + _self21 * _t57);
        dest[destOffset + 9] = _t2 * _t19 + (_self20 * _t47 + _self21 * _t58);
        dest[destOffset + 10] = _t2 * _t18 + (_self20 * _t48 + _self21 * _t59);
        dest[destOffset + 11] = _self22 * _t25 + _self23 - _self21 * _t63 - _self20 * _t61;
        return dest;
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_lh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
            return Double3x4OpsSimd.lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    public static double[] lookAt_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    /** {@code lookAt_lh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t23 = -java.lang.Math.fma(_upz, _t15, java.lang.Math.fma(_upx, _t14, _upy * _t16));
        return lookAt_lh_scalar_s27351174_3_fma(dest, destOffset, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, java.lang.Math.fma(_eyez, _t15, java.lang.Math.fma(_eyex, _t14, _eyey * _t16)), _upx, _upy, _upz, _t23, java.lang.Math.fma(_t23, _t14, _upx));
    }

    /** {@code lookAt_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t23 = -(_upz * _t15 + (_upx * _t14 + _upy * _t16));
        return lookAt_lh_scalar_s27351174_3_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, _eyez * _t15 + (_eyex * _t14 + _eyey * _t16), _upx, _upy, _upz, _t23, _t23 * _t14 + _upx);
    }

    /**
     * Part 1 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double lookAt_lh_scalar_s27351174_1_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _t14, double _t16, double _t15, double _t22, double _t43, double _t45, double _t44, double _t54, double _t55, double _t56, double _t58) {
        double _t60 = java.lang.Math.fma(_eyez, _t56, java.lang.Math.fma(_eyex, _t54, _eyey * _t55));
        dest[destOffset] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t43, _self01 * _t54));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t45, _self01 * _t55));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t44, _self01 * _t56));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, -_t58, java.lang.Math.fma(-_self01, _t60, java.lang.Math.fma(-_self02, _t22, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t43, _self11 * _t54));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t45, _self11 * _t55));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t44, _self11 * _t56));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, -_t58, java.lang.Math.fma(-_self11, _t60, java.lang.Math.fma(-_self12, _t22, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t43, _self21 * _t54));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t45, _self21 * _t55));
        return _t60;
    }

    /**
     * Part 1 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double lookAt_lh_scalar_s27351174_1_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _t14, double _t16, double _t15, double _t22, double _t43, double _t45, double _t44, double _t54, double _t55, double _t56, double _t58) {
        double _t60 = _eyez * _t56 + (_eyex * _t54 + _eyey * _t55);
        dest[destOffset] = _self02 * _t14 + (_self00 * _t43 + _self01 * _t54);
        dest[destOffset + 1] = _self02 * _t16 + (_self00 * _t45 + _self01 * _t55);
        dest[destOffset + 2] = _self02 * _t15 + (_self00 * _t44 + _self01 * _t56);
        dest[destOffset + 3] = _self03 - _self02 * _t22 - _self01 * _t60 - _self00 * _t58;
        dest[destOffset + 4] = _self12 * _t14 + (_self10 * _t43 + _self11 * _t54);
        dest[destOffset + 5] = _self12 * _t16 + (_self10 * _t45 + _self11 * _t55);
        dest[destOffset + 6] = _self12 * _t15 + (_self10 * _t44 + _self11 * _t56);
        dest[destOffset + 7] = _self13 - _self12 * _t22 - _self11 * _t60 - _self10 * _t58;
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t43 + _self21 * _t54);
        dest[destOffset + 9] = _self22 * _t16 + (_self20 * _t45 + _self21 * _t55);
        return _t60;
    }

    /**
     * Part 2 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_scalar_s27351174_2_fma(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _t15, double _t22, double _t44, double _t56, double _t58, double _t60) {
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t44, _self21 * _t56));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, -_t58, java.lang.Math.fma(-_self21, _t60, java.lang.Math.fma(-_self22, _t22, _self23)));
        return dest;
    }

    /**
     * Part 2 of {@code lookAt_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_lh_scalar_s27351174_2_mulAdd(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _t15, double _t22, double _t44, double _t56, double _t58, double _t60) {
        dest[destOffset + 10] = _self22 * _t15 + (_self20 * _t44 + _self21 * _t56);
        dest[destOffset + 11] = _self23 - _self22 * _t22 - _self21 * _t60 - _self20 * _t58;
        return dest;
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s27351174_3_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _upx, double _upy, double _upz, double _t23, double _t24) {
        double _t25 = java.lang.Math.fma(_t23, _t16, _upy);
        double _t26 = java.lang.Math.fma(_t23, _t15, _upz);
        double _t33 = java.lang.Math.fma(_t24, _t16, -(_t25 * _t14));
        double _t34 = java.lang.Math.fma(_t25, _t15, -(_t26 * _t16));
        double _t35 = java.lang.Math.fma(_t26, _t14, -(_t24 * _t15));
        double _t38 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35));
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t56 = java.lang.Math.fma(_t45, _t14, -(_t43 * _t16));
        double _t58 = java.lang.Math.fma(_eyez, _t44, java.lang.Math.fma(_eyex, _t43, _eyey * _t45));
        return lookAt_lh_scalar_s27351174_2_fma(dest, destOffset, _self20, _self21, _self22, _self23, _t15, _t22, _t44, _t56, _t58, lookAt_lh_scalar_s27351174_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _t14, _t16, _t15, _t22, _t43, _t45, _t44, java.lang.Math.fma(_t44, _t16, -(_t45 * _t15)), java.lang.Math.fma(_t43, _t15, -(_t44 * _t14)), _t56, _t58));
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s27351174_3_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _upx, double _upy, double _upz, double _t23, double _t24) {
        double _t25 = _t23 * _t16 + _upy;
        double _t26 = _t23 * _t15 + _upz;
        double _t33 = _t24 * _t16 - _t25 * _t14;
        double _t34 = _t25 * _t15 - _t26 * _t16;
        double _t35 = _t26 * _t14 - _t24 * _t15;
        double _t38 = _t33 * _t33 + (_t34 * _t34 + _t35 * _t35);
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t56 = _t45 * _t14 - _t43 * _t16;
        double _t58 = _eyez * _t44 + (_eyex * _t43 + _eyey * _t45);
        return lookAt_lh_scalar_s27351174_2_mulAdd(dest, destOffset, _self20, _self21, _self22, _self23, _t15, _t22, _t44, _t56, _t58, lookAt_lh_scalar_s27351174_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _t14, _t16, _t15, _t22, _t43, _t45, _t44, _t44 * _t16 - _t45 * _t15, _t43 * _t15 - _t44 * _t14, _t56, _t58));
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_rh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
            return Double3x4OpsSimd.lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    public static double[] lookAt_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    /** {@code lookAt_rh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t3 = center[centerOffset + 2] - _eyez;
        double _t4 = center[centerOffset] - _eyex;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t12 = java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t26 = -java.lang.Math.fma(_upz, _t18, java.lang.Math.fma(_upx, _t17, _upy * _t19));
        return lookAt_rh_scalar_sf289589e_2_fma(dest, destOffset, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t17, _t18, _t19, _upx, _upy, _upz, java.lang.Math.fma(_t26, _t19, _upy), java.lang.Math.fma(_t26, _t17, _upx), java.lang.Math.fma(_t26, _t18, _upz));
    }

    /** {@code lookAt_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t3 = center[centerOffset + 2] - _eyez;
        double _t4 = center[centerOffset] - _eyex;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t12 = _t3 * _t3 + (_t4 * _t4 + _t5 * _t5);
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t26 = -(_upz * _t18 + (_upx * _t17 + _upy * _t19));
        return lookAt_rh_scalar_sf289589e_2_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t17, _t18, _t19, _upx, _upy, _upz, _t26 * _t19 + _upy, _t26 * _t17 + _upx, _t26 * _t18 + _upz);
    }

    /**
     * Part 1 of {@code lookAt_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_scalar_sf289589e_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t19, double _t18, double _t25, double _t46, double _t47, double _t48, double _t57, double _t58, double _t59, double _t61, double _t63) {
        dest[destOffset] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t46, _self01 * _t57));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t19, java.lang.Math.fma(_self00, _t47, _self01 * _t58));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t18, java.lang.Math.fma(_self00, _t48, _self01 * _t59));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, -_t61, java.lang.Math.fma(-_self01, _t63, java.lang.Math.fma(_self02, _t25, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t46, _self11 * _t57));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t19, java.lang.Math.fma(_self10, _t47, _self11 * _t58));
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t18, java.lang.Math.fma(_self10, _t48, _self11 * _t59));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, -_t61, java.lang.Math.fma(-_self11, _t63, java.lang.Math.fma(_self12, _t25, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t46, _self21 * _t57));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t19, java.lang.Math.fma(_self20, _t47, _self21 * _t58));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t18, java.lang.Math.fma(_self20, _t48, _self21 * _t59));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, -_t61, java.lang.Math.fma(-_self21, _t63, java.lang.Math.fma(_self22, _t25, _self23)));
        return dest;
    }

    /**
     * Part 1 of {@code lookAt_rh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAt}; reached only through it.
     */
    private static double[] lookAt_rh_scalar_sf289589e_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t19, double _t18, double _t25, double _t46, double _t47, double _t48, double _t57, double _t58, double _t59, double _t61, double _t63) {
        dest[destOffset] = _t0 * _t17 + (_self00 * _t46 + _self01 * _t57);
        dest[destOffset + 1] = _t0 * _t19 + (_self00 * _t47 + _self01 * _t58);
        dest[destOffset + 2] = _t0 * _t18 + (_self00 * _t48 + _self01 * _t59);
        dest[destOffset + 3] = _self02 * _t25 + _self03 - _self01 * _t63 - _self00 * _t61;
        dest[destOffset + 4] = _t1 * _t17 + (_self10 * _t46 + _self11 * _t57);
        dest[destOffset + 5] = _t1 * _t19 + (_self10 * _t47 + _self11 * _t58);
        dest[destOffset + 6] = _t1 * _t18 + (_self10 * _t48 + _self11 * _t59);
        dest[destOffset + 7] = _self12 * _t25 + _self13 - _self11 * _t63 - _self10 * _t61;
        dest[destOffset + 8] = _t2 * _t17 + (_self20 * _t46 + _self21 * _t57);
        dest[destOffset + 9] = _t2 * _t19 + (_self20 * _t47 + _self21 * _t58);
        dest[destOffset + 10] = _t2 * _t18 + (_self20 * _t48 + _self21 * _t59);
        dest[destOffset + 11] = _self22 * _t25 + _self23 - _self21 * _t63 - _self20 * _t61;
        return dest;
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_sf289589e_2_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _upx, double _upy, double _upz, double _t27, double _t28, double _t29) {
        double _t36 = java.lang.Math.fma(_t27, _t17, -(_t28 * _t19));
        double _t37 = java.lang.Math.fma(_t28, _t18, -(_t29 * _t17));
        double _t38 = java.lang.Math.fma(_t29, _t19, -(_t27 * _t18));
        double _t41 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = java.lang.Math.fma(_t47, _t18, -(_t48 * _t19));
        double _t58 = java.lang.Math.fma(_t48, _t17, -(_t46 * _t18));
        double _t59 = java.lang.Math.fma(_t46, _t19, -(_t47 * _t17));
        return lookAt_rh_scalar_sf289589e_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-_self02), (-_self12), (-_self22), _t17, _t19, _t18, java.lang.Math.fma(_eyez, _t18, java.lang.Math.fma(_eyex, _t17, _eyey * _t19)), _t46, _t47, _t48, _t57, _t58, _t59, java.lang.Math.fma(_eyez, _t48, java.lang.Math.fma(_eyex, _t46, _eyey * _t47)), java.lang.Math.fma(_eyez, _t59, java.lang.Math.fma(_eyex, _t57, _eyey * _t58)));
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_sf289589e_2_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _upx, double _upy, double _upz, double _t27, double _t28, double _t29) {
        double _t36 = _t27 * _t17 - _t28 * _t19;
        double _t37 = _t28 * _t18 - _t29 * _t17;
        double _t38 = _t29 * _t19 - _t27 * _t18;
        double _t41 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = _t47 * _t18 - _t48 * _t19;
        double _t58 = _t48 * _t17 - _t46 * _t18;
        double _t59 = _t46 * _t19 - _t47 * _t17;
        return lookAt_rh_scalar_sf289589e_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-_self02), (-_self12), (-_self22), _t17, _t19, _t18, _eyez * _t18 + (_eyex * _t17 + _eyey * _t19), _t46, _t47, _t48, _t57, _t58, _t59, _eyez * _t48 + (_eyex * _t46 + _eyey * _t47), _eyez * _t59 + (_eyex * _t57 + _eyey * _t58));
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_lh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
            return Double3x4OpsSimd.lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAt_lh_scalar(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAt_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t23 = -java.lang.Math.fma(upZ, _t15, java.lang.Math.fma(upX, _t14, upY * _t16));
        double _t24 = java.lang.Math.fma(_t23, _t14, upX);
        double _t25 = java.lang.Math.fma(_t23, _t16, upY);
        return lookAt_lh_scalar_sf326a9b9_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, java.lang.Math.fma(eyeZ, _t15, java.lang.Math.fma(eyeX, _t14, eyeY * _t16)), _t24, _t25, java.lang.Math.fma(_t23, _t15, upZ), java.lang.Math.fma(_t24, _t16, -(_t25 * _t14)));
    }

    /** {@code lookAt_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t23 = -(upZ * _t15 + (upX * _t14 + upY * _t16));
        double _t24 = _t23 * _t14 + upX;
        double _t25 = _t23 * _t16 + upY;
        return lookAt_lh_scalar_sf326a9b9_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, eyeZ * _t15 + (eyeX * _t14 + eyeY * _t16), _t24, _t25, _t23 * _t15 + upZ, _t24 * _t16 - _t25 * _t14);
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_sf326a9b9_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t24, double _t25, double _t26, double _t33) {
        double _t34 = java.lang.Math.fma(_t25, _t15, -(_t26 * _t16));
        double _t35 = java.lang.Math.fma(_t26, _t14, -(_t24 * _t15));
        double _t38 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35));
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t54 = java.lang.Math.fma(_t44, _t16, -(_t45 * _t15));
        double _t55 = java.lang.Math.fma(_t43, _t15, -(_t44 * _t14));
        double _t56 = java.lang.Math.fma(_t45, _t14, -(_t43 * _t16));
        dest[destOffset] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t43, _self01 * _t54));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t45, _self01 * _t55));
        return lookAt_lh_scalar_s12764612_2_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t14, _t15, _t16, _t22, _t43, _t44, _t45, _t54, _t55, _t56, java.lang.Math.fma(eyeZ, _t44, java.lang.Math.fma(eyeX, _t43, eyeY * _t45)), java.lang.Math.fma(eyeZ, _t56, java.lang.Math.fma(eyeX, _t54, eyeY * _t55)));
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_sf326a9b9_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _t24, double _t25, double _t26, double _t33) {
        double _t34 = _t25 * _t15 - _t26 * _t16;
        double _t35 = _t26 * _t14 - _t24 * _t15;
        double _t38 = _t33 * _t33 + (_t34 * _t34 + _t35 * _t35);
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t54 = _t44 * _t16 - _t45 * _t15;
        double _t55 = _t43 * _t15 - _t44 * _t14;
        double _t56 = _t45 * _t14 - _t43 * _t16;
        dest[destOffset] = _self02 * _t14 + (_self00 * _t43 + _self01 * _t54);
        dest[destOffset + 1] = _self02 * _t16 + (_self00 * _t45 + _self01 * _t55);
        return lookAt_lh_scalar_s12764612_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t14, _t15, _t16, _t22, _t43, _t44, _t45, _t54, _t55, _t56, eyeZ * _t44 + (eyeX * _t43 + eyeY * _t45), eyeZ * _t56 + (eyeX * _t54 + eyeY * _t55));
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_rh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
            return Double3x4OpsSimd.lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        }
        return Double3x4OpsKernelsArray.lookAt_rh_scalar(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAt_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t3 = centerZ - eyeZ;
        double _t4 = centerX - eyeX;
        double _t5 = centerY - eyeY;
        double _t12 = java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _t26 = -java.lang.Math.fma(upZ, _t18, java.lang.Math.fma(upX, _t17, upY * _t19));
        return lookAt_rh_scalar_s28473707_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], _self02, src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], _self12, src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], _self22, src[srcOffset + 11], -_self02, -_self12, -_self22, _t17, _t18, _t19, java.lang.Math.fma(eyeZ, _t18, java.lang.Math.fma(eyeX, _t17, eyeY * _t19)), java.lang.Math.fma(_t26, _t19, upY), java.lang.Math.fma(_t26, _t17, upX), java.lang.Math.fma(_t26, _t18, upZ));
    }

    /** {@code lookAt_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _self02 = src[srcOffset + 2];
        double _self12 = src[srcOffset + 6];
        double _self22 = src[srcOffset + 10];
        double _t3 = centerZ - eyeZ;
        double _t4 = centerX - eyeX;
        double _t5 = centerY - eyeY;
        double _t12 = _t3 * _t3 + (_t4 * _t4 + _t5 * _t5);
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _t26 = -(upZ * _t18 + (upX * _t17 + upY * _t19));
        return lookAt_rh_scalar_s28473707_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], _self02, src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], _self12, src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], _self22, src[srcOffset + 11], -_self02, -_self12, -_self22, _t17, _t18, _t19, eyeZ * _t18 + (eyeX * _t17 + eyeY * _t19), _t26 * _t19 + upY, _t26 * _t17 + upX, _t26 * _t18 + upZ);
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s28473707_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t27, double _t28, double _t29) {
        double _t36 = java.lang.Math.fma(_t27, _t17, -(_t28 * _t19));
        double _t37 = java.lang.Math.fma(_t28, _t18, -(_t29 * _t17));
        double _t38 = java.lang.Math.fma(_t29, _t19, -(_t27 * _t18));
        double _t41 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = java.lang.Math.fma(_t47, _t18, -(_t48 * _t19));
        double _t58 = java.lang.Math.fma(_t48, _t17, -(_t46 * _t18));
        double _t59 = java.lang.Math.fma(_t46, _t19, -(_t47 * _t17));
        dest[destOffset] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t46, _self01 * _t57));
        return lookAt_rh_scalar_s129e8284_2_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t17, _t18, _t19, _t25, _t46, _t47, _t48, _t57, _t58, _t59, java.lang.Math.fma(eyeZ, _t48, java.lang.Math.fma(eyeX, _t46, eyeY * _t47)), java.lang.Math.fma(eyeZ, _t59, java.lang.Math.fma(eyeX, _t57, eyeY * _t58)));
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s28473707_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t1, double _t2, double _t17, double _t18, double _t19, double _t25, double _t27, double _t28, double _t29) {
        double _t36 = _t27 * _t17 - _t28 * _t19;
        double _t37 = _t28 * _t18 - _t29 * _t17;
        double _t38 = _t29 * _t19 - _t27 * _t18;
        double _t41 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = _t47 * _t18 - _t48 * _t19;
        double _t58 = _t48 * _t17 - _t46 * _t18;
        double _t59 = _t46 * _t19 - _t47 * _t17;
        dest[destOffset] = _t0 * _t17 + (_self00 * _t46 + _self01 * _t57);
        return lookAt_rh_scalar_s129e8284_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t17, _t18, _t19, _t25, _t46, _t47, _t48, _t57, _t58, _t59, eyeZ * _t48 + (eyeX * _t46 + eyeY * _t47), eyeZ * _t59 + (eyeX * _t57 + eyeY * _t58));
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_lh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    public static double[] lookAt_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    /** {@code lookAt_lh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t23 = -java.lang.Math.fma(_upz, _t15, java.lang.Math.fma(_upx, _t14, _upy * _t16));
        return lookAt_lh_scalar_s28ac95d7_3_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, java.lang.Math.fma(_eyez, _t15, java.lang.Math.fma(_eyex, _t14, _eyey * _t16)), _upx, _upy, _upz, _t23, java.lang.Math.fma(_t23, _t14, _upx));
    }

    /** {@code lookAt_lh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_lh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t1 * _t10;
            _t15 = _t0 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t23 = -(_upz * _t15 + (_upx * _t14 + _upy * _t16));
        return lookAt_lh_scalar_s28ac95d7_3_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t14, _t15, _t16, _eyez * _t15 + (_eyex * _t14 + _eyey * _t16), _upx, _upy, _upz, _t23, _t23 * _t14 + _upx);
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s28ac95d7_3_fma(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _upx, double _upy, double _upz, double _t23, double _t24) {
        double _t25 = java.lang.Math.fma(_t23, _t16, _upy);
        double _t26 = java.lang.Math.fma(_t23, _t15, _upz);
        double _t33 = java.lang.Math.fma(_t24, _t16, -(_t25 * _t14));
        double _t34 = java.lang.Math.fma(_t25, _t15, -(_t26 * _t16));
        double _t35 = java.lang.Math.fma(_t26, _t14, -(_t24 * _t15));
        double _t38 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35));
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t56 = java.lang.Math.fma(_t45, _t14, -(_t43 * _t16));
        double _t58 = java.lang.Math.fma(_eyez, _t44, java.lang.Math.fma(_eyex, _t43, _eyey * _t45));
        return lookAt_lh_scalar_s27351174_2_fma(dest, destOffset, _self20, _self21, _self22, _self23, _t15, _t22, _t44, _t56, _t58, lookAt_lh_scalar_s27351174_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _t14, _t16, _t15, _t22, _t43, _t45, _t44, java.lang.Math.fma(_t44, _t16, -(_t45 * _t15)), java.lang.Math.fma(_t43, _t15, -(_t44 * _t14)), _t56, _t58));
    }

    /** Piece 2 of {@code lookAt_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_lh_scalar_s28ac95d7_3_mulAdd(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t22, double _upx, double _upy, double _upz, double _t23, double _t24) {
        double _t25 = _t23 * _t16 + _upy;
        double _t26 = _t23 * _t15 + _upz;
        double _t33 = _t24 * _t16 - _t25 * _t14;
        double _t34 = _t25 * _t15 - _t26 * _t16;
        double _t35 = _t26 * _t14 - _t24 * _t15;
        double _t38 = _t33 * _t33 + (_t34 * _t34 + _t35 * _t35);
        double _t39 = (1.0 / java.lang.Math.sqrt(_t38));
        double _t43, _t44, _t45;
        if (_t38 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t43 = _t34 * _t39;
            _t44 = _t33 * _t39;
            _t45 = _t35 * _t39;
        } else {
            _t43 = 0.0;
            _t44 = 0.0;
            _t45 = 0.0;
        }
        double _t56 = _t45 * _t14 - _t43 * _t16;
        double _t58 = _eyez * _t44 + (_eyex * _t43 + _eyey * _t45);
        return lookAt_lh_scalar_s27351174_2_mulAdd(dest, destOffset, _self20, _self21, _self22, _self23, _t15, _t22, _t44, _t56, _t58, lookAt_lh_scalar_s27351174_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _t14, _t16, _t15, _t22, _t43, _t45, _t44, _t44 * _t16 - _t45 * _t15, _t43 * _t15 - _t44 * _t14, _t56, _t58));
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.lookAt_rh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
            return Double3x4OpsSimd.lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    public static double[] lookAt_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_scalar_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    /** {@code lookAt_rh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t3 = center[centerOffset + 2] - _eyez;
        double _t4 = center[centerOffset] - _eyex;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t12 = java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t26 = -java.lang.Math.fma(_upz, _t18, java.lang.Math.fma(_upx, _t17, _upy * _t19));
        return lookAt_rh_scalar_s6aa81ba5_2_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t17, _t18, _t19, _upx, _upy, _upz, java.lang.Math.fma(_t26, _t19, _upy), java.lang.Math.fma(_t26, _t17, _upx), java.lang.Math.fma(_t26, _t18, _upz));
    }

    /** {@code lookAt_rh_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAt_rh_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _t3 = center[centerOffset + 2] - _eyez;
        double _t4 = center[centerOffset] - _eyex;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t12 = _t3 * _t3 + (_t4 * _t4 + _t5 * _t5);
        double _t13 = (1.0 / java.lang.Math.sqrt(_t12));
        double _t17, _t18, _t19;
        if (_t12 != 0.0) {
            _t17 = _t4 * _t13;
            _t18 = _t3 * _t13;
            _t19 = _t5 * _t13;
        } else {
            _t17 = 0.0;
            _t18 = 0.0;
            _t19 = 0.0;
        }
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t26 = -(_upz * _t18 + (_upx * _t17 + _upy * _t19));
        return lookAt_rh_scalar_s6aa81ba5_2_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t17, _t18, _t19, _upx, _upy, _upz, _t26 * _t19 + _upy, _t26 * _t17 + _upx, _t26 * _t18 + _upz);
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s6aa81ba5_2_fma(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _upx, double _upy, double _upz, double _t27, double _t28, double _t29) {
        double _t36 = java.lang.Math.fma(_t27, _t17, -(_t28 * _t19));
        double _t37 = java.lang.Math.fma(_t28, _t18, -(_t29 * _t17));
        double _t38 = java.lang.Math.fma(_t29, _t19, -(_t27 * _t18));
        double _t41 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = java.lang.Math.fma(_t47, _t18, -(_t48 * _t19));
        double _t58 = java.lang.Math.fma(_t48, _t17, -(_t46 * _t18));
        double _t59 = java.lang.Math.fma(_t46, _t19, -(_t47 * _t17));
        return lookAt_rh_scalar_sf289589e_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-_self02), (-_self12), (-_self22), _t17, _t19, _t18, java.lang.Math.fma(_eyez, _t18, java.lang.Math.fma(_eyex, _t17, _eyey * _t19)), _t46, _t47, _t48, _t57, _t58, _t59, java.lang.Math.fma(_eyez, _t48, java.lang.Math.fma(_eyex, _t46, _eyey * _t47)), java.lang.Math.fma(_eyez, _t59, java.lang.Math.fma(_eyex, _t57, _eyey * _t58)));
    }

    /** Piece 2 of {@code lookAt_rh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_scalar_s6aa81ba5_2_mulAdd(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t17, double _t18, double _t19, double _upx, double _upy, double _upz, double _t27, double _t28, double _t29) {
        double _t36 = _t27 * _t17 - _t28 * _t19;
        double _t37 = _t28 * _t18 - _t29 * _t17;
        double _t38 = _t29 * _t19 - _t27 * _t18;
        double _t41 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        double _t42 = (1.0 / java.lang.Math.sqrt(_t41));
        double _t46, _t47, _t48;
        if (_t41 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t46 = _t38 * _t42;
            _t47 = _t37 * _t42;
            _t48 = _t36 * _t42;
        } else {
            _t46 = 0.0;
            _t47 = 0.0;
            _t48 = 0.0;
        }
        double _t57 = _t47 * _t18 - _t48 * _t19;
        double _t58 = _t48 * _t17 - _t46 * _t18;
        double _t59 = _t46 * _t19 - _t47 * _t17;
        return lookAt_rh_scalar_sf289589e_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-_self02), (-_self12), (-_self22), _t17, _t19, _t18, _eyez * _t18 + (_eyex * _t17 + _eyey * _t19), _t46, _t47, _t48, _t57, _t58, _t59, _eyez * _t48 + (_eyex * _t46 + _eyey * _t47), _eyez * _t59 + (_eyex * _t57 + _eyey * _t58));
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t14, java.lang.Math.fma(upX, _t15, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t15, upX);
        double _t22 = java.lang.Math.fma(_t20, _t16, upY);
        double _t23 = java.lang.Math.fma(_t20, _t14, upZ);
        double _t30 = java.lang.Math.fma(_t21, _t16, -(_t22 * _t15));
        double _t31 = java.lang.Math.fma(_t22, _t14, -(_t23 * _t16));
        double _t32 = java.lang.Math.fma(_t23, _t15, -(_t21 * _t14));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        return makeLookAt_lh_sb695d1e4_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t14 + (upX * _t15 + upY * _t16));
        double _t21 = _t20 * _t15 + upX;
        double _t22 = _t20 * _t16 + upY;
        double _t23 = _t20 * _t14 + upZ;
        double _t30 = _t21 * _t16 - _t22 * _t15;
        double _t31 = _t22 * _t14 - _t23 * _t16;
        double _t32 = _t23 * _t15 - _t21 * _t14;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        return makeLookAt_lh_sb695d1e4_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_sb695d1e4_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t42, _t16, -(_t41 * _t14));
        double _t50 = java.lang.Math.fma(_t40, _t14, -(_t42 * _t15));
        double _t51 = java.lang.Math.fma(_t41, _t15, -(_t40 * _t16));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t42, java.lang.Math.fma(eyeX, _t40, eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t51, java.lang.Math.fma(eyeX, _t49, eyeY * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -java.lang.Math.fma(eyeZ, _t14, java.lang.Math.fma(eyeX, _t15, eyeY * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_sb695d1e4_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t42 * _t16 - _t41 * _t14;
        double _t50 = _t40 * _t14 - _t42 * _t15;
        double _t51 = _t41 * _t15 - _t40 * _t16;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(eyeZ * _t42 + (eyeX * _t40 + eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(eyeZ * _t51 + (eyeX * _t49 + eyeY * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -(eyeZ * _t14 + (eyeX * _t15 + eyeY * _t16));
        return dest;
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t14, java.lang.Math.fma(upX, _t15, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, upY);
        double _t22 = java.lang.Math.fma(_t20, _t15, upX);
        double _t23 = java.lang.Math.fma(_t20, _t14, upZ);
        double _t30 = java.lang.Math.fma(_t21, _t15, -(_t22 * _t16));
        double _t31 = java.lang.Math.fma(_t22, _t14, -(_t23 * _t15));
        double _t32 = java.lang.Math.fma(_t23, _t16, -(_t21 * _t14));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        return makeLookAt_rh_s1f6e482a_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t14 + (upX * _t15 + upY * _t16));
        double _t21 = _t20 * _t16 + upY;
        double _t22 = _t20 * _t15 + upX;
        double _t23 = _t20 * _t14 + upZ;
        double _t30 = _t21 * _t15 - _t22 * _t16;
        double _t31 = _t22 * _t14 - _t23 * _t15;
        double _t32 = _t23 * _t16 - _t21 * _t14;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        return makeLookAt_rh_s1f6e482a_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s1f6e482a_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t14, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t15, -(_t40 * _t14));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t15));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t42, java.lang.Math.fma(eyeX, _t40, eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t51, java.lang.Math.fma(eyeX, _t49, eyeY * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = java.lang.Math.fma(eyeZ, _t14, java.lang.Math.fma(eyeX, _t15, eyeY * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s1f6e482a_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t14 - _t42 * _t16;
        double _t50 = _t42 * _t15 - _t40 * _t14;
        double _t51 = _t40 * _t16 - _t41 * _t15;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(eyeZ * _t42 + (eyeX * _t40 + eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(eyeZ * _t51 + (eyeX * _t49 + eyeY * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = eyeZ * _t14 + (eyeX * _t15 + eyeY * _t16);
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
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t14, java.lang.Math.fma(_upx, _t15, _upy * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t15, _upx);
        double _t22 = java.lang.Math.fma(_t20, _t16, _upy);
        double _t23 = java.lang.Math.fma(_t20, _t14, _upz);
        return makeLookAt_lh_scc2c3ffe_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t16, -(_t22 * _t15)), java.lang.Math.fma(_t22, _t14, -(_t23 * _t16)), java.lang.Math.fma(_t23, _t15, -(_t21 * _t14)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t14 + (_upx * _t15 + _upy * _t16));
        double _t21 = _t20 * _t15 + _upx;
        double _t22 = _t20 * _t16 + _upy;
        double _t23 = _t20 * _t14 + _upz;
        return makeLookAt_lh_scc2c3ffe_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, _t21 * _t16 - _t22 * _t15, _t22 * _t14 - _t23 * _t16, _t23 * _t15 - _t21 * _t14);
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_scc2c3ffe_1_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t42, _t16, -(_t41 * _t14));
        double _t50 = java.lang.Math.fma(_t40, _t14, -(_t42 * _t15));
        double _t51 = java.lang.Math.fma(_t41, _t15, -(_t40 * _t16));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t42, java.lang.Math.fma(_eyex, _t40, _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t51, java.lang.Math.fma(_eyex, _t49, _eyey * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -java.lang.Math.fma(_eyez, _t14, java.lang.Math.fma(_eyex, _t15, _eyey * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_scc2c3ffe_1_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t42 * _t16 - _t41 * _t14;
        double _t50 = _t40 * _t14 - _t42 * _t15;
        double _t51 = _t41 * _t15 - _t40 * _t16;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(_eyez * _t42 + (_eyex * _t40 + _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(_eyez * _t51 + (_eyex * _t49 + _eyey * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -(_eyez * _t14 + (_eyex * _t15 + _eyey * _t16));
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
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t14, java.lang.Math.fma(_upx, _t15, _upy * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, _upy);
        double _t22 = java.lang.Math.fma(_t20, _t15, _upx);
        double _t23 = java.lang.Math.fma(_t20, _t14, _upz);
        return makeLookAt_rh_s7db9b09c_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t15, -(_t22 * _t16)), java.lang.Math.fma(_t22, _t14, -(_t23 * _t15)), java.lang.Math.fma(_t23, _t16, -(_t21 * _t14)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t14 + (_upx * _t15 + _upy * _t16));
        double _t21 = _t20 * _t16 + _upy;
        double _t22 = _t20 * _t15 + _upx;
        double _t23 = _t20 * _t14 + _upz;
        return makeLookAt_rh_s7db9b09c_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, _t21 * _t15 - _t22 * _t16, _t22 * _t14 - _t23 * _t15, _t23 * _t16 - _t21 * _t14);
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s7db9b09c_1_fma(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t14, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t15, -(_t40 * _t14));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t15));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t42, java.lang.Math.fma(_eyex, _t40, _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t51, java.lang.Math.fma(_eyex, _t49, _eyey * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = java.lang.Math.fma(_eyez, _t14, java.lang.Math.fma(_eyex, _t15, _eyey * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s7db9b09c_1_mulAdd(double[] dest, int destOffset, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t14 - _t42 * _t16;
        double _t50 = _t42 * _t15 - _t40 * _t14;
        double _t51 = _t40 * _t16 - _t41 * _t15;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(_eyez * _t42 + (_eyex * _t40 + _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(_eyez * _t51 + (_eyex * _t49 + _eyey * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = _eyez * _t14 + (_eyex * _t15 + _eyey * _t16);
        return dest;
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t14, java.lang.Math.fma(upX, _t15, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t15, upX);
        double _t22 = java.lang.Math.fma(_t20, _t16, upY);
        double _t23 = java.lang.Math.fma(_t20, _t14, upZ);
        double _t30 = java.lang.Math.fma(_t21, _t16, -(_t22 * _t15));
        double _t31 = java.lang.Math.fma(_t22, _t14, -(_t23 * _t16));
        double _t32 = java.lang.Math.fma(_t23, _t15, -(_t21 * _t14));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        return makeLookAt_lh_s62625ee7_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t14 + (upX * _t15 + upY * _t16));
        double _t21 = _t20 * _t15 + upX;
        double _t22 = _t20 * _t16 + upY;
        double _t23 = _t20 * _t14 + upZ;
        double _t30 = _t21 * _t16 - _t22 * _t15;
        double _t31 = _t22 * _t14 - _t23 * _t16;
        double _t32 = _t23 * _t15 - _t21 * _t14;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        return makeLookAt_lh_s62625ee7_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_s62625ee7_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t42, _t16, -(_t41 * _t14));
        double _t50 = java.lang.Math.fma(_t40, _t14, -(_t42 * _t15));
        double _t51 = java.lang.Math.fma(_t41, _t15, -(_t40 * _t16));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t42, java.lang.Math.fma(eyeX, _t40, eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t51, java.lang.Math.fma(eyeX, _t49, eyeY * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -java.lang.Math.fma(eyeZ, _t14, java.lang.Math.fma(eyeX, _t15, eyeY * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_s62625ee7_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t42 * _t16 - _t41 * _t14;
        double _t50 = _t40 * _t14 - _t42 * _t15;
        double _t51 = _t41 * _t15 - _t40 * _t16;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(eyeZ * _t42 + (eyeX * _t40 + eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(eyeZ * _t51 + (eyeX * _t49 + eyeY * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -(eyeZ * _t14 + (eyeX * _t15 + eyeY * _t16));
        return dest;
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(upZ, _t14, java.lang.Math.fma(upX, _t15, upY * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, upY);
        double _t22 = java.lang.Math.fma(_t20, _t15, upX);
        double _t23 = java.lang.Math.fma(_t20, _t14, upZ);
        double _t30 = java.lang.Math.fma(_t21, _t15, -(_t22 * _t16));
        double _t31 = java.lang.Math.fma(_t22, _t14, -(_t23 * _t15));
        double _t32 = java.lang.Math.fma(_t23, _t16, -(_t21 * _t14));
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        return makeLookAt_rh_sfb5497e1_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = centerZ - eyeZ;
        double _t1 = centerX - eyeX;
        double _t2 = centerY - eyeY;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(upZ * _t14 + (upX * _t15 + upY * _t16));
        double _t21 = _t20 * _t16 + upY;
        double _t22 = _t20 * _t15 + upX;
        double _t23 = _t20 * _t14 + upZ;
        double _t30 = _t21 * _t15 - _t22 * _t16;
        double _t31 = _t22 * _t14 - _t23 * _t15;
        double _t32 = _t23 * _t16 - _t21 * _t14;
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        return makeLookAt_rh_sfb5497e1_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, upX, upY, upZ, epsilon, _t14, _t15, _t16, _t30, _t31, _t32, _t35, (1.0 / java.lang.Math.sqrt(_t35)));
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_sfb5497e1_1_fma(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t14, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t15, -(_t40 * _t14));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t15));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(eyeZ, _t42, java.lang.Math.fma(eyeX, _t40, eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(eyeZ, _t51, java.lang.Math.fma(eyeX, _t49, eyeY * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = java.lang.Math.fma(eyeZ, _t14, java.lang.Math.fma(eyeX, _t15, eyeY * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_sfb5497e1_1_mulAdd(double[] dest, int destOffset, double eyeX, double eyeY, double eyeZ, double upX, double upY, double upZ, double epsilon, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32, double _t35, double _t36) {
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t14 - _t42 * _t16;
        double _t50 = _t42 * _t15 - _t40 * _t14;
        double _t51 = _t40 * _t16 - _t41 * _t15;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(eyeZ * _t42 + (eyeX * _t40 + eyeY * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(eyeZ * _t51 + (eyeX * _t49 + eyeY * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = eyeZ * _t14 + (eyeX * _t15 + eyeY * _t16);
        return dest;
    }

    public static double[] makeLookAt_lh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t14, java.lang.Math.fma(_upx, _t15, _upy * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t15, _upx);
        double _t22 = java.lang.Math.fma(_t20, _t16, _upy);
        double _t23 = java.lang.Math.fma(_t20, _t14, _upz);
        return makeLookAt_lh_sc68fdd85_1_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t16, -(_t22 * _t15)), java.lang.Math.fma(_t22, _t14, -(_t23 * _t16)), java.lang.Math.fma(_t23, _t15, -(_t21 * _t14)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_lh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t14 + (_upx * _t15 + _upy * _t16));
        double _t21 = _t20 * _t15 + _upx;
        double _t22 = _t20 * _t16 + _upy;
        double _t23 = _t20 * _t14 + _upz;
        return makeLookAt_lh_sc68fdd85_1_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, _t21 * _t16 - _t22 * _t15, _t22 * _t14 - _t23 * _t16, _t23 * _t15 - _t21 * _t14);
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_sc68fdd85_1_fma(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t42, _t16, -(_t41 * _t14));
        double _t50 = java.lang.Math.fma(_t40, _t14, -(_t42 * _t15));
        double _t51 = java.lang.Math.fma(_t41, _t15, -(_t40 * _t16));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t42, java.lang.Math.fma(_eyex, _t40, _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t51, java.lang.Math.fma(_eyex, _t49, _eyey * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -java.lang.Math.fma(_eyez, _t14, java.lang.Math.fma(_eyex, _t15, _eyey * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_lh_sc68fdd85_1_mulAdd(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t40 = _t31 * _t36;
            _t41 = _t32 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t42 * _t16 - _t41 * _t14;
        double _t50 = _t40 * _t14 - _t42 * _t15;
        double _t51 = _t41 * _t15 - _t40 * _t16;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(_eyez * _t42 + (_eyex * _t40 + _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(_eyez * _t51 + (_eyex * _t49 + _eyey * _t50));
        dest[destOffset + 8] = _t15;
        dest[destOffset + 9] = _t16;
        dest[destOffset + 10] = _t14;
        dest[destOffset + 11] = -(_eyez * _t14 + (_eyex * _t15 + _eyey * _t16));
        return dest;
    }

    public static double[] makeLookAt_rh(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -java.lang.Math.fma(_upz, _t14, java.lang.Math.fma(_upx, _t15, _upy * _t16));
        double _t21 = java.lang.Math.fma(_t20, _t16, _upy);
        double _t22 = java.lang.Math.fma(_t20, _t15, _upx);
        double _t23 = java.lang.Math.fma(_t20, _t14, _upz);
        return makeLookAt_rh_s95111caf_1_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, java.lang.Math.fma(_t21, _t15, -(_t22 * _t16)), java.lang.Math.fma(_t22, _t14, -(_t23 * _t15)), java.lang.Math.fma(_t23, _t16, -(_t21 * _t14)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeLookAt_rh_mulAdd(double[] dest, int destOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t0 = center[centerOffset + 2] - _eyez;
        double _t1 = center[centerOffset] - _eyex;
        double _t2 = center[centerOffset + 1] - _eyey;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t10 = (1.0 / java.lang.Math.sqrt(_t9));
        double _t14, _t15, _t16;
        if (_t9 != 0.0) {
            _t14 = _t0 * _t10;
            _t15 = _t1 * _t10;
            _t16 = _t2 * _t10;
        } else {
            _t14 = 0.0;
            _t15 = 0.0;
            _t16 = 0.0;
        }
        double _t20 = -(_upz * _t14 + (_upx * _t15 + _upy * _t16));
        double _t21 = _t20 * _t16 + _upy;
        double _t22 = _t20 * _t15 + _upx;
        double _t23 = _t20 * _t14 + _upz;
        return makeLookAt_rh_s95111caf_1_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t14, _t15, _t16, _t21 * _t15 - _t22 * _t16, _t22 * _t14 - _t23 * _t15, _t23 * _t16 - _t21 * _t14);
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s95111caf_1_fma(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t31, _t31, _t32 * _t32));
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = java.lang.Math.fma(_t41, _t14, -(_t42 * _t16));
        double _t50 = java.lang.Math.fma(_t42, _t15, -(_t40 * _t14));
        double _t51 = java.lang.Math.fma(_t40, _t16, -(_t41 * _t15));
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -java.lang.Math.fma(_eyez, _t42, java.lang.Math.fma(_eyex, _t40, _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -java.lang.Math.fma(_eyez, _t51, java.lang.Math.fma(_eyex, _t49, _eyey * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = java.lang.Math.fma(_eyez, _t14, java.lang.Math.fma(_eyex, _t15, _eyey * _t16));
        return dest;
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeLookAt_rh_s95111caf_1_mulAdd(double[] dest, int destOffset, double epsilon, double _eyex, double _eyey, double _eyez, double _upx, double _upy, double _upz, double _t14, double _t15, double _t16, double _t30, double _t31, double _t32) {
        double _t35 = _t30 * _t30 + (_t31 * _t31 + _t32 * _t32);
        double _t36 = (1.0 / java.lang.Math.sqrt(_t35));
        double _t40, _t41, _t42;
        if (_t35 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t40 = _t32 * _t36;
            _t41 = _t31 * _t36;
            _t42 = _t30 * _t36;
        } else {
            _t40 = 0.0;
            _t41 = 0.0;
            _t42 = 0.0;
        }
        double _t49 = _t41 * _t14 - _t42 * _t16;
        double _t50 = _t42 * _t15 - _t40 * _t14;
        double _t51 = _t40 * _t16 - _t41 * _t15;
        dest[destOffset] = _t40;
        dest[destOffset + 1] = _t41;
        dest[destOffset + 2] = _t42;
        dest[destOffset + 3] = -(_eyez * _t42 + (_eyex * _t40 + _eyey * _t41));
        dest[destOffset + 4] = _t49;
        dest[destOffset + 5] = _t50;
        dest[destOffset + 6] = _t51;
        dest[destOffset + 7] = -(_eyez * _t51 + (_eyex * _t49 + _eyey * _t50));
        dest[destOffset + 8] = -_t15;
        dest[destOffset + 9] = -_t16;
        dest[destOffset + 10] = -_t14;
        dest[destOffset + 11] = _eyez * _t14 + (_eyex * _t15 + _eyey * _t16);
        return dest;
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
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t12));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t12 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t11 + upZ;
        double _t27 = _t18 * _t13 - _t19 * _t12;
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_fma(double[] dest, int destOffset, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39) {
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t39, _t13, -(_t38 * _t11));
        dest[destOffset + 5] = java.lang.Math.fma(_t37, _t11, -(_t39 * _t12));
        dest[destOffset + 6] = java.lang.Math.fma(_t38, _t12, -(_t37 * _t13));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(double[] dest, int destOffset, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39) {
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t39 * _t13 - _t38 * _t11;
        dest[destOffset + 5] = _t37 * _t11 - _t39 * _t12;
        dest[destOffset + 6] = _t38 * _t12 - _t37 * _t13;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t13, upY);
        double _t19 = java.lang.Math.fma(_t17, _t12, upX);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t12, -(_t19 * _t13));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t12));
        double _t29 = java.lang.Math.fma(_t20, _t13, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t13 + upY;
        double _t19 = _t17 * _t12 + upX;
        double _t20 = _t17 * _t11 + upZ;
        double _t27 = _t18 * _t12 - _t19 * _t13;
        double _t28 = _t19 * _t11 - _t20 * _t12;
        double _t29 = _t20 * _t13 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_fma(double[] dest, int destOffset, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39) {
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t38, _t11, _t39 * -_t13);
        dest[destOffset + 5] = java.lang.Math.fma(_t39, _t12, _t37 * -_t11);
        dest[destOffset + 6] = java.lang.Math.fma(_t37, _t13, _t38 * -_t12);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_mulAdd(double[] dest, int destOffset, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39) {
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t38 * _t11 - _t39 * _t13;
        dest[destOffset + 5] = _t39 * _t12 - _t37 * _t11;
        dest[destOffset + 6] = _t37 * _t13 - _t38 * _t12;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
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
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        double _t20 = java.lang.Math.fma(_t17, _t11, _upz);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t12));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t12 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        double _t20 = _t17 * _t11 + _upz;
        double _t27 = _t18 * _t13 - _t19 * _t12;
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t39, _t13, -(_t38 * _t11));
        dest[destOffset + 5] = java.lang.Math.fma(_t37, _t11, -(_t39 * _t12));
        dest[destOffset + 6] = java.lang.Math.fma(_t38, _t12, -(_t37 * _t13));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t39 * _t13 - _t38 * _t11;
        dest[destOffset + 5] = _t37 * _t11 - _t39 * _t12;
        dest[destOffset + 6] = _t38 * _t12 - _t37 * _t13;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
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
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t13, _upy);
        double _t19 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t20 = java.lang.Math.fma(_t17, _t11, _upz);
        double _t27 = java.lang.Math.fma(_t18, _t12, -(_t19 * _t13));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t12));
        double _t29 = java.lang.Math.fma(_t20, _t13, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t13 + _upy;
        double _t19 = _t17 * _t12 + _upx;
        double _t20 = _t17 * _t11 + _upz;
        double _t27 = _t18 * _t12 - _t19 * _t13;
        double _t28 = _t19 * _t11 - _t20 * _t12;
        double _t29 = _t20 * _t13 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t38, _t11, _t39 * -_t13);
        dest[destOffset + 5] = java.lang.Math.fma(_t39, _t12, _t37 * -_t11);
        dest[destOffset + 6] = java.lang.Math.fma(_t37, _t13, _t38 * -_t12);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t38 * _t11 - _t39 * _t13;
        dest[destOffset + 5] = _t39 * _t12 - _t37 * _t11;
        dest[destOffset + 6] = _t37 * _t13 - _t38 * _t12;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t12));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t12 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t11 + upZ;
        double _t27 = _t18 * _t13 - _t19 * _t12;
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t13, upY);
        double _t19 = java.lang.Math.fma(_t17, _t12, upX);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t12, -(_t19 * _t13));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t12));
        double _t29 = java.lang.Math.fma(_t20, _t13, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t13 + upY;
        double _t19 = _t17 * _t12 + upX;
        double _t20 = _t17 * _t11 + upZ;
        double _t27 = _t18 * _t12 - _t19 * _t13;
        double _t28 = _t19 * _t11 - _t20 * _t12;
        double _t29 = _t20 * _t13 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, _t11, _t12, _t13, _t37, _t38, _t39);
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        double _t20 = java.lang.Math.fma(_t17, _t11, _upz);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t12));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        return makeRotationLookAlong_lh_s24ef9376_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t12 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        double _t20 = _t17 * _t11 + _upz;
        double _t27 = _t18 * _t13 - _t19 * _t12;
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        return makeRotationLookAlong_lh_s24ef9376_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s24ef9376_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t39, _t13, -(_t38 * _t11));
        dest[destOffset + 5] = java.lang.Math.fma(_t37, _t11, -(_t39 * _t12));
        dest[destOffset + 6] = java.lang.Math.fma(_t38, _t12, -(_t37 * _t13));
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_lh_s24ef9376_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t37 = _t28 * _t33;
            _t38 = _t29 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t39 * _t13 - _t38 * _t11;
        dest[destOffset + 5] = _t37 * _t11 - _t39 * _t12;
        dest[destOffset + 6] = _t38 * _t12 - _t37 * _t13;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = _t12;
        dest[destOffset + 9] = _t13;
        dest[destOffset + 10] = _t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t13, _upy);
        double _t19 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t20 = java.lang.Math.fma(_t17, _t11, _upz);
        double _t27 = java.lang.Math.fma(_t18, _t12, -(_t19 * _t13));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t12));
        double _t29 = java.lang.Math.fma(_t20, _t13, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        return makeRotationLookAlong_rh_scad1a1b0_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t13 + _upy;
        double _t19 = _t17 * _t12 + _upx;
        double _t20 = _t17 * _t11 + _upz;
        double _t27 = _t18 * _t12 - _t19 * _t13;
        double _t28 = _t19 * _t11 - _t20 * _t12;
        double _t29 = _t20 * _t13 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        return makeRotationLookAlong_rh_scad1a1b0_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, _t11, _t12, _t13, _t27, _t28, _t29, _t32, (1.0 / java.lang.Math.sqrt(_t32)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_scad1a1b0_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = java.lang.Math.fma(_t38, _t11, _t39 * -_t13);
        dest[destOffset + 5] = java.lang.Math.fma(_t39, _t12, _t37 * -_t11);
        dest[destOffset + 6] = java.lang.Math.fma(_t37, _t13, _t38 * -_t12);
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
        dest[destOffset + 11] = 0.0;
        return dest;
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] makeRotationLookAlong_rh_scad1a1b0_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32, double _t33) {
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t37 = _t29 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t27 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        dest[destOffset] = _t37;
        dest[destOffset + 1] = _t38;
        dest[destOffset + 2] = _t39;
        dest[destOffset + 3] = 0.0;
        dest[destOffset + 4] = _t38 * _t11 - _t39 * _t13;
        dest[destOffset + 5] = _t39 * _t12 - _t37 * _t11;
        dest[destOffset + 6] = _t37 * _t13 - _t38 * _t12;
        dest[destOffset + 7] = 0.0;
        dest[destOffset + 8] = -_t12;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t11;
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
        dest[destOffset + 3] = _self03 - (_self00 * _sp3 + _self01 * _sp4 + _self02 * _sp5);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = _self13 - (_self10 * _sp3 + _self11 * _sp4 + _self12 * _sp5);
        return ortho_no_lh_scalar_sb4a9a003_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /**
     * Piece 2 of {@code ortho_no_lh_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code ortho}; reached only through it.
     */
    private static double[] ortho_no_lh_scalar_sb4a9a003_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp0, double _sp1, double _sp2, double _sp3, double _sp4, double _sp5) {
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _sp2 * _self22;
        dest[destOffset + 11] = _self23 - (_self20 * _sp3 + _self21 * _sp4 + _self22 * _sp5);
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
        dest[destOffset + 3] = _self03 - (_self00 * _sp3 + _self01 * _sp4 + _self02 * _sp5);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = _self13 - (_self10 * _sp3 + _self11 * _sp4 + _self12 * _sp5);
        return ortho_no_lh_scalar_sb4a9a003_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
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
        dest[destOffset + 3] = _self03 - (_self00 * _sp2 + _self01 * _sp3 + _sp4 * _self02);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12 * _t2_inv;
        dest[destOffset + 7] = _self13 - (_self10 * _sp2 + _self11 * _sp3 + _sp4 * _self12);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho_zo_lh_scalar_s53af1d47_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_lh_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_lh_scalar_s53af1d47_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * _t2_inv;
        dest[destOffset + 11] = _self23 - (_self20 * _sp2 + _self21 * _sp3 + _sp4 * _self22);
        return dest;
    }

    public static double[] ortho_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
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
        dest[destOffset + 2] = -(_self02 * _t2_inv);
        dest[destOffset + 3] = _self03 - (_self00 * _sp2 + _self01 * _sp3 + _sp4 * _self02);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -(_self12 * _t2_inv);
        dest[destOffset + 7] = _self13 - (_self10 * _sp2 + _self11 * _sp3 + _sp4 * _self12);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho_zo_rh_sf1d578a8_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_rh}, split to fit the inline budget; reached only through it. */
    private static double[] ortho_zo_rh_sf1d578a8_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _t2_inv, double _sp4, double _sp2, double _sp3) {
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -(_self22 * _t2_inv);
        dest[destOffset + 11] = _self23 - (_self20 * _sp2 + _self21 * _sp3 + _sp4 * _self22);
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
            default -> { return Double3x4OpsKernelsArray.ortho_zo_rh(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static double[] ortho2D_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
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
        dest[destOffset + 3] = _self03 - (_self00 * _sp2 + _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = _self13 - (_self10 * _sp2 + _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = _self23 - (_self20 * _sp2 + _self21 * _sp3);
        return dest;
    }

    public static double[] ortho2D_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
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
        dest[destOffset + 3] = _self03 - (_self00 * _sp2 + _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -_self12;
        dest[destOffset + 7] = _self13 - (_self10 * _sp2 + _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -_self22;
        dest[destOffset + 11] = _self23 - (_self20 * _sp2 + _self21 * _sp3);
        return dest;
    }

    public static double[] ortho2D_no(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Double3x4OpsKernelsArray.ortho2D_no_lh(dest, destOffset, src, srcOffset, left, right, bottom, top); }
            default -> { return Double3x4OpsKernelsArray.ortho2D_no_rh(dest, destOffset, src, srcOffset, left, right, bottom, top); }
        }
    }

    public static double[] ortho2D_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.DOUBLE_COLUMNS) {
            if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
            return Double3x4OpsSimd.ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        }
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_lh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_lh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_lh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_zo_lh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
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
        dest[destOffset + 3] = java.lang.Math.fma(0.5, _self02, _self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = 0.5 * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(0.5, _self12, _self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho2D_zo_lh_scalar_fma_sd836e837_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_lh_scalar_fma}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_fma_sd836e837_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = 0.5 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5, _self22, _self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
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
        dest[destOffset + 7] = 0.5 * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho2D_zo_lh_scalar_mulAdd_s7877a980_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_lh_scalar_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_lh_scalar_mulAdd_s7877a980_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _sp2, double _sp3) {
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
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_rh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_rh_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_rh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_zo_rh_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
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
        dest[destOffset + 3] = java.lang.Math.fma(0.5, _self02, _self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -0.5 * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(0.5, _self12, _self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho2D_zo_rh_scalar_fma_s74f9611_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_rh_scalar_fma}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_fma_s74f9611_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _sp2, double _sp3) {
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -0.5 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5, _self22, _self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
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
        dest[destOffset + 7] = 0.5 * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        return ortho2D_zo_rh_scalar_mulAdd_s5e3b478a_1(dest, destOffset, _self20, _self21, _self22, _self23, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_rh_scalar_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] ortho2D_zo_rh_scalar_mulAdd_s5e3b478a_1(double[] dest, int destOffset, double _self20, double _self21, double _self22, double _self23, double _sp1, double _sp2, double _sp3) {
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
                if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_lh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                return ortho2D_zo_lh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
            }
            default -> {
                if (SimdSupport.DOUBLE_COLUMNS) {
                    if (SimdSupport.USE_FMA) return Double3x4OpsSimd.ortho2D_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                    return Double3x4OpsSimd.ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
                }
                if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_rh_scalar_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
                return ortho2D_zo_rh_scalar_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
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
        return preRotateAround_scalar_sd55bc0f7_2_fma(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t4, _t5, java.lang.Math.fma(rotZ, _t5, _t10), java.lang.Math.fma(rotZ, _t4, -_t7), preRotateAround_scalar_sd55bc0f7_1_fma(dest, destOffset, rotX, rotY, pivotX, pivotY, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-rotY), (-pivotZ), (-rotX), _t4, _t5, (rotZ * _t6), java.lang.Math.fma(-rotZ, _t6, 1.0), java.lang.Math.fma(rotZ, _t4, _t7), java.lang.Math.fma(rotY, _t4, _t8), java.lang.Math.fma(rotY, _t4, -_t8), java.lang.Math.fma(rotZ, _t5, -_t10)));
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
        return preRotateAround_scalar_sd55bc0f7_2_mulAdd(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t4, _t5, rotZ * _t5 + _t10, rotZ * _t4 - _t7, preRotateAround_scalar_sd55bc0f7_1_mulAdd(dest, destOffset, rotX, rotY, pivotX, pivotY, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, (-rotY), (-pivotZ), (-rotX), _t4, _t5, (rotZ * _t6), 1.0 - rotZ * _t6, rotZ * _t4 + _t7, rotY * _t4 + _t8, rotY * _t4 - _t8, rotZ * _t5 - _t10));
    }

    /** Part 1 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double preRotateAround_scalar_sd55bc0f7_1_fma(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t14, double _t16, double _t17, double _t19, double _t20) {
        double _t22 = java.lang.Math.fma(_t0, _t5, _t14);
        double _t23 = java.lang.Math.fma(_t3, _t4, _t14);
        dest[destOffset] = java.lang.Math.fma(_self20, _t16, java.lang.Math.fma(_self00, _t22, _self10 * _t19));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t16, java.lang.Math.fma(_self01, _t22, _self11 * _t19));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self02, _t22, _self12 * _t19));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t16, java.lang.Math.fma(_self03, _t22, _self13 * _t19)) + java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t5, _t9), -pivotY * _t19));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t20, java.lang.Math.fma(_self03, _t17, _self13 * _t23)) + java.lang.Math.fma(_t2, _t20, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t4, _t9), -pivotX * _t17));
        return java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0));
    }

    /** Part 1 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double preRotateAround_scalar_sd55bc0f7_1_mulAdd(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t14, double _t16, double _t17, double _t19, double _t20) {
        double _t22 = _t0 * _t5 + _t14;
        double _t23 = _t3 * _t4 + _t14;
        dest[destOffset] = _self20 * _t16 + (_self00 * _t22 + _self10 * _t19);
        dest[destOffset + 1] = _self21 * _t16 + (_self01 * _t22 + _self11 * _t19);
        dest[destOffset + 2] = _self22 * _t16 + (_self02 * _t22 + _self12 * _t19);
        dest[destOffset + 3] = _self23 * _t16 + (_self03 * _t22 + _self13 * _t19) + (_t2 * _t16 + (pivotX * (rotY * _t5 + _t9) - pivotY * _t19));
        dest[destOffset + 4] = _self20 * _t20 + (_self00 * _t17 + _self10 * _t23);
        dest[destOffset + 5] = _self21 * _t20 + (_self01 * _t17 + _self11 * _t23);
        dest[destOffset + 6] = _self22 * _t20 + (_self02 * _t17 + _self12 * _t23);
        dest[destOffset + 7] = _self23 * _t20 + (_self03 * _t17 + _self13 * _t23) + (_t2 * _t20 + (pivotY * (rotX * _t4 + _t9) - pivotX * _t17));
        return _t3 * _t4 + (_t0 * _t5 + 1.0);
    }

    /** Part 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sd55bc0f7_2_fma(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t4, double _t5, double _t18, double _t21, double _t24) {
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t24, java.lang.Math.fma(_self03, _t21, _self13 * _t18)) + java.lang.Math.fma(-pivotY, _t18, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t4, rotY * _t5), -pivotX * _t21));
        return dest;
    }

    /** Part 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sd55bc0f7_2_mulAdd(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t4, double _t5, double _t18, double _t21, double _t24) {
        dest[destOffset + 8] = _self20 * _t24 + (_self00 * _t21 + _self10 * _t18);
        dest[destOffset + 9] = _self21 * _t24 + (_self01 * _t21 + _self11 * _t18);
        dest[destOffset + 10] = _self22 * _t24 + (_self02 * _t21 + _self12 * _t18);
        dest[destOffset + 11] = _self23 * _t24 + (_self03 * _t21 + _self13 * _t18) + (pivotZ * (rotX * _t4 + rotY * _t5) - pivotX * _t21 - pivotY * _t18);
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
        double _t14 = java.lang.Math.fma(-_rotz, _t6, 1.0);
        return preRotateAround_scalar_sae33137_1_fma(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_pivotz, -_rotx, _t4, _t5, _rotz * _t6, _t14, java.lang.Math.fma(_rotz, _t4, _t7), java.lang.Math.fma(_roty, _t4, _t8), java.lang.Math.fma(_rotz, _t5, _t10), java.lang.Math.fma(_roty, _t4, -_t8), java.lang.Math.fma(_rotz, _t5, -_t10), java.lang.Math.fma(_rotz, _t4, -_t7), java.lang.Math.fma(_t0, _t5, _t14));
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
        double _t14 = 1.0 - _rotz * _t6;
        return preRotateAround_scalar_sae33137_1_mulAdd(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_pivotz, -_rotx, _t4, _t5, _rotz * _t6, _t14, _rotz * _t4 + _t7, _roty * _t4 + _t8, _rotz * _t5 + _t10, _roty * _t4 - _t8, _rotz * _t5 - _t10, _rotz * _t4 - _t7, _t0 * _t5 + _t14);
    }

    /** Piece 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_1_fma(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t14, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        double _t23 = java.lang.Math.fma(_t3, _t4, _t14);
        dest[destOffset] = java.lang.Math.fma(_self20, _t16, java.lang.Math.fma(_self00, _t22, _self10 * _t19));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t16, java.lang.Math.fma(_self01, _t22, _self11 * _t19));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self02, _t22, _self12 * _t19));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t16, java.lang.Math.fma(_self03, _t22, _self13 * _t19)) + java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t5, _t9), -_pivoty * _t19));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23));
        return preRotateAround_scalar_sae33137_2_fma(dest, destOffset, _rotx, _roty, _pivotx, _pivoty, _pivotz, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t2, _t4, _t5, _t9, _t17, _t18, _t20, _t21, _t23, java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0)));
    }

    /** Piece 2 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_1_mulAdd(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t4, double _t5, double _t9, double _t14, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        double _t23 = _t3 * _t4 + _t14;
        dest[destOffset] = _self20 * _t16 + (_self00 * _t22 + _self10 * _t19);
        dest[destOffset + 1] = _self21 * _t16 + (_self01 * _t22 + _self11 * _t19);
        dest[destOffset + 2] = _self22 * _t16 + (_self02 * _t22 + _self12 * _t19);
        dest[destOffset + 3] = _self23 * _t16 + (_self03 * _t22 + _self13 * _t19) + (_t2 * _t16 + (_pivotx * (_roty * _t5 + _t9) - _pivoty * _t19));
        dest[destOffset + 4] = _self20 * _t20 + (_self00 * _t17 + _self10 * _t23);
        dest[destOffset + 5] = _self21 * _t20 + (_self01 * _t17 + _self11 * _t23);
        dest[destOffset + 6] = _self22 * _t20 + (_self02 * _t17 + _self12 * _t23);
        return preRotateAround_scalar_sae33137_2_mulAdd(dest, destOffset, _rotx, _roty, _pivotx, _pivoty, _pivotz, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t2, _t4, _t5, _t9, _t17, _t18, _t20, _t21, _t23, _t3 * _t4 + (_t0 * _t5 + 1.0));
    }

    /** Piece 3 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_2_fma(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t2, double _t4, double _t5, double _t9, double _t17, double _t18, double _t20, double _t21, double _t23, double _t24) {
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t20, java.lang.Math.fma(_self03, _t17, _self13 * _t23)) + java.lang.Math.fma(_t2, _t20, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t4, _t9), -_pivotx * _t17));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t24, java.lang.Math.fma(_self03, _t21, _self13 * _t18)) + java.lang.Math.fma(-_pivoty, _t18, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t4, _roty * _t5), -_pivotx * _t21));
        return dest;
    }

    /** Piece 3 of {@code preRotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] preRotateAround_scalar_sae33137_2_mulAdd(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t2, double _t4, double _t5, double _t9, double _t17, double _t18, double _t20, double _t21, double _t23, double _t24) {
        dest[destOffset + 7] = _self23 * _t20 + (_self03 * _t17 + _self13 * _t23) + (_t2 * _t20 + (_pivoty * (_rotx * _t4 + _t9) - _pivotx * _t17));
        dest[destOffset + 8] = _self20 * _t24 + (_self00 * _t21 + _self10 * _t18);
        dest[destOffset + 9] = _self21 * _t24 + (_self01 * _t21 + _self11 * _t18);
        dest[destOffset + 10] = _self22 * _t24 + (_self02 * _t21 + _self12 * _t18);
        dest[destOffset + 11] = _self23 * _t24 + (_self03 * _t21 + _self13 * _t18) + (_pivotz * (_rotx * _t4 + _roty * _t5) - _pivotx * _t21 - _pivoty * _t18);
        return dest;
    }

    public static double[] preRotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.sinWithCos(angle);
        double _t1 = Math.cosWithSin(angle);
        double _t2 = 1.0 - _t1;
        double _t3 = axisX * axisZ;
        double _t5 = axisX * axisY;
        double _t7 = axisY * axisZ;
        return preRotateAxis_scalar_sbea7a0a6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_t2, axisX * axisX, _t1), java.lang.Math.fma(_t2, axisY * axisY, _t1), java.lang.Math.fma(_t2, axisZ * axisZ, _t1), java.lang.Math.fma(axisY, _t0, _t2 * _t3), java.lang.Math.fma(axisZ, _t0, _t2 * _t5), java.lang.Math.fma(axisX, _t0, _t2 * _t7), java.lang.Math.fma(_t2, _t5, -(axisZ * _t0)), java.lang.Math.fma(_t2, _t7, -(axisX * _t0)), java.lang.Math.fma(_t2, _t3, -(axisY * _t0)));
    }

    /** {@code preRotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.sinWithCos(angle);
        double _t1 = Math.cosWithSin(angle);
        double _t2 = 1.0 - _t1;
        double _t3 = axisX * axisZ;
        double _t5 = axisX * axisY;
        double _t7 = axisY * axisZ;
        return preRotateAxis_scalar_sbea7a0a6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t2 * (axisX * axisX) + _t1, _t2 * (axisY * axisY) + _t1, _t2 * (axisZ * axisZ) + _t1, axisY * _t0 + _t2 * _t3, axisZ * _t0 + _t2 * _t5, axisX * _t0 + _t2 * _t7, _t2 * _t5 - axisZ * _t0, _t2 * _t7 - axisX * _t0, _t2 * _t3 - axisY * _t0);
    }

    /**
     * Piece 2 of {@code preRotateAxis_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateAxis}; reached only through it.
     */
    private static double[] preRotateAxis_scalar_sbea7a0a6_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26) {
        dest[destOffset] = java.lang.Math.fma(_self20, _t21, java.lang.Math.fma(_self00, _t18, _self10 * _t24));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t21, java.lang.Math.fma(_self01, _t18, _self11 * _t24));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self02, _t18, _self12 * _t24));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t21, java.lang.Math.fma(_self03, _t18, _self13 * _t24));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t25, java.lang.Math.fma(_self00, _t22, _self10 * _t19));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t25, java.lang.Math.fma(_self01, _t22, _self11 * _t19));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t25, java.lang.Math.fma(_self02, _t22, _self12 * _t19));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t25, java.lang.Math.fma(_self03, _t22, _self13 * _t19));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t26, _self10 * _t23));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t26, _self11 * _t23));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t26, _self12 * _t23));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t20, java.lang.Math.fma(_self03, _t26, _self13 * _t23));
        return dest;
    }

    /**
     * Piece 2 of {@code preRotateAxis_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateAxis}; reached only through it.
     */
    private static double[] preRotateAxis_scalar_sbea7a0a6_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26) {
        dest[destOffset] = _self20 * _t21 + (_self00 * _t18 + _self10 * _t24);
        dest[destOffset + 1] = _self21 * _t21 + (_self01 * _t18 + _self11 * _t24);
        dest[destOffset + 2] = _self22 * _t21 + (_self02 * _t18 + _self12 * _t24);
        dest[destOffset + 3] = _self23 * _t21 + (_self03 * _t18 + _self13 * _t24);
        dest[destOffset + 4] = _self20 * _t25 + (_self00 * _t22 + _self10 * _t19);
        dest[destOffset + 5] = _self21 * _t25 + (_self01 * _t22 + _self11 * _t19);
        dest[destOffset + 6] = _self22 * _t25 + (_self02 * _t22 + _self12 * _t19);
        dest[destOffset + 7] = _self23 * _t25 + (_self03 * _t22 + _self13 * _t19);
        dest[destOffset + 8] = _self20 * _t20 + (_self00 * _t26 + _self10 * _t23);
        dest[destOffset + 9] = _self21 * _t20 + (_self01 * _t26 + _self11 * _t23);
        dest[destOffset + 10] = _self22 * _t20 + (_self02 * _t26 + _self12 * _t23);
        dest[destOffset + 11] = _self23 * _t20 + (_self03 * _t26 + _self13 * _t23);
        return dest;
    }

    public static double[] preRotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        double _t0 = Math.sinWithCos(angle);
        double _t1 = Math.cosWithSin(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t2 = 1.0 - _t1;
        double _t3 = _axisx * _axisz;
        double _t5 = _axisx * _axisy;
        double _t7 = _axisy * _axisz;
        return preRotateAxis_scalar_sbea7a0a6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_t2, _axisx * _axisx, _t1), java.lang.Math.fma(_t2, _axisy * _axisy, _t1), java.lang.Math.fma(_t2, _axisz * _axisz, _t1), java.lang.Math.fma(_axisy, _t0, _t2 * _t3), java.lang.Math.fma(_axisz, _t0, _t2 * _t5), java.lang.Math.fma(_axisx, _t0, _t2 * _t7), java.lang.Math.fma(_t2, _t5, -(_axisz * _t0)), java.lang.Math.fma(_t2, _t7, -(_axisx * _t0)), java.lang.Math.fma(_t2, _t3, -(_axisy * _t0)));
    }

    /** {@code preRotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] preRotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _t0 = Math.sinWithCos(angle);
        double _t1 = Math.cosWithSin(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t2 = 1.0 - _t1;
        double _t3 = _axisx * _axisz;
        double _t5 = _axisx * _axisy;
        double _t7 = _axisy * _axisz;
        return preRotateAxis_scalar_sbea7a0a6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t2 * (_axisx * _axisx) + _t1, _t2 * (_axisy * _axisy) + _t1, _t2 * (_axisz * _axisz) + _t1, _axisy * _t0 + _t2 * _t3, _axisz * _t0 + _t2 * _t5, _axisx * _t0 + _t2 * _t7, _t2 * _t5 - _axisz * _t0, _t2 * _t7 - _axisx * _t0, _t2 * _t3 - _axisy * _t0);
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
        double _t12 = java.lang.Math.fma(-qZ, _t5, 1.0);
        return preRotateQuat_scalar_sdbf598b9_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(qZ, _t3, _t6), java.lang.Math.fma(qY, _t3, _t7), java.lang.Math.fma(qZ, _t4, _t8), java.lang.Math.fma(qY, _t3, -_t7), java.lang.Math.fma(qZ, _t4, -_t8), java.lang.Math.fma(qZ, _t3, -_t6), java.lang.Math.fma(_t0, _t4, _t12), java.lang.Math.fma(_t2, _t3, _t12), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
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
        double _t12 = 1.0 - qZ * _t5;
        return preRotateQuat_scalar_sdbf598b9_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], qZ * _t3 + _t6, qY * _t3 + _t7, qZ * _t4 + _t8, qY * _t3 - _t7, qZ * _t4 - _t8, qZ * _t3 - _t6, _t0 * _t4 + _t12, _t2 * _t3 + _t12, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    /**
     * Piece 2 of {@code preRotateQuat_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateQuat}; reached only through it.
     */
    private static double[] preRotateQuat_scalar_sdbf598b9_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        dest[destOffset] = java.lang.Math.fma(_self20, _t14, java.lang.Math.fma(_self00, _t20, _self10 * _t17));
        dest[destOffset + 1] = java.lang.Math.fma(_self21, _t14, java.lang.Math.fma(_self01, _t20, _self11 * _t17));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self02, _t20, _self12 * _t17));
        dest[destOffset + 3] = java.lang.Math.fma(_self23, _t14, java.lang.Math.fma(_self03, _t20, _self13 * _t17));
        dest[destOffset + 4] = java.lang.Math.fma(_self20, _t18, java.lang.Math.fma(_self00, _t15, _self10 * _t21));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t18, java.lang.Math.fma(_self01, _t15, _self11 * _t21));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self02, _t15, _self12 * _t21));
        dest[destOffset + 7] = java.lang.Math.fma(_self23, _t18, java.lang.Math.fma(_self03, _t15, _self13 * _t21));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t22, java.lang.Math.fma(_self00, _t19, _self10 * _t16));
        dest[destOffset + 9] = java.lang.Math.fma(_self21, _t22, java.lang.Math.fma(_self01, _t19, _self11 * _t16));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t22, java.lang.Math.fma(_self02, _t19, _self12 * _t16));
        dest[destOffset + 11] = java.lang.Math.fma(_self23, _t22, java.lang.Math.fma(_self03, _t19, _self13 * _t16));
        return dest;
    }

    /**
     * Piece 2 of {@code preRotateQuat_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code preRotateQuat}; reached only through it.
     */
    private static double[] preRotateQuat_scalar_sdbf598b9_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        dest[destOffset] = _self20 * _t14 + (_self00 * _t20 + _self10 * _t17);
        dest[destOffset + 1] = _self21 * _t14 + (_self01 * _t20 + _self11 * _t17);
        dest[destOffset + 2] = _self22 * _t14 + (_self02 * _t20 + _self12 * _t17);
        dest[destOffset + 3] = _self23 * _t14 + (_self03 * _t20 + _self13 * _t17);
        dest[destOffset + 4] = _self20 * _t18 + (_self00 * _t15 + _self10 * _t21);
        dest[destOffset + 5] = _self21 * _t18 + (_self01 * _t15 + _self11 * _t21);
        dest[destOffset + 6] = _self22 * _t18 + (_self02 * _t15 + _self12 * _t21);
        dest[destOffset + 7] = _self23 * _t18 + (_self03 * _t15 + _self13 * _t21);
        dest[destOffset + 8] = _self20 * _t22 + (_self00 * _t19 + _self10 * _t16);
        dest[destOffset + 9] = _self21 * _t22 + (_self01 * _t19 + _self11 * _t16);
        dest[destOffset + 10] = _self22 * _t22 + (_self02 * _t19 + _self12 * _t16);
        dest[destOffset + 11] = _self23 * _t22 + (_self03 * _t19 + _self13 * _t16);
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
        double _t12 = java.lang.Math.fma(-_qz, _t5, 1.0);
        return preRotateQuat_scalar_sdbf598b9_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_qz, _t3, _t6), java.lang.Math.fma(_qy, _t3, _t7), java.lang.Math.fma(_qz, _t4, _t8), java.lang.Math.fma(_qy, _t3, -_t7), java.lang.Math.fma(_qz, _t4, -_t8), java.lang.Math.fma(_qz, _t3, -_t6), java.lang.Math.fma(_t0, _t4, _t12), java.lang.Math.fma(_t2, _t3, _t12), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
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
        double _t12 = 1.0 - _qz * _t5;
        return preRotateQuat_scalar_sdbf598b9_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _qz * _t3 + _t6, _qy * _t3 + _t7, _qz * _t4 + _t8, _qy * _t3 - _t7, _qz * _t4 - _t8, _qz * _t3 - _t6, _t0 * _t4 + _t12, _t2 * _t3 + _t12, _t2 * _t3 + (_t0 * _t4 + 1.0));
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
        double _sp0 = normalX + normalX;
        double _t0 = -_self02;
        double _t9 = _sp0 * normalZ;
        double _t10 = _sp0 * normalY;
        double _t11 = (normalY + normalY) * normalZ;
        double _t12 = java.lang.Math.fma(-2.0, normalX * normalX, 1.0);
        double _t13 = java.lang.Math.fma(-2.0, normalY * normalY, 1.0);
        double _t14 = java.lang.Math.fma(-2.0, normalZ * normalZ, 1.0);
        dest[destOffset] = java.lang.Math.fma(_t0, _t9, java.lang.Math.fma(_self00, _t12, -(_self01 * _t10)));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t11, java.lang.Math.fma(_self01, _t13, -_self00 * _t10));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self01, -_t11, -_self00 * _t9));
        return reflect_scalar_s966b1270_1_fma(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -_self12, -_self22, _t9, _t10, _t11, _t12, _t13, _t14);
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
        double _sp0 = normalX + normalX;
        double _t0 = -_self02;
        double _t9 = _sp0 * normalZ;
        double _t10 = _sp0 * normalY;
        double _t11 = (normalY + normalY) * normalZ;
        double _t12 = 1.0 - 2.0 * (normalX * normalX);
        double _t13 = 1.0 - 2.0 * (normalY * normalY);
        double _t14 = 1.0 - 2.0 * (normalZ * normalZ);
        dest[destOffset] = _t0 * _t9 + (_self00 * _t12 - _self01 * _t10);
        dest[destOffset + 1] = _t0 * _t11 + (_self01 * _t13 - _self00 * _t10);
        dest[destOffset + 2] = _self02 * _t14 + (_self01 * -_t11 - _self00 * _t9);
        return reflect_scalar_s966b1270_1_mulAdd(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -_self12, -_self22, _t9, _t10, _t11, _t12, _t13, _t14);
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s966b1270_1_fma(double[] dest, int destOffset, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t1, double _t2, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14) {
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t9, java.lang.Math.fma(_self10, _t12, -(_self11 * _t10)));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t11, java.lang.Math.fma(_self11, _t13, -_self10 * _t10));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self11, -_t11, -_self10 * _t9));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t9, java.lang.Math.fma(_self20, _t12, -(_self21 * _t10)));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t11, java.lang.Math.fma(_self21, _t13, -_self20 * _t10));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self21, -_t11, -_self20 * _t9));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s966b1270_1_mulAdd(double[] dest, int destOffset, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t1, double _t2, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14) {
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t9 + (_self10 * _t12 - _self11 * _t10);
        dest[destOffset + 5] = _t1 * _t11 + (_self11 * _t13 - _self10 * _t10);
        dest[destOffset + 6] = _self12 * _t14 + (_self11 * -_t11 - _self10 * _t9);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t9 + (_self20 * _t12 - _self21 * _t10);
        dest[destOffset + 9] = _t2 * _t11 + (_self21 * _t13 - _self20 * _t10);
        dest[destOffset + 10] = _self22 * _t14 + (_self21 * -_t11 - _self20 * _t9);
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
        double _sp0 = _normalx + _normalx;
        double _t0 = -_self02;
        double _t9 = _sp0 * _normalz;
        double _t10 = _sp0 * _normaly;
        double _t11 = (_normaly + _normaly) * _normalz;
        double _t12 = java.lang.Math.fma(-2.0, _normalx * _normalx, 1.0);
        double _t13 = java.lang.Math.fma(-2.0, _normaly * _normaly, 1.0);
        dest[destOffset] = java.lang.Math.fma(_t0, _t9, java.lang.Math.fma(_self00, _t12, -(_self01 * _t10)));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t11, java.lang.Math.fma(_self01, _t13, -_self00 * _t10));
        return reflect_scalar_s3742c39c_1_fma(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -_self12, -_self22, _t9, _t10, _t11, _t12, _t13, java.lang.Math.fma(-2.0, _normalz * _normalz, 1.0));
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
        double _sp0 = _normalx + _normalx;
        double _t0 = -_self02;
        double _t9 = _sp0 * _normalz;
        double _t10 = _sp0 * _normaly;
        double _t11 = (_normaly + _normaly) * _normalz;
        double _t12 = 1.0 - 2.0 * (_normalx * _normalx);
        double _t13 = 1.0 - 2.0 * (_normaly * _normaly);
        dest[destOffset] = _t0 * _t9 + (_self00 * _t12 - _self01 * _t10);
        dest[destOffset + 1] = _t0 * _t11 + (_self01 * _t13 - _self00 * _t10);
        return reflect_scalar_s3742c39c_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, -_self12, -_self22, _t9, _t10, _t11, _t12, _t13, 1.0 - 2.0 * (_normalz * _normalz));
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s3742c39c_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t1, double _t2, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14) {
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self01, -_t11, -_self00 * _t9));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t9, java.lang.Math.fma(_self10, _t12, -(_self11 * _t10)));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t11, java.lang.Math.fma(_self11, _t13, -_self10 * _t10));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self11, -_t11, -_self10 * _t9));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t9, java.lang.Math.fma(_self20, _t12, -(_self21 * _t10)));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t11, java.lang.Math.fma(_self21, _t13, -_self20 * _t10));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self21, -_t11, -_self20 * _t9));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code reflect_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] reflect_scalar_s3742c39c_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t1, double _t2, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14) {
        dest[destOffset + 2] = _self02 * _t14 + (_self01 * -_t11 - _self00 * _t9);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t9 + (_self10 * _t12 - _self11 * _t10);
        dest[destOffset + 5] = _t1 * _t11 + (_self11 * _t13 - _self10 * _t10);
        dest[destOffset + 6] = _self12 * _t14 + (_self11 * -_t11 - _self10 * _t9);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t9 + (_self20 * _t12 - _self21 * _t10);
        dest[destOffset + 9] = _t2 * _t11 + (_self21 * _t13 - _self20 * _t10);
        dest[destOffset + 10] = _self22 * _t14 + (_self21 * -_t11 - _self20 * _t9);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_scalar_mulAdd(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
        double _t0 = -rotY;
        double _t2 = -rotX;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotW * _t7;
        double _t10 = rotW * _t5;
        double _t16 = java.lang.Math.fma(-rotZ, _t7, 1.0);
        return rotateAround_scalar_sa4106cbe_1_fma(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -pivotZ, _t5, _t6, rotZ * _t7, java.lang.Math.fma(rotY, _t5, _t9), java.lang.Math.fma(rotZ, _t6, _t10), java.lang.Math.fma(rotZ, _t5, _t8), java.lang.Math.fma(rotZ, _t5, -_t8), java.lang.Math.fma(rotY, _t5, -_t9), java.lang.Math.fma(rotZ, _t6, -_t10), java.lang.Math.fma(_t0, _t6, _t16), java.lang.Math.fma(_t2, _t5, _t16), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t6, 1.0)));
    }

    /** {@code rotateAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _t0 = -rotY;
        double _t2 = -rotX;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotW * _t7;
        double _t10 = rotW * _t5;
        double _t16 = 1.0 - rotZ * _t7;
        return rotateAround_scalar_sa4106cbe_1_mulAdd(dest, destOffset, rotX, rotY, pivotX, pivotY, pivotZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -pivotZ, _t5, _t6, rotZ * _t7, rotY * _t5 + _t9, rotZ * _t6 + _t10, rotZ * _t5 + _t8, rotZ * _t5 - _t8, rotY * _t5 - _t9, rotZ * _t6 - _t10, _t0 * _t6 + _t16, _t2 * _t5 + _t16, _t2 * _t5 + (_t0 * _t6 + 1.0));
    }

    /** Piece 2 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_sa4106cbe_1_fma(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t5, double _t6, double _t11, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29) {
        double _t39 = java.lang.Math.fma(_t3, _t20, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t6, _t11), -pivotY * _t25));
        double _t40 = java.lang.Math.fma(_t3, _t26, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t5, _t11), -pivotX * _t18));
        double _t41 = java.lang.Math.fma(-pivotY, _t19, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t5, rotY * _t6), -pivotX * _t24));
        dest[destOffset] = java.lang.Math.fma(_self02, _t24, java.lang.Math.fma(_self00, _t27, _self01 * _t18));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t25, _self01 * _t28));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t20, _self01 * _t26));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t39, java.lang.Math.fma(_self01, _t40, java.lang.Math.fma(_self02, _t41, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t24, java.lang.Math.fma(_self10, _t27, _self11 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t25, _self11 * _t28));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t29, java.lang.Math.fma(_self10, _t20, _self11 * _t26));
        return rotateAround_scalar_sa4106cbe_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t18, _t19, _t20, _t24, _t25, _t26, _t27, _t28, _t29, _t39, _t40, _t41);
    }

    /** Piece 2 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_sa4106cbe_1_mulAdd(double[] dest, int destOffset, double rotX, double rotY, double pivotX, double pivotY, double pivotZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t3, double _t5, double _t6, double _t11, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29) {
        double _t39 = _t3 * _t20 + (pivotX * (rotY * _t6 + _t11) - pivotY * _t25);
        double _t40 = _t3 * _t26 + (pivotY * (rotX * _t5 + _t11) - pivotX * _t18);
        double _t41 = pivotZ * (rotX * _t5 + rotY * _t6) - pivotX * _t24 - pivotY * _t19;
        dest[destOffset] = _self02 * _t24 + (_self00 * _t27 + _self01 * _t18);
        dest[destOffset + 1] = _self02 * _t19 + (_self00 * _t25 + _self01 * _t28);
        dest[destOffset + 2] = _self02 * _t29 + (_self00 * _t20 + _self01 * _t26);
        dest[destOffset + 3] = _self00 * _t39 + (_self01 * _t40 + (_self02 * _t41 + _self03));
        dest[destOffset + 4] = _self12 * _t24 + (_self10 * _t27 + _self11 * _t18);
        dest[destOffset + 5] = _self12 * _t19 + (_self10 * _t25 + _self11 * _t28);
        dest[destOffset + 6] = _self12 * _t29 + (_self10 * _t20 + _self11 * _t26);
        return rotateAround_scalar_sa4106cbe_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t18, _t19, _t20, _t24, _t25, _t26, _t27, _t28, _t29, _t39, _t40, _t41);
    }

    /** Piece 3 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_sa4106cbe_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t39, double _t40, double _t41) {
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t39, java.lang.Math.fma(_self11, _t40, java.lang.Math.fma(_self12, _t41, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self20, _t27, _self21 * _t18));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t25, _self21 * _t28));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t29, java.lang.Math.fma(_self20, _t20, _self21 * _t26));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t39, java.lang.Math.fma(_self21, _t40, java.lang.Math.fma(_self22, _t41, _self23)));
        return dest;
    }

    /** Piece 3 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_sa4106cbe_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t39, double _t40, double _t41) {
        dest[destOffset + 7] = _self10 * _t39 + (_self11 * _t40 + (_self12 * _t41 + _self13));
        dest[destOffset + 8] = _self22 * _t24 + (_self20 * _t27 + _self21 * _t18);
        dest[destOffset + 9] = _self22 * _t19 + (_self20 * _t25 + _self21 * _t28);
        dest[destOffset + 10] = _self22 * _t29 + (_self20 * _t20 + _self21 * _t26);
        dest[destOffset + 11] = _self20 * _t39 + (_self21 * _t40 + (_self22 * _t41 + _self23));
        return dest;
    }

    public static double[] rotateAround_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_scalar_mulAdd(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
        double _rotx = rot[rotOffset];
        double _roty = rot[rotOffset + 1];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = -_roty;
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t9 = _rotw * _t7;
        double _t10 = _rotw * _t5;
        double _t16 = java.lang.Math.fma(-_rotz, _t7, 1.0);
        return rotateAround_scalar_s66d6dff0_1_fma(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_rotx, -_pivotz, _t5, _t6, _rotz * _t7, _t16, java.lang.Math.fma(_roty, _t5, _t9), java.lang.Math.fma(_rotz, _t6, _t10), java.lang.Math.fma(_rotz, _t5, _t8), java.lang.Math.fma(_rotz, _t5, -_t8), java.lang.Math.fma(_roty, _t5, -_t9), java.lang.Math.fma(_rotz, _t6, -_t10), java.lang.Math.fma(_t0, _t6, _t16));
    }

    /** {@code rotateAround_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAround_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _rotx = rot[rotOffset];
        double _roty = rot[rotOffset + 1];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = -_roty;
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t9 = _rotw * _t7;
        double _t10 = _rotw * _t5;
        double _t16 = 1.0 - _rotz * _t7;
        return rotateAround_scalar_s66d6dff0_1_mulAdd(dest, destOffset, _rotx, _roty, pivot[pivotOffset], pivot[pivotOffset + 1], _pivotz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t0, -_rotx, -_pivotz, _t5, _t6, _rotz * _t7, _t16, _roty * _t5 + _t9, _rotz * _t6 + _t10, _rotz * _t5 + _t8, _rotz * _t5 - _t8, _roty * _t5 - _t9, _rotz * _t6 - _t10, _t0 * _t6 + _t16);
    }

    /** Piece 2 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_s66d6dff0_1_fma(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t5, double _t6, double _t11, double _t16, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27) {
        double _t28 = java.lang.Math.fma(_t2, _t5, _t16);
        double _t29 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t6, 1.0));
        double _t39 = java.lang.Math.fma(_t3, _t20, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t6, _t11), -_pivoty * _t25));
        double _t40 = java.lang.Math.fma(_t3, _t26, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t5, _t11), -_pivotx * _t18));
        double _t41 = java.lang.Math.fma(-_pivoty, _t19, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t5, _roty * _t6), -_pivotx * _t24));
        dest[destOffset] = java.lang.Math.fma(_self02, _t24, java.lang.Math.fma(_self00, _t27, _self01 * _t18));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t25, _self01 * _t28));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t20, _self01 * _t26));
        dest[destOffset + 3] = java.lang.Math.fma(_self00, _t39, java.lang.Math.fma(_self01, _t40, java.lang.Math.fma(_self02, _t41, _self03)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t24, java.lang.Math.fma(_self10, _t27, _self11 * _t18));
        return rotateAround_scalar_s66d6dff0_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t18, _t19, _t20, _t24, _t25, _t26, _t27, _t28, _t29, _t39, _t40, _t41);
    }

    /** Piece 2 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_s66d6dff0_1_mulAdd(double[] dest, int destOffset, double _rotx, double _roty, double _pivotx, double _pivoty, double _pivotz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t0, double _t2, double _t3, double _t5, double _t6, double _t11, double _t16, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27) {
        double _t28 = _t2 * _t5 + _t16;
        double _t29 = _t2 * _t5 + (_t0 * _t6 + 1.0);
        double _t39 = _t3 * _t20 + (_pivotx * (_roty * _t6 + _t11) - _pivoty * _t25);
        double _t40 = _t3 * _t26 + (_pivoty * (_rotx * _t5 + _t11) - _pivotx * _t18);
        double _t41 = _pivotz * (_rotx * _t5 + _roty * _t6) - _pivotx * _t24 - _pivoty * _t19;
        dest[destOffset] = _self02 * _t24 + (_self00 * _t27 + _self01 * _t18);
        dest[destOffset + 1] = _self02 * _t19 + (_self00 * _t25 + _self01 * _t28);
        dest[destOffset + 2] = _self02 * _t29 + (_self00 * _t20 + _self01 * _t26);
        dest[destOffset + 3] = _self00 * _t39 + (_self01 * _t40 + (_self02 * _t41 + _self03));
        dest[destOffset + 4] = _self12 * _t24 + (_self10 * _t27 + _self11 * _t18);
        return rotateAround_scalar_s66d6dff0_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t18, _t19, _t20, _t24, _t25, _t26, _t27, _t28, _t29, _t39, _t40, _t41);
    }

    /** Piece 3 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_s66d6dff0_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t39, double _t40, double _t41) {
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t25, _self11 * _t28));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t29, java.lang.Math.fma(_self10, _t20, _self11 * _t26));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t39, java.lang.Math.fma(_self11, _t40, java.lang.Math.fma(_self12, _t41, _self13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self20, _t27, _self21 * _t18));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t25, _self21 * _t28));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t29, java.lang.Math.fma(_self20, _t20, _self21 * _t26));
        dest[destOffset + 11] = java.lang.Math.fma(_self20, _t39, java.lang.Math.fma(_self21, _t40, java.lang.Math.fma(_self22, _t41, _self23)));
        return dest;
    }

    /** Piece 3 of {@code rotateAround_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_scalar_s66d6dff0_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t39, double _t40, double _t41) {
        dest[destOffset + 5] = _self12 * _t19 + (_self10 * _t25 + _self11 * _t28);
        dest[destOffset + 6] = _self12 * _t29 + (_self10 * _t20 + _self11 * _t26);
        dest[destOffset + 7] = _self10 * _t39 + (_self11 * _t40 + (_self12 * _t41 + _self13));
        dest[destOffset + 8] = _self22 * _t24 + (_self20 * _t27 + _self21 * _t18);
        dest[destOffset + 9] = _self22 * _t19 + (_self20 * _t25 + _self21 * _t28);
        dest[destOffset + 10] = _self22 * _t29 + (_self20 * _t20 + _self21 * _t26);
        dest[destOffset + 11] = _self20 * _t39 + (_self21 * _t40 + (_self22 * _t41 + _self23));
        return dest;
    }

    public static double[] rotateAxis_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_scalar_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t2 = 1.0 - _t0;
        double _t3 = axisX * axisZ;
        double _t6 = axisX * axisY;
        double _t7 = axisY * axisZ;
        return rotateAxis_scalar_s17fb56c1_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_t2, axisX * axisX, _t0), java.lang.Math.fma(_t2, axisY * axisY, _t0), java.lang.Math.fma(_t2, axisZ * axisZ, _t0), java.lang.Math.fma(axisZ, _t1, _t2 * _t6), java.lang.Math.fma(axisX, _t1, _t2 * _t7), java.lang.Math.fma(axisY, _t1, _t2 * _t3), java.lang.Math.fma(_t2, _t3, -(axisY * _t1)), java.lang.Math.fma(_t2, _t6, -(axisZ * _t1)), java.lang.Math.fma(_t2, _t7, -(axisX * _t1)));
    }

    /** {@code rotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t2 = 1.0 - _t0;
        double _t3 = axisX * axisZ;
        double _t6 = axisX * axisY;
        double _t7 = axisY * axisZ;
        return rotateAxis_scalar_s17fb56c1_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t2 * (axisX * axisX) + _t0, _t2 * (axisY * axisY) + _t0, _t2 * (axisZ * axisZ) + _t0, axisZ * _t1 + _t2 * _t6, axisX * _t1 + _t2 * _t7, axisY * _t1 + _t2 * _t3, _t2 * _t3 - axisY * _t1, _t2 * _t6 - axisZ * _t1, _t2 * _t7 - axisX * _t1);
    }

    /**
     * Piece 2 of {@code rotateAxis_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateAxis}; reached only through it.
     */
    private static double[] rotateAxis_scalar_s17fb56c1_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26) {
        dest[destOffset] = java.lang.Math.fma(_self02, _t24, java.lang.Math.fma(_self00, _t18, _self01 * _t21));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t22, java.lang.Math.fma(_self00, _t25, _self01 * _t19));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t23, _self01 * _t26));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t24, java.lang.Math.fma(_self10, _t18, _self11 * _t21));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t22, java.lang.Math.fma(_self10, _t25, _self11 * _t19));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t23, _self11 * _t26));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self20, _t18, _self21 * _t21));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t22, java.lang.Math.fma(_self20, _t25, _self21 * _t19));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t23, _self21 * _t26));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code rotateAxis_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateAxis}; reached only through it.
     */
    private static double[] rotateAxis_scalar_s17fb56c1_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t25, double _t26) {
        dest[destOffset] = _self02 * _t24 + (_self00 * _t18 + _self01 * _t21);
        dest[destOffset + 1] = _self02 * _t22 + (_self00 * _t25 + _self01 * _t19);
        dest[destOffset + 2] = _self02 * _t20 + (_self00 * _t23 + _self01 * _t26);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t24 + (_self10 * _t18 + _self11 * _t21);
        dest[destOffset + 5] = _self12 * _t22 + (_self10 * _t25 + _self11 * _t19);
        dest[destOffset + 6] = _self12 * _t20 + (_self10 * _t23 + _self11 * _t26);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t24 + (_self20 * _t18 + _self21 * _t21);
        dest[destOffset + 9] = _self22 * _t22 + (_self20 * _t25 + _self21 * _t19);
        dest[destOffset + 10] = _self22 * _t20 + (_self20 * _t23 + _self21 * _t26);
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
        double _t2 = 1.0 - _t0;
        double _t3 = _axisx * _axisz;
        double _t6 = _axisx * _axisy;
        double _t7 = _axisy * _axisz;
        return rotateAxis_scalar_s17fb56c1_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_t2, _axisx * _axisx, _t0), java.lang.Math.fma(_t2, _axisy * _axisy, _t0), java.lang.Math.fma(_t2, _axisz * _axisz, _t0), java.lang.Math.fma(_axisz, _t1, _t2 * _t6), java.lang.Math.fma(_axisx, _t1, _t2 * _t7), java.lang.Math.fma(_axisy, _t1, _t2 * _t3), java.lang.Math.fma(_t2, _t3, -(_axisy * _t1)), java.lang.Math.fma(_t2, _t6, -(_axisz * _t1)), java.lang.Math.fma(_t2, _t7, -(_axisx * _t1)));
    }

    /** {@code rotateAxis_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateAxis_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _axisz = axis[axisOffset + 2];
        double _t2 = 1.0 - _t0;
        double _t3 = _axisx * _axisz;
        double _t6 = _axisx * _axisy;
        double _t7 = _axisy * _axisz;
        return rotateAxis_scalar_s17fb56c1_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t2 * (_axisx * _axisx) + _t0, _t2 * (_axisy * _axisy) + _t0, _t2 * (_axisz * _axisz) + _t0, _axisz * _t1 + _t2 * _t6, _axisx * _t1 + _t2 * _t7, _axisy * _t1 + _t2 * _t3, _t2 * _t3 - _axisy * _t1, _t2 * _t6 - _axisz * _t1, _t2 * _t7 - _axisx * _t1);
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
        double _t12 = java.lang.Math.fma(-qZ, _t5, 1.0);
        return rotateQuat_scalar_se37743d6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(qY, _t3, _t7), java.lang.Math.fma(qZ, _t4, _t8), java.lang.Math.fma(qZ, _t3, _t6), java.lang.Math.fma(qZ, _t3, -_t6), java.lang.Math.fma(qY, _t3, -_t7), java.lang.Math.fma(qZ, _t4, -_t8), java.lang.Math.fma(_t0, _t4, _t12), java.lang.Math.fma(_t2, _t3, _t12), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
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
        double _t12 = 1.0 - qZ * _t5;
        return rotateQuat_scalar_se37743d6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], qY * _t3 + _t7, qZ * _t4 + _t8, qZ * _t3 + _t6, qZ * _t3 - _t6, qY * _t3 - _t7, qZ * _t4 - _t8, _t0 * _t4 + _t12, _t2 * _t3 + _t12, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    /**
     * Piece 2 of {@code rotateQuat_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateQuat}; reached only through it.
     */
    private static double[] rotateQuat_scalar_se37743d6_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        dest[destOffset] = java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t20, _self01 * _t14));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t18, _self01 * _t21));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t22, java.lang.Math.fma(_self00, _t16, _self01 * _t19));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t20, _self11 * _t14));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t18, _self11 * _t21));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t22, java.lang.Math.fma(_self10, _t16, _self11 * _t19));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t20, _self21 * _t14));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t18, _self21 * _t21));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t22, java.lang.Math.fma(_self20, _t16, _self21 * _t19));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 2 of {@code rotateQuat_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateQuat}; reached only through it.
     */
    private static double[] rotateQuat_scalar_se37743d6_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22) {
        dest[destOffset] = _self02 * _t17 + (_self00 * _t20 + _self01 * _t14);
        dest[destOffset + 1] = _self02 * _t15 + (_self00 * _t18 + _self01 * _t21);
        dest[destOffset + 2] = _self02 * _t22 + (_self00 * _t16 + _self01 * _t19);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t17 + (_self10 * _t20 + _self11 * _t14);
        dest[destOffset + 5] = _self12 * _t15 + (_self10 * _t18 + _self11 * _t21);
        dest[destOffset + 6] = _self12 * _t22 + (_self10 * _t16 + _self11 * _t19);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t17 + (_self20 * _t20 + _self21 * _t14);
        dest[destOffset + 9] = _self22 * _t15 + (_self20 * _t18 + _self21 * _t21);
        dest[destOffset + 10] = _self22 * _t22 + (_self20 * _t16 + _self21 * _t19);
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
        double _t12 = java.lang.Math.fma(-_qz, _t5, 1.0);
        return rotateQuat_scalar_se37743d6_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], java.lang.Math.fma(_qy, _t3, _t7), java.lang.Math.fma(_qz, _t4, _t8), java.lang.Math.fma(_qz, _t3, _t6), java.lang.Math.fma(_qz, _t3, -_t6), java.lang.Math.fma(_qy, _t3, -_t7), java.lang.Math.fma(_qz, _t4, -_t8), java.lang.Math.fma(_t0, _t4, _t12), java.lang.Math.fma(_t2, _t3, _t12), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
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
        double _t12 = 1.0 - _qz * _t5;
        return rotateQuat_scalar_se37743d6_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _qy * _t3 + _t7, _qz * _t4 + _t8, _qz * _t3 + _t6, _qz * _t3 - _t6, _qy * _t3 - _t7, _qz * _t4 - _t8, _t0 * _t4 + _t12, _t2 * _t3 + _t12, _t2 * _t3 + (_t0 * _t4 + 1.0));
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        double _t27 = java.lang.Math.fma(_t18, _t13, -(_t19 * _t12));
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        return rotateTowards_scalar_s1d7f1555_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t27, _t28, _t29, java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29)));
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t12 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t11 + upZ;
        double _t27 = _t18 * _t13 - _t19 * _t12;
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        return rotateTowards_scalar_s1d7f1555_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t27, _t28, _t29, _t27 * _t27 + (_t28 * _t28 + _t29 * _t29));
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s1d7f1555_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32) {
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t39, _t12, -(_t38 * _t13));
        double _t47 = java.lang.Math.fma(_t37, _t13, -(_t39 * _t11));
        double _t48 = java.lang.Math.fma(_t38, _t11, -(_t37 * _t12));
        dest[destOffset] = java.lang.Math.fma(_self02, _t37, java.lang.Math.fma(_self00, _t38, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * _t48));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t37, java.lang.Math.fma(_self10, _t38, _self11 * _t39));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t46, java.lang.Math.fma(_self10, _t47, _self11 * _t48));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        return rotateTowards_scalar_s1d7f1555_2_fma(dest, destOffset, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s1d7f1555_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29, double _t32) {
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t39 * _t12 - _t38 * _t13;
        double _t47 = _t37 * _t13 - _t39 * _t11;
        double _t48 = _t38 * _t11 - _t37 * _t12;
        dest[destOffset] = _self02 * _t37 + (_self00 * _t38 + _self01 * _t39);
        dest[destOffset + 1] = _self02 * _t46 + (_self00 * _t47 + _self01 * _t48);
        dest[destOffset + 2] = _self02 * _t11 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t37 + (_self10 * _t38 + _self11 * _t39);
        dest[destOffset + 5] = _self12 * _t46 + (_self10 * _t47 + _self11 * _t48);
        dest[destOffset + 6] = _self12 * _t11 + (_self10 * _t12 + _self11 * _t13);
        return rotateTowards_scalar_s1d7f1555_2_mulAdd(dest, destOffset, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s1d7f1555_2_fma(double[] dest, int destOffset, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t37, java.lang.Math.fma(_self20, _t38, _self21 * _t39));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t46, java.lang.Math.fma(_self20, _t47, _self21 * _t48));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s1d7f1555_2_mulAdd(double[] dest, int destOffset, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t37 + (_self20 * _t38 + _self21 * _t39);
        dest[destOffset + 9] = _self22 * _t46 + (_self20 * _t47 + _self21 * _t48);
        dest[destOffset + 10] = _self22 * _t11 + (_self20 * _t12 + _self21 * _t13);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        return rotateTowards_scalar_s76647edb_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, java.lang.Math.fma(_t17, _t11, _upz), java.lang.Math.fma(_t18, _t13, -(_t19 * _t12)));
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t12 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        return rotateTowards_scalar_s76647edb_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, _t17 * _t11 + _upz, _t18 * _t13 - _t19 * _t12);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s76647edb_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t39, _t12, -(_t38 * _t13));
        double _t47 = java.lang.Math.fma(_t37, _t13, -(_t39 * _t11));
        double _t48 = java.lang.Math.fma(_t38, _t11, -(_t37 * _t12));
        dest[destOffset] = java.lang.Math.fma(_self02, _t37, java.lang.Math.fma(_self00, _t38, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * _t48));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 3] = _self03;
        return rotateTowards_scalar_s76647edb_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s76647edb_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t39 * _t12 - _t38 * _t13;
        double _t47 = _t37 * _t13 - _t39 * _t11;
        double _t48 = _t38 * _t11 - _t37 * _t12;
        dest[destOffset] = _self02 * _t37 + (_self00 * _t38 + _self01 * _t39);
        dest[destOffset + 1] = _self02 * _t46 + (_self00 * _t47 + _self01 * _t48);
        dest[destOffset + 2] = _self02 * _t11 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 3] = _self03;
        return rotateTowards_scalar_s76647edb_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /**
     * Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code rotateTowards}; reached only through it.
     */
    private static double[] rotateTowards_scalar_s76647edb_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t37, java.lang.Math.fma(_self10, _t38, _self11 * _t39));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t46, java.lang.Math.fma(_self10, _t47, _self11 * _t48));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t37, java.lang.Math.fma(_self20, _t38, _self21 * _t39));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t46, java.lang.Math.fma(_self20, _t47, _self21 * _t48));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code rotateTowards}; reached only through it.
     */
    private static double[] rotateTowards_scalar_s76647edb_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 4] = _self12 * _t37 + (_self10 * _t38 + _self11 * _t39);
        dest[destOffset + 5] = _self12 * _t46 + (_self10 * _t47 + _self11 * _t48);
        dest[destOffset + 6] = _self12 * _t11 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t37 + (_self20 * _t38 + _self21 * _t39);
        dest[destOffset + 9] = _self22 * _t46 + (_self20 * _t47 + _self21 * _t48);
        dest[destOffset + 10] = _self22 * _t11 + (_self20 * _t12 + _self21 * _t13);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t4 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(upZ, _t11, java.lang.Math.fma(upX, _t12, upY * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, upX);
        double _t19 = java.lang.Math.fma(_t17, _t13, upY);
        double _t20 = java.lang.Math.fma(_t17, _t11, upZ);
        return rotateTowards_scalar_s94ee4ba6_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, java.lang.Math.fma(_t18, _t13, -(_t19 * _t12)), java.lang.Math.fma(_t19, _t11, -(_t20 * _t13)), java.lang.Math.fma(_t20, _t12, -(_t18 * _t11)));
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t4 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = dirZ * _t6;
            _t12 = dirX * _t6;
            _t13 = dirY * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(upZ * _t11 + (upX * _t12 + upY * _t13));
        double _t18 = _t17 * _t12 + upX;
        double _t19 = _t17 * _t13 + upY;
        double _t20 = _t17 * _t11 + upZ;
        return rotateTowards_scalar_s94ee4ba6_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18 * _t13 - _t19 * _t12, _t19 * _t11 - _t20 * _t13, _t20 * _t12 - _t18 * _t11);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s94ee4ba6_1_fma(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29) {
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t39, _t12, -(_t38 * _t13));
        double _t47 = java.lang.Math.fma(_t37, _t13, -(_t39 * _t11));
        double _t48 = java.lang.Math.fma(_t38, _t11, -(_t37 * _t12));
        dest[destOffset] = java.lang.Math.fma(_self02, _t37, java.lang.Math.fma(_self00, _t38, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * _t48));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t37, java.lang.Math.fma(_self10, _t38, _self11 * _t39));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t46, java.lang.Math.fma(_self10, _t47, _self11 * _t48));
        return rotateTowards_scalar_s94ee4ba6_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s94ee4ba6_1_mulAdd(double[] dest, int destOffset, double upX, double upY, double upZ, double epsilon, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t27, double _t28, double _t29) {
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t39 * _t12 - _t38 * _t13;
        double _t47 = _t37 * _t13 - _t39 * _t11;
        double _t48 = _t38 * _t11 - _t37 * _t12;
        dest[destOffset] = _self02 * _t37 + (_self00 * _t38 + _self01 * _t39);
        dest[destOffset + 1] = _self02 * _t46 + (_self00 * _t47 + _self01 * _t48);
        dest[destOffset + 2] = _self02 * _t11 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t37 + (_self10 * _t38 + _self11 * _t39);
        dest[destOffset + 5] = _self12 * _t46 + (_self10 * _t47 + _self11 * _t48);
        return rotateTowards_scalar_s94ee4ba6_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s94ee4ba6_2_fma(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t37, java.lang.Math.fma(_self20, _t38, _self21 * _t39));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t46, java.lang.Math.fma(_self20, _t47, _self21 * _t48));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 3 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s94ee4ba6_2_mulAdd(double[] dest, int destOffset, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t37, double _t38, double _t39, double _t46, double _t47, double _t48) {
        dest[destOffset + 6] = _self12 * _t11 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t37 + (_self20 * _t38 + _self21 * _t39);
        dest[destOffset + 9] = _self22 * _t46 + (_self20 * _t47 + _self21 * _t48);
        dest[destOffset + 10] = _self22 * _t11 + (_self20 * _t12 + _self21 * _t13);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static double[] rotateTowards_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_scalar_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -java.lang.Math.fma(_upz, _t11, java.lang.Math.fma(_upx, _t12, _upy * _t13));
        double _t18 = java.lang.Math.fma(_t17, _t12, _upx);
        double _t19 = java.lang.Math.fma(_t17, _t13, _upy);
        return rotateTowards_scalar_s44a793f8_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, java.lang.Math.fma(_t17, _t11, _upz), java.lang.Math.fma(_t18, _t13, -(_t19 * _t12)));
    }

    /** {@code rotateTowards_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateTowards_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t4 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t6 = (1.0 / java.lang.Math.sqrt(_t4));
        double _t11, _t12, _t13;
        if (_t4 != 0.0) {
            _t11 = _dirz * _t6;
            _t12 = _dirx * _t6;
            _t13 = _diry * _t6;
        } else {
            _t11 = 0.0;
            _t12 = 0.0;
            _t13 = 0.0;
        }
        double _t17 = -(_upz * _t11 + (_upx * _t12 + _upy * _t13));
        double _t18 = _t17 * _t12 + _upx;
        double _t19 = _t17 * _t13 + _upy;
        return rotateTowards_scalar_s44a793f8_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _t11, _t12, _t13, _t18, _t19, _t17 * _t11 + _upz, _t18 * _t13 - _t19 * _t12);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s44a793f8_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = java.lang.Math.fma(_t19, _t11, -(_t20 * _t13));
        double _t29 = java.lang.Math.fma(_t20, _t12, -(_t18 * _t11));
        double _t32 = java.lang.Math.fma(_t27, _t27, java.lang.Math.fma(_t28, _t28, _t29 * _t29));
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = java.lang.Math.fma(_t39, _t12, -(_t38 * _t13));
        double _t47 = java.lang.Math.fma(_t37, _t13, -(_t39 * _t11));
        double _t48 = java.lang.Math.fma(_t38, _t11, -(_t37 * _t12));
        dest[destOffset] = java.lang.Math.fma(_self02, _t37, java.lang.Math.fma(_self00, _t38, _self01 * _t39));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * _t48));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 3] = _self03;
        return rotateTowards_scalar_s76647edb_2_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    /** Piece 2 of {@code rotateTowards_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateTowards_scalar_s44a793f8_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t11, double _t12, double _t13, double _t18, double _t19, double _t20, double _t27) {
        double _t28 = _t19 * _t11 - _t20 * _t13;
        double _t29 = _t20 * _t12 - _t18 * _t11;
        double _t32 = _t27 * _t27 + (_t28 * _t28 + _t29 * _t29);
        double _t33 = (1.0 / java.lang.Math.sqrt(_t32));
        double _t37, _t38, _t39;
        if (_t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t37 = _t27 * _t33;
            _t38 = _t28 * _t33;
            _t39 = _t29 * _t33;
        } else {
            _t37 = 0.0;
            _t38 = 0.0;
            _t39 = 0.0;
        }
        double _t46 = _t39 * _t12 - _t38 * _t13;
        double _t47 = _t37 * _t13 - _t39 * _t11;
        double _t48 = _t38 * _t11 - _t37 * _t12;
        dest[destOffset] = _self02 * _t37 + (_self00 * _t38 + _self01 * _t39);
        dest[destOffset + 1] = _self02 * _t46 + (_self00 * _t47 + _self01 * _t48);
        dest[destOffset + 2] = _self02 * _t11 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 3] = _self03;
        return rotateTowards_scalar_s76647edb_2_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t11, _t12, _t13, _t37, _t38, _t39, _t46, _t47, _t48);
    }

    public static double[] rotateYXZ_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_scalar_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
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
        double _t6 = _t0 * _t1;
        double _t8 = _t0 * _t3;
        double _t10 = _t2 * _t5;
        double _t18 = java.lang.Math.fma(_t8, _t2, _t1 * _t4);
        double _t20 = java.lang.Math.fma(_t6, _t2, -(_t3 * _t4));
        dest[destOffset] = java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t18, _self01 * _t10));
        return rotateYXZ_scalar_s11458353_1_fma(dest, destOffset, _t0, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t18, java.lang.Math.fma(_t6, _t4, _t3 * _t2), _t20, java.lang.Math.fma(_t8, _t4, -(_t2 * _t1)));
    }

    /** {@code rotateYXZ_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] rotateYXZ_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        double _t5 = Math.cosWithSin(angleX);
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
        double _t6 = _t0 * _t1;
        double _t8 = _t0 * _t3;
        double _t10 = _t2 * _t5;
        double _t18 = _t8 * _t2 + _t1 * _t4;
        double _t20 = _t6 * _t2 - _t3 * _t4;
        dest[destOffset] = _self02 * _t20 + (_self00 * _t18 + _self01 * _t10);
        return rotateYXZ_scalar_s11458353_1_mulAdd(dest, destOffset, _t0, _self00, _self01, _self02, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t18, _t6 * _t4 + _t3 * _t2, _t20, _t8 * _t4 - _t2 * _t1);
    }

    /** Piece 2 of {@code rotateYXZ_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateYXZ_scalar_s11458353_1_fma(double[] dest, int destOffset, double _t0, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t10, double _t13, double _t14, double _t15, double _t18, double _t19, double _t20, double _t21) {
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t21, _self01 * _t13));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t15, -(_self01 * _t0)));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t18, _self11 * _t10));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t21, _self11 * _t13));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t15, -(_self11 * _t0)));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t18, _self21 * _t10));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t21, _self21 * _t13));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t15, -(_self21 * _t0)));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /** Piece 2 of {@code rotateYXZ_scalar}, split to fit the inline budget; reached only through it. */
    private static double[] rotateYXZ_scalar_s11458353_1_mulAdd(double[] dest, int destOffset, double _t0, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t10, double _t13, double _t14, double _t15, double _t18, double _t19, double _t20, double _t21) {
        dest[destOffset + 1] = _self02 * _t19 + (_self00 * _t21 + _self01 * _t13);
        dest[destOffset + 2] = _self02 * _t14 + (_self00 * _t15 - _self01 * _t0);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t20 + (_self10 * _t18 + _self11 * _t10);
        dest[destOffset + 5] = _self12 * _t19 + (_self10 * _t21 + _self11 * _t13);
        dest[destOffset + 6] = _self12 * _t14 + (_self10 * _t15 - _self11 * _t0);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _self22 * _t20 + (_self20 * _t18 + _self21 * _t10);
        dest[destOffset + 9] = _self22 * _t19 + (_self20 * _t21 + _self21 * _t13);
        dest[destOffset + 10] = _self22 * _t14 + (_self20 * _t15 - _self21 * _t0);
        dest[destOffset + 11] = _self23;
        return dest;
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
        double _t3 = pivotX * (1.0 - sX);
        double _t4 = pivotY * (1.0 - sY);
        double _t5 = pivotZ * (1.0 - sZ);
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
        double _t3 = pivotX * (1.0 - sX);
        double _t4 = pivotY * (1.0 - sY);
        double _t5 = pivotZ * (1.0 - sZ);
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
        double _t3 = pivot[pivotOffset] * (1.0 - _sx);
        double _t4 = pivot[pivotOffset + 1] * (1.0 - _sy);
        double _t5 = pivot[pivotOffset + 2] * (1.0 - _sz);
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
        double _t3 = pivot[pivotOffset] * (1.0 - _sx);
        double _t4 = pivot[pivotOffset + 1] * (1.0 - _sy);
        double _t5 = pivot[pivotOffset + 2] * (1.0 - _sz);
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
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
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
        double _t14 = -(_self11 * _self20);
        return unproject_no_s79cc5d5d_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.fma(2.0, winCoordsZ, -1.0 - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - _self13, 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - _self03, java.lang.Math.fma(_self10, _self21, _t14) - java.lang.Math.fma(_self11, _self20, _t14));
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
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t14 = -(_self11 * _self20);
        return unproject_no_s79cc5d5d_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, 2.0 * winCoordsZ + (-1.0 - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - _self13, 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - _self03, _self10 * _self21 + _t14 - (_self11 * _self20 + _t14));
    }

    /** Piece 2 of {@code unproject_no}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_no_s79cc5d5d_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43, double _t44, double _t46) {
        double _t47 = java.lang.Math.fma(_self11, _self22, _t15) - java.lang.Math.fma(_self12, _self21, _t15);
        double _t52 = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * (java.lang.Math.fma(_self12, _self20, _t16) - java.lang.Math.fma(_self10, _self22, _t16))));
        double _t53 = java.lang.Math.abs(_t52);
        return unproject_no_s79cc5d5d_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t29, _t38, _t43, _t44, _t46, _t47, _t53, 1.0 / (_t53 > _t38 ? _t52 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /** Piece 2 of {@code unproject_no}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_no_s79cc5d5d_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43, double _t44, double _t46) {
        double _t47 = _self11 * _self22 + _t15 - (_self12 * _self21 + _t15);
        double _t52 = _self02 * _t46 + (_self00 * _t47 + _self01 * (_self12 * _self20 + _t16 - (_self10 * _self22 + _t16)));
        double _t53 = java.lang.Math.abs(_t52);
        return unproject_no_s79cc5d5d_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t29, _t38, _t43, _t44, _t46, _t47, _t53, 1.0 / (_t53 > _t38 ? _t52 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s79cc5d5d_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43, double _t44, double _t46, double _t47, double _t53, double _t54_inv) {
        if (_t53 > _t38) {
            dest[destOffset] = java.lang.Math.fma(java.lang.Math.fma(_self01, _self12, _t17) - java.lang.Math.fma(_self02, _self11, _t17), _t29, java.lang.Math.fma(java.lang.Math.fma(_self02, _self21, _t18) - java.lang.Math.fma(_self01, _self22, _t18), _t43, _t47 * _t44)) * _t54_inv;
            dest[destOffset + 1] = java.lang.Math.fma(java.lang.Math.fma(_self02, _self10, _t19) - java.lang.Math.fma(_self00, _self12, _t19), _t29, java.lang.Math.fma(java.lang.Math.fma(_self00, _self22, _t20) - java.lang.Math.fma(_self02, _self20, _t20), _t43, (java.lang.Math.fma(_self12, _self20, _t21) - java.lang.Math.fma(_self10, _self22, _t21)) * _t44)) * _t54_inv;
            dest[destOffset + 2] = java.lang.Math.fma(java.lang.Math.fma(_self00, _self11, _t22) - java.lang.Math.fma(_self01, _self10, _t22), _t29, java.lang.Math.fma(java.lang.Math.fma(_self01, _self20, _t23) - java.lang.Math.fma(_self00, _self21, _t23), _t43, _t46 * _t44)) * _t54_inv;
        } else {
            dest[destOffset] = detCold(_t44, _self01, _self02, _t43, _self11, _self12, _t29, _self21, _self22) * _t54_inv;
            dest[destOffset + 1] = detCold(_self00, _t44, _self02, _self10, _t43, _self12, _self20, _t29, _self22) * _t54_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t44, _self10, _self11, _t43, _self20, _self21, _t29) * _t54_inv;
        }
        return dest;
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_no_s79cc5d5d_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43, double _t44, double _t46, double _t47, double _t53, double _t54_inv) {
        if (_t53 > _t38) {
            dest[destOffset] = ((_self01 * _self12 + _t17 - (_self02 * _self11 + _t17)) * _t29 + ((_self02 * _self21 + _t18 - (_self01 * _self22 + _t18)) * _t43 + _t47 * _t44)) * _t54_inv;
            dest[destOffset + 1] = ((_self02 * _self10 + _t19 - (_self00 * _self12 + _t19)) * _t29 + ((_self00 * _self22 + _t20 - (_self02 * _self20 + _t20)) * _t43 + (_self12 * _self20 + _t21 - (_self10 * _self22 + _t21)) * _t44)) * _t54_inv;
            dest[destOffset + 2] = ((_self00 * _self11 + _t22 - (_self01 * _self10 + _t22)) * _t29 + ((_self01 * _self20 + _t23 - (_self00 * _self21 + _t23)) * _t43 + _t46 * _t44)) * _t54_inv;
        } else {
            dest[destOffset] = detCold(_t44, _self01, _self02, _t43, _self11, _self12, _t29, _self21, _self22) * _t54_inv;
            dest[destOffset + 1] = detCold(_self00, _t44, _self02, _self10, _t43, _self12, _self20, _t29, _self22) * _t54_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t44, _self10, _self11, _t43, _self20, _self21, _t29) * _t54_inv;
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
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t14 = -(_self11 * _self20);
        double _t15 = -_self12 * _self21;
        return unproject_zo_s86f28f61_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, -_self12 * _self20, -_self02 * _self11, winCoordsZ - _self23, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - _self13, 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - _self03, java.lang.Math.fma(_self10, _self21, _t14) - java.lang.Math.fma(_self11, _self20, _t14), java.lang.Math.fma(_self11, _self22, _t15) - java.lang.Math.fma(_self12, _self21, _t15));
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
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t14 = -(_self11 * _self20);
        double _t15 = -_self12 * _self21;
        return unproject_zo_s86f28f61_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, -_self12 * _self20, -_self02 * _self11, winCoordsZ - _self23, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - _self13, 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - _self03, _self10 * _self21 + _t14 - (_self11 * _self20 + _t14), _self11 * _self22 + _t15 - (_self12 * _self21 + _t15));
    }

    /** Piece 2 of {@code unproject_zo}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_zo_s86f28f61_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42, double _t43, double _t45, double _t46) {
        double _t51 = java.lang.Math.fma(_self02, _t45, java.lang.Math.fma(_self00, _t46, _self01 * (java.lang.Math.fma(_self12, _self20, _t16) - java.lang.Math.fma(_self10, _self22, _t16))));
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_zo_s86f28f61_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t24, _t37, _t42, _t43, _t45, _t46, _t52, 1.0 / (_t52 > _t37 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /** Piece 2 of {@code unproject_zo}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_zo_s86f28f61_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42, double _t43, double _t45, double _t46) {
        double _t51 = _self02 * _t45 + (_self00 * _t46 + _self01 * (_self12 * _self20 + _t16 - (_self10 * _self22 + _t16)));
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_zo_s86f28f61_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t24, _t37, _t42, _t43, _t45, _t46, _t52, 1.0 / (_t52 > _t37 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 3 of {@code unproject_zo}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_zo_s86f28f61_2_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42, double _t43, double _t45, double _t46, double _t52, double _t53_inv) {
        if (_t52 > _t37) {
            dest[destOffset] = java.lang.Math.fma(java.lang.Math.fma(_self01, _self12, _t17) - java.lang.Math.fma(_self02, _self11, _t17), _t18, java.lang.Math.fma(java.lang.Math.fma(_self02, _self21, _t19) - java.lang.Math.fma(_self01, _self22, _t19), _t42, _t46 * _t43)) * _t53_inv;
            dest[destOffset + 1] = java.lang.Math.fma(java.lang.Math.fma(_self02, _self10, _t20) - java.lang.Math.fma(_self00, _self12, _t20), _t18, java.lang.Math.fma(java.lang.Math.fma(_self00, _self22, _t21) - java.lang.Math.fma(_self02, _self20, _t21), _t42, (java.lang.Math.fma(_self12, _self20, _t22) - java.lang.Math.fma(_self10, _self22, _t22)) * _t43)) * _t53_inv;
            dest[destOffset + 2] = java.lang.Math.fma(java.lang.Math.fma(_self00, _self11, _t23) - java.lang.Math.fma(_self01, _self10, _t23), _t18, java.lang.Math.fma(java.lang.Math.fma(_self01, _self20, _t24) - java.lang.Math.fma(_self00, _self21, _t24), _t42, _t45 * _t43)) * _t53_inv;
        } else {
            dest[destOffset] = detCold(_t43, _self01, _self02, _t42, _self11, _self12, _t18, _self21, _self22) * _t53_inv;
            dest[destOffset + 1] = detCold(_self00, _t43, _self02, _self10, _t42, _self12, _self20, _t18, _self22) * _t53_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t43, _self10, _self11, _t42, _self20, _self21, _t18) * _t53_inv;
        }
        return dest;
    }

    /**
     * Piece 3 of {@code unproject_zo}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static double[] unproject_zo_s86f28f61_2_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42, double _t43, double _t45, double _t46, double _t52, double _t53_inv) {
        if (_t52 > _t37) {
            dest[destOffset] = ((_self01 * _self12 + _t17 - (_self02 * _self11 + _t17)) * _t18 + ((_self02 * _self21 + _t19 - (_self01 * _self22 + _t19)) * _t42 + _t46 * _t43)) * _t53_inv;
            dest[destOffset + 1] = ((_self02 * _self10 + _t20 - (_self00 * _self12 + _t20)) * _t18 + ((_self00 * _self22 + _t21 - (_self02 * _self20 + _t21)) * _t42 + (_self12 * _self20 + _t22 - (_self10 * _self22 + _t22)) * _t43)) * _t53_inv;
            dest[destOffset + 2] = ((_self00 * _self11 + _t23 - (_self01 * _self10 + _t23)) * _t18 + ((_self01 * _self20 + _t24 - (_self00 * _self21 + _t24)) * _t42 + _t45 * _t43)) * _t53_inv;
        } else {
            dest[destOffset] = detCold(_t43, _self01, _self02, _t42, _self11, _self12, _t18, _self21, _self22) * _t53_inv;
            dest[destOffset + 1] = detCold(_self00, _t43, _self02, _self10, _t42, _self12, _self20, _t18, _self22) * _t53_inv;
            dest[destOffset + 2] = detCold(_self00, _self01, _t43, _self10, _self11, _t42, _self20, _self21, _t18) * _t53_inv;
        }
        return dest;
    }

    public static double[] unproject_no(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsy = winCoords[winCoordsOffset + 1];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewporty = viewport[viewportOffset + 1];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s644e92b1_1_fma(dest, destOffset, winCoords[winCoordsOffset], viewport[viewportOffset], viewport[viewportOffset + 2], _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, _self20, _self21, _self22, -(_self11 * _self20), -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.fma(2.0, _winCoordsz, -1.0 - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), 2.0 * (_winCoordsy - _viewporty) / _viewportw - 1.0 - _self13);
    }

    /** {@code unproject_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsy = winCoords[winCoordsOffset + 1];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewporty = viewport[viewportOffset + 1];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_no_s644e92b1_1_mulAdd(dest, destOffset, winCoords[winCoordsOffset], viewport[viewportOffset], viewport[viewportOffset + 2], _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, _self20, _self21, _self22, -(_self11 * _self20), -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, 2.0 * _winCoordsz + (-1.0 - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, 2.0 * (_winCoordsy - _viewporty) / _viewportw - 1.0 - _self13);
    }

    /** Piece 2 of {@code unproject_no}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_no_s644e92b1_1_fma(double[] dest, int destOffset, double _winCoordsx, double _viewportx, double _viewportz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43) {
        double _t46 = java.lang.Math.fma(_self10, _self21, _t14) - java.lang.Math.fma(_self11, _self20, _t14);
        double _t47 = java.lang.Math.fma(_self11, _self22, _t15) - java.lang.Math.fma(_self12, _self21, _t15);
        double _t52 = java.lang.Math.fma(_self02, _t46, java.lang.Math.fma(_self00, _t47, _self01 * (java.lang.Math.fma(_self12, _self20, _t16) - java.lang.Math.fma(_self10, _self22, _t16))));
        double _t53 = java.lang.Math.abs(_t52);
        return unproject_no_s79cc5d5d_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t29, _t38, _t43, 2.0 * (_winCoordsx - _viewportx) / _viewportz - 1.0 - _self03, _t46, _t47, _t53, 1.0 / (_t53 > _t38 ? _t52 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /** Piece 2 of {@code unproject_no}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_no_s644e92b1_1_mulAdd(double[] dest, int destOffset, double _winCoordsx, double _viewportx, double _viewportz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t29, double _t38, double _t43) {
        double _t46 = _self10 * _self21 + _t14 - (_self11 * _self20 + _t14);
        double _t47 = _self11 * _self22 + _t15 - (_self12 * _self21 + _t15);
        double _t52 = _self02 * _t46 + (_self00 * _t47 + _self01 * (_self12 * _self20 + _t16 - (_self10 * _self22 + _t16)));
        double _t53 = java.lang.Math.abs(_t52);
        return unproject_no_s79cc5d5d_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t29, _t38, _t43, 2.0 * (_winCoordsx - _viewportx) / _viewportz - 1.0 - _self03, _t46, _t47, _t53, 1.0 / (_t53 > _t38 ? _t52 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    public static double[] unproject_zo(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsy = winCoords[winCoordsOffset + 1];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewporty = viewport[viewportOffset + 1];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_zo_s7c61692d_1_fma(dest, destOffset, winCoords[winCoordsOffset], viewport[viewportOffset], viewport[viewportOffset + 2], _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, _self20, _self21, _self22, -(_self11 * _self20), -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, _winCoordsz - _self23, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 4.440892098500626E-16, 2.2250738585072014E-308), 2.0 * (_winCoordsy - _viewporty) / _viewportw - 1.0 - _self13);
    }

    /** {@code unproject_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unproject_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsy = winCoords[winCoordsOffset + 1];
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _viewporty = viewport[viewportOffset + 1];
        double _viewportw = viewport[viewportOffset + 3];
        double _self00 = src[srcOffset];
        double _self01 = src[srcOffset + 1];
        double _self02 = src[srcOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        return unproject_zo_s7c61692d_1_mulAdd(dest, destOffset, winCoords[winCoordsOffset], viewport[viewportOffset], viewport[viewportOffset + 2], _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, _self20, _self21, _self22, -(_self11 * _self20), -_self12 * _self21, -_self12 * _self20, -_self02 * _self11, _winCoordsz - _self23, -_self01 * _self22, -_self00 * _self12, -_self02 * _self20, -(_self10 * _self22), -_self01 * _self10, -_self00 * _self21, java.lang.Math.abs(_self00 * _self11 * _self22) * 4.440892098500626E-16 + 2.2250738585072014E-308, 2.0 * (_winCoordsy - _viewporty) / _viewportw - 1.0 - _self13);
    }

    /** Piece 2 of {@code unproject_zo}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_zo_s7c61692d_1_fma(double[] dest, int destOffset, double _winCoordsx, double _viewportx, double _viewportz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42) {
        double _t45 = java.lang.Math.fma(_self10, _self21, _t14) - java.lang.Math.fma(_self11, _self20, _t14);
        double _t46 = java.lang.Math.fma(_self11, _self22, _t15) - java.lang.Math.fma(_self12, _self21, _t15);
        double _t51 = java.lang.Math.fma(_self02, _t45, java.lang.Math.fma(_self00, _t46, _self01 * (java.lang.Math.fma(_self12, _self20, _t16) - java.lang.Math.fma(_self10, _self22, _t16))));
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_zo_s86f28f61_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t24, _t37, _t42, 2.0 * (_winCoordsx - _viewportx) / _viewportz - 1.0 - _self03, _t45, _t46, _t52, 1.0 / (_t52 > _t37 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /** Piece 2 of {@code unproject_zo}, split to fit the inline budget; reached only through it. */
    private static double[] unproject_zo_s7c61692d_1_mulAdd(double[] dest, int destOffset, double _winCoordsx, double _viewportx, double _viewportz, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self20, double _self21, double _self22, double _t14, double _t15, double _t16, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t37, double _t42) {
        double _t45 = _self10 * _self21 + _t14 - (_self11 * _self20 + _t14);
        double _t46 = _self11 * _self22 + _t15 - (_self12 * _self21 + _t15);
        double _t51 = _self02 * _t45 + (_self00 * _t46 + _self01 * (_self12 * _self20 + _t16 - (_self10 * _self22 + _t16)));
        double _t52 = java.lang.Math.abs(_t51);
        return unproject_zo_s86f28f61_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t24, _t37, _t42, 2.0 * (_winCoordsx - _viewportx) / _viewportz - 1.0 - _self03, _t45, _t46, _t52, 1.0 / (_t52 > _t37 ? _t51 : detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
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
        double _t2 = java.lang.Math.fma(2.0, winCoordsZ, -1.0);
        double _t7 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t8 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t7, java.lang.Math.fma(src[srcOffset + 1], _t8, java.lang.Math.fma(src[srcOffset + 2], _t2, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t7, java.lang.Math.fma(_self11, _t8, java.lang.Math.fma(_self12, _t2, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t7, java.lang.Math.fma(_self21, _t8, java.lang.Math.fma(_self22, _t2, _self23)));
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
        double _t2 = 2.0 * winCoordsZ - 1.0;
        double _t7 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t8 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        dest[destOffset] = src[srcOffset] * _t7 + (src[srcOffset + 1] * _t8 + (src[srcOffset + 2] * _t2 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t7 + (_self11 * _t8 + (_self12 * _t2 + _self13));
        dest[destOffset + 2] = _self20 * _t7 + (_self21 * _t8 + (_self22 * _t2 + _self23));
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
        double _t6 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t7 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t6, java.lang.Math.fma(src[srcOffset + 1], _t7, java.lang.Math.fma(src[srcOffset + 2], winCoordsZ, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t6, java.lang.Math.fma(_self11, _t7, java.lang.Math.fma(_self12, winCoordsZ, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t6, java.lang.Math.fma(_self21, _t7, java.lang.Math.fma(_self22, winCoordsZ, _self23)));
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
        double _t6 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t7 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        dest[destOffset] = src[srcOffset] * _t6 + (src[srcOffset + 1] * _t7 + (src[srcOffset + 2] * winCoordsZ + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t6 + (_self11 * _t7 + (_self12 * winCoordsZ + _self13));
        dest[destOffset + 2] = _self20 * _t6 + (_self21 * _t7 + (_self22 * winCoordsZ + _self23));
        return dest;
    }

    public static double[] unprojectInv_no(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t2 = java.lang.Math.fma(2.0, winCoords[winCoordsOffset + 2], -1.0);
        double _t7 = 2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) / viewport[viewportOffset + 2] - 1.0;
        double _t8 = 2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) / viewport[viewportOffset + 3] - 1.0;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t7, java.lang.Math.fma(src[srcOffset + 1], _t8, java.lang.Math.fma(src[srcOffset + 2], _t2, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t7, java.lang.Math.fma(_self11, _t8, java.lang.Math.fma(_self12, _t2, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t7, java.lang.Math.fma(_self21, _t8, java.lang.Math.fma(_self22, _t2, _self23)));
        return dest;
    }

    /** {@code unprojectInv_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_no_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t2 = 2.0 * winCoords[winCoordsOffset + 2] - 1.0;
        double _t7 = 2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) / viewport[viewportOffset + 2] - 1.0;
        double _t8 = 2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) / viewport[viewportOffset + 3] - 1.0;
        dest[destOffset] = src[srcOffset] * _t7 + (src[srcOffset + 1] * _t8 + (src[srcOffset + 2] * _t2 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t7 + (_self11 * _t8 + (_self12 * _t2 + _self13));
        dest[destOffset + 2] = _self20 * _t7 + (_self21 * _t8 + (_self22 * _t2 + _self23));
        return dest;
    }

    public static double[] unprojectInv_zo(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t6 = 2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) / viewport[viewportOffset + 2] - 1.0;
        double _t7 = 2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) / viewport[viewportOffset + 3] - 1.0;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t6, java.lang.Math.fma(src[srcOffset + 1], _t7, java.lang.Math.fma(src[srcOffset + 2], _winCoordsz, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t6, java.lang.Math.fma(_self11, _t7, java.lang.Math.fma(_self12, _winCoordsz, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t6, java.lang.Math.fma(_self21, _t7, java.lang.Math.fma(_self22, _winCoordsz, _self23)));
        return dest;
    }

    /** {@code unprojectInv_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] unprojectInv_zo_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] winCoords, int winCoordsOffset, double[] viewport, int viewportOffset) {
        double _winCoordsz = winCoords[winCoordsOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self13 = src[srcOffset + 7];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _self23 = src[srcOffset + 11];
        double _t6 = 2.0 * (winCoords[winCoordsOffset] - viewport[viewportOffset]) / viewport[viewportOffset + 2] - 1.0;
        double _t7 = 2.0 * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) / viewport[viewportOffset + 3] - 1.0;
        dest[destOffset] = src[srcOffset] * _t6 + (src[srcOffset + 1] * _t7 + (src[srcOffset + 2] * _winCoordsz + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t6 + (_self11 * _t7 + (_self12 * _winCoordsz + _self13));
        dest[destOffset + 2] = _self20 * _t6 + (_self21 * _t7 + (_self22 * _winCoordsz + _self23));
        return dest;
    }

    public static double[] withLookAtUp_scalar(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return withLookAtUp_scalar_mulAdd(dest, destOffset, src, srcOffset, upX, upY, upZ);
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t18 = java.lang.Math.fma(_self12, upZ, java.lang.Math.fma(_self10, upX, _self11 * upY)) * java.lang.Math.sqrt(java.lang.Math.fma(_self12, _self12, java.lang.Math.fma(_self10, _self10, _self11 * _self11)));
        double _t19 = java.lang.Math.fma(upZ, java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(upX, java.lang.Math.fma(_self11, _self22, -(_self12 * _self21)), upY * java.lang.Math.fma(_self12, _self20, -(_self10 * _self22))));
        double _t21 = java.lang.Math.fma(_t19, _t19, _t18 * _t18);
        double _t22 = (1.0 / java.lang.Math.sqrt(_t21));
        double _t25, _t26;
        if (_t21 != 0.0) {
            _t25 = _t18 * _t22;
            _t26 = _t19 * _t22;
        } else {
            _t25 = 1.0;
            _t26 = 0.0;
        }
        return withLookAtUp_scalar_s9f0629c2_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t25, _t26);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double upX, double upY, double upZ) {
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t18 = (_self12 * upZ + (_self10 * upX + _self11 * upY)) * java.lang.Math.sqrt(_self12 * _self12 + (_self10 * _self10 + _self11 * _self11));
        double _t19 = upZ * (_self10 * _self21 - _self11 * _self20) + (upX * (_self11 * _self22 - _self12 * _self21) + upY * (_self12 * _self20 - _self10 * _self22));
        double _t21 = _t19 * _t19 + _t18 * _t18;
        double _t22 = (1.0 / java.lang.Math.sqrt(_t21));
        double _t25, _t26;
        if (_t21 != 0.0) {
            _t25 = _t18 * _t22;
            _t26 = _t19 * _t22;
        } else {
            _t25 = 1.0;
            _t26 = 0.0;
        }
        return withLookAtUp_scalar_s9f0629c2_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t25, _t26);
    }

    /**
     * Piece 2 of {@code withLookAtUp_scalar}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code withLookAtUp}; reached only through it.
     */
    private static double[] withLookAtUp_scalar_s9f0629c2_1_fma(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t25, double _t26) {
        dest[destOffset] = java.lang.Math.fma(_self00, _t25, -(_self10 * _t26));
        dest[destOffset + 1] = java.lang.Math.fma(_self01, _t25, -(_self11 * _t26));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t25, -(_self12 * _t26));
        dest[destOffset + 3] = java.lang.Math.fma(_self03, _t25, -(_self13 * _t26));
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _t26, _self10 * _t25);
        dest[destOffset + 5] = java.lang.Math.fma(_self01, _t26, _self11 * _t25);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t26, _self12 * _t25);
        dest[destOffset + 7] = java.lang.Math.fma(_self03, _t26, _self13 * _t25);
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
    private static double[] withLookAtUp_scalar_s9f0629c2_1_mulAdd(double[] dest, int destOffset, double _self00, double _self01, double _self02, double _self03, double _self10, double _self11, double _self12, double _self13, double _self20, double _self21, double _self22, double _self23, double _t25, double _t26) {
        dest[destOffset] = _self00 * _t25 - _self10 * _t26;
        dest[destOffset + 1] = _self01 * _t25 - _self11 * _t26;
        dest[destOffset + 2] = _self02 * _t25 - _self12 * _t26;
        dest[destOffset + 3] = _self03 * _t25 - _self13 * _t26;
        dest[destOffset + 4] = _self00 * _t26 + _self10 * _t25;
        dest[destOffset + 5] = _self01 * _t26 + _self11 * _t25;
        dest[destOffset + 6] = _self02 * _t26 + _self12 * _t25;
        dest[destOffset + 7] = _self03 * _t26 + _self13 * _t25;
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
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t18 = java.lang.Math.fma(_self12, _upz, java.lang.Math.fma(_self10, _upx, _self11 * _upy)) * java.lang.Math.sqrt(java.lang.Math.fma(_self12, _self12, java.lang.Math.fma(_self10, _self10, _self11 * _self11)));
        double _t19 = java.lang.Math.fma(_upz, java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_upx, java.lang.Math.fma(_self11, _self22, -(_self12 * _self21)), _upy * java.lang.Math.fma(_self12, _self20, -(_self10 * _self22))));
        double _t21 = java.lang.Math.fma(_t19, _t19, _t18 * _t18);
        double _t22 = (1.0 / java.lang.Math.sqrt(_t21));
        double _t25, _t26;
        if (_t21 != 0.0) {
            _t25 = _t18 * _t22;
            _t26 = _t19 * _t22;
        } else {
            _t25 = 1.0;
            _t26 = 0.0;
        }
        return withLookAtUp_scalar_s9f0629c2_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t25, _t26);
    }

    /** {@code withLookAtUp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] withLookAtUp_scalar_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] up, int upOffset) {
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _self10 = src[srcOffset + 4];
        double _self11 = src[srcOffset + 5];
        double _self12 = src[srcOffset + 6];
        double _self20 = src[srcOffset + 8];
        double _self21 = src[srcOffset + 9];
        double _self22 = src[srcOffset + 10];
        double _t18 = (_self12 * _upz + (_self10 * _upx + _self11 * _upy)) * java.lang.Math.sqrt(_self12 * _self12 + (_self10 * _self10 + _self11 * _self11));
        double _t19 = _upz * (_self10 * _self21 - _self11 * _self20) + (_upx * (_self11 * _self22 - _self12 * _self21) + _upy * (_self12 * _self20 - _self10 * _self22));
        double _t21 = _t19 * _t19 + _t18 * _t18;
        double _t22 = (1.0 / java.lang.Math.sqrt(_t21));
        double _t25, _t26;
        if (_t21 != 0.0) {
            _t25 = _t18 * _t22;
            _t26 = _t19 * _t22;
        } else {
            _t25 = 1.0;
            _t26 = 0.0;
        }
        return withLookAtUp_scalar_s9f0629c2_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _t25, _t26);
    }

    public static double[] lerpComposeTRSMul_fma(double[] dest, int destOffset, double[] t1, int t1Offset, double[] t2, int t2Offset, double[] q1, int q1Offset, double[] q2, int q2Offset, double[] s1, int s1Offset, double[] s2, int s2Offset, double[] m, int mOffset, double alpha, int count) {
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
            double _wx = _dot < 0.0 ? -_vx : _vx, _wy = _dot < 0.0 ? -_vy : _vy, _wz = _dot < 0.0 ? -_vz : _vz, _ww = _dot < 0.0 ? -_vw : _vw;
            double _rx = java.lang.Math.fma(alpha, _wx - _ux, _ux);
            double _ry = java.lang.Math.fma(alpha, _wy - _uy, _uy);
            double _rz = java.lang.Math.fma(alpha, _wz - _uz, _uz);
            double _rw = java.lang.Math.fma(alpha, _ww - _uw, _uw);
            double _len2 = (_rx * _rx + _ry * _ry) + (_rz * _rz + _rw * _rw);
            double _ninv = _len2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_len2) : 0.0;
            double _qx = _rx * _ninv, _qy = _ry * _ninv, _qz = _rz * _ninv, _qw = _rw * _ninv;
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
            double _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
            double _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
            double _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _yy), _sz2, _sz);
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = (java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03))) + _tx;
            double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = (java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03))) + _ty;
            double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = (java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03))) + _tz;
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
            double _dot = _uw * _vw + (_uz * _vz + (_ux * _vx + (_uy * _vy)));
            double _wx = _dot < 0.0 ? -_vx : _vx, _wy = _dot < 0.0 ? -_vy : _vy, _wz = _dot < 0.0 ? -_vz : _vz, _ww = _dot < 0.0 ? -_vw : _vw;
            double _rx = alpha * (_wx - _ux) + _ux;
            double _ry = alpha * (_wy - _uy) + _uy;
            double _rz = alpha * (_wz - _uz) + _uz;
            double _rw = alpha * (_ww - _uw) + _uw;
            double _len2 = (_rx * _rx + _ry * _ry) + (_rz * _rz + _rw * _rw);
            double _ninv = _len2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_len2) : 0.0;
            double _qx = _rx * _ninv, _qy = _ry * _ninv, _qz = _rz * _ninv, _qw = _rw * _ninv;
            double _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            double _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
            double _t00 = (0.5 - (_qy * _qy + _zz)) * _sx2, _t01 = (_qx * _qy - _zw) * _sy2, _t02 = (_qx * _qz + _yw) * _sz2;
            double _t10 = (_qx * _qy + _zw) * _sx2, _t11 = (0.5 - (_qx * _qx + _zz)) * _sy2, _t12 = (_qy * _qz - _xw) * _sz2;
            double _t20 = (_qx * _qz - _yw) * _sx2, _t21 = (_qy * _qz + _xw) * _sy2, _t22 = (0.5 - (_qx * _qx + _yy)) * _sz2;
            double _m00 = m[_mo], _m01 = m[_mo + 1], _m02 = m[_mo + 2], _m03 = m[_mo + 3];
            double _m10 = m[_mo + 4], _m11 = m[_mo + 5], _m12 = m[_mo + 6], _m13 = m[_mo + 7];
            double _m20 = m[_mo + 8], _m21 = m[_mo + 9], _m22 = m[_mo + 10], _m23 = m[_mo + 11];
            double _e00 = _t02 * _m20 + (_t01 * _m10 + (_t00 * _m00)), _e01 = _t02 * _m21 + (_t01 * _m11 + (_t00 * _m01)), _e02 = _t02 * _m22 + (_t01 * _m12 + (_t00 * _m02)), _e03 = (_t02 * _m23 + (_t01 * _m13 + (_t00 * _m03))) + (alpha * (t2[_t2o] - _ax) + _ax);
            double _e10 = _t12 * _m20 + (_t11 * _m10 + (_t10 * _m00)), _e11 = _t12 * _m21 + (_t11 * _m11 + (_t10 * _m01)), _e12 = _t12 * _m22 + (_t11 * _m12 + (_t10 * _m02)), _e13 = (_t12 * _m23 + (_t11 * _m13 + (_t10 * _m03))) + (alpha * (t2[_t2o + 1] - _ay) + _ay);
            double _e20 = _t22 * _m20 + (_t21 * _m10 + (_t20 * _m00)), _e21 = _t22 * _m21 + (_t21 * _m11 + (_t20 * _m01)), _e22 = _t22 * _m22 + (_t21 * _m12 + (_t20 * _m02)), _e23 = (_t22 * _m23 + (_t21 * _m13 + (_t20 * _m03))) + (alpha * (t2[_t2o + 2] - _az) + _az);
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
            double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = (java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03))) + _tx;
            double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = (java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03))) + _ty;
            double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = (java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03))) + _tz;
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
            double _e00 = _t02 * _m20 + (_t01 * _m10 + (_t00 * _m00)), _e01 = _t02 * _m21 + (_t01 * _m11 + (_t00 * _m01)), _e02 = _t02 * _m22 + (_t01 * _m12 + (_t00 * _m02)), _e03 = (_t02 * _m23 + (_t01 * _m13 + (_t00 * _m03))) + _tx;
            double _e10 = _t12 * _m20 + (_t11 * _m10 + (_t10 * _m00)), _e11 = _t12 * _m21 + (_t11 * _m11 + (_t10 * _m01)), _e12 = _t12 * _m22 + (_t11 * _m12 + (_t10 * _m02)), _e13 = (_t12 * _m23 + (_t11 * _m13 + (_t10 * _m03))) + _ty;
            double _e20 = _t22 * _m20 + (_t21 * _m10 + (_t20 * _m00)), _e21 = _t22 * _m21 + (_t21 * _m11 + (_t20 * _m01)), _e22 = _t22 * _m22 + (_t21 * _m12 + (_t20 * _m02)), _e23 = (_t22 * _m23 + (_t21 * _m13 + (_t20 * _m03))) + _tz;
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
        double _e00 = java.lang.Math.fma(_t02, _m20, java.lang.Math.fma(_t01, _m10, _t00 * _m00)), _e01 = java.lang.Math.fma(_t02, _m21, java.lang.Math.fma(_t01, _m11, _t00 * _m01)), _e02 = java.lang.Math.fma(_t02, _m22, java.lang.Math.fma(_t01, _m12, _t00 * _m02)), _e03 = (java.lang.Math.fma(_t02, _m23, java.lang.Math.fma(_t01, _m13, _t00 * _m03))) + _tx;
        return composeTRSMulPadded_fma_s2cd83ccc_2(dest, destOffset, _ty, _tz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t10, _t11, _t12, _t20, _t21, _t22, _e00, _e01, _e02, _e03);
    }

    /** Piece 3 of {@code composeTRSMulPadded_fma}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_fma_s2cd83ccc_2(double[] dest, int destOffset, double _ty, double _tz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t10, double _t11, double _t12, double _t20, double _t21, double _t22, double _e00, double _e01, double _e02, double _e03) {
        double _e10 = java.lang.Math.fma(_t12, _m20, java.lang.Math.fma(_t11, _m10, _t10 * _m00)), _e11 = java.lang.Math.fma(_t12, _m21, java.lang.Math.fma(_t11, _m11, _t10 * _m01)), _e12 = java.lang.Math.fma(_t12, _m22, java.lang.Math.fma(_t11, _m12, _t10 * _m02)), _e13 = (java.lang.Math.fma(_t12, _m23, java.lang.Math.fma(_t11, _m13, _t10 * _m03))) + _ty;
        double _e20 = java.lang.Math.fma(_t22, _m20, java.lang.Math.fma(_t21, _m10, _t20 * _m00)), _e21 = java.lang.Math.fma(_t22, _m21, java.lang.Math.fma(_t21, _m11, _t20 * _m01)), _e22 = java.lang.Math.fma(_t22, _m22, java.lang.Math.fma(_t21, _m12, _t20 * _m02)), _e23 = (java.lang.Math.fma(_t22, _m23, java.lang.Math.fma(_t21, _m13, _t20 * _m03))) + _tz;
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
        double _e00 = _t02 * _m20 + (_t01 * _m10 + (_t00 * _m00)), _e01 = _t02 * _m21 + (_t01 * _m11 + (_t00 * _m01)), _e02 = _t02 * _m22 + (_t01 * _m12 + (_t00 * _m02)), _e03 = (_t02 * _m23 + (_t01 * _m13 + (_t00 * _m03))) + _tx;
        return composeTRSMulPadded_mulAdd_s4adeac6f_2(dest, destOffset, _ty, _tz, _m00, _m01, _m02, _m03, _m10, _m11, _m12, _m13, _m20, _m21, _m22, _m23, _t10, _t11, _t12, _t20, _t21, _t22, _e00, _e01, _e02, _e03);
    }

    /** Piece 3 of {@code composeTRSMulPadded_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] composeTRSMulPadded_mulAdd_s4adeac6f_2(double[] dest, int destOffset, double _ty, double _tz, double _m00, double _m01, double _m02, double _m03, double _m10, double _m11, double _m12, double _m13, double _m20, double _m21, double _m22, double _m23, double _t10, double _t11, double _t12, double _t20, double _t21, double _t22, double _e00, double _e01, double _e02, double _e03) {
        double _e10 = _t12 * _m20 + (_t11 * _m10 + (_t10 * _m00)), _e11 = _t12 * _m21 + (_t11 * _m11 + (_t10 * _m01)), _e12 = _t12 * _m22 + (_t11 * _m12 + (_t10 * _m02)), _e13 = (_t12 * _m23 + (_t11 * _m13 + (_t10 * _m03))) + _ty;
        double _e20 = _t22 * _m20 + (_t21 * _m10 + (_t20 * _m00)), _e21 = _t22 * _m21 + (_t21 * _m11 + (_t20 * _m01)), _e22 = _t22 * _m22 + (_t21 * _m12 + (_t20 * _m02)), _e23 = (_t22 * _m23 + (_t21 * _m13 + (_t20 * _m03))) + _tz;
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
        return (a - (sum - t)) + (b - t);
    }

    /** Dekker split for the product residual, including where FMA is disabled. */
    private static double detCold_productError(double a, double b, double p) {
        double u = 134217729.0 * a, v = 134217729.0 * b;
        double ah = u - (u - a), bh = v - (v - b), al = a - ah, bl = b - bh;
        return (((ah * bh - p) + al * bh) + ah * bl) + al * bl;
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
