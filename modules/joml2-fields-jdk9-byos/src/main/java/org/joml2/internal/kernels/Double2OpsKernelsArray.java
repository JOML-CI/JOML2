// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double2Ops} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double2Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double2OpsKernelsArray {
    private Double2OpsKernelsArray() {}

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_sdd322e24_1_fma(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t52, _t53, java.lang.Math.fma(_t53, _t53, _t52 * _t52));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_sdd322e24_1_mulAdd(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t52, _t53, _t53 * _t53 + _t52 * _t52);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sdd322e24_1_fma(double[] dest, int destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t64 = _t41 * Math.sinWithCos(_t59);
        double _t65 = _t41 * Math.cosWithSin(_t59);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 5.048709793414476E-29) {
                    dest[destOffset] = java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sdd322e24_1_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t64 = _t41 * Math.sinWithCos(_t59);
        double _t65 = _t41 * Math.cosWithSin(_t59);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (_t43 * _t43 + _t42 * _t42 <= 5.048709793414476E-29) {
                    dest[destOffset] = (_t65 * _t31 - _t64 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t31 + _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s29a2f4e0_1_fma(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s29a2f4e0_1_mulAdd(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_1_fma(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53) {
        double _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t64 = _t41 * Math.sinWithCos(_t59);
        double _t65 = _t41 * Math.cosWithSin(_t59);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 5.048709793414476E-29) {
                    dest[destOffset] = java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_1_mulAdd(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53) {
        double _t55 = _t53 * _t53 + _t52 * _t52;
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t64 = _t41 * Math.sinWithCos(_t59);
        double _t65 = _t41 * Math.cosWithSin(_t59);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (_t43 * _t43 + _t42 * _t42 <= 5.048709793414476E-29) {
                    dest[destOffset] = (_t65 * _t31 - _t64 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t31 + _t65 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t64 * _t67 + _t65 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t64 * _t66 + _t65 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double t, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_sc44a20a7_1_fma(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t52, _t53, java.lang.Math.fma(_t53, _t53, _t52 * _t52));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double t, double epsilon) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_sc44a20a7_1_mulAdd(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t52, _t53, _t53 * _t53 + _t52 * _t52);
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sc44a20a7_1_fma(double[] dest, int destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t65 = _t41 * Math.sinWithCos(_t59);
        double _t66 = _t41 * Math.cosWithSin(_t59);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sc44a20a7_1_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t65 = _t41 * Math.sinWithCos(_t59);
        double _t66 = _t41 * Math.cosWithSin(_t59);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest[destOffset] = (_t66 * _t31 - _t65 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t31 + _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s5d56b263_1_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t, double epsilon) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_s5d56b263_1_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_1_fma(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53) {
        double _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t65 = _t41 * Math.sinWithCos(_t59);
        double _t66 = _t41 * Math.cosWithSin(_t59);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
        }
        return dest;
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_1_mulAdd(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53) {
        double _t55 = _t53 * _t53 + _t52 * _t52;
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t65 = _t41 * Math.sinWithCos(_t59);
        double _t66 = _t41 * Math.cosWithSin(_t59);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest[destOffset] = (_t66 * _t31 - _t65 * _t30) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t31 + _t66 * _t30) * _t12_inv;
                } else {
                    dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                    dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
                }
            } else {
                dest[destOffset] = (_t65 * _t68 + _t66 * _t31) * _t12_inv;
                dest[destOffset + 1] = (_t65 * _t67 + _t66 * _t30) * _t12_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
        }
        return dest;
    }

    public static double angleBetween_degenerate(double[] src, int srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
        }
    }

    public static double angleBetween_degenerate(double[] src, int srcOffset, double[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _otherx = other[otherOffset];
            double _othery = other[otherOffset + 1];
            double _t0 = unitScale(_otherx, _othery, _otherx);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = _othery * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = _otherx * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _otherx = other[otherOffset];
            double _othery = other[otherOffset + 1];
            double _t0 = unitScale(_otherx, _othery, _otherx);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = _othery * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = _otherx * _t0;
            double _t9 = _selfy * _t1;
            return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
        }
    }

    public static double orientedAngle_degenerate(double[] src, int srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            double _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
            return _t18 < 0.0 ? -_t20 : _t20;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t18 = _t6 * _t7 - _t8 * _t9;
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
            return _t18 < 0.0 ? -_t20 : _t20;
        }
    }

    public static double orientedAngle_degenerate(double[] src, int srcOffset, double[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _otherx = other[otherOffset];
            double _othery = other[otherOffset + 1];
            double _t0 = unitScale(_otherx, _othery, _otherx);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = _othery * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = _otherx * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            double _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
            return _t18 < 0.0 ? -_t20 : _t20;
        } else {
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _otherx = other[otherOffset];
            double _othery = other[otherOffset + 1];
            double _t0 = unitScale(_otherx, _othery, _otherx);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = _othery * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = _otherx * _t0;
            double _t9 = _selfy * _t1;
            double _t18 = _t6 * _t7 - _t8 * _t9;
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
            return _t18 < 0.0 ? -_t20 : _t20;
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
