// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link DoubleQuatOps} whose leading storage
 * parameter is a {@code double[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code DoubleQuatOps}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class DoubleQuatOpsKernelsArray {
    private DoubleQuatOpsKernelsArray() {}

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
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
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, targetX * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, targetY * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, targetZ * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, targetW * _t14);
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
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
        dest[destOffset] = _selfx * _t13 + targetX * _t14;
        dest[destOffset + 1] = _selfy * _t13 + targetY * _t14;
        dest[destOffset + 2] = _selfz * _t13 + targetZ * _t14;
        dest[destOffset + 3] = _selfw * _t13 + targetW * _t14;
        return dest;
    }

    public static double[] slerp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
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
        dest[destOffset] = java.lang.Math.fma(_selfx, _t13, _targetx * _t14);
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t13, _targety * _t14);
        dest[destOffset + 2] = java.lang.Math.fma(_selfz, _t13, _targetz * _t14);
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t13, _targetw * _t14);
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] slerp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] target, int targetOffset, double alpha) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _targetx = target[targetOffset];
        double _targety = target[targetOffset + 1];
        double _targetz = target[targetOffset + 2];
        double _targetw = target[targetOffset + 3];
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
        dest[destOffset] = _selfx * _t13 + _targetx * _t14;
        dest[destOffset + 1] = _selfy * _t13 + _targety * _t14;
        dest[destOffset + 2] = _selfz * _t13 + _targetz * _t14;
        dest[destOffset + 3] = _selfw * _t13 + _targetw * _t14;
        return dest;
    }

    public static double[] exp_degenerate(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return exp_degenerate_mulAdd(dest, destOffset, src, srcOffset);
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t3 = Math.min(Math.exp(0.5 * src[srcOffset + 3]), 1.7976931348623157E308);
        double _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0) {
            dest[destOffset] = _t3 * (_t3 * (_selfx * _t10));
            dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t10));
            dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t10));
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        dest[destOffset + 3] = _t3 * (Math.cosWithSin(_t6) * _t3);
        return dest;
    }

    /** {@code exp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] exp_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _t3 = Math.min(Math.exp(0.5 * src[srcOffset + 3]), 1.7976931348623157E308);
        double _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0) {
            dest[destOffset] = _t3 * (_t3 * (_selfx * _t10));
            dest[destOffset + 1] = _t3 * (_t3 * (_selfy * _t10));
            dest[destOffset + 2] = _t3 * (_t3 * (_selfz * _t10));
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        dest[destOffset + 3] = _t3 * (Math.cosWithSin(_t6) * _t3);
        return dest;
    }

    public static double[] pow_degenerate(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_fma(dest, destOffset, src, srcOffset, t);
        return pow_degenerate_mulAdd(dest, destOffset, src, srcOffset, t);
    }

    /** {@code pow_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] pow_degenerate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        double _t13 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(java.lang.Math.fma(_selfw, _selfw, _t2))))), 1.7976931348623157E308);
        double _t14 = Math.atan2(java.lang.Math.sqrt(_t2), _selfw) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t21, _t22, _t23;
        if (_t2 > 0.0) {
            _t21 = t * _selfz * _t14;
            _t22 = t * _selfx * _t14;
            _t23 = t * _selfy * _t14;
        } else {
            _t21 = t * 0.0;
            _t22 = t * 0.0;
            _t23 = t * 0.0;
        }
        double _t26 = java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, _t23 * _t23));
        double _t27 = java.lang.Math.sqrt(_t26);
        double _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0) {
            dest[destOffset] = _t13 * (_t13 * (_t22 * _t31));
            dest[destOffset + 1] = _t13 * (_t13 * (_t23 * _t31));
            dest[destOffset + 2] = _t13 * (_t13 * (_t21 * _t31));
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        dest[destOffset + 3] = _t13 * (Math.cosWithSin(_t27) * _t13);
        return dest;
    }

    /** {@code pow_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] pow_degenerate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double t) {
        double _selfx = src[srcOffset];
        double _selfy = src[srcOffset + 1];
        double _selfz = src[srcOffset + 2];
        double _selfw = src[srcOffset + 3];
        double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        double _t13 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(_selfw * _selfw + _t2)))), 1.7976931348623157E308);
        double _t14 = Math.atan2(java.lang.Math.sqrt(_t2), _selfw) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t21, _t22, _t23;
        if (_t2 > 0.0) {
            _t21 = t * _selfz * _t14;
            _t22 = t * _selfx * _t14;
            _t23 = t * _selfy * _t14;
        } else {
            _t21 = t * 0.0;
            _t22 = t * 0.0;
            _t23 = t * 0.0;
        }
        double _t26 = _t21 * _t21 + (_t22 * _t22 + _t23 * _t23);
        double _t27 = java.lang.Math.sqrt(_t26);
        double _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0) {
            dest[destOffset] = _t13 * (_t13 * (_t22 * _t31));
            dest[destOffset + 1] = _t13 * (_t13 * (_t23 * _t31));
            dest[destOffset + 2] = _t13 * (_t13 * (_t21 * _t31));
        } else {
            dest[destOffset] = 0.0;
            dest[destOffset + 1] = 0.0;
            dest[destOffset + 2] = 0.0;
        }
        dest[destOffset + 3] = _t13 * (Math.cosWithSin(_t27) * _t13);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return lookAlong_lh_s62f659ca_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 - _t21, _t32 + _t21);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return lookAlong_lh_s62f659ca_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 - _t21, _t32 + _t21);
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_1_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t41, double _t42) {
        double _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        double _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        double _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t31 - _t20));
        double _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0 + _t20 - _t31));
        return lookAlong_lh_s62f659ca_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t41, _t42, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t64)));
    }

    /**
     * Piece 2 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_1_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t41, double _t42) {
        double _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        double _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        double _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0 - _t31 - _t20));
        double _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0 + _t20 - _t31));
        return lookAlong_lh_s62f659ca_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t41, _t42, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t64)));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_2_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp3, double _sp1, double _sp2, double _sp0) {
        double _t112, _t113, _t114, _t115;
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5 * java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5 * java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5 * java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t114, _selfw * _t112) + java.lang.Math.fma(_selfy, _t115, -(_selfz * _t113));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t114, _selfz * _t112) + java.lang.Math.fma(_selfw, _t113, -_selfx * _t115);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t113, _selfw * _t115) + java.lang.Math.fma(_selfz, _t114, -(_selfy * _t112));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t114, -_selfx * _t112) - java.lang.Math.fma(_selfy, _t113, _selfz * _t115);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_s62f659ca_2_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp3, double _sp1, double _sp2, double _sp0) {
        double _t112, _t113, _t114, _t115;
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5 * java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5 * java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5 * java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t114 + _selfw * _t112 + (_selfy * _t115 - _selfz * _t113);
        dest[destOffset + 1] = _selfy * _t114 + _selfz * _t112 + (_selfw * _t113 - _selfx * _t115);
        dest[destOffset + 2] = _selfx * _t113 + _selfw * _t115 + (_selfz * _t114 - _selfy * _t112);
        dest[destOffset + 3] = _selfw * _t114 - _selfx * _t112 - (_selfy * _t113 + _selfz * _t115);
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return lookAlong_rh_s90611efc_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 + _t20, _t33 - _t20);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return lookAlong_rh_s90611efc_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 + _t20, _t33 - _t20);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s90611efc_1_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43, double _t44) {
        double _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        double _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21));
        double _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34));
        return lookAlong_rh_s90611efc_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t43, _t44, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s90611efc_1_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43, double _t44) {
        double _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        double _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21));
        double _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34));
        return lookAlong_rh_s90611efc_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t43, _t44, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s90611efc_2_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t23, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp3, double _sp1, double _sp2, double _sp0) {
        double _t114, _t115, _t116, _t117;
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5 * java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5 * java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5 * java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t116, _selfw * _t114) + java.lang.Math.fma(_selfy, _t117, -(_selfz * _t115));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t116, _selfz * _t114) + java.lang.Math.fma(_selfw, _t115, -_selfx * _t117);
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t115, _selfw * _t117) + java.lang.Math.fma(_selfz, _t116, -(_selfy * _t114));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t116, -_selfx * _t114) - java.lang.Math.fma(_selfy, _t115, _selfz * _t117);
        return dest;
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s90611efc_2_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t23, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp3, double _sp1, double _sp2, double _sp0) {
        double _t114, _t115, _t116, _t117;
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5 * java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5 * java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5 * java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = _selfx * _t116 + _selfw * _t114 + (_selfy * _t117 - _selfz * _t115);
        dest[destOffset + 1] = _selfy * _t116 + _selfz * _t114 + (_selfw * _t115 - _selfx * _t117);
        dest[destOffset + 2] = _selfx * _t115 + _selfw * _t117 + (_selfz * _t116 - _selfy * _t114);
        dest[destOffset + 3] = _selfw * _t116 - _selfx * _t114 - (_selfy * _t115 + _selfz * _t117);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_lh_sf22bfa3e_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0 / java.lang.Math.sqrt(_t26));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_lh_sf22bfa3e_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0 / java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_sf22bfa3e_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t26, double _t27) {
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        double _t34 = -_t32;
        double _t35 = -_t33;
        double _t36 = -_t31;
        double _t37 = 1.0 + _t31;
        double _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        double _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t31 - _t20));
        return lookAlong_lh_sf22bfa3e_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), _t65, _t66, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0 + _t20 - _t31)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_sf22bfa3e_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t26, double _t27) {
        double _t31, _t32, _t33;
        if (_t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        double _t34 = -_t32;
        double _t35 = -_t33;
        double _t36 = -_t31;
        double _t37 = 1.0 + _t31;
        double _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        double _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0 - _t31 - _t20));
        return lookAlong_lh_sf22bfa3e_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20)), _t65, _t66, _t36 * _t20 + (_t32 * _t21 + (1.0 + _t20 - _t31)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_2_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp3, double _sp1) {
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t67));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t64));
        double _t112, _t113, _t114, _t115;
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5 * java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5 * java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5 * java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t114, _selfw * _t112) + java.lang.Math.fma(_selfy, _t115, -(_selfz * _t113));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t114, _selfz * _t112) + java.lang.Math.fma(_selfw, _t113, -_selfx * _t115);
        return lookAlong_lh_sf22bfa3e_3_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t112, _t113, _t114, _t115);
    }

    /**
     * Piece 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_2_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp3, double _sp1) {
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t67));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t64));
        double _t112, _t113, _t114, _t115;
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0) {
            _t112 = _sp0 * _t58;
            _t113 = _sp0 * _t41;
            _t114 = 0.5 * java.lang.Math.sqrt(_t64);
            _t115 = _sp0 * _t62;
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                _t112 = 0.5 * java.lang.Math.sqrt(_t65);
                _t113 = _sp3 * _t61;
                _t114 = _sp3 * _t58;
                _t115 = _sp3 * _t42;
            } else {
                if (_t53 > _t20) {
                    _t112 = _sp1 * _t61;
                    _t113 = 0.5 * java.lang.Math.sqrt(_t66);
                    _t114 = _sp1 * _t41;
                    _t115 = _sp1 * _t59;
                } else {
                    _t112 = _sp2 * _t42;
                    _t113 = _sp2 * _t59;
                    _t114 = _sp2 * _t62;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t67);
                }
            }
        }
        dest[destOffset] = _selfx * _t114 + _selfw * _t112 + (_selfy * _t115 - _selfz * _t113);
        dest[destOffset + 1] = _selfy * _t114 + _selfz * _t112 + (_selfw * _t113 - _selfx * _t115);
        return lookAlong_lh_sf22bfa3e_3_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t112, _t113, _t114, _t115);
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_3_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t112, double _t113, double _t114, double _t115) {
        dest[destOffset + 2] = java.lang.Math.fma(_selfx, _t113, _selfw * _t115) + java.lang.Math.fma(_selfz, _t114, -(_selfy * _t112));
        dest[destOffset + 3] = java.lang.Math.fma(_selfw, _t114, -_selfx * _t112) - java.lang.Math.fma(_selfy, _t113, _selfz * _t115);
        return dest;
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 4 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_lh_sf22bfa3e_3_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t112, double _t113, double _t114, double _t115) {
        dest[destOffset + 2] = _selfx * _t113 + _selfw * _t115 + (_selfz * _t114 - _selfy * _t112);
        dest[destOffset + 3] = _selfw * _t114 - _selfx * _t112 - (_selfy * _t113 + _selfz * _t115);
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_rh_s497d3370_1_fma(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0 / java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_rh_s497d3370_1_mulAdd(dest, destOffset, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0 / java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s497d3370_1_fma(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t28, double _t29) {
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        double _t36 = -_t34;
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        return lookAlong_rh_s497d3370_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21)), _t67, java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21)), java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s497d3370_1_mulAdd(double[] dest, int destOffset, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t28, double _t29) {
        double _t33, _t34, _t35;
        if (_t28 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        double _t36 = -_t34;
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        return lookAlong_rh_s497d3370_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21)), _t67, _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21)), _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s497d3370_2_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t23, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp3) {
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t68));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t69));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t66));
        double _t114, _t115, _t116, _t117;
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5 * java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5 * java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5 * java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = java.lang.Math.fma(_selfx, _t116, _selfw * _t114) + java.lang.Math.fma(_selfy, _t117, -(_selfz * _t115));
        dest[destOffset + 1] = java.lang.Math.fma(_selfy, _t116, _selfz * _t114) + java.lang.Math.fma(_selfw, _t115, -_selfx * _t117);
        return lookAlong_lh_sf22bfa3e_3_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t114, _t115, _t116, _t117);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private static double[] lookAlong_rh_s497d3370_2_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t23, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp3) {
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t68));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t69));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t66));
        double _t114, _t115, _t116, _t117;
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0) {
            _t114 = _sp0 * _t60;
            _t115 = _sp0 * _t43;
            _t116 = 0.5 * java.lang.Math.sqrt(_t66);
            _t117 = _sp0 * _t64;
        } else {
            if (_t34 > Math.max(_t55, _t23)) {
                _t114 = 0.5 * java.lang.Math.sqrt(_t67);
                _t115 = _sp3 * _t63;
                _t116 = _sp3 * _t60;
                _t117 = _sp3 * _t44;
            } else {
                if (_t55 > _t23) {
                    _t114 = _sp1 * _t63;
                    _t115 = 0.5 * java.lang.Math.sqrt(_t68);
                    _t116 = _sp1 * _t43;
                    _t117 = _sp1 * _t61;
                } else {
                    _t114 = _sp2 * _t44;
                    _t115 = _sp2 * _t61;
                    _t116 = _sp2 * _t64;
                    _t117 = 0.5 * java.lang.Math.sqrt(_t69);
                }
            }
        }
        dest[destOffset] = _selfx * _t116 + _selfw * _t114 + (_selfy * _t117 - _selfz * _t115);
        dest[destOffset + 1] = _selfy * _t116 + _selfz * _t114 + (_selfw * _t115 - _selfx * _t117);
        return lookAlong_lh_sf22bfa3e_3_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t114, _t115, _t116, _t117);
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return lookAlong_lh_s62f659ca_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 - _t21, _t32 + _t21);
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return lookAlong_lh_s62f659ca_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 - _t21, _t32 + _t21);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return lookAlong_rh_s63fca90f_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 + _t20);
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return lookAlong_rh_s63fca90f_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t20, _t21, _t22, -_t21, -_t22, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 + _t20);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s63fca90f_1_fma(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43) {
        double _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        double _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21));
        double _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34));
        return lookAlong_rh_s90611efc_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t43, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_s63fca90f_1_mulAdd(double[] dest, int destOffset, double _selfx, double _selfy, double _selfz, double _selfw, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43) {
        double _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        double _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21));
        double _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34));
        return lookAlong_rh_s90611efc_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t43, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_lh_s94d34645_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0 / java.lang.Math.sqrt(_t26));
    }

    /** {@code lookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_lh_s94d34645_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, _t26, 1.0 / java.lang.Math.sqrt(_t26));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_s94d34645_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t26, double _t27) {
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        double _t34 = -_t32;
        double _t35 = -_t33;
        double _t36 = -_t31;
        double _t37 = 1.0 + _t31;
        double _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        double _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t31 - _t20));
        return lookAlong_lh_sf22bfa3e_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20)), _t65, _t66, java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0 + _t20 - _t31)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_lh_s94d34645_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t26, double _t27) {
        double _t31, _t32, _t33;
        if (_t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        double _t34 = -_t32;
        double _t35 = -_t33;
        double _t36 = -_t31;
        double _t37 = 1.0 + _t31;
        double _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        double _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0 - _t31 - _t20));
        return lookAlong_lh_sf22bfa3e_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t31, _t34, _t32 - _t21, _t32 + _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20)), _t65, _t66, _t36 * _t20 + (_t32 * _t21 + (1.0 + _t20 - _t31)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)));
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        return lookAlong_rh_sa2728713_1_fma(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0 / java.lang.Math.sqrt(_t28));
    }

    /** {@code lookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _dirz = dir[dirOffset + 2];
        double _upx = up[upOffset];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        return lookAlong_rh_sa2728713_1_mulAdd(dest, destOffset, epsilon, _upx, _upy, _upz, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], _t17, _t18, _t19, _t20, _t21, _t22, -_t21, -_t22, _t28, 1.0 / java.lang.Math.sqrt(_t28));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_sa2728713_1_fma(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t28, double _t29) {
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        double _t36 = -_t34;
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        return lookAlong_rh_s497d3370_2_fma(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t24)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t24)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21)), _t67, java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21)), java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static double[] lookAlong_rh_sa2728713_1_mulAdd(double[] dest, int destOffset, double epsilon, double _upx, double _upy, double _upz, double _selfx, double _selfy, double _selfz, double _selfw, double _t17, double _t18, double _t19, double _t20, double _t21, double _t22, double _t23, double _t24, double _t28, double _t29) {
        double _t33, _t34, _t35;
        if (_t28 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        double _t36 = -_t34;
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        return lookAlong_rh_s497d3370_2_mulAdd(dest, destOffset, _selfx, _selfy, _selfz, _selfw, _t20, _t21, _t23, _t33, _t34, _t36, _t33 + _t20, _t33 - _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t24), _t34 * _t22 + (_t38 * _t20 + _t24), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21)), _t67, _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21)), _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_fma(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t41, double _t42, double _t53) {
        double _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        double _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        double _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t31 - _t20));
        double _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0 + _t20 - _t31));
        return makeRotationLookAlong_lh_s4a191ef7_2_fma(dest, destOffset, _t20, _t21, _t31, _t34, _t41, _t42, _t53, java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t64)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36, double _t37, double _t41, double _t42, double _t53) {
        double _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        double _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        double _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0 - _t31 - _t20));
        double _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0 + _t20 - _t31));
        return makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(dest, destOffset, _t20, _t21, _t31, _t34, _t41, _t42, _t53, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t64)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_2_fma(double[] dest, int destOffset, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t31 + _t20)) > 0.0) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t31, double _t34, double _t41, double _t42, double _t53, double _t58, double _t59, double _t61, double _t62, double _t64, double _t65, double _t66, double _t67, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t31 * _t20 + (_t34 * _t21 + (_t31 + _t20)) > 0.0) {
            dest[destOffset] = _sp0 * _t58;
            dest[destOffset + 1] = _sp0 * _t42;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t64);
        } else {
            if (_t31 > Math.max(_t53, _t20)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t65);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t41;
                dest[destOffset + 3] = _sp3 * _t58;
            } else {
                if (_t53 > _t20) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t66);
                    dest[destOffset + 2] = _sp1 * _t59;
                    dest[destOffset + 3] = _sp1 * _t42;
                } else {
                    dest[destOffset] = _sp2 * _t41;
                    dest[destOffset + 1] = _sp2 * _t59;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t67);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_fma(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43, double _t44, double _t55) {
        double _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        double _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21));
        double _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34));
        return makeRotationLookAlong_rh_s4129997d_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, _t55, java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_1_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36, double _t37, double _t38, double _t39, double _t43, double _t44, double _t55) {
        double _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        double _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21));
        double _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34));
        return makeRotationLookAlong_rh_s4129997d_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t43, _t44, _t55, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_2_fma(double[] dest, int destOffset, double _t20, double _t21, double _t24, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t34 - _t21)) > 0.0) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
        return dest;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 4
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s4129997d_2_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t24, double _t33, double _t34, double _t36, double _t43, double _t44, double _t55, double _t60, double _t61, double _t63, double _t64, double _t66, double _t67, double _t68, double _t69, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t33 * _t20 + (_t36 * _t21 + (_t34 - _t21)) > 0.0) {
            dest[destOffset] = _sp0 * _t60;
            dest[destOffset + 1] = _sp0 * _t44;
            dest[destOffset + 2] = _sp0 * _t64;
            dest[destOffset + 3] = 0.5 * java.lang.Math.sqrt(_t66);
        } else {
            if (_t34 > Math.max(_t55, _t24)) {
                dest[destOffset] = 0.5 * java.lang.Math.sqrt(_t67);
                dest[destOffset + 1] = _sp3 * _t63;
                dest[destOffset + 2] = _sp3 * _t43;
                dest[destOffset + 3] = _sp3 * _t60;
            } else {
                if (_t55 > _t24) {
                    dest[destOffset] = _sp1 * _t63;
                    dest[destOffset + 1] = 0.5 * java.lang.Math.sqrt(_t68);
                    dest[destOffset + 2] = _sp1 * _t61;
                    dest[destOffset + 3] = _sp1 * _t44;
                } else {
                    dest[destOffset] = _sp2 * _t43;
                    dest[destOffset + 1] = _sp2 * _t61;
                    dest[destOffset + 2] = 0.5 * java.lang.Math.sqrt(_t69);
                    dest[destOffset + 3] = _sp2 * _t64;
                }
            }
        }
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_fma(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36) {
        double _t37 = 1.0 + _t31;
        double _t64 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, _t37 + _t20));
        double _t65 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, _t37 - _t20));
        double _t66 = java.lang.Math.fma(_t31, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t31 - _t20));
        double _t67 = java.lang.Math.fma(_t36, _t20, java.lang.Math.fma(_t32, _t21, 1.0 + _t20 - _t31));
        return makeRotationLookAlong_lh_s4a191ef7_2_fma(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t31, _t22, _t22)), java.lang.Math.fma(_t33, _t21, java.lang.Math.fma(_t36, _t22, _t22)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t33)), java.lang.Math.fma(_t32, _t22, java.lang.Math.fma(_t35, _t20, _t35)), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t64)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_lh_s3b595b05_1_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t31, double _t32, double _t33, double _t34, double _t35, double _t36) {
        double _t37 = 1.0 + _t31;
        double _t64 = _t31 * _t20 + (_t34 * _t21 + (_t37 + _t20));
        double _t65 = _t36 * _t20 + (_t32 * _t21 + (_t37 - _t20));
        double _t66 = _t31 * _t20 + (_t34 * _t21 + (1.0 - _t31 - _t20));
        double _t67 = _t36 * _t20 + (_t32 * _t21 + (1.0 + _t20 - _t31));
        return makeRotationLookAlong_lh_s4a191ef7_2_mulAdd(dest, destOffset, _t20, _t21, _t31, _t34, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21, _t35 * _t21 + (_t31 * _t22 + _t22), _t33 * _t21 + (_t36 * _t22 + _t22), _t32 * _t22 + (_t35 * _t20 + _t33), _t32 * _t22 + (_t35 * _t20 + _t35), _t64, _t65, _t66, _t67, 0.5 * (1.0 / java.lang.Math.sqrt(_t64)), 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)), 0.5 * (1.0 / java.lang.Math.sqrt(_t65)));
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_fma(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36) {
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t66 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, _t39 - _t21));
        double _t67 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, _t39 + _t21));
        double _t68 = java.lang.Math.fma(_t33, _t20, java.lang.Math.fma(_t36, _t21, 1.0 - _t34 + _t21));
        double _t69 = java.lang.Math.fma(_t37, _t20, java.lang.Math.fma(_t34, _t21, 1.0 - _t21 - _t34));
        return makeRotationLookAlong_rh_s4129997d_2_fma(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21), java.lang.Math.fma(_t36, _t22, java.lang.Math.fma(_t35, _t20, _t23)), java.lang.Math.fma(_t34, _t22, java.lang.Math.fma(_t38, _t20, _t23)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t35)), java.lang.Math.fma(_t35, _t21, java.lang.Math.fma(_t37, _t22, _t38)), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static double[] makeRotationLookAlong_rh_s1e83df63_1_mulAdd(double[] dest, int destOffset, double _t20, double _t21, double _t22, double _t23, double _t24, double _t33, double _t34, double _t35, double _t36) {
        double _t37 = -_t33;
        double _t38 = -_t35;
        double _t39 = 1.0 + _t34;
        double _t66 = _t33 * _t20 + (_t36 * _t21 + (_t39 - _t21));
        double _t67 = _t37 * _t20 + (_t34 * _t21 + (_t39 + _t21));
        double _t68 = _t33 * _t20 + (_t36 * _t21 + (1.0 - _t34 + _t21));
        double _t69 = _t37 * _t20 + (_t34 * _t21 + (1.0 - _t21 - _t34));
        return makeRotationLookAlong_rh_s4129997d_2_mulAdd(dest, destOffset, _t20, _t21, _t24, _t33, _t34, _t36, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21, _t36 * _t22 + (_t35 * _t20 + _t23), _t34 * _t22 + (_t38 * _t20 + _t23), _t35 * _t21 + (_t37 * _t22 + _t35), _t35 * _t21 + (_t37 * _t22 + _t38), _t66, _t67, _t68, _t69, 0.5 * (1.0 / java.lang.Math.sqrt(_t66)), 0.5 * (1.0 / java.lang.Math.sqrt(_t68)), 0.5 * (1.0 / java.lang.Math.sqrt(_t69)), 0.5 * (1.0 / java.lang.Math.sqrt(_t67)));
    }

    public static double[] makeRotationLookAlong_lh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_lh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 + _t21, _t32 - _t21, java.lang.Math.fma(_t31, _t20, -(_t32 * _t21)));
    }

    /** {@code makeRotationLookAlong_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_lh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(upX, upY, dirX, dirY);
        double _t18 = _t9 * detCold(upY, upZ, dirY, dirZ);
        double _t19 = _t9 * detCold(upZ, upX, dirZ, dirX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirZ * _t9;
            _t21 = dirX * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s4a191ef7_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31, 1.0 + _t31, _t32 + _t21, _t32 - _t21, _t31 * _t20 - _t32 * _t21);
    }

    public static double[] makeRotationLookAlong_rh(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationLookAlong_rh_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 - _t20, _t33 + _t20, java.lang.Math.fma(_t33, _t20, _t34 * -_t21));
    }

    /** {@code makeRotationLookAlong_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeRotationLookAlong_rh_mulAdd(double[] dest, int destOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(dirX, dirY, upX, upY);
        double _t18 = _t9 * detCold(dirY, dirZ, upY, upZ);
        double _t19 = _t9 * detCold(dirZ, dirX, upZ, upX);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = dirX * _t9;
            _t21 = dirZ * _t9;
            _t22 = dirY * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s4129997d_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34, -_t33, -_t35, 1.0 + _t34, _t33 - _t20, _t33 + _t20, _t33 * _t20 - _t34 * _t21);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s3b595b05_1_fma(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_upx, _upy, _dirx, _diry);
        double _t18 = _t9 * detCold(_upy, _upz, _diry, _dirz);
        double _t19 = _t9 * detCold(_upz, _upx, _dirz, _dirx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirz * _t9;
            _t21 = _dirx * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t26 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t26);
        double _t31, _t32, _t33;
        if (_t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t31 = _t27 * _t18;
            _t32 = _t27 * _t17;
            _t33 = _t27 * _t19;
        } else {
            _t31 = 0.0;
            _t32 = 0.0;
            _t33 = 0.0;
        }
        return makeRotationLookAlong_lh_s3b595b05_1_mulAdd(dest, destOffset, _t20, _t21, _t22, _t31, _t32, _t33, -_t32, -_t33, -_t31);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19));
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308)) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s1e83df63_1_fma(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34);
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
        double _t9 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t17 = _t9 * detCold(_dirx, _diry, _upx, _upy);
        double _t18 = _t9 * detCold(_diry, _dirz, _upy, _upz);
        double _t19 = _t9 * detCold(_dirz, _dirx, _upz, _upx);
        double _t20, _t21, _t22;
        if (_t7 != 0.0) {
            _t20 = _dirx * _t9;
            _t21 = _dirz * _t9;
            _t22 = _diry * _t9;
        } else {
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 0.0;
        }
        double _t28 = _t17 * _t17 + (_t18 * _t18 + _t19 * _t19);
        double _t29 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t33, _t34, _t35;
        if (_t28 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308) {
            _t33 = _t29 * _t17;
            _t34 = _t29 * _t18;
            _t35 = _t29 * _t19;
        } else {
            _t33 = 0.0;
            _t34 = 0.0;
            _t35 = 0.0;
        }
        return makeRotationLookAlong_rh_s1e83df63_1_mulAdd(dest, destOffset, _t20, _t21, _t22, -_t22, -_t21, _t33, _t34, _t35, -_t34);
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
}
