// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

import org.joml2.internal.types.Double2Impl;
import org.joml2.internal.types.Double3Impl;

public final class IntersectionGend {
    private IntersectionGend() {}

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail_fma(double v0X, double v0Y, double v0Z, double _t6, double _t7, double _t8, double v1X, double v1Y, double v1Z, double _t3, double _t5, double _t1, double v2X, double v2Y, double v2Z, double _t72, double pX, double _t45, double pY, double _t44, double pZ, double _t46) {
        double _t0 = pZ - v0Z;
        double _t2 = pX - v0X;
        double _t4 = pY - v0Y;
        double _t54 = java.lang.Math.fma(_t0, _t1, java.lang.Math.fma(_t2, _t3, _t4 * _t5));
        double _t55 = java.lang.Math.fma(_t0, _t6, java.lang.Math.fma(_t2, _t7, _t4 * _t8));
        int _k = 0;
        double _e0 = 0.0;
        double _e1 = 0.0;
        double _e2 = 0.0;
        if ((_t54 <= 0.0) && (_t55 <= 0.0)) {
            _e0 = v0X;
            _e1 = v0Y;
            _e2 = v0Z;
            _k = 1;
        }
        return closestPointOnTriangle_sae0803d_tail2_fma(_k, _e0, _e1, _e2, _t6, _t7, _t8, v1X, v1Y, v1Z, _t54, v0X, _t3, v0Y, _t5, v0Z, _t1, v2X, v2Y, v2Z, _t55, _t72, pX, _t45, pY, _t44, pZ, _t46, _t2, _t4, _t0);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail_mulAdd(double v0X, double v0Y, double v0Z, double _t6, double _t7, double _t8, double v1X, double v1Y, double v1Z, double _t3, double _t5, double _t1, double v2X, double v2Y, double v2Z, double _t72, double pX, double _t45, double pY, double _t44, double pZ, double _t46) {
        double _t0 = pZ - v0Z;
        double _t2 = pX - v0X;
        double _t4 = pY - v0Y;
        double _t54 = _t0 * _t1 + (_t2 * _t3 + _t4 * _t5);
        double _t55 = _t0 * _t6 + (_t2 * _t7 + _t4 * _t8);
        int _k = 0;
        double _e0 = 0.0;
        double _e1 = 0.0;
        double _e2 = 0.0;
        if ((_t54 <= 0.0) && (_t55 <= 0.0)) {
            _e0 = v0X;
            _e1 = v0Y;
            _e2 = v0Z;
            _k = 1;
        }
        return closestPointOnTriangle_sae0803d_tail2_mulAdd(_k, _e0, _e1, _e2, _t6, _t7, _t8, v1X, v1Y, v1Z, _t54, v0X, _t3, v0Y, _t5, v0Z, _t1, v2X, v2Y, v2Z, _t55, _t72, pX, _t45, pY, _t44, pZ, _t46, _t2, _t4, _t0);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail2_fma(int _k, double _e0, double _e1, double _e2, double _t6, double _t7, double _t8, double v1X, double v1Y, double v1Z, double _t54, double v0X, double _t3, double v0Y, double _t5, double v0Z, double _t1, double v2X, double v2Y, double v2Z, double _t55, double _t72, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t2, double _t4, double _t0) {
        double _t9 = pZ - v1Z;
        double _t10 = pX - v1X;
        double _t11 = pY - v1Y;
        double _t56 = java.lang.Math.fma(_t9, _t1, java.lang.Math.fma(_t10, _t3, _t11 * _t5));
        if (_k == 0) {
            if ((_t56 >= 0.0) && (java.lang.Math.fma(_t9, _t6, java.lang.Math.fma(_t10, _t7, _t11 * _t8)) <= _t56)) {
                _e0 = v1X;
                _e1 = v1Y;
                _e2 = v1Z;
                _k = 2;
            }
        }
        return closestPointOnTriangle_sae0803d_tail3_fma(_k, _e0, _e1, _e2, _t9, _t10, _t11, _t54, _t56, v0X, _t3, v0Y, _t5, v0Z, _t1, v2X, v2Y, v2Z, _t55, _t7, _t8, _t6, _t72, v1X, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, _t2, _t4, _t0);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail2_mulAdd(int _k, double _e0, double _e1, double _e2, double _t6, double _t7, double _t8, double v1X, double v1Y, double v1Z, double _t54, double v0X, double _t3, double v0Y, double _t5, double v0Z, double _t1, double v2X, double v2Y, double v2Z, double _t55, double _t72, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t2, double _t4, double _t0) {
        double _t9 = pZ - v1Z;
        double _t10 = pX - v1X;
        double _t11 = pY - v1Y;
        double _t56 = _t9 * _t1 + (_t10 * _t3 + _t11 * _t5);
        if (_k == 0) {
            if ((_t56 >= 0.0) && (_t9 * _t6 + (_t10 * _t7 + _t11 * _t8) <= _t56)) {
                _e0 = v1X;
                _e1 = v1Y;
                _e2 = v1Z;
                _k = 2;
            }
        }
        return closestPointOnTriangle_sae0803d_tail3_mulAdd(_k, _e0, _e1, _e2, _t9, _t10, _t11, _t54, _t56, v0X, _t3, v0Y, _t5, v0Z, _t1, v2X, v2Y, v2Z, _t55, _t7, _t8, _t6, _t72, v1X, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, _t2, _t4, _t0);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail3_fma(int _k, double _e0, double _e1, double _e2, double _t9, double _t10, double _t11, double _t54, double _t56, double v0X, double _t3, double v0Y, double _t5, double v0Z, double _t1, double v2X, double v2Y, double v2Z, double _t55, double _t7, double _t8, double _t6, double _t72, double v1X, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t2, double _t4, double _t0) {
        double _t66 = java.lang.Math.fma(_t2, _t44, -(_t4 * _t45));
        double _t67 = java.lang.Math.fma(_t4, _t46, -(_t0 * _t44));
        double _t68 = java.lang.Math.fma(_t0, _t45, -(_t2 * _t46));
        if (_k == 0) {
            double _t57 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
            double _sp0 = _t54 / _t57;
            if ((-java.lang.Math.fma(_t9, _t66, java.lang.Math.fma(_t10, _t67, _t11 * _t68)) <= 0.0) && ((_t54 >= 0.0) && ((_t56 <= 0.0) && (_t57 > 0.0)))) {
                _e0 = v0X + _sp0 * _t3;
                _e1 = v0Y + _sp0 * _t5;
                _e2 = v0Z + _sp0 * _t1;
                _k = 3;
            }
        }
        return closestPointOnTriangle_sae0803d_tail4_fma(_k, _e0, _e1, _e2, _t1, _t3, _t5, v2X, v2Y, v2Z, _t66, _t67, _t68, _t55, v0X, _t7, v0Y, _t8, v0Z, _t6, _t11, _t9, _t72, v1X, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, _t10, _t0, _t2, _t4);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail3_mulAdd(int _k, double _e0, double _e1, double _e2, double _t9, double _t10, double _t11, double _t54, double _t56, double v0X, double _t3, double v0Y, double _t5, double v0Z, double _t1, double v2X, double v2Y, double v2Z, double _t55, double _t7, double _t8, double _t6, double _t72, double v1X, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t2, double _t4, double _t0) {
        double _t66 = _t2 * _t44 - _t4 * _t45;
        double _t67 = _t4 * _t46 - _t0 * _t44;
        double _t68 = _t0 * _t45 - _t2 * _t46;
        if (_k == 0) {
            double _t57 = _t1 * _t1 + (_t3 * _t3 + _t5 * _t5);
            double _sp0 = _t54 / _t57;
            if ((-(_t9 * _t66 + (_t10 * _t67 + _t11 * _t68)) <= 0.0) && ((_t54 >= 0.0) && ((_t56 <= 0.0) && (_t57 > 0.0)))) {
                _e0 = v0X + _sp0 * _t3;
                _e1 = v0Y + _sp0 * _t5;
                _e2 = v0Z + _sp0 * _t1;
                _k = 3;
            }
        }
        return closestPointOnTriangle_sae0803d_tail4_mulAdd(_k, _e0, _e1, _e2, _t1, _t3, _t5, v2X, v2Y, v2Z, _t66, _t67, _t68, _t55, v0X, _t7, v0Y, _t8, v0Z, _t6, _t11, _t9, _t72, v1X, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, _t10, _t0, _t2, _t4);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail4_fma(int _k, double _e0, double _e1, double _e2, double _t1, double _t3, double _t5, double v2X, double v2Y, double v2Z, double _t66, double _t67, double _t68, double _t55, double v0X, double _t7, double v0Y, double _t8, double v0Z, double _t6, double _t11, double _t9, double _t72, double v1X, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t10, double _t0, double _t2, double _t4) {
        double _t12 = pZ - v2Z;
        double _t13 = pX - v2X;
        double _t14 = pY - v2Y;
        if (_k == 0) {
            double _t58 = java.lang.Math.fma(_t12, _t6, java.lang.Math.fma(_t13, _t7, _t14 * _t8));
            double _t59 = java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            double _sp1 = _t55 / _t59;
            if ((_t58 >= 0.0) && (java.lang.Math.fma(_t12, _t1, java.lang.Math.fma(_t13, _t3, _t14 * _t5)) <= _t58)) {
                _e0 = v2X;
                _e1 = v2Y;
                _e2 = v2Z;
                _k = 4;
            } else if ((java.lang.Math.fma(_t12, _t66, java.lang.Math.fma(_t13, _t67, _t14 * _t68)) <= 0.0) && ((_t55 >= 0.0) && ((_t58 <= 0.0) && (_t59 > 0.0)))) {
                _e0 = v0X + _sp1 * _t7;
                _e1 = v0Y + _sp1 * _t8;
                _e2 = v0Z + _sp1 * _t6;
                _k = 5;
            }
        }
        return closestPointOnTriangle_sae0803d_tail5_fma(_k, _e0, _e1, _e2, _t11, _t68, _t9, _t66, _t67, _t72, _t13, v1X, v2X, _t6, _t8, _t14, _t5, _t12, _t1, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, v2Z, v2Y, _t10, _t0, _t2, _t4);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail4_mulAdd(int _k, double _e0, double _e1, double _e2, double _t1, double _t3, double _t5, double v2X, double v2Y, double v2Z, double _t66, double _t67, double _t68, double _t55, double v0X, double _t7, double v0Y, double _t8, double v0Z, double _t6, double _t11, double _t9, double _t72, double v1X, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double _t10, double _t0, double _t2, double _t4) {
        double _t12 = pZ - v2Z;
        double _t13 = pX - v2X;
        double _t14 = pY - v2Y;
        if (_k == 0) {
            double _t58 = _t12 * _t6 + (_t13 * _t7 + _t14 * _t8);
            double _t59 = _t6 * _t6 + (_t7 * _t7 + _t8 * _t8);
            double _sp1 = _t55 / _t59;
            if ((_t58 >= 0.0) && (_t12 * _t1 + (_t13 * _t3 + _t14 * _t5) <= _t58)) {
                _e0 = v2X;
                _e1 = v2Y;
                _e2 = v2Z;
                _k = 4;
            } else if ((_t12 * _t66 + (_t13 * _t67 + _t14 * _t68) <= 0.0) && ((_t55 >= 0.0) && ((_t58 <= 0.0) && (_t59 > 0.0)))) {
                _e0 = v0X + _sp1 * _t7;
                _e1 = v0Y + _sp1 * _t8;
                _e2 = v0Z + _sp1 * _t6;
                _k = 5;
            }
        }
        return closestPointOnTriangle_sae0803d_tail5_mulAdd(_k, _e0, _e1, _e2, _t11, _t68, _t9, _t66, _t67, _t72, _t13, v1X, v2X, _t6, _t8, _t14, _t5, _t12, _t1, v1Y, v1Z, pX, _t45, pY, _t44, pZ, _t46, v2Z, v2Y, _t10, _t0, _t2, _t4);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail5_fma(int _k, double _e0, double _e1, double _e2, double _t11, double _t68, double _t9, double _t66, double _t67, double _t72, double _t13, double v1X, double v2X, double _t6, double _t8, double _t14, double _t5, double _t12, double _t1, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double v2Z, double v2Y, double _t10, double _t0, double _t2, double _t4) {
        if (_k == 0) {
            double _t15 = v2X - v1X;
            double _t16 = v2Z - v1Z;
            double _t17 = v2Y - v1Y;
            double _t18 = -_t14;
            double _t19 = -_t12;
            double _t60 = java.lang.Math.fma(_t16, _t16, java.lang.Math.fma(_t15, _t15, _t17 * _t17));
            double _t64 = java.lang.Math.fma(_t10, _t15, java.lang.Math.fma(-_t9, _t1, java.lang.Math.fma(-_t11, _t5, java.lang.Math.fma(_t11, _t8, _t9 * _t6))));
            double _sp2 = _t64 / _t60;
            double _sp3 = java.lang.Math.fma(_t0, _t46, java.lang.Math.fma(_t2, _t45, _t4 * _t44)) / _t72;
            if ((java.lang.Math.fma(_t11, _t68, java.lang.Math.fma(_t9, _t66, java.lang.Math.fma(_t18, _t68, java.lang.Math.fma(_t19, _t66, java.lang.Math.fma(_t15, _t67, _t72))))) <= 0.0) && ((_t64 >= 0.0) && ((java.lang.Math.fma(_t13, v1X - v2X, java.lang.Math.fma(_t19, _t6, java.lang.Math.fma(_t18, _t8, java.lang.Math.fma(_t14, _t5, _t12 * _t1)))) >= 0.0) && (_t60 > 0.0)))) {
                _e0 = v1X + _t15 * _sp2;
                _e1 = v1Y + _t17 * _sp2;
                _e2 = v1Z + _t16 * _sp2;
            } else {
                _e0 = pX - _sp3 * _t45;
                _e1 = pY - _sp3 * _t44;
                _e2 = pZ - _sp3 * _t46;
            }
        }
        return Joml.double3(_e0, _e1, _e2);
    }

    /** Private tail of {@code closestPointOnTriangle}; reached only through it. */
    private static Double3 closestPointOnTriangle_sae0803d_tail5_mulAdd(int _k, double _e0, double _e1, double _e2, double _t11, double _t68, double _t9, double _t66, double _t67, double _t72, double _t13, double v1X, double v2X, double _t6, double _t8, double _t14, double _t5, double _t12, double _t1, double v1Y, double v1Z, double pX, double _t45, double pY, double _t44, double pZ, double _t46, double v2Z, double v2Y, double _t10, double _t0, double _t2, double _t4) {
        if (_k == 0) {
            double _t15 = v2X - v1X;
            double _t16 = v2Z - v1Z;
            double _t17 = v2Y - v1Y;
            double _t18 = -_t14;
            double _t19 = -_t12;
            double _t60 = _t16 * _t16 + (_t15 * _t15 + _t17 * _t17);
            double _t64 = _t10 * _t15 + (_t11 * _t8 + _t9 * _t6 - _t11 * _t5 - _t9 * _t1);
            double _sp2 = _t64 / _t60;
            double _sp3 = (_t0 * _t46 + (_t2 * _t45 + _t4 * _t44)) / _t72;
            if ((_t11 * _t68 + (_t9 * _t66 + (_t18 * _t68 + (_t19 * _t66 + (_t15 * _t67 + _t72)))) <= 0.0) && ((_t64 >= 0.0) && ((_t13 * (v1X - v2X) + (_t19 * _t6 + (_t18 * _t8 + (_t14 * _t5 + _t12 * _t1))) >= 0.0) && (_t60 > 0.0)))) {
                _e0 = v1X + _t15 * _sp2;
                _e1 = v1Y + _t17 * _sp2;
                _e2 = v1Z + _t16 * _sp2;
            } else {
                _e0 = pX - _sp3 * _t45;
                _e1 = pY - _sp3 * _t44;
                _e2 = pZ - _sp3 * _t46;
            }
        }
        return Joml.double3(_e0, _e1, _e2);
    }

    /**
     * Determine the point on the triangle with the three given vertices that is closest to the
     * given point.
     * <p>
     * The closest point is found by a Voronoi-region cascade: it is one of the three vertices, a
     * point on one of the three edges, or the orthogonal projection of the given point onto the
     * triangle's plane when that projection falls inside the triangle.
     * {@code findClosestPointOnTriangle} computes the very same point and additionally reports
     * which of those seven regions it came from.
     * <p>
     * A degenerate triangle - collinear or coincident vertices - yields the closest point of the
     * segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param pZ the z coordinate of the point to find the closest point to
     * @return the point on the triangle closest to the given point
     */
    public static Double3 closestPointOnTriangle(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return closestPointOnTriangle_mulAdd(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ);
        double _t1 = v1Z - v0Z;
        double _t3 = v1X - v0X;
        double _t5 = v1Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = v2X - v0X;
        double _t8 = v2Y - v0Y;
        double _t44 = java.lang.Math.fma(_t1, _t7, -(_t3 * _t6));
        double _t45 = java.lang.Math.fma(_t5, _t6, -(_t1 * _t8));
        double _t46 = java.lang.Math.fma(_t3, _t8, -(_t5 * _t7));
        double _t72 = java.lang.Math.fma(_t46, _t46, java.lang.Math.fma(_t45, _t45, _t44 * _t44));
        if (!(_t72 > 2.2250738585072014E-308 && _t72 < Double.POSITIVE_INFINITY)) return closestPointOnTriangle_degenerate_fma(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ);
        return closestPointOnTriangle_sae0803d_tail_fma(v0X, v0Y, v0Z, _t6, _t7, _t8, v1X, v1Y, v1Z, _t3, _t5, _t1, v2X, v2Y, v2Z, _t72, pX, _t45, pY, _t44, pZ, _t46);
    }

    /** {@code closestPointOnTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static Double3 closestPointOnTriangle_mulAdd(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ) {
        double _t1 = v1Z - v0Z;
        double _t3 = v1X - v0X;
        double _t5 = v1Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = v2X - v0X;
        double _t8 = v2Y - v0Y;
        double _t44 = _t1 * _t7 - _t3 * _t6;
        double _t45 = _t5 * _t6 - _t1 * _t8;
        double _t46 = _t3 * _t8 - _t5 * _t7;
        double _t72 = _t46 * _t46 + (_t45 * _t45 + _t44 * _t44);
        if (!(_t72 > 2.2250738585072014E-308 && _t72 < Double.POSITIVE_INFINITY)) return closestPointOnTriangle_degenerate_mulAdd(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ);
        return closestPointOnTriangle_sae0803d_tail_mulAdd(v0X, v0Y, v0Z, _t6, _t7, _t8, v1X, v1Y, v1Z, _t3, _t5, _t1, v2X, v2Y, v2Z, _t72, pX, _t45, pY, _t44, pZ, _t46);
    }

    /** Out-of-range path of {@code closestPointOnTriangle}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static Double3 closestPointOnTriangle_degenerate_fma(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ) {
        double _t0 = pZ - v0Z;
        double _t1 = v1X - v0X;
        double _t2 = v1Y - v0Y;
        double _t3 = v1Z - v0Z;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = pX - v2X;
        double _t8 = pY - v2Y;
        double _t9 = pZ - v2Z;
        double _t10 = pX - v0X;
        double _t11 = pY - v0Y;
        double _t12 = pX - v1X;
        double _t13 = pY - v1Y;
        double _t14 = pZ - v1Z;
        double _t15 = v2Z - v1Z;
        double _t16 = v2X - v1X;
        double _t17 = v2Y - v1Y;
        double _t48 = Math.min(unitScale(Math.max(Math.abs(_t1), Math.abs(_t2)), Math.max(Math.abs(_t3), Math.abs(_t4)), Math.max(Math.abs(_t5), Math.abs(_t6))), 1.152921504606847E18 * unitScale(Math.max(Math.abs(_t7), Math.abs(_t8)), Math.max(Math.abs(_t9), Math.abs(Math.max(Math.abs(_t10), Math.abs(_t11)))), Math.max(Math.abs(Math.max(Math.abs(_t0), Math.abs(_t12))), Math.abs(Math.max(Math.abs(_t13), Math.abs(_t14))))));
        double _t67 = _t0 * _t48;
        double _t68 = _t3 * _t48;
        double _t69 = _t10 * _t48;
        double _t70 = _t1 * _t48;
        double _t71 = _t11 * _t48;
        double _t72 = _t2 * _t48;
        double _t73 = _t6 * _t48;
        double _t74 = _t4 * _t48;
        double _t75 = _t5 * _t48;
        double _t76 = _t14 * _t48;
        double _t77 = _t12 * _t48;
        double _t78 = _t13 * _t48;
        double _t79 = _t9 * _t48;
        double _t80 = _t7 * _t48;
        double _t81 = _t8 * _t48;
        double _t82 = _t15 * _t48;
        double _t83 = _t16 * _t48;
        double _t84 = _t17 * _t48;
        double _t109 = java.lang.Math.fma(_t68, _t74, -(_t70 * _t73));
        double _t110 = java.lang.Math.fma(_t72, _t73, -(_t68 * _t75));
        double _t111 = java.lang.Math.fma(_t70, _t75, -(_t72 * _t74));
        double _t119 = java.lang.Math.fma(_t67, _t68, java.lang.Math.fma(_t69, _t70, _t71 * _t72));
        double _t120 = java.lang.Math.fma(_t67, _t73, java.lang.Math.fma(_t69, _t74, _t71 * _t75));
        double _t121 = java.lang.Math.fma(_t76, _t68, java.lang.Math.fma(_t77, _t70, _t78 * _t72));
        double _t122 = java.lang.Math.fma(_t76, _t73, java.lang.Math.fma(_t77, _t74, _t78 * _t75));
        double _t123 = java.lang.Math.fma(_t68, _t68, java.lang.Math.fma(_t70, _t70, _t72 * _t72));
        double _sp0 = _t119 / _t123;
        double _t124 = java.lang.Math.fma(_t79, _t73, java.lang.Math.fma(_t80, _t74, _t81 * _t75));
        double _t125 = java.lang.Math.fma(_t79, _t68, java.lang.Math.fma(_t80, _t70, _t81 * _t72));
        double _t126 = java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75));
        double _sp1 = _t120 / _t126;
        double _t127 = java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t83, _t83, _t84 * _t84));
        double _t130 = java.lang.Math.fma(_t109, _t69, -(_t110 * _t71));
        double _t131 = java.lang.Math.fma(_t111, _t71, -(_t109 * _t67));
        double _t132 = java.lang.Math.fma(_t110, _t67, -(_t111 * _t69));
        double _t134 = _t132 * _t81;
        double _t135 = _t122 - _t121;
        double _sp2 = _t135 / _t127;
        double _t138 = java.lang.Math.fma(_t131, _t77, _t132 * _t78);
        double _sp3 = java.lang.Math.fma(_t111, _t67, java.lang.Math.fma(_t110, _t69, _t109 * _t71)) / (java.lang.Math.fma(_t111, _t111, java.lang.Math.fma(_t110, _t110, _t109 * _t109)) * _t48);
        if ((_t119 <= 0.0) && (_t120 <= 0.0)) return Joml.double3(v0X, v0Y, v0Z);
        if ((_t121 >= 0.0) && (_t122 <= _t121)) return Joml.double3(v1X, v1Y, v1Z);
        if ((-java.lang.Math.fma(_t130, _t76, _t138) <= 0.0) && ((_t119 >= 0.0) && ((_t121 <= 0.0) && (_t123 > 0.0)))) return Joml.double3(v0X + _sp0 * _t1, v0Y + _sp0 * _t2, v0Z + _sp0 * _t3);
        if ((_t124 >= 0.0) && (_t125 <= _t124)) return Joml.double3(v2X, v2Y, v2Z);
        if ((java.lang.Math.fma(_t130, _t79, java.lang.Math.fma(_t131, _t80, _t134)) <= 0.0) && ((_t120 >= 0.0) && ((_t124 <= 0.0) && (_t126 > 0.0)))) return Joml.double3(v0X + _sp1 * _t4, v0Y + _sp1 * _t5, v0Z + _sp1 * _t6);
        if ((_t138 + java.lang.Math.fma(_t130, _t76, _t110 * _t110) + (java.lang.Math.fma(_t109, _t109, _t111 * _t111) + java.lang.Math.fma(-_t131, _t80, java.lang.Math.fma(-_t130, _t79, -_t134))) <= 0.0) && ((_t135 >= 0.0) && ((_t125 - _t124 >= 0.0) && (_t127 > 0.0)))) return Joml.double3(v1X + _t16 * _sp2, v1Y + _t17 * _sp2, v1Z + _t15 * _sp2);
        return Joml.double3(pX - _sp3 * _t110, pY - _sp3 * _t109, pZ - _sp3 * _t111);
    }

    /** Out-of-range path of {@code closestPointOnTriangle}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static Double3 closestPointOnTriangle_degenerate_mulAdd(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ) {
        double _t0 = pZ - v0Z;
        double _t1 = v1X - v0X;
        double _t2 = v1Y - v0Y;
        double _t3 = v1Z - v0Z;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = pX - v2X;
        double _t8 = pY - v2Y;
        double _t9 = pZ - v2Z;
        double _t10 = pX - v0X;
        double _t11 = pY - v0Y;
        double _t12 = pX - v1X;
        double _t13 = pY - v1Y;
        double _t14 = pZ - v1Z;
        double _t15 = v2Z - v1Z;
        double _t16 = v2X - v1X;
        double _t17 = v2Y - v1Y;
        double _t48 = Math.min(unitScale(Math.max(Math.abs(_t1), Math.abs(_t2)), Math.max(Math.abs(_t3), Math.abs(_t4)), Math.max(Math.abs(_t5), Math.abs(_t6))), 1.152921504606847E18 * unitScale(Math.max(Math.abs(_t7), Math.abs(_t8)), Math.max(Math.abs(_t9), Math.abs(Math.max(Math.abs(_t10), Math.abs(_t11)))), Math.max(Math.abs(Math.max(Math.abs(_t0), Math.abs(_t12))), Math.abs(Math.max(Math.abs(_t13), Math.abs(_t14))))));
        double _t67 = _t0 * _t48;
        double _t68 = _t3 * _t48;
        double _t69 = _t10 * _t48;
        double _t70 = _t1 * _t48;
        double _t71 = _t11 * _t48;
        double _t72 = _t2 * _t48;
        double _t73 = _t6 * _t48;
        double _t74 = _t4 * _t48;
        double _t75 = _t5 * _t48;
        double _t76 = _t14 * _t48;
        double _t77 = _t12 * _t48;
        double _t78 = _t13 * _t48;
        double _t79 = _t9 * _t48;
        double _t80 = _t7 * _t48;
        double _t81 = _t8 * _t48;
        double _t82 = _t15 * _t48;
        double _t83 = _t16 * _t48;
        double _t84 = _t17 * _t48;
        double _t109 = _t68 * _t74 - _t70 * _t73;
        double _t110 = _t72 * _t73 - _t68 * _t75;
        double _t111 = _t70 * _t75 - _t72 * _t74;
        double _t119 = _t67 * _t68 + (_t69 * _t70 + _t71 * _t72);
        double _t120 = _t67 * _t73 + (_t69 * _t74 + _t71 * _t75);
        double _t121 = _t76 * _t68 + (_t77 * _t70 + _t78 * _t72);
        double _t122 = _t76 * _t73 + (_t77 * _t74 + _t78 * _t75);
        double _t123 = _t68 * _t68 + (_t70 * _t70 + _t72 * _t72);
        double _sp0 = _t119 / _t123;
        double _t124 = _t79 * _t73 + (_t80 * _t74 + _t81 * _t75);
        double _t125 = _t79 * _t68 + (_t80 * _t70 + _t81 * _t72);
        double _t126 = _t73 * _t73 + (_t74 * _t74 + _t75 * _t75);
        double _sp1 = _t120 / _t126;
        double _t127 = _t82 * _t82 + (_t83 * _t83 + _t84 * _t84);
        double _t130 = _t109 * _t69 - _t110 * _t71;
        double _t131 = _t111 * _t71 - _t109 * _t67;
        double _t132 = _t110 * _t67 - _t111 * _t69;
        double _t134 = _t132 * _t81;
        double _t135 = _t122 - _t121;
        double _sp2 = _t135 / _t127;
        double _t138 = _t131 * _t77 + _t132 * _t78;
        double _sp3 = (_t111 * _t67 + (_t110 * _t69 + _t109 * _t71)) / ((_t111 * _t111 + (_t110 * _t110 + _t109 * _t109)) * _t48);
        if ((_t119 <= 0.0) && (_t120 <= 0.0)) return Joml.double3(v0X, v0Y, v0Z);
        if ((_t121 >= 0.0) && (_t122 <= _t121)) return Joml.double3(v1X, v1Y, v1Z);
        if ((-(_t130 * _t76 + _t138) <= 0.0) && ((_t119 >= 0.0) && ((_t121 <= 0.0) && (_t123 > 0.0)))) return Joml.double3(v0X + _sp0 * _t1, v0Y + _sp0 * _t2, v0Z + _sp0 * _t3);
        if ((_t124 >= 0.0) && (_t125 <= _t124)) return Joml.double3(v2X, v2Y, v2Z);
        if ((_t130 * _t79 + (_t131 * _t80 + _t134) <= 0.0) && ((_t120 >= 0.0) && ((_t124 <= 0.0) && (_t126 > 0.0)))) return Joml.double3(v0X + _sp1 * _t4, v0Y + _sp1 * _t5, v0Z + _sp1 * _t6);
        if ((_t138 + (_t130 * _t76 + _t110 * _t110) + (_t109 * _t109 + _t111 * _t111 + (-_t130 * _t79 - _t134 - _t131 * _t80)) <= 0.0) && ((_t135 >= 0.0) && ((_t125 - _t124 >= 0.0) && (_t127 > 0.0)))) return Joml.double3(v1X + _t16 * _sp2, v1Y + _t17 * _sp2, v1Z + _t15 * _sp2);
        return Joml.double3(pX - _sp3 * _t110, pY - _sp3 * _t109, pZ - _sp3 * _t111);
    }

    /**
     * Determine the point on the triangle with the three given vertices that is closest to the
     * given point.
     * <p>
     * The closest point is found by a Voronoi-region cascade: it is one of the three vertices, a
     * point on one of the three edges, or the orthogonal projection of the given point onto the
     * triangle's plane when that projection falls inside the triangle.
     * {@code findClosestPointOnTriangle} computes the very same point and additionally reports
     * which of those seven regions it came from.
     * <p>
     * A degenerate triangle - collinear or coincident vertices - yields the closest point of the
     * segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param p the point to find the closest point to
     * @return the point on the triangle closest to the given point
     */
    public static Double3 closestPointOnTriangle(Double3R v0, Double3R v1, Double3R v2, Double3R p) {
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        double[] pData = ((Double3Impl) p).data;
        return closestPointOnTriangle(v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], pData[0], pData[1], pData[2]);
    }

    /**
     * Find the point on the line segment between the two given end points which is closest to the
     * specified point.
     * <p>
     * The projection parameter is clamped to <code>[0, 1]</code>, so the closest point never leaves
     * the segment and is one of the end points whenever the perpendicular foot falls outside it. A
     * segment whose two end points coincide is the point they share, which is then the result.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param aX the x coordinate of the first end point of the line segment
     * @param aY the y coordinate of the first end point of the line segment
     * @param aZ the z coordinate of the first end point of the line segment
     * @param bX the x coordinate of the second end point of the line segment
     * @param bY the y coordinate of the second end point of the line segment
     * @param bZ the z coordinate of the second end point of the line segment
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param pZ the z coordinate of the point to find the closest point to
     * @param result will hold the point on the line segment closest to the given point
     * @return {@code result}
     */
    public static Double3 findClosestPointOnLineSegment(double aX, double aY, double aZ, double bX, double bY, double bZ, double pX, double pY, double pZ, @Mutated Double3 result) {
        if (!org.joml2.internal.FmaSwitch.ON) return findClosestPointOnLineSegment_mulAdd(aX, aY, aZ, bX, bY, bZ, pX, pY, pZ, result);
        double _t0 = bX - aX;
        double _t1 = bZ - aZ;
        double _t4 = bY - aY;
        double _t15 = java.lang.Math.fma(_t1, pZ - aZ, java.lang.Math.fma(_t0, pX - aX, _t4 * (pY - aY)));
        double _t16 = java.lang.Math.fma(_t1, pZ - bZ, java.lang.Math.fma(_t0, pX - bX, _t4 * (pY - bY)));
        double _t18 = -_t16;
        double _t24 = (_t15 <= _t18 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t0, _t0, _t4 * _t4)), 4.9E-324);
        result.set(_t0 * _t24 + (_t15 <= _t18 ? aX : bX), _t4 * _t24 + (_t15 <= _t18 ? aY : bY), _t1 * _t24 + (_t15 <= _t18 ? aZ : bZ));
        return result;
    }

    /** {@code findClosestPointOnLineSegment} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static Double3 findClosestPointOnLineSegment_mulAdd(double aX, double aY, double aZ, double bX, double bY, double bZ, double pX, double pY, double pZ, @Mutated Double3 result) {
        double _t0 = bX - aX;
        double _t1 = bZ - aZ;
        double _t4 = bY - aY;
        double _t15 = _t1 * (pZ - aZ) + (_t0 * (pX - aX) + _t4 * (pY - aY));
        double _t16 = _t1 * (pZ - bZ) + (_t0 * (pX - bX) + _t4 * (pY - bY));
        double _t18 = -_t16;
        double _t24 = (_t15 <= _t18 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(_t1 * _t1 + (_t0 * _t0 + _t4 * _t4), 4.9E-324);
        result.set(_t0 * _t24 + (_t15 <= _t18 ? aX : bX), _t4 * _t24 + (_t15 <= _t18 ? aY : bY), _t1 * _t24 + (_t15 <= _t18 ? aZ : bZ));
        return result;
    }

    /**
     * Find the point on the line segment between the two given end points which is closest to the
     * specified point.
     * <p>
     * The projection parameter is clamped to <code>[0, 1]</code>, so the closest point never leaves
     * the segment and is one of the end points whenever the perpendicular foot falls outside it. A
     * segment whose two end points coincide is the point they share, which is then the result.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param a the first end point of the line segment
     * @param b the second end point of the line segment
     * @param p the point to find the closest point to
     * @param result will hold the point on the line segment closest to the given point
     * @return {@code result}
     */
    public static Double3 findClosestPointOnLineSegment(Double3R a, Double3R b, Double3R p, @Mutated Double3 result) {
        double[] aData = ((Double3Impl) a).data;
        double[] bData = ((Double3Impl) b).data;
        double[] pData = ((Double3Impl) p).data;
        return findClosestPointOnLineSegment(aData[0], aData[1], aData[2], bData[0], bData[1], bData[2], pData[0], pData[1], pData[2], result);
    }

    /**
     * Find the point closest to the specified point {@code p} on the plane that contains the point
     * {@code a} and has the normal {@code n}.
     * <p>
     * The plane's normal must be of unit length. It is not normalized here: the signed distance
     * <i>n . (p - a)</i> is subtracted from {@code p} along {@code n}, so a normal of length
     * <i>k</i> displaces the result by a factor of <i>k</i> squared.
     * <p>
     * Valid input: {@code (nX, nY, nZ)} must have unit length.
     *
     * @param aX the x coordinate of one point on the plane
     * @param aY the y coordinate of one point on the plane
     * @param aZ the z coordinate of one point on the plane
     * @param nX the x coordinate of the plane's unit normal
     * @param nY the y coordinate of the plane's unit normal
     * @param nZ the z coordinate of the plane's unit normal
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param pZ the z coordinate of the point to find the closest point to
     * @param result will hold the point on the plane closest to the given point
     * @return {@code result}
     */
    public static Double3 findClosestPointOnPlane(double aX, double aY, double aZ, double nX, double nY, double nZ, double pX, double pY, double pZ, @Mutated Double3 result) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t6 = java.lang.Math.fma(nZ, pZ, java.lang.Math.fma(nX, pX, nY * pY)) - java.lang.Math.fma(aZ, nZ, java.lang.Math.fma(aX, nX, aY * nY));
            result.set(java.lang.Math.fma(-nX, _t6, pX), java.lang.Math.fma(-nY, _t6, pY), java.lang.Math.fma(-nZ, _t6, pZ));
            return result;
        } else {
            double _t6 = nZ * pZ + (nX * pX + nY * pY) - (aZ * nZ + (aX * nX + aY * nY));
            result.set(pX - nX * _t6, pY - nY * _t6, pZ - nZ * _t6);
            return result;
        }
    }

    /**
     * Find the point closest to the specified point {@code p} on the plane that contains the point
     * {@code a} and has the normal {@code n}.
     * <p>
     * The plane's normal must be of unit length. It is not normalized here: the signed distance
     * <i>n . (p - a)</i> is subtracted from {@code p} along {@code n}, so a normal of length
     * <i>k</i> displaces the result by a factor of <i>k</i> squared.
     * <p>
     * Valid input: {@code n} must have unit length.
     *
     * @param a one point on the plane
     * @param n the plane's unit normal
     * @param p the point to find the closest point to
     * @param result will hold the point on the plane closest to the given point
     * @return {@code result}
     */
    public static Double3 findClosestPointOnPlane(Double3R a, Double3R n, Double3R p, @Mutated Double3 result) {
        double[] aData = ((Double3Impl) a).data;
        double[] nData = ((Double3Impl) n).data;
        double[] pData = ((Double3Impl) p).data;
        return findClosestPointOnPlane(aData[0], aData[1], aData[2], nData[0], nData[1], nData[2], pData[0], pData[1], pData[2], result);
    }

    /**
     * Find the point on the given rectangle, specified via three of its corners, which is closest
     * to the given point.
     * <p>
     * The rectangle is spanned by the corner <code>a</code> and the two edges from <code>a</code>
     * to <code>b</code> and from <code>a</code> to <code>c</code>, which are assumed to be
     * perpendicular. The given point is projected onto each of the two edges independently and each
     * projection is clamped to its edge, so the result always lies on the rectangle, including its
     * boundary. A degenerate edge of zero length contributes nothing rather than dividing by zero.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.4.2 "Closest Point on 3D
     * Rectangle to Point"
     * <p>
     * Valid input: the edges from {@code (aX, aY, aZ)} to {@code (bX, bY, bZ)} and to
     * {@code (cX, cY, cZ)} must be perpendicular.
     *
     * @param aX the x coordinate of the corner point of the rectangle shared by both edges
     * @param aY the y coordinate of the corner point of the rectangle shared by both edges
     * @param aZ the z coordinate of the corner point of the rectangle shared by both edges
     * @param bX the x coordinate of the corner point of the rectangle at the far end of the first
     *        edge
     * @param bY the y coordinate of the corner point of the rectangle at the far end of the first
     *        edge
     * @param bZ the z coordinate of the corner point of the rectangle at the far end of the first
     *        edge
     * @param cX the x coordinate of the corner point of the rectangle at the far end of the second
     *        edge
     * @param cY the y coordinate of the corner point of the rectangle at the far end of the second
     *        edge
     * @param cZ the z coordinate of the corner point of the rectangle at the far end of the second
     *        edge
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param pZ the z coordinate of the point to find the closest point to
     * @param res will hold the point on the rectangle closest to the given point
     * @return {@code res}
     */
    public static Double3 findClosestPointOnRectangle(double aX, double aY, double aZ, double bX, double bY, double bZ, double cX, double cY, double cZ, double pX, double pY, double pZ, @Mutated Double3 res) {
        if (!org.joml2.internal.FmaSwitch.ON) return findClosestPointOnRectangle_mulAdd(aX, aY, aZ, bX, bY, bZ, cX, cY, cZ, pX, pY, pZ, res);
        double _t0 = bX - aX;
        double _t1 = bZ - aZ;
        double _t2 = pZ - aZ;
        double _t3 = pX - aX;
        double _t4 = bY - aY;
        double _t5 = pY - aY;
        double _t6 = cX - aX;
        double _t7 = cZ - aZ;
        double _t8 = cY - aY;
        double _t17 = java.lang.Math.fma(_t1, _t2, java.lang.Math.fma(_t0, _t3, _t4 * _t5));
        double _t18 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t0, _t0, _t4 * _t4));
        double _t19 = java.lang.Math.fma(_t7, _t2, java.lang.Math.fma(_t6, _t3, _t8 * _t5));
        double _t20 = java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t6, _t6, _t8 * _t8));
        double _t25 = _t17 >= _t18 ? 1.0 : _t17 > 0.0 ? _t17 / _t18 : 0.0;
        double _t26 = _t19 >= _t20 ? 1.0 : _t19 > 0.0 ? _t19 / _t20 : 0.0;
        res.set(java.lang.Math.fma(_t0, _t25, java.lang.Math.fma(_t6, _t26, aX)), java.lang.Math.fma(_t4, _t25, java.lang.Math.fma(_t8, _t26, aY)), java.lang.Math.fma(_t1, _t25, java.lang.Math.fma(_t7, _t26, aZ)));
        return res;
    }

    /** {@code findClosestPointOnRectangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static Double3 findClosestPointOnRectangle_mulAdd(double aX, double aY, double aZ, double bX, double bY, double bZ, double cX, double cY, double cZ, double pX, double pY, double pZ, @Mutated Double3 res) {
        double _t0 = bX - aX;
        double _t1 = bZ - aZ;
        double _t2 = pZ - aZ;
        double _t3 = pX - aX;
        double _t4 = bY - aY;
        double _t5 = pY - aY;
        double _t6 = cX - aX;
        double _t7 = cZ - aZ;
        double _t8 = cY - aY;
        double _t17 = _t1 * _t2 + (_t0 * _t3 + _t4 * _t5);
        double _t18 = _t1 * _t1 + (_t0 * _t0 + _t4 * _t4);
        double _t19 = _t7 * _t2 + (_t6 * _t3 + _t8 * _t5);
        double _t20 = _t7 * _t7 + (_t6 * _t6 + _t8 * _t8);
        double _t25 = _t17 >= _t18 ? 1.0 : _t17 > 0.0 ? _t17 / _t18 : 0.0;
        double _t26 = _t19 >= _t20 ? 1.0 : _t19 > 0.0 ? _t19 / _t20 : 0.0;
        res.set(_t0 * _t25 + (_t6 * _t26 + aX), _t4 * _t25 + (_t8 * _t26 + aY), _t1 * _t25 + (_t7 * _t26 + aZ));
        return res;
    }

    /**
     * Find the point on the given rectangle, specified via three of its corners, which is closest
     * to the given point.
     * <p>
     * The rectangle is spanned by the corner <code>a</code> and the two edges from <code>a</code>
     * to <code>b</code> and from <code>a</code> to <code>c</code>, which are assumed to be
     * perpendicular. The given point is projected onto each of the two edges independently and each
     * projection is clamped to its edge, so the result always lies on the rectangle, including its
     * boundary. A degenerate edge of zero length contributes nothing rather than dividing by zero.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.4.2 "Closest Point on 3D
     * Rectangle to Point"
     * <p>
     * Valid input: the edges from {@code a} to {@code b} and to {@code c} must be perpendicular.
     *
     * @param a the corner point of the rectangle shared by both edges
     * @param b the corner point of the rectangle at the far end of the first edge
     * @param c the corner point of the rectangle at the far end of the second edge
     * @param p the point to find the closest point to
     * @param res will hold the point on the rectangle closest to the given point
     * @return {@code res}
     */
    public static Double3 findClosestPointOnRectangle(Double3R a, Double3R b, Double3R c, Double3R p, @Mutated Double3 res) {
        double[] aData = ((Double3Impl) a).data;
        double[] bData = ((Double3Impl) b).data;
        double[] cData = ((Double3Impl) c).data;
        double[] pData = ((Double3Impl) p).data;
        return findClosestPointOnRectangle(aData[0], aData[1], aData[2], bData[0], bData[1], bData[2], cData[0], cData[1], cData[2], pData[0], pData[1], pData[2], res);
    }

    /**
     * Determine the closest point on the triangle formed by the three given vertices to the given
     * point, and classify which feature of the triangle that point lies on.
     * <p>
     * The point is found by the Voronoi-region cascade of the triangle, tested in this order: the
     * vertex region of the first vertex, the vertex region of the second vertex, the region of the
     * edge between those two, the vertex region of the third vertex, the region of the edge from
     * the third vertex back to the first, the region of the edge between the second and third
     * vertices, and last the face region, which claims everything left over. The first region that
     * claims the point decides the result, and the classification reports which region that was -
     * one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>, <code>POINT_ON_TRIANGLE_VERTEX_1</code>,
     * <code>POINT_ON_TRIANGLE_VERTEX_2</code>, <code>POINT_ON_TRIANGLE_EDGE_01</code>,
     * <code>POINT_ON_TRIANGLE_EDGE_12</code>, <code>POINT_ON_TRIANGLE_EDGE_20</code> or
     * <code>POINT_ON_TRIANGLE_FACE</code>. There is always a closest point, so there is no miss
     * case.
     * <p>
     * The point need not lie in the triangle's plane: one whose orthogonal projection falls inside
     * the triangle yields that projection, and the region code is then
     * <code>POINT_ON_TRIANGLE_FACE</code>. The regions are decided with the signed sub-triangle
     * areas (triple products against the triangle's normal), which stays accurate for thin
     * triangles. A degenerate triangle - collinear or coincident vertices - yields the closest
     * point of the segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param pZ the z coordinate of the point to find the closest point to
     * @param result will hold the closest point on the triangle to the given point
     * @return one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>,
     *        <code>POINT_ON_TRIANGLE_VERTEX_1</code>, <code>POINT_ON_TRIANGLE_VERTEX_2</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_01</code>, <code>POINT_ON_TRIANGLE_EDGE_12</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_20</code> or <code>POINT_ON_TRIANGLE_FACE</code>, saying
     *        which feature of the triangle the closest point lies on - this kernel has no miss
     *        code, it always finds a closest point
     */
    public static int findClosestPointOnTriangle(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ, @Mutated Double3 result) {
        if (org.joml2.internal.FmaSwitch.ON) return findClosestPointOnTriangle_fma(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
        return findClosestPointOnTriangle_mulAdd(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
    }

    /** {@code findClosestPointOnTriangle} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static int findClosestPointOnTriangle_fma(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ, @Mutated Double3 result) {
        double _t0 = pZ - v0Z;
        double _t1 = v1Z - v0Z;
        double _t2 = pX - v0X;
        double _t3 = v1X - v0X;
        double _t4 = pY - v0Y;
        double _t5 = v1Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = v2X - v0X;
        double _t8 = v2Y - v0Y;
        double _t9 = pZ - v1Z;
        double _t10 = pX - v1X;
        double _t11 = pY - v1Y;
        double _t12 = pZ - v2Z;
        double _t13 = pX - v2X;
        double _t14 = pY - v2Y;
        double _t15 = v2X - v1X;
        double _t16 = v2Z - v1Z;
        double _t17 = v2Y - v1Y;
        double _t18 = -_t14;
        double _t19 = -_t12;
        double _t44 = java.lang.Math.fma(_t1, _t7, -(_t3 * _t6));
        double _t45 = java.lang.Math.fma(_t5, _t6, -(_t1 * _t8));
        double _t46 = java.lang.Math.fma(_t3, _t8, -(_t5 * _t7));
        double _t54 = java.lang.Math.fma(_t0, _t1, java.lang.Math.fma(_t2, _t3, _t4 * _t5));
        double _t55 = java.lang.Math.fma(_t0, _t6, java.lang.Math.fma(_t2, _t7, _t4 * _t8));
        double _t56 = java.lang.Math.fma(_t9, _t1, java.lang.Math.fma(_t10, _t3, _t11 * _t5));
        double _t57 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _sp0 = _t54 / _t57;
        double _t58 = java.lang.Math.fma(_t12, _t6, java.lang.Math.fma(_t13, _t7, _t14 * _t8));
        double _t59 = java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _sp1 = _t55 / _t59;
        double _t60 = java.lang.Math.fma(_t16, _t16, java.lang.Math.fma(_t15, _t15, _t17 * _t17));
        double _t64 = java.lang.Math.fma(_t10, _t15, java.lang.Math.fma(-_t9, _t1, java.lang.Math.fma(-_t11, _t5, java.lang.Math.fma(_t11, _t8, _t9 * _t6))));
        double _sp2 = _t64 / _t60;
        double _t66 = java.lang.Math.fma(_t2, _t44, -(_t4 * _t45));
        double _t67 = java.lang.Math.fma(_t4, _t46, -(_t0 * _t44));
        double _t68 = java.lang.Math.fma(_t0, _t45, -(_t2 * _t46));
        double _t72 = java.lang.Math.fma(_t46, _t46, java.lang.Math.fma(_t45, _t45, _t44 * _t44));
        if (!(_t72 > 2.2250738585072014E-308 && _t72 < Double.POSITIVE_INFINITY)) return findClosestPointOnTriangle_degenerate_fma(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
        double _sp3 = java.lang.Math.fma(_t0, _t46, java.lang.Math.fma(_t2, _t45, _t4 * _t44)) / _t72;
        if ((_t54 <= 0.0) && (_t55 <= 0.0)) {
            result.set(v0X, v0Y, v0Z);
            return 1;
        }
        if ((_t56 >= 0.0) && (java.lang.Math.fma(_t9, _t6, java.lang.Math.fma(_t10, _t7, _t11 * _t8)) <= _t56)) {
            result.set(v1X, v1Y, v1Z);
            return 2;
        }
        if ((-java.lang.Math.fma(_t9, _t66, java.lang.Math.fma(_t10, _t67, _t11 * _t68)) <= 0.0) && ((_t54 >= 0.0) && ((_t56 <= 0.0) && (_t57 > 0.0)))) {
            result.set(v0X + _sp0 * _t3, v0Y + _sp0 * _t5, v0Z + _sp0 * _t1);
            return 4;
        }
        if ((_t58 >= 0.0) && (java.lang.Math.fma(_t12, _t1, java.lang.Math.fma(_t13, _t3, _t14 * _t5)) <= _t58)) {
            result.set(v2X, v2Y, v2Z);
            return 3;
        }
        if ((java.lang.Math.fma(_t12, _t66, java.lang.Math.fma(_t13, _t67, _t14 * _t68)) <= 0.0) && ((_t55 >= 0.0) && ((_t58 <= 0.0) && (_t59 > 0.0)))) {
            result.set(v0X + _sp1 * _t7, v0Y + _sp1 * _t8, v0Z + _sp1 * _t6);
            return 6;
        }
        if ((java.lang.Math.fma(_t11, _t68, java.lang.Math.fma(_t9, _t66, java.lang.Math.fma(_t18, _t68, java.lang.Math.fma(_t19, _t66, java.lang.Math.fma(_t15, _t67, _t72))))) <= 0.0) && ((_t64 >= 0.0) && ((java.lang.Math.fma(_t13, v1X - v2X, java.lang.Math.fma(_t19, _t6, java.lang.Math.fma(_t18, _t8, java.lang.Math.fma(_t14, _t5, _t12 * _t1)))) >= 0.0) && (_t60 > 0.0)))) {
            result.set(v1X + _t15 * _sp2, v1Y + _t17 * _sp2, v1Z + _t16 * _sp2);
            return 5;
        }
        result.set(pX - _sp3 * _t45, pY - _sp3 * _t44, pZ - _sp3 * _t46);
        return 7;
    }

    /** {@code findClosestPointOnTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static int findClosestPointOnTriangle_mulAdd(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ, @Mutated Double3 result) {
        double _t0 = pZ - v0Z;
        double _t1 = v1Z - v0Z;
        double _t2 = pX - v0X;
        double _t3 = v1X - v0X;
        double _t4 = pY - v0Y;
        double _t5 = v1Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = v2X - v0X;
        double _t8 = v2Y - v0Y;
        double _t9 = pZ - v1Z;
        double _t10 = pX - v1X;
        double _t11 = pY - v1Y;
        double _t12 = pZ - v2Z;
        double _t13 = pX - v2X;
        double _t14 = pY - v2Y;
        double _t15 = v2X - v1X;
        double _t16 = v2Z - v1Z;
        double _t17 = v2Y - v1Y;
        double _t18 = -_t14;
        double _t19 = -_t12;
        double _t44 = _t1 * _t7 - _t3 * _t6;
        double _t45 = _t5 * _t6 - _t1 * _t8;
        double _t46 = _t3 * _t8 - _t5 * _t7;
        double _t54 = _t0 * _t1 + (_t2 * _t3 + _t4 * _t5);
        double _t55 = _t0 * _t6 + (_t2 * _t7 + _t4 * _t8);
        double _t56 = _t9 * _t1 + (_t10 * _t3 + _t11 * _t5);
        double _t57 = _t1 * _t1 + (_t3 * _t3 + _t5 * _t5);
        double _sp0 = _t54 / _t57;
        double _t58 = _t12 * _t6 + (_t13 * _t7 + _t14 * _t8);
        double _t59 = _t6 * _t6 + (_t7 * _t7 + _t8 * _t8);
        double _sp1 = _t55 / _t59;
        double _t60 = _t16 * _t16 + (_t15 * _t15 + _t17 * _t17);
        double _t64 = _t10 * _t15 + (_t11 * _t8 + _t9 * _t6 - _t11 * _t5 - _t9 * _t1);
        double _sp2 = _t64 / _t60;
        double _t66 = _t2 * _t44 - _t4 * _t45;
        double _t67 = _t4 * _t46 - _t0 * _t44;
        double _t68 = _t0 * _t45 - _t2 * _t46;
        double _t72 = _t46 * _t46 + (_t45 * _t45 + _t44 * _t44);
        if (!(_t72 > 2.2250738585072014E-308 && _t72 < Double.POSITIVE_INFINITY)) return findClosestPointOnTriangle_degenerate_mulAdd(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
        double _sp3 = (_t0 * _t46 + (_t2 * _t45 + _t4 * _t44)) / _t72;
        if ((_t54 <= 0.0) && (_t55 <= 0.0)) {
            result.set(v0X, v0Y, v0Z);
            return 1;
        }
        if ((_t56 >= 0.0) && (_t9 * _t6 + (_t10 * _t7 + _t11 * _t8) <= _t56)) {
            result.set(v1X, v1Y, v1Z);
            return 2;
        }
        if ((-(_t9 * _t66 + (_t10 * _t67 + _t11 * _t68)) <= 0.0) && ((_t54 >= 0.0) && ((_t56 <= 0.0) && (_t57 > 0.0)))) {
            result.set(v0X + _sp0 * _t3, v0Y + _sp0 * _t5, v0Z + _sp0 * _t1);
            return 4;
        }
        if ((_t58 >= 0.0) && (_t12 * _t1 + (_t13 * _t3 + _t14 * _t5) <= _t58)) {
            result.set(v2X, v2Y, v2Z);
            return 3;
        }
        if ((_t12 * _t66 + (_t13 * _t67 + _t14 * _t68) <= 0.0) && ((_t55 >= 0.0) && ((_t58 <= 0.0) && (_t59 > 0.0)))) {
            result.set(v0X + _sp1 * _t7, v0Y + _sp1 * _t8, v0Z + _sp1 * _t6);
            return 6;
        }
        if ((_t11 * _t68 + (_t9 * _t66 + (_t18 * _t68 + (_t19 * _t66 + (_t15 * _t67 + _t72)))) <= 0.0) && ((_t64 >= 0.0) && ((_t13 * (v1X - v2X) + (_t19 * _t6 + (_t18 * _t8 + (_t14 * _t5 + _t12 * _t1))) >= 0.0) && (_t60 > 0.0)))) {
            result.set(v1X + _t15 * _sp2, v1Y + _t17 * _sp2, v1Z + _t16 * _sp2);
            return 5;
        }
        result.set(pX - _sp3 * _t45, pY - _sp3 * _t44, pZ - _sp3 * _t46);
        return 7;
    }

    /** Out-of-range path of {@code findClosestPointOnTriangle}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static int findClosestPointOnTriangle_degenerate_fma(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ, @Mutated Double3 result) {
        double _t0 = pZ - v0Z;
        double _t1 = v1X - v0X;
        double _t2 = v1Y - v0Y;
        double _t3 = v1Z - v0Z;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = pX - v2X;
        double _t8 = pY - v2Y;
        double _t9 = pZ - v2Z;
        double _t10 = pX - v0X;
        double _t11 = pY - v0Y;
        double _t12 = pX - v1X;
        double _t13 = pY - v1Y;
        double _t14 = pZ - v1Z;
        double _t15 = v2Z - v1Z;
        double _t16 = v2X - v1X;
        double _t17 = v2Y - v1Y;
        double _t48 = Math.min(unitScale(Math.max(Math.abs(_t1), Math.abs(_t2)), Math.max(Math.abs(_t3), Math.abs(_t4)), Math.max(Math.abs(_t5), Math.abs(_t6))), 1.152921504606847E18 * unitScale(Math.max(Math.abs(_t7), Math.abs(_t8)), Math.max(Math.abs(_t9), Math.abs(Math.max(Math.abs(_t10), Math.abs(_t11)))), Math.max(Math.abs(Math.max(Math.abs(_t0), Math.abs(_t12))), Math.abs(Math.max(Math.abs(_t13), Math.abs(_t14))))));
        double _t67 = _t0 * _t48;
        double _t68 = _t3 * _t48;
        double _t69 = _t10 * _t48;
        double _t70 = _t1 * _t48;
        double _t71 = _t11 * _t48;
        double _t72 = _t2 * _t48;
        double _t73 = _t6 * _t48;
        double _t74 = _t4 * _t48;
        double _t75 = _t5 * _t48;
        double _t76 = _t14 * _t48;
        double _t77 = _t12 * _t48;
        double _t78 = _t13 * _t48;
        double _t79 = _t9 * _t48;
        double _t80 = _t7 * _t48;
        double _t81 = _t8 * _t48;
        double _t82 = _t15 * _t48;
        double _t83 = _t16 * _t48;
        double _t84 = _t17 * _t48;
        double _t109 = java.lang.Math.fma(_t68, _t74, -(_t70 * _t73));
        double _t110 = java.lang.Math.fma(_t72, _t73, -(_t68 * _t75));
        double _t111 = java.lang.Math.fma(_t70, _t75, -(_t72 * _t74));
        double _t119 = java.lang.Math.fma(_t67, _t68, java.lang.Math.fma(_t69, _t70, _t71 * _t72));
        double _t120 = java.lang.Math.fma(_t67, _t73, java.lang.Math.fma(_t69, _t74, _t71 * _t75));
        double _t121 = java.lang.Math.fma(_t76, _t68, java.lang.Math.fma(_t77, _t70, _t78 * _t72));
        double _t122 = java.lang.Math.fma(_t76, _t73, java.lang.Math.fma(_t77, _t74, _t78 * _t75));
        double _t123 = java.lang.Math.fma(_t68, _t68, java.lang.Math.fma(_t70, _t70, _t72 * _t72));
        double _sp0 = _t119 / _t123;
        double _t124 = java.lang.Math.fma(_t79, _t73, java.lang.Math.fma(_t80, _t74, _t81 * _t75));
        double _t125 = java.lang.Math.fma(_t79, _t68, java.lang.Math.fma(_t80, _t70, _t81 * _t72));
        double _t126 = java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75));
        double _sp1 = _t120 / _t126;
        double _t127 = java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t83, _t83, _t84 * _t84));
        double _t130 = java.lang.Math.fma(_t109, _t69, -(_t110 * _t71));
        double _t131 = java.lang.Math.fma(_t111, _t71, -(_t109 * _t67));
        double _t132 = java.lang.Math.fma(_t110, _t67, -(_t111 * _t69));
        double _t134 = _t132 * _t81;
        double _t135 = _t122 - _t121;
        double _sp2 = _t135 / _t127;
        double _t138 = java.lang.Math.fma(_t131, _t77, _t132 * _t78);
        double _sp3 = java.lang.Math.fma(_t111, _t67, java.lang.Math.fma(_t110, _t69, _t109 * _t71)) / (java.lang.Math.fma(_t111, _t111, java.lang.Math.fma(_t110, _t110, _t109 * _t109)) * _t48);
        if ((_t119 <= 0.0) && (_t120 <= 0.0)) {
            result.set(v0X, v0Y, v0Z);
            return 1;
        }
        if ((_t121 >= 0.0) && (_t122 <= _t121)) {
            result.set(v1X, v1Y, v1Z);
            return 2;
        }
        if ((-java.lang.Math.fma(_t130, _t76, _t138) <= 0.0) && ((_t119 >= 0.0) && ((_t121 <= 0.0) && (_t123 > 0.0)))) {
            result.set(v0X + _sp0 * _t1, v0Y + _sp0 * _t2, v0Z + _sp0 * _t3);
            return 4;
        }
        if ((_t124 >= 0.0) && (_t125 <= _t124)) {
            result.set(v2X, v2Y, v2Z);
            return 3;
        }
        if ((java.lang.Math.fma(_t130, _t79, java.lang.Math.fma(_t131, _t80, _t134)) <= 0.0) && ((_t120 >= 0.0) && ((_t124 <= 0.0) && (_t126 > 0.0)))) {
            result.set(v0X + _sp1 * _t4, v0Y + _sp1 * _t5, v0Z + _sp1 * _t6);
            return 6;
        }
        if ((_t138 + java.lang.Math.fma(_t130, _t76, _t110 * _t110) + (java.lang.Math.fma(_t109, _t109, _t111 * _t111) + java.lang.Math.fma(-_t131, _t80, java.lang.Math.fma(-_t130, _t79, -_t134))) <= 0.0) && ((_t135 >= 0.0) && ((_t125 - _t124 >= 0.0) && (_t127 > 0.0)))) {
            result.set(v1X + _t16 * _sp2, v1Y + _t17 * _sp2, v1Z + _t15 * _sp2);
            return 5;
        }
        result.set(pX - _sp3 * _t110, pY - _sp3 * _t109, pZ - _sp3 * _t111);
        return 7;
    }

    /** Out-of-range path of {@code findClosestPointOnTriangle}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static int findClosestPointOnTriangle_degenerate_mulAdd(double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double pX, double pY, double pZ, @Mutated Double3 result) {
        double _t0 = pZ - v0Z;
        double _t1 = v1X - v0X;
        double _t2 = v1Y - v0Y;
        double _t3 = v1Z - v0Z;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = v2Z - v0Z;
        double _t7 = pX - v2X;
        double _t8 = pY - v2Y;
        double _t9 = pZ - v2Z;
        double _t10 = pX - v0X;
        double _t11 = pY - v0Y;
        double _t12 = pX - v1X;
        double _t13 = pY - v1Y;
        double _t14 = pZ - v1Z;
        double _t15 = v2Z - v1Z;
        double _t16 = v2X - v1X;
        double _t17 = v2Y - v1Y;
        double _t48 = Math.min(unitScale(Math.max(Math.abs(_t1), Math.abs(_t2)), Math.max(Math.abs(_t3), Math.abs(_t4)), Math.max(Math.abs(_t5), Math.abs(_t6))), 1.152921504606847E18 * unitScale(Math.max(Math.abs(_t7), Math.abs(_t8)), Math.max(Math.abs(_t9), Math.abs(Math.max(Math.abs(_t10), Math.abs(_t11)))), Math.max(Math.abs(Math.max(Math.abs(_t0), Math.abs(_t12))), Math.abs(Math.max(Math.abs(_t13), Math.abs(_t14))))));
        double _t67 = _t0 * _t48;
        double _t68 = _t3 * _t48;
        double _t69 = _t10 * _t48;
        double _t70 = _t1 * _t48;
        double _t71 = _t11 * _t48;
        double _t72 = _t2 * _t48;
        double _t73 = _t6 * _t48;
        double _t74 = _t4 * _t48;
        double _t75 = _t5 * _t48;
        double _t76 = _t14 * _t48;
        double _t77 = _t12 * _t48;
        double _t78 = _t13 * _t48;
        double _t79 = _t9 * _t48;
        double _t80 = _t7 * _t48;
        double _t81 = _t8 * _t48;
        double _t82 = _t15 * _t48;
        double _t83 = _t16 * _t48;
        double _t84 = _t17 * _t48;
        double _t109 = _t68 * _t74 - _t70 * _t73;
        double _t110 = _t72 * _t73 - _t68 * _t75;
        double _t111 = _t70 * _t75 - _t72 * _t74;
        double _t119 = _t67 * _t68 + (_t69 * _t70 + _t71 * _t72);
        double _t120 = _t67 * _t73 + (_t69 * _t74 + _t71 * _t75);
        double _t121 = _t76 * _t68 + (_t77 * _t70 + _t78 * _t72);
        double _t122 = _t76 * _t73 + (_t77 * _t74 + _t78 * _t75);
        double _t123 = _t68 * _t68 + (_t70 * _t70 + _t72 * _t72);
        double _sp0 = _t119 / _t123;
        double _t124 = _t79 * _t73 + (_t80 * _t74 + _t81 * _t75);
        double _t125 = _t79 * _t68 + (_t80 * _t70 + _t81 * _t72);
        double _t126 = _t73 * _t73 + (_t74 * _t74 + _t75 * _t75);
        double _sp1 = _t120 / _t126;
        double _t127 = _t82 * _t82 + (_t83 * _t83 + _t84 * _t84);
        double _t130 = _t109 * _t69 - _t110 * _t71;
        double _t131 = _t111 * _t71 - _t109 * _t67;
        double _t132 = _t110 * _t67 - _t111 * _t69;
        double _t134 = _t132 * _t81;
        double _t135 = _t122 - _t121;
        double _sp2 = _t135 / _t127;
        double _t138 = _t131 * _t77 + _t132 * _t78;
        double _sp3 = (_t111 * _t67 + (_t110 * _t69 + _t109 * _t71)) / ((_t111 * _t111 + (_t110 * _t110 + _t109 * _t109)) * _t48);
        if ((_t119 <= 0.0) && (_t120 <= 0.0)) {
            result.set(v0X, v0Y, v0Z);
            return 1;
        }
        if ((_t121 >= 0.0) && (_t122 <= _t121)) {
            result.set(v1X, v1Y, v1Z);
            return 2;
        }
        if ((-(_t130 * _t76 + _t138) <= 0.0) && ((_t119 >= 0.0) && ((_t121 <= 0.0) && (_t123 > 0.0)))) {
            result.set(v0X + _sp0 * _t1, v0Y + _sp0 * _t2, v0Z + _sp0 * _t3);
            return 4;
        }
        if ((_t124 >= 0.0) && (_t125 <= _t124)) {
            result.set(v2X, v2Y, v2Z);
            return 3;
        }
        if ((_t130 * _t79 + (_t131 * _t80 + _t134) <= 0.0) && ((_t120 >= 0.0) && ((_t124 <= 0.0) && (_t126 > 0.0)))) {
            result.set(v0X + _sp1 * _t4, v0Y + _sp1 * _t5, v0Z + _sp1 * _t6);
            return 6;
        }
        if ((_t138 + (_t130 * _t76 + _t110 * _t110) + (_t109 * _t109 + _t111 * _t111 + (-_t130 * _t79 - _t134 - _t131 * _t80)) <= 0.0) && ((_t135 >= 0.0) && ((_t125 - _t124 >= 0.0) && (_t127 > 0.0)))) {
            result.set(v1X + _t16 * _sp2, v1Y + _t17 * _sp2, v1Z + _t15 * _sp2);
            return 5;
        }
        result.set(pX - _sp3 * _t110, pY - _sp3 * _t109, pZ - _sp3 * _t111);
        return 7;
    }

    /**
     * Determine the closest point on the triangle formed by the three given vertices to the given
     * point, and classify which feature of the triangle that point lies on.
     * <p>
     * The point is found by the Voronoi-region cascade of the triangle, tested in this order: the
     * vertex region of the first vertex, the vertex region of the second vertex, the region of the
     * edge between those two, the vertex region of the third vertex, the region of the edge from
     * the third vertex back to the first, the region of the edge between the second and third
     * vertices, and last the face region, which claims everything left over. The first region that
     * claims the point decides the result, and the classification reports which region that was -
     * one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>, <code>POINT_ON_TRIANGLE_VERTEX_1</code>,
     * <code>POINT_ON_TRIANGLE_VERTEX_2</code>, <code>POINT_ON_TRIANGLE_EDGE_01</code>,
     * <code>POINT_ON_TRIANGLE_EDGE_12</code>, <code>POINT_ON_TRIANGLE_EDGE_20</code> or
     * <code>POINT_ON_TRIANGLE_FACE</code>. There is always a closest point, so there is no miss
     * case.
     * <p>
     * The point need not lie in the triangle's plane: one whose orthogonal projection falls inside
     * the triangle yields that projection, and the region code is then
     * <code>POINT_ON_TRIANGLE_FACE</code>. The regions are decided with the signed sub-triangle
     * areas (triple products against the triangle's normal), which stays accurate for thin
     * triangles. A degenerate triangle - collinear or coincident vertices - yields the closest
     * point of the segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param p the point to find the closest point to
     * @param result will hold the closest point on the triangle to the given point
     * @return one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>,
     *        <code>POINT_ON_TRIANGLE_VERTEX_1</code>, <code>POINT_ON_TRIANGLE_VERTEX_2</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_01</code>, <code>POINT_ON_TRIANGLE_EDGE_12</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_20</code> or <code>POINT_ON_TRIANGLE_FACE</code>, saying
     *        which feature of the triangle the closest point lies on - this kernel has no miss
     *        code, it always finds a closest point
     */
    public static int findClosestPointOnTriangle(Double3R v0, Double3R v1, Double3R v2, Double3R p, @Mutated Double3 result) {
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        double[] pData = ((Double3Impl) p).data;
        return findClosestPointOnTriangle(v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], pData[0], pData[1], pData[2], result);
    }

    /**
     * Determine the point on the triangle with the three given vertices that is closest to the
     * given point, and classify which feature of the triangle that point belongs to: one of the
     * three vertices, one of the three edges, or the face.
     * <p>
     * The vertices may be given in either winding order. The Voronoi regions are decided with the
     * signed sub-triangle areas (cross products), which stays accurate for thin triangles, and a
     * point in the face region is returned as it is. A degenerate triangle - collinear or
     * coincident vertices - yields the closest point of the segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param pX the x coordinate of the point to find the closest point to
     * @param pY the y coordinate of the point to find the closest point to
     * @param result will hold the closest point on the triangle
     * @return one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>,
     *        <code>POINT_ON_TRIANGLE_VERTEX_1</code>, <code>POINT_ON_TRIANGLE_VERTEX_2</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_01</code>, <code>POINT_ON_TRIANGLE_EDGE_12</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_20</code> or <code>POINT_ON_TRIANGLE_FACE</code>, telling
     *        which feature of the triangle the closest point belongs to
     */
    public static int findClosestPointOnTriangle(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, @Mutated Double2 result) {
        if (!org.joml2.internal.FmaSwitch.ON) return findClosestPointOnTriangle_mulAdd(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result);
        double _t0 = pX - v0X;
        double _t1 = v1X - v0X;
        double _t2 = pY - v0Y;
        double _t3 = v1Y - v0Y;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = pX - v1X;
        double _t7 = pY - v1Y;
        double _t9 = pY - v2Y;
        double _t11 = v2Y - v1Y;
        double _t12 = v1Y - v2Y;
        return findClosestPointOnTriangle_s7f1e66d6_1_fma(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result, _t0, _t1, _t2, _t3, _t4, _t5, _t6, _t7, pX - v2X, _t9, v2X - v1X, _t11, _t12, _t2 * _t3, _t2 * _t5, _t7 * _t3, _t7 * _t5, _t9 * _t5, _t9 * _t3, _t7 * _t11, _t9 * _t12, -(_t6 * _t2), -(_t3 * _t4), -_t0 * _t9, java.lang.Math.fma(_t1, _t1, _t3 * _t3), java.lang.Math.fma(_t4, _t4, _t5 * _t5));
    }

    /** {@code findClosestPointOnTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static int findClosestPointOnTriangle_mulAdd(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, @Mutated Double2 result) {
        double _t0 = pX - v0X;
        double _t1 = v1X - v0X;
        double _t2 = pY - v0Y;
        double _t3 = v1Y - v0Y;
        double _t4 = v2X - v0X;
        double _t5 = v2Y - v0Y;
        double _t6 = pX - v1X;
        double _t7 = pY - v1Y;
        double _t9 = pY - v2Y;
        double _t11 = v2Y - v1Y;
        double _t12 = v1Y - v2Y;
        return findClosestPointOnTriangle_s7f1e66d6_1_mulAdd(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result, _t0, _t1, _t2, _t3, _t4, _t5, _t6, _t7, pX - v2X, _t9, v2X - v1X, _t11, _t12, _t2 * _t3, _t2 * _t5, _t7 * _t3, _t7 * _t5, _t9 * _t5, _t9 * _t3, _t7 * _t11, _t9 * _t12, -(_t6 * _t2), -(_t3 * _t4), -_t0 * _t9, _t1 * _t1 + _t3 * _t3, _t4 * _t4 + _t5 * _t5);
    }

    /** Piece 2 of {@code findClosestPointOnTriangle}, split to fit the inline budget; reached only through it. */
    private static int findClosestPointOnTriangle_s7f1e66d6_1_fma(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, Double2 result, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t20, double _t21, double _t24, double _t25, double _t30, double _t31, double _t33, double _t38, double _t40) {
        double _t42 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t46 = java.lang.Math.fma(_t1, _t5, _t31);
        double _t50 = java.lang.Math.fma(_t0, _t1, _t13) + java.lang.Math.fma(_t2, _t3, -_t13);
        double _t51 = java.lang.Math.fma(_t0, _t4, _t14) + java.lang.Math.fma(_t2, _t5, -_t14);
        double _t52 = java.lang.Math.fma(_t6, _t1, _t15) + java.lang.Math.fma(_t7, _t3, -_t15);
        double _t54 = java.lang.Math.fma(_t6, _t10, _t24) + java.lang.Math.fma(_t7, _t11, -_t24);
        if ((_t50 <= 0.0) && (_t51 <= 0.0)) {
            result.set(v0X, v0Y);
            return 1;
        }
        if ((_t52 >= 0.0) && (java.lang.Math.fma(_t6, _t4, _t16) + java.lang.Math.fma(_t7, _t5, -_t16) <= _t52)) {
            result.set(v1X, v1Y);
            return 2;
        }
        return findClosestPointOnTriangle_s7f1e66d6_2_fma(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result, _t0, _t1, _t2, _t3, _t4, _t5, _t6, _t7, _t8, _t9, _t10, _t11, _t12, _t21, _t25, _t30, _t33, _t38, _t40, _t42, _t46, _t50, _t50 / _t38, _t51, _t51 / _t40, _t52, java.lang.Math.fma(_t8, _t4, _t20) + java.lang.Math.fma(_t9, _t5, -_t20), _t54, _t54 / _t42, _t46 - java.lang.Math.fma(_t3, _t4, _t31));
    }

    /** Piece 2 of {@code findClosestPointOnTriangle}, split to fit the inline budget; reached only through it. */
    private static int findClosestPointOnTriangle_s7f1e66d6_1_mulAdd(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, Double2 result, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t20, double _t21, double _t24, double _t25, double _t30, double _t31, double _t33, double _t38, double _t40) {
        double _t42 = _t10 * _t10 + _t11 * _t11;
        double _t46 = _t1 * _t5 + _t31;
        double _t50 = _t0 * _t1 + _t13 + (_t2 * _t3 - _t13);
        double _t51 = _t0 * _t4 + _t14 + (_t2 * _t5 - _t14);
        double _t52 = _t6 * _t1 + _t15 + (_t7 * _t3 - _t15);
        double _t54 = _t6 * _t10 + _t24 + (_t7 * _t11 - _t24);
        if ((_t50 <= 0.0) && (_t51 <= 0.0)) {
            result.set(v0X, v0Y);
            return 1;
        }
        if ((_t52 >= 0.0) && (_t6 * _t4 + _t16 + (_t7 * _t5 - _t16) <= _t52)) {
            result.set(v1X, v1Y);
            return 2;
        }
        return findClosestPointOnTriangle_s7f1e66d6_2_mulAdd(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result, _t0, _t1, _t2, _t3, _t4, _t5, _t6, _t7, _t8, _t9, _t10, _t11, _t12, _t21, _t25, _t30, _t33, _t38, _t40, _t42, _t46, _t50, _t50 / _t38, _t51, _t51 / _t40, _t52, _t8 * _t4 + _t20 + (_t9 * _t5 - _t20), _t54, _t54 / _t42, _t46 - (_t3 * _t4 + _t31));
    }

    /** Piece 3 of {@code findClosestPointOnTriangle}, split to fit the inline budget; reached only through it. */
    private static int findClosestPointOnTriangle_s7f1e66d6_2_fma(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, Double2 result, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t12, double _t21, double _t25, double _t30, double _t33, double _t38, double _t40, double _t42, double _t46, double _t50, double _sp0, double _t51, double _sp1, double _t52, double _t53, double _t54, double _sp2, double _t55) {
        if (((java.lang.Math.fma(_t0, _t7, _t30) - java.lang.Math.fma(_t6, _t2, _t30)) * _t55 <= 0.0) && ((_t50 >= 0.0) && ((_t52 <= 0.0) && (_t38 > 0.0)))) {
            result.set(v0X + _sp0 * _t1, v0Y + _sp0 * _t3);
            return 4;
        }
        if ((_t53 >= 0.0) && (java.lang.Math.fma(_t8, _t1, _t21) + java.lang.Math.fma(_t9, _t3, -_t21) <= _t53)) {
            result.set(v2X, v2Y);
            return 3;
        }
        if (((java.lang.Math.fma(_t8, _t2, _t33) - java.lang.Math.fma(_t0, _t9, _t33)) * _t55 <= 0.0) && ((_t51 >= 0.0) && ((_t53 <= 0.0) && (_t40 > 0.0)))) {
            result.set(v0X + _sp1 * _t4, v0Y + _sp1 * _t5);
            return 6;
        }
        if ((java.lang.Math.fma(_t2, _t10, java.lang.Math.fma(-_t0, _t7, java.lang.Math.fma(_t0, _t9, _t46))) * _t55 <= 0.0) && ((_t54 >= 0.0) && ((java.lang.Math.fma(_t8, v1X - v2X, _t25) + java.lang.Math.fma(_t9, _t12, -_t25) >= 0.0) && (_t42 > 0.0)))) {
            result.set(v1X + _t10 * _sp2, v1Y + _t11 * _sp2);
            return 5;
        }
        result.set(pX, pY);
        return 7;
    }

    /** Piece 3 of {@code findClosestPointOnTriangle}, split to fit the inline budget; reached only through it. */
    private static int findClosestPointOnTriangle_s7f1e66d6_2_mulAdd(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, Double2 result, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _t11, double _t12, double _t21, double _t25, double _t30, double _t33, double _t38, double _t40, double _t42, double _t46, double _t50, double _sp0, double _t51, double _sp1, double _t52, double _t53, double _t54, double _sp2, double _t55) {
        if (((_t0 * _t7 + _t30 - (_t6 * _t2 + _t30)) * _t55 <= 0.0) && ((_t50 >= 0.0) && ((_t52 <= 0.0) && (_t38 > 0.0)))) {
            result.set(v0X + _sp0 * _t1, v0Y + _sp0 * _t3);
            return 4;
        }
        if ((_t53 >= 0.0) && (_t8 * _t1 + _t21 + (_t9 * _t3 - _t21) <= _t53)) {
            result.set(v2X, v2Y);
            return 3;
        }
        if (((_t8 * _t2 + _t33 - (_t0 * _t9 + _t33)) * _t55 <= 0.0) && ((_t51 >= 0.0) && ((_t53 <= 0.0) && (_t40 > 0.0)))) {
            result.set(v0X + _sp1 * _t4, v0Y + _sp1 * _t5);
            return 6;
        }
        if (((_t2 * _t10 + (_t0 * _t9 + _t46 - _t0 * _t7)) * _t55 <= 0.0) && ((_t54 >= 0.0) && ((_t8 * (v1X - v2X) + _t25 + (_t9 * _t12 - _t25) >= 0.0) && (_t42 > 0.0)))) {
            result.set(v1X + _t10 * _sp2, v1Y + _t11 * _sp2);
            return 5;
        }
        result.set(pX, pY);
        return 7;
    }

    /**
     * Determine the point on the triangle with the three given vertices that is closest to the
     * given point, and classify which feature of the triangle that point belongs to: one of the
     * three vertices, one of the three edges, or the face.
     * <p>
     * The vertices may be given in either winding order. The Voronoi regions are decided with the
     * signed sub-triangle areas (cross products), which stays accurate for thin triangles, and a
     * point in the face region is returned as it is. A degenerate triangle - collinear or
     * coincident vertices - yields the closest point of the segment or point it collapses to.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.1.5 "Closest Point on Triangle to
     * Point"
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param p the point to find the closest point to
     * @param result will hold the closest point on the triangle
     * @return one of <code>POINT_ON_TRIANGLE_VERTEX_0</code>,
     *        <code>POINT_ON_TRIANGLE_VERTEX_1</code>, <code>POINT_ON_TRIANGLE_VERTEX_2</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_01</code>, <code>POINT_ON_TRIANGLE_EDGE_12</code>,
     *        <code>POINT_ON_TRIANGLE_EDGE_20</code> or <code>POINT_ON_TRIANGLE_FACE</code>, telling
     *        which feature of the triangle the closest point belongs to
     */
    public static int findClosestPointOnTriangle(Double2R v0, Double2R v1, Double2R v2, Double2R p, @Mutated Double2 result) {
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        double[] pData = ((Double2Impl) p).data;
        return findClosestPointOnTriangle(v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1], pData[0], pData[1], result);
    }

    /**
     * Compute the orthogonal projection of the given point onto the plane with the general plane
     * equation <i>a*x + b*y + c*z + d = 0</i>, where <code>(a, b, c)</code> is the given plane
     * normal.
     * <p>
     * The plane normal does not need to be normalized - the projection divides by its squared
     * length.
     * <p>
     * Valid input: {@code (nX, nY, nZ)} must be non-zero.
     *
     * @param pX the x coordinate of the point to project
     * @param pY the y coordinate of the point to project
     * @param pZ the z coordinate of the point to project
     * @param nX the x coordinate of the plane's normal
     * @param nY the y coordinate of the plane's normal
     * @param nZ the z coordinate of the plane's normal
     * @param d the constant in the plane equation
     * @return the orthogonal projection of the given point onto the plane
     */
    public static Double3 projectPointOnPlane(double pX, double pY, double pZ, double nX, double nY, double nZ, double d) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _sp0 = java.lang.Math.fma(nX, pX, java.lang.Math.fma(nY, pY, java.lang.Math.fma(nZ, pZ, d))) / java.lang.Math.fma(nZ, nZ, java.lang.Math.fma(nX, nX, nY * nY));
            return Joml.double3(pX - nX * _sp0, pY - nY * _sp0, pZ - nZ * _sp0);
        } else {
            double _sp0 = (nX * pX + (nY * pY + (nZ * pZ + d))) / (nZ * nZ + (nX * nX + nY * nY));
            return Joml.double3(pX - nX * _sp0, pY - nY * _sp0, pZ - nZ * _sp0);
        }
    }

    /**
     * Compute the orthogonal projection of the given point onto the plane with the general plane
     * equation <i>a*x + b*y + c*z + d = 0</i>, where <code>(a, b, c)</code> is the given plane
     * normal.
     * <p>
     * The plane normal does not need to be normalized - the projection divides by its squared
     * length.
     * <p>
     * Valid input: {@code n} must be non-zero.
     *
     * @param p the point to project
     * @param n the plane's normal
     * @param d the constant in the plane equation
     * @return the orthogonal projection of the given point onto the plane
     */
    public static Double3 projectPointOnPlane(Double3R p, Double3R n, double d) {
        double[] pData = ((Double3Impl) p).data;
        double[] nData = ((Double3Impl) n).data;
        return projectPointOnPlane(pData[0], pData[1], pData[2], nData[0], nData[1], nData[2], d);
    }

    /**
     * Determine the signed distance of the given point to the line specified via its general line
     * equation <i>a*x + b*y + c = 0</i>.
     * <p>
     * The sign follows the line equation: the distance is positive for points on the side the
     * vector <code>(a, b)</code> points to and negative on the other side. The coefficients need
     * not be normalized, since the numerator is divided by the length of <code>(a, b)</code>, but
     * <code>a</code> and <code>b</code> must not both be zero.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero.
     *
     * @param pointX the x coordinate of the point to measure the distance to
     * @param pointY the y coordinate of the point to measure the distance to
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @return the signed distance from the point to the line
     */
    public static double distancePointLine(double pointX, double pointY, double a, double b, double c) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(a, pointX, java.lang.Math.fma(b, pointY, c)) * (1.0 / Math.sqrt(java.lang.Math.fma(a, a, b * b)));
        } else {
            return (a * pointX + (b * pointY + c)) * (1.0 / Math.sqrt(a * a + b * b));
        }
    }

    /**
     * Determine the signed distance of the given point to the line specified via its general line
     * equation <i>a*x + b*y + c = 0</i>.
     * <p>
     * The sign follows the line equation: the distance is positive for points on the side the
     * vector <code>(a, b)</code> points to and negative on the other side. The coefficients need
     * not be normalized, since the numerator is divided by the length of <code>(a, b)</code>, but
     * <code>a</code> and <code>b</code> must not both be zero.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero.
     *
     * @param point the point to measure the distance to
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @return the signed distance from the point to the line
     */
    public static double distancePointLine(Double2R point, double a, double b, double c) {
        double[] pointData = ((Double2Impl) point).data;
        return distancePointLine(pointData[0], pointData[1], a, b, c);
    }

    /**
     * Compute the distance of the given point to the line defined by the two points
     * <code>(x0, y0, z0)</code> and <code>(x1, y1, z1)</code>.
     * <p>
     * The line is unbounded: the distance is measured to the whole line through both points, not to
     * the line segment between them. The two points must be distinct, because the computation
     * divides by the squared distance between them.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance3-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (x0, y0, z0)} and {@code (x1, y1, z1)} must differ.
     *
     * @param pX the x coordinate of the point to measure the distance to
     * @param pY the y coordinate of the point to measure the distance to
     * @param pZ the z coordinate of the point to measure the distance to
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param z0 the z coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param z1 the z coordinate of the second point on the line
     * @return the distance between the point and the line
     */
    public static double distancePointLine(double pX, double pY, double pZ, double x0, double y0, double z0, double x1, double y1, double z1) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = x1 - x0;
            double _t1 = y0 - pY;
            double _t2 = x0 - pX;
            double _t3 = y1 - y0;
            double _t4 = z1 - z0;
            double _t5 = z0 - pZ;
            double _t12 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
            double _t13 = java.lang.Math.fma(_t2, _t4, -(_t0 * _t5));
            double _t14 = java.lang.Math.fma(_t3, _t5, -(_t1 * _t4));
            return Math.sqrt(java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14)) / java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t0, _t0, _t3 * _t3)));
        } else {
            double _t0 = x1 - x0;
            double _t1 = y0 - pY;
            double _t2 = x0 - pX;
            double _t3 = y1 - y0;
            double _t4 = z1 - z0;
            double _t5 = z0 - pZ;
            double _t12 = _t0 * _t1 - _t2 * _t3;
            double _t13 = _t2 * _t4 - _t0 * _t5;
            double _t14 = _t3 * _t5 - _t1 * _t4;
            return Math.sqrt((_t12 * _t12 + (_t13 * _t13 + _t14 * _t14)) / (_t4 * _t4 + (_t0 * _t0 + _t3 * _t3)));
        }
    }

    /**
     * Compute the distance of the given point to the line defined by the two points
     * <code>(x0, y0, z0)</code> and <code>(x1, y1, z1)</code>.
     * <p>
     * The line is unbounded: the distance is measured to the whole line through both points, not to
     * the line segment between them. The two points must be distinct, because the computation
     * divides by the squared distance between them.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance3-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (x0, y0, z0)} and {@code (x1, y1, z1)} must differ.
     *
     * @param p the point to measure the distance to
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param z0 the z coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param z1 the z coordinate of the second point on the line
     * @return the distance between the point and the line
     */
    public static double distancePointLine(Double3R p, double x0, double y0, double z0, double x1, double y1, double z1) {
        double[] pData = ((Double3Impl) p).data;
        return distancePointLine(pData[0], pData[1], pData[2], x0, y0, z0, x1, y1, z1);
    }

    /**
     * Determine the signed distance of the given point to the line defined by the two points
     * <code>(x0, y0)</code> and <code>(x1, y1)</code>.
     * <p>
     * The line is infinite in both directions - the distance is measured to the whole line through
     * the two points, not to the line segment between them. The two points must be distinct: their
     * distance is the divisor of the result and is not guarded against zero. The sign is positive
     * for points lying to the right of the direction from <code>(x0, y0)</code> to
     * <code>(x1, y1)</code> and negative for points to its left, in a coordinate system whose x
     * axis points right and whose y axis points up; swapping the two points flips the sign.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ.
     *
     * @param pointX the x coordinate of the point to measure the distance to
     * @param pointY the y coordinate of the point to measure the distance to
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return the signed distance from the point to the line
     */
    public static double distancePointLine(double pointX, double pointY, double x0, double y0, double x1, double y1) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = x1 - x0;
            double _t1 = x0 - pointX;
            double _t2 = y1 - y0;
            double _t4 = -(_t1 * _t2);
            return (java.lang.Math.fma(_t0, y0 - pointY, _t4) - java.lang.Math.fma(_t1, _t2, _t4)) * (1.0 / Math.sqrt(java.lang.Math.fma(_t0, _t0, _t2 * _t2)));
        } else {
            double _t0 = x1 - x0;
            double _t1 = x0 - pointX;
            double _t2 = y1 - y0;
            double _t4 = -(_t1 * _t2);
            return (_t0 * (y0 - pointY) + _t4 - (_t1 * _t2 + _t4)) * (1.0 / Math.sqrt(_t0 * _t0 + _t2 * _t2));
        }
    }

    /**
     * Determine the signed distance of the given point to the line defined by the two points
     * <code>(x0, y0)</code> and <code>(x1, y1)</code>.
     * <p>
     * The line is infinite in both directions - the distance is measured to the whole line through
     * the two points, not to the line segment between them. The two points must be distinct: their
     * distance is the divisor of the result and is not guarded against zero. The sign is positive
     * for points lying to the right of the direction from <code>(x0, y0)</code> to
     * <code>(x1, y1)</code> and negative for points to its left, in a coordinate system whose x
     * axis points right and whose y axis points up; swapping the two points flips the sign.
     * <p>
     * Reference: <a
     * href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">http://mathworld.wolfram.com</a>
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ.
     *
     * @param point the point to measure the distance to
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return the signed distance from the point to the line
     */
    public static double distancePointLine(Double2R point, double x0, double y0, double x1, double y1) {
        double[] pointData = ((Double2Impl) point).data;
        return distancePointLine(pointData[0], pointData[1], x0, y0, x1, y1);
    }

    /**
     * Determine the signed distance of the given point to the plane specified via its general plane
     * equation <i>a*x + b*y + c*z + d = 0</i>.
     * <p>
     * The plane's normal <code>(a, b, c)</code> need not be of unit length: the result is divided
     * by that normal's length. The distance is positive iff the point lies on the side the normal
     * points to, negative on the opposite side, and zero on the plane itself.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param pointX the x coordinate of the point to measure the distance to
     * @param pointY the y coordinate of the point to measure the distance to
     * @param pointZ the z coordinate of the point to measure the distance to
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @return the signed distance between the point and the plane
     */
    public static double distancePointPlane(double pointX, double pointY, double pointZ, double a, double b, double c, double d) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(a, pointX, java.lang.Math.fma(b, pointY, java.lang.Math.fma(c, pointZ, d))) * (1.0 / Math.sqrt(java.lang.Math.fma(c, c, java.lang.Math.fma(a, a, b * b))));
        } else {
            return (a * pointX + (b * pointY + (c * pointZ + d))) * (1.0 / Math.sqrt(c * c + (a * a + b * b)));
        }
    }

    /**
     * Determine the signed distance of the given point to the plane specified via its general plane
     * equation <i>a*x + b*y + c*z + d = 0</i>.
     * <p>
     * The plane's normal <code>(a, b, c)</code> need not be of unit length: the result is divided
     * by that normal's length. The distance is positive iff the point lies on the side the normal
     * points to, negative on the opposite side, and zero on the plane itself.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param point the point to measure the distance to
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @return the signed distance between the point and the plane
     */
    public static double distancePointPlane(Double3R point, double a, double b, double c, double d) {
        double[] pointData = ((Double3Impl) point).data;
        return distancePointPlane(pointData[0], pointData[1], pointData[2], a, b, c, d);
    }

    /**
     * Determine the signed distance of the given point to the plane of the triangle specified by
     * its three vertices.
     * <p>
     * If the point lies on the front-facing side of the triangle's plane, that is, if the triangle
     * has counter-clockwise winding order as seen from the point, then this method returns a
     * positive number.
     * <p>
     * The plane's normal is computed as the cross product of the edges <i>v1 - v0</i> and <i>v2 -
     * v0</i>, and the result is divided by that normal's length, so a degenerate triangle whose
     * three vertices are collinear yields <code>NaN</code>.
     * <p>
     * Valid input: {@code (v0X, v0Y, v0Z)}, {@code (v1X, v1Y, v1Z)} and {@code (v2X, v2Y, v2Z)}
     * must not be collinear.
     *
     * @param pointX the x coordinate of the point to measure the distance to
     * @param pointY the y coordinate of the point to measure the distance to
     * @param pointZ the z coordinate of the point to measure the distance to
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @return the signed distance between the point and the plane of the triangle
     */
    public static double distancePointPlane(double pointX, double pointY, double pointZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        if (!org.joml2.internal.FmaSwitch.ON) return distancePointPlane_mulAdd(pointX, pointY, pointZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t14 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        double _t15 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        double _t16 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        double _t18 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1)) * 4.440892098500626E-16;
        double _ct0 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16));
        if (!(_ct0 > java.lang.Math.fma(_t18, _t18, 2.2250738585072014E-308) && _ct0 < Double.POSITIVE_INFINITY)) return distancePointPlane_degenerate_fma(pointX, pointY, pointZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        return (java.lang.Math.fma(pointZ, _t14, java.lang.Math.fma(pointX, _t15, pointY * _t16)) - java.lang.Math.fma(v0Z, _t14, java.lang.Math.fma(v0X, _t15, v0Y * _t16))) * (1.0 / Math.sqrt(_ct0));
    }

    /** {@code distancePointPlane} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double distancePointPlane_mulAdd(double pointX, double pointY, double pointZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t14 = _t0 * _t1 - _t2 * _t3;
        double _t15 = _t2 * _t4 - _t5 * _t1;
        double _t16 = _t5 * _t3 - _t0 * _t4;
        double _t18 = (_t5 * _t4 + (_t0 * _t3 + _t2 * _t1)) * 4.440892098500626E-16;
        double _ct0 = _t14 * _t14 + (_t15 * _t15 + _t16 * _t16);
        if (!(_ct0 > _t18 * _t18 + 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return distancePointPlane_degenerate_mulAdd(pointX, pointY, pointZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        return (pointZ * _t14 + (pointX * _t15 + pointY * _t16) - (v0Z * _t14 + (v0X * _t15 + v0Y * _t16))) * (1.0 / Math.sqrt(_ct0));
    }

    /** Out-of-range path of {@code distancePointPlane}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static double distancePointPlane_degenerate_fma(double pointX, double pointY, double pointZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        double _t20 = Math.min(4.49423283715579E307, unitScale(Math.max(Math.abs(v2X), Math.abs(v2Y)), Math.max(Math.abs(v2Z), Math.abs(Math.max(Math.abs(v0X), Math.abs(v0Y)))), Math.max(Math.abs(Math.max(Math.abs(v0Z), Math.abs(v1X))), Math.abs(Math.max(Math.abs(v1Y), Math.abs(v1Z))))) * 3.196670515523576E147);
        double _t30 = v0Y * _t20;
        double _t31 = v1Y * _t20;
        double _t32 = v2Y * _t20;
        double _t33 = v0Z * _t20;
        double _t34 = v1Z * _t20;
        double _t35 = v2Z * _t20;
        double _t36 = v0X * _t20;
        double _t37 = v1X * _t20;
        double _t38 = v2X * _t20;
        double _t39 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t40 = detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0, 1.0, 1.0);
        double _t41 = detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t42 = unitScale(_t39, _t40, _t41);
        double _t46 = _t42 * _t41;
        double _t47 = _t42 * _t39;
        double _t48 = _t42 * _t40;
        return (java.lang.Math.fma(pointZ, _t46, java.lang.Math.fma(pointX, _t47, pointY * _t48)) - java.lang.Math.fma(v0Z, _t46, java.lang.Math.fma(v0X, _t47, v0Y * _t48))) * (1.0 / Math.sqrt(java.lang.Math.fma(_t46, _t46, java.lang.Math.fma(_t47, _t47, _t48 * _t48))));
    }

    /** Out-of-range path of {@code distancePointPlane}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static double distancePointPlane_degenerate_mulAdd(double pointX, double pointY, double pointZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        double _t20 = Math.min(4.49423283715579E307, unitScale(Math.max(Math.abs(v2X), Math.abs(v2Y)), Math.max(Math.abs(v2Z), Math.abs(Math.max(Math.abs(v0X), Math.abs(v0Y)))), Math.max(Math.abs(Math.max(Math.abs(v0Z), Math.abs(v1X))), Math.abs(Math.max(Math.abs(v1Y), Math.abs(v1Z))))) * 3.196670515523576E147);
        double _t30 = v0Y * _t20;
        double _t31 = v1Y * _t20;
        double _t32 = v2Y * _t20;
        double _t33 = v0Z * _t20;
        double _t34 = v1Z * _t20;
        double _t35 = v2Z * _t20;
        double _t36 = v0X * _t20;
        double _t37 = v1X * _t20;
        double _t38 = v2X * _t20;
        double _t39 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t40 = detCold(_t33, _t34, _t35, _t36, _t37, _t38, 1.0, 1.0, 1.0);
        double _t41 = detCold(_t36, _t37, _t38, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t42 = unitScale(_t39, _t40, _t41);
        double _t46 = _t42 * _t41;
        double _t47 = _t42 * _t39;
        double _t48 = _t42 * _t40;
        return (pointZ * _t46 + (pointX * _t47 + pointY * _t48) - (v0Z * _t46 + (v0X * _t47 + v0Y * _t48))) * (1.0 / Math.sqrt(_t46 * _t46 + (_t47 * _t47 + _t48 * _t48)));
    }

    /**
     * Determine the signed distance of the given point to the plane of the triangle specified by
     * its three vertices.
     * <p>
     * If the point lies on the front-facing side of the triangle's plane, that is, if the triangle
     * has counter-clockwise winding order as seen from the point, then this method returns a
     * positive number.
     * <p>
     * The plane's normal is computed as the cross product of the edges <i>v1 - v0</i> and <i>v2 -
     * v0</i>, and the result is divided by that normal's length, so a degenerate triangle whose
     * three vertices are collinear yields <code>NaN</code>.
     * <p>
     * Valid input: {@code v0}, {@code v1} and {@code v2} must not be collinear.
     *
     * @param point the point to measure the distance to
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @return the signed distance between the point and the plane of the triangle
     */
    public static double distancePointPlane(Double3R point, Double3R v0, Double3R v1, Double3R v2) {
        double[] pointData = ((Double3Impl) point).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return distancePointPlane(pointData[0], pointData[1], pointData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2]);
    }

    /**
     * Compute the lowest root <i>x</i> of the quadratic equation <i>a*x*x + b*x + c = 0</i> that
     * lies strictly between <code>0</code> and <code>maxR</code>.
     * <p>
     * Both bounds are exclusive. The smaller of the two roots is taken when it lies in that open
     * range, otherwise the larger root is taken when it does; when neither root qualifies, or when
     * the discriminant <i>b*b - 4*a*c</i> is negative, the result is positive infinity. The roots
     * are formed with the numerically stable <i>q = -(b + sign(b)*sqrt(b*b - 4*a*c)) / 2</i>, as
     * <i>q / a</i> and <i>c / q</i>, so a root near zero keeps its precision; with
     * <code>a = 0</code> the equation is linear and its root <i>-c / b</i> is used.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param a the quadratic factor
     * @param b the linear factor
     * @param c the constant
     * @param maxR the exclusive upper bound for the root
     * @return the lowest root of the quadratic equation that lies strictly between <code>0</code>
     *        and <code>maxR</code>, or positive infinity when there is no such root
     */
    public static double computeLowestRoot(double a, double b, double c, double maxR) {
        if (!org.joml2.internal.FmaSwitch.ON) return computeLowestRoot_mulAdd(a, b, c, maxR);
        double _t0 = 4.0 * a;
        double _t2 = -(c * _t0);
        double _t5 = java.lang.Math.fma(b, b, _t2) - java.lang.Math.fma(c, _t0, _t2);
        double _t9 = -0.5 * (b + Math.copySign(Math.sqrt(_t5), b));
        double _t10 = _t9 / a;
        double _t11 = c / _t9;
        double _t12 = Math.min(_t10, _t11);
        double _t13 = Math.max(_t10, _t11);
        double _t15 = _t13 > 0.0 ? _t13 < maxR ? _t13 : Double.POSITIVE_INFINITY : Double.POSITIVE_INFINITY;
        return _t5 < 0.0 ? Double.POSITIVE_INFINITY : _t12 > 0.0 ? _t12 < maxR ? _t12 : _t15 : _t15;
    }

    /** {@code computeLowestRoot} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double computeLowestRoot_mulAdd(double a, double b, double c, double maxR) {
        double _t0 = 4.0 * a;
        double _t2 = -(c * _t0);
        double _t5 = b * b + _t2 - (c * _t0 + _t2);
        double _t9 = -0.5 * (b + Math.copySign(Math.sqrt(_t5), b));
        double _t10 = _t9 / a;
        double _t11 = c / _t9;
        double _t12 = Math.min(_t10, _t11);
        double _t13 = Math.max(_t10, _t11);
        double _t15 = _t13 > 0.0 ? _t13 < maxR ? _t13 : Double.POSITIVE_INFINITY : Double.POSITIVE_INFINITY;
        return _t5 < 0.0 ? Double.POSITIVE_INFINITY : _t12 > 0.0 ? _t12 < maxR ? _t12 : _t15 : _t15;
    }

    /**
     * Determine whether the first circle, with the given center and the square radius
     * {@code radiusSquaredA}, intersects the second circle, with the given center and the square
     * radius {@code radiusSquaredB}, and compute the line segment connecting the two points in
     * which the circles cross.
     * <p>
     * Both radii are passed squared. There is no intersection when the circles are disjoint, when
     * one circle strictly contains the other, or when the two centers coincide. Circles that only
     * touch, externally or internally, are the exact boundary of the test: the line segment
     * degenerates to zero half-length there, and rounding decides whether such a touch is still
     * reported as an intersection.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param aX the x coordinate of the first circle's center
     * @param aY the y coordinate of the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param bX the x coordinate of the second circle's center
     * @param bY the y coordinate of the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the boundaries of the two circles cross or touch (not when one
     *        circle contains the other)
     */
    public static boolean intersectCircleCircle(double aX, double aY, double radiusSquaredA, double bX, double bY, double radiusSquaredB, @Mutated Double3 intersectionCenterAndHL) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectCircleCircle_mulAdd(aX, aY, radiusSquaredA, bX, bY, radiusSquaredB, intersectionCenterAndHL);
        double _t0 = bX - aX;
        double _t1 = bY - aY;
        double _t2 = radiusSquaredB < radiusSquaredA ? radiusSquaredB : radiusSquaredA;
        double _t6 = java.lang.Math.fma(_t0, _t0, _t1 * _t1);
        double _t10 = 0.5 + (_t2 - (radiusSquaredB < radiusSquaredA ? radiusSquaredA : radiusSquaredB)) / (_t6 + _t6);
        double _t13 = Math.sqrt(java.lang.Math.fma(-_t6, _t10 * _t10, _t2));
        if ((_t6 != 0.0) && (_t13 >= 0.0)) {
            intersectionCenterAndHL.set(java.lang.Math.fma(_t10, radiusSquaredB < radiusSquaredA ? aX - bX : _t0, radiusSquaredB < radiusSquaredA ? bX : aX), java.lang.Math.fma(_t10, radiusSquaredB < radiusSquaredA ? aY - bY : _t1, radiusSquaredB < radiusSquaredA ? bY : aY), _t13);
            return true;
        }
        return false;
    }

    /** {@code intersectCircleCircle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectCircleCircle_mulAdd(double aX, double aY, double radiusSquaredA, double bX, double bY, double radiusSquaredB, @Mutated Double3 intersectionCenterAndHL) {
        double _t0 = bX - aX;
        double _t1 = bY - aY;
        double _t2 = radiusSquaredB < radiusSquaredA ? radiusSquaredB : radiusSquaredA;
        double _t6 = _t0 * _t0 + _t1 * _t1;
        double _t10 = 0.5 + (_t2 - (radiusSquaredB < radiusSquaredA ? radiusSquaredA : radiusSquaredB)) / (_t6 + _t6);
        double _t13 = Math.sqrt(_t2 - _t6 * (_t10 * _t10));
        if ((_t6 != 0.0) && (_t13 >= 0.0)) {
            intersectionCenterAndHL.set(_t10 * (radiusSquaredB < radiusSquaredA ? aX - bX : _t0) + (radiusSquaredB < radiusSquaredA ? bX : aX), _t10 * (radiusSquaredB < radiusSquaredA ? aY - bY : _t1) + (radiusSquaredB < radiusSquaredA ? bY : aY), _t13);
            return true;
        }
        return false;
    }

    /**
     * Determine whether the first circle, with the given center and the square radius
     * {@code radiusSquaredA}, intersects the second circle, with the given center and the square
     * radius {@code radiusSquaredB}, and compute the line segment connecting the two points in
     * which the circles cross.
     * <p>
     * Both radii are passed squared. There is no intersection when the circles are disjoint, when
     * one circle strictly contains the other, or when the two centers coincide. Circles that only
     * touch, externally or internally, are the exact boundary of the test: the line segment
     * degenerates to zero half-length there, and rounding decides whether such a touch is still
     * reported as an intersection.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param a the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param b the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the boundaries of the two circles cross or touch (not when one
     *        circle contains the other)
     */
    public static boolean intersectCircleCircle(Double2R a, double radiusSquaredA, Double2R b, double radiusSquaredB, @Mutated Double3 intersectionCenterAndHL) {
        double[] aData = ((Double2Impl) a).data;
        double[] bData = ((Double2Impl) b).data;
        return intersectCircleCircle(aData[0], aData[1], radiusSquaredA, bData[0], bData[1], radiusSquaredB, intersectionCenterAndHL);
    }

    /**
     * Determine whether the line with the general line equation <i>a*x + b*y + c = 0</i> intersects
     * the circle with the given center and {@code radius}, and compute the line segment in which
     * the two overlap.
     * <p>
     * The line's normal <code>(a, b)</code> need not be of unit length: the signed distance from
     * the circle's center to the line is divided by that normal's length. The chord's center is the
     * point on the line closest to the circle's center. The test is inclusive, so a line that only
     * touches the circle counts as an intersection and yields a half-length of <code>0.0</code>.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the line intersects the circle
     */
    public static boolean intersectLineCircle(double a, double b, double c, double centerX, double centerY, double radius, @Mutated Double3 intersectionCenterAndHL) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t4 = (1.0 / Math.sqrt(java.lang.Math.fma(a, a, b * b)));
            double _t6 = java.lang.Math.fma(a, centerX, java.lang.Math.fma(b, centerY, c)) * _t4;
            if ((-radius <= _t6) && (_t6 <= radius)) {
                intersectionCenterAndHL.set(java.lang.Math.fma(a * _t6, -_t4, centerX), java.lang.Math.fma(b * _t6, -_t4, centerY), Math.sqrt((radius + _t6) * (radius - _t6)));
                return true;
            }
            return false;
        } else {
            double _t4 = (1.0 / Math.sqrt(a * a + b * b));
            double _t6 = (a * centerX + (b * centerY + c)) * _t4;
            if ((-radius <= _t6) && (_t6 <= radius)) {
                intersectionCenterAndHL.set(centerX - a * _t6 * _t4, centerY - b * _t6 * _t4, Math.sqrt((radius + _t6) * (radius - _t6)));
                return true;
            }
            return false;
        }
    }

    /**
     * Determine whether the line with the general line equation <i>a*x + b*y + c = 0</i> intersects
     * the circle with the given center and {@code radius}, and compute the line segment in which
     * the two overlap.
     * <p>
     * The line's normal <code>(a, b)</code> need not be of unit length: the signed distance from
     * the circle's center to the line is divided by that normal's length. The chord's center is the
     * point on the line closest to the circle's center. The test is inclusive, so a line that only
     * touches the circle counts as an intersection and yields a half-length of <code>0.0</code>.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @param center the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the line intersects the circle
     */
    public static boolean intersectLineCircle(double a, double b, double c, Double2R center, double radius, @Mutated Double3 intersectionCenterAndHL) {
        double[] centerData = ((Double2Impl) center).data;
        return intersectLineCircle(a, b, c, centerData[0], centerData[1], radius, intersectionCenterAndHL);
    }

    /**
     * Test whether the line that goes through the two points <code>(x0, y0)</code> and
     * <code>(x1, y1)</code> intersects the circle with the given center and <code>radius</code>,
     * and compute the line segment in which they intersect.
     * <p>
     * The line is the infinite line through both points, not the line segment between them, and the
     * two points must be distinct - for two equal points this method reports no intersection. How
     * far apart the two points are does not matter: the implied line equation is divided by the
     * length of its coefficient vector before it is used.
     * <p>
     * <code>radius</code> is the circle's radius, not its square: the half-length of the chord is
     * <i>sqrt(radius*radius - dist*dist)</i>, with <i>dist</i> the distance from the circle's
     * center to the line.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ; {@code radius} must not be
     * negative.
     *
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the line intersects the circle
     */
    public static boolean intersectLineCircle(double x0, double y0, double x1, double y1, double centerX, double centerY, double radius, @Mutated Double3 intersectionCenterAndHL) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = y0 - y1;
            double _t1 = x1 - x0;
            double _t10 = (1.0 / Math.sqrt(java.lang.Math.fma(_t1, _t1, _t0 * _t0)));
            double _t13 = (java.lang.Math.fma(centerX, _t0, centerY * _t1) + java.lang.Math.fma(x0, y1 - y0, y0 * (x0 - x1))) * _t10;
            if ((-radius <= _t13) && (_t13 <= radius)) {
                intersectionCenterAndHL.set(java.lang.Math.fma(_t0 * _t13, -_t10, centerX), java.lang.Math.fma(_t1 * _t13, -_t10, centerY), Math.sqrt((radius + _t13) * (radius - _t13)));
                return true;
            }
            return false;
        } else {
            double _t0 = y0 - y1;
            double _t1 = x1 - x0;
            double _t10 = (1.0 / Math.sqrt(_t1 * _t1 + _t0 * _t0));
            double _t13 = (centerX * _t0 + centerY * _t1 + (x0 * (y1 - y0) + y0 * (x0 - x1))) * _t10;
            if ((-radius <= _t13) && (_t13 <= radius)) {
                intersectionCenterAndHL.set(centerX - _t0 * _t13 * _t10, centerY - _t1 * _t13 * _t10, Math.sqrt((radius + _t13) * (radius - _t13)));
                return true;
            }
            return false;
        }
    }

    /**
     * Test whether the line that goes through the two points <code>(x0, y0)</code> and
     * <code>(x1, y1)</code> intersects the circle with the given center and <code>radius</code>,
     * and compute the line segment in which they intersect.
     * <p>
     * The line is the infinite line through both points, not the line segment between them, and the
     * two points must be distinct - for two equal points this method reports no intersection. How
     * far apart the two points are does not matter: the implied line equation is divided by the
     * length of its coefficient vector before it is used.
     * <p>
     * <code>radius</code> is the circle's radius, not its square: the half-length of the chord is
     * <i>sqrt(radius*radius - dist*dist)</i>, with <i>dist</i> the distance from the circle's
     * center to the line.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ; {@code radius} must not be
     * negative.
     *
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param center the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL will hold the center of the line segment of intersection in
     *        the <code>(x, y)</code> components and the half-length of that line segment in the z
     *        component
     * @return <code>true</code> iff the line intersects the circle
     */
    public static boolean intersectLineCircle(double x0, double y0, double x1, double y1, Double2R center, double radius, @Mutated Double3 intersectionCenterAndHL) {
        double[] centerData = ((Double2Impl) center).data;
        return intersectLineCircle(x0, y0, x1, y1, centerData[0], centerData[1], radius, intersectionCenterAndHL);
    }

    /**
     * Determine whether the two lines, each specified via two points lying on it, intersect each
     * other, and compute their point of intersection.
     * <p>
     * Both lines are unbounded, so the point of intersection need not lie between the two points
     * given for either line. Parallel lines have no single point of intersection, and neither do
     * coincident lines nor a degenerate line whose two given points are equal.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param ps1x the x coordinate of the first point on the first line
     * @param ps1y the y coordinate of the first point on the first line
     * @param pe1x the x coordinate of the second point on the first line
     * @param pe1y the y coordinate of the second point on the first line
     * @param ps2x the x coordinate of the first point on the second line
     * @param ps2y the y coordinate of the first point on the second line
     * @param pe2x the x coordinate of the second point on the second line
     * @param pe2y the y coordinate of the second point on the second line
     * @param p will hold the point of intersection of the two lines
     * @return <code>true</code> iff the two lines intersect in exactly one point
     */
    public static boolean intersectLineLine(double ps1x, double ps1y, double pe1x, double pe1y, double ps2x, double ps2y, double pe2x, double pe2y, @Mutated Double2 p) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectLineLine_mulAdd(ps1x, ps1y, pe1x, pe1y, ps2x, ps2y, pe2x, pe2y, p);
        double _t0 = pe1y - ps1y;
        double _t1 = ps2x - pe2x;
        double _t2 = pe2y - ps2y;
        double _t3 = ps1x - pe1x;
        double _t4 = ps1y * _t3;
        double _t5 = ps2y * _t1;
        double _t9 = -(_t2 * _t3);
        double _t16 = java.lang.Math.fma(ps1x, _t0, _t4) + java.lang.Math.fma(ps1y, _t3, -_t4);
        double _t17 = java.lang.Math.fma(ps2x, _t2, _t5) + java.lang.Math.fma(ps2y, _t1, -_t5);
        double _t20 = -(_t17 * _t3);
        double _t21 = -(_t16 * _t2);
        double _t22 = java.lang.Math.fma(_t0, _t1, _t9) - java.lang.Math.fma(_t2, _t3, _t9);
        double _t22_inv = 1.0 / _t22;
        if (_t22 != 0.0) {
            p.set((java.lang.Math.fma(_t16, _t1, _t20) - java.lang.Math.fma(_t17, _t3, _t20)) * _t22_inv, (java.lang.Math.fma(_t17, _t0, _t21) - java.lang.Math.fma(_t16, _t2, _t21)) * _t22_inv);
            return true;
        }
        return false;
    }

    /** {@code intersectLineLine} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectLineLine_mulAdd(double ps1x, double ps1y, double pe1x, double pe1y, double ps2x, double ps2y, double pe2x, double pe2y, @Mutated Double2 p) {
        double _t0 = pe1y - ps1y;
        double _t1 = ps2x - pe2x;
        double _t2 = pe2y - ps2y;
        double _t3 = ps1x - pe1x;
        double _t4 = ps1y * _t3;
        double _t5 = ps2y * _t1;
        double _t9 = -(_t2 * _t3);
        double _t16 = ps1x * _t0 + _t4 + (ps1y * _t3 - _t4);
        double _t17 = ps2x * _t2 + _t5 + (ps2y * _t1 - _t5);
        double _t20 = -(_t17 * _t3);
        double _t21 = -(_t16 * _t2);
        double _t22 = _t0 * _t1 + _t9 - (_t2 * _t3 + _t9);
        double _t22_inv = 1.0 / _t22;
        if (_t22 != 0.0) {
            p.set((_t16 * _t1 + _t20 - (_t17 * _t3 + _t20)) * _t22_inv, (_t17 * _t0 + _t21 - (_t16 * _t2 + _t21)) * _t22_inv);
            return true;
        }
        return false;
    }

    /** Private tail of {@code intersectLineSegmentAabb}; reached only through it. */
    private static int intersectLineSegmentAabb_s2b77617b_tail(double _t26, double _t20, double _t27, double _t23, @Mutated Double2 result) {
        double _t30 = _t26 < _t20 ? _t20 : _t26 != _t26 ? _t20 : _t26;
        double _t31 = _t27 > _t23 ? _t23 : _t27 != _t27 ? _t23 : _t27;
        double _t32 = _t30 != _t30 ? Double.NEGATIVE_INFINITY : _t30;
        double _t33 = _t31 != _t31 ? Double.POSITIVE_INFINITY : _t31;
        if ((_t32 <= _t33) && ((_t32 <= 1.0) && (_t33 >= 0.0))) {
            if ((_t32 >= 0.0) && (_t33 > 1.0)) {
                result.set(_t32, _t32);
                return 1;
            }
            if ((_t32 < 0.0) && (_t33 <= 1.0)) {
                result.set(_t33, _t33);
                return 1;
            }
            if ((_t32 < 0.0) && (_t33 > 1.0)) {
                result.set(_t32, _t33);
                return 3;
            }
            result.set(_t32, _t33);
            return 2;
        }
        return -1;
    }

    /**
     * Determine whether the undirected line segment with the given end points intersects the
     * axis-aligned box given as its minimum corner and maximum corner, and determine the parameter
     * <i>t</i> in the equation <i>p(t) = p0 + t * (p1 - p0)</i> at the near and far point of
     * intersection.
     * <p>
     * The segment is the range <i>t</i> in <code>[0, 1]</code> of that equation, and the acceptance
     * test is non-strict, so a segment that only grazes the box - entering and leaving it at the
     * same <i>t</i> - still intersects it. An axis along which the segment does not move at all
     * produces infinite or NaN slab bounds that the clamping absorbs, and that is what lets a
     * segment lying on a side or an edge of the box intersect it. When exactly one end point lies
     * inside the box, so that there is a single crossing, both computed parameters collapse onto
     * that crossing.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p0Z the z coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param p1Z the z coordinate of the line segment's second end point
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @param result will hold the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t
     *        * (p1 - p0)</i> at the near and far point of intersection
     * @return <code>INSIDE</code> if the line segment lies completely inside of the axis-aligned
     *        box; or <code>OUTSIDE</code> if the line segment lies completely outside of the
     *        axis-aligned box; or <code>ONE_INTERSECTION</code> if exactly one of the end points of
     *        the line segment lies inside of the axis-aligned box; or <code>TWO_INTERSECTION</code>
     *        if the line segment crosses two sides of the axis-aligned box, or lies in the plane of
     *        a side and extends past it on both ends (a segment within a side counts as
     *        <code>INSIDE</code>)
     */
    public static int intersectLineSegmentAabb(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, @Mutated Double2 result) {
        double _t0_inv = 1.0 / (p1X - p0X);
        double _t3_inv = 1.0 / (p1Y - p0Y);
        double _t6_inv = 1.0 / (p1Z - p0Z);
        double _t12 = (minX - p0X) * _t0_inv;
        double _t13 = (maxX - p0X) * _t0_inv;
        double _t14 = (minY - p0Y) * _t3_inv;
        double _t15 = (maxY - p0Y) * _t3_inv;
        double _t16 = (minZ - p0Z) * _t6_inv;
        double _t17 = (maxZ - p0Z) * _t6_inv;
        double _t18, _t21;
        if (_t0_inv >= 0.0) {
            _t18 = _t12;
            _t21 = _t13;
        } else {
            _t18 = _t13;
            _t21 = _t12;
        }
        double _t19, _t22;
        if (_t3_inv >= 0.0) {
            _t19 = _t14;
            _t22 = _t15;
        } else {
            _t19 = _t15;
            _t22 = _t14;
        }
        double _t20, _t23;
        if (_t6_inv >= 0.0) {
            _t20 = _t16;
            _t23 = _t17;
        } else {
            _t20 = _t17;
            _t23 = _t16;
        }
        return intersectLineSegmentAabb_s2b77617b_tail(_t18 < _t19 ? _t19 : _t18 != _t18 ? _t19 : _t18, _t20, _t21 > _t22 ? _t22 : _t21 != _t21 ? _t22 : _t21, _t23, result);
    }

    /**
     * Determine whether the undirected line segment with the given end points intersects the
     * axis-aligned box given as its minimum corner and maximum corner, and determine the parameter
     * <i>t</i> in the equation <i>p(t) = p0 + t * (p1 - p0)</i> at the near and far point of
     * intersection.
     * <p>
     * The segment is the range <i>t</i> in <code>[0, 1]</code> of that equation, and the acceptance
     * test is non-strict, so a segment that only grazes the box - entering and leaving it at the
     * same <i>t</i> - still intersects it. An axis along which the segment does not move at all
     * produces infinite or NaN slab bounds that the clamping absorbs, and that is what lets a
     * segment lying on a side or an edge of the box intersect it. When exactly one end point lies
     * inside the box, so that there is a single crossing, both computed parameters collapse onto
     * that crossing.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result will hold the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t
     *        * (p1 - p0)</i> at the near and far point of intersection
     * @return <code>INSIDE</code> if the line segment lies completely inside of the axis-aligned
     *        box; or <code>OUTSIDE</code> if the line segment lies completely outside of the
     *        axis-aligned box; or <code>ONE_INTERSECTION</code> if exactly one of the end points of
     *        the line segment lies inside of the axis-aligned box; or <code>TWO_INTERSECTION</code>
     *        if the line segment crosses two sides of the axis-aligned box, or lies in the plane of
     *        a side and extends past it on both ends (a segment within a side counts as
     *        <code>INSIDE</code>)
     */
    public static int intersectLineSegmentAabb(Double3R p0, Double3R p1, Double3R min, Double3R max, @Mutated Double2 result) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return intersectLineSegmentAabb(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], result);
    }

    /** Private tail of {@code intersectLineSegmentAar}; reached only through it. */
    private static int intersectLineSegmentAar_s66bdc832_tail(double _t18, double _t19, @Mutated Double2 result) {
        double _t20 = _t18 != _t18 ? Double.NEGATIVE_INFINITY : _t18;
        double _t21 = _t19 != _t19 ? Double.POSITIVE_INFINITY : _t19;
        if ((_t20 <= _t21) && ((_t20 <= 1.0) && (_t21 >= 0.0))) {
            if ((_t20 >= 0.0) && (_t21 > 1.0)) {
                result.set(_t20, _t20);
                return 1;
            }
            if ((_t20 < 0.0) && (_t21 <= 1.0)) {
                result.set(_t21, _t21);
                return 1;
            }
            if ((_t20 < 0.0) && (_t21 > 1.0)) {
                result.set(_t20, _t21);
                return 3;
            }
            result.set(_t20, _t21);
            return 2;
        }
        return -1;
    }

    /**
     * Determine whether the undirected line segment with the two given end points intersects the
     * axis-aligned rectangle given as its minimum and maximum corner, and classify how, computing
     * the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t * (p1 - p0)</i> at
     * which the line enters and leaves the rectangle.
     * <p>
     * A segment with either end point inside the rectangle is detected as well. The two parameters
     * are those of the infinite line through both end points, so for a segment lying completely
     * inside the rectangle they fall outside of <code>[0, 1]</code>. When exactly one end point
     * lies inside there is a single crossing, and both parameters are then that one value.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @param result will hold the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t
     *        * (p1 - p0)</i> of the near and far point of intersection
     * @return <code>ONE_INTERSECTION</code> if exactly one end point of the line segment lies
     *        inside of the axis-aligned rectangle, so the segment crosses one edge; or
     *        <code>TWO_INTERSECTION</code> if the line segment crosses two edges of the
     *        axis-aligned rectangle, or lies on the line of an edge and extends past both of its
     *        ends (a segment within an edge counts as <code>INSIDE</code>); or <code>INSIDE</code>
     *        if the line segment lies completely inside of the axis-aligned rectangle; or
     *        <code>OUTSIDE</code> if the line segment does not intersect the axis-aligned rectangle
     */
    public static int intersectLineSegmentAar(double p0X, double p0Y, double p1X, double p1Y, double minX, double minY, double maxX, double maxY, @Mutated Double2 result) {
        double _t0_inv = 1.0 / (p1X - p0X);
        double _t3_inv = 1.0 / (p1Y - p0Y);
        double _t8 = (minX - p0X) * _t0_inv;
        double _t9 = (maxX - p0X) * _t0_inv;
        double _t10 = (minY - p0Y) * _t3_inv;
        double _t11 = (maxY - p0Y) * _t3_inv;
        double _t12, _t14;
        if (_t0_inv >= 0.0) {
            _t12 = _t8;
            _t14 = _t9;
        } else {
            _t12 = _t9;
            _t14 = _t8;
        }
        double _t13, _t15;
        if (_t3_inv >= 0.0) {
            _t13 = _t10;
            _t15 = _t11;
        } else {
            _t13 = _t11;
            _t15 = _t10;
        }
        return intersectLineSegmentAar_s66bdc832_tail(_t12 < _t13 ? _t13 : _t12 != _t12 ? _t13 : _t12, _t14 > _t15 ? _t15 : _t14 != _t14 ? _t15 : _t14, result);
    }

    /**
     * Determine whether the undirected line segment with the two given end points intersects the
     * axis-aligned rectangle given as its minimum and maximum corner, and classify how, computing
     * the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t * (p1 - p0)</i> at
     * which the line enters and leaves the rectangle.
     * <p>
     * A segment with either end point inside the rectangle is detected as well. The two parameters
     * are those of the infinite line through both end points, so for a segment lying completely
     * inside the rectangle they fall outside of <code>[0, 1]</code>. When exactly one end point
     * lies inside there is a single crossing, and both parameters are then that one value.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param result will hold the values of the parameter <i>t</i> in the equation <i>p(t) = p0 + t
     *        * (p1 - p0)</i> of the near and far point of intersection
     * @return <code>ONE_INTERSECTION</code> if exactly one end point of the line segment lies
     *        inside of the axis-aligned rectangle, so the segment crosses one edge; or
     *        <code>TWO_INTERSECTION</code> if the line segment crosses two edges of the
     *        axis-aligned rectangle, or lies on the line of an edge and extends past both of its
     *        ends (a segment within an edge counts as <code>INSIDE</code>); or <code>INSIDE</code>
     *        if the line segment lies completely inside of the axis-aligned rectangle; or
     *        <code>OUTSIDE</code> if the line segment does not intersect the axis-aligned rectangle
     */
    public static int intersectLineSegmentAar(Double2R p0, Double2R p1, Double2R min, Double2R max, @Mutated Double2 result) {
        double[] p0Data = ((Double2Impl) p0).data;
        double[] p1Data = ((Double2Impl) p1).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return intersectLineSegmentAar(p0Data[0], p0Data[1], p1Data[0], p1Data[1], minData[0], minData[1], maxData[0], maxData[1], result);
    }

    /**
     * Determine whether the line segment with the two given end points intersects the plane given
     * as the general plane equation <i>a*x + b*y + c*z + d = 0</i>, and determine the point of
     * intersection.
     * <p>
     * The segment is bounded: an intersection is only reported for a parameter <i>t</i> in
     * <code>[0, 1]</code> along the segment from its first to its second end point, both end points
     * included. The plane does not have to be given with a unit-length normal
     * <code>(a, b, c)</code> - <i>t</i> is a ratio of two values of the plane equation, so scaling
     * all four coefficients <code>(a, b, c, d)</code> by the same factor leaves it unchanged. A
     * segment parallel to the plane is a miss, including one that lies entirely within the plane.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p0Z the z coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param p1Z the z coordinate of the line segment's second end point
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param intersectionPoint will hold the point at which the line segment intersects the plane
     * @return <code>true</code> iff the line segment intersects the plane
     */
    public static boolean intersectLineSegmentPlane(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double a, double b, double c, double d, @Mutated Double3 intersectionPoint) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = p1Z - p0Z;
            double _t1 = p1X - p0X;
            double _t2 = p1Y - p0Y;
            double _sp0 = java.lang.Math.fma(a, p0X, java.lang.Math.fma(b, p0Y, java.lang.Math.fma(c, p0Z, d))) / java.lang.Math.fma(c, _t0, java.lang.Math.fma(a, _t1, b * _t2));
            double _t10 = -_sp0;
            if ((_t10 >= 0.0) && (_t10 <= 1.0)) {
                intersectionPoint.set(p0X - _sp0 * _t1, p0Y - _sp0 * _t2, p0Z - _sp0 * _t0);
                return true;
            }
            return false;
        } else {
            double _t0 = p1Z - p0Z;
            double _t1 = p1X - p0X;
            double _t2 = p1Y - p0Y;
            double _sp0 = (a * p0X + (b * p0Y + (c * p0Z + d))) / (c * _t0 + (a * _t1 + b * _t2));
            double _t10 = -_sp0;
            if ((_t10 >= 0.0) && (_t10 <= 1.0)) {
                intersectionPoint.set(p0X - _sp0 * _t1, p0Y - _sp0 * _t2, p0Z - _sp0 * _t0);
                return true;
            }
            return false;
        }
    }

    /**
     * Determine whether the line segment with the two given end points intersects the plane given
     * as the general plane equation <i>a*x + b*y + c*z + d = 0</i>, and determine the point of
     * intersection.
     * <p>
     * The segment is bounded: an intersection is only reported for a parameter <i>t</i> in
     * <code>[0, 1]</code> along the segment from its first to its second end point, both end points
     * included. The plane does not have to be given with a unit-length normal
     * <code>(a, b, c)</code> - <i>t</i> is a ratio of two values of the plane equation, so scaling
     * all four coefficients <code>(a, b, c, d)</code> by the same factor leaves it unchanged. A
     * segment parallel to the plane is a miss, including one that lies entirely within the plane.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param intersectionPoint will hold the point at which the line segment intersects the plane
     * @return <code>true</code> iff the line segment intersects the plane
     */
    public static boolean intersectLineSegmentPlane(Double3R p0, Double3R p1, double a, double b, double c, double d, @Mutated Double3 intersectionPoint) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        return intersectLineSegmentPlane(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], a, b, c, d, intersectionPoint);
    }

    /** Private tail of {@code intersectLineSegmentTriangle}; reached only through it. */
    private static boolean intersectLineSegmentTriangle_s22ec5f0e_tail_fma(double _t38, double _t9, double _t24, double _t10, double _t25, double _t11, double _t26, double _t7, double _t27, double _t1, double _t28, double _t3, double _t29, double epsilon, double _t6, double _t4, double _t2, double p0X, double p0Y, double p0Z, @Mutated Double3 intersectionPoint) {
        double _t38_inv = 1.0 / _t38;
        double _t39 = java.lang.Math.fma(_t9, _t24, java.lang.Math.fma(_t10, _t25, _t11 * _t26));
        double _t40 = java.lang.Math.fma(_t7, _t27, java.lang.Math.fma(_t1, _t28, _t3 * _t29));
        double _t43 = _t39 * _t38_inv;
        double _t52 = Math.abs(_t38) >= epsilon ? _t43 >= 0.0 ? _t43 <= 1.0 ? _t40 * _t38_inv >= 0.0 ? (_t39 + _t40) * _t38_inv <= 1.0 ? java.lang.Math.fma(_t6, _t27, java.lang.Math.fma(_t4, _t28, _t2 * _t29)) * _t38_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
        if ((_t52 >= 0.0) && (_t52 <= 1.0)) {
            intersectionPoint.set(java.lang.Math.fma(_t1, _t52, p0X), java.lang.Math.fma(_t3, _t52, p0Y), java.lang.Math.fma(_t7, _t52, p0Z));
            return true;
        }
        return false;
    }

    /** Private tail of {@code intersectLineSegmentTriangle}; reached only through it. */
    private static boolean intersectLineSegmentTriangle_s22ec5f0e_tail_mulAdd(double _t38, double _t9, double _t24, double _t10, double _t25, double _t11, double _t26, double _t7, double _t27, double _t1, double _t28, double _t3, double _t29, double epsilon, double _t6, double _t4, double _t2, double p0X, double p0Y, double p0Z, @Mutated Double3 intersectionPoint) {
        double _t38_inv = 1.0 / _t38;
        double _t39 = _t9 * _t24 + (_t10 * _t25 + _t11 * _t26);
        double _t40 = _t7 * _t27 + (_t1 * _t28 + _t3 * _t29);
        double _t43 = _t39 * _t38_inv;
        double _t52 = Math.abs(_t38) >= epsilon ? _t43 >= 0.0 ? _t43 <= 1.0 ? _t40 * _t38_inv >= 0.0 ? (_t39 + _t40) * _t38_inv <= 1.0 ? (_t6 * _t27 + (_t4 * _t28 + _t2 * _t29)) * _t38_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
        if ((_t52 >= 0.0) && (_t52 <= 1.0)) {
            intersectionPoint.set(_t1 * _t52 + p0X, _t3 * _t52 + p0Y, _t7 * _t52 + p0Z);
            return true;
        }
        return false;
    }

    /**
     * Determine whether the line segment with the given two end points intersects the triangle
     * consisting of the three given vertices, regardless of the winding order of the triangle or
     * the direction of the line segment between its two end points, and compute the point of
     * intersection.
     * <p>
     * The bounds are inclusive: an intersection exactly at an end point of the segment, or on an
     * edge or at a vertex of the triangle, counts as a hit.
     * <p>
     * The intersection is rejected when the absolute value of the Moller-Trumbore determinant falls
     * below {@code epsilon}, which is the case for a segment that is (nearly) parallel to the
     * triangle's plane; a segment lying in that plane is therefore never reported. That determinant
     * scales with the length of the segment and with the size of the triangle, so {@code epsilon}
     * is not a scale-free threshold.
     * <p>
     * Reference: <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage
     * Ray/Triangle Intersection</a>
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p0Z the z coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param p1Z the z coordinate of the line segment's second end point
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param epsilon a small epsilon when testing line segments that are almost parallel to the
     *        triangle
     * @param intersectionPoint will hold the point of intersection
     * @return <code>true</code> iff the line segment intersects the triangle
     */
    public static boolean intersectLineSegmentTriangle(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon, @Mutated Double3 intersectionPoint) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectLineSegmentTriangle_mulAdd(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon, intersectionPoint);
        double _t0 = v1Z - v0Z;
        double _t1 = p1X - p0X;
        double _t2 = v2Y - v0Y;
        double _t3 = p1Y - p0Y;
        double _t4 = v2X - v0X;
        double _t5 = v1X - v0X;
        double _t6 = v2Z - v0Z;
        double _t7 = p1Z - p0Z;
        double _t8 = v1Y - v0Y;
        double _t9 = p0Z - v0Z;
        double _t10 = p0X - v0X;
        double _t11 = p0Y - v0Y;
        double _t24 = java.lang.Math.fma(_t1, _t2, -(_t3 * _t4));
        double _t25 = java.lang.Math.fma(_t3, _t6, -(_t7 * _t2));
        double _t26 = java.lang.Math.fma(_t7, _t4, -(_t1 * _t6));
        return intersectLineSegmentTriangle_s22ec5f0e_tail_fma(java.lang.Math.fma(_t0, _t24, java.lang.Math.fma(_t5, _t25, _t8 * _t26)), _t9, _t24, _t10, _t25, _t11, _t26, _t7, java.lang.Math.fma(_t10, _t8, -(_t11 * _t5)), _t1, java.lang.Math.fma(_t11, _t0, -(_t9 * _t8)), _t3, java.lang.Math.fma(_t9, _t5, -(_t10 * _t0)), epsilon, _t6, _t4, _t2, p0X, p0Y, p0Z, intersectionPoint);
    }

    /** {@code intersectLineSegmentTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectLineSegmentTriangle_mulAdd(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon, @Mutated Double3 intersectionPoint) {
        double _t0 = v1Z - v0Z;
        double _t1 = p1X - p0X;
        double _t2 = v2Y - v0Y;
        double _t3 = p1Y - p0Y;
        double _t4 = v2X - v0X;
        double _t5 = v1X - v0X;
        double _t6 = v2Z - v0Z;
        double _t7 = p1Z - p0Z;
        double _t8 = v1Y - v0Y;
        double _t9 = p0Z - v0Z;
        double _t10 = p0X - v0X;
        double _t11 = p0Y - v0Y;
        double _t24 = _t1 * _t2 - _t3 * _t4;
        double _t25 = _t3 * _t6 - _t7 * _t2;
        double _t26 = _t7 * _t4 - _t1 * _t6;
        return intersectLineSegmentTriangle_s22ec5f0e_tail_mulAdd(_t0 * _t24 + (_t5 * _t25 + _t8 * _t26), _t9, _t24, _t10, _t25, _t11, _t26, _t7, _t10 * _t8 - _t11 * _t5, _t1, _t11 * _t0 - _t9 * _t8, _t3, _t9 * _t5 - _t10 * _t0, epsilon, _t6, _t4, _t2, p0X, p0Y, p0Z, intersectionPoint);
    }

    /**
     * Determine whether the line segment with the given two end points intersects the triangle
     * consisting of the three given vertices, regardless of the winding order of the triangle or
     * the direction of the line segment between its two end points, and compute the point of
     * intersection.
     * <p>
     * The bounds are inclusive: an intersection exactly at an end point of the segment, or on an
     * edge or at a vertex of the triangle, counts as a hit.
     * <p>
     * The intersection is rejected when the absolute value of the Moller-Trumbore determinant falls
     * below {@code epsilon}, which is the case for a segment that is (nearly) parallel to the
     * triangle's plane; a segment lying in that plane is therefore never reported. That determinant
     * scales with the length of the segment and with the size of the triangle, so {@code epsilon}
     * is not a scale-free threshold.
     * <p>
     * Reference: <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage
     * Ray/Triangle Intersection</a>
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param epsilon a small epsilon when testing line segments that are almost parallel to the
     *        triangle
     * @param intersectionPoint will hold the point of intersection
     * @return <code>true</code> iff the line segment intersects the triangle
     */
    public static boolean intersectLineSegmentTriangle(Double3R p0, Double3R p1, Double3R v0, Double3R v1, Double3R v2, double epsilon, @Mutated Double3 intersectionPoint) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectLineSegmentTriangle(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon, intersectionPoint);
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and radius, and determine the circle in which the
     * two intersect.
     * <p>
     * The plane normal <code>(a, b, c)</code> need not be unit length - the kernel divides by its
     * length itself - but it must not be the zero vector. The sphere radius is passed unsquared and
     * is expected to be non-negative.
     * <p>
     * The circle of intersection is centered at the sphere center projected onto the plane, and its
     * radius is the square root of <i>radius * radius - dist * dist</i>, where <i>dist</i> is the
     * signed distance from the sphere center to the plane. Contact counts: a plane touching the
     * sphere tangentially intersects it, in a circle of radius <code>0</code>.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radius the radius of the sphere
     * @param intersectionCenterAndRadius will hold the center of the circle of intersection in the
     *        <code>(x, y, z)</code> components and the radius of that circle in the w component
     * @return <code>true</code> iff the plane intersects the sphere
     */
    public static boolean intersectPlaneSphere(double a, double b, double c, double d, double centerX, double centerY, double centerZ, double radius, @Mutated Double4 intersectionCenterAndRadius) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t6 = (1.0 / Math.sqrt(java.lang.Math.fma(c, c, java.lang.Math.fma(a, a, b * b))));
            double _t8 = java.lang.Math.fma(a, centerX, java.lang.Math.fma(b, centerY, java.lang.Math.fma(c, centerZ, d))) * _t6;
            if ((-radius <= _t8) && (_t8 <= radius)) {
                intersectionCenterAndRadius.set(java.lang.Math.fma(a * _t8, -_t6, centerX), java.lang.Math.fma(b * _t8, -_t6, centerY), java.lang.Math.fma(c * _t8, -_t6, centerZ), Math.sqrt((radius + _t8) * (radius - _t8)));
                return true;
            }
            return false;
        } else {
            double _t6 = (1.0 / Math.sqrt(c * c + (a * a + b * b)));
            double _t8 = (a * centerX + (b * centerY + (c * centerZ + d))) * _t6;
            if ((-radius <= _t8) && (_t8 <= radius)) {
                intersectionCenterAndRadius.set(centerX - a * _t8 * _t6, centerY - b * _t8 * _t6, centerZ - c * _t8 * _t6, Math.sqrt((radius + _t8) * (radius - _t8)));
                return true;
            }
            return false;
        }
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and radius, and determine the circle in which the
     * two intersect.
     * <p>
     * The plane normal <code>(a, b, c)</code> need not be unit length - the kernel divides by its
     * length itself - but it must not be the zero vector. The sphere radius is passed unsquared and
     * is expected to be non-negative.
     * <p>
     * The circle of intersection is centered at the sphere center projected onto the plane, and its
     * radius is the square root of <i>radius * radius - dist * dist</i>, where <i>dist</i> is the
     * signed distance from the sphere center to the plane. Contact counts: a plane touching the
     * sphere tangentially intersects it, in a circle of radius <code>0</code>.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param center the sphere's center
     * @param radius the radius of the sphere
     * @param intersectionCenterAndRadius will hold the center of the circle of intersection in the
     *        <code>(x, y, z)</code> components and the radius of that circle in the w component
     * @return <code>true</code> iff the plane intersects the sphere
     */
    public static boolean intersectPlaneSphere(double a, double b, double c, double d, Double3R center, double radius, @Mutated Double4 intersectionCenterAndRadius) {
        double[] centerData = ((Double3Impl) center).data;
        return intersectPlaneSphere(a, b, c, d, centerData[0], centerData[1], centerData[2], radius, intersectionCenterAndRadius);
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and <code>radius</code> moving with the given
     * velocity, and compute the point and the time of intersection.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation needs to be normalized.
     * <p>
     * Two cases count as an intersection. If the sphere already touches or overlaps the plane at
     * <i>t = 0</i>, the point of intersection is the sphere's center and the time is
     * <code>0</code>. Otherwise the sphere must be moving towards the plane, and the point of
     * intersection is the point on the plane which the sphere first touches, at a positive time.
     * That time is measured in units of the velocity and is not bounded by <code>1</code> - the
     * sphere is treated as moving along the velocity indefinitely, so a sphere that only reaches
     * the plane long after <i>t = 1</i> still counts as intersecting.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.5.3 "Intersecting Moving Sphere
     * Against Plane"
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param centerX the x coordinate of the sphere's center at <i>t</i> = 0
     * @param centerY the y coordinate of the sphere's center at <i>t</i> = 0
     * @param centerZ the z coordinate of the sphere's center at <i>t</i> = 0
     * @param radius the sphere's radius
     * @param vX the x coordinate of the sphere's velocity
     * @param vY the y coordinate of the sphere's velocity
     * @param vZ the z coordinate of the sphere's velocity
     * @param pointAndTime will hold the point of intersection in the <code>(x, y, z)</code>
     *        components and the time of intersection in the w component
     * @return <code>true</code> iff the moving sphere intersects the plane
     */
    public static boolean intersectPlaneSweptSphere(double a, double b, double c, double d, double centerX, double centerY, double centerZ, double radius, double vX, double vY, double vZ, @Mutated Double4 pointAndTime) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectPlaneSweptSphere_mulAdd(a, b, c, d, centerX, centerY, centerZ, radius, vX, vY, vZ, pointAndTime);
        double _t4 = java.lang.Math.fma(c, vZ, java.lang.Math.fma(a, vX, b * vY));
        double _t5 = java.lang.Math.fma(a, centerX, java.lang.Math.fma(b, centerY, java.lang.Math.fma(c, centerZ, d)));
        double _t6 = Math.abs(_t5);
        double _t7 = _t5 > 0.0 ? radius : -radius;
        double _sp0 = java.lang.Math.fma(-a, centerX, java.lang.Math.fma(-b, centerY, java.lang.Math.fma(-c, centerZ, _t7 - d))) / _t4;
        if ((_t6 <= radius) || (_t5 * _t4 < 0.0)) {
            pointAndTime.set(_t6 <= radius ? centerX : java.lang.Math.fma(a, -_t7, centerX + vX * _sp0), _t6 <= radius ? centerY : java.lang.Math.fma(b, -_t7, centerY + vY * _sp0), _t6 <= radius ? centerZ : java.lang.Math.fma(c, -_t7, centerZ + vZ * _sp0), _t6 <= radius ? 0.0 : _sp0);
            return true;
        }
        return false;
    }

    /** {@code intersectPlaneSweptSphere} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectPlaneSweptSphere_mulAdd(double a, double b, double c, double d, double centerX, double centerY, double centerZ, double radius, double vX, double vY, double vZ, @Mutated Double4 pointAndTime) {
        double _t4 = c * vZ + (a * vX + b * vY);
        double _t5 = a * centerX + (b * centerY + (c * centerZ + d));
        double _t6 = Math.abs(_t5);
        double _t7 = _t5 > 0.0 ? radius : -radius;
        double _sp0 = (_t7 - d - c * centerZ - b * centerY - a * centerX) / _t4;
        if ((_t6 <= radius) || (_t5 * _t4 < 0.0)) {
            pointAndTime.set(_t6 <= radius ? centerX : centerX + vX * _sp0 - a * _t7, _t6 <= radius ? centerY : centerY + vY * _sp0 - b * _t7, _t6 <= radius ? centerZ : centerZ + vZ * _sp0 - c * _t7, _t6 <= radius ? 0.0 : _sp0);
            return true;
        }
        return false;
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and <code>radius</code> moving with the given
     * velocity, and compute the point and the time of intersection.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation needs to be normalized.
     * <p>
     * Two cases count as an intersection. If the sphere already touches or overlaps the plane at
     * <i>t = 0</i>, the point of intersection is the sphere's center and the time is
     * <code>0</code>. Otherwise the sphere must be moving towards the plane, and the point of
     * intersection is the point on the plane which the sphere first touches, at a positive time.
     * That time is measured in units of the velocity and is not bounded by <code>1</code> - the
     * sphere is treated as moving along the velocity indefinitely, so a sphere that only reaches
     * the plane long after <i>t = 1</i> still counts as intersecting.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.5.3 "Intersecting Moving Sphere
     * Against Plane"
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param center the sphere's center at <i>t</i> = 0
     * @param radius the sphere's radius
     * @param v the sphere's velocity
     * @param pointAndTime will hold the point of intersection in the <code>(x, y, z)</code>
     *        components and the time of intersection in the w component
     * @return <code>true</code> iff the moving sphere intersects the plane
     */
    public static boolean intersectPlaneSweptSphere(double a, double b, double c, double d, Double3R center, double radius, Double3R v, @Mutated Double4 pointAndTime) {
        double[] centerData = ((Double3Impl) center).data;
        double[] vData = ((Double3Impl) v).data;
        return intersectPlaneSweptSphere(a, b, c, d, centerData[0], centerData[1], centerData[2], radius, vData[0], vData[1], vData[2], pointAndTime);
    }

    /**
     * Determine whether the given ray with the given origin and direction intersects the
     * axis-aligned box given as its minimum corner and maximum corner, and compute the values of
     * the parameter <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> of the near and far
     * point of intersection.
     * <p>
     * The direction need not be of unit length; <i>t</i> is measured in units of {@code dir}. A ray
     * whose origin lies inside the axis-aligned box counts as intersecting it, and its near
     * parameter is then negative. A box lying entirely behind the ray's origin does not count as an
     * intersection: the far parameter is required to be non-negative.
     * <p>
     * Direction components that are exactly zero are supported. The ray is then parallel to the
     * corresponding pair of slab planes and is rejected only if its origin lies outside that slab,
     * so a ray running inside a face plane of the box does intersect it.
     * <p>
     * The slab intervals must overlap strictly (the near parameter below the far one), so a ray
     * that only touches the box is not an intersection: one grazing an edge or a corner, and one
     * crossing a box that is flat - its minimum equal to its maximum in one component - in a single
     * point.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (minX, minY, minZ)} must not
     * exceed {@code (maxX, maxY, maxZ)} in any component.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, @Mutated Double2 result) {
        double _rcp0 = 1.0 / dirX;
        double _rcp1 = 1.0 / dirY;
        double _rcp2 = 1.0 / dirZ;
        double _t9 = (minX - originX) * _rcp0;
        double _t10 = (maxX - originX) * _rcp0;
        double _t11 = (minY - originY) * _rcp1;
        double _t12 = (maxY - originY) * _rcp1;
        double _t13 = (minZ - originZ) * _rcp2;
        double _t14 = (maxZ - originZ) * _rcp2;
        double _t15, _t18;
        if (_rcp0 >= 0.0) {
            _t15 = _t9;
            _t18 = _t10;
        } else {
            _t15 = _t10;
            _t18 = _t9;
        }
        double _t16, _t19;
        if (_rcp1 >= 0.0) {
            _t16 = _t11;
            _t19 = _t12;
        } else {
            _t16 = _t12;
            _t19 = _t11;
        }
        double _t17, _t20;
        if (_rcp2 >= 0.0) {
            _t17 = _t13;
            _t20 = _t14;
        } else {
            _t17 = _t14;
            _t20 = _t13;
        }
        double _t23 = _t15 < _t16 ? _t16 : _t15 != _t15 ? _t16 : _t15;
        double _t24 = _t18 > _t19 ? _t19 : _t18 != _t18 ? _t19 : _t18;
        double _t27 = _t23 < _t17 ? _t17 : _t23 != _t23 ? _t17 : _t23;
        double _t28 = _t24 > _t20 ? _t20 : _t24 != _t24 ? _t20 : _t24;
        if ((_t27 < _t28) && (_t28 >= 0.0)) {
            result.set(_t27, _t28);
            return true;
        }
        return false;
    }

    /**
     * Determine whether the given ray with the given origin and direction intersects the
     * axis-aligned box given as its minimum corner and maximum corner, and compute the values of
     * the parameter <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> of the near and far
     * point of intersection.
     * <p>
     * The direction need not be of unit length; <i>t</i> is measured in units of {@code dir}. A ray
     * whose origin lies inside the axis-aligned box counts as intersecting it, and its near
     * parameter is then negative. A box lying entirely behind the ray's origin does not count as an
     * intersection: the far parameter is required to be non-negative.
     * <p>
     * Direction components that are exactly zero are supported. The ray is then parallel to the
     * corresponding pair of slab planes and is rejected only if its origin lies outside that slab,
     * so a ray running inside a face plane of the box does intersect it.
     * <p>
     * The slab intervals must overlap strictly (the near parameter below the far one), so a ray
     * that only touches the box is not an intersection: one grazing an edge or a corner, and one
     * crossing a box that is flat - its minimum equal to its maximum in one component - in a single
     * point.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code min} must not exceed {@code max} in any
     * component.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(Double3R origin, Double3R dir, Double3R min, Double3R max, @Mutated Double2 result) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return intersectRayAabb(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], result);
    }

    /**
     * Determine whether the ray with the given origin and normalized direction intersects the
     * circle with the given center and square radius, and compute the values of the parameter
     * <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> at the near and far point of
     * intersection.
     * <p>
     * The direction must be normalized: the kernel projects the vector from the origin to the
     * center onto it, and takes the 2D cross product of the direction with that vector as the
     * perpendicular distance from the center to the ray, which only holds for a unit direction, and
     * <i>t</i> is then a distance along the ray. The radius is passed squared.
     * <p>
     * An intersection is reported for a ray whose origin lies inside the circle - the near value is
     * negative in that case. A ray that only grazes the circle tangentially does not count, and
     * neither does a circle lying entirely behind the origin.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code (dirX, dirY)} must have unit length; {@code radiusSquared} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square of the circle's radius
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the circle
     */
    public static boolean intersectRayCircle(double originX, double originY, double dirX, double dirY, double centerX, double centerY, double radiusSquared, @Mutated Double2 result) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = centerY - originY;
            double _t1 = centerX - originX;
            double _t3 = -(dirY * _t1);
            double _t6 = java.lang.Math.fma(dirX, _t0, _t3) - java.lang.Math.fma(dirY, _t1, _t3);
            double _t9 = Math.sqrt(java.lang.Math.fma(-_t6, _t6, radiusSquared));
            double _t11 = java.lang.Math.fma(dirX, _t1, java.lang.Math.fma(dirY, _t0, _t9));
            if ((_t6 * _t6 < radiusSquared) && (_t11 >= 0.0)) {
                result.set(java.lang.Math.fma(dirX, _t1, java.lang.Math.fma(dirY, _t0, -_t9)), _t11);
                return true;
            }
            return false;
        } else {
            double _t0 = centerY - originY;
            double _t1 = centerX - originX;
            double _t3 = -(dirY * _t1);
            double _t6 = dirX * _t0 + _t3 - (dirY * _t1 + _t3);
            double _t9 = Math.sqrt(radiusSquared - _t6 * _t6);
            double _t11 = dirX * _t1 + (dirY * _t0 + _t9);
            if ((_t6 * _t6 < radiusSquared) && (_t11 >= 0.0)) {
                result.set(dirX * _t1 + (dirY * _t0 - _t9), _t11);
                return true;
            }
            return false;
        }
    }

    /**
     * Determine whether the ray with the given origin and normalized direction intersects the
     * circle with the given center and square radius, and compute the values of the parameter
     * <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> at the near and far point of
     * intersection.
     * <p>
     * The direction must be normalized: the kernel projects the vector from the origin to the
     * center onto it, and takes the 2D cross product of the direction with that vector as the
     * perpendicular distance from the center to the ray, which only holds for a unit direction, and
     * <i>t</i> is then a distance along the ray. The radius is passed squared.
     * <p>
     * An intersection is reported for a ray whose origin lies inside the circle - the near value is
     * negative in that case. A ray that only grazes the circle tangentially does not count, and
     * neither does a circle lying entirely behind the origin.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the circle's center
     * @param radiusSquared the square of the circle's radius
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the circle
     */
    public static boolean intersectRayCircle(Double2R origin, Double2R dir, Double2R center, double radiusSquared, @Mutated Double2 result) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] centerData = ((Double2Impl) center).data;
        return intersectRayCircle(originData[0], originData[1], dirData[0], dirData[1], centerData[0], centerData[1], radiusSquared, result);
    }

    /**
     * Test whether the ray with the given origin and direction intersects the line containing the
     * given point and having the given normal, and determine the value of the parameter <i>t</i> in
     * the ray equation <i>p(t) = origin + t * dir</i> of the intersection point.
     * <p>
     * Only a hit on the front side of the line is reported: the ray must start on the side its
     * {@code normal} points to and travel towards the line. This method returns <code>-1.0</code>
     * if the ray does not intersect the line, because it is either (nearly) parallel to the line,
     * or its direction points away from the line, or the ray's origin is on the <i>negative</i>
     * side of the line (i.e. the line's normal points away from the ray's origin).
     * <p>
     * Neither {@code dir} nor {@code normal} needs to be of unit length; <i>t</i> is measured in
     * units of {@code dir}. The near-parallel rejection compares the dot product of {@code normal}
     * and {@code dir} against <code>-epsilon</code>, so {@code epsilon} is a threshold on a
     * quantity that scales with the lengths of both, not a scale-free angle.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero; {@code (normalX, normalY)} must be
     * non-zero; {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param pointX the x coordinate of a point on the line
     * @param pointY the y coordinate of a point on the line
     * @param normalX the x coordinate of the line's normal
     * @param normalY the y coordinate of the line's normal
     * @param epsilon a small positive epsilon for rejecting rays that are nearly parallel to the
     *        line
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the line; <code>-1.0</code>
     *        otherwise
     */
    public static double intersectRayLine(double originX, double originY, double dirX, double dirY, double pointX, double pointY, double normalX, double normalY, double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = dirY * normalY;
            double _t2 = pointY - originY;
            double _t4 = normalY * _t2;
            double _t10 = java.lang.Math.fma(dirX, normalX, _t0) + java.lang.Math.fma(dirY, normalY, -_t0);
            double _t12 = (java.lang.Math.fma(normalX, pointX - originX, _t4) + java.lang.Math.fma(normalY, _t2, -_t4)) / _t10;
            return _t10 < -epsilon ? _t12 >= 0.0 ? _t12 : -1.0 : -1.0;
        } else {
            double _t0 = dirY * normalY;
            double _t2 = pointY - originY;
            double _t4 = normalY * _t2;
            double _t10 = dirX * normalX + _t0 + (dirY * normalY - _t0);
            double _t12 = (normalX * (pointX - originX) + _t4 + (normalY * _t2 - _t4)) / _t10;
            return _t10 < -epsilon ? _t12 >= 0.0 ? _t12 : -1.0 : -1.0;
        }
    }

    /**
     * Test whether the ray with the given origin and direction intersects the line containing the
     * given point and having the given normal, and determine the value of the parameter <i>t</i> in
     * the ray equation <i>p(t) = origin + t * dir</i> of the intersection point.
     * <p>
     * Only a hit on the front side of the line is reported: the ray must start on the side its
     * {@code normal} points to and travel towards the line. This method returns <code>-1.0</code>
     * if the ray does not intersect the line, because it is either (nearly) parallel to the line,
     * or its direction points away from the line, or the ray's origin is on the <i>negative</i>
     * side of the line (i.e. the line's normal points away from the ray's origin).
     * <p>
     * Neither {@code dir} nor {@code normal} needs to be of unit length; <i>t</i> is measured in
     * units of {@code dir}. The near-parallel rejection compares the dot product of {@code normal}
     * and {@code dir} against <code>-epsilon</code>, so {@code epsilon} is a threshold on a
     * quantity that scales with the lengths of both, not a scale-free angle.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code normal} must be non-zero; {@code epsilon}
     * must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param point a point on the line
     * @param normal the line's normal
     * @param epsilon a small positive epsilon for rejecting rays that are nearly parallel to the
     *        line
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the line; <code>-1.0</code>
     *        otherwise
     */
    public static double intersectRayLine(Double2R origin, Double2R dir, Double2R point, Double2R normal, double epsilon) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] pointData = ((Double2Impl) point).data;
        double[] normalData = ((Double2Impl) normal).data;
        return intersectRayLine(originData[0], originData[1], dirData[0], dirData[1], pointData[0], pointData[1], normalData[0], normalData[1], epsilon);
    }

    /**
     * Determine whether the ray with the given origin and direction intersects the undirected line
     * segment given by its two end points, and determine the value of the parameter <i>t</i> in the
     * ray equation <i>p(t) = origin + t * dir</i> of the intersection point.
     * <p>
     * Only the forward half of the ray counts: the intersection must have <i>t</i> greater than or
     * equal to <code>0</code>, and its parameter along the segment must lie in <code>[0, 1]</code>,
     * with both end points included. The direction does not have to be of unit length - <i>t</i> is
     * measured in multiples of it. A ray parallel to the segment, including a collinear one, is a
     * miss.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param aX the x coordinate of the line segment's first end point
     * @param aY the y coordinate of the line segment's first end point
     * @param bX the x coordinate of the line segment's second end point
     * @param bY the y coordinate of the line segment's second end point
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the line segment;
     *        <code>-1.0</code> otherwise
     */
    public static double intersectRayLineSegment(double originX, double originY, double dirX, double dirY, double aX, double aY, double bX, double bY) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectRayLineSegment_mulAdd(originX, originY, dirX, dirY, aX, aY, bX, bY);
        double _t0 = bX - aX;
        double _t1 = originY - aY;
        double _t2 = bY - aY;
        double _t3 = originX - aX;
        double _t6 = -(dirY * _t0);
        double _t7 = -(dirY * _t3);
        double _t9 = -(_t2 * _t3);
        double _t16_inv = 1.0 / (java.lang.Math.fma(dirX, _t2, _t6) - java.lang.Math.fma(dirY, _t0, _t6));
        double _t19 = (java.lang.Math.fma(dirX, _t1, _t7) - java.lang.Math.fma(dirY, _t3, _t7)) * _t16_inv;
        double _t20 = (java.lang.Math.fma(_t0, _t1, _t9) - java.lang.Math.fma(_t2, _t3, _t9)) * _t16_inv;
        return _t20 >= 0.0 ? _t19 >= 0.0 ? _t19 <= 1.0 ? _t20 : -1.0 : -1.0 : -1.0;
    }

    /** {@code intersectRayLineSegment} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double intersectRayLineSegment_mulAdd(double originX, double originY, double dirX, double dirY, double aX, double aY, double bX, double bY) {
        double _t0 = bX - aX;
        double _t1 = originY - aY;
        double _t2 = bY - aY;
        double _t3 = originX - aX;
        double _t6 = -(dirY * _t0);
        double _t7 = -(dirY * _t3);
        double _t9 = -(_t2 * _t3);
        double _t16_inv = 1.0 / (dirX * _t2 + _t6 - (dirY * _t0 + _t6));
        double _t19 = (dirX * _t1 + _t7 - (dirY * _t3 + _t7)) * _t16_inv;
        double _t20 = (_t0 * _t1 + _t9 - (_t2 * _t3 + _t9)) * _t16_inv;
        return _t20 >= 0.0 ? _t19 >= 0.0 ? _t19 <= 1.0 ? _t20 : -1.0 : -1.0 : -1.0;
    }

    /**
     * Determine whether the ray with the given origin and direction intersects the undirected line
     * segment given by its two end points, and determine the value of the parameter <i>t</i> in the
     * ray equation <i>p(t) = origin + t * dir</i> of the intersection point.
     * <p>
     * Only the forward half of the ray counts: the intersection must have <i>t</i> greater than or
     * equal to <code>0</code>, and its parameter along the segment must lie in <code>[0, 1]</code>,
     * with both end points included. The direction does not have to be of unit length - <i>t</i> is
     * measured in multiples of it. A ray parallel to the segment, including a collinear one, is a
     * miss.
     * <p>
     * Valid input: {@code dir} must be non-zero.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param a the line segment's first end point
     * @param b the line segment's second end point
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the line segment;
     *        <code>-1.0</code> otherwise
     */
    public static double intersectRayLineSegment(Double2R origin, Double2R dir, Double2R a, Double2R b) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] aData = ((Double2Impl) a).data;
        double[] bData = ((Double2Impl) b).data;
        return intersectRayLineSegment(originData[0], originData[1], dirData[0], dirData[1], aData[0], aData[1], bData[0], bData[1]);
    }

    /**
     * Determine the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     * dir</i> at which the given ray intersects the plane containing the given point and having the
     * given normal.
     * <p>
     * Only a hit on the plane's front is found: the dot product of the plane's normal and the ray's
     * direction must be less than {@code -epsilon}, and the hit must lie on the forward part of the
     * ray. There is thus no intersection when the ray is parallel or nearly parallel to the plane,
     * when its direction points along the plane's normal, or when the ray's origin lies on the
     * negative side of the plane, that is the side the normal points away from.
     * <p>
     * The plane's normal need not be unit length, since <i>t</i> is unaffected by its scale. The
     * near-parallel rejection compares {@code epsilon} against the dot product of the normal and
     * the direction, so the effective angular threshold depends on the length of both. <i>t</i> is
     * measured in units of the direction's length, and equals the distance from the origin to the
     * plane only for a normalized direction.
     * <p>
     * Reference: <a
     * href="https://www.siggraph.org/education/materials/HyperGraph/raytrace/rayplane_intersection.htm">https://www.siggraph.org/</a>
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (normalX, normalY, normalZ)}
     * must be non-zero; {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param pointX the x coordinate of a point on the plane
     * @param pointY the y coordinate of a point on the plane
     * @param pointZ the z coordinate of a point on the plane
     * @param normalX the x coordinate of the plane's normal
     * @param normalY the y coordinate of the plane's normal
     * @param normalZ the z coordinate of the plane's normal
     * @param epsilon some small epsilon for when the ray is parallel to the plane
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the plane; <code>-1</code>
     *        otherwise
     */
    public static double intersectRayPlane(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double pointX, double pointY, double pointZ, double normalX, double normalY, double normalZ, double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t6 = java.lang.Math.fma(dirZ, normalZ, java.lang.Math.fma(dirX, normalX, dirY * normalY));
            double _t9 = java.lang.Math.fma(normalZ, pointZ - originZ, java.lang.Math.fma(normalX, pointX - originX, normalY * (pointY - originY))) / _t6;
            return _t6 < -epsilon ? _t9 >= 0.0 ? _t9 : -1.0 : -1.0;
        } else {
            double _t6 = dirZ * normalZ + (dirX * normalX + dirY * normalY);
            double _t9 = (normalZ * (pointZ - originZ) + (normalX * (pointX - originX) + normalY * (pointY - originY))) / _t6;
            return _t6 < -epsilon ? _t9 >= 0.0 ? _t9 : -1.0 : -1.0;
        }
    }

    /**
     * Determine the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     * dir</i> at which the given ray intersects the plane containing the given point and having the
     * given normal.
     * <p>
     * Only a hit on the plane's front is found: the dot product of the plane's normal and the ray's
     * direction must be less than {@code -epsilon}, and the hit must lie on the forward part of the
     * ray. There is thus no intersection when the ray is parallel or nearly parallel to the plane,
     * when its direction points along the plane's normal, or when the ray's origin lies on the
     * negative side of the plane, that is the side the normal points away from.
     * <p>
     * The plane's normal need not be unit length, since <i>t</i> is unaffected by its scale. The
     * near-parallel rejection compares {@code epsilon} against the dot product of the normal and
     * the direction, so the effective angular threshold depends on the length of both. <i>t</i> is
     * measured in units of the direction's length, and equals the distance from the origin to the
     * plane only for a normalized direction.
     * <p>
     * Reference: <a
     * href="https://www.siggraph.org/education/materials/HyperGraph/raytrace/rayplane_intersection.htm">https://www.siggraph.org/</a>
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code normal} must be non-zero; {@code epsilon}
     * must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param point a point on the plane
     * @param normal the plane's normal
     * @param epsilon some small epsilon for when the ray is parallel to the plane
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the intersection point, if the ray intersects the plane; <code>-1</code>
     *        otherwise
     */
    public static double intersectRayPlane(Double3R origin, Double3R dir, Double3R point, Double3R normal, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] pointData = ((Double3Impl) point).data;
        double[] normalData = ((Double3Impl) normal).data;
        return intersectRayPlane(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], pointData[0], pointData[1], pointData[2], normalData[0], normalData[1], normalData[2], epsilon);
    }

    /**
     * Test whether the ray with the given origin and normalized direction intersects the sphere
     * with the given center and the given squared radius, and determine the parameter <i>t</i> in
     * the ray equation <i>p(t) = origin + t * dir</i> at the near and far intersection.
     * <p>
     * The direction must be normalized: the near and far parameters are computed as distances along
     * the ray, and the squared length of the origin-to-center vector's component orthogonal to the
     * direction is taken as the squared distance from the center to the ray's line. The radius is
     * passed already squared.
     * <p>
     * A ray whose origin lies inside the sphere intersects it, and its near parameter is then
     * negative; a sphere lying entirely behind the origin does not intersect. A ray that only
     * touches the sphere tangentially is excluded. On a hit the two parameters can round to the
     * same value for a small sphere far along the ray.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must have unit length; {@code radiusSquared} must not
     * be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param dirZ the z coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the sphere
     */
    public static boolean intersectRaySphere(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared, @Mutated Double2 result) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectRaySphere_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared, result);
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t6 = java.lang.Math.fma(dirZ, _t0, java.lang.Math.fma(dirX, _t1, dirY * _t2));
        double _t7 = _t6 * 1.4901161193847656E-8;
        double _t8 = java.lang.Math.fma(-dirZ, _t6, _t0);
        double _t9 = java.lang.Math.fma(-dirX, _t6, _t1);
        double _t10 = java.lang.Math.fma(-dirY, _t6, _t2);
        double _t15 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        if (!(_t15 > _t7 * _t7 && _t15 < Double.POSITIVE_INFINITY)) return intersectRaySphere_degenerate_fma(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared, result);
        double _t17 = Math.sqrt(radiusSquared - _t15);
        double _t18 = _t17 + _t6;
        if ((_t15 < radiusSquared) && (_t18 >= 0.0)) {
            result.set(_t6 - _t17, _t18);
            return true;
        }
        return false;
    }

    /** {@code intersectRaySphere} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectRaySphere_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared, @Mutated Double2 result) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t6 = dirZ * _t0 + (dirX * _t1 + dirY * _t2);
        double _t7 = _t6 * 1.4901161193847656E-8;
        double _t8 = _t0 - dirZ * _t6;
        double _t9 = _t1 - dirX * _t6;
        double _t10 = _t2 - dirY * _t6;
        double _t15 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        if (!(_t15 > _t7 * _t7 && _t15 < Double.POSITIVE_INFINITY)) return intersectRaySphere_degenerate_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared, result);
        double _t17 = Math.sqrt(radiusSquared - _t15);
        double _t18 = _t17 + _t6;
        if ((_t15 < radiusSquared) && (_t18 >= 0.0)) {
            result.set(_t6 - _t17, _t18);
            return true;
        }
        return false;
    }

    /** Out-of-range path of {@code intersectRaySphere}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static boolean intersectRaySphere_degenerate_fma(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared, @Mutated Double2 result) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t4 = detCold(dirX, dirY, _t1, _t2);
        double _t5 = detCold(dirZ, dirX, _t0, _t1);
        double _t6 = detCold(dirY, dirZ, _t2, _t0);
        double _t9 = java.lang.Math.fma(dirZ, _t0, java.lang.Math.fma(dirX, _t1, dirY * _t2));
        double _t11 = _t5 * _t5;
        double _t21 = dirZ == 0.0 ? java.lang.Math.fma(_t0, _t0, _t4 * _t4) : dirY == 0.0 ? java.lang.Math.fma(_t2, _t2, _t11) : dirX == 0.0 ? java.lang.Math.fma(_t1, _t1, _t6 * _t6) : java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t6, _t6, _t11));
        double _t23 = Math.sqrt(radiusSquared - _t21);
        double _t24 = _t23 + _t9;
        if ((_t21 < radiusSquared) && (_t24 >= 0.0)) {
            result.set(_t9 - _t23, _t24);
            return true;
        }
        return false;
    }

    /** Out-of-range path of {@code intersectRaySphere}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static boolean intersectRaySphere_degenerate_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared, @Mutated Double2 result) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t4 = detCold(dirX, dirY, _t1, _t2);
        double _t5 = detCold(dirZ, dirX, _t0, _t1);
        double _t6 = detCold(dirY, dirZ, _t2, _t0);
        double _t9 = dirZ * _t0 + (dirX * _t1 + dirY * _t2);
        double _t11 = _t5 * _t5;
        double _t21 = dirZ == 0.0 ? _t0 * _t0 + _t4 * _t4 : dirY == 0.0 ? _t2 * _t2 + _t11 : dirX == 0.0 ? _t1 * _t1 + _t6 * _t6 : _t4 * _t4 + (_t6 * _t6 + _t11);
        double _t23 = Math.sqrt(radiusSquared - _t21);
        double _t24 = _t23 + _t9;
        if ((_t21 < radiusSquared) && (_t24 >= 0.0)) {
            result.set(_t9 - _t23, _t24);
            return true;
        }
        return false;
    }

    /**
     * Test whether the ray with the given origin and normalized direction intersects the sphere
     * with the given center and the given squared radius, and determine the parameter <i>t</i> in
     * the ray equation <i>p(t) = origin + t * dir</i> at the near and far intersection.
     * <p>
     * The direction must be normalized: the near and far parameters are computed as distances along
     * the ray, and the squared length of the origin-to-center vector's component orthogonal to the
     * direction is taken as the squared distance from the center to the ray's line. The radius is
     * passed already squared.
     * <p>
     * A ray whose origin lies inside the sphere intersects it, and its near parameter is then
     * negative; a sphere lying entirely behind the origin does not intersect. A ray that only
     * touches the sphere tangentially is excluded. On a hit the two parameters can round to the
     * same value for a small sphere far along the ray.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @param result will hold the values of the parameter <i>t</i> in the ray equation <i>p(t) =
     *        origin + t * dir</i> at the near and far intersection
     * @return <code>true</code> iff the ray intersects the sphere
     */
    public static boolean intersectRaySphere(Double3R origin, Double3R dir, Double3R center, double radiusSquared, @Mutated Double2 result) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] centerData = ((Double3Impl) center).data;
        return intersectRaySphere(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], centerData[0], centerData[1], centerData[2], radiusSquared, result);
    }

    /** Private tail of {@code intersectRayTriangle}; reached only through it. */
    private static double intersectRayTriangle_s2e3d9cfd_tail_fma(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_t3, _t22, _t5 * _t23));
        double _t33_inv = 1.0 / _t33;
        double _t34 = java.lang.Math.fma(_t6, _t21, java.lang.Math.fma(_t7, _t22, _t8 * _t23));
        double _t35 = java.lang.Math.fma(dirZ, _t26, java.lang.Math.fma(dirX, _t27, dirY * _t28));
        double _t36 = _t34 * _t33_inv;
        return Math.abs(_t33) >= epsilon ? _t36 >= 0.0 ? _t36 <= 1.0 ? _t35 * _t33_inv >= 0.0 ? (_t35 + _t34) * _t33_inv <= 1.0 ? java.lang.Math.fma(_t4, _t26, java.lang.Math.fma(_t2, _t27, _t1 * _t28)) * _t33_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
    }

    /** Private tail of {@code intersectRayTriangle}; reached only through it. */
    private static double intersectRayTriangle_s2e3d9cfd_tail_mulAdd(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = _t0 * _t21 + (_t3 * _t22 + _t5 * _t23);
        double _t33_inv = 1.0 / _t33;
        double _t34 = _t6 * _t21 + (_t7 * _t22 + _t8 * _t23);
        double _t35 = dirZ * _t26 + (dirX * _t27 + dirY * _t28);
        double _t36 = _t34 * _t33_inv;
        return Math.abs(_t33) >= epsilon ? _t36 >= 0.0 ? _t36 <= 1.0 ? _t35 * _t33_inv >= 0.0 ? (_t35 + _t34) * _t33_inv <= 1.0 ? (_t4 * _t26 + (_t2 * _t27 + _t1 * _t28)) * _t33_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
    }

    /**
     * Determine the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     * dir</i> at which the given ray intersects the triangle formed by the three given vertices.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This test does not take the winding order of the triangle into account, so a front-facing
     * triangle is intersected just like a back-facing one. Use {@code intersectRayTriangleFront}
     * for the backface-culling variant.
     * <p>
     * The intersection is computed against the whole line through the origin along the direction,
     * not only against its forward part: when the triangle lies behind the origin, <i>t</i> comes
     * out negative. <i>t</i> is measured in units of the direction's length.
     * <p>
     * Rays nearly parallel to the triangle's plane are rejected by comparing {@code epsilon}
     * against the magnitude of the determinant, which scales with the length of the direction and
     * with the area of the triangle, so {@code epsilon} is not a pure angular threshold.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code epsilon} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param epsilon a small epsilon for rejecting rays that are almost parallel to the triangle's
     *        plane
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the point of intersection, if the line along the ray meets the triangle -
     *        negative when the triangle lies behind the ray's origin; <code>-1</code> otherwise,
     *        which is also the value produced by a hit exactly one direction length behind the
     *        origin
     */
    public static double intersectRayTriangle(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectRayTriangle_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return intersectRayTriangle_s2e3d9cfd_tail_fma(_t0, java.lang.Math.fma(dirX, _t1, -(dirY * _t2)), _t3, java.lang.Math.fma(dirY, _t4, -(dirZ * _t1)), _t5, java.lang.Math.fma(dirZ, _t2, -(dirX * _t4)), _t6, _t7, _t8, dirZ, java.lang.Math.fma(_t7, _t5, -(_t8 * _t3)), dirX, java.lang.Math.fma(_t8, _t0, -(_t6 * _t5)), dirY, java.lang.Math.fma(_t6, _t3, -(_t7 * _t0)), epsilon, _t4, _t2, _t1);
    }

    /** {@code intersectRayTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double intersectRayTriangle_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return intersectRayTriangle_s2e3d9cfd_tail_mulAdd(_t0, dirX * _t1 - dirY * _t2, _t3, dirY * _t4 - dirZ * _t1, _t5, dirZ * _t2 - dirX * _t4, _t6, _t7, _t8, dirZ, _t7 * _t5 - _t8 * _t3, dirX, _t8 * _t0 - _t6 * _t5, dirY, _t6 * _t3 - _t7 * _t0, epsilon, _t4, _t2, _t1);
    }

    /**
     * Determine the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     * dir</i> at which the given ray intersects the triangle formed by the three given vertices.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This test does not take the winding order of the triangle into account, so a front-facing
     * triangle is intersected just like a back-facing one. Use {@code intersectRayTriangleFront}
     * for the backface-culling variant.
     * <p>
     * The intersection is computed against the whole line through the origin along the direction,
     * not only against its forward part: when the triangle lies behind the origin, <i>t</i> comes
     * out negative. <i>t</i> is measured in units of the direction's length.
     * <p>
     * Rays nearly parallel to the triangle's plane are rejected by comparing {@code epsilon}
     * against the magnitude of the determinant, which scales with the length of the direction and
     * with the area of the triangle, so {@code epsilon} is not a pure angular threshold.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code epsilon} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param epsilon a small epsilon for rejecting rays that are almost parallel to the triangle's
     *        plane
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the point of intersection, if the line along the ray meets the triangle -
     *        negative when the triangle lies behind the ray's origin; <code>-1</code> otherwise,
     *        which is also the value produced by a hit exactly one direction length behind the
     *        origin
     */
    public static double intersectRayTriangle(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectRayTriangle(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /** Private tail of {@code intersectRayTriangleFront}; reached only through it. */
    private static double intersectRayTriangleFront_s2e3d9cfd_tail_fma(double _t6, double _t3, double _t7, double _t0, double _t21, double _t22, double _t5, double _t23, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double epsilon, double _t4, double _t2, double _t1) {
        double _t28 = java.lang.Math.fma(_t6, _t3, -(_t7 * _t0));
        double _t33 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_t3, _t22, _t5 * _t23));
        double _t34 = java.lang.Math.fma(_t6, _t21, java.lang.Math.fma(_t7, _t22, _t8 * _t23));
        double _t35 = java.lang.Math.fma(dirZ, _t26, java.lang.Math.fma(dirX, _t27, dirY * _t28));
        return _t33 > epsilon ? _t34 >= 0.0 ? _t34 <= _t33 ? _t35 >= 0.0 ? _t35 + _t34 <= _t33 ? java.lang.Math.fma(_t4, _t26, java.lang.Math.fma(_t2, _t27, _t1 * _t28)) / _t33 : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
    }

    /** Private tail of {@code intersectRayTriangleFront}; reached only through it. */
    private static double intersectRayTriangleFront_s2e3d9cfd_tail_mulAdd(double _t6, double _t3, double _t7, double _t0, double _t21, double _t22, double _t5, double _t23, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double epsilon, double _t4, double _t2, double _t1) {
        double _t28 = _t6 * _t3 - _t7 * _t0;
        double _t33 = _t0 * _t21 + (_t3 * _t22 + _t5 * _t23);
        double _t34 = _t6 * _t21 + (_t7 * _t22 + _t8 * _t23);
        double _t35 = dirZ * _t26 + (dirX * _t27 + dirY * _t28);
        return _t33 > epsilon ? _t34 >= 0.0 ? _t34 <= _t33 ? _t35 >= 0.0 ? _t35 + _t34 <= _t33 ? (_t4 * _t26 + (_t2 * _t27 + _t1 * _t28)) / _t33 : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
    }

    /**
     * Determine whether the ray with the given origin and direction intersects the frontface of the
     * triangle consisting of the three given vertices, and determine the value of the parameter
     * <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> of the point of intersection.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This method implements backface culling: a triangle in clockwise winding order assuming a
     * <i>right-handed</i> coordinate system when seen along the ray's direction is a miss, even
     * when the ray does meet it. This is in compliance with how OpenGL handles backface culling
     * with default frontface/backface settings. The cull and the near-parallel rejection are one
     * and the same test, namely that the determinant of the intersection system is greater than
     * <code>epsilon</code>. That determinant scales with the length of the direction and with the
     * size of the triangle, so <code>epsilon</code> is not a distance and has to be chosen for the
     * scale at hand.
     * <p>
     * The whole line through the origin is intersected, not just the forward half of the ray: a
     * triangle behind the origin yields a negative <i>t</i> rather than a miss. Callers that need a
     * forward-only hit have to check the sign themselves, or use {@code testRayTriangleFront},
     * which additionally requires <i>t</i> to be at least <code>epsilon</code>. The direction does
     * not have to be of unit length - <i>t</i> is measured in multiples of it.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param epsilon a small epsilon that the determinant of the intersection system must exceed,
     *        rejecting rays that are almost parallel to the triangle
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the point of intersection if the ray intersects the frontface of the
     *        triangle; <code>-1.0</code> otherwise
     */
    public static double intersectRayTriangleFront(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectRayTriangleFront_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return intersectRayTriangleFront_s2e3d9cfd_tail_fma(_t6, _t3, _t7, _t0, java.lang.Math.fma(dirX, _t1, -(dirY * _t2)), java.lang.Math.fma(dirY, _t4, -(dirZ * _t1)), _t5, java.lang.Math.fma(dirZ, _t2, -(dirX * _t4)), _t8, dirZ, java.lang.Math.fma(_t7, _t5, -(_t8 * _t3)), dirX, java.lang.Math.fma(_t8, _t0, -(_t6 * _t5)), dirY, epsilon, _t4, _t2, _t1);
    }

    /** {@code intersectRayTriangleFront} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double intersectRayTriangleFront_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return intersectRayTriangleFront_s2e3d9cfd_tail_mulAdd(_t6, _t3, _t7, _t0, dirX * _t1 - dirY * _t2, dirY * _t4 - dirZ * _t1, _t5, dirZ * _t2 - dirX * _t4, _t8, dirZ, _t7 * _t5 - _t8 * _t3, dirX, _t8 * _t0 - _t6 * _t5, dirY, epsilon, _t4, _t2, _t1);
    }

    /**
     * Determine whether the ray with the given origin and direction intersects the frontface of the
     * triangle consisting of the three given vertices, and determine the value of the parameter
     * <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> of the point of intersection.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This method implements backface culling: a triangle in clockwise winding order assuming a
     * <i>right-handed</i> coordinate system when seen along the ray's direction is a miss, even
     * when the ray does meet it. This is in compliance with how OpenGL handles backface culling
     * with default frontface/backface settings. The cull and the near-parallel rejection are one
     * and the same test, namely that the determinant of the intersection system is greater than
     * <code>epsilon</code>. That determinant scales with the length of the direction and with the
     * size of the triangle, so <code>epsilon</code> is not a distance and has to be chosen for the
     * scale at hand.
     * <p>
     * The whole line through the origin is intersected, not just the forward half of the ray: a
     * triangle behind the origin yields a negative <i>t</i> rather than a miss. Callers that need a
     * forward-only hit have to check the sign themselves, or use {@code testRayTriangleFront},
     * which additionally requires <i>t</i> to be at least <code>epsilon</code>. The direction does
     * not have to be of unit length - <i>t</i> is measured in multiples of it.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param epsilon a small epsilon that the determinant of the intersection system must exceed,
     *        rejecting rays that are almost parallel to the triangle
     * @return the value of the parameter <i>t</i> in the ray equation <i>p(t) = origin + t *
     *        dir</i> of the point of intersection if the ray intersects the frontface of the
     *        triangle; <code>-1.0</code> otherwise
     */
    public static double intersectRayTriangleFront(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectRayTriangleFront(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the one sphere with the given center and square radius intersects the other
     * sphere with the given center and square radius, and determine the circle in which they
     * intersect.
     * <p>
     * Both radii are passed already squared, and the computation stays in squared distances up to
     * the final square root that turns the squared circle radius into a radius. Two spheres that
     * only touch give a circle of radius <code>0</code>, and one sphere contained in the other
     * without touching it is not an intersection. Two spheres whose centers coincide are never
     * reported as intersecting, not even when they are identical, because their intersection is not
     * a circle.
     * <p>
     * The normal vector of the circle of intersection can simply be obtained by subtracting the
     * center of either sphere from the other.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param aX the x coordinate of the first sphere's center
     * @param aY the y coordinate of the first sphere's center
     * @param aZ the z coordinate of the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param bX the x coordinate of the second sphere's center
     * @param bY the y coordinate of the second sphere's center
     * @param bZ the z coordinate of the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @param centerAndRadiusOfIntersectionCircle will hold the center of the circle of intersection
     *        in its <code>(x, y, z)</code> components and the radius of that circle in its w
     *        component
     * @return <code>true</code> iff both spheres intersect in a circle
     */
    public static boolean intersectSphereSphere(double aX, double aY, double aZ, double radiusSquaredA, double bX, double bY, double bZ, double radiusSquaredB, @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        if (!org.joml2.internal.FmaSwitch.ON) return intersectSphereSphere_mulAdd(aX, aY, aZ, radiusSquaredA, bX, bY, bZ, radiusSquaredB, centerAndRadiusOfIntersectionCircle);
        double _t0 = bZ - aZ;
        double _t1 = bX - aX;
        double _t2 = bY - aY;
        double _t3 = radiusSquaredB < radiusSquaredA ? radiusSquaredB : radiusSquaredA;
        double _t9 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        double _t13 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t0, _t0, _t3 - (radiusSquaredB < radiusSquaredA ? radiusSquaredA : radiusSquaredB))));
        double _sp0 = _t13 / (_t9 + _t9);
        double _t16 = _t3 - _t13 * _t13 / (4.0 * _t9);
        if ((_t9 != 0.0) && (_t16 >= 0.0)) {
            centerAndRadiusOfIntersectionCircle.set(_sp0 * (radiusSquaredB < radiusSquaredA ? aX - bX : _t1) + (radiusSquaredB < radiusSquaredA ? bX : aX), _sp0 * (radiusSquaredB < radiusSquaredA ? aY - bY : _t2) + (radiusSquaredB < radiusSquaredA ? bY : aY), _sp0 * (radiusSquaredB < radiusSquaredA ? aZ - bZ : _t0) + (radiusSquaredB < radiusSquaredA ? bZ : aZ), Math.sqrt(_t16));
            return true;
        }
        return false;
    }

    /** {@code intersectSphereSphere} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean intersectSphereSphere_mulAdd(double aX, double aY, double aZ, double radiusSquaredA, double bX, double bY, double bZ, double radiusSquaredB, @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        double _t0 = bZ - aZ;
        double _t1 = bX - aX;
        double _t2 = bY - aY;
        double _t3 = radiusSquaredB < radiusSquaredA ? radiusSquaredB : radiusSquaredA;
        double _t9 = _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        double _t13 = _t1 * _t1 + (_t2 * _t2 + (_t0 * _t0 + (_t3 - (radiusSquaredB < radiusSquaredA ? radiusSquaredA : radiusSquaredB))));
        double _sp0 = _t13 / (_t9 + _t9);
        double _t16 = _t3 - _t13 * _t13 / (4.0 * _t9);
        if ((_t9 != 0.0) && (_t16 >= 0.0)) {
            centerAndRadiusOfIntersectionCircle.set(_sp0 * (radiusSquaredB < radiusSquaredA ? aX - bX : _t1) + (radiusSquaredB < radiusSquaredA ? bX : aX), _sp0 * (radiusSquaredB < radiusSquaredA ? aY - bY : _t2) + (radiusSquaredB < radiusSquaredA ? bY : aY), _sp0 * (radiusSquaredB < radiusSquaredA ? aZ - bZ : _t0) + (radiusSquaredB < radiusSquaredA ? bZ : aZ), Math.sqrt(_t16));
            return true;
        }
        return false;
    }

    /**
     * Test whether the one sphere with the given center and square radius intersects the other
     * sphere with the given center and square radius, and determine the circle in which they
     * intersect.
     * <p>
     * Both radii are passed already squared, and the computation stays in squared distances up to
     * the final square root that turns the squared circle radius into a radius. Two spheres that
     * only touch give a circle of radius <code>0</code>, and one sphere contained in the other
     * without touching it is not an intersection. Two spheres whose centers coincide are never
     * reported as intersecting, not even when they are identical, because their intersection is not
     * a circle.
     * <p>
     * The normal vector of the circle of intersection can simply be obtained by subtracting the
     * center of either sphere from the other.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param a the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param b the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @param centerAndRadiusOfIntersectionCircle will hold the center of the circle of intersection
     *        in its <code>(x, y, z)</code> components and the radius of that circle in its w
     *        component
     * @return <code>true</code> iff both spheres intersect in a circle
     */
    public static boolean intersectSphereSphere(Double3R a, double radiusSquaredA, Double3R b, double radiusSquaredB, @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        double[] aData = ((Double3Impl) a).data;
        double[] bData = ((Double3Impl) b).data;
        return intersectSphereSphere(aData[0], aData[1], aData[2], radiusSquaredA, bData[0], bData[1], bData[2], radiusSquaredB, centerAndRadiusOfIntersectionCircle);
    }

    /**
     * Test whether the axis-aligned box with minimum corner <code>(minXA, minYA, minZA)</code> and
     * maximum corner <code>(maxXA, maxYA, maxZA)</code> intersects the axis-aligned box with
     * minimum corner <code>(minXB, minYB, minZB)</code> and maximum corner
     * <code>(maxXB, maxYB, maxZB)</code>.
     * <p>
     * The test is the overlap of the two boxes on each of the three coordinate axes, and it is
     * inclusive: boxes that only touch on a face, an edge or a corner count as intersecting. Each
     * box is expected to have its minimum corner component-wise less than or equal to its maximum
     * corner.
     * <p>
     * Valid input: {@code (minXA, minYA, minZA)} must not exceed {@code (maxXA, maxYA, maxZA)} in
     * any component; {@code (minXB, minYB, minZB)} must not exceed {@code (maxXB, maxYB, maxZB)} in
     * any component.
     *
     * @param minXA the x coordinate of the minimum corner of the first axis-aligned box
     * @param minYA the y coordinate of the minimum corner of the first axis-aligned box
     * @param minZA the z coordinate of the minimum corner of the first axis-aligned box
     * @param maxXA the x coordinate of the maximum corner of the first axis-aligned box
     * @param maxYA the y coordinate of the maximum corner of the first axis-aligned box
     * @param maxZA the z coordinate of the maximum corner of the first axis-aligned box
     * @param minXB the x coordinate of the minimum corner of the second axis-aligned box
     * @param minYB the y coordinate of the minimum corner of the second axis-aligned box
     * @param minZB the z coordinate of the minimum corner of the second axis-aligned box
     * @param maxXB the x coordinate of the maximum corner of the second axis-aligned box
     * @param maxYB the y coordinate of the maximum corner of the second axis-aligned box
     * @param maxZB the z coordinate of the maximum corner of the second axis-aligned box
     * @return <code>true</code> iff both axis-aligned boxes intersect
     */
    public static boolean testAabbAabb(double minXA, double minYA, double minZA, double maxXA, double maxYA, double maxZA, double minXB, double minYB, double minZB, double maxXB, double maxYB, double maxZB) {
        if (!(maxXA >= minXB)) return false;
        if (!(maxYA >= minYB)) return false;
        if (!(maxZA >= minZB)) return false;
        if (!(minXA <= maxXB)) return false;
        if (!(minYA <= maxYB)) return false;
        return minZA <= maxZB;
    }

    /**
     * Test whether the inner axis-aligned box given as its minimum corner
     * <code>(iMinX, iMinY, iMinZ)</code> and maximum corner <code>(iMaxX, iMaxY, iMaxZ)</code> lies
     * completely inside the outer axis-aligned box given as its minimum corner
     * <code>(oMinX, oMinY, oMinZ)</code> and maximum corner <code>(oMaxX, oMaxY, oMaxZ)</code>.
     * <p>
     * Containment is inclusive: an inner box that touches a side of the outer box from within still
     * counts as contained. Both boxes are assumed to be given with each minimum coordinate less
     * than or equal to the corresponding maximum coordinate. The test is two inclusive comparisons
     * per axis on the corners exactly as given, so an inner box handed over inverted - with a
     * minimum coordinate above the corresponding maximum - is reported as contained whenever its
     * two corners pass those comparisons, although it is empty.
     * <p>
     * Valid input: {@code (oMinX, oMinY, oMinZ)} must not exceed {@code (oMaxX, oMaxY, oMaxZ)} in
     * any component; {@code (iMinX, iMinY, iMinZ)} must not exceed {@code (iMaxX, iMaxY, iMaxZ)} in
     * any component.
     *
     * @param oMinX the x coordinate of the minimum corner of the outer axis-aligned box
     * @param oMinY the y coordinate of the minimum corner of the outer axis-aligned box
     * @param oMinZ the z coordinate of the minimum corner of the outer axis-aligned box
     * @param oMaxX the x coordinate of the maximum corner of the outer axis-aligned box
     * @param oMaxY the y coordinate of the maximum corner of the outer axis-aligned box
     * @param oMaxZ the z coordinate of the maximum corner of the outer axis-aligned box
     * @param iMinX the x coordinate of the minimum corner of the inner axis-aligned box
     * @param iMinY the y coordinate of the minimum corner of the inner axis-aligned box
     * @param iMinZ the z coordinate of the minimum corner of the inner axis-aligned box
     * @param iMaxX the x coordinate of the maximum corner of the inner axis-aligned box
     * @param iMaxY the y coordinate of the maximum corner of the inner axis-aligned box
     * @param iMaxZ the z coordinate of the maximum corner of the inner axis-aligned box
     * @return <code>true</code> iff the inner axis-aligned box lies completely inside the outer
     *        axis-aligned box; <code>false</code> otherwise
     */
    public static boolean testAabbAabbContains(double oMinX, double oMinY, double oMinZ, double oMaxX, double oMaxY, double oMaxZ, double iMinX, double iMinY, double iMinZ, double iMaxX, double iMaxY, double iMaxZ) {
        if (!(iMinX >= oMinX)) return false;
        if (!(iMaxX <= oMaxX)) return false;
        if (!(iMinY >= oMinY)) return false;
        if (!(iMaxY <= oMaxY)) return false;
        if (!(iMinZ >= oMinZ)) return false;
        return iMaxZ <= oMaxZ;
    }

    /**
     * Test whether the axis-aligned box given as its minimum and maximum corner intersects the
     * plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>.
     * <p>
     * Only the two corners of the box that are extreme along the plane normal are tested, and the
     * comparison is inclusive, so a box that merely touches the plane counts as intersecting. The
     * normal <code>(a, b, c)</code> does not need to be normalized - only the signs of the two
     * corner distances are used.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component; {@code (a, b, c)} must be non-zero.
     *
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @return <code>true</code> iff the axis-aligned box intersects the plane; <code>false</code>
     *        otherwise
     */
    public static boolean testAabbPlane(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, double a, double b, double c, double d) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (!(java.lang.Math.fma(a, a > 0.0 ? minX : maxX, java.lang.Math.fma(b, b > 0.0 ? minY : maxY, java.lang.Math.fma(c, c > 0.0 ? minZ : maxZ, d))) <= 0.0)) return false;
            return java.lang.Math.fma(a, a > 0.0 ? maxX : minX, java.lang.Math.fma(b, b > 0.0 ? maxY : minY, java.lang.Math.fma(c, c > 0.0 ? maxZ : minZ, d))) >= 0.0;
        } else {
            if (!(a * (a > 0.0 ? minX : maxX) + (b * (b > 0.0 ? minY : maxY) + (c * (c > 0.0 ? minZ : maxZ) + d)) <= 0.0)) return false;
            return a * (a > 0.0 ? maxX : minX) + (b * (b > 0.0 ? maxY : minY) + (c * (c > 0.0 ? maxZ : minZ) + d)) >= 0.0;
        }
    }

    /**
     * Test whether the axis-aligned box given as its minimum and maximum corner intersects the
     * plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>.
     * <p>
     * Only the two corners of the box that are extreme along the plane normal are tested, and the
     * comparison is inclusive, so a box that merely touches the plane counts as intersecting. The
     * normal <code>(a, b, c)</code> does not need to be normalized - only the signs of the two
     * corner distances are used.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code (a, b, c)} must
     * be non-zero.
     *
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @return <code>true</code> iff the axis-aligned box intersects the plane; <code>false</code>
     *        otherwise
     */
    public static boolean testAabbPlane(Double3R min, Double3R max, double a, double b, double c, double d) {
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testAabbPlane(minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], a, b, c, d);
    }

    /**
     * Test whether the axis-aligned box with the given minimum and maximum corner intersects the
     * sphere with the given center and the given square radius.
     * <p>
     * The radius is passed already squared. Per axis the test takes the squared amount by which the
     * sphere's center lies outside the box's extent on that axis - zero while it lies within - and
     * compares the sum of the three, which is the squared distance from the center to the closest
     * point of the box, with the square radius. No square root is taken, and a sphere that only
     * touches the box counts as intersecting. The box is assumed to be given with each minimum
     * coordinate less than or equal to the corresponding maximum coordinate.
     * <p>
     * Reference: <a
     * href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">http://stackoverflow.com</a>
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component; {@code radiusSquared} must not be negative.
     *
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the axis-aligned box intersects the sphere; <code>false</code>
     *        otherwise
     */
    public static boolean testAabbSphere(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        double _t0 = centerX - maxX;
        double _t1 = centerX - minX;
        double _t2 = centerY - maxY;
        double _t3 = centerY - minY;
        double _t4 = centerZ - maxZ;
        double _t5 = centerZ - minZ;
        return radiusSquared - (centerX >= minX ? centerX <= maxX ? 0.0 : _t0 * _t0 : _t1 * _t1) - (centerY >= minY ? centerY <= maxY ? 0.0 : _t2 * _t2 : _t3 * _t3) - (centerZ >= minZ ? centerZ <= maxZ ? 0.0 : _t4 * _t4 : _t5 * _t5) >= 0.0;
    }

    /**
     * Test whether the axis-aligned box with the given minimum and maximum corner intersects the
     * sphere with the given center and the given square radius.
     * <p>
     * The radius is passed already squared. Per axis the test takes the squared amount by which the
     * sphere's center lies outside the box's extent on that axis - zero while it lies within - and
     * compares the sum of the three, which is the squared distance from the center to the closest
     * point of the box, with the square radius. No square root is taken, and a sphere that only
     * touches the box counts as intersecting. The box is assumed to be given with each minimum
     * coordinate less than or equal to the corresponding maximum coordinate.
     * <p>
     * Reference: <a
     * href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">http://stackoverflow.com</a>
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code radiusSquared}
     * must not be negative.
     *
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the axis-aligned box intersects the sphere; <code>false</code>
     *        otherwise
     */
    public static boolean testAabbSphere(Double3R min, Double3R max, Double3R center, double radiusSquared) {
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        double[] centerData = ((Double3Impl) center).data;
        return testAabbSphere(minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the axis-aligned rectangle with minimum corner <code>(minXA, minYA)</code> and
     * maximum corner <code>(maxXA, maxYA)</code> intersects the axis-aligned rectangle with minimum
     * corner <code>(minXB, minYB)</code> and maximum corner <code>(maxXB, maxYB)</code>.
     * <p>
     * The overlap test is inclusive on both rectangles: two rectangles that only touch along an
     * edge or in a single corner count as intersecting. Each rectangle's minimum corner must be
     * componentwise less than or equal to its maximum corner: a rectangle's own two corners are
     * never compared against each other, so for a rectangle given the other way round the result is
     * unspecified rather than empty.
     * <p>
     * Valid input: {@code (minXA, minYA)} must not exceed {@code (maxXA, maxYA)} in any component;
     * {@code (minXB, minYB)} must not exceed {@code (maxXB, maxYB)} in any component.
     *
     * @param minXA the x coordinate of the minimum corner of the first axis-aligned rectangle
     * @param minYA the y coordinate of the minimum corner of the first axis-aligned rectangle
     * @param maxXA the x coordinate of the maximum corner of the first axis-aligned rectangle
     * @param maxYA the y coordinate of the maximum corner of the first axis-aligned rectangle
     * @param minXB the x coordinate of the minimum corner of the second axis-aligned rectangle
     * @param minYB the y coordinate of the minimum corner of the second axis-aligned rectangle
     * @param maxXB the x coordinate of the maximum corner of the second axis-aligned rectangle
     * @param maxYB the y coordinate of the maximum corner of the second axis-aligned rectangle
     * @return <code>true</code> iff both axis-aligned rectangles intersect
     */
    public static boolean testAarAar(double minXA, double minYA, double maxXA, double maxYA, double minXB, double minYB, double maxXB, double maxYB) {
        if (!(maxXA >= minXB)) return false;
        if (!(maxYA >= minYB)) return false;
        if (!(minXA <= maxXB)) return false;
        return minYA <= maxYB;
    }

    /**
     * Test whether the axis-aligned rectangle with the given minimum corner and maximum corner
     * intersects the circle with the given center and the square radius {@code radiusSquared}.
     * <p>
     * The radius is passed squared. The squared distance from the circle's center to the point of
     * the rectangle nearest to it is compared against {@code radiusSquared}, so a circle that
     * merely touches the rectangle counts as intersecting, and so does either shape lying
     * completely inside the other.
     * <p>
     * Reference: <a
     * href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">http://stackoverflow.com</a>
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code radiusSquared} must not be negative.
     *
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> iff the axis-aligned rectangle intersects the circle;
     *        <code>false</code> otherwise
     */
    public static boolean testAarCircle(double minX, double minY, double maxX, double maxY, double centerX, double centerY, double radiusSquared) {
        double _t0 = centerX - maxX;
        double _t1 = centerX - minX;
        double _t2 = centerY - maxY;
        double _t3 = centerY - minY;
        return radiusSquared - (centerX >= minX ? centerX <= maxX ? 0.0 : _t0 * _t0 : _t1 * _t1) - (centerY >= minY ? centerY <= maxY ? 0.0 : _t2 * _t2 : _t3 * _t3) >= 0.0;
    }

    /**
     * Test whether the axis-aligned rectangle with the given minimum corner and maximum corner
     * intersects the circle with the given center and the square radius {@code radiusSquared}.
     * <p>
     * The radius is passed squared. The squared distance from the circle's center to the point of
     * the rectangle nearest to it is compared against {@code radiusSquared}, so a circle that
     * merely touches the rectangle counts as intersecting, and so does either shape lying
     * completely inside the other.
     * <p>
     * Reference: <a
     * href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">http://stackoverflow.com</a>
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code radiusSquared}
     * must not be negative.
     *
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param center the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> iff the axis-aligned rectangle intersects the circle;
     *        <code>false</code> otherwise
     */
    public static boolean testAarCircle(Double2R min, Double2R max, Double2R center, double radiusSquared) {
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        double[] centerData = ((Double2Impl) center).data;
        return testAarCircle(minData[0], minData[1], maxData[0], maxData[1], centerData[0], centerData[1], radiusSquared);
    }

    /**
     * Test whether the axis-aligned rectangle with the given minimum corner and maximum corner
     * intersects the line with the general equation <i>a*x + b*y + c = 0</i>.
     * <p>
     * The line's normal <code>(a, b)</code> need not be normalized: only the signs of the line
     * equation evaluated at the rectangle's two extreme corners are compared against zero, and
     * those are unaffected by scaling <code>(a, b, c)</code>. A rectangle that merely touches the
     * line, with a corner exactly on it, counts as intersecting.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code (a, b)} must be non-zero.
     *
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @return <code>true</code> iff the axis-aligned rectangle intersects the line;
     *        <code>false</code> otherwise
     */
    public static boolean testAarLine(double minX, double minY, double maxX, double maxY, double a, double b, double c) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (!(java.lang.Math.fma(a, a > 0.0 ? minX : maxX, java.lang.Math.fma(b, b > 0.0 ? minY : maxY, c)) <= 0.0)) return false;
            return java.lang.Math.fma(a, a > 0.0 ? maxX : minX, java.lang.Math.fma(b, b > 0.0 ? maxY : minY, c)) >= 0.0;
        } else {
            if (!(a * (a > 0.0 ? minX : maxX) + (b * (b > 0.0 ? minY : maxY) + c) <= 0.0)) return false;
            return a * (a > 0.0 ? maxX : minX) + (b * (b > 0.0 ? maxY : minY) + c) >= 0.0;
        }
    }

    /**
     * Test whether the axis-aligned rectangle with the given minimum corner and maximum corner
     * intersects the line with the general equation <i>a*x + b*y + c = 0</i>.
     * <p>
     * The line's normal <code>(a, b)</code> need not be normalized: only the signs of the line
     * equation evaluated at the rectangle's two extreme corners are compared against zero, and
     * those are unaffected by scaling <code>(a, b, c)</code>. A rectangle that merely touches the
     * line, with a corner exactly on it, counts as intersecting.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code (a, b)} must be
     * non-zero.
     *
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @return <code>true</code> iff the axis-aligned rectangle intersects the line;
     *        <code>false</code> otherwise
     */
    public static boolean testAarLine(Double2R min, Double2R max, double a, double b, double c) {
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testAarLine(minData[0], minData[1], maxData[0], maxData[1], a, b, c);
    }

    /**
     * Test whether the axis-aligned rectangle given as its minimum and maximum corner intersects
     * the line that goes through the two points <code>(x0, y0)</code> and <code>(x1, y1)</code>.
     * <p>
     * The line is the infinite line through both points, not the line segment between them. The two
     * points must be distinct: for two equal points the implied line equation degenerates to <i>0 =
     * 0</i> and every rectangle is then reported as intersecting.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code (x0, y0)} and {@code (x1, y1)} must differ.
     *
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return <code>true</code> iff the axis-aligned rectangle intersects the line;
     *        <code>false</code> otherwise
     */
    public static boolean testAarLine(double minX, double minY, double maxX, double maxY, double x0, double y0, double x1, double y1) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = x1 - x0;
            double _t1 = y0 - y1;
            double _t4, _t5;
            if (_t1 > 0.0) {
                _t4 = minX - x0;
                _t5 = maxX - x0;
            } else {
                _t4 = maxX - x0;
                _t5 = minX - x0;
            }
            double _t6 = _t1 * _t4;
            double _t7 = _t1 * _t5;
            if (!(java.lang.Math.fma(_t0, (_t0 > 0.0 ? minY : maxY) - y0, _t6) + java.lang.Math.fma(_t1, _t4, -_t6) <= 0.0)) return false;
            return java.lang.Math.fma(_t0, (_t0 > 0.0 ? maxY : minY) - y0, _t7) + java.lang.Math.fma(_t1, _t5, -_t7) >= 0.0;
        } else {
            double _t0 = x1 - x0;
            double _t1 = y0 - y1;
            double _t4, _t5;
            if (_t1 > 0.0) {
                _t4 = minX - x0;
                _t5 = maxX - x0;
            } else {
                _t4 = maxX - x0;
                _t5 = minX - x0;
            }
            double _t6 = _t1 * _t4;
            double _t7 = _t1 * _t5;
            if (!(_t0 * ((_t0 > 0.0 ? minY : maxY) - y0) + _t6 + (_t1 * _t4 - _t6) <= 0.0)) return false;
            return _t0 * ((_t0 > 0.0 ? maxY : minY) - y0) + _t7 + (_t1 * _t5 - _t7) >= 0.0;
        }
    }

    /**
     * Test whether the axis-aligned rectangle given as its minimum and maximum corner intersects
     * the line that goes through the two points <code>(x0, y0)</code> and <code>(x1, y1)</code>.
     * <p>
     * The line is the infinite line through both points, not the line segment between them. The two
     * points must be distinct: for two equal points the implied line equation degenerates to <i>0 =
     * 0</i> and every rectangle is then reported as intersecting.
     * <p>
     * Reference: <a
     * href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">http://www.lighthouse3d.com</a>
     * ("Geometric Approach - Testing Boxes II")
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code (x0, y0)} and
     * {@code (x1, y1)} must differ.
     *
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return <code>true</code> iff the axis-aligned rectangle intersects the line;
     *        <code>false</code> otherwise
     */
    public static boolean testAarLine(Double2R min, Double2R max, double x0, double y0, double x1, double y1) {
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testAarLine(minData[0], minData[1], maxData[0], maxData[1], x0, y0, x1, y1);
    }

    /**
     * Test whether two circles, given by their centers and their radii, intersect.
     * <p>
     * The radii are passed unsquared: the test compares the squared distance between the centers
     * against the square of the sum of the two radii. It is inclusive, so circles that touch in a
     * single point count as intersecting, and an intersection is also reported when one circle
     * contains the other.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/275514/two-circles-overlap">http://math.stackexchange.com/</a>
     * <p>
     * Valid input: {@code rA} must not be negative; {@code rB} must not be negative.
     *
     * @param aX the x coordinate of the first circle's center
     * @param aY the y coordinate of the first circle's center
     * @param rA the radius of the first circle
     * @param bX the x coordinate of the second circle's center
     * @param bY the y coordinate of the second circle's center
     * @param rB the radius of the second circle
     * @return <code>true</code> iff both circles intersect
     */
    public static boolean testCircleCircle(double aX, double aY, double rA, double bX, double bY, double rB) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = aX - bX;
            double _t1 = aY - bY;
            double _t2 = rA + rB;
            return java.lang.Math.fma(_t0, _t0, _t1 * _t1) <= _t2 * _t2;
        } else {
            double _t0 = aX - bX;
            double _t1 = aY - bY;
            double _t2 = rA + rB;
            return _t0 * _t0 + _t1 * _t1 <= _t2 * _t2;
        }
    }

    /**
     * Test whether two circles, given by their centers and their squared radii, intersect.
     * <p>
     * Unlike the form taking the center coordinates, this form takes the <em>squared</em> radii, as
     * JOML 1 did. The test is inclusive, so circles that touch in a single point count as
     * intersecting, and an intersection is also reported when one circle contains the other.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/275514/two-circles-overlap">http://math.stackexchange.com/</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param centerA the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param centerB the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @return <code>true</code> iff both circles intersect
     */
    public static boolean testCircleCircle(Double2R centerA, double radiusSquaredA, Double2R centerB, double radiusSquaredB) {
        double[] centerAData = ((Double2Impl) centerA).data;
        double[] centerBData = ((Double2Impl) centerB).data;
        return testCircleCircle(centerAData[0], centerAData[1], Math.sqrt(radiusSquaredA), centerBData[0], centerBData[1], Math.sqrt(radiusSquaredB));
    }

    /** Private tail of {@code testCircleTriangle}; reached only through it. */
    private static boolean testCircleTriangle_s69c80506_tail_fma(double _t45, double radiusSquared, double _t46, double _t47, double _t1, double _t7, double _t3, double _t9, double _t5, double _t11, double _t6, double _t8, double _t10, double _t0, double _t2, double _t4) {
        double _t15 = _t1 * _t7;
        double _t17 = _t3 * _t9;
        double _t19 = _t5 * _t11;
        double _t28 = java.lang.Math.fma(_t6, _t6, _t7 * _t7);
        double _t30 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t32 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t42 = java.lang.Math.fma(_t0, _t6, _t15) + java.lang.Math.fma(_t1, _t7, -_t15);
        double _t43 = java.lang.Math.fma(_t2, _t8, _t17) + java.lang.Math.fma(_t3, _t9, -_t17);
        double _t44 = java.lang.Math.fma(_t4, _t10, _t19) + java.lang.Math.fma(_t5, _t11, -_t19);
        return ((_t42 >= 0.0) && ((_t42 <= _t28) && (_t45 * _t45 <= radiusSquared * _t28))) || (((_t43 >= 0.0) && ((_t43 <= _t30) && (_t46 * _t46 <= radiusSquared * _t30))) || ((_t44 >= 0.0) && ((_t44 <= _t32) && (_t47 * _t47 <= radiusSquared * _t32))));
    }

    /** Private tail of {@code testCircleTriangle}; reached only through it. */
    private static boolean testCircleTriangle_s69c80506_tail_mulAdd(double _t45, double radiusSquared, double _t46, double _t47, double _t1, double _t7, double _t3, double _t9, double _t5, double _t11, double _t6, double _t8, double _t10, double _t0, double _t2, double _t4) {
        double _t15 = _t1 * _t7;
        double _t17 = _t3 * _t9;
        double _t19 = _t5 * _t11;
        double _t28 = _t6 * _t6 + _t7 * _t7;
        double _t30 = _t8 * _t8 + _t9 * _t9;
        double _t32 = _t10 * _t10 + _t11 * _t11;
        double _t42 = _t0 * _t6 + _t15 + (_t1 * _t7 - _t15);
        double _t43 = _t2 * _t8 + _t17 + (_t3 * _t9 - _t17);
        double _t44 = _t4 * _t10 + _t19 + (_t5 * _t11 - _t19);
        return ((_t42 >= 0.0) && ((_t42 <= _t28) && (_t45 * _t45 <= radiusSquared * _t28))) || (((_t43 >= 0.0) && ((_t43 <= _t30) && (_t46 * _t46 <= radiusSquared * _t30))) || ((_t44 >= 0.0) && ((_t44 <= _t32) && (_t47 * _t47 <= radiusSquared * _t32))));
    }

    /**
     * Test whether the circle with the given center and the given square radius intersects the
     * triangle with the three given vertices.
     * <p>
     * The vertices of the triangle must be specified in counter-clockwise order - the stage that
     * detects a circle center lying inside the triangle relies on that winding. The radius is
     * passed already squared and every stage compares squared quantities, so no square root is
     * taken. A circle that only touches a vertex or an edge counts as intersecting.
     * <p>
     * Reference: <a href="http://www.phatcode.net/articles.php?id=459">http://www.phatcode.net/</a>
     * <p>
     * Valid input: {@code radiusSquared} must not be negative; {@code (v0X, v0Y)},
     * {@code (v1X, v1Y)} and {@code (v2X, v2Y)} must be in counter-clockwise order.
     *
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square radius of the circle
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @return <code>true</code> iff the circle intersects the triangle; <code>false</code>
     *        otherwise
     */
    public static boolean testCircleTriangle(double centerX, double centerY, double radiusSquared, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        if (org.joml2.internal.FmaSwitch.ON) return testCircleTriangle_fma(centerX, centerY, radiusSquared, v0X, v0Y, v1X, v1Y, v2X, v2Y);
        return testCircleTriangle_mulAdd(centerX, centerY, radiusSquared, v0X, v0Y, v1X, v1Y, v2X, v2Y);
    }

    /** {@code testCircleTriangle} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testCircleTriangle_fma(double centerX, double centerY, double radiusSquared, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        double _t0 = centerX - v0X;
        double _t1 = centerY - v0Y;
        double _t2 = centerX - v1X;
        double _t3 = centerY - v1Y;
        double _t4 = centerX - v2X;
        double _t5 = centerY - v2Y;
        double _t6 = v1X - v0X;
        double _t7 = v1Y - v0Y;
        double _t8 = v2X - v1X;
        double _t9 = v2Y - v1Y;
        double _t10 = v0X - v2X;
        double _t11 = v0Y - v2Y;
        double _t21 = -(_t0 * _t7);
        double _t22 = -(_t2 * _t9);
        double _t23 = -(_t4 * _t11);
        double _t45 = java.lang.Math.fma(_t1, _t6, _t21) - java.lang.Math.fma(_t0, _t7, _t21);
        double _t46 = java.lang.Math.fma(_t3, _t8, _t22) - java.lang.Math.fma(_t2, _t9, _t22);
        double _t47 = java.lang.Math.fma(_t5, _t10, _t23) - java.lang.Math.fma(_t4, _t11, _t23);
        return (java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, -radiusSquared)) <= 0.0) || ((java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, -radiusSquared)) <= 0.0) || ((java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, -radiusSquared)) <= 0.0) || (((_t45 >= 0.0) && ((_t46 >= 0.0) && (_t47 >= 0.0))) || (testCircleTriangle_s69c80506_tail_fma(_t45, radiusSquared, _t46, _t47, _t1, _t7, _t3, _t9, _t5, _t11, _t6, _t8, _t10, _t0, _t2, _t4)))));
    }

    /** {@code testCircleTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testCircleTriangle_mulAdd(double centerX, double centerY, double radiusSquared, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        double _t0 = centerX - v0X;
        double _t1 = centerY - v0Y;
        double _t2 = centerX - v1X;
        double _t3 = centerY - v1Y;
        double _t4 = centerX - v2X;
        double _t5 = centerY - v2Y;
        double _t6 = v1X - v0X;
        double _t7 = v1Y - v0Y;
        double _t8 = v2X - v1X;
        double _t9 = v2Y - v1Y;
        double _t10 = v0X - v2X;
        double _t11 = v0Y - v2Y;
        double _t21 = -(_t0 * _t7);
        double _t22 = -(_t2 * _t9);
        double _t23 = -(_t4 * _t11);
        double _t45 = _t1 * _t6 + _t21 - (_t0 * _t7 + _t21);
        double _t46 = _t3 * _t8 + _t22 - (_t2 * _t9 + _t22);
        double _t47 = _t5 * _t10 + _t23 - (_t4 * _t11 + _t23);
        return (_t0 * _t0 + (_t1 * _t1 - radiusSquared) <= 0.0) || ((_t2 * _t2 + (_t3 * _t3 - radiusSquared) <= 0.0) || ((_t4 * _t4 + (_t5 * _t5 - radiusSquared) <= 0.0) || (((_t45 >= 0.0) && ((_t46 >= 0.0) && (_t47 >= 0.0))) || (testCircleTriangle_s69c80506_tail_mulAdd(_t45, radiusSquared, _t46, _t47, _t1, _t7, _t3, _t9, _t5, _t11, _t6, _t8, _t10, _t0, _t2, _t4)))));
    }

    /**
     * Test whether the circle with the given center and the given square radius intersects the
     * triangle with the three given vertices.
     * <p>
     * The vertices of the triangle must be specified in counter-clockwise order - the stage that
     * detects a circle center lying inside the triangle relies on that winding. The radius is
     * passed already squared and every stage compares squared quantities, so no square root is
     * taken. A circle that only touches a vertex or an edge counts as intersecting.
     * <p>
     * Reference: <a href="http://www.phatcode.net/articles.php?id=459">http://www.phatcode.net/</a>
     * <p>
     * Valid input: {@code radiusSquared} must not be negative; {@code v0}, {@code v1} and
     * {@code v2} must be in counter-clockwise order.
     *
     * @param center the circle's center
     * @param radiusSquared the square radius of the circle
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @return <code>true</code> iff the circle intersects the triangle; <code>false</code>
     *        otherwise
     */
    public static boolean testCircleTriangle(Double2R center, double radiusSquared, Double2R v0, Double2R v1, Double2R v2) {
        double[] centerData = ((Double2Impl) center).data;
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        return testCircleTriangle(centerData[0], centerData[1], radiusSquared, v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1]);
    }

    /**
     * Test whether the line with the general line equation <i>a*x + b*y + c = 0</i> intersects the
     * circle with the given center and the given radius.
     * <p>
     * The test compares the signed distance from the circle's center to the line against
     * <code>-radius</code> and <code>+radius</code>, both inclusive, so a line that only touches
     * the circle counts as intersecting. The line coefficients need not be normalized, since that
     * distance is divided by the length of <code>(a, b)</code>, but <code>a</code> and
     * <code>b</code> must not both be zero. The radius is expected to be non-negative and its
     * magnitude is never taken: with a negative <code>radius</code> the two comparisons cannot both
     * hold, so no intersection is ever reported.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @return <code>true</code> iff the line intersects or touches the circle
     */
    public static boolean testLineCircle(double a, double b, double c, double centerX, double centerY, double radius) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t5 = java.lang.Math.fma(a, centerX, java.lang.Math.fma(b, centerY, c)) * (1.0 / Math.sqrt(java.lang.Math.fma(a, a, b * b)));
            if (!(-radius <= _t5)) return false;
            return _t5 <= radius;
        } else {
            double _t5 = (a * centerX + (b * centerY + c)) * (1.0 / Math.sqrt(a * a + b * b));
            if (!(-radius <= _t5)) return false;
            return _t5 <= radius;
        }
    }

    /**
     * Test whether the line with the general line equation <i>a*x + b*y + c = 0</i> intersects the
     * circle with the given center and the given radius.
     * <p>
     * The test compares the signed distance from the circle's center to the line against
     * <code>-radius</code> and <code>+radius</code>, both inclusive, so a line that only touches
     * the circle counts as intersecting. The line coefficients need not be normalized, since that
     * distance is divided by the length of <code>(a, b)</code>, but <code>a</code> and
     * <code>b</code> must not both be zero. The radius is expected to be non-negative and its
     * magnitude is never taken: with a negative <code>radius</code> the two comparisons cannot both
     * hold, so no intersection is ever reported.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the line equation
     * @param b the y factor in the line equation
     * @param c the constant in the line equation
     * @param center the circle's center
     * @param radius the radius of the circle
     * @return <code>true</code> iff the line intersects or touches the circle
     */
    public static boolean testLineCircle(double a, double b, double c, Double2R center, double radius) {
        double[] centerData = ((Double2Impl) center).data;
        return testLineCircle(a, b, c, centerData[0], centerData[1], radius);
    }

    /**
     * Test whether the line segment with the given two end points intersects the given sphere with
     * the given center and square radius.
     * <p>
     * The segment's parameter is clamped to <code>[0, 1]</code>, so the square distance from the
     * sphere's center to the closest point on the segment - not on the infinite line through it -
     * is what gets compared against {@code radiusSquared}. The comparison is inclusive, so a
     * segment lying entirely inside the sphere counts as intersecting, as does one that only
     * touches the sphere's surface. The radius is supplied already squared. A segment whose two end
     * points coincide is the point they share.
     * <p>
     * Reference: <a
     * href="http://paulbourke.net/geometry/circlesphere/index.html#linesphere">http://paulbourke.net/</a>
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p0Z the z coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param p1Z the z coordinate of the line segment's second end point
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the line segment intersects the sphere
     */
    public static boolean testLineSegmentSphere(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double centerX, double centerY, double centerZ, double radiusSquared) {
        if (!org.joml2.internal.FmaSwitch.ON) return testLineSegmentSphere_mulAdd(p0X, p0Y, p0Z, p1X, p1Y, p1Z, centerX, centerY, centerZ, radiusSquared);
        double _t0 = p1Z - p0Z;
        double _t1 = centerZ - p0Z;
        double _t2 = centerX - p0X;
        double _t3 = p1X - p0X;
        double _t4 = centerY - p0Y;
        double _t5 = p1Y - p0Y;
        double _t6 = centerZ - p1Z;
        double _t7 = centerX - p1X;
        double _t8 = centerY - p1Y;
        double _t15 = java.lang.Math.fma(_t1, _t0, java.lang.Math.fma(_t2, _t3, _t4 * _t5));
        double _t16 = java.lang.Math.fma(_t6, _t0, java.lang.Math.fma(_t7, _t3, _t8 * _t5));
        double _t27, _t34, _t35, _t36;
        if (_t15 <= -_t16) {
            _t27 = Math.max(0.0, _t15) / Math.max(java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t3, _t3, _t5 * _t5)), 4.9E-324);
            _t34 = _t0 * _t27 - _t1;
            _t35 = _t3 * _t27 - _t2;
            _t36 = _t5 * _t27 - _t4;
        } else {
            _t27 = Math.min(0.0, _t16) / Math.max(java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t3, _t3, _t5 * _t5)), 4.9E-324);
            _t34 = _t0 * _t27 - _t6;
            _t35 = _t3 * _t27 - _t7;
            _t36 = _t5 * _t27 - _t8;
        }
        return java.lang.Math.fma(_t34, _t34, java.lang.Math.fma(_t35, _t35, _t36 * _t36)) <= radiusSquared;
    }

    /** {@code testLineSegmentSphere} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testLineSegmentSphere_mulAdd(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double centerX, double centerY, double centerZ, double radiusSquared) {
        double _t0 = p1Z - p0Z;
        double _t1 = centerZ - p0Z;
        double _t2 = centerX - p0X;
        double _t3 = p1X - p0X;
        double _t4 = centerY - p0Y;
        double _t5 = p1Y - p0Y;
        double _t6 = centerZ - p1Z;
        double _t7 = centerX - p1X;
        double _t8 = centerY - p1Y;
        double _t15 = _t1 * _t0 + (_t2 * _t3 + _t4 * _t5);
        double _t16 = _t6 * _t0 + (_t7 * _t3 + _t8 * _t5);
        double _t27, _t34, _t35, _t36;
        if (_t15 <= -_t16) {
            _t27 = Math.max(0.0, _t15) / Math.max(_t0 * _t0 + (_t3 * _t3 + _t5 * _t5), 4.9E-324);
            _t34 = _t0 * _t27 - _t1;
            _t35 = _t3 * _t27 - _t2;
            _t36 = _t5 * _t27 - _t4;
        } else {
            _t27 = Math.min(0.0, _t16) / Math.max(_t0 * _t0 + (_t3 * _t3 + _t5 * _t5), 4.9E-324);
            _t34 = _t0 * _t27 - _t6;
            _t35 = _t3 * _t27 - _t7;
            _t36 = _t5 * _t27 - _t8;
        }
        return _t34 * _t34 + (_t35 * _t35 + _t36 * _t36) <= radiusSquared;
    }

    /**
     * Test whether the line segment with the given two end points intersects the given sphere with
     * the given center and square radius.
     * <p>
     * The segment's parameter is clamped to <code>[0, 1]</code>, so the square distance from the
     * sphere's center to the closest point on the segment - not on the infinite line through it -
     * is what gets compared against {@code radiusSquared}. The comparison is inclusive, so a
     * segment lying entirely inside the sphere counts as intersecting, as does one that only
     * touches the sphere's surface. The radius is supplied already squared. A segment whose two end
     * points coincide is the point they share.
     * <p>
     * Reference: <a
     * href="http://paulbourke.net/geometry/circlesphere/index.html#linesphere">http://paulbourke.net/</a>
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the line segment intersects the sphere
     */
    public static boolean testLineSegmentSphere(Double3R p0, Double3R p1, Double3R center, double radiusSquared) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] centerData = ((Double3Impl) center).data;
        return testLineSegmentSphere(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /** Private tail of {@code testLineSegmentTriangle}; reached only through it. */
    private static boolean testLineSegmentTriangle_s975dbe7_tail_fma(double _t0, double _t24, double _t5, double _t25, double _t8, double _t26, double _t9, double _t10, double _t11, double _t7, double _t27, double _t1, double _t28, double _t3, double _t29, double epsilon, double _t6, double _t4, double _t2) {
        double _t38 = java.lang.Math.fma(_t0, _t24, java.lang.Math.fma(_t5, _t25, _t8 * _t26));
        double _t38_inv = 1.0 / _t38;
        double _t39 = java.lang.Math.fma(_t9, _t24, java.lang.Math.fma(_t10, _t25, _t11 * _t26));
        double _t40 = java.lang.Math.fma(_t7, _t27, java.lang.Math.fma(_t1, _t28, _t3 * _t29));
        double _t43 = _t39 * _t38_inv;
        double _t52 = Math.abs(_t38) >= epsilon ? _t43 >= 0.0 ? _t43 <= 1.0 ? _t40 * _t38_inv >= 0.0 ? (_t39 + _t40) * _t38_inv <= 1.0 ? java.lang.Math.fma(_t6, _t27, java.lang.Math.fma(_t4, _t28, _t2 * _t29)) * _t38_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
        if (!(_t52 >= 0.0)) return false;
        return _t52 <= 1.0;
    }

    /** Private tail of {@code testLineSegmentTriangle}; reached only through it. */
    private static boolean testLineSegmentTriangle_s975dbe7_tail_mulAdd(double _t0, double _t24, double _t5, double _t25, double _t8, double _t26, double _t9, double _t10, double _t11, double _t7, double _t27, double _t1, double _t28, double _t3, double _t29, double epsilon, double _t6, double _t4, double _t2) {
        double _t38 = _t0 * _t24 + (_t5 * _t25 + _t8 * _t26);
        double _t38_inv = 1.0 / _t38;
        double _t39 = _t9 * _t24 + (_t10 * _t25 + _t11 * _t26);
        double _t40 = _t7 * _t27 + (_t1 * _t28 + _t3 * _t29);
        double _t43 = _t39 * _t38_inv;
        double _t52 = Math.abs(_t38) >= epsilon ? _t43 >= 0.0 ? _t43 <= 1.0 ? _t40 * _t38_inv >= 0.0 ? (_t39 + _t40) * _t38_inv <= 1.0 ? (_t6 * _t27 + (_t4 * _t28 + _t2 * _t29)) * _t38_inv : -1.0 : -1.0 : -1.0 : -1.0 : -1.0;
        if (!(_t52 >= 0.0)) return false;
        return _t52 <= 1.0;
    }

    /**
     * Test whether the line segment with the given two end points intersects the triangle
     * consisting of the three given vertices, regardless of the winding order of the triangle or
     * the direction of the line segment between its two end points.
     * <p>
     * The bounds are inclusive: an intersection exactly at an end point of the segment, or on an
     * edge or at a vertex of the triangle, counts as a hit.
     * <p>
     * The intersection is rejected when the absolute value of the Moller-Trumbore determinant falls
     * below {@code epsilon}, which is the case for a segment that is (nearly) parallel to the
     * triangle's plane; a segment lying in that plane is therefore never reported. That determinant
     * scales with the length of the segment and with the size of the triangle, so {@code epsilon}
     * is not a scale-free threshold.
     * <p>
     * Reference: <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage
     * Ray/Triangle Intersection</a>
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param p0X the x coordinate of the line segment's first end point
     * @param p0Y the y coordinate of the line segment's first end point
     * @param p0Z the z coordinate of the line segment's first end point
     * @param p1X the x coordinate of the line segment's second end point
     * @param p1Y the y coordinate of the line segment's second end point
     * @param p1Z the z coordinate of the line segment's second end point
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param epsilon a small epsilon when testing line segments that are almost parallel to the
     *        triangle
     * @return <code>true</code> iff the line segment intersects the triangle
     */
    public static boolean testLineSegmentTriangle(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return testLineSegmentTriangle_mulAdd(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1Z - v0Z;
        double _t1 = p1X - p0X;
        double _t2 = v2Y - v0Y;
        double _t3 = p1Y - p0Y;
        double _t4 = v2X - v0X;
        double _t5 = v1X - v0X;
        double _t6 = v2Z - v0Z;
        double _t7 = p1Z - p0Z;
        double _t8 = v1Y - v0Y;
        double _t9 = p0Z - v0Z;
        double _t10 = p0X - v0X;
        double _t11 = p0Y - v0Y;
        return testLineSegmentTriangle_s975dbe7_tail_fma(_t0, java.lang.Math.fma(_t1, _t2, -(_t3 * _t4)), _t5, java.lang.Math.fma(_t3, _t6, -(_t7 * _t2)), _t8, java.lang.Math.fma(_t7, _t4, -(_t1 * _t6)), _t9, _t10, _t11, _t7, java.lang.Math.fma(_t10, _t8, -(_t11 * _t5)), _t1, java.lang.Math.fma(_t11, _t0, -(_t9 * _t8)), _t3, java.lang.Math.fma(_t9, _t5, -(_t10 * _t0)), epsilon, _t6, _t4, _t2);
    }

    /** {@code testLineSegmentTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testLineSegmentTriangle_mulAdd(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1Z - v0Z;
        double _t1 = p1X - p0X;
        double _t2 = v2Y - v0Y;
        double _t3 = p1Y - p0Y;
        double _t4 = v2X - v0X;
        double _t5 = v1X - v0X;
        double _t6 = v2Z - v0Z;
        double _t7 = p1Z - p0Z;
        double _t8 = v1Y - v0Y;
        double _t9 = p0Z - v0Z;
        double _t10 = p0X - v0X;
        double _t11 = p0Y - v0Y;
        return testLineSegmentTriangle_s975dbe7_tail_mulAdd(_t0, _t1 * _t2 - _t3 * _t4, _t5, _t3 * _t6 - _t7 * _t2, _t8, _t7 * _t4 - _t1 * _t6, _t9, _t10, _t11, _t7, _t10 * _t8 - _t11 * _t5, _t1, _t11 * _t0 - _t9 * _t8, _t3, _t9 * _t5 - _t10 * _t0, epsilon, _t6, _t4, _t2);
    }

    /**
     * Test whether the line segment with the given two end points intersects the triangle
     * consisting of the three given vertices, regardless of the winding order of the triangle or
     * the direction of the line segment between its two end points.
     * <p>
     * The bounds are inclusive: an intersection exactly at an end point of the segment, or on an
     * edge or at a vertex of the triangle, counts as a hit.
     * <p>
     * The intersection is rejected when the absolute value of the Moller-Trumbore determinant falls
     * below {@code epsilon}, which is the case for a segment that is (nearly) parallel to the
     * triangle's plane; a segment lying in that plane is therefore never reported. That determinant
     * scales with the length of the segment and with the size of the triangle, so {@code epsilon}
     * is not a scale-free threshold.
     * <p>
     * Reference: <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage
     * Ray/Triangle Intersection</a>
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param p0 the line segment's first end point
     * @param p1 the line segment's second end point
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param epsilon a small epsilon when testing line segments that are almost parallel to the
     *        triangle
     * @return <code>true</code> iff the line segment intersects the triangle
     */
    public static boolean testLineSegmentTriangle(Double3R p0, Double3R p1, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testLineSegmentTriangle(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the moving axis-aligned box with corners <code>minA</code> and
     * <code>maxA</code>, translated by <code>velocity</code> over the step <i>t</i> in
     * <code>[0, 1]</code>, intersects the static axis-aligned box with corners <code>minB</code>
     * and <code>maxB</code>.
     * <p>
     * This is the slab test of the relative-motion ray against the Minkowski-expanded box and
     * follows the conventions of {@code testRayAabb}: the entry/exit comparison is strict, so a
     * sweep that only grazes - one whose entry and exit instant coincide - is not counted, while
     * contact lasting over a range of <i>t</i> is. An axis along which <code>velocity</code> is
     * zero and the boxes exactly abut yields the NaN that the slab clamping is written to tolerate,
     * and that axis is then dropped from the test. Boxes that already overlap at <i>t</i> = 0 are
     * reported as intersecting.
     * <p>
     * Valid input: {@code (minAX, minAY, minAZ)} must not exceed {@code (maxAX, maxAY, maxAZ)} in
     * any component; {@code (minBX, minBY, minBZ)} must not exceed {@code (maxBX, maxBY, maxBZ)} in
     * any component.
     *
     * @param minAX the x coordinate of the minimum corner of the moving axis-aligned box
     * @param minAY the y coordinate of the minimum corner of the moving axis-aligned box
     * @param minAZ the z coordinate of the minimum corner of the moving axis-aligned box
     * @param maxAX the x coordinate of the maximum corner of the moving axis-aligned box
     * @param maxAY the y coordinate of the maximum corner of the moving axis-aligned box
     * @param maxAZ the z coordinate of the maximum corner of the moving axis-aligned box
     * @param velocityX the x coordinate of the translation applied to the moving box over the step
     * @param velocityY the y coordinate of the translation applied to the moving box over the step
     * @param velocityZ the z coordinate of the translation applied to the moving box over the step
     * @param minBX the x coordinate of the minimum corner of the static axis-aligned box
     * @param minBY the y coordinate of the minimum corner of the static axis-aligned box
     * @param minBZ the z coordinate of the minimum corner of the static axis-aligned box
     * @param maxBX the x coordinate of the maximum corner of the static axis-aligned box
     * @param maxBY the y coordinate of the maximum corner of the static axis-aligned box
     * @param maxBZ the z coordinate of the maximum corner of the static axis-aligned box
     * @return <code>true</code> iff the moving box meets the static box at some <i>t</i> in
     *        <code>[0, 1]</code>
     */
    public static boolean testMovingAabbAabb(double minAX, double minAY, double minAZ, double maxAX, double maxAY, double maxAZ, double velocityX, double velocityY, double velocityZ, double minBX, double minBY, double minBZ, double maxBX, double maxBY, double maxBZ) {
        double _rcp0 = 1.0 / velocityX;
        double _rcp1 = 1.0 / velocityY;
        double _rcp2 = 1.0 / velocityZ;
        double _t9 = (minBX - maxAX) * _rcp0;
        double _t10 = (maxBX - minAX) * _rcp0;
        double _t11 = (minBY - maxAY) * _rcp1;
        double _t12 = (maxBY - minAY) * _rcp1;
        double _t13 = (minBZ - maxAZ) * _rcp2;
        double _t14 = (maxBZ - minAZ) * _rcp2;
        double _t15, _t18;
        if (_rcp0 >= 0.0) {
            _t15 = _t9;
            _t18 = _t10;
        } else {
            _t15 = _t10;
            _t18 = _t9;
        }
        double _t16, _t19;
        if (_rcp1 >= 0.0) {
            _t16 = _t11;
            _t19 = _t12;
        } else {
            _t16 = _t12;
            _t19 = _t11;
        }
        double _t17, _t20;
        if (_rcp2 >= 0.0) {
            _t17 = _t13;
            _t20 = _t14;
        } else {
            _t17 = _t14;
            _t20 = _t13;
        }
        double _t23 = _t15 < _t16 ? _t16 : _t15 != _t15 ? _t16 : _t15;
        double _t24 = _t18 > _t19 ? _t19 : _t18 != _t18 ? _t19 : _t18;
        double _t27 = _t23 < _t17 ? _t17 : _t23 != _t23 ? _t17 : _t23;
        double _t28 = _t24 > _t20 ? _t20 : _t24 != _t24 ? _t20 : _t24;
        if (_t27 >= _t28) return false;
        if (_t28 < 0.0) return false;
        return !(_t27 > 1.0);
    }

    /**
     * Test whether the moving axis-aligned box with corners <code>minA</code> and
     * <code>maxA</code>, translated by <code>velocity</code> over the step <i>t</i> in
     * <code>[0, 1]</code>, intersects the static axis-aligned box with corners <code>minB</code>
     * and <code>maxB</code>.
     * <p>
     * This is the slab test of the relative-motion ray against the Minkowski-expanded box and
     * follows the conventions of {@code testRayAabb}: the entry/exit comparison is strict, so a
     * sweep that only grazes - one whose entry and exit instant coincide - is not counted, while
     * contact lasting over a range of <i>t</i> is. An axis along which <code>velocity</code> is
     * zero and the boxes exactly abut yields the NaN that the slab clamping is written to tolerate,
     * and that axis is then dropped from the test. Boxes that already overlap at <i>t</i> = 0 are
     * reported as intersecting.
     * <p>
     * Valid input: {@code minA} must not exceed {@code maxA} in any component; {@code minB} must
     * not exceed {@code maxB} in any component.
     *
     * @param minA the minimum corner of the moving axis-aligned box
     * @param maxA the maximum corner of the moving axis-aligned box
     * @param velocity the translation applied to the moving box over the step
     * @param minB the minimum corner of the static axis-aligned box
     * @param maxB the maximum corner of the static axis-aligned box
     * @return <code>true</code> iff the moving box meets the static box at some <i>t</i> in
     *        <code>[0, 1]</code>
     */
    public static boolean testMovingAabbAabb(Double3R minA, Double3R maxA, Double3R velocity, Double3R minB, Double3R maxB) {
        double[] minAData = ((Double3Impl) minA).data;
        double[] maxAData = ((Double3Impl) maxA).data;
        double[] velocityData = ((Double3Impl) velocity).data;
        double[] minBData = ((Double3Impl) minB).data;
        double[] maxBData = ((Double3Impl) maxB).data;
        return testMovingAabbAabb(minAData[0], minAData[1], minAData[2], maxAData[0], maxAData[1], maxAData[2], velocityData[0], velocityData[1], velocityData[2], minBData[0], minBData[1], minBData[2], maxBData[0], maxBData[1], maxBData[2]);
    }

    /**
     * Test whether the circle with the given center <code>a</code> and radius <code>aR</code>,
     * whose center travels the distance vector <code>ma</code>, intersects the static circle with
     * the given center <code>b</code> and radius <code>bR</code>.
     * <p>
     * The whole move is considered, that is the moving circle's center travels from <code>a</code>
     * to <code>a + ma</code>, and touching counts as an intersection at both ends of the test:
     * circles that already touch or overlap before the move report an intersection whatever the
     * direction of <code>ma</code>, and so does a contact reached exactly at the end of the move. A
     * zero-length <code>ma</code> therefore degenerates into the plain circle-circle overlap test.
     * <p>
     * Note that the case of two moving circles can always be reduced to this case by expressing the
     * moved distance of one of the circles relative to the other.
     * <p>
     * Reference: <a
     * href="https://www.gamasutra.com/view/feature/131424/pool_hall_lessons_fast_accurate_.php?page=2">https://www.gamasutra.com</a>
     * <p>
     * Valid input: {@code aR} must not be negative; {@code bR} must not be negative.
     *
     * @param aX the x coordinate of the moving circle's center
     * @param aY the y coordinate of the moving circle's center
     * @param maX the x coordinate of the distance vector the moving circle travels
     * @param maY the y coordinate of the distance vector the moving circle travels
     * @param aR the radius of the moving circle
     * @param bX the x coordinate of the static circle's center
     * @param bY the y coordinate of the static circle's center
     * @param bR the radius of the static circle
     * @return <code>true</code> iff the moving circle touches or overlaps the static circle at some
     *        point of its move
     */
    public static boolean testMovingCircleCircle(double aX, double aY, double maX, double maY, double aR, double bX, double bY, double bR) {
        if (!org.joml2.internal.FmaSwitch.ON) return testMovingCircleCircle_mulAdd(aX, aY, maX, maY, aR, bX, bY, bR);
        double _t0 = aX - bX;
        double _t1 = aY - bY;
        double _t2 = aR + bR;
        double _t4 = bX - aX;
        double _t5 = bY - aY;
        double _t8 = Math.sqrt(java.lang.Math.fma(maX, maX, maY * maY));
        double _t9 = 1.0 / _t8;
        double _t10 = maX * _t9;
        double _t11 = maY * _t9;
        double _t12 = _t5 * _t11;
        double _t15 = -(_t4 * _t11);
        double _t17 = Math.sqrt(java.lang.Math.fma(_t0, _t0, _t1 * _t1)) - _t2;
        double _t20 = java.lang.Math.fma(_t5, _t10, _t15) - java.lang.Math.fma(_t4, _t11, _t15);
        double _t22 = -_t20 * _t20;
        double _t25 = java.lang.Math.fma(_t2, _t2, _t22) - java.lang.Math.fma(_t20, _t20, _t22);
        if (_t17 <= 0.0) return true;
        return !(_t8 < _t17) && (!(java.lang.Math.fma(_t4, _t10, _t12) + java.lang.Math.fma(_t5, _t11, -_t12) <= 0.0) && (!(_t25 < 0.0) && (!(_t8 < java.lang.Math.fma(_t4, _t10, java.lang.Math.fma(_t5, _t11, -Math.sqrt(_t25)))))));
    }

    /** {@code testMovingCircleCircle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testMovingCircleCircle_mulAdd(double aX, double aY, double maX, double maY, double aR, double bX, double bY, double bR) {
        double _t0 = aX - bX;
        double _t1 = aY - bY;
        double _t2 = aR + bR;
        double _t4 = bX - aX;
        double _t5 = bY - aY;
        double _t8 = Math.sqrt(maX * maX + maY * maY);
        double _t9 = 1.0 / _t8;
        double _t10 = maX * _t9;
        double _t11 = maY * _t9;
        double _t12 = _t5 * _t11;
        double _t15 = -(_t4 * _t11);
        double _t17 = Math.sqrt(_t0 * _t0 + _t1 * _t1) - _t2;
        double _t20 = _t5 * _t10 + _t15 - (_t4 * _t11 + _t15);
        double _t22 = -_t20 * _t20;
        double _t25 = _t2 * _t2 + _t22 - (_t20 * _t20 + _t22);
        if (_t17 <= 0.0) return true;
        return !(_t8 < _t17) && (!(_t4 * _t10 + _t12 + (_t5 * _t11 - _t12) <= 0.0) && (!(_t25 < 0.0) && (!(_t8 < _t4 * _t10 + (_t5 * _t11 - Math.sqrt(_t25))))));
    }

    /**
     * Test whether the circle with the given center <code>a</code> and radius <code>aR</code>,
     * whose center travels the distance vector <code>ma</code>, intersects the static circle with
     * the given center <code>b</code> and radius <code>bR</code>.
     * <p>
     * The whole move is considered, that is the moving circle's center travels from <code>a</code>
     * to <code>a + ma</code>, and touching counts as an intersection at both ends of the test:
     * circles that already touch or overlap before the move report an intersection whatever the
     * direction of <code>ma</code>, and so does a contact reached exactly at the end of the move. A
     * zero-length <code>ma</code> therefore degenerates into the plain circle-circle overlap test.
     * <p>
     * Note that the case of two moving circles can always be reduced to this case by expressing the
     * moved distance of one of the circles relative to the other.
     * <p>
     * Reference: <a
     * href="https://www.gamasutra.com/view/feature/131424/pool_hall_lessons_fast_accurate_.php?page=2">https://www.gamasutra.com</a>
     * <p>
     * Valid input: {@code aR} must not be negative; {@code bR} must not be negative.
     *
     * @param a the moving circle's center
     * @param ma the distance vector the moving circle travels
     * @param aR the radius of the moving circle
     * @param b the static circle's center
     * @param bR the radius of the static circle
     * @return <code>true</code> iff the moving circle touches or overlaps the static circle at some
     *        point of its move
     */
    public static boolean testMovingCircleCircle(Double2R a, Double2R ma, double aR, Double2R b, double bR) {
        double[] aData = ((Double2Impl) a).data;
        double[] maData = ((Double2Impl) ma).data;
        double[] bData = ((Double2Impl) b).data;
        return testMovingCircleCircle(aData[0], aData[1], maData[0], maData[1], aR, bData[0], bData[1], bR);
    }

    /**
     * Test whether two oriented boxes, given via their center position, orientation and half-size,
     * intersect.
     * <p>
     * The orientation of a box is given as three unit vectors spanning the local orthonormal basis
     * of the box. They must be normalized and mutually orthogonal: the kernel projects onto them
     * with plain dot products and never normalizes. The size is given as the half-size along each
     * of those unit vectors.
     * <p>
     * The test is the Separating Axis Theorem over all fifteen candidate axes - the three face
     * normals of each box plus the nine cross products of their edge directions - and it is
     * inclusive, so boxes that merely touch count as intersecting. A small epsilon is added to the
     * absolute terms of the relative rotation so that a pair of (near) parallel edges cannot
     * degenerate the cross-product axes. That epsilon only widens the projected radii, which makes
     * the test conservative: boxes separated by a hair can still be reported as intersecting, but a
     * real overlap is never missed.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 4.4.1 "OBB-OBB Intersection"
     * <p>
     * Valid input: {@code (b0uXX, b0uXY, b0uXZ)}, {@code (b0uYX, b0uYY, b0uYZ)} and
     * {@code (b0uZX, b0uZY, b0uZZ)} must be orthonormal; each component of
     * {@code (b0hsX, b0hsY, b0hsZ)} must not be negative; {@code (b1uXX, b1uXY, b1uXZ)},
     * {@code (b1uYX, b1uYY, b1uYZ)} and {@code (b1uZX, b1uZY, b1uZZ)} must be orthonormal; each
     * component of {@code (b1hsX, b1hsY, b1hsZ)} must not be negative.
     *
     * @param b0cX the x coordinate of the center of the first box
     * @param b0cY the y coordinate of the center of the first box
     * @param b0cZ the z coordinate of the center of the first box
     * @param b0uXX the x coordinate of the local X unit vector of the first box
     * @param b0uXY the y coordinate of the local X unit vector of the first box
     * @param b0uXZ the z coordinate of the local X unit vector of the first box
     * @param b0uYX the x coordinate of the local Y unit vector of the first box
     * @param b0uYY the y coordinate of the local Y unit vector of the first box
     * @param b0uYZ the z coordinate of the local Y unit vector of the first box
     * @param b0uZX the x coordinate of the local Z unit vector of the first box
     * @param b0uZY the y coordinate of the local Z unit vector of the first box
     * @param b0uZZ the z coordinate of the local Z unit vector of the first box
     * @param b0hsX the x coordinate of the half-size of the first box
     * @param b0hsY the y coordinate of the half-size of the first box
     * @param b0hsZ the z coordinate of the half-size of the first box
     * @param b1cX the x coordinate of the center of the second box
     * @param b1cY the y coordinate of the center of the second box
     * @param b1cZ the z coordinate of the center of the second box
     * @param b1uXX the x coordinate of the local X unit vector of the second box
     * @param b1uXY the y coordinate of the local X unit vector of the second box
     * @param b1uXZ the z coordinate of the local X unit vector of the second box
     * @param b1uYX the x coordinate of the local Y unit vector of the second box
     * @param b1uYY the y coordinate of the local Y unit vector of the second box
     * @param b1uYZ the z coordinate of the local Y unit vector of the second box
     * @param b1uZX the x coordinate of the local Z unit vector of the second box
     * @param b1uZY the y coordinate of the local Z unit vector of the second box
     * @param b1uZZ the z coordinate of the local Z unit vector of the second box
     * @param b1hsX the x coordinate of the half-size of the second box
     * @param b1hsY the y coordinate of the half-size of the second box
     * @param b1hsZ the z coordinate of the half-size of the second box
     * @return <code>true</code> iff both boxes intersect
     */
    public static boolean testObOb(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ) {
        if (org.joml2.internal.FmaSwitch.ON) return testObOb_fma(b0cX, b0cY, b0cZ, b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXX, b1uXY, b1uXZ, b1uYX, b1uYY, b1uYZ, b1uZX, b1uZY, b1uZZ, b1hsX, b1hsY, b1hsZ);
        return testObOb_mulAdd(b0cX, b0cY, b0cZ, b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXX, b1uXY, b1uXZ, b1uYX, b1uYY, b1uYZ, b1uZX, b1uZY, b1uZZ, b1hsX, b1hsY, b1hsZ);
    }

    /** {@code testObOb} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testObOb_fma(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ) {
        double _t24 = java.lang.Math.fma(b0uXZ, b1uXZ, java.lang.Math.fma(b0uXX, b1uXX, b0uXY * b1uXY));
        double _t25 = java.lang.Math.fma(b0uXZ, b1uYZ, java.lang.Math.fma(b0uXX, b1uYX, b0uXY * b1uYY));
        double _t26 = java.lang.Math.fma(b0uXZ, b1uZZ, java.lang.Math.fma(b0uXX, b1uZX, b0uXY * b1uZY));
        double _t27 = java.lang.Math.fma(b0uYZ, b1uXZ, java.lang.Math.fma(b0uYX, b1uXX, b0uYY * b1uXY));
        double _t28 = java.lang.Math.fma(b0uYZ, b1uYZ, java.lang.Math.fma(b0uYX, b1uYX, b0uYY * b1uYY));
        double _t29 = java.lang.Math.fma(b0uYZ, b1uZZ, java.lang.Math.fma(b0uYX, b1uZX, b0uYY * b1uZY));
        return testObOb_sd3ff9cee_1_fma(b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, b1cZ - b0cZ, b1cX - b0cX, b1cY - b0cY, _t24, _t25, _t26, _t27, _t28, _t29, java.lang.Math.fma(b0uZZ, b1uXZ, java.lang.Math.fma(b0uZX, b1uXX, b0uZY * b1uXY)), java.lang.Math.fma(b0uZZ, b1uYZ, java.lang.Math.fma(b0uZX, b1uYX, b0uZY * b1uYY)), java.lang.Math.fma(b0uZZ, b1uZZ, java.lang.Math.fma(b0uZX, b1uZX, b0uZY * b1uZY)), Math.abs(_t24) + 1.0E-8, Math.abs(_t25) + 1.0E-8, Math.abs(_t26) + 1.0E-8, Math.abs(_t27) + 1.0E-8, Math.abs(_t28) + 1.0E-8, Math.abs(_t29) + 1.0E-8);
    }

    /** {@code testObOb} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testObOb_mulAdd(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ) {
        double _t24 = b0uXZ * b1uXZ + (b0uXX * b1uXX + b0uXY * b1uXY);
        double _t25 = b0uXZ * b1uYZ + (b0uXX * b1uYX + b0uXY * b1uYY);
        double _t26 = b0uXZ * b1uZZ + (b0uXX * b1uZX + b0uXY * b1uZY);
        double _t27 = b0uYZ * b1uXZ + (b0uYX * b1uXX + b0uYY * b1uXY);
        double _t28 = b0uYZ * b1uYZ + (b0uYX * b1uYX + b0uYY * b1uYY);
        double _t29 = b0uYZ * b1uZZ + (b0uYX * b1uZX + b0uYY * b1uZY);
        return testObOb_sd3ff9cee_1_mulAdd(b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, b1cZ - b0cZ, b1cX - b0cX, b1cY - b0cY, _t24, _t25, _t26, _t27, _t28, _t29, b0uZZ * b1uXZ + (b0uZX * b1uXX + b0uZY * b1uXY), b0uZZ * b1uYZ + (b0uZX * b1uYX + b0uZY * b1uYY), b0uZZ * b1uZZ + (b0uZX * b1uZX + b0uZY * b1uZY), Math.abs(_t24) + 1.0E-8, Math.abs(_t25) + 1.0E-8, Math.abs(_t26) + 1.0E-8, Math.abs(_t27) + 1.0E-8, Math.abs(_t28) + 1.0E-8, Math.abs(_t29) + 1.0E-8);
    }

    /** Piece 2 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_1_fma(double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t0, double _t1, double _t2, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50) {
        double _t51 = Math.abs(_t30) + 1.0E-8;
        double _t52 = Math.abs(_t31) + 1.0E-8;
        double _t53 = Math.abs(_t32) + 1.0E-8;
        double _t54 = java.lang.Math.fma(b0uXZ, _t0, java.lang.Math.fma(b0uXX, _t1, b0uXY * _t2));
        double _t55 = java.lang.Math.fma(b0uYZ, _t0, java.lang.Math.fma(b0uYX, _t1, b0uYY * _t2));
        double _t56 = java.lang.Math.fma(b0uZZ, _t0, java.lang.Math.fma(b0uZX, _t1, b0uZY * _t2));
        if (!(Math.abs(_t54) <= java.lang.Math.fma(b1hsX, _t45, java.lang.Math.fma(b1hsY, _t46, java.lang.Math.fma(b1hsZ, _t47, b0hsX))))) return false;
        if (!(Math.abs(_t55) <= java.lang.Math.fma(b1hsX, _t48, java.lang.Math.fma(b1hsY, _t49, java.lang.Math.fma(b1hsZ, _t50, b0hsY))))) return false;
        if (!(Math.abs(_t56) <= java.lang.Math.fma(b1hsX, _t51, java.lang.Math.fma(b1hsY, _t52, java.lang.Math.fma(b1hsZ, _t53, b0hsZ))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t30, _t56, java.lang.Math.fma(_t24, _t54, _t27 * _t55))) <= java.lang.Math.fma(b0hsX, _t45, java.lang.Math.fma(b0hsY, _t48, java.lang.Math.fma(b0hsZ, _t51, b1hsX))))) return false;
        return testObOb_sd3ff9cee_2_fma(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 2 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_1_mulAdd(double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t0, double _t1, double _t2, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50) {
        double _t51 = Math.abs(_t30) + 1.0E-8;
        double _t52 = Math.abs(_t31) + 1.0E-8;
        double _t53 = Math.abs(_t32) + 1.0E-8;
        double _t54 = b0uXZ * _t0 + (b0uXX * _t1 + b0uXY * _t2);
        double _t55 = b0uYZ * _t0 + (b0uYX * _t1 + b0uYY * _t2);
        double _t56 = b0uZZ * _t0 + (b0uZX * _t1 + b0uZY * _t2);
        if (!(Math.abs(_t54) <= b1hsX * _t45 + (b1hsY * _t46 + (b1hsZ * _t47 + b0hsX)))) return false;
        if (!(Math.abs(_t55) <= b1hsX * _t48 + (b1hsY * _t49 + (b1hsZ * _t50 + b0hsY)))) return false;
        if (!(Math.abs(_t56) <= b1hsX * _t51 + (b1hsY * _t52 + (b1hsZ * _t53 + b0hsZ)))) return false;
        if (!(Math.abs(_t30 * _t56 + (_t24 * _t54 + _t27 * _t55)) <= b0hsX * _t45 + (b0hsY * _t48 + (b0hsZ * _t51 + b1hsX)))) return false;
        return testObOb_sd3ff9cee_2_mulAdd(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 3 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_2_fma(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(java.lang.Math.fma(_t31, _t56, java.lang.Math.fma(_t25, _t54, _t28 * _t55))) <= java.lang.Math.fma(b0hsX, _t46, java.lang.Math.fma(b0hsY, _t49, java.lang.Math.fma(b0hsZ, _t52, b1hsY))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t32, _t56, java.lang.Math.fma(_t26, _t54, _t29 * _t55))) <= java.lang.Math.fma(b0hsX, _t47, java.lang.Math.fma(b0hsY, _t50, java.lang.Math.fma(b0hsZ, _t53, b1hsZ))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t27, _t56, -(_t55 * _t30))) <= java.lang.Math.fma(b0hsY, _t51, b0hsZ * _t48) + java.lang.Math.fma(b1hsY, _t47, b1hsZ * _t46))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t28, _t56, -(_t55 * _t31))) <= java.lang.Math.fma(b0hsY, _t52, b0hsZ * _t49) + java.lang.Math.fma(b1hsX, _t47, b1hsZ * _t45))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t29, _t56, -(_t55 * _t32))) <= java.lang.Math.fma(b0hsY, _t53, b0hsZ * _t50) + java.lang.Math.fma(b1hsX, _t46, b1hsY * _t45))) return false;
        return testObOb_sd3ff9cee_3_fma(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 3 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_2_mulAdd(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(_t31 * _t56 + (_t25 * _t54 + _t28 * _t55)) <= b0hsX * _t46 + (b0hsY * _t49 + (b0hsZ * _t52 + b1hsY)))) return false;
        if (!(Math.abs(_t32 * _t56 + (_t26 * _t54 + _t29 * _t55)) <= b0hsX * _t47 + (b0hsY * _t50 + (b0hsZ * _t53 + b1hsZ)))) return false;
        if (!(Math.abs(_t27 * _t56 - _t55 * _t30) <= b0hsY * _t51 + b0hsZ * _t48 + (b1hsY * _t47 + b1hsZ * _t46))) return false;
        if (!(Math.abs(_t28 * _t56 - _t55 * _t31) <= b0hsY * _t52 + b0hsZ * _t49 + (b1hsX * _t47 + b1hsZ * _t45))) return false;
        if (!(Math.abs(_t29 * _t56 - _t55 * _t32) <= b0hsY * _t53 + b0hsZ * _t50 + (b1hsX * _t46 + b1hsY * _t45))) return false;
        return testObOb_sd3ff9cee_3_mulAdd(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 4 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_3_fma(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(java.lang.Math.fma(_t54, _t30, -(_t24 * _t56))) <= java.lang.Math.fma(b0hsX, _t51, b0hsZ * _t45) + java.lang.Math.fma(b1hsY, _t50, b1hsZ * _t49))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t54, _t31, -(_t25 * _t56))) <= java.lang.Math.fma(b0hsX, _t52, b0hsZ * _t46) + java.lang.Math.fma(b1hsX, _t50, b1hsZ * _t48))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t54, _t32, -(_t26 * _t56))) <= java.lang.Math.fma(b0hsX, _t53, b0hsZ * _t47) + java.lang.Math.fma(b1hsX, _t49, b1hsY * _t48))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t24, _t55, -(_t54 * _t27))) <= java.lang.Math.fma(b0hsX, _t48, b0hsY * _t45) + java.lang.Math.fma(b1hsY, _t53, b1hsZ * _t52))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t25, _t55, -(_t54 * _t28))) <= java.lang.Math.fma(b0hsX, _t49, b0hsY * _t46) + java.lang.Math.fma(b1hsX, _t53, b1hsZ * _t51))) return false;
        return Math.abs(java.lang.Math.fma(_t26, _t55, -(_t54 * _t29))) <= java.lang.Math.fma(b0hsX, _t50, b0hsY * _t47) + java.lang.Math.fma(b1hsX, _t52, b1hsY * _t51);
    }

    /** Piece 4 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sd3ff9cee_3_mulAdd(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(_t54 * _t30 - _t24 * _t56) <= b0hsX * _t51 + b0hsZ * _t45 + (b1hsY * _t50 + b1hsZ * _t49))) return false;
        if (!(Math.abs(_t54 * _t31 - _t25 * _t56) <= b0hsX * _t52 + b0hsZ * _t46 + (b1hsX * _t50 + b1hsZ * _t48))) return false;
        if (!(Math.abs(_t54 * _t32 - _t26 * _t56) <= b0hsX * _t53 + b0hsZ * _t47 + (b1hsX * _t49 + b1hsY * _t48))) return false;
        if (!(Math.abs(_t24 * _t55 - _t54 * _t27) <= b0hsX * _t48 + b0hsY * _t45 + (b1hsY * _t53 + b1hsZ * _t52))) return false;
        if (!(Math.abs(_t25 * _t55 - _t54 * _t28) <= b0hsX * _t49 + b0hsY * _t46 + (b1hsX * _t53 + b1hsZ * _t51))) return false;
        return Math.abs(_t26 * _t55 - _t54 * _t29) <= b0hsX * _t50 + b0hsY * _t47 + (b1hsX * _t52 + b1hsY * _t51);
    }

    /**
     * Test whether two oriented boxes, given via their center position, orientation and half-size,
     * intersect.
     * <p>
     * The orientation of a box is given as three unit vectors spanning the local orthonormal basis
     * of the box. They must be normalized and mutually orthogonal: the kernel projects onto them
     * with plain dot products and never normalizes. The size is given as the half-size along each
     * of those unit vectors.
     * <p>
     * The test is the Separating Axis Theorem over all fifteen candidate axes - the three face
     * normals of each box plus the nine cross products of their edge directions - and it is
     * inclusive, so boxes that merely touch count as intersecting. A small epsilon is added to the
     * absolute terms of the relative rotation so that a pair of (near) parallel edges cannot
     * degenerate the cross-product axes. That epsilon only widens the projected radii, which makes
     * the test conservative: boxes separated by a hair can still be reported as intersecting, but a
     * real overlap is never missed.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 4.4.1 "OBB-OBB Intersection"
     * <p>
     * Valid input: {@code b0uX}, {@code b0uY} and {@code b0uZ} must be orthonormal; each component
     * of {@code b0hs} must not be negative; {@code b1uX}, {@code b1uY} and {@code b1uZ} must be
     * orthonormal; each component of {@code b1hs} must not be negative.
     *
     * @param b0c the center of the first box
     * @param b0uX the local X unit vector of the first box
     * @param b0uY the local Y unit vector of the first box
     * @param b0uZ the local Z unit vector of the first box
     * @param b0hs the half-size of the first box
     * @param b1c the center of the second box
     * @param b1uX the local X unit vector of the second box
     * @param b1uY the local Y unit vector of the second box
     * @param b1uZ the local Z unit vector of the second box
     * @param b1hs the half-size of the second box
     * @return <code>true</code> iff both boxes intersect
     */
    public static boolean testObOb(Double3R b0c, Double3R b0uX, Double3R b0uY, Double3R b0uZ, Double3R b0hs, Double3R b1c, Double3R b1uX, Double3R b1uY, Double3R b1uZ, Double3R b1hs) {
        double[] b0cData = ((Double3Impl) b0c).data;
        double[] b0uXData = ((Double3Impl) b0uX).data;
        double[] b0uYData = ((Double3Impl) b0uY).data;
        double[] b0uZData = ((Double3Impl) b0uZ).data;
        double[] b0hsData = ((Double3Impl) b0hs).data;
        double[] b1cData = ((Double3Impl) b1c).data;
        double[] b1uXData = ((Double3Impl) b1uX).data;
        double[] b1uYData = ((Double3Impl) b1uY).data;
        double[] b1uZData = ((Double3Impl) b1uZ).data;
        double[] b1hsData = ((Double3Impl) b1hs).data;
        return testObOb(b0cData[0], b0cData[1], b0cData[2], b0uXData[0], b0uXData[1], b0uXData[2], b0uYData[0], b0uYData[1], b0uYData[2], b0uZData[0], b0uZData[1], b0uZData[2], b0hsData[0], b0hsData[1], b0hsData[2], b1cData[0], b1cData[1], b1cData[2], b1uXData[0], b1uXData[1], b1uXData[2], b1uYData[0], b1uYData[1], b1uYData[2], b1uZData[0], b1uZData[1], b1uZData[2], b1hsData[0], b1hsData[1], b1hsData[2]);
    }

    /**
     * Test whether two oriented boxes, given via their center position, orientation and half-size,
     * intersect.
     * <p>
     * The orientation of a box is given as three unit vectors spanning the local orthonormal basis
     * of the box. They must be normalized and mutually orthogonal: the kernel projects onto them
     * with plain dot products and never normalizes. The size is given as the half-size along each
     * of those unit vectors.
     * <p>
     * The test is the Separating Axis Theorem over all fifteen candidate axes - the three face
     * normals of each box plus the nine cross products of their edge directions - and it is
     * inclusive, so boxes that merely touch count as intersecting. The given epsilon is added to
     * the absolute terms of the relative rotation so that a pair of (near) parallel edges cannot
     * degenerate the cross-product axes. That epsilon only widens the projected radii, which makes
     * the test conservative: boxes separated by a hair can still be reported as intersecting, but a
     * real overlap is never missed.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 4.4.1 "OBB-OBB Intersection"
     * <p>
     * Valid input: {@code (b0uXX, b0uXY, b0uXZ)}, {@code (b0uYX, b0uYY, b0uYZ)} and
     * {@code (b0uZX, b0uZY, b0uZZ)} must be orthonormal; each component of
     * {@code (b0hsX, b0hsY, b0hsZ)} must not be negative; {@code (b1uXX, b1uXY, b1uXZ)},
     * {@code (b1uYX, b1uYY, b1uYZ)} and {@code (b1uZX, b1uZY, b1uZZ)} must be orthonormal; each
     * component of {@code (b1hsX, b1hsY, b1hsZ)} must not be negative; {@code epsilon} must not be
     * negative.
     *
     * @param b0cX the x coordinate of the center of the first box
     * @param b0cY the y coordinate of the center of the first box
     * @param b0cZ the z coordinate of the center of the first box
     * @param b0uXX the x coordinate of the local X unit vector of the first box
     * @param b0uXY the y coordinate of the local X unit vector of the first box
     * @param b0uXZ the z coordinate of the local X unit vector of the first box
     * @param b0uYX the x coordinate of the local Y unit vector of the first box
     * @param b0uYY the y coordinate of the local Y unit vector of the first box
     * @param b0uYZ the z coordinate of the local Y unit vector of the first box
     * @param b0uZX the x coordinate of the local Z unit vector of the first box
     * @param b0uZY the y coordinate of the local Z unit vector of the first box
     * @param b0uZZ the z coordinate of the local Z unit vector of the first box
     * @param b0hsX the x coordinate of the half-size of the first box
     * @param b0hsY the y coordinate of the half-size of the first box
     * @param b0hsZ the z coordinate of the half-size of the first box
     * @param b1cX the x coordinate of the center of the second box
     * @param b1cY the y coordinate of the center of the second box
     * @param b1cZ the z coordinate of the center of the second box
     * @param b1uXX the x coordinate of the local X unit vector of the second box
     * @param b1uXY the y coordinate of the local X unit vector of the second box
     * @param b1uXZ the z coordinate of the local X unit vector of the second box
     * @param b1uYX the x coordinate of the local Y unit vector of the second box
     * @param b1uYY the y coordinate of the local Y unit vector of the second box
     * @param b1uYZ the z coordinate of the local Y unit vector of the second box
     * @param b1uZX the x coordinate of the local Z unit vector of the second box
     * @param b1uZY the y coordinate of the local Z unit vector of the second box
     * @param b1uZZ the z coordinate of the local Z unit vector of the second box
     * @param b1hsX the x coordinate of the half-size of the second box
     * @param b1hsY the y coordinate of the half-size of the second box
     * @param b1hsZ the z coordinate of the half-size of the second box
     * @param epsilon the amount added to each absolute term of the relative rotation, so that
     *        (near) parallel edges cannot degenerate the cross-product axes; a larger value makes
     *        the test more conservative (the overload without it uses <code>1e-5</code>
     *        (<code>float</code>) / <code>1e-8</code> (<code>double</code>))
     * @return <code>true</code> iff both boxes intersect
     */
    public static boolean testObOb(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ, double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) return testObOb_fma(b0cX, b0cY, b0cZ, b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXX, b1uXY, b1uXZ, b1uYX, b1uYY, b1uYZ, b1uZX, b1uZY, b1uZZ, b1hsX, b1hsY, b1hsZ, epsilon);
        return testObOb_mulAdd(b0cX, b0cY, b0cZ, b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXX, b1uXY, b1uXZ, b1uYX, b1uYY, b1uYZ, b1uZX, b1uZY, b1uZZ, b1hsX, b1hsY, b1hsZ, epsilon);
    }

    /** {@code testObOb} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testObOb_fma(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ, double epsilon) {
        double _t24 = java.lang.Math.fma(b0uXZ, b1uXZ, java.lang.Math.fma(b0uXX, b1uXX, b0uXY * b1uXY));
        double _t25 = java.lang.Math.fma(b0uXZ, b1uYZ, java.lang.Math.fma(b0uXX, b1uYX, b0uXY * b1uYY));
        double _t26 = java.lang.Math.fma(b0uXZ, b1uZZ, java.lang.Math.fma(b0uXX, b1uZX, b0uXY * b1uZY));
        double _t27 = java.lang.Math.fma(b0uYZ, b1uXZ, java.lang.Math.fma(b0uYX, b1uXX, b0uYY * b1uXY));
        double _t28 = java.lang.Math.fma(b0uYZ, b1uYZ, java.lang.Math.fma(b0uYX, b1uYX, b0uYY * b1uYY));
        double _t29 = java.lang.Math.fma(b0uYZ, b1uZZ, java.lang.Math.fma(b0uYX, b1uZX, b0uYY * b1uZY));
        double _t30 = java.lang.Math.fma(b0uZZ, b1uXZ, java.lang.Math.fma(b0uZX, b1uXX, b0uZY * b1uXY));
        return testObOb_sec652615_1_fma(b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, epsilon, b1cZ - b0cZ, b1cX - b0cX, b1cY - b0cY, _t24, _t25, _t26, _t27, _t28, _t29, _t30, java.lang.Math.fma(b0uZZ, b1uYZ, java.lang.Math.fma(b0uZX, b1uYX, b0uZY * b1uYY)), java.lang.Math.fma(b0uZZ, b1uZZ, java.lang.Math.fma(b0uZX, b1uZX, b0uZY * b1uZY)), epsilon + Math.abs(_t24), epsilon + Math.abs(_t25), epsilon + Math.abs(_t26), epsilon + Math.abs(_t27), epsilon + Math.abs(_t28), epsilon + Math.abs(_t29), epsilon + Math.abs(_t30));
    }

    /** {@code testObOb} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testObOb_mulAdd(double b0cX, double b0cY, double b0cZ, double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1cX, double b1cY, double b1cZ, double b1uXX, double b1uXY, double b1uXZ, double b1uYX, double b1uYY, double b1uYZ, double b1uZX, double b1uZY, double b1uZZ, double b1hsX, double b1hsY, double b1hsZ, double epsilon) {
        double _t24 = b0uXZ * b1uXZ + (b0uXX * b1uXX + b0uXY * b1uXY);
        double _t25 = b0uXZ * b1uYZ + (b0uXX * b1uYX + b0uXY * b1uYY);
        double _t26 = b0uXZ * b1uZZ + (b0uXX * b1uZX + b0uXY * b1uZY);
        double _t27 = b0uYZ * b1uXZ + (b0uYX * b1uXX + b0uYY * b1uXY);
        double _t28 = b0uYZ * b1uYZ + (b0uYX * b1uYX + b0uYY * b1uYY);
        double _t29 = b0uYZ * b1uZZ + (b0uYX * b1uZX + b0uYY * b1uZY);
        double _t30 = b0uZZ * b1uXZ + (b0uZX * b1uXX + b0uZY * b1uXY);
        return testObOb_sec652615_1_mulAdd(b0uXX, b0uXY, b0uXZ, b0uYX, b0uYY, b0uYZ, b0uZX, b0uZY, b0uZZ, b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, epsilon, b1cZ - b0cZ, b1cX - b0cX, b1cY - b0cY, _t24, _t25, _t26, _t27, _t28, _t29, _t30, b0uZZ * b1uYZ + (b0uZX * b1uYX + b0uZY * b1uYY), b0uZZ * b1uZZ + (b0uZX * b1uZX + b0uZY * b1uZY), epsilon + Math.abs(_t24), epsilon + Math.abs(_t25), epsilon + Math.abs(_t26), epsilon + Math.abs(_t27), epsilon + Math.abs(_t28), epsilon + Math.abs(_t29), epsilon + Math.abs(_t30));
    }

    /** Piece 2 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_1_fma(double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double epsilon, double _t0, double _t1, double _t2, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51) {
        double _t52 = epsilon + Math.abs(_t31);
        double _t53 = epsilon + Math.abs(_t32);
        double _t54 = java.lang.Math.fma(b0uXZ, _t0, java.lang.Math.fma(b0uXX, _t1, b0uXY * _t2));
        double _t55 = java.lang.Math.fma(b0uYZ, _t0, java.lang.Math.fma(b0uYX, _t1, b0uYY * _t2));
        double _t56 = java.lang.Math.fma(b0uZZ, _t0, java.lang.Math.fma(b0uZX, _t1, b0uZY * _t2));
        if (!(Math.abs(_t54) <= java.lang.Math.fma(b1hsX, _t45, java.lang.Math.fma(b1hsY, _t46, java.lang.Math.fma(b1hsZ, _t47, b0hsX))))) return false;
        if (!(Math.abs(_t55) <= java.lang.Math.fma(b1hsX, _t48, java.lang.Math.fma(b1hsY, _t49, java.lang.Math.fma(b1hsZ, _t50, b0hsY))))) return false;
        if (!(Math.abs(_t56) <= java.lang.Math.fma(b1hsX, _t51, java.lang.Math.fma(b1hsY, _t52, java.lang.Math.fma(b1hsZ, _t53, b0hsZ))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t30, _t56, java.lang.Math.fma(_t24, _t54, _t27 * _t55))) <= java.lang.Math.fma(b0hsX, _t45, java.lang.Math.fma(b0hsY, _t48, java.lang.Math.fma(b0hsZ, _t51, b1hsX))))) return false;
        return testObOb_sec652615_2_fma(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 2 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_1_mulAdd(double b0uXX, double b0uXY, double b0uXZ, double b0uYX, double b0uYY, double b0uYZ, double b0uZX, double b0uZY, double b0uZZ, double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double epsilon, double _t0, double _t1, double _t2, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51) {
        double _t52 = epsilon + Math.abs(_t31);
        double _t53 = epsilon + Math.abs(_t32);
        double _t54 = b0uXZ * _t0 + (b0uXX * _t1 + b0uXY * _t2);
        double _t55 = b0uYZ * _t0 + (b0uYX * _t1 + b0uYY * _t2);
        double _t56 = b0uZZ * _t0 + (b0uZX * _t1 + b0uZY * _t2);
        if (!(Math.abs(_t54) <= b1hsX * _t45 + (b1hsY * _t46 + (b1hsZ * _t47 + b0hsX)))) return false;
        if (!(Math.abs(_t55) <= b1hsX * _t48 + (b1hsY * _t49 + (b1hsZ * _t50 + b0hsY)))) return false;
        if (!(Math.abs(_t56) <= b1hsX * _t51 + (b1hsY * _t52 + (b1hsZ * _t53 + b0hsZ)))) return false;
        if (!(Math.abs(_t30 * _t56 + (_t24 * _t54 + _t27 * _t55)) <= b0hsX * _t45 + (b0hsY * _t48 + (b0hsZ * _t51 + b1hsX)))) return false;
        return testObOb_sec652615_2_mulAdd(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 3 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_2_fma(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(java.lang.Math.fma(_t31, _t56, java.lang.Math.fma(_t25, _t54, _t28 * _t55))) <= java.lang.Math.fma(b0hsX, _t46, java.lang.Math.fma(b0hsY, _t49, java.lang.Math.fma(b0hsZ, _t52, b1hsY))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t32, _t56, java.lang.Math.fma(_t26, _t54, _t29 * _t55))) <= java.lang.Math.fma(b0hsX, _t47, java.lang.Math.fma(b0hsY, _t50, java.lang.Math.fma(b0hsZ, _t53, b1hsZ))))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t27, _t56, -(_t55 * _t30))) <= java.lang.Math.fma(b0hsY, _t51, b0hsZ * _t48) + java.lang.Math.fma(b1hsY, _t47, b1hsZ * _t46))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t28, _t56, -(_t55 * _t31))) <= java.lang.Math.fma(b0hsY, _t52, b0hsZ * _t49) + java.lang.Math.fma(b1hsX, _t47, b1hsZ * _t45))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t29, _t56, -(_t55 * _t32))) <= java.lang.Math.fma(b0hsY, _t53, b0hsZ * _t50) + java.lang.Math.fma(b1hsX, _t46, b1hsY * _t45))) return false;
        return testObOb_sec652615_3_fma(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 3 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_2_mulAdd(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(_t31 * _t56 + (_t25 * _t54 + _t28 * _t55)) <= b0hsX * _t46 + (b0hsY * _t49 + (b0hsZ * _t52 + b1hsY)))) return false;
        if (!(Math.abs(_t32 * _t56 + (_t26 * _t54 + _t29 * _t55)) <= b0hsX * _t47 + (b0hsY * _t50 + (b0hsZ * _t53 + b1hsZ)))) return false;
        if (!(Math.abs(_t27 * _t56 - _t55 * _t30) <= b0hsY * _t51 + b0hsZ * _t48 + (b1hsY * _t47 + b1hsZ * _t46))) return false;
        if (!(Math.abs(_t28 * _t56 - _t55 * _t31) <= b0hsY * _t52 + b0hsZ * _t49 + (b1hsX * _t47 + b1hsZ * _t45))) return false;
        if (!(Math.abs(_t29 * _t56 - _t55 * _t32) <= b0hsY * _t53 + b0hsZ * _t50 + (b1hsX * _t46 + b1hsY * _t45))) return false;
        return testObOb_sec652615_3_mulAdd(b0hsX, b0hsY, b0hsZ, b1hsX, b1hsY, b1hsZ, _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32, _t45, _t46, _t47, _t48, _t49, _t50, _t51, _t52, _t53, _t54, _t55, _t56);
    }

    /** Piece 4 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_3_fma(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(java.lang.Math.fma(_t54, _t30, -(_t24 * _t56))) <= java.lang.Math.fma(b0hsX, _t51, b0hsZ * _t45) + java.lang.Math.fma(b1hsY, _t50, b1hsZ * _t49))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t54, _t31, -(_t25 * _t56))) <= java.lang.Math.fma(b0hsX, _t52, b0hsZ * _t46) + java.lang.Math.fma(b1hsX, _t50, b1hsZ * _t48))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t54, _t32, -(_t26 * _t56))) <= java.lang.Math.fma(b0hsX, _t53, b0hsZ * _t47) + java.lang.Math.fma(b1hsX, _t49, b1hsY * _t48))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t24, _t55, -(_t54 * _t27))) <= java.lang.Math.fma(b0hsX, _t48, b0hsY * _t45) + java.lang.Math.fma(b1hsY, _t53, b1hsZ * _t52))) return false;
        if (!(Math.abs(java.lang.Math.fma(_t25, _t55, -(_t54 * _t28))) <= java.lang.Math.fma(b0hsX, _t49, b0hsY * _t46) + java.lang.Math.fma(b1hsX, _t53, b1hsZ * _t51))) return false;
        return Math.abs(java.lang.Math.fma(_t26, _t55, -(_t54 * _t29))) <= java.lang.Math.fma(b0hsX, _t50, b0hsY * _t47) + java.lang.Math.fma(b1hsX, _t52, b1hsY * _t51);
    }

    /** Piece 4 of {@code testObOb}, split to fit the inline budget; reached only through it. */
    private static boolean testObOb_sec652615_3_mulAdd(double b0hsX, double b0hsY, double b0hsZ, double b1hsX, double b1hsY, double b1hsZ, double _t24, double _t25, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t45, double _t46, double _t47, double _t48, double _t49, double _t50, double _t51, double _t52, double _t53, double _t54, double _t55, double _t56) {
        if (!(Math.abs(_t54 * _t30 - _t24 * _t56) <= b0hsX * _t51 + b0hsZ * _t45 + (b1hsY * _t50 + b1hsZ * _t49))) return false;
        if (!(Math.abs(_t54 * _t31 - _t25 * _t56) <= b0hsX * _t52 + b0hsZ * _t46 + (b1hsX * _t50 + b1hsZ * _t48))) return false;
        if (!(Math.abs(_t54 * _t32 - _t26 * _t56) <= b0hsX * _t53 + b0hsZ * _t47 + (b1hsX * _t49 + b1hsY * _t48))) return false;
        if (!(Math.abs(_t24 * _t55 - _t54 * _t27) <= b0hsX * _t48 + b0hsY * _t45 + (b1hsY * _t53 + b1hsZ * _t52))) return false;
        if (!(Math.abs(_t25 * _t55 - _t54 * _t28) <= b0hsX * _t49 + b0hsY * _t46 + (b1hsX * _t53 + b1hsZ * _t51))) return false;
        return Math.abs(_t26 * _t55 - _t54 * _t29) <= b0hsX * _t50 + b0hsY * _t47 + (b1hsX * _t52 + b1hsY * _t51);
    }

    /**
     * Test whether two oriented boxes, given via their center position, orientation and half-size,
     * intersect.
     * <p>
     * The orientation of a box is given as three unit vectors spanning the local orthonormal basis
     * of the box. They must be normalized and mutually orthogonal: the kernel projects onto them
     * with plain dot products and never normalizes. The size is given as the half-size along each
     * of those unit vectors.
     * <p>
     * The test is the Separating Axis Theorem over all fifteen candidate axes - the three face
     * normals of each box plus the nine cross products of their edge directions - and it is
     * inclusive, so boxes that merely touch count as intersecting. The given epsilon is added to
     * the absolute terms of the relative rotation so that a pair of (near) parallel edges cannot
     * degenerate the cross-product axes. That epsilon only widens the projected radii, which makes
     * the test conservative: boxes separated by a hair can still be reported as intersecting, but a
     * real overlap is never missed.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 4.4.1 "OBB-OBB Intersection"
     * <p>
     * Valid input: {@code b0uX}, {@code b0uY} and {@code b0uZ} must be orthonormal; each component
     * of {@code b0hs} must not be negative; {@code b1uX}, {@code b1uY} and {@code b1uZ} must be
     * orthonormal; each component of {@code b1hs} must not be negative; {@code epsilon} must not be
     * negative.
     *
     * @param b0c the center of the first box
     * @param b0uX the local X unit vector of the first box
     * @param b0uY the local Y unit vector of the first box
     * @param b0uZ the local Z unit vector of the first box
     * @param b0hs the half-size of the first box
     * @param b1c the center of the second box
     * @param b1uX the local X unit vector of the second box
     * @param b1uY the local Y unit vector of the second box
     * @param b1uZ the local Z unit vector of the second box
     * @param b1hs the half-size of the second box
     * @param epsilon the amount added to each absolute term of the relative rotation, so that
     *        (near) parallel edges cannot degenerate the cross-product axes; a larger value makes
     *        the test more conservative (the overload without it uses <code>1e-5</code>
     *        (<code>float</code>) / <code>1e-8</code> (<code>double</code>))
     * @return <code>true</code> iff both boxes intersect
     */
    public static boolean testObOb(Double3R b0c, Double3R b0uX, Double3R b0uY, Double3R b0uZ, Double3R b0hs, Double3R b1c, Double3R b1uX, Double3R b1uY, Double3R b1uZ, Double3R b1hs, double epsilon) {
        double[] b0cData = ((Double3Impl) b0c).data;
        double[] b0uXData = ((Double3Impl) b0uX).data;
        double[] b0uYData = ((Double3Impl) b0uY).data;
        double[] b0uZData = ((Double3Impl) b0uZ).data;
        double[] b0hsData = ((Double3Impl) b0hs).data;
        double[] b1cData = ((Double3Impl) b1c).data;
        double[] b1uXData = ((Double3Impl) b1uX).data;
        double[] b1uYData = ((Double3Impl) b1uY).data;
        double[] b1uZData = ((Double3Impl) b1uZ).data;
        double[] b1hsData = ((Double3Impl) b1hs).data;
        return testObOb(b0cData[0], b0cData[1], b0cData[2], b0uXData[0], b0uXData[1], b0uXData[2], b0uYData[0], b0uYData[1], b0uYData[2], b0uZData[0], b0uZData[1], b0uZData[2], b0hsData[0], b0hsData[1], b0hsData[2], b1cData[0], b1cData[1], b1cData[2], b1uXData[0], b1uXData[1], b1uXData[2], b1uYData[0], b1uYData[1], b1uYData[2], b1uZData[0], b1uZData[1], b1uZData[2], b1hsData[0], b1hsData[1], b1hsData[2], epsilon);
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and <code>radius</code>.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation does not need to be normalized - the
     * plane equation is evaluated at the sphere's center and divided by the length of
     * <code>(a, b, c)</code>, so the value compared against <code>radius</code> is a true distance.
     * A sphere that merely touches the plane counts as intersecting.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radius the radius of the sphere
     * @return <code>true</code> iff the plane intersects the sphere; <code>false</code> otherwise
     */
    public static boolean testPlaneSphere(double a, double b, double c, double d, double centerX, double centerY, double centerZ, double radius) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t7 = java.lang.Math.fma(a, centerX, java.lang.Math.fma(b, centerY, java.lang.Math.fma(c, centerZ, d))) * (1.0 / Math.sqrt(java.lang.Math.fma(c, c, java.lang.Math.fma(a, a, b * b))));
            if (!(-radius <= _t7)) return false;
            return _t7 <= radius;
        } else {
            double _t7 = (a * centerX + (b * centerY + (c * centerZ + d))) * (1.0 / Math.sqrt(c * c + (a * a + b * b)));
            if (!(-radius <= _t7)) return false;
            return _t7 <= radius;
        }
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere with the given center and <code>radius</code>.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation does not need to be normalized - the
     * plane equation is evaluated at the sphere's center and divided by the length of
     * <code>(a, b, c)</code>, so the value compared against <code>radius</code> is a true distance.
     * A sphere that merely touches the plane counts as intersecting.
     * <p>
     * Reference: <a
     * href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">http://math.stackexchange.com</a>
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param center the sphere's center
     * @param radius the radius of the sphere
     * @return <code>true</code> iff the plane intersects the sphere; <code>false</code> otherwise
     */
    public static boolean testPlaneSphere(double a, double b, double c, double d, Double3R center, double radius) {
        double[] centerData = ((Double3Impl) center).data;
        return testPlaneSphere(a, b, c, d, centerData[0], centerData[1], centerData[2], radius);
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere of radius <code>r</code> whose center moves along the straight line
     * from the given start position to the given end position.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation needs to be normalized: the distances
     * of the two center positions from the plane are compared against <code>r</code> directly. A
     * sphere that merely touches the plane counts as intersecting.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.5.3 "Intersecting Moving Sphere
     * Against Plane"
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code r} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param t0X the x coordinate of the start position of the sphere's center
     * @param t0Y the y coordinate of the start position of the sphere's center
     * @param t0Z the z coordinate of the start position of the sphere's center
     * @param r the sphere's radius
     * @param t1X the x coordinate of the end position of the sphere's center
     * @param t1Y the y coordinate of the end position of the sphere's center
     * @param t1Z the z coordinate of the end position of the sphere's center
     * @return <code>true</code> iff the sphere touches or crosses the plane at some point of the
     *        sweep; <code>false</code> otherwise
     */
    public static boolean testPlaneSweptSphere(double a, double b, double c, double d, double t0X, double t0Y, double t0Z, double r, double t1X, double t1Y, double t1Z) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t4 = java.lang.Math.fma(a, t0X, java.lang.Math.fma(b, t0Y, java.lang.Math.fma(c, t0Z, d)));
            double _t5 = java.lang.Math.fma(a, t1X, java.lang.Math.fma(b, t1Y, java.lang.Math.fma(c, t1Z, d)));
            if (_t4 * _t5 < 0.0) return true;
            if (Math.abs(_t4) <= r) return true;
            return Math.abs(_t5) <= r;
        } else {
            double _t4 = a * t0X + (b * t0Y + (c * t0Z + d));
            double _t5 = a * t1X + (b * t1Y + (c * t1Z + d));
            if (_t4 * _t5 < 0.0) return true;
            if (Math.abs(_t4) <= r) return true;
            return Math.abs(_t5) <= r;
        }
    }

    /**
     * Test whether the plane with the general plane equation <i>a*x + b*y + c*z + d = 0</i>
     * intersects the sphere of radius <code>r</code> whose center moves along the straight line
     * from the given start position to the given end position.
     * <p>
     * The normal <code>(a, b, c)</code> of the plane equation needs to be normalized: the distances
     * of the two center positions from the plane are compared against <code>r</code> directly. A
     * sphere that merely touches the plane counts as intersecting.
     * <p>
     * Reference: Book "Real-Time Collision Detection" chapter 5.5.3 "Intersecting Moving Sphere
     * Against Plane"
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code r} must not be negative.
     *
     * @param a the x factor in the plane equation
     * @param b the y factor in the plane equation
     * @param c the z factor in the plane equation
     * @param d the constant in the plane equation
     * @param t0 the start position of the sphere's center
     * @param r the sphere's radius
     * @param t1 the end position of the sphere's center
     * @return <code>true</code> iff the sphere touches or crosses the plane at some point of the
     *        sweep; <code>false</code> otherwise
     */
    public static boolean testPlaneSweptSphere(double a, double b, double c, double d, Double3R t0, double r, Double3R t1) {
        double[] t0Data = ((Double3Impl) t0).data;
        double[] t1Data = ((Double3Impl) t1).data;
        return testPlaneSweptSphere(a, b, c, d, t0Data[0], t0Data[1], t0Data[2], r, t1Data[0], t1Data[1], t1Data[2]);
    }

    /**
     * Test whether the given point lies inside of the axis-aligned box given as its minimum and
     * maximum corner.
     * <p>
     * The test is inclusive on all six sides, so a point on the boundary of the box counts as
     * contained.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @return <code>true</code> iff the point lies inside of or on the boundary of the axis-aligned
     *        box; <code>false</code> otherwise
     */
    public static boolean testPointAabb(double pX, double pY, double pZ, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        if (!(pX >= minX)) return false;
        if (!(pX <= maxX)) return false;
        if (!(pY >= minY)) return false;
        if (!(pY <= maxY)) return false;
        if (!(pZ >= minZ)) return false;
        return pZ <= maxZ;
    }

    /**
     * Test whether the given point lies inside of the axis-aligned box given as its minimum and
     * maximum corner.
     * <p>
     * The test is inclusive on all six sides, so a point on the boundary of the box counts as
     * contained.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param p the point to test
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @return <code>true</code> iff the point lies inside of or on the boundary of the axis-aligned
     *        box; <code>false</code> otherwise
     */
    public static boolean testPointAabb(Double3R p, Double3R min, Double3R max) {
        double[] pData = ((Double3Impl) p).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testPointAabb(pData[0], pData[1], pData[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2]);
    }

    /**
     * Test whether the given point lies inside of, or on the boundary of, the axis-aligned
     * rectangle with the given minimum corner and maximum corner.
     * <p>
     * All four comparisons are inclusive, so a point on an edge or a corner of the rectangle is
     * contained.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> iff the point lies inside of, or on the boundary of, the
     *        axis-aligned rectangle
     */
    public static boolean testPointAar(double pX, double pY, double minX, double minY, double maxX, double maxY) {
        if (!(pX >= minX)) return false;
        if (!(pY >= minY)) return false;
        if (!(pX <= maxX)) return false;
        return pY <= maxY;
    }

    /**
     * Test whether the given point lies inside of, or on the boundary of, the axis-aligned
     * rectangle with the given minimum corner and maximum corner.
     * <p>
     * All four comparisons are inclusive, so a point on an edge or a corner of the rectangle is
     * contained.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param p the point to test
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> iff the point lies inside of, or on the boundary of, the
     *        axis-aligned rectangle
     */
    public static boolean testPointAar(Double2R p, Double2R min, Double2R max) {
        double[] pData = ((Double2Impl) p).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testPointAar(pData[0], pData[1], minData[0], minData[1], maxData[0], maxData[1]);
    }

    /**
     * Test whether the given point lies inside the circle with the given center and the given
     * square radius.
     * <p>
     * The radius is passed already squared and the test compares squared distances, so no square
     * root is taken. The comparison is inclusive: a point exactly on the circle counts as inside.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square radius of the circle
     * @return <code>true</code> iff the point lies inside the circle; <code>false</code> otherwise
     */
    public static boolean testPointCircle(double pX, double pY, double centerX, double centerY, double radiusSquared) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = pX - centerX;
            double _t1 = pY - centerY;
            return java.lang.Math.fma(_t0, _t0, _t1 * _t1) <= radiusSquared;
        } else {
            double _t0 = pX - centerX;
            double _t1 = pY - centerY;
            return _t0 * _t0 + _t1 * _t1 <= radiusSquared;
        }
    }

    /**
     * Test whether the given point lies inside the circle with the given center and the given
     * square radius.
     * <p>
     * The radius is passed already squared and the test compares squared distances, so no square
     * root is taken. The comparison is inclusive: a point exactly on the circle counts as inside.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p the point to test
     * @param center the circle's center
     * @param radiusSquared the square radius of the circle
     * @return <code>true</code> iff the point lies inside the circle; <code>false</code> otherwise
     */
    public static boolean testPointCircle(Double2R p, Double2R center, double radiusSquared) {
        double[] pData = ((Double2Impl) p).data;
        double[] centerData = ((Double2Impl) center).data;
        return testPointCircle(pData[0], pData[1], centerData[0], centerData[1], radiusSquared);
    }

    /** Private tail of {@code testPointInTriangle}; reached only through it. */
    private static boolean testPointInTriangle_s69b20ed3_tail_fma(double _t4, double _t33, double _t3, double _t34, double _t1, double _t35, double _t23, double _t25, double _t24, double pY, double v1Y, double v2X, double v1X, double pX, double v2Y, double v2Z, double v1Z, double pZ) {
        double _t9 = pY - v1Y;
        double _t10 = v2X - v1X;
        double _t11 = pX - v1X;
        double _t12 = v2Y - v1Y;
        double _t13 = v2Z - v1Z;
        double _t14 = pZ - v1Z;
        return (-java.lang.Math.fma(_t4, _t33, java.lang.Math.fma(_t3, _t34, _t1 * _t35)) >= 0.0) && (java.lang.Math.fma(java.lang.Math.fma(_t9, _t10, -(_t11 * _t12)), _t23, java.lang.Math.fma(java.lang.Math.fma(_t11, _t13, -(_t14 * _t10)), _t25, java.lang.Math.fma(_t14, _t12, -(_t9 * _t13)) * _t24)) >= 0.0);
    }

    /** Private tail of {@code testPointInTriangle}; reached only through it. */
    private static boolean testPointInTriangle_s69b20ed3_tail_mulAdd(double _t4, double _t33, double _t3, double _t34, double _t1, double _t35, double _t23, double _t25, double _t24, double pY, double v1Y, double v2X, double v1X, double pX, double v2Y, double v2Z, double v1Z, double pZ) {
        double _t9 = pY - v1Y;
        double _t10 = v2X - v1X;
        double _t11 = pX - v1X;
        double _t12 = v2Y - v1Y;
        double _t13 = v2Z - v1Z;
        double _t14 = pZ - v1Z;
        return (-(_t4 * _t33 + (_t3 * _t34 + _t1 * _t35)) >= 0.0) && ((_t9 * _t10 - _t11 * _t12) * _t23 + ((_t11 * _t13 - _t14 * _t10) * _t25 + (_t14 * _t12 - _t9 * _t13) * _t24) >= 0.0);
    }

    /**
     * Test whether the projection of the given point onto the plane of the triangle formed by the
     * three given vertices lies inside that triangle.
     * <p>
     * The point need not lie in the triangle's plane: the test compares the signed areas of the
     * three sub-triangles the point forms with the triangle's edges against the triangle's normal,
     * which see only its in-plane part, so it decides for the point's orthogonal projection onto
     * that plane. The areas are formed from cross products, which keeps the verdict accurate for
     * thin triangles. The test admits a zero area, so a projection that lands on an edge or on a
     * vertex counts as inside where the areas come out as that - which rounding decides: unlike the
     * 2D <code>testPointTriangle</code>, whose determinants are exact where it matters, a point on
     * the triangle's boundary may fall on either side here (a triangle's own second and third
     * vertex are outside it for many triangles); take <code>findClosestPointOnTriangle</code> and a
     * distance where the boundary matters. The test is symmetric in the vertices, so the winding
     * order does not matter. A degenerate triangle - collinear or coincident vertices, or an angle
     * between its first two edges within about <code>1e-6</code> rad (<code>float</code>) /
     * <code>2e-15</code> rad (<code>double</code>) of 0 or of pi - contains no point. The areas are
     * products of four edge components: for a triangle with edges shorter than about
     * <code>1e-9</code> (<code>float</code>) / <code>1e-76</code> (<code>double</code>) they
     * underflow and the verdict is rounding noise (vertices in the default range only form such a
     * triangle when they are a few ulps apart).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @return <code>true</code> iff the projection of the given point lies inside the given
     *        triangle
     */
    public static boolean testPointInTriangle(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        if (!org.joml2.internal.FmaSwitch.ON) return testPointInTriangle_mulAdd(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t6 = pX - v0X;
        double _t7 = pY - v0Y;
        double _t8 = pZ - v0Z;
        double _t23 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        double _t24 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        double _t25 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        double _t32 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1));
        double _t33 = java.lang.Math.fma(_t6, _t25, -(_t7 * _t24));
        double _t34 = java.lang.Math.fma(_t7, _t23, -(_t8 * _t25));
        double _t35 = java.lang.Math.fma(_t8, _t24, -(_t6 * _t23));
        return (java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)) > _t32 * _t32 * 3.1554436208840472E-30) && ((java.lang.Math.fma(_t5, _t33, java.lang.Math.fma(_t0, _t34, _t2 * _t35)) >= 0.0) && (testPointInTriangle_s69b20ed3_tail_fma(_t4, _t33, _t3, _t34, _t1, _t35, _t23, _t25, _t24, pY, v1Y, v2X, v1X, pX, v2Y, v2Z, v1Z, pZ)));
    }

    /** {@code testPointInTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testPointInTriangle_mulAdd(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t6 = pX - v0X;
        double _t7 = pY - v0Y;
        double _t8 = pZ - v0Z;
        double _t23 = _t0 * _t1 - _t2 * _t3;
        double _t24 = _t2 * _t4 - _t5 * _t1;
        double _t25 = _t5 * _t3 - _t0 * _t4;
        double _t32 = _t5 * _t4 + (_t0 * _t3 + _t2 * _t1);
        double _t33 = _t6 * _t25 - _t7 * _t24;
        double _t34 = _t7 * _t23 - _t8 * _t25;
        double _t35 = _t8 * _t24 - _t6 * _t23;
        return (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25) > _t32 * _t32 * 3.1554436208840472E-30) && ((_t5 * _t33 + (_t0 * _t34 + _t2 * _t35) >= 0.0) && (testPointInTriangle_s69b20ed3_tail_mulAdd(_t4, _t33, _t3, _t34, _t1, _t35, _t23, _t25, _t24, pY, v1Y, v2X, v1X, pX, v2Y, v2Z, v1Z, pZ)));
    }

    /**
     * Test whether the projection of the given point onto the plane of the triangle formed by the
     * three given vertices lies inside that triangle.
     * <p>
     * The point need not lie in the triangle's plane: the test compares the signed areas of the
     * three sub-triangles the point forms with the triangle's edges against the triangle's normal,
     * which see only its in-plane part, so it decides for the point's orthogonal projection onto
     * that plane. The areas are formed from cross products, which keeps the verdict accurate for
     * thin triangles. The test admits a zero area, so a projection that lands on an edge or on a
     * vertex counts as inside where the areas come out as that - which rounding decides: unlike the
     * 2D <code>testPointTriangle</code>, whose determinants are exact where it matters, a point on
     * the triangle's boundary may fall on either side here (a triangle's own second and third
     * vertex are outside it for many triangles); take <code>findClosestPointOnTriangle</code> and a
     * distance where the boundary matters. The test is symmetric in the vertices, so the winding
     * order does not matter. A degenerate triangle - collinear or coincident vertices, or an angle
     * between its first two edges within about <code>1e-6</code> rad (<code>float</code>) /
     * <code>2e-15</code> rad (<code>double</code>) of 0 or of pi - contains no point. The areas are
     * products of four edge components: for a triangle with edges shorter than about
     * <code>1e-9</code> (<code>float</code>) / <code>1e-76</code> (<code>double</code>) they
     * underflow and the verdict is rounding noise (vertices in the default range only form such a
     * triangle when they are a few ulps apart).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param p the point to test
     * @param v0 the first vertex
     * @param v1 the second vertex
     * @param v2 the third vertex
     * @return <code>true</code> iff the projection of the given point lies inside the given
     *        triangle
     */
    public static boolean testPointInTriangle(Double3R p, Double3R v0, Double3R v1, Double3R v2) {
        double[] pData = ((Double3Impl) p).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testPointInTriangle(pData[0], pData[1], pData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2]);
    }

    /** Private tail of {@code testPointInTriangle}; reached only through it. */
    private static boolean testPointInTriangle_s64223d62_tail_fma(double _t5, double _t0, double _t2, double _t4, double _t3, double _t1, double _t23, double _t25, double _t24, double pX, double v0X, double pY, double v0Y, double pZ, double v0Z, double v1Y, double v2X, double v1X, double v2Y, double v2Z, double v1Z) {
        double _t6 = pX - v0X;
        double _t7 = pY - v0Y;
        double _t8 = pZ - v0Z;
        double _t9 = pY - v1Y;
        double _t10 = v2X - v1X;
        double _t11 = pX - v1X;
        double _t12 = v2Y - v1Y;
        double _t13 = v2Z - v1Z;
        double _t14 = pZ - v1Z;
        double _t34 = java.lang.Math.fma(_t6, _t25, -(_t7 * _t24));
        double _t35 = java.lang.Math.fma(_t7, _t23, -(_t8 * _t25));
        double _t36 = java.lang.Math.fma(_t8, _t24, -(_t6 * _t23));
        return (java.lang.Math.fma(_t5, _t34, java.lang.Math.fma(_t0, _t35, _t2 * _t36)) >= 0.0) && ((-java.lang.Math.fma(_t4, _t34, java.lang.Math.fma(_t3, _t35, _t1 * _t36)) >= 0.0) && (java.lang.Math.fma(java.lang.Math.fma(_t9, _t10, -(_t11 * _t12)), _t23, java.lang.Math.fma(java.lang.Math.fma(_t11, _t13, -(_t14 * _t10)), _t25, java.lang.Math.fma(_t14, _t12, -(_t9 * _t13)) * _t24)) >= 0.0));
    }

    /** Private tail of {@code testPointInTriangle}; reached only through it. */
    private static boolean testPointInTriangle_s64223d62_tail_mulAdd(double _t5, double _t0, double _t2, double _t4, double _t3, double _t1, double _t23, double _t25, double _t24, double pX, double v0X, double pY, double v0Y, double pZ, double v0Z, double v1Y, double v2X, double v1X, double v2Y, double v2Z, double v1Z) {
        double _t6 = pX - v0X;
        double _t7 = pY - v0Y;
        double _t8 = pZ - v0Z;
        double _t9 = pY - v1Y;
        double _t10 = v2X - v1X;
        double _t11 = pX - v1X;
        double _t12 = v2Y - v1Y;
        double _t13 = v2Z - v1Z;
        double _t14 = pZ - v1Z;
        double _t34 = _t6 * _t25 - _t7 * _t24;
        double _t35 = _t7 * _t23 - _t8 * _t25;
        double _t36 = _t8 * _t24 - _t6 * _t23;
        return (_t5 * _t34 + (_t0 * _t35 + _t2 * _t36) >= 0.0) && ((-(_t4 * _t34 + (_t3 * _t35 + _t1 * _t36)) >= 0.0) && ((_t9 * _t10 - _t11 * _t12) * _t23 + ((_t11 * _t13 - _t14 * _t10) * _t25 + (_t14 * _t12 - _t9 * _t13) * _t24) >= 0.0));
    }

    /**
     * Test whether the projection of the given point onto the plane of the triangle formed by the
     * three given vertices lies inside that triangle.
     * <p>
     * The point need not lie in the triangle's plane: the test compares the signed areas of the
     * three sub-triangles the point forms with the triangle's edges against the triangle's normal,
     * which see only its in-plane part, so it decides for the point's orthogonal projection onto
     * that plane. The areas are formed from cross products, which keeps the verdict accurate for
     * thin triangles. The test admits a zero area, so a projection that lands on an edge or on a
     * vertex counts as inside where the areas come out as that - which rounding decides: unlike the
     * 2D <code>testPointTriangle</code>, whose determinants are exact where it matters, a point on
     * the triangle's boundary may fall on either side here (a triangle's own second and third
     * vertex are outside it for many triangles); take <code>findClosestPointOnTriangle</code> and a
     * distance where the boundary matters. The test is symmetric in the vertices, so the winding
     * order does not matter. A degenerate triangle - collinear or coincident vertices, or an angle
     * between its first two edges whose squared sine is at most <code>epsilon</code> - contains no
     * point. The areas are products of four edge components: for a triangle with edges shorter than
     * about <code>1e-9</code> (<code>float</code>) / <code>1e-76</code> (<code>double</code>) they
     * underflow and the verdict is rounding noise (vertices in the default range only form such a
     * triangle when they are a few ulps apart).
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the squared sine of the angle between the triangle's first two edges at or
     *        below which the triangle counts as degenerate and contains no point (the overload
     *        without it uses <code>2^-40</code> (<code>float</code>) / <code>2^-98</code>
     *        (<code>double</code>))
     * @return <code>true</code> iff the projection of the given point lies inside the given
     *        triangle
     */
    public static boolean testPointInTriangle(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return testPointInTriangle_mulAdd(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t23 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        double _t24 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        double _t25 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        double _t32 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1));
        double _t38 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25));
        return (_t38 > epsilon * java.lang.Math.fma(_t32, _t32, _t38)) && (testPointInTriangle_s64223d62_tail_fma(_t5, _t0, _t2, _t4, _t3, _t1, _t23, _t25, _t24, pX, v0X, pY, v0Y, pZ, v0Z, v1Y, v2X, v1X, v2Y, v2Z, v1Z));
    }

    /** {@code testPointInTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testPointInTriangle_mulAdd(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1X - v0X;
        double _t1 = v2Y - v0Y;
        double _t2 = v1Y - v0Y;
        double _t3 = v2X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Z - v0Z;
        double _t23 = _t0 * _t1 - _t2 * _t3;
        double _t24 = _t2 * _t4 - _t5 * _t1;
        double _t25 = _t5 * _t3 - _t0 * _t4;
        double _t32 = _t5 * _t4 + (_t0 * _t3 + _t2 * _t1);
        double _t38 = _t23 * _t23 + (_t24 * _t24 + _t25 * _t25);
        return (_t38 > epsilon * (_t32 * _t32 + _t38)) && (testPointInTriangle_s64223d62_tail_mulAdd(_t5, _t0, _t2, _t4, _t3, _t1, _t23, _t25, _t24, pX, v0X, pY, v0Y, pZ, v0Z, v1Y, v2X, v1X, v2Y, v2Z, v1Z));
    }

    /**
     * Test whether the projection of the given point onto the plane of the triangle formed by the
     * three given vertices lies inside that triangle.
     * <p>
     * The point need not lie in the triangle's plane: the test compares the signed areas of the
     * three sub-triangles the point forms with the triangle's edges against the triangle's normal,
     * which see only its in-plane part, so it decides for the point's orthogonal projection onto
     * that plane. The areas are formed from cross products, which keeps the verdict accurate for
     * thin triangles. The test admits a zero area, so a projection that lands on an edge or on a
     * vertex counts as inside where the areas come out as that - which rounding decides: unlike the
     * 2D <code>testPointTriangle</code>, whose determinants are exact where it matters, a point on
     * the triangle's boundary may fall on either side here (a triangle's own second and third
     * vertex are outside it for many triangles); take <code>findClosestPointOnTriangle</code> and a
     * distance where the boundary matters. The test is symmetric in the vertices, so the winding
     * order does not matter. A degenerate triangle - collinear or coincident vertices, or an angle
     * between its first two edges whose squared sine is at most <code>epsilon</code> - contains no
     * point. The areas are products of four edge components: for a triangle with edges shorter than
     * about <code>1e-9</code> (<code>float</code>) / <code>1e-76</code> (<code>double</code>) they
     * underflow and the verdict is rounding noise (vertices in the default range only form such a
     * triangle when they are a few ulps apart).
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param p the point to test
     * @param v0 the first vertex
     * @param v1 the second vertex
     * @param v2 the third vertex
     * @param epsilon the squared sine of the angle between the triangle's first two edges at or
     *        below which the triangle counts as degenerate and contains no point (the overload
     *        without it uses <code>2^-40</code> (<code>float</code>) / <code>2^-98</code>
     *        (<code>double</code>))
     * @return <code>true</code> iff the projection of the given point lies inside the given
     *        triangle
     */
    public static boolean testPointInTriangle(Double3R p, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] pData = ((Double3Impl) p).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testPointInTriangle(pData[0], pData[1], pData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the given point lies inside of, or on the surface of, the sphere with the given
     * center and the given squared radius.
     * <p>
     * The radius is passed already squared: the test compares the squared distance between the
     * point and the center against it, so no square root is taken and a negative
     * <code>radiusSquared</code> never contains any point.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the point lies inside of, or on the surface of, the sphere
     */
    public static boolean testPointSphere(double pX, double pY, double pZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = pZ - centerZ;
            double _t1 = pX - centerX;
            double _t2 = pY - centerY;
            return java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2)) <= radiusSquared;
        } else {
            double _t0 = pZ - centerZ;
            double _t1 = pX - centerX;
            double _t2 = pY - centerY;
            return _t0 * _t0 + (_t1 * _t1 + _t2 * _t2) <= radiusSquared;
        }
    }

    /**
     * Test whether the given point lies inside of, or on the surface of, the sphere with the given
     * center and the given squared radius.
     * <p>
     * The radius is passed already squared: the test compares the squared distance between the
     * point and the center against it, so no square root is taken and a negative
     * <code>radiusSquared</code> never contains any point.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p the point to test
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the point lies inside of, or on the surface of, the sphere
     */
    public static boolean testPointSphere(Double3R p, Double3R center, double radiusSquared) {
        double[] pData = ((Double3Impl) p).data;
        double[] centerData = ((Double3Impl) center).data;
        return testPointSphere(pData[0], pData[1], pData[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the given point lies inside the triangle with the three given vertices.
     * <p>
     * The winding order does not matter for a point strictly inside the triangle: the point is
     * inside when the three edge determinants share a sign. The boundary is not symmetric, though,
     * because one branch of the test admits zero and the other does not. A point lying exactly on
     * an edge or exactly on a vertex is inside only when the vertices are wound so that interior
     * points give positive determinants, which is counter-clockwise when x points right and y
     * points up; with the opposite winding a point exactly on the boundary is outside.
     * <p>
     * A degenerate triangle has no inside, but its determinants still decide: with three collinear
     * vertices every point on their line counts as inside (its determinants are all zero), even
     * beyond the vertices, and with three coinciding vertices every point does.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @return <code>true</code> iff the point lies inside the triangle; <code>false</code>
     *        otherwise
     */
    public static boolean testPointTriangle(double pX, double pY, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        if (!org.joml2.internal.FmaSwitch.ON) return testPointTriangle_mulAdd(pX, pY, v0X, v0Y, v1X, v1Y, v2X, v2Y);
        double _t2 = pY - v1Y;
        double _t3 = v0X - v1X;
        double _t6 = pY - v2Y;
        double _t7 = v1X - v2X;
        double _t10 = pY - v0Y;
        double _t11 = v2X - v0X;
        double _t15 = -(_t2 * _t3);
        double _t16 = -(_t6 * _t7);
        double _t17 = -(_t10 * _t11);
        double _t24 = java.lang.Math.fma(pX - v1X, v0Y - v1Y, _t15) - java.lang.Math.fma(_t2, _t3, _t15);
        double _t25 = java.lang.Math.fma(pX - v2X, v1Y - v2Y, _t16) - java.lang.Math.fma(_t6, _t7, _t16);
        double _t26 = java.lang.Math.fma(pX - v0X, v2Y - v0Y, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        if ((_t24 < 0.0) && ((_t25 < 0.0) && (_t26 < 0.0))) return true;
        return (_t24 >= 0.0) && ((_t25 >= 0.0) && (_t26 >= 0.0));
    }

    /** {@code testPointTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testPointTriangle_mulAdd(double pX, double pY, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        double _t2 = pY - v1Y;
        double _t3 = v0X - v1X;
        double _t6 = pY - v2Y;
        double _t7 = v1X - v2X;
        double _t10 = pY - v0Y;
        double _t11 = v2X - v0X;
        double _t15 = -(_t2 * _t3);
        double _t16 = -(_t6 * _t7);
        double _t17 = -(_t10 * _t11);
        double _t24 = (pX - v1X) * (v0Y - v1Y) + _t15 - (_t2 * _t3 + _t15);
        double _t25 = (pX - v2X) * (v1Y - v2Y) + _t16 - (_t6 * _t7 + _t16);
        double _t26 = (pX - v0X) * (v2Y - v0Y) + _t17 - (_t10 * _t11 + _t17);
        if ((_t24 < 0.0) && ((_t25 < 0.0) && (_t26 < 0.0))) return true;
        return (_t24 >= 0.0) && ((_t25 >= 0.0) && (_t26 >= 0.0));
    }

    /**
     * Test whether the given point lies inside the triangle with the three given vertices.
     * <p>
     * The winding order does not matter for a point strictly inside the triangle: the point is
     * inside when the three edge determinants share a sign. The boundary is not symmetric, though,
     * because one branch of the test admits zero and the other does not. A point lying exactly on
     * an edge or exactly on a vertex is inside only when the vertices are wound so that interior
     * points give positive determinants, which is counter-clockwise when x points right and y
     * points up; with the opposite winding a point exactly on the boundary is outside.
     * <p>
     * A degenerate triangle has no inside, but its determinants still decide: with three collinear
     * vertices every point on their line counts as inside (its determinants are all zero), even
     * beyond the vertices, and with three coinciding vertices every point does.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param p the point to test
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @return <code>true</code> iff the point lies inside the triangle; <code>false</code>
     *        otherwise
     */
    public static boolean testPointTriangle(Double2R p, Double2R v0, Double2R v1, Double2R v2) {
        double[] pData = ((Double2Impl) p).data;
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        return testPointTriangle(pData[0], pData[1], v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1]);
    }

    /**
     * Test whether the ray with the given origin and direction intersects the axis-aligned box
     * given as its minimum and maximum corner.
     * <p>
     * The ray's direction does not need to be normalized - scaling it by a positive factor scales
     * all slab parameters alike and leaves the outcome unchanged. Only intersections at or in front
     * of the origin count, so this method returns <code>true</code> for a ray whose origin lies
     * inside the axis-aligned box, and <code>false</code> for a box that lies completely behind the
     * origin.
     * <p>
     * The slab intervals must overlap strictly, so a ray that only touches the box is not an
     * intersection: one grazing an edge or a corner, and one crossing a box that is flat - its
     * minimum equal to its maximum in one component - in a single point.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (minX, minY, minZ)} must not
     * exceed {@code (maxX, maxY, maxZ)} in any component.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param minX the x coordinate of the minimum corner of the axis-aligned box
     * @param minY the y coordinate of the minimum corner of the axis-aligned box
     * @param minZ the z coordinate of the minimum corner of the axis-aligned box
     * @param maxX the x coordinate of the maximum corner of the axis-aligned box
     * @param maxY the y coordinate of the maximum corner of the axis-aligned box
     * @param maxZ the z coordinate of the maximum corner of the axis-aligned box
     * @return <code>true</code> iff the ray intersects the axis-aligned box; <code>false</code>
     *        otherwise
     */
    public static boolean testRayAabb(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double _rcp0 = 1.0 / dirX;
        double _rcp1 = 1.0 / dirY;
        double _rcp2 = 1.0 / dirZ;
        double _t9 = (minX - originX) * _rcp0;
        double _t10 = (maxX - originX) * _rcp0;
        double _t11 = (minY - originY) * _rcp1;
        double _t12 = (maxY - originY) * _rcp1;
        double _t13 = (minZ - originZ) * _rcp2;
        double _t14 = (maxZ - originZ) * _rcp2;
        double _t15, _t18;
        if (_rcp0 >= 0.0) {
            _t15 = _t9;
            _t18 = _t10;
        } else {
            _t15 = _t10;
            _t18 = _t9;
        }
        double _t16, _t19;
        if (_rcp1 >= 0.0) {
            _t16 = _t11;
            _t19 = _t12;
        } else {
            _t16 = _t12;
            _t19 = _t11;
        }
        double _t17, _t20;
        if (_rcp2 >= 0.0) {
            _t17 = _t13;
            _t20 = _t14;
        } else {
            _t17 = _t14;
            _t20 = _t13;
        }
        double _t23 = _t15 < _t16 ? _t16 : _t15 != _t15 ? _t16 : _t15;
        double _t24 = _t18 > _t19 ? _t19 : _t18 != _t18 ? _t19 : _t18;
        double _t26 = _t24 > _t20 ? _t20 : _t24 != _t24 ? _t20 : _t24;
        if (!((_t23 < _t17 ? _t17 : _t23 != _t23 ? _t17 : _t23) < _t26)) return false;
        return _t26 >= 0.0;
    }

    /**
     * Test whether the ray with the given origin and direction intersects the axis-aligned box
     * given as its minimum and maximum corner.
     * <p>
     * The ray's direction does not need to be normalized - scaling it by a positive factor scales
     * all slab parameters alike and leaves the outcome unchanged. Only intersections at or in front
     * of the origin count, so this method returns <code>true</code> for a ray whose origin lies
     * inside the axis-aligned box, and <code>false</code> for a box that lies completely behind the
     * origin.
     * <p>
     * The slab intervals must overlap strictly, so a ray that only touches the box is not an
     * intersection: one grazing an edge or a corner, and one crossing a box that is flat - its
     * minimum equal to its maximum in one component - in a single point.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code min} must not exceed {@code max} in any
     * component.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @return <code>true</code> iff the ray intersects the axis-aligned box; <code>false</code>
     *        otherwise
     */
    public static boolean testRayAabb(Double3R origin, Double3R dir, Double3R min, Double3R max) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testRayAabb(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2]);
    }

    /**
     * Test whether the ray with the given origin and direction intersects the axis-aligned
     * rectangle given as its minimum corner and maximum corner.
     * <p>
     * A ray whose origin lies inside the axis-aligned rectangle counts as intersecting it. Only the
     * forward part of the ray is considered, so a rectangle lying entirely behind the origin is not
     * intersected, and the two slab intervals must overlap strictly: a ray that passes by the
     * rectangle touching one of its corners in a single point is not an intersection, and neither
     * is one crossing a rectangle that is flat - its minimum equal to its maximum in one component
     * - which it only touches.
     * <p>
     * A zero component in the direction is handled: the ray then runs parallel to one of the
     * rectangle's axes and can intersect it only when its origin already lies within the
     * rectangle's extent along that axis, in which case the remaining slab decides.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param minX the x coordinate of the minimum corner of the axis-aligned rectangle
     * @param minY the y coordinate of the minimum corner of the axis-aligned rectangle
     * @param maxX the x coordinate of the maximum corner of the axis-aligned rectangle
     * @param maxY the y coordinate of the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> iff the given ray intersects the axis-aligned rectangle;
     *        <code>false</code> otherwise
     */
    public static boolean testRayAar(double originX, double originY, double dirX, double dirY, double minX, double minY, double maxX, double maxY) {
        double _rcp0 = 1.0 / dirX;
        double _rcp1 = 1.0 / dirY;
        double _t6 = (minX - originX) * _rcp0;
        double _t7 = (maxX - originX) * _rcp0;
        double _t8 = (minY - originY) * _rcp1;
        double _t9 = (maxY - originY) * _rcp1;
        double _t10, _t12;
        if (_rcp0 >= 0.0) {
            _t10 = _t6;
            _t12 = _t7;
        } else {
            _t10 = _t7;
            _t12 = _t6;
        }
        double _t11, _t13;
        if (_rcp1 >= 0.0) {
            _t11 = _t8;
            _t13 = _t9;
        } else {
            _t11 = _t9;
            _t13 = _t8;
        }
        double _t15 = _t12 > _t13 ? _t13 : _t12 != _t12 ? _t13 : _t12;
        if (!((_t10 < _t11 ? _t11 : _t10 != _t10 ? _t11 : _t10) < _t15)) return false;
        return _t15 >= 0.0;
    }

    /**
     * Test whether the ray with the given origin and direction intersects the axis-aligned
     * rectangle given as its minimum corner and maximum corner.
     * <p>
     * A ray whose origin lies inside the axis-aligned rectangle counts as intersecting it. Only the
     * forward part of the ray is considered, so a rectangle lying entirely behind the origin is not
     * intersected, and the two slab intervals must overlap strictly: a ray that passes by the
     * rectangle touching one of its corners in a single point is not an intersection, and neither
     * is one crossing a rectangle that is flat - its minimum equal to its maximum in one component
     * - which it only touches.
     * <p>
     * A zero component in the direction is handled: the ray then runs parallel to one of the
     * rectangle's axes and can intersect it only when its origin already lies within the
     * rectangle's extent along that axis, in which case the remaining slab decides.
     * <p>
     * Reference: <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust
     * Ray-Box Intersection</a>
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> iff the given ray intersects the axis-aligned rectangle;
     *        <code>false</code> otherwise
     */
    public static boolean testRayAar(Double2R origin, Double2R dir, Double2R min, Double2R max) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testRayAar(originData[0], originData[1], dirData[0], dirData[1], minData[0], minData[1], maxData[0], maxData[1]);
    }

    /**
     * Test whether the ray with the given origin and normalized direction intersects the circle
     * with the given center and square radius.
     * <p>
     * The direction must be normalized: the kernel projects the vector from the origin to the
     * center onto it, and takes the 2D cross product of the direction with that vector as the
     * perpendicular distance from the center to the ray, which only holds for a unit direction. The
     * radius is passed squared.
     * <p>
     * An intersection is reported for a ray whose origin lies inside the circle. A ray that only
     * grazes the circle tangentially does not count, and neither does a circle lying entirely
     * behind the origin. The decision agrees with {@code intersectRayCircle}, but for a nearly
     * tangent ray far from the origin, where rounding can let the two differ.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code (dirX, dirY)} must have unit length; {@code radiusSquared} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> iff the ray intersects the circle
     */
    public static boolean testRayCircle(double originX, double originY, double dirX, double dirY, double centerX, double centerY, double radiusSquared) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = centerY - originY;
            double _t1 = centerX - originX;
            double _t3 = -(dirY * _t1);
            double _t6 = java.lang.Math.fma(dirX, _t0, _t3) - java.lang.Math.fma(dirY, _t1, _t3);
            if (!(_t6 * _t6 < radiusSquared)) return false;
            return java.lang.Math.fma(dirX, _t1, java.lang.Math.fma(dirY, _t0, Math.sqrt(java.lang.Math.fma(-_t6, _t6, radiusSquared)))) >= 0.0;
        } else {
            double _t0 = centerY - originY;
            double _t1 = centerX - originX;
            double _t3 = -(dirY * _t1);
            double _t6 = dirX * _t0 + _t3 - (dirY * _t1 + _t3);
            if (!(_t6 * _t6 < radiusSquared)) return false;
            return dirX * _t1 + (dirY * _t0 + Math.sqrt(radiusSquared - _t6 * _t6)) >= 0.0;
        }
    }

    /**
     * Test whether the ray with the given origin and normalized direction intersects the circle
     * with the given center and square radius.
     * <p>
     * The direction must be normalized: the kernel projects the vector from the origin to the
     * center onto it, and takes the 2D cross product of the direction with that vector as the
     * perpendicular distance from the center to the ray, which only holds for a unit direction. The
     * radius is passed squared.
     * <p>
     * An intersection is reported for a ray whose origin lies inside the circle. A ray that only
     * grazes the circle tangentially does not count, and neither does a circle lying entirely
     * behind the origin. The decision agrees with {@code intersectRayCircle}, but for a nearly
     * tangent ray far from the origin, where rounding can let the two differ.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> iff the ray intersects the circle
     */
    public static boolean testRayCircle(Double2R origin, Double2R dir, Double2R center, double radiusSquared) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] centerData = ((Double2Impl) center).data;
        return testRayCircle(originData[0], originData[1], dirData[0], dirData[1], centerData[0], centerData[1], radiusSquared);
    }

    /**
     * Test whether the given ray with the given origin and normalized direction intersects the
     * given sphere with the given center and square radius.
     * <p>
     * The ray's direction must be of unit length: the vector from the ray's origin to the sphere's
     * center is projected onto it without normalizing, and the squared length of its component
     * orthogonal to the direction is the squared distance from the center to the ray's line. The
     * radius is supplied already squared.
     * <p>
     * This method returns <code>true</code> for a ray whose origin lies inside the sphere, and
     * <code>false</code> when the whole sphere lies behind the ray's origin. The test is strict, so
     * a ray that only touches the sphere tangentially does not count as an intersection.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must have unit length; {@code radiusSquared} must not
     * be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param dirZ the z coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the ray intersects the sphere
     */
    public static boolean testRaySphere(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        if (!org.joml2.internal.FmaSwitch.ON) return testRaySphere_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared);
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t6 = java.lang.Math.fma(dirZ, _t0, java.lang.Math.fma(dirX, _t1, dirY * _t2));
        double _t7 = _t6 * 1.4901161193847656E-8;
        double _t8 = java.lang.Math.fma(-dirZ, _t6, _t0);
        double _t9 = java.lang.Math.fma(-dirX, _t6, _t1);
        double _t10 = java.lang.Math.fma(-dirY, _t6, _t2);
        double _t15 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        if (!(_t15 > _t7 * _t7 && _t15 < Double.POSITIVE_INFINITY)) return testRaySphere_degenerate_fma(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared);
        if (!(_t15 < radiusSquared)) return false;
        return Math.sqrt(radiusSquared - _t15) + _t6 >= 0.0;
    }

    /** {@code testRaySphere} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testRaySphere_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t6 = dirZ * _t0 + (dirX * _t1 + dirY * _t2);
        double _t7 = _t6 * 1.4901161193847656E-8;
        double _t8 = _t0 - dirZ * _t6;
        double _t9 = _t1 - dirX * _t6;
        double _t10 = _t2 - dirY * _t6;
        double _t15 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        if (!(_t15 > _t7 * _t7 && _t15 < Double.POSITIVE_INFINITY)) return testRaySphere_degenerate_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared);
        if (!(_t15 < radiusSquared)) return false;
        return Math.sqrt(radiusSquared - _t15) + _t6 >= 0.0;
    }

    /** Out-of-range path of {@code testRaySphere}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static boolean testRaySphere_degenerate_fma(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t3 = detCold(dirX, dirY, _t1, _t2);
        double _t4 = detCold(dirZ, dirX, _t0, _t1);
        double _t5 = detCold(dirY, dirZ, _t2, _t0);
        double _t7 = _t4 * _t4;
        double _t17 = dirZ == 0.0 ? java.lang.Math.fma(_t0, _t0, _t3 * _t3) : dirY == 0.0 ? java.lang.Math.fma(_t2, _t2, _t7) : dirX == 0.0 ? java.lang.Math.fma(_t1, _t1, _t5 * _t5) : java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t5, _t5, _t7));
        if (!(_t17 < radiusSquared)) return false;
        return Math.sqrt(radiusSquared - _t17) + java.lang.Math.fma(dirZ, _t0, java.lang.Math.fma(dirX, _t1, dirY * _t2)) >= 0.0;
    }

    /** Out-of-range path of {@code testRaySphere}: it leaves here when a value its fast formula needs is zero, NaN or outside the normal floating-point range; reached only through it. */
    private static boolean testRaySphere_degenerate_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double centerX, double centerY, double centerZ, double radiusSquared) {
        double _t0 = centerZ - originZ;
        double _t1 = centerX - originX;
        double _t2 = centerY - originY;
        double _t3 = detCold(dirX, dirY, _t1, _t2);
        double _t4 = detCold(dirZ, dirX, _t0, _t1);
        double _t5 = detCold(dirY, dirZ, _t2, _t0);
        double _t7 = _t4 * _t4;
        double _t17 = dirZ == 0.0 ? _t0 * _t0 + _t3 * _t3 : dirY == 0.0 ? _t2 * _t2 + _t7 : dirX == 0.0 ? _t1 * _t1 + _t5 * _t5 : _t3 * _t3 + (_t5 * _t5 + _t7);
        if (!(_t17 < radiusSquared)) return false;
        return Math.sqrt(radiusSquared - _t17) + (dirZ * _t0 + (dirX * _t1 + dirY * _t2)) >= 0.0;
    }

    /**
     * Test whether the given ray with the given origin and normalized direction intersects the
     * given sphere with the given center and square radius.
     * <p>
     * The ray's direction must be of unit length: the vector from the ray's origin to the sphere's
     * center is projected onto it without normalizing, and the squared length of its component
     * orthogonal to the direction is the squared distance from the center to the ray's line. The
     * radius is supplied already squared.
     * <p>
     * This method returns <code>true</code> for a ray whose origin lies inside the sphere, and
     * <code>false</code> when the whole sphere lies behind the ray's origin. The test is strict, so
     * a ray that only touches the sphere tangentially does not count as an intersection.
     * <p>
     * Reference: <a
     * href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">http://www.scratchapixel.com/</a>
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> iff the ray intersects the sphere
     */
    public static boolean testRaySphere(Double3R origin, Double3R dir, Double3R center, double radiusSquared) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] centerData = ((Double3Impl) center).data;
        return testRaySphere(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /** Private tail of {@code testRayTriangle}; reached only through it. */
    private static boolean testRayTriangle_s2e3d9cfd_tail_fma(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_t3, _t22, _t5 * _t23));
        double _t33_inv = 1.0 / _t33;
        double _t34 = java.lang.Math.fma(_t6, _t21, java.lang.Math.fma(_t7, _t22, _t8 * _t23));
        double _t35 = java.lang.Math.fma(dirZ, _t26, java.lang.Math.fma(dirX, _t27, dirY * _t28));
        double _t36 = _t34 * _t33_inv;
        if (!(Math.abs(_t33) >= epsilon)) return false;
        if (!(_t36 >= 0.0)) return false;
        if (!(_t36 <= 1.0)) return false;
        if (!(_t35 * _t33_inv >= 0.0)) return false;
        if (!((_t35 + _t34) * _t33_inv <= 1.0)) return false;
        return java.lang.Math.fma(_t4, _t26, java.lang.Math.fma(_t2, _t27, _t1 * _t28)) * _t33_inv >= epsilon;
    }

    /** Private tail of {@code testRayTriangle}; reached only through it. */
    private static boolean testRayTriangle_s2e3d9cfd_tail_mulAdd(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = _t0 * _t21 + (_t3 * _t22 + _t5 * _t23);
        double _t33_inv = 1.0 / _t33;
        double _t34 = _t6 * _t21 + (_t7 * _t22 + _t8 * _t23);
        double _t35 = dirZ * _t26 + (dirX * _t27 + dirY * _t28);
        double _t36 = _t34 * _t33_inv;
        if (!(Math.abs(_t33) >= epsilon)) return false;
        if (!(_t36 >= 0.0)) return false;
        if (!(_t36 <= 1.0)) return false;
        if (!(_t35 * _t33_inv >= 0.0)) return false;
        if (!((_t35 + _t34) * _t33_inv <= 1.0)) return false;
        return (_t4 * _t26 + (_t2 * _t27 + _t1 * _t28)) * _t33_inv >= epsilon;
    }

    /**
     * Test whether the ray with the given origin and direction intersects the triangle formed by
     * the three given vertices.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * The winding order of the triangle is not taken into account, so a ray hits a front-facing
     * triangle exactly as it hits a back-facing one; use {@code testRayTriangleFront} to cull back
     * faces. Only intersections at a parameter <i>t</i> of at least {@code epsilon} in the ray
     * equation <i>p(t) = origin + t * dir</i> count, so a triangle behind the origin - or too close
     * in front of it - is missed.
     * <p>
     * The direction need not be normalized. Its length sets the unit of <i>t</i> and scales the
     * determinant, and thereby shifts what {@code epsilon} means for both of its roles.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon a small positive tolerance, used twice: the ray counts as parallel to the
     *        triangle's plane when the absolute determinant falls below it, and it is also the
     *        smallest value of <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> accepted
     *        as a hit
     * @return <code>true</code> iff the ray intersects the triangle, front face or back face
     */
    public static boolean testRayTriangle(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return testRayTriangle_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return testRayTriangle_s2e3d9cfd_tail_fma(_t0, java.lang.Math.fma(dirX, _t1, -(dirY * _t2)), _t3, java.lang.Math.fma(dirY, _t4, -(dirZ * _t1)), _t5, java.lang.Math.fma(dirZ, _t2, -(dirX * _t4)), _t6, _t7, _t8, dirZ, java.lang.Math.fma(_t7, _t5, -(_t8 * _t3)), dirX, java.lang.Math.fma(_t8, _t0, -(_t6 * _t5)), dirY, java.lang.Math.fma(_t6, _t3, -(_t7 * _t0)), epsilon, _t4, _t2, _t1);
    }

    /** {@code testRayTriangle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testRayTriangle_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return testRayTriangle_s2e3d9cfd_tail_mulAdd(_t0, dirX * _t1 - dirY * _t2, _t3, dirY * _t4 - dirZ * _t1, _t5, dirZ * _t2 - dirX * _t4, _t6, _t7, _t8, dirZ, _t7 * _t5 - _t8 * _t3, dirX, _t8 * _t0 - _t6 * _t5, dirY, _t6 * _t3 - _t7 * _t0, epsilon, _t4, _t2, _t1);
    }

    /**
     * Test whether the ray with the given origin and direction intersects the triangle formed by
     * the three given vertices.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * The winding order of the triangle is not taken into account, so a ray hits a front-facing
     * triangle exactly as it hits a back-facing one; use {@code testRayTriangleFront} to cull back
     * faces. Only intersections at a parameter <i>t</i> of at least {@code epsilon} in the ray
     * equation <i>p(t) = origin + t * dir</i> count, so a triangle behind the origin - or too close
     * in front of it - is missed.
     * <p>
     * The direction need not be normalized. Its length sets the unit of <i>t</i> and scales the
     * determinant, and thereby shifts what {@code epsilon} means for both of its roles.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the first vertex
     * @param v1 the second vertex
     * @param v2 the third vertex
     * @param epsilon a small positive tolerance, used twice: the ray counts as parallel to the
     *        triangle's plane when the absolute determinant falls below it, and it is also the
     *        smallest value of <i>t</i> in the ray equation <i>p(t) = origin + t * dir</i> accepted
     *        as a hit
     * @return <code>true</code> iff the ray intersects the triangle, front face or back face
     */
    public static boolean testRayTriangle(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testRayTriangle(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /** Private tail of {@code testRayTriangleFront}; reached only through it. */
    private static boolean testRayTriangleFront_s2e3d9cfd_tail_fma(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = java.lang.Math.fma(_t0, _t21, java.lang.Math.fma(_t3, _t22, _t5 * _t23));
        double _t34 = java.lang.Math.fma(_t6, _t21, java.lang.Math.fma(_t7, _t22, _t8 * _t23));
        double _t35 = java.lang.Math.fma(dirZ, _t26, java.lang.Math.fma(dirX, _t27, dirY * _t28));
        if (!(_t33 >= epsilon)) return false;
        if (!(_t34 >= 0.0)) return false;
        if (!(_t34 <= _t33)) return false;
        if (!(_t35 >= 0.0)) return false;
        if (!(_t35 + _t34 <= _t33)) return false;
        return java.lang.Math.fma(_t4, _t26, java.lang.Math.fma(_t2, _t27, _t1 * _t28)) / _t33 >= epsilon;
    }

    /** Private tail of {@code testRayTriangleFront}; reached only through it. */
    private static boolean testRayTriangleFront_s2e3d9cfd_tail_mulAdd(double _t0, double _t21, double _t3, double _t22, double _t5, double _t23, double _t6, double _t7, double _t8, double dirZ, double _t26, double dirX, double _t27, double dirY, double _t28, double epsilon, double _t4, double _t2, double _t1) {
        double _t33 = _t0 * _t21 + (_t3 * _t22 + _t5 * _t23);
        double _t34 = _t6 * _t21 + (_t7 * _t22 + _t8 * _t23);
        double _t35 = dirZ * _t26 + (dirX * _t27 + dirY * _t28);
        if (!(_t33 >= epsilon)) return false;
        if (!(_t34 >= 0.0)) return false;
        if (!(_t34 <= _t33)) return false;
        if (!(_t35 >= 0.0)) return false;
        if (!(_t35 + _t34 <= _t33)) return false;
        return (_t4 * _t26 + (_t2 * _t27 + _t1 * _t28)) / _t33 >= epsilon;
    }

    /**
     * Test whether the ray with the given origin and the given direction intersects the frontface
     * of the triangle consisting of the three vertices <code>v0</code>, <code>v1</code> and
     * <code>v2</code>.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This test implements backface culling, that is, it will return <code>false</code> when the
     * triangle is in clockwise winding order assuming a <i>right-handed</i> coordinate system when
     * seen along the ray's direction, even if the ray intersects the triangle. This is in
     * compliance with how OpenGL handles backface culling with default frontface/backface settings.
     * <p>
     * The given <code>epsilon</code> is used twice: the determinant must be at least
     * <code>epsilon</code>, which rejects rays that are parallel to or hit the back of the
     * triangle, and the ray parameter <i>t</i> must be at least <code>epsilon</code>, which rejects
     * intersections behind the ray's origin and closer to it than <code>epsilon</code> (at it, too,
     * for a positive <code>epsilon</code>). The direction does not need to be normalized, but
     * neither threshold is scale-free: the determinant grows with the direction's length and
     * <i>t</i> is measured in units of that length, so the same <code>epsilon</code> means
     * different things for differently scaled directions.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code epsilon} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the position of the first vertex
     * @param v0Y the y coordinate of the position of the first vertex
     * @param v0Z the z coordinate of the position of the first vertex
     * @param v1X the x coordinate of the position of the second vertex
     * @param v1Y the y coordinate of the position of the second vertex
     * @param v1Z the z coordinate of the position of the second vertex
     * @param v2X the x coordinate of the position of the third vertex
     * @param v2Y the y coordinate of the position of the third vertex
     * @param v2Z the z coordinate of the position of the third vertex
     * @param epsilon a small epsilon, used both as the smallest accepted determinant and as the
     *        smallest accepted value of the ray parameter <i>t</i>
     * @return <code>true</code> iff the ray intersects the frontface of the triangle
     */
    public static boolean testRayTriangleFront(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return testRayTriangleFront_mulAdd(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return testRayTriangleFront_s2e3d9cfd_tail_fma(_t0, java.lang.Math.fma(dirX, _t1, -(dirY * _t2)), _t3, java.lang.Math.fma(dirY, _t4, -(dirZ * _t1)), _t5, java.lang.Math.fma(dirZ, _t2, -(dirX * _t4)), _t6, _t7, _t8, dirZ, java.lang.Math.fma(_t7, _t5, -(_t8 * _t3)), dirX, java.lang.Math.fma(_t8, _t0, -(_t6 * _t5)), dirY, java.lang.Math.fma(_t6, _t3, -(_t7 * _t0)), epsilon, _t4, _t2, _t1);
    }

    /** {@code testRayTriangleFront} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static boolean testRayTriangleFront_mulAdd(double originX, double originY, double originZ, double dirX, double dirY, double dirZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        double _t0 = v1Z - v0Z;
        double _t1 = v2Y - v0Y;
        double _t2 = v2X - v0X;
        double _t3 = v1X - v0X;
        double _t4 = v2Z - v0Z;
        double _t5 = v1Y - v0Y;
        double _t6 = originZ - v0Z;
        double _t7 = originX - v0X;
        double _t8 = originY - v0Y;
        return testRayTriangleFront_s2e3d9cfd_tail_mulAdd(_t0, dirX * _t1 - dirY * _t2, _t3, dirY * _t4 - dirZ * _t1, _t5, dirZ * _t2 - dirX * _t4, _t6, _t7, _t8, dirZ, _t7 * _t5 - _t8 * _t3, dirX, _t8 * _t0 - _t6 * _t5, dirY, _t6 * _t3 - _t7 * _t0, epsilon, _t4, _t2, _t1);
    }

    /**
     * Test whether the ray with the given origin and the given direction intersects the frontface
     * of the triangle consisting of the three vertices <code>v0</code>, <code>v1</code> and
     * <code>v2</code>.
     * <p>
     * This is an implementation of the <a
     * href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle
     * Intersection</a> method.
     * <p>
     * This test implements backface culling, that is, it will return <code>false</code> when the
     * triangle is in clockwise winding order assuming a <i>right-handed</i> coordinate system when
     * seen along the ray's direction, even if the ray intersects the triangle. This is in
     * compliance with how OpenGL handles backface culling with default frontface/backface settings.
     * <p>
     * The given <code>epsilon</code> is used twice: the determinant must be at least
     * <code>epsilon</code>, which rejects rays that are parallel to or hit the back of the
     * triangle, and the ray parameter <i>t</i> must be at least <code>epsilon</code>, which rejects
     * intersections behind the ray's origin and closer to it than <code>epsilon</code> (at it, too,
     * for a positive <code>epsilon</code>). The direction does not need to be normalized, but
     * neither threshold is scale-free: the determinant grows with the direction's length and
     * <i>t</i> is measured in units of that length, so the same <code>epsilon</code> means
     * different things for differently scaled directions.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code epsilon} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon a small epsilon, used both as the smallest accepted determinant and as the
     *        smallest accepted value of the ray parameter <i>t</i>
     * @return <code>true</code> iff the ray intersects the frontface of the triangle
     */
    public static boolean testRayTriangleFront(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testRayTriangleFront(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether two spheres, given by their centers and the squares of their radii, intersect.
     * <p>
     * Both radii are passed squared and the whole test is carried out in squared quantities, so no
     * square root is taken. It is exact and inclusive: spheres that touch in a single point count
     * as intersecting, and an intersection is also reported when one sphere completely contains the
     * other.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param aX the x coordinate of the first sphere's center
     * @param aY the y coordinate of the first sphere's center
     * @param aZ the z coordinate of the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param bX the x coordinate of the second sphere's center
     * @param bY the y coordinate of the second sphere's center
     * @param bZ the z coordinate of the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @return <code>true</code> iff both spheres intersect
     */
    public static boolean testSphereSphere(double aX, double aY, double aZ, double radiusSquaredA, double bX, double bY, double bZ, double radiusSquaredB) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = bX - aX;
            double _t1 = bY - aY;
            double _t2 = bZ - aZ;
            double _t6 = java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, -radiusSquaredA - radiusSquaredB)));
            if (_t6 <= 0.0) return true;
            return _t6 * _t6 <= 4.0 * radiusSquaredA * radiusSquaredB;
        } else {
            double _t0 = bX - aX;
            double _t1 = bY - aY;
            double _t2 = bZ - aZ;
            double _t6 = _t0 * _t0 + (_t1 * _t1 + (_t2 * _t2 + (-radiusSquaredA - radiusSquaredB)));
            if (_t6 <= 0.0) return true;
            return _t6 * _t6 <= 4.0 * radiusSquaredA * radiusSquaredB;
        }
    }

    /**
     * Test whether two spheres, given by their centers and the squares of their radii, intersect.
     * <p>
     * Both radii are passed squared and the whole test is carried out in squared quantities, so no
     * square root is taken. It is exact and inclusive: spheres that touch in a single point count
     * as intersecting, and an intersection is also reported when one sphere completely contains the
     * other.
     * <p>
     * Reference: <a
     * href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">http://gamedev.stackexchange.com</a>
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not be
     * negative.
     *
     * @param a the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param b the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @return <code>true</code> iff both spheres intersect
     */
    public static boolean testSphereSphere(Double3R a, double radiusSquaredA, Double3R b, double radiusSquaredB) {
        double[] aData = ((Double3Impl) a).data;
        double[] bData = ((Double3Impl) b).data;
        return testSphereSphere(aData[0], aData[1], aData[2], radiusSquaredA, bData[0], bData[1], bData[2], radiusSquaredB);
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
