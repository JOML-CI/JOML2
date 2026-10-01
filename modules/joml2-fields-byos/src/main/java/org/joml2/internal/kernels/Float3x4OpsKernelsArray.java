// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float3x4Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float3x4Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float3x4OpsKernelsArray {
    private Float3x4OpsKernelsArray() {}

    public static float[] invNegativeX_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeX_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self10, _self11, _self12);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self10 * _t0;
        float _t9 = _self21 * _t1;
        float _t10 = _self11 * _t0;
        float _t11 = _self20 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self12 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invNegativeX_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invNegativeX_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self10, _self11, _self12);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self10 * _t0;
        float _t9 = _self21 * _t1;
        float _t10 = _self11 * _t0;
        float _t11 = _self20 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self12 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] invNegativeY_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeY_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self01 * _t0;
        float _t9 = _self20 * _t1;
        float _t10 = _self00 * _t0;
        float _t11 = _self21 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self02 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invNegativeY_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invNegativeY_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self01 * _t0;
        float _t9 = _self20 * _t1;
        float _t10 = _self00 * _t0;
        float _t11 = _self21 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self02 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t28 * _t32);
            dest[destOffset + 1] = -(_t27 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] invNegativeZ_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invNegativeZ_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t8 = _self00 * _t0;
        float _t9 = _self11 * _t1;
        float _t10 = _self01 * _t0;
        float _t11 = _self10 * _t1;
        float _t12 = _self12 * _t1;
        float _t13 = _self02 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invNegativeZ_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invNegativeZ_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t8 = _self00 * _t0;
        float _t9 = _self11 * _t1;
        float _t10 = _self01 * _t0;
        float _t11 = _self10 * _t1;
        float _t12 = _self12 * _t1;
        float _t13 = _self02 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = -(_t27 * _t32);
            dest[destOffset + 1] = -(_t28 * _t32);
            dest[destOffset + 2] = -(_t26 * _t32);
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] invPositiveX_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveX_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self10, _self11, _self12);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self10 * _t0;
        float _t9 = _self21 * _t1;
        float _t10 = _self11 * _t0;
        float _t11 = _self20 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self12 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invPositiveX_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invPositiveX_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self10, _self11, _self12);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self10 * _t0;
        float _t9 = _self21 * _t1;
        float _t10 = _self11 * _t0;
        float _t11 = _self20 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self12 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] invPositiveY_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveY_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self01 * _t0;
        float _t9 = _self20 * _t1;
        float _t10 = _self00 * _t0;
        float _t11 = _self21 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self02 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t28 * _t32;
            dest[destOffset + 1] = _t27 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invPositiveY_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invPositiveY_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self20, _self21, _self22);
        float _t8 = _self01 * _t0;
        float _t9 = _self20 * _t1;
        float _t10 = _self00 * _t0;
        float _t11 = _self21 * _t1;
        float _t12 = _self22 * _t1;
        float _t13 = _self02 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t28 * _t32;
            dest[destOffset + 1] = _t27 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float[] invPositiveZ_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invPositiveZ_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t8 = _self00 * _t0;
        float _t9 = _self11 * _t1;
        float _t10 = _self01 * _t0;
        float _t11 = _self10 * _t1;
        float _t12 = _self12 * _t1;
        float _t13 = _self02 * _t0;
        float _t17 = -(_t10 * _t11);
        float _t18 = -(_t13 * _t9);
        float _t19 = -(_t8 * _t12);
        float _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        float _t27 = java.lang.Math.fma(_t10, _t12, _t18) - java.lang.Math.fma(_t13, _t9, _t18);
        float _t28 = java.lang.Math.fma(_t13, _t11, _t19) - java.lang.Math.fma(_t8, _t12, _t19);
        float _t31 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t27, _t27, _t28 * _t28));
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    /** {@code invPositiveZ_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invPositiveZ_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t8 = _self00 * _t0;
        float _t9 = _self11 * _t1;
        float _t10 = _self01 * _t0;
        float _t11 = _self10 * _t1;
        float _t12 = _self12 * _t1;
        float _t13 = _self02 * _t0;
        float _t26 = _t8 * _t9 - _t10 * _t11;
        float _t27 = _t10 * _t12 - _t13 * _t9;
        float _t28 = _t13 * _t11 - _t8 * _t12;
        float _t31 = _t26 * _t26 + (_t27 * _t27 + _t28 * _t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t31);
        if (_t31 != 0.0f) {
            dest[destOffset] = _t27 * _t32;
            dest[destOffset + 1] = _t28 * _t32;
            dest[destOffset + 2] = _t26 * _t32;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
        }
        return dest;
    }

    public static float determinant_degenerate(float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        return (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22);
    }

    public static float[] invert_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invert_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t2 = unitScale(_self20, _self21, _self22);
        float _t15 = _self11 * _t1;
        float _t16 = _self12 * _t1;
        float _t17 = _self21 * _t2;
        float _t18 = _self22 * _t2;
        float _t20 = _self01 * _t0;
        float _t21 = _self02 * _t0;
        return invert_degenerate_sc8781f7c_1_fma(dest, destOffset, _t0, _t1, _t2, _t15, _t16, _t17, _t18, _self00 * _t0, _t20, _t21, _self10 * _t1, _self20 * _t2, _self23 * _t2, _self03 * _t0, _self13 * _t1, (float) ((double) _t15 * _t18 - (double) _t16 * _t17 + 0.0), (float) ((double) _t20 * _t18 - (double) _t21 * _t17 + 0.0), (float) ((double) _t20 * _t16 - (double) _t21 * _t15 + 0.0));
    }

    /** {@code invert_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invert_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t2 = unitScale(_self20, _self21, _self22);
        float _t15 = _self11 * _t1;
        float _t16 = _self12 * _t1;
        float _t17 = _self21 * _t2;
        float _t18 = _self22 * _t2;
        float _t20 = _self01 * _t0;
        float _t21 = _self02 * _t0;
        return invert_degenerate_sc8781f7c_1_mulAdd(dest, destOffset, _t0, _t1, _t2, _t15, _t16, _t17, _t18, _self00 * _t0, _t20, _t21, _self10 * _t1, _self20 * _t2, _self23 * _t2, _self03 * _t0, _self13 * _t1, (float) ((double) _t15 * _t18 - (double) _t16 * _t17 + 0.0), (float) ((double) _t20 * _t18 - (double) _t21 * _t17 + 0.0), (float) ((double) _t20 * _t16 - (double) _t21 * _t15 + 0.0));
    }

    /** Piece 2 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invert_degenerate_sc8781f7c_1_fma(float[] dest, int destOffset, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29) {
        float _t30 = (float) ((double) _t22 * _t18 - (double) _t16 * _t23 + 0.0);
        float _t31 = (float) ((double) _t19 * _t18 - (double) _t21 * _t23 + 0.0);
        float _t32 = (float) ((double) _t19 * _t16 - (double) _t21 * _t22 + 0.0);
        float _t36_inv = 1.0f / (float) detCold(_t19, _t20, _t21, _t22, _t15, _t16, _t23, _t17, _t18);
        float _sp2 = _t2 * _t36_inv;
        float _sp1 = _t1 * _t36_inv;
        float _sp0 = _t0 * _t36_inv;
        dest[destOffset] = _sp0 * _t27;
        dest[destOffset + 1] = -_sp1 * _t28;
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = java.lang.Math.fma(_t24, _t29, java.lang.Math.fma(_t25, _t27, -_t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = java.lang.Math.fma(_t24, _t32, java.lang.Math.fma(-_t26, _t31, _t25 * _t30)) * _t36_inv;
        return invert_degenerate_sc8781f7c_2_fma(dest, destOffset, _t24, _t25, _t26, (float) ((double) _t22 * _t17 - (double) _t15 * _t23 + 0.0), (float) ((double) _t19 * _t17 - (double) _t20 * _t23 + 0.0), (float) ((double) _t19 * _t15 - (double) _t20 * _t22 + 0.0), _t36_inv, _sp2, _sp1, _sp0);
    }

    /** Piece 2 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invert_degenerate_sc8781f7c_1_mulAdd(float[] dest, int destOffset, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29) {
        float _t30 = (float) ((double) _t22 * _t18 - (double) _t16 * _t23 + 0.0);
        float _t31 = (float) ((double) _t19 * _t18 - (double) _t21 * _t23 + 0.0);
        float _t32 = (float) ((double) _t19 * _t16 - (double) _t21 * _t22 + 0.0);
        float _t36_inv = 1.0f / (float) detCold(_t19, _t20, _t21, _t22, _t15, _t16, _t23, _t17, _t18);
        float _sp2 = _t2 * _t36_inv;
        float _sp1 = _t1 * _t36_inv;
        float _sp0 = _t0 * _t36_inv;
        dest[destOffset] = _sp0 * _t27;
        dest[destOffset + 1] = -_sp1 * _t28;
        dest[destOffset + 2] = _sp2 * _t29;
        dest[destOffset + 3] = (_t24 * _t29 + (_t25 * _t27 - _t26 * _t28)) * -_t36_inv;
        dest[destOffset + 4] = -(_sp0 * _t30);
        dest[destOffset + 5] = _sp1 * _t31;
        dest[destOffset + 6] = _sp2 * -_t32;
        dest[destOffset + 7] = (_t24 * _t32 + (_t25 * _t30 - _t26 * _t31)) * _t36_inv;
        return invert_degenerate_sc8781f7c_2_mulAdd(dest, destOffset, _t24, _t25, _t26, (float) ((double) _t22 * _t17 - (double) _t15 * _t23 + 0.0), (float) ((double) _t19 * _t17 - (double) _t20 * _t23 + 0.0), (float) ((double) _t19 * _t15 - (double) _t20 * _t22 + 0.0), _t36_inv, _sp2, _sp1, _sp0);
    }

    /** Piece 3 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invert_degenerate_sc8781f7c_2_fma(float[] dest, int destOffset, float _t24, float _t25, float _t26, float _t33, float _t34, float _t35, float _t36_inv, float _sp2, float _sp1, float _sp0) {
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -_sp1 * _t34;
        dest[destOffset + 10] = _sp2 * _t35;
        dest[destOffset + 11] = java.lang.Math.fma(_t24, _t35, java.lang.Math.fma(_t25, _t33, -_t26 * _t34)) * -_t36_inv;
        return dest;
    }

    /** Piece 3 of {@code invert_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invert_degenerate_sc8781f7c_2_mulAdd(float[] dest, int destOffset, float _t24, float _t25, float _t26, float _t33, float _t34, float _t35, float _t36_inv, float _sp2, float _sp1, float _sp0) {
        dest[destOffset + 8] = _sp0 * _t33;
        dest[destOffset + 9] = -_sp1 * _t34;
        dest[destOffset + 10] = _sp2 * _t35;
        dest[destOffset + 11] = (_t24 * _t35 + (_t25 * _t33 - _t26 * _t34)) * -_t36_inv;
        return dest;
    }

    public static float[] invertProduct_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _other00 = other[otherOffset];
        float _other01 = other[otherOffset + 1];
        float _other02 = other[otherOffset + 2];
        float _other10 = other[otherOffset + 4];
        float _other11 = other[otherOffset + 5];
        float _other12 = other[otherOffset + 6];
        float _other20 = other[otherOffset + 8];
        float _other21 = other[otherOffset + 9];
        float _other22 = other[otherOffset + 10];
        return invertProduct_degenerate_sffcca8a5_1_fma(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _other00, _other01, _other02, other[otherOffset + 3], _other10, _other11, _other12, other[otherOffset + 7], _other20, _other21, _other22, other[otherOffset + 11], unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12), unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22));
    }

    /** {@code invertProduct_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invertProduct_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _other00 = other[otherOffset];
        float _other01 = other[otherOffset + 1];
        float _other02 = other[otherOffset + 2];
        float _other10 = other[otherOffset + 4];
        float _other11 = other[otherOffset + 5];
        float _other12 = other[otherOffset + 6];
        float _other20 = other[otherOffset + 8];
        float _other21 = other[otherOffset + 9];
        float _other22 = other[otherOffset + 10];
        return invertProduct_degenerate_sffcca8a5_1_mulAdd(dest, destOffset, _self00, _self01, _self02, src[srcOffset + 3], _self10, _self11, _self12, src[srcOffset + 7], _self20, _self21, _self22, src[srcOffset + 11], _other00, _other01, _other02, other[otherOffset + 3], _other10, _other11, _other12, other[otherOffset + 7], _other20, _other21, _other22, other[otherOffset + 11], unitScale(_other20, _other21, _other22), unitScale(_other00, _other01, _other02), unitScale(_other10, _other11, _other12), unitScale(_self00, _self01, _self02), unitScale(_self10, _self11, _self12), unitScale(_self20, _self21, _self22));
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_1_fma(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _other00, float _other01, float _other02, float _other03, float _other10, float _other11, float _other12, float _other13, float _other20, float _other21, float _other22, float _other23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5) {
        float _t24 = _other01 * _t1;
        float _t25 = _other02 * _t1;
        float _t26 = _other11 * _t2;
        float _t27 = _other12 * _t2;
        float _t28 = _other00 * _t1;
        float _t29 = _other10 * _t2;
        float _t30 = _other20 * _t0;
        float _t31 = _other21 * _t0;
        float _t32 = _other22 * _t0;
        float _t33 = _self10 * _t4;
        float _t34 = _self11 * _t4;
        float _t35 = _self20 * _t5;
        float _t36 = _self21 * _t5;
        float _t37 = _self00 * _t3;
        float _t38 = _self01 * _t3;
        float _t39 = _self02 * _t3;
        float _t40 = _self12 * _t4;
        float _t41 = _self22 * _t5;
        float _t78 = (float) detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        float _t78_inv = 1.0f / _t78;
        float _t79 = (float) detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        float _t79_inv = 1.0f / _t79;
        return invertProduct_degenerate_sffcca8a5_2_fma(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv);
    }

    /** Piece 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_1_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _other00, float _other01, float _other02, float _other03, float _other10, float _other11, float _other12, float _other13, float _other20, float _other21, float _other22, float _other23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5) {
        float _t24 = _other01 * _t1;
        float _t25 = _other02 * _t1;
        float _t26 = _other11 * _t2;
        float _t27 = _other12 * _t2;
        float _t28 = _other00 * _t1;
        float _t29 = _other10 * _t2;
        float _t30 = _other20 * _t0;
        float _t31 = _other21 * _t0;
        float _t32 = _other22 * _t0;
        float _t33 = _self10 * _t4;
        float _t34 = _self11 * _t4;
        float _t35 = _self20 * _t5;
        float _t36 = _self21 * _t5;
        float _t37 = _self00 * _t3;
        float _t38 = _self01 * _t3;
        float _t39 = _self02 * _t3;
        float _t40 = _self12 * _t4;
        float _t41 = _self22 * _t5;
        float _t78 = (float) detCold(_t28, _t24, _t25, _t29, _t26, _t27, _t30, _t31, _t32);
        float _t78_inv = 1.0f / _t78;
        float _t79 = (float) detCold(_t37, _t38, _t39, _t33, _t34, _t40, _t35, _t36, _t41);
        float _t79_inv = 1.0f / _t79;
        return invertProduct_degenerate_sffcca8a5_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t2, _t3, _t4, _t5, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t34, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78, _t78_inv, _t2 * _t78_inv, _t79, _t79_inv, _t4 * _t79_inv);
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_2_fma(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _other03, float _other13, float _other23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78, float _t78_inv, float _sp0, float _t79, float _t79_inv, float _sp1) {
        return invertProduct_degenerate_sffcca8a5_3_fma(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t3, _t5, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78_inv, _sp0, _t79_inv, _sp1, _t0 * (float) ((double) _t24 * _t27 - (double) _t25 * _t26 + 0.0) / _t78, _t3 * (float) ((double) _t33 * _t36 - (double) _t34 * _t35 + 0.0) / _t79, _t1 * (float) ((double) _t26 * _t32 - (double) _t27 * _t31 + 0.0) / _t78, _t3 * (float) ((double) _t34 * _t41 - (double) _t40 * _t36 + 0.0) / _t79, _t4 * (float) ((double) _t37 * _t41 - (double) _t39 * _t35 + 0.0) / _t79, _t5 * (float) ((double) _t37 * _t34 - (double) _t38 * _t33 + 0.0) / _t79, _t5 * (float) ((double) _t38 * _t40 - (double) _t39 * _t34 + 0.0) / _t79, _t2 * (float) ((double) _t28 * _t32 - (double) _t25 * _t30 + 0.0) / _t78, _t0 * (float) ((double) _t28 * _t26 - (double) _t24 * _t29 + 0.0) / _t78, _t1 * (float) ((double) _t29 * _t31 - (double) _t26 * _t30 + 0.0) / _t78);
    }

    /** Piece 3 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_2_mulAdd(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _other03, float _other13, float _other23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t24, float _t25, float _t26, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78, float _t78_inv, float _sp0, float _t79, float _t79_inv, float _sp1) {
        return invertProduct_degenerate_sffcca8a5_3_mulAdd(dest, destOffset, _self03, _self13, _self23, _other03, _other13, _other23, _t0, _t1, _t3, _t5, _t24, _t25, _t27, _t28, _t29, _t30, _t31, _t32, _t33, _t35, _t36, _t37, _t38, _t39, _t40, _t41, _t78_inv, _sp0, _t79_inv, _sp1, _t0 * (float) ((double) _t24 * _t27 - (double) _t25 * _t26 + 0.0) / _t78, _t3 * (float) ((double) _t33 * _t36 - (double) _t34 * _t35 + 0.0) / _t79, _t1 * (float) ((double) _t26 * _t32 - (double) _t27 * _t31 + 0.0) / _t78, _t3 * (float) ((double) _t34 * _t41 - (double) _t40 * _t36 + 0.0) / _t79, _t4 * (float) ((double) _t37 * _t41 - (double) _t39 * _t35 + 0.0) / _t79, _t5 * (float) ((double) _t37 * _t34 - (double) _t38 * _t33 + 0.0) / _t79, _t5 * (float) ((double) _t38 * _t40 - (double) _t39 * _t34 + 0.0) / _t79, _t2 * (float) ((double) _t28 * _t32 - (double) _t25 * _t30 + 0.0) / _t78, _t0 * (float) ((double) _t28 * _t26 - (double) _t24 * _t29 + 0.0) / _t78, _t1 * (float) ((double) _t29 * _t31 - (double) _t26 * _t30 + 0.0) / _t78);
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_3_fma(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _other03, float _other13, float _other23, float _t0, float _t1, float _t3, float _t5, float _t24, float _t25, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78_inv, float _sp0, float _t79_inv, float _sp1, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115) {
        float _t117 = -(_t3 * (float) ((double) _t33 * _t41 - (double) _t40 * _t35 + 0.0) * _t79_inv);
        float _t118 = -(_sp1 * (float) ((double) _t37 * _t36 - (double) _t38 * _t35 + 0.0));
        float _t119 = -(_sp1 * (float) ((double) _t38 * _t41 - (double) _t39 * _t36 + 0.0));
        float _t120 = -(_t5 * (float) ((double) _t37 * _t40 - (double) _t39 * _t33 + 0.0) * _t79_inv);
        return invertProduct_degenerate_sffcca8a5_4_fma(dest, destOffset, _t98, _t99, _t102, _t103, _t105, _t107, _t109, _t112, _t113, _t115, -(_sp0 * (float) ((double) _t24 * _t32 - (double) _t25 * _t31 + 0.0)), _t117, _t118, _t119, _t120, -(_t0 * (float) ((double) _t28 * _t27 - (double) _t25 * _t29 + 0.0) * _t78_inv), -(_t1 * (float) ((double) _t29 * _t32 - (double) _t27 * _t30 + 0.0) * _t78_inv), -(_sp0 * (float) ((double) _t28 * _t31 - (double) _t24 * _t30 + 0.0)), -java.lang.Math.fma(_self03, _t99, java.lang.Math.fma(_self13, _t118, java.lang.Math.fma(_self23, _t107, _other23))), -java.lang.Math.fma(_self03, _t103, java.lang.Math.fma(_self13, _t119, java.lang.Math.fma(_self23, _t109, _other03))), -java.lang.Math.fma(_self03, _t117, java.lang.Math.fma(_self13, _t105, java.lang.Math.fma(_self23, _t120, _other13))));
    }

    /** Piece 4 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_3_mulAdd(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _other03, float _other13, float _other23, float _t0, float _t1, float _t3, float _t5, float _t24, float _t25, float _t27, float _t28, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t39, float _t40, float _t41, float _t78_inv, float _sp0, float _t79_inv, float _sp1, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115) {
        float _t117 = -(_t3 * (float) ((double) _t33 * _t41 - (double) _t40 * _t35 + 0.0) * _t79_inv);
        float _t118 = -(_sp1 * (float) ((double) _t37 * _t36 - (double) _t38 * _t35 + 0.0));
        float _t119 = -(_sp1 * (float) ((double) _t38 * _t41 - (double) _t39 * _t36 + 0.0));
        float _t120 = -(_t5 * (float) ((double) _t37 * _t40 - (double) _t39 * _t33 + 0.0) * _t79_inv);
        return invertProduct_degenerate_sffcca8a5_4_mulAdd(dest, destOffset, _t98, _t99, _t102, _t103, _t105, _t107, _t109, _t112, _t113, _t115, -(_sp0 * (float) ((double) _t24 * _t32 - (double) _t25 * _t31 + 0.0)), _t117, _t118, _t119, _t120, -(_t0 * (float) ((double) _t28 * _t27 - (double) _t25 * _t29 + 0.0) * _t78_inv), -(_t1 * (float) ((double) _t29 * _t32 - (double) _t27 * _t30 + 0.0) * _t78_inv), -(_sp0 * (float) ((double) _t28 * _t31 - (double) _t24 * _t30 + 0.0)), -(_self03 * _t99 + (_self13 * _t118 + (_self23 * _t107 + _other23))), -(_self03 * _t103 + (_self13 * _t119 + (_self23 * _t109 + _other03))), -(_self03 * _t117 + (_self13 * _t105 + (_self23 * _t120 + _other13))));
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_4_fma(float[] dest, int destOffset, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115, float _t116, float _t117, float _t118, float _t119, float _t120, float _t121, float _t122, float _t123, float _t135, float _t136, float _t138) {
        dest[destOffset] = java.lang.Math.fma(_t98, _t99, java.lang.Math.fma(_t116, _t117, _t102 * _t103));
        dest[destOffset + 1] = java.lang.Math.fma(_t118, _t98, java.lang.Math.fma(_t116, _t105, _t119 * _t102));
        dest[destOffset + 2] = java.lang.Math.fma(_t98, _t107, java.lang.Math.fma(_t116, _t120, _t102 * _t109));
        dest[destOffset + 3] = java.lang.Math.fma(_t135, _t98, java.lang.Math.fma(_t136, _t102, _t138 * _t116));
        dest[destOffset + 4] = java.lang.Math.fma(_t121, _t99, java.lang.Math.fma(_t122, _t103, _t117 * _t112));
        dest[destOffset + 5] = java.lang.Math.fma(_t121, _t118, java.lang.Math.fma(_t122, _t119, _t112 * _t105));
        dest[destOffset + 6] = java.lang.Math.fma(_t121, _t107, java.lang.Math.fma(_t122, _t109, _t120 * _t112));
        dest[destOffset + 7] = java.lang.Math.fma(_t135, _t121, java.lang.Math.fma(_t136, _t122, _t138 * _t112));
        dest[destOffset + 8] = java.lang.Math.fma(_t113, _t99, java.lang.Math.fma(_t123, _t117, _t115 * _t103));
        dest[destOffset + 9] = java.lang.Math.fma(_t118, _t113, java.lang.Math.fma(_t123, _t105, _t119 * _t115));
        dest[destOffset + 10] = java.lang.Math.fma(_t113, _t107, java.lang.Math.fma(_t123, _t120, _t115 * _t109));
        dest[destOffset + 11] = java.lang.Math.fma(_t135, _t113, java.lang.Math.fma(_t136, _t115, _t138 * _t123));
        return dest;
    }

    /** Piece 5 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_degenerate_sffcca8a5_4_mulAdd(float[] dest, int destOffset, float _t98, float _t99, float _t102, float _t103, float _t105, float _t107, float _t109, float _t112, float _t113, float _t115, float _t116, float _t117, float _t118, float _t119, float _t120, float _t121, float _t122, float _t123, float _t135, float _t136, float _t138) {
        dest[destOffset] = _t98 * _t99 + (_t116 * _t117 + _t102 * _t103);
        dest[destOffset + 1] = _t118 * _t98 + (_t116 * _t105 + _t119 * _t102);
        dest[destOffset + 2] = _t98 * _t107 + (_t116 * _t120 + _t102 * _t109);
        dest[destOffset + 3] = _t135 * _t98 + (_t136 * _t102 + _t138 * _t116);
        dest[destOffset + 4] = _t121 * _t99 + (_t122 * _t103 + _t117 * _t112);
        dest[destOffset + 5] = _t121 * _t118 + (_t122 * _t119 + _t112 * _t105);
        dest[destOffset + 6] = _t121 * _t107 + (_t122 * _t109 + _t120 * _t112);
        dest[destOffset + 7] = _t135 * _t121 + (_t136 * _t122 + _t138 * _t112);
        dest[destOffset + 8] = _t113 * _t99 + (_t123 * _t117 + _t115 * _t103);
        dest[destOffset + 9] = _t118 * _t113 + (_t123 * _t105 + _t119 * _t115);
        dest[destOffset + 10] = _t113 * _t107 + (_t123 * _t120 + _t115 * _t109);
        dest[destOffset + 11] = _t135 * _t113 + (_t136 * _t115 + _t138 * _t123);
        return dest;
    }

    public static float[] normal_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _t0 = unitScale(_self00, _self01, _self02);
        float _t1 = unitScale(_self10, _self11, _self12);
        float _t2 = unitScale(_self20, _self21, _self22);
        float _t12 = _self11 * _t1;
        float _t13 = _self12 * _t1;
        float _t14 = _self21 * _t2;
        float _t15 = _self22 * _t2;
        float _t16 = _self00 * _t0;
        float _t17 = _self01 * _t0;
        float _t18 = _self02 * _t0;
        float _t19 = _self10 * _t1;
        float _t20 = _self20 * _t2;
        float _t21_inv = 1.0f / (float) detCold(_t16, _t17, _t18, _t19, _t12, _t13, _t20, _t14, _t15);
        float _sp0 = _t0 * _t21_inv;
        dest[destOffset] = _sp0 * (float) ((double) _t12 * _t15 - (double) _t13 * _t14 + 0.0);
        return normal_degenerate_s2861130b_1(dest, destOffset, _t12, _t13, _t14, _t15, _t16, _t17, _t18, _t19, _t20, _t2 * _t21_inv, _t1 * _t21_inv, _sp0);
    }

    /** Piece 2 of {@code normal_degenerate}, split to fit the inline budget; reached only through it. */
    private static float[] normal_degenerate_s2861130b_1(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _sp2, float _sp1, float _sp0) {
        dest[destOffset + 1] = -_sp1 * (float) ((double) _t17 * _t15 - (double) _t18 * _t14 + 0.0);
        dest[destOffset + 2] = _sp2 * (float) ((double) _t17 * _t13 - (double) _t18 * _t12 + 0.0);
        dest[destOffset + 3] = _sp0 * -(float) ((double) _t19 * _t15 - (double) _t13 * _t20 + 0.0);
        dest[destOffset + 4] = _sp1 * (float) ((double) _t16 * _t15 - (double) _t18 * _t20 + 0.0);
        dest[destOffset + 5] = _sp2 * -(float) ((double) _t16 * _t13 - (double) _t18 * _t19 + 0.0);
        dest[destOffset + 6] = _sp0 * (float) ((double) _t19 * _t14 - (double) _t12 * _t20 + 0.0);
        dest[destOffset + 7] = -_sp1 * (float) ((double) _t16 * _t14 - (double) _t17 * _t20 + 0.0);
        dest[destOffset + 8] = _sp2 * (float) ((double) _t16 * _t12 - (double) _t17 * _t19 + 0.0);
        return dest;
    }

    public static float[] toRigid_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_degenerate_fma(dest, destOffset, src, srcOffset);
        return toRigid_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toRigid_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toRigid_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        float _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t33 = _t30 * _t20;
        float _t34 = _t30 * _t18;
        float _t35 = _t30 * _t19;
        float _t36 = _t31 * _t17;
        float _t37 = _t31 * _t15;
        float _t38 = _t31 * _t16;
        float _t39 = _t32 * _t13;
        float _t40 = _t32 * _t14;
        float _t41 = _t32 * _t12;
        float _t42 = java.lang.Math.abs(_t34);
        float _t43 = java.lang.Math.abs(_t35);
        float _t44 = java.lang.Math.abs(_t37);
        float _t45 = java.lang.Math.abs(_t38);
        float _t46 = java.lang.Math.abs(_t41);
        float _t47 = java.lang.Math.abs(_t39);
        float _t81 = _t42 < _t43 ? -_t35 : _t34;
        float _t82 = _t44 < _t45 ? -_t38 : _t37;
        float _t83 = _t46 < _t47 ? -_t39 : _t41;
        float _t90 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, _t81 * _t81));
        float _t91 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t36, _t36, _t82 * _t82));
        float _t92 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t40, _t40, _t83 * _t83));
        float _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0f);
        float _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0f);
        float _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0f);
        float _t96 = _t91 * (_t44 < _t45 ? 0.0f : -_t36);
        float _t97 = _t90 * (_t42 < _t43 ? 0.0f : -_t33);
        float _t98 = _t92 * (_t46 < _t47 ? 0.0f : -_t40);
        float _t105 = _t91 * _t82;
        float _t106 = _t92 * _t83;
        float _t107 = _t90 * _t81;
        float _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t156 = 0.0f;
                    _t158 = 1.0f;
                    _t161 = 0.0f;
                    _t157 = 0.0f;
                    _t159 = 0.0f;
                    _t162 = 1.0f;
                    _t160 = 0.0f;
                    _t163 = 0.0f;
                    _t164 = 1.0f;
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
                if (_t29 <= 0.0f) {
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
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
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
                if (_t29 <= 0.0f) {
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
        float _t170 = _t161 - _t157;
        float _t172 = _t161 + _t157;
        float _t182, _t183, _t184;
        if (java.lang.Math.fma(java.lang.Math.fma(_t156, _t157, -(_t158 * _t159)), _t160, java.lang.Math.fma(java.lang.Math.fma(_t161, _t159, -(_t156 * _t162)), _t163, java.lang.Math.fma(_t158, _t162, -(_t161 * _t157)) * _t164)) < 0.0f) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        float _t187 = _t183 + _t156;
        float _t188 = _t184 + _t159;
        float _t189 = _t159 - _t184;
        float _t190 = _t183 - _t156;
        float _t194 = _t182 + _t158 + _t162;
        float _t195 = 1.0f + _t194;
        float _t196 = 1.0f + _t182 - _t158 - _t162;
        float _t197 = 1.0f + _t158 - _t182 - _t162;
        float _t198 = 1.0f + _t162 - _t182 - _t158;
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t195);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t197);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t198);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t196);
        if (_t194 > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t170;
            dest[destOffset + 4] = _sp0 * _t189;
            dest[destOffset + 5] = _sp0 * _t190;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t196);
                dest[destOffset + 4] = _sp3 * _t187;
                dest[destOffset + 5] = _sp3 * _t188;
                dest[destOffset + 6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dest[destOffset + 3] = _sp1 * _t187;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t197);
                    dest[destOffset + 5] = _sp1 * _t172;
                    dest[destOffset + 6] = _sp1 * _t189;
                } else {
                    dest[destOffset + 3] = _sp2 * _t188;
                    dest[destOffset + 4] = _sp2 * _t172;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t198);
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
    private static float[] toRigid_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        float _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t33 = _t30 * _t20;
        float _t34 = _t30 * _t18;
        float _t35 = _t30 * _t19;
        float _t36 = _t31 * _t17;
        float _t37 = _t31 * _t15;
        float _t38 = _t31 * _t16;
        float _t39 = _t32 * _t13;
        float _t40 = _t32 * _t14;
        float _t41 = _t32 * _t12;
        float _t42 = java.lang.Math.abs(_t34);
        float _t43 = java.lang.Math.abs(_t35);
        float _t44 = java.lang.Math.abs(_t37);
        float _t45 = java.lang.Math.abs(_t38);
        float _t46 = java.lang.Math.abs(_t41);
        float _t47 = java.lang.Math.abs(_t39);
        float _t81 = _t42 < _t43 ? -_t35 : _t34;
        float _t82 = _t44 < _t45 ? -_t38 : _t37;
        float _t83 = _t46 < _t47 ? -_t39 : _t41;
        float _t90 = 1.0f / (float) java.lang.Math.sqrt(_t33 * _t33 + _t81 * _t81);
        float _t91 = 1.0f / (float) java.lang.Math.sqrt(_t36 * _t36 + _t82 * _t82);
        float _t92 = 1.0f / (float) java.lang.Math.sqrt(_t40 * _t40 + _t83 * _t83);
        float _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0f);
        float _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0f);
        float _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0f);
        float _t96 = _t91 * (_t44 < _t45 ? 0.0f : -_t36);
        float _t97 = _t90 * (_t42 < _t43 ? 0.0f : -_t33);
        float _t98 = _t92 * (_t46 < _t47 ? 0.0f : -_t40);
        float _t105 = _t91 * _t82;
        float _t106 = _t92 * _t83;
        float _t107 = _t90 * _t81;
        float _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t156 = 0.0f;
                    _t158 = 1.0f;
                    _t161 = 0.0f;
                    _t157 = 0.0f;
                    _t159 = 0.0f;
                    _t162 = 1.0f;
                    _t160 = 0.0f;
                    _t163 = 0.0f;
                    _t164 = 1.0f;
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
                if (_t29 <= 0.0f) {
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
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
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
                if (_t29 <= 0.0f) {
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
        float _t170 = _t161 - _t157;
        float _t172 = _t161 + _t157;
        float _t182, _t183, _t184;
        if ((_t156 * _t157 - _t158 * _t159) * _t160 + ((_t161 * _t159 - _t156 * _t162) * _t163 + (_t158 * _t162 - _t161 * _t157) * _t164) < 0.0f) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        float _t187 = _t183 + _t156;
        float _t188 = _t184 + _t159;
        float _t189 = _t159 - _t184;
        float _t190 = _t183 - _t156;
        float _t194 = _t182 + _t158 + _t162;
        float _t195 = 1.0f + _t194;
        float _t196 = 1.0f + _t182 - _t158 - _t162;
        float _t197 = 1.0f + _t158 - _t182 - _t162;
        float _t198 = 1.0f + _t162 - _t182 - _t158;
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t195);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t197);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t198);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t196);
        if (_t194 > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t170;
            dest[destOffset + 4] = _sp0 * _t189;
            dest[destOffset + 5] = _sp0 * _t190;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t196);
                dest[destOffset + 4] = _sp3 * _t187;
                dest[destOffset + 5] = _sp3 * _t188;
                dest[destOffset + 6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dest[destOffset + 3] = _sp1 * _t187;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t197);
                    dest[destOffset + 5] = _sp1 * _t172;
                    dest[destOffset + 6] = _sp1 * _t189;
                } else {
                    dest[destOffset + 3] = _sp2 * _t188;
                    dest[destOffset + 4] = _sp2 * _t172;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t198);
                    dest[destOffset + 6] = _sp2 * _t190;
                }
            }
        }
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        return dest;
    }

    public static float[] toTransform_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_degenerate_fma(dest, destOffset, src, srcOffset);
        return toTransform_degenerate_mulAdd(dest, destOffset, src, srcOffset);
    }

    /** {@code toTransform_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toTransform_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        float _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        float _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t35 = _t30 * _t20;
        float _t36 = _t30 * _t18;
        float _t37 = _t30 * _t19;
        float _t38 = _t31 * _t17;
        float _t39 = _t31 * _t15;
        float _t40 = _t31 * _t16;
        float _t41 = _t32 * _t13;
        float _t42 = _t32 * _t14;
        float _t43 = _t32 * _t12;
        float _t44 = java.lang.Math.abs(_t36);
        float _t45 = java.lang.Math.abs(_t37);
        float _t46 = java.lang.Math.abs(_t39);
        float _t47 = java.lang.Math.abs(_t40);
        float _t48 = java.lang.Math.abs(_t43);
        float _t49 = java.lang.Math.abs(_t41);
        float _t50 = _t29 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t29) / _t2;
        float _t84 = _t44 < _t45 ? -_t37 : _t36;
        float _t85 = _t46 < _t47 ? -_t40 : _t39;
        float _t86 = _t48 < _t49 ? -_t41 : _t43;
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, _t84 * _t84));
        float _t94 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t38, _t38, _t85 * _t85));
        float _t95 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t86 * _t86));
        float _t96 = _t93 * (_t44 < _t45 ? _t35 : 0.0f);
        float _t97 = _t94 * (_t46 < _t47 ? _t38 : 0.0f);
        float _t98 = _t95 * (_t48 < _t49 ? _t42 : 0.0f);
        float _t99 = _t94 * (_t46 < _t47 ? 0.0f : -_t38);
        float _t100 = _t93 * (_t44 < _t45 ? 0.0f : -_t35);
        float _t101 = _t95 * (_t48 < _t49 ? 0.0f : -_t42);
        float _t108 = _t94 * _t85;
        float _t109 = _t95 * _t86;
        float _t110 = _t93 * _t84;
        float _t159, _t161, _t164, _t160, _t162, _t165, _t163, _t166, _t167;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t159 = 0.0f;
                    _t161 = 1.0f;
                    _t164 = 0.0f;
                    _t160 = 0.0f;
                    _t162 = 0.0f;
                    _t165 = 1.0f;
                    _t163 = 0.0f;
                    _t166 = 0.0f;
                    _t167 = 1.0f;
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
                if (_t29 <= 0.0f) {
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
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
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
                if (_t29 <= 0.0f) {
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
        float _t173 = _t164 - _t160;
        float _t174 = Math.max(_t161, _t165);
        float _t175 = _t164 + _t160;
        float _t184 = java.lang.Math.fma(java.lang.Math.fma(_t159, _t160, -(_t161 * _t162)), _t163, java.lang.Math.fma(java.lang.Math.fma(_t164, _t162, -(_t159 * _t165)), _t166, java.lang.Math.fma(_t161, _t165, -(_t164 * _t160)) * _t167));
        float _t185, _t186, _t187;
        if (_t184 < 0.0f) {
            _t185 = -_t167;
            _t186 = -_t166;
            _t187 = -_t163;
        } else {
            _t185 = _t167;
            _t186 = _t166;
            _t187 = _t163;
        }
        float _t190 = _t186 + _t159;
        float _t191 = _t187 + _t162;
        float _t192 = _t162 - _t187;
        float _t193 = _t186 - _t159;
        float _t197 = _t185 + _t161 + _t165;
        float _t198 = 1.0f + _t197;
        float _t199 = 1.0f + _t185 - _t161 - _t165;
        float _t200 = 1.0f + _t161 - _t185 - _t165;
        float _t201 = 1.0f + _t165 - _t185 - _t161;
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t198);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t200);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t201);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t199);
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dest[destOffset + 4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dest[destOffset + 5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dest[destOffset + 6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dest[destOffset + 7] = _t184 < 0.0f ? -_t50 : _t50;
        dest[destOffset + 8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    /** {@code toTransform_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toTransform_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0 = unitScale(_self01, _self11, _self21);
        float _t1 = unitScale(_self02, _self12, _self22);
        float _t2 = unitScale(_self00, _self10, _self20);
        float _t12 = _self21 * _t0;
        float _t13 = _self01 * _t0;
        float _t14 = _self11 * _t0;
        float _t15 = _self22 * _t1;
        float _t16 = _self02 * _t1;
        float _t17 = _self12 * _t1;
        float _t18 = _self20 * _t2;
        float _t19 = _self00 * _t2;
        float _t20 = _self10 * _t2;
        float _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        float _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        float _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t30 = 1.0f / (float) java.lang.Math.sqrt(_t29);
        float _t31 = 1.0f / (float) java.lang.Math.sqrt(_t28);
        float _t32 = 1.0f / (float) java.lang.Math.sqrt(_t27);
        float _t35 = _t30 * _t20;
        float _t36 = _t30 * _t18;
        float _t37 = _t30 * _t19;
        float _t38 = _t31 * _t17;
        float _t39 = _t31 * _t15;
        float _t40 = _t31 * _t16;
        float _t41 = _t32 * _t13;
        float _t42 = _t32 * _t14;
        float _t43 = _t32 * _t12;
        float _t44 = java.lang.Math.abs(_t36);
        float _t45 = java.lang.Math.abs(_t37);
        float _t46 = java.lang.Math.abs(_t39);
        float _t47 = java.lang.Math.abs(_t40);
        float _t48 = java.lang.Math.abs(_t43);
        float _t49 = java.lang.Math.abs(_t41);
        float _t50 = _t29 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t29) / _t2;
        float _t84 = _t44 < _t45 ? -_t37 : _t36;
        float _t85 = _t46 < _t47 ? -_t40 : _t39;
        float _t86 = _t48 < _t49 ? -_t41 : _t43;
        float _t93 = 1.0f / (float) java.lang.Math.sqrt(_t35 * _t35 + _t84 * _t84);
        float _t94 = 1.0f / (float) java.lang.Math.sqrt(_t38 * _t38 + _t85 * _t85);
        float _t95 = 1.0f / (float) java.lang.Math.sqrt(_t42 * _t42 + _t86 * _t86);
        float _t96 = _t93 * (_t44 < _t45 ? _t35 : 0.0f);
        float _t97 = _t94 * (_t46 < _t47 ? _t38 : 0.0f);
        float _t98 = _t95 * (_t48 < _t49 ? _t42 : 0.0f);
        float _t99 = _t94 * (_t46 < _t47 ? 0.0f : -_t38);
        float _t100 = _t93 * (_t44 < _t45 ? 0.0f : -_t35);
        float _t101 = _t95 * (_t48 < _t49 ? 0.0f : -_t42);
        float _t108 = _t94 * _t85;
        float _t109 = _t95 * _t86;
        float _t110 = _t93 * _t84;
        float _t159, _t161, _t164, _t160, _t162, _t165, _t163, _t166, _t167;
        if (_t27 <= 0.0f) {
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
                    _t159 = 0.0f;
                    _t161 = 1.0f;
                    _t164 = 0.0f;
                    _t160 = 0.0f;
                    _t162 = 0.0f;
                    _t165 = 1.0f;
                    _t163 = 0.0f;
                    _t166 = 0.0f;
                    _t167 = 1.0f;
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
                if (_t29 <= 0.0f) {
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
            if (_t28 <= 0.0f) {
                if (_t29 <= 0.0f) {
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
                if (_t29 <= 0.0f) {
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
        float _t173 = _t164 - _t160;
        float _t174 = Math.max(_t161, _t165);
        float _t175 = _t164 + _t160;
        float _t184 = (_t159 * _t160 - _t161 * _t162) * _t163 + ((_t164 * _t162 - _t159 * _t165) * _t166 + (_t161 * _t165 - _t164 * _t160) * _t167);
        float _t185, _t186, _t187;
        if (_t184 < 0.0f) {
            _t185 = -_t167;
            _t186 = -_t166;
            _t187 = -_t163;
        } else {
            _t185 = _t167;
            _t186 = _t166;
            _t187 = _t163;
        }
        float _t190 = _t186 + _t159;
        float _t191 = _t187 + _t162;
        float _t192 = _t162 - _t187;
        float _t193 = _t186 - _t159;
        float _t197 = _t185 + _t161 + _t165;
        float _t198 = 1.0f + _t197;
        float _t199 = 1.0f + _t185 - _t161 - _t165;
        float _t200 = 1.0f + _t161 - _t185 - _t165;
        float _t201 = 1.0f + _t165 - _t185 - _t161;
        float _sp0 = 0.5f / (float) java.lang.Math.sqrt(_t198);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t200);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t201);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t199);
        dest[destOffset] = _self03;
        dest[destOffset + 1] = _self13;
        dest[destOffset + 2] = _self23;
        dest[destOffset + 3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dest[destOffset + 4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dest[destOffset + 5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dest[destOffset + 6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dest[destOffset + 7] = _t184 < 0.0f ? -_t50 : _t50;
        dest[destOffset + 8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dest[destOffset + 9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_fma(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        float _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        float _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        float _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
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
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_s9859a898_1_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        float _t35 = _t13 * _t27 - _t14 * _t28;
        float _t36 = _t14 * _t26 - _t12 * _t27;
        float _t37 = _t12 * _t28 - _t13 * _t26;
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

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self23 = src[srcOffset + 11];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21, _t22, _t23, lookAlong_rh_sb1cf8892_1_fma(upX, upY, upZ, _t21, _t22, _t23));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self23 = src[srcOffset + 11];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21, _t22, _t23, lookAlong_rh_sb1cf8892_1_mulAdd(upX, upY, upZ, _t21, _t22, _t23));
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float lookAlong_rh_sb1cf8892_1_fma(float upX, float upY, float upZ, float _t21, float _t22, float _t23) {
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float lookAlong_rh_sb1cf8892_1_mulAdd(float upX, float upY, float upZ, float _t21, float _t22, float _t23) {
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
    }

    /**
     * Part 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_fma(float[] dest, int destOffset, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t28) {
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t16, _t30, -(_t17 * _t31));
        float _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        float _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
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
     * Part 2 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_sb1cf8892_2_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t28) {
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t16 * _t30 - _t17 * _t31;
        float _t39 = _t15 * _t31 - _t16 * _t29;
        float _t40 = _t17 * _t29 - _t15 * _t30;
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

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        return lookAlong_lh_seca95b12_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20)));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        return lookAlong_lh_seca95b12_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, _t19 * _t19 + (_t18 * _t18 + _t20 * _t20));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t18, float _t19, float _t20, float _t23) {
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        float _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        float _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37));
        dest[destOffset + 7] = _self13;
        return lookAlong_lh_seca95b12_2_fma(dest, destOffset, _self20, _self21, _self22, _self23, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t36, _t37);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_seca95b12_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t18, float _t19, float _t20, float _t23) {
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = _t13 * _t27 - _t14 * _t28;
        float _t36 = _t14 * _t26 - _t12 * _t27;
        float _t37 = _t12 * _t28 - _t13 * _t26;
        dest[destOffset] = _self02 * _t12 + (_self00 * _t26 + _self01 * _t35);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t28 + _self01 * _t36);
        dest[destOffset + 2] = _self02 * _t14 + (_self00 * _t27 + _self01 * _t37);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t12 + (_self10 * _t26 + _self11 * _t35);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t28 + _self11 * _t36);
        dest[destOffset + 6] = _self12 * _t14 + (_self10 * _t27 + _self11 * _t37);
        dest[destOffset + 7] = _self13;
        return lookAlong_lh_seca95b12_2_mulAdd(dest, destOffset, _self20, _self21, _self22, _self23, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t36, _t37);
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_fma(float[] dest, int destOffset, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28, float _t35, float _t36, float _t37) {
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t26, _self21 * _t35));
        dest[destOffset + 9] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t28, _self21 * _t36));
        dest[destOffset + 10] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t27, _self21 * _t37));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_lh_seca95b12_2_mulAdd(float[] dest, int destOffset, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28, float _t35, float _t36, float _t37) {
        dest[destOffset + 8] = _self22 * _t12 + (_self20 * _t26 + _self21 * _t35);
        dest[destOffset + 9] = _self22 * _t13 + (_self20 * _t28 + _self21 * _t36);
        dest[destOffset + 10] = _self22 * _t14 + (_self20 * _t27 + _self21 * _t37);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        return lookAlong_rh_s79d54354_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        return lookAlong_rh_s79d54354_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23) {
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t16, _t30, -(_t17 * _t31));
        float _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        float _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest[destOffset] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t15, _t16, _t17, _t29, _t30, _t31, _t38, _t39, _t40);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s79d54354_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23) {
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t16 * _t30 - _t17 * _t31;
        float _t39 = _t15 * _t31 - _t16 * _t29;
        float _t40 = _t17 * _t29 - _t15 * _t30;
        dest[destOffset] = _t0 * _t15 + (_self00 * _t29 + _self01 * _t38);
        dest[destOffset + 1] = _t0 * _t17 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 2] = _t0 * _t16 + (_self00 * _t31 + _self01 * _t40);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t15 + (_self10 * _t29 + _self11 * _t38);
        dest[destOffset + 5] = _t1 * _t17 + (_self10 * _t30 + _self11 * _t39);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t15, _t16, _t17, _t29, _t30, _t31, _t38, _t39, _t40);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_fma(float[] dest, int destOffset, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38, float _t39, float _t40) {
        dest[destOffset + 6] = java.lang.Math.fma(_t1, _t16, java.lang.Math.fma(_self10, _t31, _self11 * _t40));
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t15, java.lang.Math.fma(_self20, _t29, _self21 * _t38));
        dest[destOffset + 9] = java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_self20, _t30, _self21 * _t39));
        dest[destOffset + 10] = java.lang.Math.fma(_t2, _t16, java.lang.Math.fma(_self20, _t31, _self21 * _t40));
        dest[destOffset + 11] = _self23;
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static float[] lookAlong_rh_s79d54354_2_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38, float _t39, float _t40) {
        dest[destOffset + 6] = _t1 * _t16 + (_self10 * _t31 + _self11 * _t40);
        dest[destOffset + 7] = _self13;
        dest[destOffset + 8] = _t2 * _t15 + (_self20 * _t29 + _self21 * _t38);
        dest[destOffset + 9] = _t2 * _t17 + (_self20 * _t30 + _self21 * _t39);
        dest[destOffset + 10] = _t2 * _t16 + (_self20 * _t31 + _self21 * _t40);
        dest[destOffset + 11] = _self23;
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return lookAlong_lh_s9859a898_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return lookAlong_lh_s9859a898_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self23 = src[srcOffset + 11];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        return lookAlong_rh_sb1cf8892_2_fma(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21, _t22, _t23, lookAlong_rh_s193180e_1_fma(upX, upY, upZ, epsilon, _t21, _t22, _t23));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self23 = src[srcOffset + 11];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        return lookAlong_rh_sb1cf8892_2_mulAdd(dest, destOffset, _self00, _self01, _self03, _self10, _self11, _self13, _self20, _self21, _self23, -_self02, -_self12, -_self22, dirX * _t14, dirZ * _t14, dirY * _t14, _t21, _t22, _t23, lookAlong_rh_s193180e_1_mulAdd(upX, upY, upZ, epsilon, _t21, _t22, _t23));
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float lookAlong_rh_s193180e_1_fma(float upX, float upY, float upZ, float epsilon, float _t21, float _t22, float _t23) {
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        return _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float lookAlong_rh_s193180e_1_mulAdd(float upX, float upY, float upZ, float epsilon, float _t21, float _t22, float _t23) {
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        return _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        return lookAlong_lh_s19a36b8e_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20)));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        return lookAlong_lh_s19a36b8e_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], _dirx * _t11, _diry * _t11, _dirz * _t11, _t18, _t19, _t20, _t19 * _t19 + (_t18 * _t18 + _t20 * _t20));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t18, float _t19, float _t20, float _t23) {
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = java.lang.Math.fma(_t13, _t27, -(_t14 * _t28));
        float _t36 = java.lang.Math.fma(_t14, _t26, -(_t12 * _t27));
        float _t37 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t26, _self01 * _t35));
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t28, _self01 * _t36));
        dest[destOffset + 2] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t27, _self01 * _t37));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t26, _self11 * _t35));
        dest[destOffset + 5] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t28, _self11 * _t36));
        dest[destOffset + 6] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t27, _self11 * _t37));
        dest[destOffset + 7] = _self13;
        return lookAlong_lh_seca95b12_2_fma(dest, destOffset, _self20, _self21, _self22, _self23, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t36, _t37);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_lh_s19a36b8e_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t12, float _t13, float _t14, float _t18, float _t19, float _t20, float _t23) {
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = _t13 * _t27 - _t14 * _t28;
        float _t36 = _t14 * _t26 - _t12 * _t27;
        float _t37 = _t12 * _t28 - _t13 * _t26;
        dest[destOffset] = _self02 * _t12 + (_self00 * _t26 + _self01 * _t35);
        dest[destOffset + 1] = _self02 * _t13 + (_self00 * _t28 + _self01 * _t36);
        dest[destOffset + 2] = _self02 * _t14 + (_self00 * _t27 + _self01 * _t37);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _self12 * _t12 + (_self10 * _t26 + _self11 * _t35);
        dest[destOffset + 5] = _self12 * _t13 + (_self10 * _t28 + _self11 * _t36);
        dest[destOffset + 6] = _self12 * _t14 + (_self10 * _t27 + _self11 * _t37);
        dest[destOffset + 7] = _self13;
        return lookAlong_lh_seca95b12_2_mulAdd(dest, destOffset, _self20, _self21, _self22, _self23, _t12, _t13, _t14, _t26, _t27, _t28, _t35, _t36, _t37);
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        return lookAlong_rh_s67750d98_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        return lookAlong_rh_s67750d98_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_self12, -_self22, _dirx * _t14, _dirz * _t14, _diry * _t14, (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14, (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14, (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23) {
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t16, _t30, -(_t17 * _t31));
        float _t39 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t29));
        float _t40 = java.lang.Math.fma(_t17, _t29, -(_t15 * _t30));
        dest[destOffset] = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_self00, _t29, _self01 * _t38));
        dest[destOffset + 1] = java.lang.Math.fma(_t0, _t17, java.lang.Math.fma(_self00, _t30, _self01 * _t39));
        dest[destOffset + 2] = java.lang.Math.fma(_t0, _t16, java.lang.Math.fma(_self00, _t31, _self01 * _t40));
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = java.lang.Math.fma(_t1, _t15, java.lang.Math.fma(_self10, _t29, _self11 * _t38));
        dest[destOffset + 5] = java.lang.Math.fma(_t1, _t17, java.lang.Math.fma(_self10, _t30, _self11 * _t39));
        return lookAlong_rh_s79d54354_2_fma(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t15, _t16, _t17, _t29, _t30, _t31, _t38, _t39, _t40);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAlong_rh_s67750d98_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23) {
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t16 * _t30 - _t17 * _t31;
        float _t39 = _t15 * _t31 - _t16 * _t29;
        float _t40 = _t17 * _t29 - _t15 * _t30;
        dest[destOffset] = _t0 * _t15 + (_self00 * _t29 + _self01 * _t38);
        dest[destOffset + 1] = _t0 * _t17 + (_self00 * _t30 + _self01 * _t39);
        dest[destOffset + 2] = _t0 * _t16 + (_self00 * _t31 + _self01 * _t40);
        dest[destOffset + 3] = _self03;
        dest[destOffset + 4] = _t1 * _t15 + (_self10 * _t29 + _self11 * _t38);
        dest[destOffset + 5] = _t1 * _t17 + (_self10 * _t30 + _self11 * _t39);
        return lookAlong_rh_s79d54354_2_mulAdd(dest, destOffset, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t15, _t16, _t17, _t29, _t30, _t31, _t38, _t39, _t40);
    }

    public static float[] lookAt_lh(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        float _t3 = centerX - eyeX;
        float _t4 = centerZ - eyeZ;
        float _t5 = centerY - eyeY;
        float _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        float _t24 = (float) ((double) upY * _t4 - (double) upZ * _t5 + 0.0) * _t17;
        float _t25 = (float) ((double) upX * _t5 - (double) upY * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) upZ * _t3 - (double) upX * _t4 + 0.0) * _t17;
        return lookAt_lh_s4f06fa92_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26)));
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        float _t3 = centerX - eyeX;
        float _t4 = centerZ - eyeZ;
        float _t5 = centerY - eyeY;
        float _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        float _t24 = (float) ((double) upY * _t4 - (double) upZ * _t5 + 0.0) * _t17;
        float _t25 = (float) ((double) upX * _t5 - (double) upY * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) upZ * _t3 - (double) upX * _t4 + 0.0) * _t17;
        return lookAt_lh_s4f06fa92_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, _t25 * _t25 + (_t24 * _t24 + _t26 * _t26));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_s4f06fa92_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t24, float _t25, float _t26, float _t29) {
        float _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        float _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        float _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        float _t62 = java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41));
        dest[destOffset] = _t62;
        return lookAt_lh_s4f06fa92_2_fma(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)), java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41)), java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42)), java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_s4f06fa92_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t24, float _t25, float _t26, float _t29) {
        float _t31 = _t29 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = _t19 * _t33 - _t20 * _t34;
        float _t42 = _t20 * _t32 - _t18 * _t33;
        float _t43 = _t18 * _t34 - _t19 * _t32;
        float _t62 = _self02 * _t18 + (_self00 * _t32 + _self01 * _t41);
        dest[destOffset] = _t62;
        return lookAt_lh_s4f06fa92_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43), _self22 * _t18 + (_self20 * _t32 + _self21 * _t41), _self22 * _t19 + (_self20 * _t34 + _self21 * _t42), _self22 * _t20 + (_self20 * _t33 + _self21 * _t43));
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 3 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static float[] lookAt_lh_s4f06fa92_2_fma(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _t0, float _t1, float _t2, float _t62, float _t63, float _t64, float _t65, float _t66, float _t67, float _t68, float _t69, float _t70) {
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
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 3 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static float[] lookAt_lh_s4f06fa92_2_mulAdd(float[] dest, int destOffset, float _self03, float _self13, float _self23, float _t0, float _t1, float _t2, float _t62, float _t63, float _t64, float _t65, float _t66, float _t67, float _t68, float _t69, float _t70) {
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

    public static float[] lookAt_rh(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = centerX - eyeX;
        float _t7 = centerZ - eyeZ;
        float _t8 = centerY - eyeY;
        float _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        float _t27 = (float) ((double) _t8 * upZ - (double) _t7 * upY + 0.0) * _t20;
        float _t28 = (float) ((double) _t6 * upY - (double) _t8 * upX + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * upX - (double) _t6 * upZ + 0.0) * _t20;
        return lookAt_rh_s943596e4_1_fma(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29)));
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = centerX - eyeX;
        float _t7 = centerZ - eyeZ;
        float _t8 = centerY - eyeY;
        float _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        float _t27 = (float) ((double) _t8 * upZ - (double) _t7 * upY + 0.0) * _t20;
        float _t28 = (float) ((double) _t6 * upY - (double) _t8 * upX + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * upX - (double) _t6 * upZ + 0.0) * _t20;
        return lookAt_rh_s943596e4_1_mulAdd(dest, destOffset, upX, upY, upZ, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, _t27, _t28, _t29, _t28 * _t28 + (_t27 * _t27 + _t29 * _t29));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s943596e4_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t27, float _t28, float _t29, float _t32) {
        float _t34 = _t32 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        float _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        float _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        float _t65 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44));
        dest[destOffset] = _t65;
        return lookAt_lh_s4f06fa92_2_fma(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, _t65, java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)), java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46)), java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44)), java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45)), java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s943596e4_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t27, float _t28, float _t29, float _t32) {
        float _t34 = _t32 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = _t22 * _t36 - _t23 * _t37;
        float _t45 = _t21 * _t37 - _t22 * _t35;
        float _t46 = _t23 * _t35 - _t21 * _t36;
        float _t65 = _t0 * _t21 + (_self00 * _t35 + _self01 * _t44);
        dest[destOffset] = _t65;
        return lookAt_lh_s4f06fa92_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t1, _t2, _t3, _t65, _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45), _t4 * _t22 + (_self10 * _t37 + _self11 * _t46), _t5 * _t21 + (_self20 * _t35 + _self21 * _t44), _t5 * _t23 + (_self20 * _t36 + _self21 * _t45), _t5 * _t22 + (_self20 * _t37 + _self21 * _t46));
    }

    public static float[] lookAt_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t3 = center[centerOffset] - _eyex;
        float _t4 = center[centerOffset + 2] - _eyez;
        float _t5 = center[centerOffset + 1] - _eyey;
        float _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        return lookAt_lh_s8ed8f70_1_fma(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t5, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, (float) ((double) _upy * _t4 - (double) _upz * _t5 + 0.0) * _t17);
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t3 = center[centerOffset] - _eyex;
        float _t4 = center[centerOffset + 2] - _eyez;
        float _t5 = center[centerOffset + 1] - _eyey;
        float _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        return lookAt_lh_s8ed8f70_1_mulAdd(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t5, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, (float) ((double) _upy * _t4 - (double) _upz * _t5 + 0.0) * _t17);
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_s8ed8f70_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t17, float _t18, float _t19, float _t20, float _t24) {
        float _t25 = (float) ((double) _upx * _t5 - (double) _upy * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) _upz * _t3 - (double) _upx * _t4 + 0.0) * _t17;
        float _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        float _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        float _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        float _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        return lookAt_lh_s8ed8f70_2_fma(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41)), java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_s8ed8f70_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t17, float _t18, float _t19, float _t20, float _t24) {
        float _t25 = (float) ((double) _upx * _t5 - (double) _upy * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) _upz * _t3 - (double) _upx * _t4 + 0.0) * _t17;
        float _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        float _t31 = _t29 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = _t19 * _t33 - _t20 * _t34;
        float _t42 = _t20 * _t32 - _t18 * _t33;
        float _t43 = _t18 * _t34 - _t19 * _t32;
        return lookAt_lh_s8ed8f70_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, _self02 * _t18 + (_self00 * _t32 + _self01 * _t41), _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41));
    }

    /**
     * Piece 3 of {@code lookAt_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAt}; reached only through it.
     */
    private static float[] lookAt_lh_s8ed8f70_2_fma(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t32, float _t33, float _t34, float _t41, float _t42, float _t43, float _t62, float _t63, float _t64, float _t65) {
        float _t66 = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42));
        float _t67 = java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43));
        float _t68 = java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41));
        float _t69 = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42));
        float _t70 = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43));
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
    private static float[] lookAt_lh_s8ed8f70_2_mulAdd(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t32, float _t33, float _t34, float _t41, float _t42, float _t43, float _t62, float _t63, float _t64, float _t65) {
        float _t66 = _self12 * _t19 + (_self10 * _t34 + _self11 * _t42);
        float _t67 = _self12 * _t20 + (_self10 * _t33 + _self11 * _t43);
        float _t68 = _self22 * _t18 + (_self20 * _t32 + _self21 * _t41);
        float _t69 = _self22 * _t19 + (_self20 * _t34 + _self21 * _t42);
        float _t70 = _self22 * _t20 + (_self20 * _t33 + _self21 * _t43);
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

    public static float[] lookAt_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = center[centerOffset] - _eyex;
        float _t7 = center[centerOffset + 2] - _eyez;
        float _t8 = center[centerOffset + 1] - _eyey;
        float _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s6349a11a_1_fma(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, (float) ((double) _t8 * _upz - (double) _t7 * _upy + 0.0) * _t20);
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = center[centerOffset] - _eyex;
        float _t7 = center[centerOffset + 2] - _eyez;
        float _t8 = center[centerOffset + 1] - _eyey;
        float _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s6349a11a_1_mulAdd(dest, destOffset, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20, (float) ((double) _t8 * _upz - (double) _t7 * _upy + 0.0) * _t20);
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s6349a11a_1_fma(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t20, float _t21, float _t22, float _t23, float _t27) {
        float _t28 = (float) ((double) _t6 * _upy - (double) _t8 * _upx + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * _upx - (double) _t6 * _upz + 0.0) * _t20;
        float _t32 = java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29));
        float _t34 = _t32 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        float _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        float _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_rh_s6349a11a_2_fma(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s6349a11a_1_mulAdd(float[] dest, int destOffset, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t20, float _t21, float _t22, float _t23, float _t27) {
        float _t28 = (float) ((double) _t6 * _upy - (double) _t8 * _upx + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * _upx - (double) _t6 * _upz + 0.0) * _t20;
        float _t32 = _t28 * _t28 + (_t27 * _t27 + _t29 * _t29);
        float _t34 = _t32 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = _t22 * _t36 - _t23 * _t37;
        float _t45 = _t21 * _t37 - _t22 * _t35;
        float _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_rh_s6349a11a_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44));
    }

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s6349a11a_2_fma(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t35, float _t36, float _t37, float _t44, float _t45, float _t46, float _t65, float _t66, float _t67, float _t68) {
        float _t69 = java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45));
        float _t70 = java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        float _t71 = java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44));
        float _t72 = java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45));
        float _t73 = java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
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

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s6349a11a_2_mulAdd(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t35, float _t36, float _t37, float _t44, float _t45, float _t46, float _t65, float _t66, float _t67, float _t68) {
        float _t69 = _t4 * _t23 + (_self10 * _t36 + _self11 * _t45);
        float _t70 = _t4 * _t22 + (_self10 * _t37 + _self11 * _t46);
        float _t71 = _t5 * _t21 + (_self20 * _t35 + _self21 * _t44);
        float _t72 = _t5 * _t23 + (_self20 * _t36 + _self21 * _t45);
        float _t73 = _t5 * _t22 + (_self20 * _t37 + _self21 * _t46);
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

    public static float[] lookAt_lh(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        float _t3 = centerX - eyeX;
        float _t4 = centerZ - eyeZ;
        float _t5 = centerY - eyeY;
        float _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        float _t24 = (float) ((double) upY * _t4 - (double) upZ * _t5 + 0.0) * _t17;
        float _t25 = (float) ((double) upX * _t5 - (double) upY * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) upZ * _t3 - (double) upX * _t4 + 0.0) * _t17;
        return lookAt_lh_sf3fa9e0e_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26)));
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        float _t3 = centerX - eyeX;
        float _t4 = centerZ - eyeZ;
        float _t5 = centerY - eyeY;
        float _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        float _t24 = (float) ((double) upY * _t4 - (double) upZ * _t5 + 0.0) * _t17;
        float _t25 = (float) ((double) upX * _t5 - (double) upY * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) upZ * _t3 - (double) upX * _t4 + 0.0) * _t17;
        return lookAt_lh_sf3fa9e0e_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -eyeX, -eyeY, -eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24, _t25, _t26, _t25 * _t25 + (_t24 * _t24 + _t26 * _t26));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_sf3fa9e0e_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t24, float _t25, float _t26, float _t29) {
        float _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        float _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        float _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        float _t62 = java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41));
        dest[destOffset] = _t62;
        return lookAt_lh_s4f06fa92_2_fma(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)), java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t34, _self11 * _t42)), java.lang.Math.fma(_self12, _t20, java.lang.Math.fma(_self10, _t33, _self11 * _t43)), java.lang.Math.fma(_self22, _t18, java.lang.Math.fma(_self20, _t32, _self21 * _t41)), java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t34, _self21 * _t42)), java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self20, _t33, _self21 * _t43)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_sf3fa9e0e_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t18, float _t19, float _t20, float _t24, float _t25, float _t26, float _t29) {
        float _t31 = _t29 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = _t19 * _t33 - _t20 * _t34;
        float _t42 = _t20 * _t32 - _t18 * _t33;
        float _t43 = _t18 * _t34 - _t19 * _t32;
        float _t62 = _self02 * _t18 + (_self00 * _t32 + _self01 * _t41);
        dest[destOffset] = _t62;
        return lookAt_lh_s4f06fa92_2_mulAdd(dest, destOffset, _self03, _self13, _self23, _t0, _t1, _t2, _t62, _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41), _self12 * _t19 + (_self10 * _t34 + _self11 * _t42), _self12 * _t20 + (_self10 * _t33 + _self11 * _t43), _self22 * _t18 + (_self20 * _t32 + _self21 * _t41), _self22 * _t19 + (_self20 * _t34 + _self21 * _t42), _self22 * _t20 + (_self20 * _t33 + _self21 * _t43));
    }

    public static float[] lookAt_rh(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = centerX - eyeX;
        float _t7 = centerZ - eyeZ;
        float _t8 = centerY - eyeY;
        float _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s95d8eb28_1_fma(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, (float) ((double) _t8 * upZ - (double) _t7 * upY + 0.0) * _t20, (float) ((double) _t6 * upY - (double) _t8 * upX + 0.0) * _t20, (float) ((double) _t7 * upX - (double) _t6 * upZ + 0.0) * _t20);
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = centerX - eyeX;
        float _t7 = centerZ - eyeZ;
        float _t8 = centerY - eyeY;
        float _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s95d8eb28_1_mulAdd(dest, destOffset, upX, upY, upZ, epsilon, src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -eyeX, -eyeY, -eyeZ, -_self12, -_self22, _t6 * _t20, _t7 * _t20, _t8 * _t20, (float) ((double) _t8 * upZ - (double) _t7 * upY + 0.0) * _t20, (float) ((double) _t6 * upY - (double) _t8 * upX + 0.0) * _t20, (float) ((double) _t7 * upX - (double) _t6 * upZ + 0.0) * _t20);
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s95d8eb28_1_fma(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t27, float _t28, float _t29) {
        float _t32 = java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29));
        float _t34 = _t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        float _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        float _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_rh_s95d8eb28_2_fma(dest, destOffset, _self03, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t5, _t22, _t23, _t36, _t37, _t45, _t46, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)), java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44)), java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45)), java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46)), java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s95d8eb28_1_mulAdd(float[] dest, int destOffset, float upX, float upY, float upZ, float epsilon, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t27, float _t28, float _t29) {
        float _t32 = _t28 * _t28 + (_t27 * _t27 + _t29 * _t29);
        float _t34 = _t32 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = _t22 * _t36 - _t23 * _t37;
        float _t45 = _t21 * _t37 - _t22 * _t35;
        float _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_rh_s95d8eb28_2_mulAdd(dest, destOffset, _self03, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t5, _t22, _t23, _t36, _t37, _t45, _t46, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46), _t4 * _t21 + (_self10 * _t35 + _self11 * _t44), _t4 * _t23 + (_self10 * _t36 + _self11 * _t45), _t4 * _t22 + (_self10 * _t37 + _self11 * _t46), _t5 * _t21 + (_self20 * _t35 + _self21 * _t44));
    }

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s95d8eb28_2_fma(float[] dest, int destOffset, float _self03, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t5, float _t22, float _t23, float _t36, float _t37, float _t45, float _t46, float _t65, float _t66, float _t67, float _t68, float _t69, float _t70, float _t71) {
        float _t72 = java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45));
        float _t73 = java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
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

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s95d8eb28_2_mulAdd(float[] dest, int destOffset, float _self03, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t5, float _t22, float _t23, float _t36, float _t37, float _t45, float _t46, float _t65, float _t66, float _t67, float _t68, float _t69, float _t70, float _t71) {
        float _t72 = _t5 * _t23 + (_self20 * _t36 + _self21 * _t45);
        float _t73 = _t5 * _t22 + (_self20 * _t37 + _self21 * _t46);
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

    public static float[] lookAt_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t3 = center[centerOffset] - _eyex;
        float _t4 = center[centerOffset + 2] - _eyez;
        float _t5 = center[centerOffset + 1] - _eyey;
        float _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        return lookAt_lh_se6ed9ac4_1_fma(dest, destOffset, epsilon, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t5, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, (float) ((double) _upy * _t4 - (double) _upz * _t5 + 0.0) * _t17);
    }

    /** {@code lookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t3 = center[centerOffset] - _eyex;
        float _t4 = center[centerOffset + 2] - _eyez;
        float _t5 = center[centerOffset + 1] - _eyey;
        float _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        float _t17 = _t15 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t15) : 0.0f;
        return lookAt_lh_se6ed9ac4_1_mulAdd(dest, destOffset, epsilon, up[upOffset], _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 10], src[srcOffset + 11], -_eyex, -_eyey, -_eyez, _t3, _t4, _t5, _t17, _t3 * _t17, _t5 * _t17, _t4 * _t17, (float) ((double) _upy * _t4 - (double) _upz * _t5 + 0.0) * _t17);
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_se6ed9ac4_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t17, float _t18, float _t19, float _t20, float _t24) {
        float _t25 = (float) ((double) _upx * _t5 - (double) _upy * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) _upz * _t3 - (double) _upx * _t4 + 0.0) * _t17;
        float _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        float _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = java.lang.Math.fma(_t19, _t33, -(_t20 * _t34));
        float _t42 = java.lang.Math.fma(_t20, _t32, -(_t18 * _t33));
        float _t43 = java.lang.Math.fma(_t18, _t34, -(_t19 * _t32));
        return lookAt_lh_s8ed8f70_2_fma(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, java.lang.Math.fma(_self02, _t18, java.lang.Math.fma(_self00, _t32, _self01 * _t41)), java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t34, _self01 * _t42)), java.lang.Math.fma(_self02, _t20, java.lang.Math.fma(_self00, _t33, _self01 * _t43)), java.lang.Math.fma(_self12, _t18, java.lang.Math.fma(_self10, _t32, _self11 * _t41)));
    }

    /** Piece 2 of {@code lookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_lh_se6ed9ac4_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self02, float _self03, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t17, float _t18, float _t19, float _t20, float _t24) {
        float _t25 = (float) ((double) _upx * _t5 - (double) _upy * _t3 + 0.0) * _t17;
        float _t26 = (float) ((double) _upz * _t3 - (double) _upx * _t4 + 0.0) * _t17;
        float _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        float _t31 = _t29 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t29) : 0.0f;
        float _t32 = _t24 * _t31;
        float _t33 = _t25 * _t31;
        float _t34 = _t26 * _t31;
        float _t41 = _t19 * _t33 - _t20 * _t34;
        float _t42 = _t20 * _t32 - _t18 * _t33;
        float _t43 = _t18 * _t34 - _t19 * _t32;
        return lookAt_lh_s8ed8f70_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _t0, _t1, _t2, _t18, _t19, _t20, _t32, _t33, _t34, _t41, _t42, _t43, _self02 * _t18 + (_self00 * _t32 + _self01 * _t41), _self02 * _t19 + (_self00 * _t34 + _self01 * _t42), _self02 * _t20 + (_self00 * _t33 + _self01 * _t43), _self12 * _t18 + (_self10 * _t32 + _self11 * _t41));
    }

    public static float[] lookAt_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = center[centerOffset] - _eyex;
        float _t7 = center[centerOffset + 2] - _eyez;
        float _t8 = center[centerOffset + 1] - _eyey;
        float _t18 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s9d10c996_1_fma(dest, destOffset, epsilon, up[upOffset], up[upOffset + 1], up[upOffset + 2], src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20);
    }

    /** {@code lookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lookAt_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _t6 = center[centerOffset] - _eyex;
        float _t7 = center[centerOffset + 2] - _eyez;
        float _t8 = center[centerOffset + 1] - _eyey;
        float _t18 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        float _t20 = _t18 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t18) : 0.0f;
        return lookAt_rh_s9d10c996_1_mulAdd(dest, destOffset, epsilon, up[upOffset], up[upOffset + 1], up[upOffset + 2], src[srcOffset], src[srcOffset + 1], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 7], src[srcOffset + 8], src[srcOffset + 9], src[srcOffset + 11], -_self02, -_eyex, -_eyey, -_eyez, -_self12, -_self22, _t6, _t7, _t8, _t20, _t6 * _t20, _t7 * _t20, _t8 * _t20);
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s9d10c996_1_fma(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t20, float _t21, float _t22, float _t23) {
        float _t27 = (float) ((double) _t8 * _upz - (double) _t7 * _upy + 0.0) * _t20;
        float _t28 = (float) ((double) _t6 * _upy - (double) _t8 * _upx + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * _upx - (double) _t6 * _upz + 0.0) * _t20;
        float _t32 = java.lang.Math.fma(_t28, _t28, java.lang.Math.fma(_t27, _t27, _t29 * _t29));
        float _t34 = _t32 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = java.lang.Math.fma(_t22, _t36, -(_t23 * _t37));
        float _t45 = java.lang.Math.fma(_t21, _t37, -(_t22 * _t35));
        float _t46 = java.lang.Math.fma(_t23, _t35, -(_t21 * _t36));
        return lookAt_rh_s9d10c996_2_fma(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_self00, _t35, _self01 * _t44)), java.lang.Math.fma(_t0, _t23, java.lang.Math.fma(_self00, _t36, _self01 * _t45)), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_self00, _t37, _self01 * _t46)));
    }

    /** Piece 2 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s9d10c996_1_mulAdd(float[] dest, int destOffset, float epsilon, float _upx, float _upy, float _upz, float _self00, float _self01, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t20, float _t21, float _t22, float _t23) {
        float _t27 = (float) ((double) _t8 * _upz - (double) _t7 * _upy + 0.0) * _t20;
        float _t28 = (float) ((double) _t6 * _upy - (double) _t8 * _upx + 0.0) * _t20;
        float _t29 = (float) ((double) _t7 * _upx - (double) _t6 * _upz + 0.0) * _t20;
        float _t32 = _t28 * _t28 + (_t27 * _t27 + _t29 * _t29);
        float _t34 = _t32 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t32) : 0.0f;
        float _t35 = _t27 * _t34;
        float _t36 = _t29 * _t34;
        float _t37 = _t28 * _t34;
        float _t44 = _t22 * _t36 - _t23 * _t37;
        float _t45 = _t21 * _t37 - _t22 * _t35;
        float _t46 = _t23 * _t35 - _t21 * _t36;
        return lookAt_rh_s9d10c996_2_mulAdd(dest, destOffset, _self03, _self10, _self11, _self13, _self20, _self21, _self23, _t1, _t2, _t3, _t4, _t5, _t21, _t22, _t23, _t35, _t36, _t37, _t44, _t45, _t46, _t0 * _t21 + (_self00 * _t35 + _self01 * _t44), _t0 * _t23 + (_self00 * _t36 + _self01 * _t45), _t0 * _t22 + (_self00 * _t37 + _self01 * _t46));
    }

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s9d10c996_2_fma(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t35, float _t36, float _t37, float _t44, float _t45, float _t46, float _t65, float _t66, float _t67) {
        float _t68 = java.lang.Math.fma(_t4, _t21, java.lang.Math.fma(_self10, _t35, _self11 * _t44));
        float _t69 = java.lang.Math.fma(_t4, _t23, java.lang.Math.fma(_self10, _t36, _self11 * _t45));
        float _t70 = java.lang.Math.fma(_t4, _t22, java.lang.Math.fma(_self10, _t37, _self11 * _t46));
        float _t71 = java.lang.Math.fma(_t5, _t21, java.lang.Math.fma(_self20, _t35, _self21 * _t44));
        float _t72 = java.lang.Math.fma(_t5, _t23, java.lang.Math.fma(_self20, _t36, _self21 * _t45));
        float _t73 = java.lang.Math.fma(_t5, _t22, java.lang.Math.fma(_self20, _t37, _self21 * _t46));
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

    /** Piece 3 of {@code lookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] lookAt_rh_s9d10c996_2_mulAdd(float[] dest, int destOffset, float _self03, float _self10, float _self11, float _self13, float _self20, float _self21, float _self23, float _t1, float _t2, float _t3, float _t4, float _t5, float _t21, float _t22, float _t23, float _t35, float _t36, float _t37, float _t44, float _t45, float _t46, float _t65, float _t66, float _t67) {
        float _t68 = _t4 * _t21 + (_self10 * _t35 + _self11 * _t44);
        float _t69 = _t4 * _t23 + (_self10 * _t36 + _self11 * _t45);
        float _t70 = _t4 * _t22 + (_self10 * _t37 + _self11 * _t46);
        float _t71 = _t5 * _t21 + (_self20 * _t35 + _self21 * _t44);
        float _t72 = _t5 * _t23 + (_self20 * _t36 + _self21 * _t45);
        float _t73 = _t5 * _t22 + (_self20 * _t37 + _self21 * _t46);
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

    public static float[] makeLookAt_lh(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t0 * _t14;
        float _t16 = _t1 * _t14;
        float _t21 = (float) ((double) upY * _t1 - (double) upZ * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) upX * _t0 - (double) upY * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) upZ * _t2 - (double) upX * _t1 + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_lh_s583cd9f4_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, java.lang.Math.fma(_t15, _t31, -(_t16 * _t30)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_lh_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t0 * _t14;
        float _t16 = _t1 * _t14;
        float _t21 = (float) ((double) upY * _t1 - (double) upZ * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) upX * _t0 - (double) upY * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) upZ * _t2 - (double) upX * _t1 + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_lh_s583cd9f4_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, _t15 * _t31 - _t16 * _t30);
    }

    /**
     * Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static float[] makeLookAt_lh_s583cd9f4_1_fma(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38) {
        float _t39 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t31));
        float _t40 = java.lang.Math.fma(_t17, _t30, -(_t15 * _t29));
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
    private static float[] makeLookAt_lh_s583cd9f4_1_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38) {
        float _t39 = _t16 * _t29 - _t17 * _t31;
        float _t40 = _t17 * _t30 - _t15 * _t29;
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

    public static float[] makeLookAt_rh(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t1 * _t14;
        float _t16 = _t0 * _t14;
        float _t21 = (float) ((double) _t0 * upZ - (double) _t1 * upY + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * upY - (double) _t0 * upX + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * upX - (double) _t2 * upZ + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_rh_s5db7274a_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, java.lang.Math.fma(_t15, _t30, -(_t16 * _t31)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_rh_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t1 * _t14;
        float _t16 = _t0 * _t14;
        float _t21 = (float) ((double) _t0 * upZ - (double) _t1 * upY + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * upY - (double) _t0 * upX + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * upX - (double) _t2 * upZ + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_rh_s5db7274a_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, _t15 * _t30 - _t16 * _t31);
    }

    /**
     * Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeLookAt}; reached only through it.
     */
    private static float[] makeLookAt_rh_s5db7274a_1_fma(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38) {
        float _t39 = java.lang.Math.fma(_t17, _t31, -(_t15 * _t29));
        float _t40 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t30));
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
    private static float[] makeLookAt_rh_s5db7274a_1_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31, float _t38) {
        float _t39 = _t17 * _t31 - _t15 * _t29;
        float _t40 = _t16 * _t29 - _t17 * _t30;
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

    public static float[] makeLookAt_lh(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _upy * _t1 - (double) _upz * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) _upx * _t0 - (double) _upy * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) _upz * _t2 - (double) _upx * _t1 + 0.0) * _t14;
        return makeLookAt_lh_s61056a8a_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_lh_mulAdd(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _upy * _t1 - (double) _upz * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) _upx * _t0 - (double) _upy * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) _upz * _t2 - (double) _upx * _t1 + 0.0) * _t14;
        return makeLookAt_lh_s61056a8a_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_lh_s61056a8a_1_fma(float[] dest, int destOffset, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t30));
        float _t39 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t31));
        float _t40 = java.lang.Math.fma(_t17, _t30, -(_t15 * _t29));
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

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_lh_s61056a8a_1_mulAdd(float[] dest, int destOffset, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t15 * _t31 - _t16 * _t30;
        float _t39 = _t16 * _t29 - _t17 * _t31;
        float _t40 = _t17 * _t30 - _t15 * _t29;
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

    public static float[] makeLookAt_rh(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _t0 * _upz - (double) _t1 * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * _upy - (double) _t0 * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * _upx - (double) _t2 * _upz + 0.0) * _t14;
        return makeLookAt_rh_sc987b5b8_1_fma(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_rh_mulAdd(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _t0 * _upz - (double) _t1 * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * _upy - (double) _t0 * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * _upx - (double) _t2 * _upz + 0.0) * _t14;
        return makeLookAt_rh_sc987b5b8_1_mulAdd(dest, destOffset, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_rh_sc987b5b8_1_fma(float[] dest, int destOffset, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t15, _t30, -(_t16 * _t31));
        float _t39 = java.lang.Math.fma(_t17, _t31, -(_t15 * _t29));
        float _t40 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t30));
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

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_rh_sc987b5b8_1_mulAdd(float[] dest, int destOffset, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t15 * _t30 - _t16 * _t31;
        float _t39 = _t17 * _t31 - _t15 * _t29;
        float _t40 = _t16 * _t29 - _t17 * _t30;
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

    public static float[] makeLookAt_lh(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t0 * _t14;
        float _t16 = _t1 * _t14;
        float _t21 = (float) ((double) upY * _t1 - (double) upZ * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) upX * _t0 - (double) upY * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) upZ * _t2 - (double) upX * _t1 + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_lh_s583cd9f4_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, java.lang.Math.fma(_t15, _t31, -(_t16 * _t30)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_lh_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t0 * _t14;
        float _t16 = _t1 * _t14;
        float _t21 = (float) ((double) upY * _t1 - (double) upZ * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) upX * _t0 - (double) upY * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) upZ * _t2 - (double) upX * _t1 + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_lh_s583cd9f4_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, _t15 * _t31 - _t16 * _t30);
    }

    public static float[] makeLookAt_rh(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t1 * _t14;
        float _t16 = _t0 * _t14;
        float _t21 = (float) ((double) _t0 * upZ - (double) _t1 * upY + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * upY - (double) _t0 * upX + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * upX - (double) _t2 * upZ + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_rh_s5db7274a_1_fma(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, java.lang.Math.fma(_t15, _t30, -(_t16 * _t31)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_rh_mulAdd(float[] dest, int destOffset, float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = centerY - eyeY;
        float _t1 = centerZ - eyeZ;
        float _t2 = centerX - eyeX;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t15 = _t1 * _t14;
        float _t16 = _t0 * _t14;
        float _t21 = (float) ((double) _t0 * upZ - (double) _t1 * upY + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * upY - (double) _t0 * upX + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * upX - (double) _t2 * upZ + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        return makeLookAt_rh_s5db7274a_1_mulAdd(dest, destOffset, eyeX, eyeY, eyeZ, _t15, _t16, _t2 * _t14, _t21 * _t28, _t30, _t31, _t15 * _t30 - _t16 * _t31);
    }

    public static float[] makeLookAt_lh(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_lh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _upy * _t1 - (double) _upz * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) _upx * _t0 - (double) _upy * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) _upz * _t2 - (double) _upx * _t1 + 0.0) * _t14;
        return makeLookAt_lh_s96a80d46_1_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** {@code makeLookAt_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_lh_mulAdd(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _upy * _t1 - (double) _upz * _t0 + 0.0) * _t14;
        float _t22 = (float) ((double) _upx * _t0 - (double) _upy * _t2 + 0.0) * _t14;
        float _t23 = (float) ((double) _upz * _t2 - (double) _upx * _t1 + 0.0) * _t14;
        return makeLookAt_lh_s96a80d46_1_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t0 * _t14, _t1 * _t14, _t2 * _t14, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_lh_s96a80d46_1_fma(float[] dest, int destOffset, float epsilon, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t15, _t31, -(_t16 * _t30));
        float _t39 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t31));
        float _t40 = java.lang.Math.fma(_t17, _t30, -(_t15 * _t29));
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

    /** Piece 2 of {@code makeLookAt_lh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_lh_s96a80d46_1_mulAdd(float[] dest, int destOffset, float epsilon, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t15 * _t31 - _t16 * _t30;
        float _t39 = _t16 * _t29 - _t17 * _t31;
        float _t40 = _t17 * _t30 - _t15 * _t29;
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

    public static float[] makeLookAt_rh(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeLookAt_rh_mulAdd(dest, destOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t0 * _t0));
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _t0 * _upz - (double) _t1 * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * _upy - (double) _t0 * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * _upx - (double) _t2 * _upz + 0.0) * _t14;
        return makeLookAt_rh_s38448a6c_1_fma(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23)));
    }

    /** {@code makeLookAt_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeLookAt_rh_mulAdd(float[] dest, int destOffset, float[] eye, int eyeOffset, float[] center, int centerOffset, float[] up, int upOffset, float epsilon) {
        float _eyex = eye[eyeOffset];
        float _eyey = eye[eyeOffset + 1];
        float _eyez = eye[eyeOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t0 = center[centerOffset + 1] - _eyey;
        float _t1 = center[centerOffset + 2] - _eyez;
        float _t2 = center[centerOffset] - _eyex;
        float _t12 = _t1 * _t1 + (_t2 * _t2 + _t0 * _t0);
        float _t14 = _t12 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t12) : 0.0f;
        float _t21 = (float) ((double) _t0 * _upz - (double) _t1 * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _t2 * _upy - (double) _t0 * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _t1 * _upx - (double) _t2 * _upz + 0.0) * _t14;
        return makeLookAt_rh_s38448a6c_1_mulAdd(dest, destOffset, epsilon, _eyex, _eyey, _eyez, _upx, _upy, _upz, _t1 * _t14, _t0 * _t14, _t2 * _t14, _t21, _t22, _t23, _t22 * _t22 + (_t21 * _t21 + _t23 * _t23));
    }

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_rh_s38448a6c_1_fma(float[] dest, int destOffset, float epsilon, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = java.lang.Math.fma(_t15, _t30, -(_t16 * _t31));
        float _t39 = java.lang.Math.fma(_t17, _t31, -(_t15 * _t29));
        float _t40 = java.lang.Math.fma(_t16, _t29, -(_t17 * _t30));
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

    /** Piece 2 of {@code makeLookAt_rh}, split to fit the inline budget; reached only through it. */
    private static float[] makeLookAt_rh_s38448a6c_1_mulAdd(float[] dest, int destOffset, float epsilon, float _eyex, float _eyey, float _eyez, float _upx, float _upy, float _upz, float _t15, float _t16, float _t17, float _t21, float _t22, float _t23, float _t26) {
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        float _t29 = _t21 * _t28;
        float _t30 = _t23 * _t28;
        float _t31 = _t22 * _t28;
        float _t38 = _t15 * _t30 - _t16 * _t31;
        float _t39 = _t17 * _t31 - _t15 * _t29;
        float _t40 = _t16 * _t29 - _t17 * _t30;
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

    public static float[] makeOrtho_no_lh(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = _t2_inv + _t2_inv;
        dest[destOffset + 11] = -(zFar + zNear) * _t2_inv;
        return dest;
    }

    public static float[] makeOrtho_no_rh(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = -2.0f * _t2_inv;
        dest[destOffset + 11] = -(zFar + zNear) * _t2_inv;
        return dest;
    }

    public static float[] makeOrtho_no(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.makeOrtho_no_lh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Float3x4OpsKernelsArray.makeOrtho_no_rh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static float[] makeOrtho_zo_lh(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = _t2_inv;
        dest[destOffset + 11] = -(zNear * _t2_inv);
        return dest;
    }

    public static float[] makeOrtho_zo_rh(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = -_t2_inv;
        dest[destOffset + 11] = -(zNear * _t2_inv);
        return dest;
    }

    public static float[] makeOrtho_zo(float[] dest, int destOffset, float left, float right, float bottom, float top, float zNear, float zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.makeOrtho_zo_lh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Float3x4OpsKernelsArray.makeOrtho_zo_rh(dest, destOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static float[] makeOrtho2D_no_lh(float[] dest, int destOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = 1.0f;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeOrtho2D_no_rh(float[] dest, int destOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = -1.0f;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeOrtho2D_no(float[] dest, int destOffset, float left, float right, float bottom, float top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.makeOrtho2D_no_lh(dest, destOffset, left, right, bottom, top); }
            default -> { return Float3x4OpsKernelsArray.makeOrtho2D_no_rh(dest, destOffset, left, right, bottom, top); }
        }
    }

    public static float[] makeOrtho2D_zo_lh(float[] dest, int destOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = 0.5f;
        dest[destOffset + 11] = 0.5f;
        return dest;
    }

    public static float[] makeOrtho2D_zo_rh(float[] dest, int destOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -(left + right) * _t0_inv;
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = _t1_inv + _t1_inv;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 0.0f;
        dest[destOffset + 9] = 0.0f;
        dest[destOffset + 10] = -0.5f;
        dest[destOffset + 11] = 0.5f;
        return dest;
    }

    public static float[] makeOrtho2D_zo(float[] dest, int destOffset, float left, float right, float bottom, float top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.makeOrtho2D_zo_lh(dest, destOffset, left, right, bottom, top); }
            default -> { return Float3x4OpsKernelsArray.makeOrtho2D_zo_rh(dest, destOffset, left, right, bottom, top); }
        }
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_fma(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 5] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        dest[destOffset + 6] = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s615e211c_1_mulAdd(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 5] = _t13 * _t26 - _t14 * _t28;
        dest[destOffset + 6] = _t14 * _t27 - _t12 * _t26;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirZ * _t11;
        float _t13 = dirY * _t11;
        float _t18 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t11;
        float _t19 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t11;
        float _t20 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirZ * _t11;
        float _t13 = dirY * _t11;
        float _t18 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t11;
        float _t19 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t11;
        float _t20 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_fma(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -_t12 * _t26);
        dest[destOffset + 6] = java.lang.Math.fma(_t13, _t26, -_t14 * _t27);
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_fma(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        dest[destOffset + 6] = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        dest[destOffset + 5] = _t13 * _t26 - _t14 * _t28;
        dest[destOffset + 6] = _t14 * _t27 - _t12 * _t26;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _t14;
        dest[destOffset + 9] = _t12;
        dest[destOffset + 10] = _t13;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t11;
        float _t19 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t11;
        float _t20 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t11;
        float _t19 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t11;
        float _t20 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_fma(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -_t12 * _t26);
        dest[destOffset + 6] = java.lang.Math.fma(_t13, _t26, -_t14 * _t27);
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static float[] makeRotationLookAlong_rh_s41b44b40_1_mulAdd(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = -_t14;
        dest[destOffset + 9] = -_t13;
        dest[destOffset + 10] = -_t12;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        return makeRotationLookAlong_lh_s615e211c_1_fma(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t28 - _t13 * _t27;
        return makeRotationLookAlong_lh_s615e211c_1_mulAdd(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirZ * _t11;
        float _t13 = dirY * _t11;
        float _t18 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t11;
        float _t19 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t11;
        float _t20 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = java.lang.Math.fma(_t12, _t27, -_t13 * _t28);
        return makeRotationLookAlong_rh_sa38f86b6_1_fma(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirZ * _t11;
        float _t13 = dirY * _t11;
        float _t18 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t11;
        float _t19 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t11;
        float _t20 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        float _t28 = _t19 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        dest[destOffset + 2] = _t28;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t12 * _t27 - _t13 * _t28;
        return makeRotationLookAlong_rh_sa38f86b6_1_mulAdd(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    public static float[] makeRotationLookAlong_lh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_lh_s8bb6db3e_1_fma(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_lh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_lh_s8bb6db3e_1_mulAdd(dest, destOffset, _diry * _t11, _dirz * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    public static float[] makeRotationLookAlong_rh(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t11;
        float _t19 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t11;
        float _t20 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_rh_s41b44b40_1_fma(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationLookAlong_rh_mulAdd(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t11;
        float _t19 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t11;
        float _t20 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t27;
        return makeRotationLookAlong_rh_s41b44b40_1_mulAdd(dest, destOffset, _dirz * _t11, _diry * _t11, _dirx * _t11, _t26, _t27, _t19 * _t25);
    }

    public static float[] ortho_no_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp2 = _t2_inv + _t2_inv;
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self02, -_sp5, java.lang.Math.fma(_self01, -_sp4, java.lang.Math.fma(-_self00, _sp3, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_s710b3e00_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /** {@code ortho_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho_no_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp2 = _t2_inv + _t2_inv;
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp3 - _self01 * _sp4 - _self02 * _sp5;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_s710b3e00_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /**
     * Piece 2 of {@code ortho_no_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code ortho}; reached only through it.
     */
    private static float[] ortho_no_lh_s710b3e00_1_fma(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3, float _sp4, float _sp5) {
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = java.lang.Math.fma(_self12, -_sp5, java.lang.Math.fma(_self11, -_sp4, java.lang.Math.fma(-_self10, _sp3, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _sp2 * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(_self22, -_sp5, java.lang.Math.fma(_self21, -_sp4, java.lang.Math.fma(-_self20, _sp3, _self23)));
        return dest;
    }

    /**
     * Piece 2 of {@code ortho_no_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code ortho}; reached only through it.
     */
    private static float[] ortho_no_lh_s710b3e00_1_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3, float _sp4, float _sp5) {
        dest[destOffset + 6] = _sp2 * _self12;
        dest[destOffset + 7] = _self13 - _self10 * _sp3 - _self11 * _sp4 - _self12 * _sp5;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _sp2 * _self22;
        dest[destOffset + 11] = _self23 - _self20 * _sp3 - _self21 * _sp4 - _self22 * _sp5;
        return dest;
    }

    public static float[] ortho_no_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp2 = -2.0f * _t2_inv;
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(_self02, -_sp5, java.lang.Math.fma(_self01, -_sp4, java.lang.Math.fma(-_self00, _sp3, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_s710b3e00_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    /** {@code ortho_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho_no_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp2 = -2.0f * _t2_inv;
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _sp2 * _self02;
        dest[destOffset + 3] = _self03 - _self00 * _sp3 - _self01 * _sp4 - _self02 * _sp5;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_no_lh_s710b3e00_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3, _sp4, _sp5);
    }

    public static float[] ortho_no(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.ortho_no_lh(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Float3x4OpsKernelsArray.ortho_no_rh(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static float[] ortho_zo_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * _t2_inv;
        dest[destOffset + 3] = java.lang.Math.fma(-_sp4, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12 * _t2_inv;
        return ortho_zo_lh_sd61f3cfc_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** {@code ortho_zo_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho_zo_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * _t2_inv;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3 - _sp4 * _self02;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = _self12 * _t2_inv;
        return ortho_zo_lh_sd61f3cfc_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_lh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho_zo_lh_sd61f3cfc_1_fma(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _t2_inv, float _sp4, float _sp2, float _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(-_sp4, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * _t2_inv;
        dest[destOffset + 11] = java.lang.Math.fma(-_sp4, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho_zo_lh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho_zo_lh_sd61f3cfc_1_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _t2_inv, float _sp4, float _sp2, float _sp3) {
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3 - _sp4 * _self12;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * _t2_inv;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3 - _sp4 * _self22;
        return dest;
    }

    public static float[] ortho_zo_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * -_t2_inv;
        dest[destOffset + 3] = java.lang.Math.fma(-_sp4, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_zo_rh_s9f8ffc82_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** {@code ortho_zo_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho_zo_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = _self02 * -_t2_inv;
        dest[destOffset + 3] = _self03 - _self00 * _sp2 - _self01 * _sp3 - _sp4 * _self02;
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        return ortho_zo_rh_s9f8ffc82_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _t2_inv, _sp4, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho_zo_rh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho_zo_rh_s9f8ffc82_1_fma(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _t2_inv, float _sp4, float _sp2, float _sp3) {
        dest[destOffset + 6] = _self12 * -_t2_inv;
        dest[destOffset + 7] = java.lang.Math.fma(-_sp4, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * -_t2_inv;
        dest[destOffset + 11] = java.lang.Math.fma(-_sp4, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho_zo_rh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho_zo_rh_s9f8ffc82_1_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _t2_inv, float _sp4, float _sp2, float _sp3) {
        dest[destOffset + 6] = _self12 * -_t2_inv;
        dest[destOffset + 7] = _self13 - _self10 * _sp2 - _self11 * _sp3 - _sp4 * _self12;
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = _self22 * -_t2_inv;
        dest[destOffset + 11] = _self23 - _self20 * _sp2 - _self21 * _sp3 - _sp4 * _self22;
        return dest;
    }

    public static float[] ortho_zo(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.ortho_zo_lh(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar); }
            default -> { return Float3x4OpsKernelsArray.ortho_zo_rh(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar); }
        }
    }

    public static float[] ortho2D_no_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_no_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho2D_no_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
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
    private static float[] ortho2D_no_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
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

    public static float[] ortho2D_no_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@code ortho2D_no_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho2D_no_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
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
    private static float[] ortho2D_no_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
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

    public static float[] ortho2D_no(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, Handedness handedness) {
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

    public static float[] ortho2D_zo_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = 0.5f * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(0.5f, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = 0.5f * _self12;
        return ortho2D_zo_lh_s53adda57_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** {@code ortho2D_zo_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho2D_zo_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = 0.5f * _self02;
        dest[destOffset + 3] = 0.5f * _self02 + (_self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = 0.5f * _self12;
        return ortho2D_zo_lh_s53adda57_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_lh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho2D_zo_lh_s53adda57_1_fma(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(0.5f, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = 0.5f * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5f, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho2D_zo_lh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho2D_zo_lh_s53adda57_1_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3) {
        dest[destOffset + 7] = 0.5f * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = 0.5f * _self22;
        dest[destOffset + 11] = 0.5f * _self22 + (_self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static float[] ortho2D_zo_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -0.5f * _self02;
        dest[destOffset + 3] = java.lang.Math.fma(0.5f, _self02, java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self03)));
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -0.5f * _self12;
        return ortho2D_zo_rh_s846b4505_1_fma(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** {@code ortho2D_zo_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho2D_zo_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp1 * _self01;
        dest[destOffset + 2] = -0.5f * _self02;
        dest[destOffset + 3] = 0.5f * _self02 + (_self03 - _self00 * _sp2 - _self01 * _sp3);
        dest[destOffset + 4] = _sp0 * _self10;
        dest[destOffset + 5] = _sp1 * _self11;
        dest[destOffset + 6] = -0.5f * _self12;
        return ortho2D_zo_rh_s846b4505_1_mulAdd(dest, destOffset, _self10, _self11, _self12, _self13, _self20, _self21, _self22, _self23, _sp0, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code ortho2D_zo_rh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho2D_zo_rh_s846b4505_1_fma(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3) {
        dest[destOffset + 7] = java.lang.Math.fma(0.5f, _self12, java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self13)));
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -0.5f * _self22;
        dest[destOffset + 11] = java.lang.Math.fma(0.5f, _self22, java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self23)));
        return dest;
    }

    /** Piece 2 of {@code ortho2D_zo_rh}, split to fit the inline budget; reached only through it. */
    private static float[] ortho2D_zo_rh_s846b4505_1_mulAdd(float[] dest, int destOffset, float _self10, float _self11, float _self12, float _self13, float _self20, float _self21, float _self22, float _self23, float _sp0, float _sp1, float _sp2, float _sp3) {
        dest[destOffset + 7] = 0.5f * _self12 + (_self13 - _self10 * _sp2 - _self11 * _sp3);
        dest[destOffset + 8] = _sp0 * _self20;
        dest[destOffset + 9] = _sp1 * _self21;
        dest[destOffset + 10] = -0.5f * _self22;
        dest[destOffset + 11] = 0.5f * _self22 + (_self23 - _self20 * _sp2 - _self21 * _sp3);
        return dest;
    }

    public static float[] ortho2D_zo(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return Float3x4OpsKernelsArray.ortho2D_zo_lh(dest, destOffset, src, srcOffset, left, right, bottom, top); }
            default -> { return Float3x4OpsKernelsArray.ortho2D_zo_rh(dest, destOffset, src, srcOffset, left, right, bottom, top); }
        }
    }

    public static float[] unproject_no(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t9 = -_self01 * _self10;
        float _t10 = -_self02 * _self11;
        float _t11 = -(_self00 * _self12);
        float _t32 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW - src[srcOffset + 7];
        return unproject_no_s58689dc_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, java.lang.Math.fma(2.0f, winCoordsZ, -1.0f - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f), java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ - _self03, _t32, -_self01 * _t32, -_self02 * _t32, -(_self00 * _t32), java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9), java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10), java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11));
    }

    /** {@code unproject_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_no_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        return unproject_no_s58689dc_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, 2.0f * winCoordsZ + (-1.0f - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f, (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ - _self03, (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW - src[srcOffset + 7], _self00 * _self11 - _self01 * _self10, _self01 * _self12 - _self02 * _self11, _self02 * _self10 - _self00 * _self12);
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_s58689dc_1_fma(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t15, float _t24, float _t31, float _t32, float _t37, float _t38, float _t39, float _t40, float _t41, float _t42) {
        float _t51 = java.lang.Math.fma(_self22, _t40, java.lang.Math.fma(_self20, _t41, _self21 * _t42));
        float _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s58689dc_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, java.lang.Math.fma(_self11, _t31, _t37) - java.lang.Math.fma(_self01, _t32, _t37), java.lang.Math.fma(_self12, _t31, _t38) - java.lang.Math.fma(_self02, _t32, _t38), java.lang.Math.fma(_self10, _t31, _t39) - java.lang.Math.fma(_self00, _t32, _t39), 1.0f / (_t52 > _t24 ? _t51 : (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_s58689dc_1_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t15, float _t24, float _t31, float _t32, float _t40, float _t41, float _t42) {
        float _t51 = _self22 * _t40 + (_self20 * _t41 + _self21 * _t42);
        float _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s58689dc_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, _self11 * _t31 - _self01 * _t32, _self12 * _t31 - _self02 * _t32, _self10 * _t31 - _self00 * _t32, 1.0f / (_t52 > _t24 ? _t51 : (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_s58689dc_2_fma(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t15, float _t24, float _t31, float _t32, float _t40, float _t41, float _t42, float _t52, float _t53, float _t54, float _t55, float _t56_inv) {
        if (_t52 > _t24) {
            dest[destOffset] = java.lang.Math.fma(_t41, _t15, java.lang.Math.fma(_self22, _t53, -(_self21 * _t54))) * _t56_inv;
            dest[destOffset + 1] = java.lang.Math.fma(_t42, _t15, java.lang.Math.fma(_self20, _t54, -(_self22 * _t55))) * _t56_inv;
            dest[destOffset + 2] = java.lang.Math.fma(_t40, _t15, java.lang.Math.fma(_self21, _t55, -(_self20 * _t53))) * _t56_inv;
        } else {
            dest[destOffset] = (float) detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = (float) detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = (float) detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    /**
     * Piece 3 of {@code unproject_no}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_s58689dc_2_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t15, float _t24, float _t31, float _t32, float _t40, float _t41, float _t42, float _t52, float _t53, float _t54, float _t55, float _t56_inv) {
        if (_t52 > _t24) {
            dest[destOffset] = (_t41 * _t15 + (_self22 * _t53 - _self21 * _t54)) * _t56_inv;
            dest[destOffset + 1] = (_t42 * _t15 + (_self20 * _t54 - _self22 * _t55)) * _t56_inv;
            dest[destOffset + 2] = (_t40 * _t15 + (_self21 * _t55 - _self20 * _t53)) * _t56_inv;
        } else {
            dest[destOffset] = (float) detCold(_t31, _self01, _self02, _t32, _self11, _self12, _t15, _self21, _self22) * _t56_inv;
            dest[destOffset + 1] = (float) detCold(_self00, _t31, _self02, _self10, _t32, _self12, _self20, _t15, _self22) * _t56_inv;
            dest[destOffset + 2] = (float) detCold(_self00, _self01, _t31, _self10, _self11, _t32, _self20, _self21, _t15) * _t56_inv;
        }
        return dest;
    }

    public static float[] unproject_zo(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_zo_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t9 = -_self01 * _self10;
        float _t10 = -_self02 * _self11;
        float _t11 = -(_self00 * _self12);
        float _t31 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW - src[srcOffset + 7];
        return unproject_no_s58689dc_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, winCoordsZ - _self23, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f), java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ - _self03, _t31, -_self01 * _t31, -_self02 * _t31, -(_self00 * _t31), java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9), java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10), java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11));
    }

    /** {@code unproject_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_zo_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        return unproject_no_s58689dc_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, winCoordsZ - _self23, java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f, (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ - _self03, (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW - src[srcOffset + 7], _self00 * _self11 - _self01 * _self10, _self01 * _self12 - _self02 * _self11, _self02 * _self10 - _self00 * _self12);
    }

    public static float[] unproject_no(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _winCoordsx = winCoords[winCoordsOffset];
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportx = viewport[viewportOffset];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t32 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw - src[srcOffset + 7];
        return unproject_no_sa0e6ffe5_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, -_self01 * _self10, -_self02 * _self11, -(_self00 * _self12), java.lang.Math.fma(2.0f, _winCoordsz, -1.0f - _self23), java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f), java.lang.Math.fma(2.0f, _winCoordsx - _viewportx, -_viewportz) / _viewportz - _self03, _t32, -_self01 * _t32, -_self02 * _t32, -(_self00 * _t32));
    }

    /** {@code unproject_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_no_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _winCoordsx = winCoords[winCoordsOffset];
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportx = viewport[viewportOffset];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        return unproject_no_sa0e6ffe5_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, 2.0f * _winCoordsz + (-1.0f - _self23), java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f, (2.0f * (_winCoordsx - _viewportx) - _viewportz) / _viewportz - _self03, (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw - src[srcOffset + 7]);
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_sa0e6ffe5_1_fma(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t9, float _t10, float _t11, float _t15, float _t24, float _t31, float _t32, float _t37, float _t38, float _t39) {
        float _t40 = java.lang.Math.fma(_self00, _self11, _t9) - java.lang.Math.fma(_self01, _self10, _t9);
        float _t41 = java.lang.Math.fma(_self01, _self12, _t10) - java.lang.Math.fma(_self02, _self11, _t10);
        float _t42 = java.lang.Math.fma(_self02, _self10, _t11) - java.lang.Math.fma(_self00, _self12, _t11);
        float _t51 = java.lang.Math.fma(_self22, _t40, java.lang.Math.fma(_self20, _t41, _self21 * _t42));
        float _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s58689dc_2_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, java.lang.Math.fma(_self11, _t31, _t37) - java.lang.Math.fma(_self01, _t32, _t37), java.lang.Math.fma(_self12, _t31, _t38) - java.lang.Math.fma(_self02, _t32, _t38), java.lang.Math.fma(_self10, _t31, _t39) - java.lang.Math.fma(_self00, _t32, _t39), 1.0f / (_t52 > _t24 ? _t51 : (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    /**
     * Piece 2 of {@code unproject_no}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code unproject}; reached only through it.
     */
    private static float[] unproject_no_sa0e6ffe5_1_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self02, float _self10, float _self11, float _self12, float _self20, float _self21, float _self22, float _t15, float _t24, float _t31, float _t32) {
        float _t40 = _self00 * _self11 - _self01 * _self10;
        float _t41 = _self01 * _self12 - _self02 * _self11;
        float _t42 = _self02 * _self10 - _self00 * _self12;
        float _t51 = _self22 * _t40 + (_self20 * _t41 + _self21 * _t42);
        float _t52 = java.lang.Math.abs(_t51);
        return unproject_no_s58689dc_2_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22, _t15, _t24, _t31, _t32, _t40, _t41, _t42, _t52, _self11 * _t31 - _self01 * _t32, _self12 * _t31 - _self02 * _t32, _self10 * _t31 - _self00 * _t32, 1.0f / (_t52 > _t24 ? _t51 : (float) detCold(_self00, _self01, _self02, _self10, _self11, _self12, _self20, _self21, _self22)));
    }

    public static float[] unproject_zo(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _winCoordsx = winCoords[winCoordsOffset];
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportx = viewport[viewportOffset];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t31 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw - src[srcOffset + 7];
        return unproject_no_sa0e6ffe5_1_fma(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, -_self01 * _self10, -_self02 * _self11, -(_self00 * _self12), _winCoordsz - _self23, java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f), java.lang.Math.fma(2.0f, _winCoordsx - _viewportx, -_viewportz) / _viewportz - _self03, _t31, -_self01 * _t31, -_self02 * _t31, -(_self00 * _t31));
    }

    /** {@code unproject_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_zo_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _winCoordsx = winCoords[winCoordsOffset];
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportx = viewport[viewportOffset];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self01 = src[srcOffset + 1];
        float _self02 = src[srcOffset + 2];
        float _self03 = src[srcOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        return unproject_no_sa0e6ffe5_1_mulAdd(dest, destOffset, _self00, _self01, _self02, _self10, _self11, _self12, src[srcOffset + 8], src[srcOffset + 9], _self22, _winCoordsz - _self23, java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f, (2.0f * (_winCoordsx - _viewportx) - _viewportz) / _viewportz - _self03, (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw - src[srcOffset + 7]);
    }

    public static float[] unprojectInv_no(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_no_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t4 = java.lang.Math.fma(2.0f, winCoordsZ, -1.0f);
        float _t9 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ;
        float _t10 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t9, java.lang.Math.fma(src[srcOffset + 1], _t10, java.lang.Math.fma(src[srcOffset + 2], _t4, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t9, java.lang.Math.fma(_self11, _t10, java.lang.Math.fma(_self12, _t4, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t9, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self22, _t4, _self23)));
        return dest;
    }

    /** {@code unprojectInv_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unprojectInv_no_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t4 = 2.0f * winCoordsZ - 1.0f;
        float _t9 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        float _t10 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW;
        dest[destOffset] = src[srcOffset] * _t9 + (src[srcOffset + 1] * _t10 + (src[srcOffset + 2] * _t4 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t9 + (_self11 * _t10 + (_self12 * _t4 + _self13));
        dest[destOffset + 2] = _self20 * _t9 + (_self21 * _t10 + (_self22 * _t4 + _self23));
        return dest;
    }

    public static float[] unprojectInv_zo(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_zo_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, winCoordsZ, viewportX, viewportY, viewportZ, viewportW);
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t8 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ;
        float _t9 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 1], _t9, java.lang.Math.fma(src[srcOffset + 2], winCoordsZ, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, java.lang.Math.fma(_self12, winCoordsZ, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t8, java.lang.Math.fma(_self21, _t9, java.lang.Math.fma(_self22, winCoordsZ, _self23)));
        return dest;
    }

    /** {@code unprojectInv_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unprojectInv_zo_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float winCoordsZ, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t8 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ;
        float _t9 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW;
        dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 1] * _t9 + (src[srcOffset + 2] * winCoordsZ + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + (_self12 * winCoordsZ + _self13));
        dest[destOffset + 2] = _self20 * _t8 + (_self21 * _t9 + (_self22 * winCoordsZ + _self23));
        return dest;
    }

    public static float[] unprojectInv_no(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_no_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t4 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 2], -1.0f);
        float _t9 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz;
        float _t10 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t9, java.lang.Math.fma(src[srcOffset + 1], _t10, java.lang.Math.fma(src[srcOffset + 2], _t4, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t9, java.lang.Math.fma(_self11, _t10, java.lang.Math.fma(_self12, _t4, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t9, java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self22, _t4, _self23)));
        return dest;
    }

    /** {@code unprojectInv_no} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unprojectInv_no_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t4 = 2.0f * winCoords[winCoordsOffset + 2] - 1.0f;
        float _t9 = (2.0f * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz;
        float _t10 = (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw;
        dest[destOffset] = src[srcOffset] * _t9 + (src[srcOffset + 1] * _t10 + (src[srcOffset + 2] * _t4 + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t9 + (_self11 * _t10 + (_self12 * _t4 + _self13));
        dest[destOffset + 2] = _self20 * _t9 + (_self21 * _t10 + (_self22 * _t4 + _self23));
        return dest;
    }

    public static float[] unprojectInv_zo(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_zo_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t8 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz;
        float _t9 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 1], _t9, java.lang.Math.fma(src[srcOffset + 2], _winCoordsz, src[srcOffset + 3])));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, java.lang.Math.fma(_self12, _winCoordsz, _self13)));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t8, java.lang.Math.fma(_self21, _t9, java.lang.Math.fma(_self22, _winCoordsz, _self23)));
        return dest;
    }

    /** {@code unprojectInv_zo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unprojectInv_zo_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _winCoordsz = winCoords[winCoordsOffset + 2];
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 4];
        float _self11 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 6];
        float _self13 = src[srcOffset + 7];
        float _self20 = src[srcOffset + 8];
        float _self21 = src[srcOffset + 9];
        float _self22 = src[srcOffset + 10];
        float _self23 = src[srcOffset + 11];
        float _t8 = (2.0f * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz;
        float _t9 = (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw;
        dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 1] * _t9 + (src[srcOffset + 2] * _winCoordsz + src[srcOffset + 3]));
        dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + (_self12 * _winCoordsz + _self13));
        dest[destOffset + 2] = _self20 * _t8 + (_self21 * _t9 + (_self22 * _winCoordsz + _self23));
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
     * field: multiplying by it is exact. Clamped to [2^-126, 2^126], so zero and subnormal
     * values scale up without overflow and the largest floats land in [2, 4).
     */
    private static float unitScale(float a, float b, float c) {
        int e = java.lang.Math.max(java.lang.Math.max(Float.floatToRawIntBits(a) & 0x7F800000,
                Float.floatToRawIntBits(b) & 0x7F800000), Float.floatToRawIntBits(c) & 0x7F800000);
        return Float.intBitsToFloat(0x7F000000 - java.lang.Math.min(java.lang.Math.max(e, 0x00800000), 0x7E800000));
    }
}
