// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3Ops} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3OpsKernelsArray {
    private Double3OpsKernelsArray() {}

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_s78c5ed85_1_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t10, _t11, _t12, _t13, _t14, _t15, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, _t40, _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44), _t40 / _t36, java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2)));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_s78c5ed85_1_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t10, _t11, _t12, _t13, _t14, _t15, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, _t40, _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44), _t40 / _t36, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_1_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t56, double _t58) {
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        return slerp_degenerate_s78c5ed85_2_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_1_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t56, double _t58) {
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        return slerp_degenerate_s78c5ed85_2_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_2_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t96, double _t97) {
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_s78c5ed85_3_fma(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t96, _t97, _t98, _t99, _t100);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_2_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t96, double _t97) {
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_s78c5ed85_3_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t96, _t97, _t98, _t99, _t100);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_3_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)) <= 5.048709793414476E-29) {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s78c5ed85_3_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t62 * _t62 + (_t64 * _t64 + _t63 * _t63) <= 5.048709793414476E-29) {
                    dest[destOffset] = (_t96 * _t80 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t82 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t81 + _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = (_t96 * _t99 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t100 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t98 + _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t96 * _t99 + _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = (_t96 * _t100 + _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = (_t96 * _t98 + _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        return slerp_degenerate_s29a2f4e0_1_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t2, _t3, _t10, _t11, _t12, _t13, _t14, _t15, _t16, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, 1.0 / java.lang.Math.sqrt(_t35), _t41, _t41 * _t15, _t43, _t41 * _t14, java.lang.Math.abs(_t43));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        return slerp_degenerate_s29a2f4e0_1_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t2, _t3, _t10, _t11, _t12, _t13, _t14, _t15, _t16, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, 1.0 / java.lang.Math.sqrt(_t35), _t41, _t41 * _t15, _t43, _t41 * _t14, java.lang.Math.abs(_t43));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_1_fma(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t2, double _t3, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45) {
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        return slerp_degenerate_s29a2f4e0_2_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2)), java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41, _t62, _t63, _t64, _t68, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_1_mulAdd(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t2, double _t3, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45) {
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        return slerp_degenerate_s29a2f4e0_2_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2), (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41, _t62, _t63, _t64, _t68, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_2_fma(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t58, double _t59, double _t62, double _t63, double _t64, double _t68, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88) {
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_s29a2f4e0_3_fma(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90), _t98, _t99, _t100);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_2_mulAdd(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t58, double _t59, double _t62, double _t63, double _t64, double _t68, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88) {
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_s29a2f4e0_3_mulAdd(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90), _t98, _t99, _t100);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_3_fma(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)) <= 5.048709793414476E-29) {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s29a2f4e0_3_mulAdd(double[] dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t62 * _t62 + (_t64 * _t64 + _t63 * _t63) <= 5.048709793414476E-29) {
                    dest[destOffset] = (_t96 * _t80 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t82 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t81 + _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = (_t96 * _t99 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t100 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t98 + _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t96 * _t99 + _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = (_t96 * _t100 + _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = (_t96 * _t98 + _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_sf365c5f6_1_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t10, _t11, _t12, _t13, _t14, _t15, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, _t40, _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44), _t40 / _t36, java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2)));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_sf365c5f6_1_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t10, _t11, _t12, _t13, _t14, _t15, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, _t40, _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44), _t40 / _t36, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_1_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t56, double _t58) {
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        return slerp_degenerate_sf365c5f6_2_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_1_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t56, double _t58) {
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        return slerp_degenerate_sf365c5f6_2_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_2_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t96, double _t97) {
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        return slerp_degenerate_sf365c5f6_3_fma(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t80, _t81, _t82, _t96, _t97, epsilon == 0.0 ? _t86 : java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)), _t99, _t100, _t101);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_2_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t96, double _t97) {
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        return slerp_degenerate_sf365c5f6_3_mulAdd(dest, destOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t80, _t81, _t82, _t96, _t97, epsilon == 0.0 ? _t86 : _t62 * _t62 + (_t64 * _t64 + _t63 * _t63), _t99, _t100, _t101);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_3_fma(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100, double _t101) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t98 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_sf365c5f6_3_mulAdd(double[] dest, int destOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100, double _t101) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t98 <= epsilon) {
                    dest[destOffset] = (_t96 * _t80 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t82 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t81 + _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = (_t96 * _t100 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t101 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t99 + _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t96 * _t100 + _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = (_t96 * _t101 + _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = (_t96 * _t99 + _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
        }
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        return slerp_degenerate_s5d56b263_1_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t2, _t3, _t10, _t11, _t12, _t13, _t14, _t15, _t16, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, 1.0 / java.lang.Math.sqrt(_t35), _t41, _t41 * _t15, _t43, _t41 * _t14, java.lang.Math.abs(_t43));
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t, double epsilon) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        return slerp_degenerate_s5d56b263_1_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t2, _t3, _t10, _t11, _t12, _t13, _t14, _t15, _t16, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, 1.0 / java.lang.Math.sqrt(_t35), _t41, _t41 * _t15, _t43, _t41 * _t14, java.lang.Math.abs(_t43));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_1_fma(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t2, double _t3, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45) {
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        return slerp_degenerate_s5d56b263_2_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2)), java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41, _t62, _t63, _t64, _t68, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77)));
    }

    /** Piece 2 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_1_mulAdd(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t2, double _t3, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45) {
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        return slerp_degenerate_s5d56b263_2_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2), (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41, _t62, _t63, _t64, _t68, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t74 * _t74 + (_t78 * _t78 + _t77 * _t77));
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_2_fma(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t58, double _t59, double _t62, double _t63, double _t64, double _t68, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86) {
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        return slerp_degenerate_s5d56b263_3_fma(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t80, _t81, _t82, _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90), epsilon == 0.0 ? _t86 : java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)), _t99, _t100, _t101);
    }

    /** Piece 3 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_2_mulAdd(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t58, double _t59, double _t62, double _t63, double _t64, double _t68, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86) {
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        return slerp_degenerate_s5d56b263_3_mulAdd(dest, destOffset, t, epsilon, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t80, _t81, _t82, _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90), epsilon == 0.0 ? _t86 : _t62 * _t62 + (_t64 * _t64 + _t63 * _t63), _t99, _t100, _t101);
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_3_fma(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100, double _t101) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t98 <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
        }
        return dest;
    }

    /** Piece 4 of {@code slerp_degenerate}, split to fit the inline budget; reached only through it. */
    private static double[] slerp_degenerate_s5d56b263_3_mulAdd(double[] dest, int destOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100, double _t101) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t98 <= epsilon) {
                    dest[destOffset] = (_t96 * _t80 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t82 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t81 + _t97 * _t43) * _t16_inv;
                } else {
                    dest[destOffset] = (_t96 * _t100 + _t97 * _t44) * _t16_inv;
                    dest[destOffset + 1] = (_t96 * _t101 + _t97 * _t42) * _t16_inv;
                    dest[destOffset + 2] = (_t96 * _t99 + _t97 * _t43) * _t16_inv;
                }
            } else {
                dest[destOffset] = (_t96 * _t100 + _t97 * _t44) * _t16_inv;
                dest[destOffset + 1] = (_t96 * _t101 + _t97 * _t42) * _t16_inv;
                dest[destOffset + 2] = (_t96 * _t99 + _t97 * _t43) * _t16_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
        }
        return dest;
    }

    public static double angleBetween_degenerate(double[] src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t0 = unitScale(otherX, otherY, otherZ);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = otherY * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = otherX * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = otherZ * _t0;
        double _t13 = _selfz * _t1;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t8 * _t13);
        double _t19 = -(_t12 * _t9);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t12, _t11, _t18) - java.lang.Math.fma(_t8, _t13, _t18);
        double _t28 = java.lang.Math.fma(_t10, _t13, _t19) - java.lang.Math.fma(_t12, _t9, _t19);
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t12, _t13, java.lang.Math.fma(_t10, _t9, _t8 * _t11)) * _t29);
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_degenerate_mulAdd(double[] src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t0 = unitScale(otherX, otherY, otherZ);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = otherY * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = otherX * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = otherZ * _t0;
        double _t13 = _selfz * _t1;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t12 * _t11 - _t8 * _t13;
        double _t28 = _t10 * _t13 - _t12 * _t9;
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t12 * _t13 + (_t10 * _t9 + _t8 * _t11)) * _t29);
    }

    public static double angleBetween_degenerate(double[] src, int srcOffset, double[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t0 = unitScale(_otherx, _othery, _otherz);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = _othery * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = _otherx * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = _otherz * _t0;
        double _t13 = _selfz * _t1;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t8 * _t13);
        double _t19 = -(_t12 * _t9);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t12, _t11, _t18) - java.lang.Math.fma(_t8, _t13, _t18);
        double _t28 = java.lang.Math.fma(_t10, _t13, _t19) - java.lang.Math.fma(_t12, _t9, _t19);
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t12, _t13, java.lang.Math.fma(_t10, _t9, _t8 * _t11)) * _t29);
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_degenerate_mulAdd(double[] src, int srcOffset, double[] other, int otherOffset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _t0 = unitScale(_otherx, _othery, _otherz);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = _othery * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = _otherx * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = _otherz * _t0;
        double _t13 = _selfz * _t1;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t12 * _t11 - _t8 * _t13;
        double _t28 = _t10 * _t13 - _t12 * _t9;
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t12 * _t13 + (_t10 * _t9 + _t8 * _t11)) * _t29);
    }

    public static double orientedAngle_degenerate(double[] src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t0 = unitScale(normalX, normalY, normalZ);
        double _t1 = unitScale(otherX, otherY, otherZ);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = otherY * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = otherX * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = otherZ * _t1;
        double _t18 = _selfz * _t2;
        double _t25 = -(_t15 * _t16);
        double _t26 = -(_t13 * _t18);
        double _t27 = -(_t17 * _t14);
        double _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        double _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        double _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        double _t39 = unitScale(_t37, _t38, _t36);
        double _t45 = _t36 * _t39;
        double _t46 = _t37 * _t39;
        double _t47 = _t38 * _t39;
        return orientedAngle_degenerate_s226e1a45_1_fma(normalX, normalY, normalZ, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, java.lang.Math.fma(normalZ * _t0, _t45, java.lang.Math.fma(normalX * _t0, _t46, normalY * _t0 * _t47)));
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_mulAdd(double[] src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t0 = unitScale(normalX, normalY, normalZ);
        double _t1 = unitScale(otherX, otherY, otherZ);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = otherY * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = otherX * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = otherZ * _t1;
        double _t18 = _selfz * _t2;
        double _t36 = _t13 * _t14 - _t15 * _t16;
        double _t37 = _t17 * _t16 - _t13 * _t18;
        double _t38 = _t15 * _t18 - _t17 * _t14;
        double _t39 = unitScale(_t37, _t38, _t36);
        double _t45 = _t36 * _t39;
        double _t46 = _t37 * _t39;
        double _t47 = _t38 * _t39;
        return orientedAngle_degenerate_s226e1a45_1_mulAdd(normalX, normalY, normalZ, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, normalZ * _t0 * _t45 + (normalX * _t0 * _t46 + normalY * _t0 * _t47));
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_s226e1a45_1_fma(double normalX, double normalY, double normalZ, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47, double _t51) {
        double _t55 = Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : java.lang.Math.fma(normalZ, _t45, java.lang.Math.fma(normalX, _t46, normalY * _t47))) < 0.0 ? -_t55 : _t55;
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_s226e1a45_1_mulAdd(double normalX, double normalY, double normalZ, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47, double _t51) {
        double _t55 = Math.atan2(java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : normalZ * _t45 + (normalX * _t46 + normalY * _t47)) < 0.0 ? -_t55 : _t55;
    }

    public static double orientedAngle_degenerate(double[] src, int srcOffset, double[] other, int otherOffset, double[] normal, int normalOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_mulAdd(src, srcOffset, other, otherOffset, normal, normalOffset);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _normalz = normal[normalOffset + 2];
        double _t1 = unitScale(_otherx, _othery, _otherz);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = _othery * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = _otherx * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = _otherz * _t1;
        double _t18 = _selfz * _t2;
        double _t25 = -(_t15 * _t16);
        double _t26 = -(_t13 * _t18);
        double _t27 = -(_t17 * _t14);
        double _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        double _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        double _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        double _t39 = unitScale(_t37, _t38, _t36);
        return orientedAngle_degenerate_sabeca908_1_fma(_normalx, _normaly, _normalz, unitScale(_normalx, _normaly, _normalz), _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t36 * _t39, _t37 * _t39, _t38 * _t39);
    }

    /** {@code orientedAngle_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_mulAdd(double[] src, int srcOffset, double[] other, int otherOffset, double[] normal, int normalOffset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _otherx = other[otherOffset];
        double _othery = other[otherOffset + 1];
        double _otherz = other[otherOffset + 2];
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _normalz = normal[normalOffset + 2];
        double _t1 = unitScale(_otherx, _othery, _otherz);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = _othery * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = _otherx * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = _otherz * _t1;
        double _t18 = _selfz * _t2;
        double _t36 = _t13 * _t14 - _t15 * _t16;
        double _t37 = _t17 * _t16 - _t13 * _t18;
        double _t38 = _t15 * _t18 - _t17 * _t14;
        double _t39 = unitScale(_t37, _t38, _t36);
        return orientedAngle_degenerate_sabeca908_1_mulAdd(_normalx, _normaly, _normalz, unitScale(_normalx, _normaly, _normalz), _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t36 * _t39, _t37 * _t39, _t38 * _t39);
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_sabeca908_1_fma(double _normalx, double _normaly, double _normalz, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47) {
        double _t51 = java.lang.Math.fma(_normalz * _t0, _t45, java.lang.Math.fma(_normalx * _t0, _t46, _normaly * _t0 * _t47));
        double _t55 = Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : java.lang.Math.fma(_normalz, _t45, java.lang.Math.fma(_normalx, _t46, _normaly * _t47))) < 0.0 ? -_t55 : _t55;
    }

    /** Piece 2 of {@code orientedAngle_degenerate}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_sabeca908_1_mulAdd(double _normalx, double _normaly, double _normalz, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47) {
        double _t51 = _normalz * _t0 * _t45 + (_normalx * _t0 * _t46 + _normaly * _t0 * _t47);
        double _t55 = Math.atan2(java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : _normalz * _t45 + (_normalx * _t46 + _normaly * _t47)) < 0.0 ? -_t55 : _t55;
    }

    public static double[] triangleNormal_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X)), Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = p1Y * _t17;
        double _t29 = p2Y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = p1Z * _t17;
        double _t32 = p2Z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = p1X * _t17;
        double _t35 = p2X * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        return triangleNormal_degenerate_s299ec516_1_fma(dest, destOffset, _t39 * _t38, _t39 * _t36, _t39 * _t37);
    }

    /** {@code triangleNormal_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] triangleNormal_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X)), Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = p1Y * _t17;
        double _t29 = p2Y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = p1Z * _t17;
        double _t32 = p2Z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = p1X * _t17;
        double _t35 = p2X * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        return triangleNormal_degenerate_s299ec516_1_mulAdd(dest, destOffset, _t39 * _t38, _t39 * _t36, _t39 * _t37);
    }

    /**
     * Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code triangleNormal}; reached only through it.
     */
    private static double[] triangleNormal_degenerate_s299ec516_1_fma(double[] dest, int destOffset, double _t43, double _t44, double _t45) {
        double _t48 = java.lang.Math.fma(_t43, _t43, java.lang.Math.fma(_t44, _t44, _t45 * _t45));
        double _t49 = 1.0 / java.lang.Math.sqrt(_t48);
        if (_t48 != 0.0) {
            dest[destOffset] = _t49 * _t44;
            dest[destOffset + 1] = _t49 * _t45;
            dest[destOffset + 2] = _t49 * _t43;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    /**
     * Piece 2 of {@code triangleNormal_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code triangleNormal}; reached only through it.
     */
    private static double[] triangleNormal_degenerate_s299ec516_1_mulAdd(double[] dest, int destOffset, double _t43, double _t44, double _t45) {
        double _t48 = _t43 * _t43 + (_t44 * _t44 + _t45 * _t45);
        double _t49 = 1.0 / java.lang.Math.sqrt(_t48);
        if (_t48 != 0.0) {
            dest[destOffset] = _t49 * _t44;
            dest[destOffset + 1] = _t49 * _t45;
            dest[destOffset + 2] = _t49 * _t43;
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        return dest;
    }

    public static double[] triangleNormal_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        return triangleNormal_degenerate_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
    }

    /** {@code triangleNormal_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] triangleNormal_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _p1x = p1[p1Offset];
        double _p1y = p1[p1Offset + 1];
        double _p1z = p1[p1Offset + 2];
        double _p2x = p2[p2Offset];
        double _p2y = p2[p2Offset + 1];
        double _p2z = p2[p2Offset + 2];
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x)), Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = _p1y * _t17;
        double _t29 = _p2y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = _p1z * _t17;
        double _t32 = _p2z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = _p1x * _t17;
        double _t35 = _p2x * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        return triangleNormal_degenerate_s299ec516_1_fma(dest, destOffset, _t39 * _t38, _t39 * _t36, _t39 * _t37);
    }

    /** {@code triangleNormal_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] triangleNormal_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _p1x = p1[p1Offset];
        double _p1y = p1[p1Offset + 1];
        double _p1z = p1[p1Offset + 2];
        double _p2x = p2[p2Offset];
        double _p2y = p2[p2Offset + 1];
        double _p2z = p2[p2Offset + 2];
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x)), Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = _p1y * _t17;
        double _t29 = _p2y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = _p1z * _t17;
        double _t32 = _p2z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = _p1x * _t17;
        double _t35 = _p2x * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        return triangleNormal_degenerate_s299ec516_1_mulAdd(dest, destOffset, _t39 * _t38, _t39 * _t36, _t39 * _t37);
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
