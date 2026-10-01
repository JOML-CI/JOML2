// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.opssimd;

import jdk.incubator.vector.*;
import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;
import org.joml2.internal.simd.*;

/**
 * Vector-API isolation cell for {@link Double4x4Ops}: every
 * {@code jdk.incubator.vector} reference of the Ops family lives in this class,
 * which is loaded and initialized only behind {@code SimdSupport.VECTOR_API}
 * guards - {@code Double4x4Ops} and its kernel siblings link
 * and run without the incubator module. Not public API.
 */
public final class Double4x4OpsSimd {
    private Double4x4OpsSimd() {}
    private static final VectorSpecies<Double> SIMD_SPECIES = DoubleVector.SPECIES_256;
    private static final int PREFERRED_LANES = DoubleVector.SPECIES_PREFERRED.length();

    public static double[] invertPerspective(double[] dest, int destOffset, double[] src, int srcOffset) {
        double _self23 = src[srcOffset + 14];
        double _self32 = src[srcOffset + 11];
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        var _c1 = _sv0.withLane(1, 1.0 / src[srcOffset + 5]);
        var _c3 = DoubleVector.zero(SIMD_SPECIES).withLane(2, _self32).withLane(3, -(src[srcOffset + 10] * _self32 / _self23));
        _sv0.withLane(0, 1.0 / src[srcOffset]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv0.withLane(3, 1.0 / _self23).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] invertPerspectiveViewMat3x4(double[] dest, int destOffset, double[] src, int srcOffset, double[] view, int viewOffset) {
        if (SimdSupport.USE_FMA) return invertPerspectiveViewMat3x4_fma(dest, destOffset, src, srcOffset, view, viewOffset);
        return invertPerspectiveViewMat3x4_mulAdd(dest, destOffset, src, srcOffset, view, viewOffset);
    }

    public static double[] invertPerspectiveViewMat3x4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] view, int viewOffset) {
        double _view23 = view[viewOffset + 11];
        double _view03 = view[viewOffset + 3];
        double _view13 = view[viewOffset + 7];
        double _self32 = src[srcOffset + 11];
        double _rcp2 = 1.0 / src[srcOffset + 14];
        double _sp0 = _rcp2 * src[srcOffset + 10] * _self32;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset + 8);
        var _sv3 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _view23), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _view03), _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _view13))));
        var _c1 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / src[srcOffset + 5])).withLane(3, 0.0);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / src[srcOffset])).withLane(3, 0.0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv3.withLane(3, 1.0).mul(DoubleVector.broadcast(_SIMD_SPECIES, -_rcp2).withLane(3, _rcp2)).intoArray(dest, destOffset + 8);
        _sv3.fma(DoubleVector.broadcast(_SIMD_SPECIES, _sp0), DoubleVector.broadcast(_SIMD_SPECIES, _self32).mul(_sv2)).withLane(3, -_sp0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] invertPerspectiveViewMat3x4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] view, int viewOffset) {
        double _view23 = view[viewOffset + 11];
        double _view03 = view[viewOffset + 3];
        double _view13 = view[viewOffset + 7];
        double _self32 = src[srcOffset + 11];
        double _rcp2 = 1.0 / src[srcOffset + 14];
        double _sp0 = _rcp2 * src[srcOffset + 10] * _self32;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, view, viewOffset + 8);
        var _sv3 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _view23)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _view03)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _view13))));
        var _c1 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / src[srcOffset + 5])).withLane(3, 0.0);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / src[srcOffset])).withLane(3, 0.0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv3.withLane(3, 1.0).mul(DoubleVector.broadcast(_SIMD_SPECIES, -_rcp2).withLane(3, _rcp2)).intoArray(dest, destOffset + 8);
        _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, _sp0)).add(DoubleVector.broadcast(_SIMD_SPECIES, _self32).mul(_sv2)).withLane(3, -_sp0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] add(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] negate(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).neg().intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] sub(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).sub(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] set(double[] dest, int destOffset, double[] v, int vOffset) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, v, vOffset + _li * 4).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] withTranslation(double[] dest, int destOffset, double[] src, int srcOffset, double tX, double tY, double tZ) {
        double _self33 = src[srcOffset + 15];
        var _vcp0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _vcp1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _vcp2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        _vcp0.intoArray(dest, destOffset);
        _vcp1.intoArray(dest, destOffset + 4);
        _vcp2.intoArray(dest, destOffset + 8);
        dest[destOffset + 12] = tX;
        dest[destOffset + 13] = tY;
        dest[destOffset + 14] = tZ;
        dest[destOffset + 15] = _self33;
        return dest;
    }

    public static double[] withTranslation(double[] dest, int destOffset, double[] src, int srcOffset, double[] t, int tOffset) {
        double _tx = t[tOffset];
        double _ty = t[tOffset + 1];
        double _tz = t[tOffset + 2];
        double _self33 = src[srcOffset + 15];
        var _vcp0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _vcp1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _vcp2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        _vcp0.intoArray(dest, destOffset);
        _vcp1.intoArray(dest, destOffset + 4);
        _vcp2.intoArray(dest, destOffset + 8);
        dest[destOffset + 12] = _tx;
        dest[destOffset + 13] = _ty;
        dest[destOffset + 14] = _tz;
        dest[destOffset + 15] = _self33;
        return dest;
    }

    public static double[] lerp(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static double[] lerp_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        for (int _li = 0; _li < 4; _li++) {
            int _lo1 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, t).fma(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).sub(DoubleVector.fromArray(SIMD_SPECIES, src, _lo1)), DoubleVector.fromArray(SIMD_SPECIES, src, _lo1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] lerp_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        for (int _li = 0; _li < 4; _li++) {
            int _lo1 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, t).mul(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).sub(DoubleVector.fromArray(SIMD_SPECIES, src, _lo1))).add(DoubleVector.fromArray(SIMD_SPECIES, src, _lo1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mul_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mul_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static double[] mul_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = rightOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 3]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 2]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] mul_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = rightOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 3]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 2]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, right[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] mulMat2x2(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat2x2_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x2_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static double[] mulMat2x2_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).mul(_sv1));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat2x2_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).mul(_sv1));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat2x3(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat2x3_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x3_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static double[] mulMat2x3_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).mul(_sv1));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 4]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 5]).fma(_sv1, DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat2x3_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).mul(_sv1));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 4]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 5]).mul(_sv1).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat3x3(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat3x3_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat3x3_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static double[] mulMat3x3_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 5]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 4]).mul(_sv2)));
        var _c2 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 8]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 6]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 7]).mul(_sv2)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv2))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat3x3_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 5]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 3]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 4]).mul(_sv2)));
        var _c2 = DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 8]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 6]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 7]).mul(_sv2)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, right[rightOffset + 1]).mul(_sv2))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulMat3x4(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat3x4_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat3x4_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static double[] mulMat3x4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        mulMat3x4_fma_sb641010c_v(dest, destOffset, src, srcOffset, right[rightOffset + 8], right[rightOffset], right[rightOffset + 4], right[rightOffset + 9], right[rightOffset + 1], right[rightOffset + 5], right[rightOffset + 10], right[rightOffset + 2], right[rightOffset + 6], right[rightOffset + 3], right[rightOffset + 7], right[rightOffset + 11]);
        return dest;
    }

    private static void mulMat3x4_fma_sb641010c_v(double[] dest, int destOffset, double[] src, int srcOffset, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8, double _h9, double _h10, double _h11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h9).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, _h10).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, _h11).fma(_sv0, DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _h0).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, _h1).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, _h2).mul(_sv2))).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _h3).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, _h4).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv2))).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _h6).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, _h7).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, _h8).mul(_sv2))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] mulMat3x4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] right, int rightOffset) {
        mulMat3x4_mulAdd_s2aee6a03_v(dest, destOffset, src, srcOffset, right[rightOffset + 8], right[rightOffset], right[rightOffset + 4], right[rightOffset + 9], right[rightOffset + 1], right[rightOffset + 5], right[rightOffset + 10], right[rightOffset + 2], right[rightOffset + 6], right[rightOffset + 3], right[rightOffset + 7], right[rightOffset + 11]);
        return dest;
    }

    private static void mulMat3x4_mulAdd_s2aee6a03_v(double[] dest, int destOffset, double[] src, int srcOffset, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8, double _h9, double _h10, double _h11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h9).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, _h10).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, _h11).mul(_sv0).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _h0).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, _h2).mul(_sv2))).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, _h4).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv2))).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _h6).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, _h7).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, _h8).mul(_sv2))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] preMul(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMul_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMul_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static double[] preMul_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 12);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 4);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]), _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]))))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preMul_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 12);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, other, otherOffset + 4);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3])).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2])).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0])).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]))))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preMulMat3x3(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat3x3_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat3x3_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static double[] preMulMat3x3_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _other02 = other[otherOffset + 6];
        double _other12 = other[otherOffset + 7];
        double _other22 = other[otherOffset + 8];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other20 = other[otherOffset + 2];
        double _other01 = other[otherOffset + 3];
        double _other11 = other[otherOffset + 4];
        double _other21 = other[otherOffset + 5];
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other02).withLane(1, _other12).withLane(2, _other22);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other00).withLane(1, _other10).withLane(2, _other20);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other01).withLane(1, _other11).withLane(2, _other21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]), DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preMulMat3x3_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        double _other02 = other[otherOffset + 6];
        double _other12 = other[otherOffset + 7];
        double _other22 = other[otherOffset + 8];
        double _other00 = other[otherOffset];
        double _other10 = other[otherOffset + 1];
        double _other20 = other[otherOffset + 2];
        double _other01 = other[otherOffset + 3];
        double _other11 = other[otherOffset + 4];
        double _other21 = other[otherOffset + 5];
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other02).withLane(1, _other12).withLane(2, _other22);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other00).withLane(1, _other10).withLane(2, _other20);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other01).withLane(1, _other11).withLane(2, _other21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2])).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0])).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1])).add(DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preMulMat3x4(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat3x4_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat3x4_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static double[] preMulMat3x4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        preMulMat3x4_fma_s962320cd_v(dest, destOffset, src, srcOffset, other[otherOffset + 3], other[otherOffset + 7], other[otherOffset + 11], other[otherOffset + 2], other[otherOffset + 6], other[otherOffset + 10], other[otherOffset], other[otherOffset + 4], other[otherOffset + 8], other[otherOffset + 1], other[otherOffset + 5], other[otherOffset + 9]);
        return dest;
    }

    private static void preMulMat3x4_fma_s962320cd_v(double[] dest, int destOffset, double[] src, int srcOffset, double _other03, double _other13, double _other23, double _other02, double _other12, double _other22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other03).withLane(1, _other13).withLane(2, _other23).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other02).withLane(1, _other12).withLane(2, _other22);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other00).withLane(1, _other10).withLane(2, _other20);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other01).withLane(1, _other11).withLane(2, _other21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]), _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]))))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preMulMat3x4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        preMulMat3x4_mulAdd_s8b673d70_v(dest, destOffset, src, srcOffset, other[otherOffset + 3], other[otherOffset + 7], other[otherOffset + 11], other[otherOffset + 2], other[otherOffset + 6], other[otherOffset + 10], other[otherOffset], other[otherOffset + 4], other[otherOffset + 8], other[otherOffset + 1], other[otherOffset + 5], other[otherOffset + 9]);
        return dest;
    }

    private static void preMulMat3x4_mulAdd_s8b673d70_v(double[] dest, int destOffset, double[] src, int srcOffset, double _other03, double _other13, double _other23, double _other02, double _other12, double _other22, double _other00, double _other10, double _other20, double _other01, double _other11, double _other21) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other03).withLane(1, _other13).withLane(2, _other23).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other02).withLane(1, _other12).withLane(2, _other22);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other00).withLane(1, _other10).withLane(2, _other20);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _other01).withLane(1, _other11).withLane(2, _other21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3])).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2])).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0])).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]))))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] addScaled(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double weight) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, weight);
    }

    public static double[] addScaled_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double weight) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.broadcast(SIMD_SPECIES, weight).fma(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] addScaled_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double weight) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.broadcast(SIMD_SPECIES, weight).mul(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4)).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] makeOuterProduct(double[] dest, int destOffset, double colX, double colY, double colZ, double colW, double rowX, double rowY, double rowZ, double rowW) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, colX).withLane(1, colY).withLane(2, colZ).withLane(3, colW);
        _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, rowX)).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, rowY)).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, rowZ)).intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, rowW)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeOuterProduct(double[] dest, int destOffset, double[] col, int colOffset, double[] row, int rowOffset) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, col, colOffset);
        var _c1 = _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 1]));
        var _c2 = _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 2]));
        var _c3 = _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 3]));
        _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] arcball(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double centerX, double centerY, double centerZ, double angleX, double angleY) {
        if (SimdSupport.USE_FMA) return arcball_fma(dest, destOffset, src, srcOffset, radius, centerX, centerY, centerZ, angleX, angleY);
        return arcball_mulAdd(dest, destOffset, src, srcOffset, radius, centerX, centerY, centerZ, angleX, angleY);
    }

    public static double[] arcball_fma(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double centerX, double centerY, double centerZ, double angleX, double angleY) {
        double _t0 = Math.cosWithSin(angleY);
        double _t1 = Math.cosWithSin(angleX);
        double _t2 = Math.sinWithCos(angleX);
        double _t3 = Math.sinWithCos(angleY);
        double _t22 = java.lang.Math.fma(centerX, _t3, -(centerZ * _t0));
        arcball_fma_se525cb58_v(dest, destOffset, src, srcOffset, _t0, _t1, _t2, _t3, -_t2, -_t3, java.lang.Math.fma(-centerZ, _t3, -(centerX * _t0)), java.lang.Math.fma(-_t22, _t2, -(centerY * _t1)), java.lang.Math.fma(_t22, _t1, java.lang.Math.fma(-centerY, _t2, -radius)));
        return dest;
    }

    private static void arcball_fma_se525cb58_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _t1);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.fma(_sv3, _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)));
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv4.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h4), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.fma(_sv1, _sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1))).intoArray(dest, destOffset);
        _sv4.fma(_sv3, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3), _sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] arcball_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double centerX, double centerY, double centerZ, double angleX, double angleY) {
        double _t0 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        arcball_mulAdd_s8516c9eb_v(dest, destOffset, src, srcOffset, radius, centerX, centerY, centerZ, _t0, Math.cosWithSin(angleX), Math.sinWithCos(angleX), _t3, centerX * _t3 - centerZ * _t0);
        return dest;
    }

    private static void arcball_mulAdd_s8516c9eb_v(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double centerX, double centerY, double centerZ, double _t0, double _t1, double _t2, double _t3, double _t22) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _t1);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.mul(_sv3).add(_sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)));
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -centerZ * _t3 - centerX * _t0)).add(_sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t22 * _t2 - centerY * _t1)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t22 * _t1 + (-centerY * _t2 - radius))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).add(_sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t3))).intoArray(dest, destOffset);
        _sv4.mul(_sv3).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)).add(_sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] arcball(double[] dest, int destOffset, double[] src, int srcOffset, double[] center, int centerOffset, double radius, double angleX, double angleY) {
        if (SimdSupport.USE_FMA) return arcball_fma(dest, destOffset, src, srcOffset, center, centerOffset, radius, angleX, angleY);
        return arcball_mulAdd(dest, destOffset, src, srcOffset, center, centerOffset, radius, angleX, angleY);
    }

    public static double[] arcball_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] center, int centerOffset, double radius, double angleX, double angleY) {
        double _centerz = center[centerOffset + 2];
        double _centerx = center[centerOffset];
        double _t0 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        arcball_fma_sc3f821b4_v(dest, destOffset, src, srcOffset, radius, _centerz, _centerx, center[centerOffset + 1], _t0, Math.cosWithSin(angleX), Math.sinWithCos(angleX), _t3, java.lang.Math.fma(_centerx, _t3, -(_centerz * _t0)));
        return dest;
    }

    private static void arcball_fma_sc3f821b4_v(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double _centerz, double _centerx, double _centery, double _t0, double _t1, double _t2, double _t3, double _t22) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _t1);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.fma(_sv3, _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)));
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_centerz, _t3, -(_centerx * _t0))), _sv4.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t22, _t2, -(_centery * _t1))), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t22, _t1, java.lang.Math.fma(-_centery, _t2, -radius))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.fma(_sv1, _sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t3))).intoArray(dest, destOffset);
        _sv4.fma(_sv3, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3), _sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] arcball_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] center, int centerOffset, double radius, double angleX, double angleY) {
        double _centerz = center[centerOffset + 2];
        double _centerx = center[centerOffset];
        double _t0 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        arcball_mulAdd_s21d64c9_v(dest, destOffset, src, srcOffset, radius, _centerz, _centerx, center[centerOffset + 1], _t0, Math.cosWithSin(angleX), Math.sinWithCos(angleX), _t3, _centerx * _t3 - _centerz * _t0);
        return dest;
    }

    private static void arcball_mulAdd_s21d64c9_v(double[] dest, int destOffset, double[] src, int srcOffset, double radius, double _centerz, double _centerx, double _centery, double _t0, double _t1, double _t2, double _t3, double _t22) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _t1);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.mul(_sv3).add(_sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)));
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_centerz * _t3 - _centerx * _t0)).add(_sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t22 * _t2 - _centery * _t1)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t22 * _t1 + (-_centery * _t2 - radius))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).add(_sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t3))).intoArray(dest, destOffset);
        _sv4.mul(_sv3).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)).add(_sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] axonometricDimetric(double[] dest, int destOffset, double[] src, int srcOffset, double alpha) {
        if (SimdSupport.USE_FMA) return axonometricDimetric_fma(dest, destOffset, src, srcOffset, alpha);
        return axonometricDimetric_mulAdd(dest, destOffset, src, srcOffset, alpha);
    }

    public static double[] axonometricDimetric_fma(double[] dest, int destOffset, double[] src, int srcOffset, double alpha) {
        double _t1 = Math.sinWithCos(alpha);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alpha));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.fma(_sv1, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1)));
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, 0.7071067811865476);
        var _sv5 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(_sv4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv3.fma(DoubleVector.broadcast(_SIMD_SPECIES, -0.7071067811865476), _sv5).intoArray(dest, destOffset);
        _sv2.fma(_sv1, _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset + 4);
        _sv3.fma(_sv4, _sv5).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] axonometricDimetric_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double alpha) {
        double _t1 = Math.sinWithCos(alpha);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alpha));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1)));
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, 0.7071067811865476);
        var _sv5 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(_sv4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, -0.7071067811865476)).add(_sv5).intoArray(dest, destOffset);
        _sv2.mul(_sv1).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset + 4);
        _sv3.mul(_sv4).add(_sv5).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] axonometricIsometric(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (SimdSupport.USE_FMA) return axonometricIsometric_fma(dest, destOffset, src, srcOffset);
        return axonometricIsometric_mulAdd(dest, destOffset, src, srcOffset);
    }

    public static double[] axonometricIsometric_fma(double[] dest, int destOffset, double[] src, int srcOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.7071067811865476);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv4 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, 0.408248290463863), _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, -0.5773502691896257)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv4).intoArray(dest, destOffset);
        _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, 0.816496580927726), _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5773502691896257))).intoArray(dest, destOffset + 4);
        _sv0.fma(_sv1, _sv4.neg()).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] axonometricIsometric_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.7071067811865476);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv4 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.408248290463863)).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, -0.5773502691896257)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv4).intoArray(dest, destOffset);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.816496580927726)).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5773502691896257))).intoArray(dest, destOffset + 4);
        _sv0.mul(_sv1).sub(_sv4).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] axonometricTrimetric(double[] dest, int destOffset, double[] src, int srcOffset, double alphaX, double alphaY) {
        if (SimdSupport.USE_FMA) return axonometricTrimetric_fma(dest, destOffset, src, srcOffset, alphaX, alphaY);
        return axonometricTrimetric_mulAdd(dest, destOffset, src, srcOffset, alphaX, alphaY);
    }

    public static double[] axonometricTrimetric_fma(double[] dest, int destOffset, double[] src, int srcOffset, double alphaX, double alphaY) {
        double _t2 = Math.sinWithCos(alphaX);
        double _t3 = Math.sinWithCos(alphaY);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alphaY));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alphaX));
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.fma(_sv3, _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t3))).intoArray(dest, destOffset);
        _sv4.fma(_sv3, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3), _sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] axonometricTrimetric_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double alphaX, double alphaY) {
        double _t2 = Math.sinWithCos(alphaX);
        double _t3 = Math.sinWithCos(alphaY);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alphaY));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(alphaX));
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv5 = _sv2.mul(_sv3).add(_sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv5.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t3))).intoArray(dest, destOffset);
        _sv4.mul(_sv3).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)).add(_sv5.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] composeTRSMul(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        if (SimdSupport.USE_FMA) return composeTRSMul_fma(dest, destOffset, m, mOffset, translationX, translationY, translationZ, rotationX, rotationY, rotationZ, rotationW, scaleX, scaleY, scaleZ);
        return composeTRSMul_mulAdd(dest, destOffset, m, mOffset, translationX, translationY, translationZ, rotationX, rotationY, rotationZ, rotationW, scaleX, scaleY, scaleZ);
    }

    public static double[] composeTRSMul_fma(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        double _t0 = scaleZ + scaleZ;
        double _t1 = scaleX + scaleX;
        double _t2 = scaleY + scaleY;
        double _t3 = rotationY * rotationW;
        double _t4 = rotationZ * rotationZ;
        double _t5 = rotationZ * rotationW;
        double _t6 = rotationX * rotationW;
        composeTRSMul_fma_s8387ac18_v(dest, destOffset, m, mOffset, translationX, translationY, translationZ, java.lang.Math.fma(rotationX, rotationZ, _t3) * _t0, java.lang.Math.fma(rotationY, rotationZ, -_t6) * _t0, java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, rotationY * rotationY), _t0, scaleZ), java.lang.Math.fma(-java.lang.Math.fma(rotationY, rotationY, _t4), _t1, scaleX), java.lang.Math.fma(rotationX, rotationY, _t5) * _t1, java.lang.Math.fma(rotationX, rotationZ, -_t3) * _t1, java.lang.Math.fma(rotationX, rotationY, -_t5) * _t2, java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, _t4), _t2, scaleY), java.lang.Math.fma(rotationY, rotationZ, _t6) * _t2);
        return dest;
    }

    private static void composeTRSMul_fma_s8387ac18_v(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, translationX).withLane(1, translationY).withLane(2, translationZ).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h3).withLane(1, _h4).withLane(2, _h5);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h6).withLane(1, _h7).withLane(2, _h8);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = mOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 3]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 2]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] composeTRSMul_mulAdd(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW, double scaleX, double scaleY, double scaleZ) {
        double _t0 = scaleZ + scaleZ;
        double _t1 = scaleX + scaleX;
        double _t2 = scaleY + scaleY;
        double _t3 = rotationY * rotationW;
        double _t4 = rotationZ * rotationZ;
        double _t5 = rotationZ * rotationW;
        double _t6 = rotationX * rotationW;
        composeTRSMul_mulAdd_s3467d619_v(dest, destOffset, m, mOffset, translationX, translationY, translationZ, (rotationX * rotationZ + _t3) * _t0, (rotationY * rotationZ - _t6) * _t0, scaleZ - (rotationX * rotationX + rotationY * rotationY) * _t0, scaleX - (rotationY * rotationY + _t4) * _t1, (rotationX * rotationY + _t5) * _t1, (rotationX * rotationZ - _t3) * _t1, (rotationX * rotationY - _t5) * _t2, scaleY - (rotationX * rotationX + _t4) * _t2, (rotationY * rotationZ + _t6) * _t2);
        return dest;
    }

    private static void composeTRSMul_mulAdd_s3467d619_v(double[] dest, int destOffset, double[] m, int mOffset, double translationX, double translationY, double translationZ, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, translationX).withLane(1, translationY).withLane(2, translationZ).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h3).withLane(1, _h4).withLane(2, _h5);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h6).withLane(1, _h7).withLane(2, _h8);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = mOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 3]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 2]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, m[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] composeTRSMul(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        if (SimdSupport.USE_FMA) return composeTRSMul_fma(dest, destOffset, translation, translationOffset, rotation, rotationOffset, scale, scaleOffset, m, mOffset);
        return composeTRSMul_mulAdd(dest, destOffset, translation, translationOffset, rotation, rotationOffset, scale, scaleOffset, m, mOffset);
    }

    public static double[] composeTRSMul_fma(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        double _scalez = scale[scaleOffset + 2];
        double _scalex = scale[scaleOffset];
        double _scaley = scale[scaleOffset + 1];
        double _rotationy = rotation[rotationOffset + 1];
        double _rotationw = rotation[rotationOffset + 3];
        double _rotationz = rotation[rotationOffset + 2];
        double _rotationx = rotation[rotationOffset];
        double _t0 = _scalez + _scalez;
        double _t1 = _scalex + _scalex;
        double _t2 = _scaley + _scaley;
        double _t3 = _rotationy * _rotationw;
        double _t4 = _rotationz * _rotationz;
        double _t5 = _rotationz * _rotationw;
        double _t6 = _rotationx * _rotationw;
        composeTRSMul_fma_s8387ac18_v(dest, destOffset, m, mOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], java.lang.Math.fma(_rotationx, _rotationz, _t3) * _t0, java.lang.Math.fma(_rotationy, _rotationz, -_t6) * _t0, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _rotationy * _rotationy), _t0, _scalez), java.lang.Math.fma(-java.lang.Math.fma(_rotationy, _rotationy, _t4), _t1, _scalex), java.lang.Math.fma(_rotationx, _rotationy, _t5) * _t1, java.lang.Math.fma(_rotationx, _rotationz, -_t3) * _t1, java.lang.Math.fma(_rotationx, _rotationy, -_t5) * _t2, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _t4), _t2, _scaley), java.lang.Math.fma(_rotationy, _rotationz, _t6) * _t2);
        return dest;
    }

    public static double[] composeTRSMul_mulAdd(double[] dest, int destOffset, double[] translation, int translationOffset, double[] rotation, int rotationOffset, double[] scale, int scaleOffset, double[] m, int mOffset) {
        double _scalez = scale[scaleOffset + 2];
        double _scalex = scale[scaleOffset];
        double _scaley = scale[scaleOffset + 1];
        double _rotationy = rotation[rotationOffset + 1];
        double _rotationw = rotation[rotationOffset + 3];
        double _rotationz = rotation[rotationOffset + 2];
        double _rotationx = rotation[rotationOffset];
        double _t0 = _scalez + _scalez;
        double _t1 = _scalex + _scalex;
        double _t2 = _scaley + _scaley;
        double _t3 = _rotationy * _rotationw;
        double _t4 = _rotationz * _rotationz;
        double _t5 = _rotationz * _rotationw;
        double _t6 = _rotationx * _rotationw;
        composeTRSMul_mulAdd_s3467d619_v(dest, destOffset, m, mOffset, translation[translationOffset], translation[translationOffset + 1], translation[translationOffset + 2], (_rotationx * _rotationz + _t3) * _t0, (_rotationy * _rotationz - _t6) * _t0, _scalez - (_rotationx * _rotationx + _rotationy * _rotationy) * _t0, _scalex - (_rotationy * _rotationy + _t4) * _t1, (_rotationx * _rotationy + _t5) * _t1, (_rotationx * _rotationz - _t3) * _t1, (_rotationx * _rotationy - _t5) * _t2, _scaley - (_rotationx * _rotationx + _t4) * _t2, (_rotationy * _rotationz + _t6) * _t2);
        return dest;
    }

    public static double[] frustum_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return frustum_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return frustum_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] frustum_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7, _t10;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t7 = 2.0 * zFar;
            _t10 = zFar == Double.POSITIVE_INFINITY ? 1.0 : -1.0;
        } else {
            _t7 = 2.0 * zNear;
            _t10 = zFar == Double.POSITIVE_INFINITY ? 1.0 : (zFar + zNear) / (zFar - zNear);
        }
        frustum_no_lh_fma_sb9a6b0ad_v(dest, destOffset, src, srcOffset, _t10, _t7 * _t0_inv, _t7 * _t1_inv, -(_t1_inv * (bottom + top)), -(_t0_inv * (left + right)), zFar < zNear ? java.lang.Math.fma(-zFar, _t10, zFar) : java.lang.Math.fma(-zNear, _t10, -zNear));
        return dest;
    }

    private static void frustum_no_lh_fma_sb9a6b0ad_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t10, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t10), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] frustum_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7, _t10;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t7 = 2.0 * zFar;
            _t10 = zFar == Double.POSITIVE_INFINITY ? 1.0 : -1.0;
        } else {
            _t7 = 2.0 * zNear;
            _t10 = zFar == Double.POSITIVE_INFINITY ? 1.0 : (zFar + zNear) / (zFar - zNear);
        }
        frustum_no_lh_mulAdd_s7fe1ff0e_v(dest, destOffset, src, srcOffset, _t10, _t7 * _t0_inv, _t7 * _t1_inv, -(_t1_inv * (bottom + top)), -(_t0_inv * (left + right)), zFar < zNear ? zFar * (1 - _t10) : -zNear * (_t10 + 1));
        return dest;
    }

    private static void frustum_no_lh_mulAdd_s7fe1ff0e_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t10, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h3)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] frustum_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return frustum_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return frustum_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] frustum_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7, _t10;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t7 = 2.0 * zFar;
            _t10 = zFar == Double.POSITIVE_INFINITY ? -1.0 : 1.0;
        } else {
            _t7 = 2.0 * zNear;
            _t10 = zFar == Double.POSITIVE_INFINITY ? -1.0 : (zFar + zNear) / (zNear - zFar);
        }
        frustum_no_rh_fma_s4cd499ab_v(dest, destOffset, src, srcOffset, _t10, _t7 * _t0_inv, _t7 * _t1_inv, _t1_inv * (bottom + top), _t0_inv * (left + right), zFar < zNear ? java.lang.Math.fma(zFar, _t10, zFar) : java.lang.Math.fma(zNear, _t10, -zNear));
        return dest;
    }

    private static void frustum_no_rh_fma_s4cd499ab_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t10, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t10), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg())));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] frustum_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7, _t10;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t7 = 2.0 * zFar;
            _t10 = zFar == Double.POSITIVE_INFINITY ? -1.0 : 1.0;
        } else {
            _t7 = 2.0 * zNear;
            _t10 = zFar == Double.POSITIVE_INFINITY ? -1.0 : (zFar + zNear) / (zNear - zFar);
        }
        frustum_no_rh_mulAdd_sba103a7c_v(dest, destOffset, src, srcOffset, _t10, _t7 * _t0_inv, _t7 * _t1_inv, _t1_inv * (bottom + top), _t0_inv * (left + right), zFar < zNear ? zFar * (_t10 + 1) : zNear * (_t10 - 1));
        return dest;
    }

    private static void frustum_no_rh_mulAdd_sba103a7c_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t10, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h3)).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] frustum_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return frustum_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return frustum_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] frustum_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : zFar / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t8), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t0_inv)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t1_inv)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, zNear == Double.POSITIVE_INFINITY ? zFar : -(zNear * _t8))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] frustum_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : zFar / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t0_inv)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t1_inv)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, zNear == Double.POSITIVE_INFINITY ? zFar : -(zNear * _t8))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] frustum_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return frustum_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return frustum_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] frustum_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : zFar / (zNear - zFar);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t8), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv * (bottom + top)), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv * (left + right)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg())));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t0_inv)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t1_inv)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, zNear == Double.POSITIVE_INFINITY ? zFar : zNear * _t8)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] frustum_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t7 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : zFar / (zNear - zFar);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv * (bottom + top))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv * (left + right))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t0_inv)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t1_inv)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, zNear == Double.POSITIVE_INFINITY ? zFar : zNear * _t8)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static double[] lookAlong_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_fma_saafc6159_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void lookAlong_lh_fma_saafc6159_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t12), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t26), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t13, _t27, -(_t14 * _t28)))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t13), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t28), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t14, _t26, -(_t12 * _t27)))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t14), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t27), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_mulAdd_sd4b10f6a_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void lookAlong_lh_mulAdd_sd4b10f6a_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t26)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t13 * _t27 - _t14 * _t28)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t13)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t28)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14 * _t26 - _t12 * _t27)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t27)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12 * _t28 - _t13 * _t26)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static double[] lookAlong_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t11 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t15;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t15;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t15;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_fma_s60e1a003_v(dest, destOffset, src, srcOffset, dirX * _t15, dirZ * _t15, dirY * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    private static void lookAlong_rh_fma_s60e1a003_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t16, double _t17, double _t18, double _t30, double _t31, double _t32) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t16), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t30), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t17, _t31, -(_t18 * _t32)))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t18), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t31), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t16, _t32, -(_t17 * _t30)))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t17), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t32), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t18, _t30, -(_t16 * _t31)))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t11 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t15;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t15;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t15;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_mulAdd_s61c041b4_v(dest, destOffset, src, srcOffset, dirX * _t15, dirZ * _t15, dirY * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    private static void lookAlong_rh_mulAdd_s61c041b4_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t16, double _t17, double _t18, double _t30, double _t31, double _t32) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t16)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t30)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t17 * _t31 - _t18 * _t32)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t18)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t31)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t16 * _t32 - _t17 * _t30)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t17)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t32)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t18 * _t30 - _t16 * _t31)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_fma_saafc6159_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_mulAdd_sd4b10f6a_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] lookAlong_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t11 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t15;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t15;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t15;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_fma_s60e1a003_v(dest, destOffset, src, srcOffset, _dirx * _t15, _dirz * _t15, _diry * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t11 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t15;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t15;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t15;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_mulAdd_s61c041b4_v(dest, destOffset, src, srcOffset, _dirx * _t15, _dirz * _t15, _diry * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAlong_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_fma_saafc6159_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t19 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_mulAdd_sd4b10f6a_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAlong_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t11 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t15;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t15;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t15;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_fma_s60e1a003_v(dest, destOffset, src, srcOffset, dirX * _t15, dirZ * _t15, dirY * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t11 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(dirY, dirZ, upY, upZ) * _t15;
        double _t23 = detCold(dirX, dirY, upX, upY) * _t15;
        double _t24 = detCold(dirZ, dirX, upZ, upX) * _t15;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_mulAdd_s61c041b4_v(dest, destOffset, src, srcOffset, dirX * _t15, dirZ * _t15, dirY * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAlong_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_fma_saafc6159_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(_upy, _upz, _diry, _dirz) * _t11;
        double _t19 = detCold(_upx, _upy, _dirx, _diry) * _t11;
        double _t20 = detCold(_upz, _upx, _dirz, _dirx) * _t11;
        double _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        lookAlong_lh_mulAdd_sd4b10f6a_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] lookAlong_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] lookAlong_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t11 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t15;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t15;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t15;
        double _t27 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t22, _t22, _t24 * _t24));
        double _t29 = _t27 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_fma_s60e1a003_v(dest, destOffset, src, srcOffset, _dirx * _t15, _dirz * _t15, _diry * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAlong_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t11 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        double _t15 = _t11 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t11) : 0.0;
        double _t22 = detCold(_diry, _dirz, _upy, _upz) * _t15;
        double _t23 = detCold(_dirx, _diry, _upx, _upy) * _t15;
        double _t24 = detCold(_dirz, _dirx, _upz, _upx) * _t15;
        double _t27 = _t23 * _t23 + (_t22 * _t22 + _t24 * _t24);
        double _t29 = _t27 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t27) : 0.0;
        lookAlong_rh_mulAdd_s61c041b4_v(dest, destOffset, src, srcOffset, _dirx * _t15, _dirz * _t15, _diry * _t15, _t22 * _t29, _t24 * _t29, _t23 * _t29);
        return dest;
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (SimdSupport.USE_FMA) return lookAt_lh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
    }

    public static double[] lookAt_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_fma_s8c9f864_v(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31);
        return dest;
    }

    private static void lookAt_lh_fma_s8c9f864_v(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double _t18, double _t19, double _t20, double _t32, double _t33, double _t34) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t18), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t32), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t19, _t33, -(_t20 * _t34))))));
        var _sv4 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t19), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t34), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t20, _t32, -(_t18 * _t33))))));
        var _sv5 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t20), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t33), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t18, _t34, -(_t19 * _t32))))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -eyeX).fma(_sv3, DoubleVector.broadcast(_SIMD_SPECIES, -eyeY).fma(_sv4, DoubleVector.broadcast(_SIMD_SPECIES, -eyeZ).fma(_sv5, DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t18 = _t3 * _t17;
        double _t19 = _t5 * _t17;
        double _t20 = _t4 * _t17;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        lookAt_lh_mulAdd_se73a766f_v(dest, destOffset, src, srcOffset, _t18, _t19, _t20, _t32, _t33, _t34, _t19 * _t33 - _t20 * _t34, _t20 * _t32 - _t18 * _t33, _t18 * _t34 - _t19 * _t32, -eyeX, -eyeY, -eyeZ);
        return dest;
    }

    private static void lookAt_lh_mulAdd_se73a766f_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t18, double _t19, double _t20, double _t32, double _t33, double _t34, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t32)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0))));
        var _sv4 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t19)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t34)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1))));
        var _sv5 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t20)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t33)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv3).add(DoubleVector.broadcast(_SIMD_SPECIES, _h4).mul(_sv4).add(DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv5).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        if (SimdSupport.USE_FMA) return lookAt_rh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
        return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ);
    }

    public static double[] lookAt_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = centerX - eyeX;
        double _t8 = centerZ - eyeZ;
        double _t9 = centerY - eyeY;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t7, _t7, _t9 * _t9));
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, upY, upZ) * _t21;
        double _t29 = detCold(_t7, _t9, upX, upY) * _t21;
        double _t30 = detCold(_t8, _t7, upZ, upX) * _t21;
        double _t33 = java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t28, _t28, _t30 * _t30));
        double _t35 = _t33 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0;
        lookAt_rh_fma_se2b0a512_v(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28 * _t35, _t30 * _t35, _t29 * _t35);
        return dest;
    }

    private static void lookAt_rh_fma_se2b0a512_v(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double _t22, double _t23, double _t24, double _t36, double _t37, double _t38) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t22), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t36), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t23, _t37, -(_t24 * _t38))))));
        var _sv4 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t24), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t37), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t22, _t38, -(_t23 * _t36))))));
        var _sv5 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t23), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t38), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t24, _t36, -(_t22 * _t37))))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -eyeX).fma(_sv3, DoubleVector.broadcast(_SIMD_SPECIES, -eyeY).fma(_sv4, DoubleVector.broadcast(_SIMD_SPECIES, -eyeZ).fma(_sv5, DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ) {
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = centerX - eyeX;
        double _t8 = centerZ - eyeZ;
        double _t9 = centerY - eyeY;
        double _t19 = _t8 * _t8 + (_t7 * _t7 + _t9 * _t9);
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t22 = _t7 * _t21;
        double _t23 = _t8 * _t21;
        double _t28 = detCold(_t9, _t8, upY, upZ) * _t21;
        double _t29 = detCold(_t7, _t9, upX, upY) * _t21;
        double _t30 = detCold(_t8, _t7, upZ, upX) * _t21;
        double _t33 = _t29 * _t29 + (_t28 * _t28 + _t30 * _t30);
        double _t35 = _t33 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0;
        double _t36 = _t28 * _t35;
        double _t38 = _t29 * _t35;
        lookAt_rh_mulAdd_sbf311395_v(dest, destOffset, src, srcOffset, _t22, _t23, _t9 * _t21, _t36, _t30 * _t35, _t38, _t22 * _t38 - _t23 * _t36, -_t23, -eyeX, -eyeY, -eyeZ);
        return dest;
    }

    private static void lookAt_rh_mulAdd_sbf311395_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t22, double _t23, double _t24, double _t36, double _t37, double _t38, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t22)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t36)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t23 * _t37 - _t24 * _t38))));
        var _sv4 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t24)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t37)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0))));
        var _sv5 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t38)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t24 * _t36 - _t22 * _t37))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h2).mul(_sv3).add(DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv4).add(DoubleVector.broadcast(_SIMD_SPECIES, _h4).mul(_sv5).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAt_lh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    public static double[] lookAt_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(_upy, _upz, _t5, _t4) * _t17;
        double _t25 = detCold(_upx, _upy, _t3, _t5) * _t17;
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_fma_s8c9f864_v(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31);
        return dest;
    }

    public static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyez = eye[eyeOffset + 2];
        double _eyey = eye[eyeOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(_upy, _upz, _t5, _t4) * _t17;
        double _t25 = detCold(_upx, _upy, _t3, _t5) * _t17;
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_mulAdd_s72af92c5_v(dest, destOffset, src, srcOffset, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31, -_eyex, -_eyey, -_eyez);
        return dest;
    }

    private static void lookAt_lh_mulAdd_s72af92c5_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t18, double _t19, double _t20, double _t32, double _t33, double _t34, double _h0, double _h1, double _h2) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t32)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t19 * _t33 - _t20 * _t34))));
        var _sv4 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t19)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t34)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t20 * _t32 - _t18 * _t33))));
        var _sv5 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t20)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t33)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t18 * _t34 - _t19 * _t32))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h0).mul(_sv3).add(DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv4).add(DoubleVector.broadcast(_SIMD_SPECIES, _h2).mul(_sv5).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAt_rh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
        return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset);
    }

    public static double[] lookAt_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = center[centerOffset] - _eyex;
        double _t8 = center[centerOffset + 2] - _eyez;
        double _t9 = center[centerOffset + 1] - _eyey;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t7, _t7, _t9 * _t9));
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, _upy, _upz) * _t21;
        double _t29 = detCold(_t7, _t9, _upx, _upy) * _t21;
        double _t30 = detCold(_t8, _t7, _upz, _upx) * _t21;
        double _t33 = java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t28, _t28, _t30 * _t30));
        return lookAt_rh_fma_sda93f074_1(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t7, _t8, _t9, _t21, _t28, _t29, _t30, _t33 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0);
    }

    /** Piece 2 of {@code lookAt_rh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_fma_sda93f074_1(double[] dest, int destOffset, double[] src, int srcOffset, double _eyex, double _eyey, double _eyez, double _t7, double _t8, double _t9, double _t21, double _t28, double _t29, double _t30, double _t35) {
        lookAt_rh_fma_se2b0a512_v(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28 * _t35, _t30 * _t35, _t29 * _t35);
        return dest;
    }

    public static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset) {
        double _eyex = eye[eyeOffset];
        double _eyez = eye[eyeOffset + 2];
        double _eyey = eye[eyeOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = center[centerOffset] - _eyex;
        double _t8 = center[centerOffset + 2] - _eyez;
        double _t9 = center[centerOffset + 1] - _eyey;
        double _t19 = _t8 * _t8 + (_t7 * _t7 + _t9 * _t9);
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, _upy, _upz) * _t21;
        double _t29 = detCold(_t7, _t9, _upx, _upy) * _t21;
        double _t30 = detCold(_t8, _t7, _upz, _upx) * _t21;
        double _t33 = _t29 * _t29 + (_t28 * _t28 + _t30 * _t30);
        return lookAt_rh_mulAdd_scb89fcf3_1(dest, destOffset, src, srcOffset, _eyex, _eyez, _eyey, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28, _t29, _t30, _t33 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0);
    }

    /** Piece 2 of {@code lookAt_rh_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_mulAdd_scb89fcf3_1(double[] dest, int destOffset, double[] src, int srcOffset, double _eyex, double _eyez, double _eyey, double _t22, double _t23, double _t24, double _t28, double _t29, double _t30, double _t35) {
        double _t36 = _t28 * _t35;
        double _t37 = _t30 * _t35;
        double _t38 = _t29 * _t35;
        lookAt_rh_mulAdd_s6dacaa93_v(dest, destOffset, src, srcOffset, _t36, _t37, _t38, -_t22, _t23 * _t37 - _t24 * _t38, -_t24, _t22 * _t38 - _t23 * _t36, -_t23, _t24 * _t36 - _t22 * _t37, -_eyex, -_eyey, -_eyez);
        return dest;
    }

    private static void lookAt_rh_mulAdd_s6dacaa93_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t36, double _t37, double _t38, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t36)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1))));
        var _sv4 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t37)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h3))));
        var _sv5 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t38)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h5))));
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, _h6).mul(_sv3).add(DoubleVector.broadcast(_SIMD_SPECIES, _h7).mul(_sv4).add(DoubleVector.broadcast(_SIMD_SPECIES, _h8).mul(_sv5).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv3.intoArray(dest, destOffset);
        _sv4.intoArray(dest, destOffset + 4);
        _sv5.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAt_lh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAt_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_fma_s8c9f864_v(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31);
        return dest;
    }

    public static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t3 = centerX - eyeX;
        double _t4 = centerZ - eyeZ;
        double _t5 = centerY - eyeY;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t18 = _t3 * _t17;
        double _t19 = _t5 * _t17;
        double _t20 = _t4 * _t17;
        double _t24 = detCold(upY, upZ, _t5, _t4) * _t17;
        double _t25 = detCold(upX, upY, _t3, _t5) * _t17;
        double _t26 = detCold(upZ, upX, _t4, _t3) * _t17;
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        double _t32 = _t24 * _t31;
        double _t33 = _t25 * _t31;
        double _t34 = _t26 * _t31;
        lookAt_lh_mulAdd_se73a766f_v(dest, destOffset, src, srcOffset, _t18, _t19, _t20, _t32, _t33, _t34, _t19 * _t33 - _t20 * _t34, _t20 * _t32 - _t18 * _t33, _t18 * _t34 - _t19 * _t32, -eyeX, -eyeY, -eyeZ);
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAt_rh_fma(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
        return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, centerX, centerY, centerZ, upX, upY, upZ, epsilon);
    }

    public static double[] lookAt_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = centerX - eyeX;
        double _t8 = centerZ - eyeZ;
        double _t9 = centerY - eyeY;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t7, _t7, _t9 * _t9));
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, upY, upZ) * _t21;
        double _t29 = detCold(_t7, _t9, upX, upY) * _t21;
        double _t30 = detCold(_t8, _t7, upZ, upX) * _t21;
        double _t33 = java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t28, _t28, _t30 * _t30));
        double _t35 = _t33 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0;
        lookAt_rh_fma_se2b0a512_v(dest, destOffset, src, srcOffset, eyeX, eyeY, eyeZ, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28 * _t35, _t30 * _t35, _t29 * _t35);
        return dest;
    }

    public static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double eyeX, double eyeY, double eyeZ, double centerX, double centerY, double centerZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = centerX - eyeX;
        double _t8 = centerZ - eyeZ;
        double _t9 = centerY - eyeY;
        double _t19 = _t8 * _t8 + (_t7 * _t7 + _t9 * _t9);
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t22 = _t7 * _t21;
        double _t23 = _t8 * _t21;
        double _t28 = detCold(_t9, _t8, upY, upZ) * _t21;
        double _t29 = detCold(_t7, _t9, upX, upY) * _t21;
        double _t30 = detCold(_t8, _t7, upZ, upX) * _t21;
        double _t33 = _t29 * _t29 + (_t28 * _t28 + _t30 * _t30);
        double _t35 = _t33 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0;
        double _t36 = _t28 * _t35;
        double _t38 = _t29 * _t35;
        lookAt_rh_mulAdd_sbf311395_v(dest, destOffset, src, srcOffset, _t22, _t23, _t9 * _t21, _t36, _t30 * _t35, _t38, _t22 * _t38 - _t23 * _t36, -_t23, -eyeX, -eyeY, -eyeZ);
        return dest;
    }

    public static double[] lookAt_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAt_lh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_lh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    public static double[] lookAt_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t3, _t3, _t5 * _t5));
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(_upy, _upz, _t5, _t4) * _t17;
        double _t25 = detCold(_upx, _upy, _t3, _t5) * _t17;
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = java.lang.Math.fma(_t25, _t25, java.lang.Math.fma(_t24, _t24, _t26 * _t26));
        double _t31 = _t29 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_fma_s8c9f864_v(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31);
        return dest;
    }

    public static double[] lookAt_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyez = eye[eyeOffset + 2];
        double _eyey = eye[eyeOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t3 = center[centerOffset] - _eyex;
        double _t4 = center[centerOffset + 2] - _eyez;
        double _t5 = center[centerOffset + 1] - _eyey;
        double _t15 = _t4 * _t4 + (_t3 * _t3 + _t5 * _t5);
        double _t17 = _t15 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t15) : 0.0;
        double _t24 = detCold(_upy, _upz, _t5, _t4) * _t17;
        double _t25 = detCold(_upx, _upy, _t3, _t5) * _t17;
        double _t26 = detCold(_upz, _upx, _t4, _t3) * _t17;
        double _t29 = _t25 * _t25 + (_t24 * _t24 + _t26 * _t26);
        double _t31 = _t29 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t29) : 0.0;
        lookAt_lh_mulAdd_s72af92c5_v(dest, destOffset, src, srcOffset, _t3 * _t17, _t5 * _t17, _t4 * _t17, _t24 * _t31, _t25 * _t31, _t26 * _t31, -_eyex, -_eyey, -_eyez);
        return dest;
    }

    public static double[] lookAt_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.USE_FMA) return lookAt_rh_fma(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
        return lookAt_rh_mulAdd(dest, destOffset, src, srcOffset, eye, eyeOffset, center, centerOffset, up, upOffset, epsilon);
    }

    public static double[] lookAt_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyey = eye[eyeOffset + 1];
        double _eyez = eye[eyeOffset + 2];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = center[centerOffset] - _eyex;
        double _t8 = center[centerOffset + 2] - _eyez;
        double _t9 = center[centerOffset + 1] - _eyey;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t7, _t7, _t9 * _t9));
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, _upy, _upz) * _t21;
        double _t29 = detCold(_t7, _t9, _upx, _upy) * _t21;
        double _t30 = detCold(_t8, _t7, _upz, _upx) * _t21;
        double _t33 = java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t28, _t28, _t30 * _t30));
        return lookAt_rh_fma_s260134d7_1(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t7, _t8, _t9, _t21, _t28, _t29, _t30, _t33 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0);
    }

    /** Piece 2 of {@code lookAt_rh_fma}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_fma_s260134d7_1(double[] dest, int destOffset, double[] src, int srcOffset, double _eyex, double _eyey, double _eyez, double _t7, double _t8, double _t9, double _t21, double _t28, double _t29, double _t30, double _t35) {
        lookAt_rh_fma_se2b0a512_v(dest, destOffset, src, srcOffset, _eyex, _eyey, _eyez, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28 * _t35, _t30 * _t35, _t29 * _t35);
        return dest;
    }

    public static double[] lookAt_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] eye, int eyeOffset, double[] center, int centerOffset, double[] up, int upOffset, double epsilon) {
        double _eyex = eye[eyeOffset];
        double _eyez = eye[eyeOffset + 2];
        double _eyey = eye[eyeOffset + 1];
        double _upy = up[upOffset + 1];
        double _upz = up[upOffset + 2];
        double _upx = up[upOffset];
        double _t0 = -src[srcOffset + 8];
        double _t4 = -src[srcOffset + 9];
        double _t5 = -src[srcOffset + 10];
        double _t6 = -src[srcOffset + 11];
        double _t7 = center[centerOffset] - _eyex;
        double _t8 = center[centerOffset + 2] - _eyez;
        double _t9 = center[centerOffset + 1] - _eyey;
        double _t19 = _t8 * _t8 + (_t7 * _t7 + _t9 * _t9);
        double _t21 = _t19 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t19) : 0.0;
        double _t28 = detCold(_t9, _t8, _upy, _upz) * _t21;
        double _t29 = detCold(_t7, _t9, _upx, _upy) * _t21;
        double _t30 = detCold(_t8, _t7, _upz, _upx) * _t21;
        double _t33 = _t29 * _t29 + (_t28 * _t28 + _t30 * _t30);
        return lookAt_rh_mulAdd_s685c7200_1(dest, destOffset, src, srcOffset, _eyex, _eyez, _eyey, _t7 * _t21, _t8 * _t21, _t9 * _t21, _t28, _t29, _t30, _t33 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t33) : 0.0);
    }

    /** Piece 2 of {@code lookAt_rh_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] lookAt_rh_mulAdd_s685c7200_1(double[] dest, int destOffset, double[] src, int srcOffset, double _eyex, double _eyez, double _eyey, double _t22, double _t23, double _t24, double _t28, double _t29, double _t30, double _t35) {
        double _t36 = _t28 * _t35;
        double _t37 = _t30 * _t35;
        double _t38 = _t29 * _t35;
        lookAt_rh_mulAdd_s6dacaa93_v(dest, destOffset, src, srcOffset, _t36, _t37, _t38, -_t22, _t23 * _t37 - _t24 * _t38, -_t24, _t22 * _t38 - _t23 * _t36, -_t23, _t24 * _t36 - _t22 * _t37, -_eyex, -_eyey, -_eyez);
        return dest;
    }

    public static double[] makeFrustum_no_lh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFrustum_no_lh_mulAdd(dest, destOffset, left, right, bottom, top, zNear, zFar);
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5, _t8;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t5 = 2.0 * zFar;
            _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : -1.0;
        } else {
            _t5 = 2.0 * zNear;
            _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : (zFar + zNear) / (zFar - zNear);
        }
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, -((left + right) * _t0_inv)).withLane(1, -((bottom + top) * _t1_inv)).withLane(2, _t8).withLane(3, 1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zFar < zNear ? java.lang.Math.fma(-zFar, _t8, zFar) : java.lang.Math.fma(-zNear, _t8, -zNear)).intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code makeFrustum_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeFrustum_no_lh_mulAdd(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5, _t8;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t5 = 2.0 * zFar;
            _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : -1.0;
        } else {
            _t5 = 2.0 * zNear;
            _t8 = zFar == Double.POSITIVE_INFINITY ? 1.0 : (zFar + zNear) / (zFar - zNear);
        }
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, -((left + right) * _t0_inv)).withLane(1, -((bottom + top) * _t1_inv)).withLane(2, _t8).withLane(3, 1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zFar < zNear ? zFar * (1 - _t8) : -zNear * (_t8 + 1)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeFrustum_no_rh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFrustum_no_rh_mulAdd(dest, destOffset, left, right, bottom, top, zNear, zFar);
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5, _t8;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t5 = 2.0 * zFar;
            _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : 1.0;
        } else {
            _t5 = 2.0 * zNear;
            _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : (zFar + zNear) / (zNear - zFar);
        }
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, (left + right) * _t0_inv).withLane(1, (bottom + top) * _t1_inv).withLane(2, _t8).withLane(3, -1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zFar < zNear ? java.lang.Math.fma(zFar, _t8, zFar) : java.lang.Math.fma(zNear, _t8, -zNear)).intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code makeFrustum_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] makeFrustum_no_rh_mulAdd(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5, _t8;
        if (zNear == Double.POSITIVE_INFINITY) {
            _t5 = 2.0 * zFar;
            _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : 1.0;
        } else {
            _t5 = 2.0 * zNear;
            _t8 = zFar == Double.POSITIVE_INFINITY ? -1.0 : (zFar + zNear) / (zNear - zFar);
        }
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, (left + right) * _t0_inv).withLane(1, (bottom + top) * _t1_inv).withLane(2, _t8).withLane(3, -1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zFar < zNear ? zFar * (_t8 + 1) : zNear * (_t8 - 1)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeFrustum_zo_lh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t6 = zFar == Double.POSITIVE_INFINITY ? 1.0 : zFar / (zFar - zNear);
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, -((left + right) * _t0_inv)).withLane(1, -((bottom + top) * _t1_inv)).withLane(2, _t6).withLane(3, 1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zNear == Double.POSITIVE_INFINITY ? zFar : -(zNear * _t6)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeFrustum_zo_rh(double[] dest, int destOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t5 = 2.0 * (zNear == Double.POSITIVE_INFINITY ? zFar : zNear);
        double _t6 = zFar == Double.POSITIVE_INFINITY ? -1.0 : zFar / (zNear - zFar);
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, _t5 * _t0_inv).intoArray(dest, destOffset);
        _sv0.withLane(1, _t5 * _t1_inv).intoArray(dest, destOffset + 4);
        DoubleVector.zero(SIMD_SPECIES).withLane(0, (left + right) * _t0_inv).withLane(1, (bottom + top) * _t1_inv).withLane(2, _t6).withLane(3, -1.0).intoArray(dest, destOffset + 8);
        _sv0.withLane(2, zNear == Double.POSITIVE_INFINITY ? zFar : zNear * _t6).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeScaling(double[] dest, int destOffset, double vX, double vY, double vZ) {
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, vX).intoArray(dest, destOffset);
        _sv0.withLane(1, vY).intoArray(dest, destOffset + 4);
        _sv0.withLane(2, vZ).intoArray(dest, destOffset + 8);
        DoubleVector.zero(SIMD_SPECIES).withLane(3, 1.0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeScaling(double[] dest, int destOffset, double[] v, int vOffset) {
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        var _c1 = _sv0.withLane(1, v[vOffset + 1]);
        var _c2 = _sv0.withLane(2, v[vOffset + 2]);
        _sv0.withLane(0, v[vOffset]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        DoubleVector.zero(SIMD_SPECIES).withLane(3, 1.0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] makeScaling(double[] dest, int destOffset, double s) {
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, 0.0);
        _sv0.withLane(0, s).intoArray(dest, destOffset);
        _sv0.withLane(1, s).intoArray(dest, destOffset + 4);
        _sv0.withLane(2, s).intoArray(dest, destOffset + 8);
        DoubleVector.zero(SIMD_SPECIES).withLane(3, 1.0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXYZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] mapXYnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXZY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXZnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXnYZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXnYnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXnZY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapXnZnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYXZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYXnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYZX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYZnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYnXZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYnXnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYnZX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapYnZnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZXY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZXnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZYX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZYnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZnXY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZnXnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZnYX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapZnYnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXYZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXYnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXZY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXZnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXnYZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXnYnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXnZY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnXnZnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYXZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYXnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYZX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYZnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYnXZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYnXnZ(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYnZX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnYnZnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZXY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZXnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZYX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZYnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZnXY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZnXnY(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZnYX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mapnZnYnX(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).neg();
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg();
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).neg().intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueCabinet(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return obliqueCabinet_fma(dest, destOffset, src, srcOffset, angle);
        return obliqueCabinet_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] obliqueCabinet_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -0.5 * Math.cosWithSin(angle)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -0.5 * Math.sinWithCos(angle)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueCabinet_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -0.5 * Math.cosWithSin(angle))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -0.5 * Math.sinWithCos(angle))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueCavalier(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return obliqueCavalier_fma(dest, destOffset, src, srcOffset, angle);
        return obliqueCavalier_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] obliqueCavalier_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -Math.cosWithSin(angle)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -Math.sinWithCos(angle)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueCavalier_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -Math.cosWithSin(angle))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -Math.sinWithCos(angle))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueMilitary(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return obliqueMilitary_fma(dest, destOffset, src, srcOffset, angle);
        return obliqueMilitary_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] obliqueMilitary_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, Math.sinWithCos(angle)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).neg()));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv1.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueMilitary_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, Math.sinWithCos(angle))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv1.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliquePlanometric(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return obliquePlanometric_fma(dest, destOffset, src, srcOffset, angle);
        return obliquePlanometric_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] obliquePlanometric_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.broadcast(_SIMD_SPECIES, Math.sinWithCos(angle));
        var _c1 = _sv1.add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0), _sv1.mul(_sv2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv0.fma(_sv2, _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t0))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliquePlanometric_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t0 = Math.cosWithSin(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.broadcast(_SIMD_SPECIES, Math.sinWithCos(angle));
        var _c1 = _sv1.add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0)).add(_sv1.mul(_sv2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv0.mul(_sv2).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t0))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_no_lh_mulAdd(dest, destOffset, src, srcOffset, planeX, planeY, planeZ, planeW);
        double _self23 = src[srcOffset + 14];
        double _t4 = planeX / src[srcOffset];
        double _t5 = planeY / src[srcOffset + 5];
        double _t11 = java.lang.Math.fma(Math.copySign(1.0, _t4) - src[srcOffset + 8], _t4, java.lang.Math.fma(Math.copySign(1.0, _t5) - src[srcOffset + 9], _t5, planeZ));
        double _t12 = _self23 * _t11;
        double _sp0 = (_self23 + _self23) / (java.lang.Math.fma(planeW, 1.0 - src[srcOffset + 10], _t12) + java.lang.Math.fma(_self23, _t11, -_t12));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, java.lang.Math.fma(planeY, _sp0, -src[srcOffset + 7]));
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, java.lang.Math.fma(planeZ, _sp0, -src[srcOffset + 11]));
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, java.lang.Math.fma(planeW, _sp0, -src[srcOffset + 15]));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, java.lang.Math.fma(planeX, _sp0, -src[srcOffset + 3])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        double _self23 = src[srcOffset + 14];
        double _t4 = planeX / src[srcOffset];
        double _t5 = planeY / src[srcOffset + 5];
        double _sp0 = (_self23 + _self23) / (planeW * (1.0 - src[srcOffset + 10]) + _self23 * ((Math.copySign(1.0, _t4) - src[srcOffset + 8]) * _t4 + ((Math.copySign(1.0, _t5) - src[srcOffset + 9]) * _t5 + planeZ)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0 - src[srcOffset + 7]);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0 - src[srcOffset + 11]);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0 - src[srcOffset + 15]);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0 - src[srcOffset + 3]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_no_rh_mulAdd(dest, destOffset, src, srcOffset, planeX, planeY, planeZ, planeW);
        double _self23 = src[srcOffset + 14];
        double _t5 = planeX / src[srcOffset];
        double _t6 = planeY / src[srcOffset + 5];
        double _t12 = java.lang.Math.fma(src[srcOffset + 8] + Math.copySign(1.0, _t5), _t5, java.lang.Math.fma(src[srcOffset + 9] + Math.copySign(1.0, _t6), _t6, -planeZ));
        double _t13 = _self23 * _t12;
        double _sp0 = (_self23 + _self23) / (java.lang.Math.fma(planeW, 1.0 + src[srcOffset + 10], _t13) + java.lang.Math.fma(_self23, _t12, -_t13));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, java.lang.Math.fma(planeY, _sp0, -src[srcOffset + 7]));
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, java.lang.Math.fma(planeZ, _sp0, -src[srcOffset + 11]));
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, java.lang.Math.fma(planeW, _sp0, -src[srcOffset + 15]));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, java.lang.Math.fma(planeX, _sp0, -src[srcOffset + 3])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        double _self23 = src[srcOffset + 14];
        double _t5 = planeX / src[srcOffset];
        double _t6 = planeY / src[srcOffset + 5];
        double _sp0 = (_self23 + _self23) / (planeW * (1.0 + src[srcOffset + 10]) + _self23 * ((src[srcOffset + 8] + Math.copySign(1.0, _t5)) * _t5 + ((src[srcOffset + 9] + Math.copySign(1.0, _t6)) * _t6 - planeZ)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0 - src[srcOffset + 7]);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0 - src[srcOffset + 11]);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0 - src[srcOffset + 15]);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0 - src[srcOffset + 3]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_zo_lh_mulAdd(dest, destOffset, src, srcOffset, planeX, planeY, planeZ, planeW);
        double _self23 = src[srcOffset + 14];
        double _t3 = planeX / src[srcOffset];
        double _t4 = planeY / src[srcOffset + 5];
        double _t10 = java.lang.Math.fma(Math.copySign(1.0, _t3) - src[srcOffset + 8], _t3, java.lang.Math.fma(Math.copySign(1.0, _t4) - src[srcOffset + 9], _t4, planeZ));
        double _t11 = _self23 * _t10;
        double _sp0 = _self23 / (java.lang.Math.fma(planeW, 1.0 - src[srcOffset + 10], _t11) + java.lang.Math.fma(_self23, _t10, -_t11));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_zo_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        double _self23 = src[srcOffset + 14];
        double _t3 = planeX / src[srcOffset];
        double _t4 = planeY / src[srcOffset + 5];
        double _sp0 = _self23 / (planeW * (1.0 - src[srcOffset + 10]) + _self23 * ((Math.copySign(1.0, _t3) - src[srcOffset + 8]) * _t3 + ((Math.copySign(1.0, _t4) - src[srcOffset + 9]) * _t4 + planeZ)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_zo_rh_mulAdd(dest, destOffset, src, srcOffset, planeX, planeY, planeZ, planeW);
        double _self23 = src[srcOffset + 14];
        double _t4 = planeX / src[srcOffset];
        double _t5 = planeY / src[srcOffset + 5];
        double _t11 = java.lang.Math.fma(src[srcOffset + 8] + Math.copySign(1.0, _t4), _t4, java.lang.Math.fma(src[srcOffset + 9] + Math.copySign(1.0, _t5), _t5, -planeZ));
        double _t12 = _self23 * _t11;
        double _sp0 = _self23 / (java.lang.Math.fma(planeW, 1.0 + src[srcOffset + 10], _t12) + java.lang.Math.fma(_self23, _t11, -_t12));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_zo_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double planeX, double planeY, double planeZ, double planeW) {
        double _self23 = src[srcOffset + 14];
        double _t4 = planeX / src[srcOffset];
        double _t5 = planeY / src[srcOffset + 5];
        double _sp0 = _self23 / (planeW * (1.0 + src[srcOffset + 10]) + _self23 * ((src[srcOffset + 8] + Math.copySign(1.0, _t4)) * _t4 + ((src[srcOffset + 9] + Math.copySign(1.0, _t5)) * _t5 - planeZ)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, planeY * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, planeZ * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, planeW * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, planeX * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_no_lh_fma(dest, destOffset, src, srcOffset, plane, planeOffset);
        return obliqueZ_no_lh_mulAdd(dest, destOffset, src, srcOffset, plane, planeOffset);
    }

    /** {@code obliqueZ_no_lh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t4 = _planex / src[srcOffset];
        double _t5 = _planey / src[srcOffset + 5];
        double _t11 = java.lang.Math.fma(Math.copySign(1.0, _t4) - src[srcOffset + 8], _t4, java.lang.Math.fma(Math.copySign(1.0, _t5) - src[srcOffset + 9], _t5, _planez));
        double _t12 = _self23 * _t11;
        double _sp0 = (_self23 + _self23) / (java.lang.Math.fma(_planew, 1.0 - src[srcOffset + 10], _t12) + java.lang.Math.fma(_self23, _t11, -_t12));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, java.lang.Math.fma(_planey, _sp0, -src[srcOffset + 7]));
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, java.lang.Math.fma(_planez, _sp0, -src[srcOffset + 11]));
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, java.lang.Math.fma(_planew, _sp0, -src[srcOffset + 15]));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, java.lang.Math.fma(_planex, _sp0, -src[srcOffset + 3])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t4 = _planex / src[srcOffset];
        double _t5 = _planey / src[srcOffset + 5];
        double _sp0 = (_self23 + _self23) / (_planew * (1.0 - src[srcOffset + 10]) + _self23 * ((Math.copySign(1.0, _t4) - src[srcOffset + 8]) * _t4 + ((Math.copySign(1.0, _t5) - src[srcOffset + 9]) * _t5 + _planez)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0 - src[srcOffset + 7]);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0 - src[srcOffset + 11]);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0 - src[srcOffset + 15]);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0 - src[srcOffset + 3]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_no_rh_fma(dest, destOffset, src, srcOffset, plane, planeOffset);
        return obliqueZ_no_rh_mulAdd(dest, destOffset, src, srcOffset, plane, planeOffset);
    }

    /** {@code obliqueZ_no_rh} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t5 = _planex / src[srcOffset];
        double _t6 = _planey / src[srcOffset + 5];
        double _t12 = java.lang.Math.fma(src[srcOffset + 8] + Math.copySign(1.0, _t5), _t5, java.lang.Math.fma(src[srcOffset + 9] + Math.copySign(1.0, _t6), _t6, -_planez));
        double _t13 = _self23 * _t12;
        double _sp0 = (_self23 + _self23) / (java.lang.Math.fma(_planew, 1.0 + src[srcOffset + 10], _t13) + java.lang.Math.fma(_self23, _t12, -_t13));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, java.lang.Math.fma(_planey, _sp0, -src[srcOffset + 7]));
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, java.lang.Math.fma(_planez, _sp0, -src[srcOffset + 11]));
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, java.lang.Math.fma(_planew, _sp0, -src[srcOffset + 15]));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, java.lang.Math.fma(_planex, _sp0, -src[srcOffset + 3])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t5 = _planex / src[srcOffset];
        double _t6 = _planey / src[srcOffset + 5];
        double _sp0 = (_self23 + _self23) / (_planew * (1.0 + src[srcOffset + 10]) + _self23 * ((src[srcOffset + 8] + Math.copySign(1.0, _t5)) * _t5 + ((src[srcOffset + 9] + Math.copySign(1.0, _t6)) * _t6 - _planez)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0 - src[srcOffset + 7]);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0 - src[srcOffset + 11]);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0 - src[srcOffset + 15]);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0 - src[srcOffset + 3]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_zo_lh_mulAdd(dest, destOffset, src, srcOffset, plane, planeOffset);
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t3 = _planex / src[srcOffset];
        double _t4 = _planey / src[srcOffset + 5];
        double _t10 = java.lang.Math.fma(Math.copySign(1.0, _t3) - src[srcOffset + 8], _t3, java.lang.Math.fma(Math.copySign(1.0, _t4) - src[srcOffset + 9], _t4, _planez));
        double _t11 = _self23 * _t10;
        double _sp0 = _self23 / (java.lang.Math.fma(_planew, 1.0 - src[srcOffset + 10], _t11) + java.lang.Math.fma(_self23, _t10, -_t11));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_zo_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t3 = _planex / src[srcOffset];
        double _t4 = _planey / src[srcOffset + 5];
        double _sp0 = _self23 / (_planew * (1.0 - src[srcOffset + 10]) + _self23 * ((Math.copySign(1.0, _t3) - src[srcOffset + 8]) * _t3 + ((Math.copySign(1.0, _t4) - src[srcOffset + 9]) * _t4 + _planez)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] obliqueZ_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return obliqueZ_zo_rh_mulAdd(dest, destOffset, src, srcOffset, plane, planeOffset);
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t4 = _planex / src[srcOffset];
        double _t5 = _planey / src[srcOffset + 5];
        double _t11 = java.lang.Math.fma(src[srcOffset + 8] + Math.copySign(1.0, _t4), _t4, java.lang.Math.fma(src[srcOffset + 9] + Math.copySign(1.0, _t5), _t5, -_planez));
        double _t12 = _self23 * _t11;
        double _sp0 = _self23 / (java.lang.Math.fma(_planew, 1.0 + src[srcOffset + 10], _t12) + java.lang.Math.fma(_self23, _t11, -_t12));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code obliqueZ_zo_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] obliqueZ_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] plane, int planeOffset) {
        double _planex = plane[planeOffset];
        double _planey = plane[planeOffset + 1];
        double _planez = plane[planeOffset + 2];
        double _planew = plane[planeOffset + 3];
        double _self23 = src[srcOffset + 14];
        double _t4 = _planex / src[srcOffset];
        double _t5 = _planey / src[srcOffset + 5];
        double _sp0 = _self23 / (_planew * (1.0 + src[srcOffset + 10]) + _self23 * ((src[srcOffset + 8] + Math.copySign(1.0, _t4)) * _t4 + ((src[srcOffset + 9] + Math.copySign(1.0, _t5)) * _t5 - _planez)));
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(2, _planey * _sp0);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _planez * _sp0);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, _planew * _sp0);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(2, _planex * _sp0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return ortho_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * (zFar + zNear))), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _t2_inv + _t2_inv).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * (zFar + zNear)))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _t2_inv + _t2_inv).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return ortho_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * (zFar + zNear))), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0 * _t2_inv).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * (zFar + zNear)))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0 * _t2_inv).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return ortho_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * zNear)).fma(_sv2, _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2_inv)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * zNear)).mul(_sv2).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2_inv)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        if (SimdSupport.USE_FMA) return ortho_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static double[] ortho_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * zNear)).fma(_sv2, _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2_inv)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top, double zNear, double zFar) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        double _t2_inv = 1.0 / (zFar - zNear);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, -(_t2_inv * zNear)).mul(_sv2).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2_inv)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.USE_FMA) return ortho2D_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.USE_FMA) return ortho2D_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).neg();
        var _c3 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.USE_FMA) return ortho2D_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.broadcast(_SIMD_SPECIES, 0.5);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.fma(_sv3, _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.broadcast(_SIMD_SPECIES, 0.5);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv2.mul(_sv3).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _sv2.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        if (SimdSupport.USE_FMA) return ortho2D_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static double[] ortho2D_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, 0.5).fma(_sv2, _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, -0.5).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] ortho2D_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.broadcast(_SIMD_SPECIES, 0.5).mul(_sv2).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t1_inv * (bottom + top)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0_inv * (left + right)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t0_inv + _t0_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t1_inv + _t1_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, -0.5).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspective_no_lh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
        return perspective_no_lh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
    }

    public static double[] perspective_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t3 = Math.cot(0.5 * fovy);
        double _t6 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t6), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(-far, _t6, far) : java.lang.Math.fma(-near, _t6, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t3 = Math.cot(0.5 * fovy);
        double _t6 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (1 - _t6) : -near * (_t6 + 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspective_no_rh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
        return perspective_no_rh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
    }

    public static double[] perspective_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t3 = Math.cot(0.5 * fovy);
        double _t6 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t6), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg());
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(far, _t6, far) : java.lang.Math.fma(near, _t6, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t3 = Math.cot(0.5 * fovy);
        double _t6 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6)).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (_t6 + 1) : near * (_t6 - 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspective_zo_lh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
        return perspective_zo_lh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
    }

    public static double[] perspective_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t2 = Math.cot(0.5 * fovy);
        double _t4 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t4), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t4))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t2 = Math.cot(0.5 * fovy);
        double _t4 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t4))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspective_zo_rh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
        return perspective_zo_rh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far);
    }

    public static double[] perspective_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t2 = Math.cot(0.5 * fovy);
        double _t4 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t4), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg());
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t4)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far) {
        double _t2 = Math.cot(0.5 * fovy);
        double _t4 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4)).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t4)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        if (SimdSupport.USE_FMA) return perspective_no_lh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
        return perspective_no_lh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
    }

    public static double[] perspective_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t5 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? 1.0 - epsilon : near == Double.POSITIVE_INFINITY ? epsilon - 1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t8), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(-far, _t8, far) : java.lang.Math.fma(-near, _t8, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t5 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? 1.0 - epsilon : near == Double.POSITIVE_INFINITY ? epsilon - 1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (1 - _t8) : -near * (_t8 + 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        if (SimdSupport.USE_FMA) return perspective_no_rh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
        return perspective_no_rh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
    }

    public static double[] perspective_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t5 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? epsilon - 1.0 : near == Double.POSITIVE_INFINITY ? 1.0 - epsilon : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t8), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg());
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(far, _t8, far) : java.lang.Math.fma(near, _t8, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t5 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? epsilon - 1.0 : near == Double.POSITIVE_INFINITY ? 1.0 - epsilon : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8)).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (_t8 + 1) : near * (_t8 - 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        if (SimdSupport.USE_FMA) return perspective_zo_lh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
        return perspective_zo_lh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
    }

    public static double[] perspective_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t1 = 1.0 - epsilon;
        double _t3 = Math.cot(0.5 * fovy);
        double _t7 = far == Double.POSITIVE_INFINITY ? _t1 : near == Double.POSITIVE_INFINITY ? epsilon : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t7), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far * _t1 : -(near * _t7))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t1 = 1.0 - epsilon;
        double _t3 = Math.cot(0.5 * fovy);
        double _t7 = far == Double.POSITIVE_INFINITY ? _t1 : near == Double.POSITIVE_INFINITY ? epsilon : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far * _t1 : -(near * _t7))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        if (SimdSupport.USE_FMA) return perspective_zo_rh_fma(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
        return perspective_zo_rh_mulAdd(dest, destOffset, src, srcOffset, fovy, aspect, near, far, epsilon);
    }

    public static double[] perspective_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t4 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? epsilon - 1.0 : near == Double.POSITIVE_INFINITY ? -epsilon : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4));
        var _c2 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t8), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg());
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far * (1.0 - epsilon) : near * _t8)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspective_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double fovy, double aspect, double near, double far, double epsilon) {
        double _t4 = Math.cot(0.5 * fovy);
        double _t8 = far == Double.POSITIVE_INFINITY ? epsilon - 1.0 : near == Double.POSITIVE_INFINITY ? -epsilon : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4));
        var _c2 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8)).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12));
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 / aspect)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far * (1.0 - epsilon) : near * _t8)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveFovRange_no_lh_fma(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
        return perspectiveFovRange_no_lh_mulAdd(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
    }

    public static double[] perspectiveFovRange_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t7 = tanSpan_fma(angleMax - angleMin, _t0, _t1);
        double _t7_inv = 1.0 / _t7;
        double _t10 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t10), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t7_inv * (_t1 + _t0))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t7)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv + _t7_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(-far, _t10, far) : java.lang.Math.fma(-near, _t10, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t7 = tanSpan_mulAdd(angleMax - angleMin, _t0, _t1);
        double _t7_inv = 1.0 / _t7;
        double _t10 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t7_inv * (_t1 + _t0)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t7)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv + _t7_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (1 - _t10) : -near * (_t10 + 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveFovRange_no_rh_fma(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
        return perspectiveFovRange_no_rh_mulAdd(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
    }

    public static double[] perspectiveFovRange_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t7 = tanSpan_fma(angleMax - angleMin, _t0, _t1);
        double _t7_inv = 1.0 / _t7;
        double _t10 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t10), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv * (_t1 + _t0)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg()));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t7)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv + _t7_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? java.lang.Math.fma(far, _t10, far) : java.lang.Math.fma(near, _t10, -near))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t7 = tanSpan_mulAdd(angleMax - angleMin, _t0, _t1);
        double _t7_inv = 1.0 / _t7;
        double _t10 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv * (_t1 + _t0))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t7)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t7_inv + _t7_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (_t10 + 1) : near * (_t10 - 1))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveFovRange_zo_lh_fma(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
        return perspectiveFovRange_zo_lh_mulAdd(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
    }

    public static double[] perspectiveFovRange_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t6 = tanSpan_fma(angleMax - angleMin, _t0, _t1);
        double _t6_inv = 1.0 / _t6;
        double _t7 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t7), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t6_inv * (_t1 + _t0))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t6)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv + _t6_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t7))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t6 = tanSpan_mulAdd(angleMax - angleMin, _t0, _t1);
        double _t6_inv = 1.0 / _t6;
        double _t7 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t6_inv * (_t1 + _t0)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t6)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv + _t6_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t7))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveFovRange_zo_rh_fma(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
        return perspectiveFovRange_zo_rh_mulAdd(dest, destOffset, src, srcOffset, angleMin, angleMax, aspect, near, far);
    }

    public static double[] perspectiveFovRange_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t6 = tanSpan_fma(angleMax - angleMin, _t0, _t1);
        double _t6_inv = 1.0 / _t6;
        double _t7 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t7), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv * (_t1 + _t0)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg()));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t6)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv + _t6_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t7)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFovRange_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleMin, double angleMax, double aspect, double near, double far) {
        double _t0 = Math.tan(angleMin);
        double _t1 = Math.tan(angleMax);
        double _t6 = tanSpan_mulAdd(angleMax - angleMin, _t0, _t1);
        double _t6_inv = 1.0 / _t6;
        double _t7 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv * (_t1 + _t0))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, 2.0 / (aspect * _t6)).mul(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t6_inv + _t6_inv).mul(_sv0).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t7)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFrustumSlice_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return perspectiveFrustumSlice_no_lh_mulAdd(dest, destOffset, src, srcOffset, near, far);
        double _t4 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, far < near ? java.lang.Math.fma(-far, _t4, far) : java.lang.Math.fma(-near, _t4, -near));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code perspectiveFrustumSlice_no_lh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] perspectiveFrustumSlice_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        double _t4 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, far < near ? far * (1 - _t4) : -near * (_t4 + 1));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFrustumSlice_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return perspectiveFrustumSlice_no_rh_mulAdd(dest, destOffset, src, srcOffset, near, far);
        double _t4 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, far < near ? java.lang.Math.fma(far, _t4, far) : java.lang.Math.fma(near, _t4, -near));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    /** {@code perspectiveFrustumSlice_no_rh} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] perspectiveFrustumSlice_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        double _t4 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t4);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, far < near ? far * (_t4 + 1) : near * (_t4 - 1));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFrustumSlice_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        double _t2 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t2);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, near == Double.POSITIVE_INFINITY ? far : -(near * _t2));
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveFrustumSlice_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far) {
        double _t2 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        var _c1 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(2, _t2);
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12).withLane(2, near == Double.POSITIVE_INFINITY ? far : near * _t2);
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveOffCenterFov_no_lh(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveOffCenterFov_no_lh_fma(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
        return perspectiveOffCenterFov_no_lh_mulAdd(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
    }

    public static double[] perspectiveOffCenterFov_no_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t11_inv = 1.0 / tanSpan_fma(angleRight - angleLeft, _t0, _t1);
        double _t12_inv = 1.0 / tanSpan_fma(angleUp - angleDown, _t2, _t3);
        double _t14 = far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near);
        perspectiveOffCenterFov_no_lh_fma_s8b45defb_v(dest, destOffset, src, srcOffset, _t14, _t11_inv + _t11_inv, _t12_inv + _t12_inv, -(_t12_inv * (_t2 + _t3)), -(_t11_inv * (_t0 + _t1)), far < near ? java.lang.Math.fma(-far, _t14, far) : java.lang.Math.fma(-near, _t14, -near));
        return dest;
    }

    private static void perspectiveOffCenterFov_no_lh_fma_s8b45defb_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t14, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t14), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _h0).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] perspectiveOffCenterFov_no_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        perspectiveOffCenterFov_no_lh_mulAdd_sd28419b4_v(dest, destOffset, src, srcOffset, near, far, _t0, _t1, _t2, _t3, 1.0 / tanSpan_mulAdd(angleRight - angleLeft, _t0, _t1), 1.0 / tanSpan_mulAdd(angleUp - angleDown, _t2, _t3), far == Double.POSITIVE_INFINITY ? 1.0 : near == Double.POSITIVE_INFINITY ? -1.0 : (far + near) / (far - near));
        return dest;
    }

    private static void perspectiveOffCenterFov_no_lh_mulAdd_sd28419b4_v(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far, double _t0, double _t1, double _t2, double _t3, double _t11_inv, double _t12_inv, double _t14) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t12_inv * (_t2 + _t3)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t11_inv * (_t0 + _t1)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t12_inv + _t12_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (1 - _t14) : -near * (_t14 + 1))).intoArray(dest, destOffset + 12);
    }

    public static double[] perspectiveOffCenterFov_no_rh(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveOffCenterFov_no_rh_fma(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
        return perspectiveOffCenterFov_no_rh_mulAdd(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
    }

    public static double[] perspectiveOffCenterFov_no_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t11_inv = 1.0 / tanSpan_fma(angleRight - angleLeft, _t0, _t1);
        double _t12_inv = 1.0 / tanSpan_fma(angleUp - angleDown, _t2, _t3);
        double _t14 = far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far);
        perspectiveOffCenterFov_no_rh_fma_s1abe499d_v(dest, destOffset, src, srcOffset, _t14, _t11_inv + _t11_inv, _t12_inv + _t12_inv, _t12_inv * (_t2 + _t3), _t11_inv * (_t0 + _t1), far < near ? java.lang.Math.fma(far, _t14, far) : java.lang.Math.fma(near, _t14, -near));
        return dest;
    }

    private static void perspectiveOffCenterFov_no_rh_fma_s1abe499d_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t14, double _h0, double _h1, double _h2, double _h3, double _h4) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t14), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg())));
        DoubleVector.broadcast(_SIMD_SPECIES, _h0).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).intoArray(dest, destOffset + 12);
    }

    public static double[] perspectiveOffCenterFov_no_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        perspectiveOffCenterFov_no_rh_mulAdd_sae5ccc5e_v(dest, destOffset, src, srcOffset, near, far, _t0, _t1, _t2, _t3, 1.0 / tanSpan_mulAdd(angleRight - angleLeft, _t0, _t1), 1.0 / tanSpan_mulAdd(angleUp - angleDown, _t2, _t3), far == Double.POSITIVE_INFINITY ? -1.0 : near == Double.POSITIVE_INFINITY ? 1.0 : (far + near) / (near - far));
        return dest;
    }

    private static void perspectiveOffCenterFov_no_rh_mulAdd_sae5ccc5e_v(double[] dest, int destOffset, double[] src, int srcOffset, double near, double far, double _t0, double _t1, double _t2, double _t3, double _t11_inv, double _t12_inv, double _t14) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12_inv * (_t2 + _t3))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv * (_t0 + _t1))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t12_inv + _t12_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, far < near ? far * (_t14 + 1) : near * (_t14 - 1))).intoArray(dest, destOffset + 12);
    }

    public static double[] perspectiveOffCenterFov_zo_lh(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveOffCenterFov_zo_lh_fma(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
        return perspectiveOffCenterFov_zo_lh_mulAdd(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
    }

    public static double[] perspectiveOffCenterFov_zo_lh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t10_inv = 1.0 / tanSpan_fma(angleRight - angleLeft, _t0, _t1);
        double _t11_inv = 1.0 / tanSpan_fma(angleUp - angleDown, _t2, _t3);
        double _t12 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t12), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t11_inv * (_t2 + _t3))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t10_inv * (_t0 + _t1))), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv + _t10_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t12))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveOffCenterFov_zo_lh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t10_inv = 1.0 / tanSpan_mulAdd(angleRight - angleLeft, _t0, _t1);
        double _t11_inv = 1.0 / tanSpan_mulAdd(angleUp - angleDown, _t2, _t3);
        double _t12 = far == Double.POSITIVE_INFINITY ? 1.0 : far / (far - near);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t11_inv * (_t2 + _t3)))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t10_inv * (_t0 + _t1)))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv + _t10_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : -(near * _t12))).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveOffCenterFov_zo_rh(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        if (SimdSupport.USE_FMA) return perspectiveOffCenterFov_zo_rh_fma(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
        return perspectiveOffCenterFov_zo_rh_mulAdd(dest, destOffset, src, srcOffset, angleLeft, angleRight, angleDown, angleUp, near, far);
    }

    public static double[] perspectiveOffCenterFov_zo_rh_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t10_inv = 1.0 / tanSpan_fma(angleRight - angleLeft, _t0, _t1);
        double _t11_inv = 1.0 / tanSpan_fma(angleUp - angleDown, _t2, _t3);
        double _t12 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t12), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv * (_t2 + _t3)), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv * (_t0 + _t1)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).neg())));
        DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv + _t10_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t12)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] perspectiveOffCenterFov_zo_rh_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleLeft, double angleRight, double angleDown, double angleUp, double near, double far) {
        double _t0 = Math.tan(angleLeft);
        double _t1 = Math.tan(angleRight);
        double _t2 = Math.tan(angleDown);
        double _t3 = Math.tan(angleUp);
        double _t10_inv = 1.0 / tanSpan_mulAdd(angleRight - angleLeft, _t0, _t1);
        double _t11_inv = 1.0 / tanSpan_mulAdd(angleUp - angleDown, _t2, _t3);
        double _t12 = far == Double.POSITIVE_INFINITY ? -1.0 : far / (near - far);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c2 = _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv * (_t2 + _t3))).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv * (_t0 + _t1))).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _t10_inv + _t10_inv).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _t11_inv + _t11_inv).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, near == Double.POSITIVE_INFINITY ? far : near * _t12)).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] pickMatrix(double[] dest, int destOffset, double[] src, int srcOffset, double centerX, double centerY, double deltaX, double deltaY, double vpX, double vpY, double vpW, double vpH) {
        if (SimdSupport.USE_FMA) return pickMatrix_fma(dest, destOffset, src, srcOffset, centerX, centerY, deltaX, deltaY, vpX, vpY, vpW, vpH);
        return pickMatrix_mulAdd(dest, destOffset, src, srcOffset, centerX, centerY, deltaX, deltaY, vpX, vpY, vpW, vpH);
    }

    public static double[] pickMatrix_fma(double[] dest, int destOffset, double[] src, int srcOffset, double centerX, double centerY, double deltaX, double deltaY, double vpX, double vpY, double vpW, double vpH) {
        double _t4 = 1.0 / deltaX;
        double _t5 = 1.0 / deltaY;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-2.0, centerX - vpX, vpW) * _t4), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-2.0, centerY - vpY, vpH) * _t5), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, vpW * _t4)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, vpH * _t5)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] pickMatrix_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double centerX, double centerY, double deltaX, double deltaY, double vpX, double vpY, double vpW, double vpH) {
        double _t4 = 1.0 / deltaX;
        double _t5 = 1.0 / deltaY;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, (vpW - 2.0 * (centerX - vpX)) * _t4)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, (vpH - 2.0 * (centerY - vpY)) * _t5)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, vpW * _t4)).intoArray(dest, destOffset);
        _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, vpH * _t5)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] preRotateAround(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return preRotateAround_fma(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
        return preRotateAround_mulAdd(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
    }

    public static double[] preRotateAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _t0 = -pivotZ;
        double _t1 = -rotY;
        double _t3 = -rotX;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotZ * _t7;
        double _t10 = rotW * _t7;
        double _t11 = rotW * _t5;
        double _t13 = java.lang.Math.fma(-rotZ, _t7, 1.0);
        double _t15 = java.lang.Math.fma(rotZ, _t5, _t8);
        double _t18 = java.lang.Math.fma(rotY, _t5, _t10);
        double _t19 = java.lang.Math.fma(rotZ, _t6, _t11);
        double _t21 = java.lang.Math.fma(rotY, _t5, -_t10);
        double _t22 = java.lang.Math.fma(rotZ, _t6, -_t11);
        double _t23 = java.lang.Math.fma(rotZ, _t5, -_t8);
        preRotateAround_fma_s5306fd9d_v(dest, destOffset, src, srcOffset, _t15, _t18, _t19, _t21, _t22, _t23, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t6, _t9), -(pivotY * _t21))), java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t5, _t9), -(pivotX * _t18))), java.lang.Math.fma(-pivotY, _t19, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t5, rotY * _t6), -(pivotX * _t23))), java.lang.Math.fma(_t3, _t5, java.lang.Math.fma(_t1, _t6, 1.0)), java.lang.Math.fma(_t1, _t6, _t13), java.lang.Math.fma(_t3, _t5, _t13));
        return dest;
    }

    private static void preRotateAround_fma_s5306fd9d_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t15, double _t18, double _t19, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t22).withLane(2, _h3);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h4).withLane(1, _t18).withLane(2, _t23);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t21).withLane(1, _h5).withLane(2, _t19);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _t0 = -pivotZ;
        double _t1 = -rotY;
        double _t3 = -rotX;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotZ * _t7;
        double _t10 = rotW * _t7;
        double _t11 = rotW * _t5;
        double _t13 = 1.0 - rotZ * _t7;
        double _t15 = rotZ * _t5 + _t8;
        double _t18 = rotY * _t5 + _t10;
        double _t19 = rotZ * _t6 + _t11;
        double _t21 = rotY * _t5 - _t10;
        double _t22 = rotZ * _t6 - _t11;
        double _t23 = rotZ * _t5 - _t8;
        preRotateAround_mulAdd_s3b7753b6_v(dest, destOffset, src, srcOffset, _t15, _t18, _t19, _t21, _t22, _t23, _t0 * _t15 + (pivotX * (rotY * _t6 + _t9) - pivotY * _t21), _t0 * _t22 + (pivotY * (rotX * _t5 + _t9) - pivotX * _t18), pivotZ * (rotX * _t5 + rotY * _t6) - pivotX * _t23 - pivotY * _t19, _t3 * _t5 + (_t1 * _t6 + 1.0), _t1 * _t6 + _t13, _t3 * _t5 + _t13);
        return dest;
    }

    private static void preRotateAround_mulAdd_s3b7753b6_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t15, double _t18, double _t19, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t22).withLane(2, _h3);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h4).withLane(1, _t18).withLane(2, _t23);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t21).withLane(1, _h5).withLane(2, _t19);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return preRotateAround_fma(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
        return preRotateAround_mulAdd(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
    }

    public static double[] preRotateAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _pivotx = pivot[pivotOffset];
        double _roty = rot[rotOffset + 1];
        double _pivoty = pivot[pivotOffset + 1];
        double _rotx = rot[rotOffset];
        double _pivotz = pivot[pivotOffset + 2];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _t1 = -_roty;
        double _t3 = -_rotx;
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t10 = _rotw * _t7;
        double _t11 = _rotw * _t5;
        double _t13 = java.lang.Math.fma(-_rotz, _t7, 1.0);
        double _t19 = java.lang.Math.fma(_rotz, _t6, _t11);
        double _t23 = java.lang.Math.fma(_rotz, _t5, -_t8);
        preRotateAround_fma_sbdfa813d_v(dest, destOffset, src, srcOffset, _pivotx, _roty, _pivoty, _rotx, -_pivotz, _t5, _t6, _rotz * _t7, java.lang.Math.fma(_rotz, _t5, _t8), java.lang.Math.fma(_roty, _t5, _t10), _t19, java.lang.Math.fma(_roty, _t5, -_t10), java.lang.Math.fma(_rotz, _t6, -_t11), _t23, java.lang.Math.fma(-_pivoty, _t19, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t5, _roty * _t6), -(_pivotx * _t23))), java.lang.Math.fma(_t3, _t5, java.lang.Math.fma(_t1, _t6, 1.0)), java.lang.Math.fma(_t1, _t6, _t13), java.lang.Math.fma(_t3, _t5, _t13));
        return dest;
    }

    private static void preRotateAround_fma_sbdfa813d_v(double[] dest, int destOffset, double[] src, int srcOffset, double _pivotx, double _roty, double _pivoty, double _rotx, double _t0, double _t5, double _t6, double _t9, double _t15, double _t18, double _t19, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t6, _t9), -(_pivoty * _t21)))).withLane(1, java.lang.Math.fma(_t0, _t22, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t5, _t9), -(_pivotx * _t18)))).withLane(2, _h0).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t22).withLane(2, _h1);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h2).withLane(1, _t18).withLane(2, _t23);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t21).withLane(1, _h3).withLane(2, _t19);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _pivotx = pivot[pivotOffset];
        double _roty = rot[rotOffset + 1];
        double _pivoty = pivot[pivotOffset + 1];
        double _rotx = rot[rotOffset];
        double _pivotz = pivot[pivotOffset + 2];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _t1 = -_roty;
        double _t3 = -_rotx;
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t10 = _rotw * _t7;
        double _t11 = _rotw * _t5;
        double _t13 = 1.0 - _rotz * _t7;
        double _t19 = _rotz * _t6 + _t11;
        double _t23 = _rotz * _t5 - _t8;
        preRotateAround_mulAdd_sd915c628_v(dest, destOffset, src, srcOffset, _pivotx, _roty, _pivoty, _rotx, -_pivotz, _t5, _t6, _rotz * _t7, _rotz * _t5 + _t8, _roty * _t5 + _t10, _t19, _roty * _t5 - _t10, _rotz * _t6 - _t11, _t23, _pivotz * (_rotx * _t5 + _roty * _t6) - _pivotx * _t23 - _pivoty * _t19, _t3 * _t5 + (_t1 * _t6 + 1.0), _t1 * _t6 + _t13, _t3 * _t5 + _t13);
        return dest;
    }

    private static void preRotateAround_mulAdd_sd915c628_v(double[] dest, int destOffset, double[] src, int srcOffset, double _pivotx, double _roty, double _pivoty, double _rotx, double _t0, double _t5, double _t6, double _t9, double _t15, double _t18, double _t19, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t0 * _t15 + (_pivotx * (_roty * _t6 + _t9) - _pivoty * _t21)).withLane(1, _t0 * _t22 + (_pivoty * (_rotx * _t5 + _t9) - _pivotx * _t18)).withLane(2, _h0).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t22).withLane(2, _h1);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _h2).withLane(1, _t18).withLane(2, _t23);
        var _sv3 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t21).withLane(1, _h3).withLane(2, _t19);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAxis(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (SimdSupport.USE_FMA) return preRotateAxis_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    public static double[] preRotateAxis_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        preRotateAxis_fma_s995bbb1c_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, java.lang.Math.fma(-axisX, _t0, axisX), java.lang.Math.fma(-axisY, _t0, axisY));
        return dest;
    }

    private static void preRotateAxis_fma_s995bbb1c_v(double[] dest, int destOffset, double[] src, int srcOffset, double axisX, double axisY, double axisZ, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisZ, _t14, _t8)).withLane(1, java.lang.Math.fma(axisZ, _t15, -_t10)).withLane(2, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisX, _t14, _t0)).withLane(1, java.lang.Math.fma(axisY, _t14, _t9)).withLane(2, java.lang.Math.fma(axisZ, _t14, -_t8));
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisY, _t14, -_t9)).withLane(1, java.lang.Math.fma(axisY, _t15, _t0)).withLane(2, java.lang.Math.fma(axisZ, _t15, _t10));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAxis_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        preRotateAxis_mulAdd_sbf6928a1_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, axisX * (1 - _t0), axisY * (1 - _t0));
        return dest;
    }

    private static void preRotateAxis_mulAdd_sbf6928a1_v(double[] dest, int destOffset, double[] src, int srcOffset, double axisX, double axisY, double axisZ, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, axisZ * _t14 + _t8).withLane(1, axisZ * _t15 - _t10).withLane(2, axisZ * (axisZ * (1 - _t0)) + _t0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, axisX * _t14 + _t0).withLane(1, axisY * _t14 + _t9).withLane(2, axisZ * _t14 - _t8);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, axisY * _t14 - _t9).withLane(1, axisY * _t15 + _t0).withLane(2, axisZ * _t15 + _t10);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAxis(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        if (SimdSupport.USE_FMA) return preRotateAxis_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    public static double[] preRotateAxis_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _axisz = axis[axisOffset + 2];
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        preRotateAxis_fma_s703295d2_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, java.lang.Math.fma(-_axisx, _t0, _axisx), java.lang.Math.fma(-_axisy, _t0, _axisy));
        return dest;
    }

    private static void preRotateAxis_fma_s703295d2_v(double[] dest, int destOffset, double[] src, int srcOffset, double _axisz, double _axisx, double _axisy, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisz, _t14, _t8)).withLane(1, java.lang.Math.fma(_axisz, _t15, -_t10)).withLane(2, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisx, _t14, _t0)).withLane(1, java.lang.Math.fma(_axisy, _t14, _t9)).withLane(2, java.lang.Math.fma(_axisz, _t14, -_t8));
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisy, _t14, -_t9)).withLane(1, java.lang.Math.fma(_axisy, _t15, _t0)).withLane(2, java.lang.Math.fma(_axisz, _t15, _t10));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateAxis_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _axisz = axis[axisOffset + 2];
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        preRotateAxis_mulAdd_sb318cd01_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, _axisx * (1 - _t0), _axisy * (1 - _t0));
        return dest;
    }

    private static void preRotateAxis_mulAdd_sb318cd01_v(double[] dest, int destOffset, double[] src, int srcOffset, double _axisz, double _axisx, double _axisy, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _axisz * _t14 + _t8).withLane(1, _axisz * _t15 - _t10).withLane(2, _axisz * (_axisz * (1 - _t0)) + _t0);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _axisx * _t14 + _t0).withLane(1, _axisy * _t14 + _t9).withLane(2, _axisz * _t14 - _t8);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _axisy * _t14 - _t9).withLane(1, _axisy * _t15 + _t0).withLane(2, _axisz * _t15 + _t10);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateQuat(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (SimdSupport.USE_FMA) return preRotateQuat_fma(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        return preRotateQuat_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
    }

    public static double[] preRotateQuat_fma(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        preRotateQuat_fma_s872a8523_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, java.lang.Math.fma(-qZ, _t5, 1.0));
        return dest;
    }

    private static void preRotateQuat_fma_s872a8523_v(double[] dest, int destOffset, double[] src, int srcOffset, double qY, double qZ, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(qZ, _t3, _t6)).withLane(1, java.lang.Math.fma(qZ, _t4, -_t8)).withLane(2, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t0, _t4, _t9)).withLane(1, java.lang.Math.fma(qY, _t3, _t7)).withLane(2, java.lang.Math.fma(qZ, _t3, -_t6));
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(qY, _t3, -_t7)).withLane(1, java.lang.Math.fma(_t2, _t3, _t9)).withLane(2, java.lang.Math.fma(qZ, _t4, _t8));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateQuat_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        preRotateQuat_mulAdd_s51543db2_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, 1.0 - qZ * _t5);
        return dest;
    }

    private static void preRotateQuat_mulAdd_s51543db2_v(double[] dest, int destOffset, double[] src, int srcOffset, double qY, double qZ, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, qZ * _t3 + _t6).withLane(1, qZ * _t4 - _t8).withLane(2, _t2 * _t3 + (_t0 * _t4 + 1.0));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t0 * _t4 + _t9).withLane(1, qY * _t3 + _t7).withLane(2, qZ * _t3 - _t6);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, qY * _t3 - _t7).withLane(1, _t2 * _t3 + _t9).withLane(2, qZ * _t4 + _t8);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateQuat(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        if (SimdSupport.USE_FMA) return preRotateQuat_fma(dest, destOffset, src, srcOffset, q, qOffset);
        return preRotateQuat_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
    }

    public static double[] preRotateQuat_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qz = q[qOffset + 2];
        double _qy = q[qOffset + 1];
        double _qx = q[qOffset];
        double _qw = q[qOffset + 3];
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        preRotateQuat_fma_s78c6ffd6_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, java.lang.Math.fma(-_qz, _t5, 1.0));
        return dest;
    }

    private static void preRotateQuat_fma_s78c6ffd6_v(double[] dest, int destOffset, double[] src, int srcOffset, double _qz, double _qy, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_qz, _t3, _t6)).withLane(1, java.lang.Math.fma(_qz, _t4, -_t8)).withLane(2, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0)));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t0, _t4, _t9)).withLane(1, java.lang.Math.fma(_qy, _t3, _t7)).withLane(2, java.lang.Math.fma(_qz, _t3, -_t6));
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_qy, _t3, -_t7)).withLane(1, java.lang.Math.fma(_t2, _t3, _t9)).withLane(2, java.lang.Math.fma(_qz, _t4, _t8));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preRotateQuat_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qz = q[qOffset + 2];
        double _qy = q[qOffset + 1];
        double _qx = q[qOffset];
        double _qw = q[qOffset + 3];
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        preRotateQuat_mulAdd_sa065509_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, 1.0 - _qz * _t5);
        return dest;
    }

    private static void preRotateQuat_mulAdd_sa065509_v(double[] dest, int destOffset, double[] src, int srcOffset, double _qz, double _qy, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _qz * _t3 + _t6).withLane(1, _qz * _t4 - _t8).withLane(2, _t2 * _t3 + (_t0 * _t4 + 1.0));
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _t0 * _t4 + _t9).withLane(1, _qy * _t3 + _t7).withLane(2, _qz * _t3 - _t6);
        var _sv2 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, _qy * _t3 - _t7).withLane(1, _t2 * _t3 + _t9).withLane(2, _qz * _t4 + _t8);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, 0.0).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static double[] preScale(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, vX).withLane(1, vY).withLane(2, vZ).withLane(3, 1.0);
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).mul(_sv0).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScale(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _vx).withLane(1, _vy).withLane(2, _vz).withLane(3, 1.0);
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).mul(_sv0).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScale(double[] dest, int destOffset, double[] src, int srcOffset, double s) {
        for (int _li = 0; _li < 4; _li++) {
            DoubleVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
    }

    public static double[] preScaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _t0 = 1.0 - s;
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, pivotX * _t0).withLane(1, pivotY * _t0).withLane(2, pivotZ * _t0);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0).fma(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0), DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _t0 = 1.0 - s;
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, pivotX * _t0).withLane(1, pivotY * _t0).withLane(2, pivotZ * _t0);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0).mul(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).add(DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    public static double[] preScaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = 1.0 - s;
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _pivotx * _t0).withLane(1, _pivoty * _t0).withLane(2, _pivotz * _t0);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0).fma(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0), DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        double _t0 = 1.0 - s;
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _pivotx * _t0).withLane(1, _pivoty * _t0).withLane(2, _pivotz * _t0);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0).mul(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).add(DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
    }

    public static double[] preScaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, sX).withLane(1, sY).withLane(2, sZ).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(SIMD_SPECIES).withLane(0, pivotX * (1.0 - sX)).withLane(1, pivotY * (1.0 - sY)).withLane(2, pivotZ * (1.0 - sZ));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0), DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, sX).withLane(1, sY).withLane(2, sZ).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(SIMD_SPECIES).withLane(0, pivotX * (1.0 - sX)).withLane(1, pivotY * (1.0 - sY)).withLane(2, pivotZ * (1.0 - sZ));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).add(DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    public static double[] preScaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _sx).withLane(1, _sy).withLane(2, _sz).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _pivotx * (1.0 - _sx)).withLane(1, _pivoty * (1.0 - _sy)).withLane(2, _pivotz * (1.0 - _sz));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0), DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preScaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        double _pivotx = pivot[pivotOffset];
        double _pivoty = pivot[pivotOffset + 1];
        double _pivotz = pivot[pivotOffset + 2];
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _sx).withLane(1, _sy).withLane(2, _sz).withLane(3, 1.0);
        var _sv1 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _pivotx * (1.0 - _sx)).withLane(1, _pivoty * (1.0 - _sy)).withLane(2, _pivotz * (1.0 - _sz));
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).add(DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preTranslate(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        if (SimdSupport.USE_FMA) return preTranslate_fma(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return preTranslate_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
    }

    public static double[] preTranslate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, vX).withLane(1, vY).withLane(2, vZ);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).fma(_sv0, DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preTranslate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, vX).withLane(1, vY).withLane(2, vZ);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0).add(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preTranslate(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        if (SimdSupport.USE_FMA) return preTranslate_fma(dest, destOffset, src, srcOffset, v, vOffset);
        return preTranslate_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
    }

    public static double[] preTranslate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _vx).withLane(1, _vy).withLane(2, _vz);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).fma(_sv0, DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] preTranslate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        double _vx = v[vOffset];
        double _vy = v[vOffset + 1];
        double _vz = v[vOffset + 2];
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, _vx).withLane(1, _vy).withLane(2, _vz);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = srcOffset + _li * 4;
            DoubleVector.broadcast(SIMD_SPECIES, src[_lo0 + 3]).mul(_sv0).add(DoubleVector.fromArray(SIMD_SPECIES, src, _lo0)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static double[] reflect(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ) {
        if (SimdSupport.USE_FMA) return reflect_fma(dest, destOffset, src, srcOffset, normalX, normalY, normalZ);
        return reflect_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ);
    }

    public static double[] reflect_fma(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ) {
        double _t0 = -2.0 * normalX;
        double _t1 = -2.0 * normalY;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, normalZ * _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, normalY * _t0);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, normalZ * _t1);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(normalX, _t0, 1.0)), _sv3.mul(_sv4))).intoArray(dest, destOffset);
        _sv0.fma(_sv5, _sv2.fma(_sv4, _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(normalY, _t1, 1.0))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(normalZ, -2.0 * normalZ, 1.0)), _sv2.fma(_sv1, _sv3.mul(_sv5))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] reflect_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ) {
        double _t0 = -2.0 * normalX;
        double _t1 = -2.0 * normalY;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, normalZ * _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, normalY * _t0);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, normalZ * _t1);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, normalX * _t0 + 1.0)).add(_sv3.mul(_sv4))).intoArray(dest, destOffset);
        _sv0.mul(_sv5).add(_sv2.mul(_sv4).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, normalY * _t1 + 1.0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, normalZ * (-2.0 * normalZ) + 1.0)).add(_sv2.mul(_sv1).add(_sv3.mul(_sv5))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] reflect(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        if (SimdSupport.USE_FMA) return reflect_fma(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static double[] reflect_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        double _normalz = normal[normalOffset + 2];
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _t0 = -2.0 * _normalx;
        double _t1 = -2.0 * _normaly;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _normalz * _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, _normaly * _t0);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, _normalz * _t1);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_normalx, _t0, 1.0)), _sv3.mul(_sv4))).intoArray(dest, destOffset);
        _sv0.fma(_sv5, _sv2.fma(_sv4, _sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_normaly, _t1, 1.0))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_normalz, -2.0 * _normalz, 1.0)), _sv2.fma(_sv1, _sv3.mul(_sv5))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] reflect_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        double _normalz = normal[normalOffset + 2];
        double _normalx = normal[normalOffset];
        double _normaly = normal[normalOffset + 1];
        double _t0 = -2.0 * _normalx;
        double _t1 = -2.0 * _normaly;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _normalz * _t0);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv4 = DoubleVector.broadcast(_SIMD_SPECIES, _normaly * _t0);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, _normalz * _t1);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _normalx * _t0 + 1.0)).add(_sv3.mul(_sv4))).intoArray(dest, destOffset);
        _sv0.mul(_sv5).add(_sv2.mul(_sv4).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, _normaly * _t1 + 1.0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _normalz * (-2.0 * _normalz) + 1.0)).add(_sv2.mul(_sv1).add(_sv3.mul(_sv5))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateAround(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return rotateAround_fma(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
        return rotateAround_mulAdd(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
    }

    public static double[] rotateAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _t0 = -rotY;
        double _t2 = -rotX;
        double _t3 = -pivotZ;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotW * _t7;
        double _t10 = rotW * _t5;
        double _t11 = rotZ * _t7;
        double _t13 = java.lang.Math.fma(-rotZ, _t7, 1.0);
        double _t15 = java.lang.Math.fma(rotY, _t5, _t9);
        double _t16 = java.lang.Math.fma(rotZ, _t6, _t10);
        double _t17 = java.lang.Math.fma(rotZ, _t5, _t8);
        double _t21 = java.lang.Math.fma(rotZ, _t5, -_t8);
        double _t22 = java.lang.Math.fma(rotY, _t5, -_t9);
        double _t23 = java.lang.Math.fma(rotZ, _t6, -_t10);
        rotateAround_fma_s9107c306_v(dest, destOffset, src, srcOffset, _t15, _t16, _t17, _t21, _t22, _t23, java.lang.Math.fma(_t0, _t6, _t13), java.lang.Math.fma(_t2, _t5, _t13), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t6, 1.0)), java.lang.Math.fma(_t3, _t17, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t6, _t11), -(pivotY * _t22))), java.lang.Math.fma(_t3, _t23, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t5, _t11), -(pivotX * _t15))), java.lang.Math.fma(-pivotY, _t16, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t5, rotY * _t6), -(pivotX * _t21))));
        return dest;
    }

    private static void rotateAround_fma_s9107c306_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h4), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h5), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t21), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h0), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t15)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t16), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t22), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t17), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t23)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double rotX, double rotY, double rotZ, double rotW, double pivotX, double pivotY, double pivotZ) {
        double _t0 = -rotY;
        double _t2 = -rotX;
        double _t3 = -pivotZ;
        double _t5 = rotX + rotX;
        double _t6 = rotY + rotY;
        double _t7 = rotZ + rotZ;
        double _t8 = rotW * _t6;
        double _t9 = rotW * _t7;
        double _t10 = rotW * _t5;
        double _t11 = rotZ * _t7;
        double _t13 = 1.0 - rotZ * _t7;
        double _t15 = rotY * _t5 + _t9;
        double _t16 = rotZ * _t6 + _t10;
        double _t17 = rotZ * _t5 + _t8;
        double _t21 = rotZ * _t5 - _t8;
        double _t22 = rotY * _t5 - _t9;
        double _t23 = rotZ * _t6 - _t10;
        rotateAround_mulAdd_s6f860be3_v(dest, destOffset, src, srcOffset, _t15, _t16, _t17, _t21, _t22, _t23, _t0 * _t6 + _t13, _t2 * _t5 + _t13, _t2 * _t5 + (_t0 * _t6 + 1.0), _t3 * _t17 + (pivotX * (rotY * _t6 + _t11) - pivotY * _t22), _t3 * _t23 + (pivotY * (rotX * _t5 + _t11) - pivotX * _t15), pivotZ * (rotX * _t5 + rotY * _t6) - pivotX * _t21 - pivotY * _t16);
        return dest;
    }

    private static void rotateAround_mulAdd_s6f860be3_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h3)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h5)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t21)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t15)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t16)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t22)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t17)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t23)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return rotateAround_fma(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
        return rotateAround_mulAdd(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
    }

    public static double[] rotateAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _pivotx = pivot[pivotOffset];
        double _roty = rot[rotOffset + 1];
        double _pivoty = pivot[pivotOffset + 1];
        double _rotx = rot[rotOffset];
        double _pivotz = pivot[pivotOffset + 2];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _t0 = -_roty;
        double _t2 = -_rotx;
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t9 = _rotw * _t7;
        double _t10 = _rotw * _t5;
        double _t13 = java.lang.Math.fma(-_rotz, _t7, 1.0);
        double _t16 = java.lang.Math.fma(_rotz, _t6, _t10);
        double _t21 = java.lang.Math.fma(_rotz, _t5, -_t8);
        rotateAround_fma_s3319d5f8_v(dest, destOffset, src, srcOffset, _pivotx, _roty, _pivoty, _rotx, -_pivotz, _t5, _t6, _rotz * _t7, java.lang.Math.fma(_roty, _t5, _t9), _t16, java.lang.Math.fma(_rotz, _t5, _t8), _t21, java.lang.Math.fma(_roty, _t5, -_t9), java.lang.Math.fma(_rotz, _t6, -_t10), java.lang.Math.fma(_t0, _t6, _t13), java.lang.Math.fma(_t2, _t5, _t13), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t6, 1.0)), java.lang.Math.fma(-_pivoty, _t16, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t5, _roty * _t6), -(_pivotx * _t21))));
        return dest;
    }

    private static void rotateAround_fma_s3319d5f8_v(double[] dest, int destOffset, double[] src, int srcOffset, double _pivotx, double _roty, double _pivoty, double _rotx, double _t3, double _t5, double _t6, double _t11, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23, double _h0, double _h1, double _h2, double _h3) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t3, _t17, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t6, _t11), -(_pivoty * _t22)))), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t3, _t23, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t5, _t11), -(_pivotx * _t15)))), _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h3), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t21), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h0), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t15)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t16), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t22), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h1)))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t17), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t23)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] rot, int rotOffset, double[] pivot, int pivotOffset) {
        double _roty = rot[rotOffset + 1];
        double _rotx = rot[rotOffset];
        double _pivotz = pivot[pivotOffset + 2];
        double _rotz = rot[rotOffset + 2];
        double _rotw = rot[rotOffset + 3];
        double _t5 = _rotx + _rotx;
        double _t6 = _roty + _roty;
        double _t7 = _rotz + _rotz;
        double _t8 = _rotw * _t6;
        double _t9 = _rotw * _t7;
        double _t10 = _rotw * _t5;
        return rotateAround_mulAdd_s6b6a071b_1(dest, destOffset, src, srcOffset, _roty, _rotx, _pivotz, pivot[pivotOffset], pivot[pivotOffset + 1], -_roty, -_rotx, -_pivotz, _t5, _t6, _rotz * _t7, 1.0 - _rotz * _t7, _roty * _t5 + _t9, _rotz * _t6 + _t10, _rotz * _t5 + _t8, _rotz * _t5 - _t8, _roty * _t5 - _t9, _rotz * _t6 - _t10);
    }

    /** Piece 2 of {@code rotateAround_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double[] rotateAround_mulAdd_s6b6a071b_1(double[] dest, int destOffset, double[] src, int srcOffset, double _roty, double _rotx, double _pivotz, double _pivotx, double _pivoty, double _t0, double _t2, double _t3, double _t5, double _t6, double _t11, double _t13, double _t15, double _t16, double _t17, double _t21, double _t22, double _t23) {
        rotateAround_mulAdd_s6f860be3_v(dest, destOffset, src, srcOffset, _t15, _t16, _t17, _t21, _t22, _t23, _t0 * _t6 + _t13, _t2 * _t5 + _t13, _t2 * _t5 + (_t0 * _t6 + 1.0), _t3 * _t17 + (_pivotx * (_roty * _t6 + _t11) - _pivoty * _t22), _t3 * _t23 + (_pivoty * (_rotx * _t5 + _t11) - _pivotx * _t15), _pivotz * (_rotx * _t5 + _roty * _t6) - _pivotx * _t21 - _pivoty * _t16);
        return dest;
    }

    public static double[] rotateAxis(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (SimdSupport.USE_FMA) return rotateAxis_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    public static double[] rotateAxis_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        rotateAxis_fma_s118d95b9_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, java.lang.Math.fma(-axisX, _t0, axisX), java.lang.Math.fma(-axisY, _t0, axisY));
        return dest;
    }

    private static void rotateAxis_fma_s118d95b9_v(double[] dest, int destOffset, double[] src, int srcOffset, double axisX, double axisY, double axisZ, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisZ, _t14, -_t8)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisX, _t14, _t0)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisY, _t14, _t9))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisZ, _t15, _t10)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisY, _t14, -_t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisY, _t15, _t0))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisZ, _t14, _t8)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(axisZ, _t15, -_t10))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAxis_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        rotateAxis_mulAdd_s461c3d92_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, axisX * (1 - _t0), axisY * (1 - _t0));
        return dest;
    }

    private static void rotateAxis_mulAdd_s461c3d92_v(double[] dest, int destOffset, double[] src, int srcOffset, double axisX, double axisY, double axisZ, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisZ * _t14 - _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisX * _t14 + _t0)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisY * _t14 + _t9)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisZ * _t15 + _t10)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisY * _t14 - _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisY * _t15 + _t0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisZ * (axisZ * (1 - _t0)) + _t0)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisZ * _t14 + _t8)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, axisZ * _t15 - _t10)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAxis(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        if (SimdSupport.USE_FMA) return rotateAxis_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    public static double[] rotateAxis_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _axisz = axis[axisOffset + 2];
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        rotateAxis_fma_s84fc82b9_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, java.lang.Math.fma(-_axisx, _t0, _axisx), java.lang.Math.fma(-_axisy, _t0, _axisy));
        return dest;
    }

    private static void rotateAxis_fma_s84fc82b9_v(double[] dest, int destOffset, double[] src, int srcOffset, double _axisz, double _axisx, double _axisy, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t14, -_t8)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisx, _t14, _t0)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t14, _t9))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t15, _t10)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t14, -_t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t15, _t0))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t14, _t8)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t15, -_t10))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateAxis_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] axis, int axisOffset, double angle) {
        double _axisz = axis[axisOffset + 2];
        double _axisx = axis[axisOffset];
        double _axisy = axis[axisOffset + 1];
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        rotateAxis_mulAdd_sabf16874_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, _axisx * (1 - _t0), _axisy * (1 - _t0));
        return dest;
    }

    private static void rotateAxis_mulAdd_sabf16874_v(double[] dest, int destOffset, double[] src, int srcOffset, double _axisz, double _axisx, double _axisy, double _t0, double _t8, double _t9, double _t10, double _t14, double _t15) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisz * _t14 - _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisx * _t14 + _t0)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisy * _t14 + _t9)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisz * _t15 + _t10)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisy * _t14 - _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisy * _t15 + _t0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisz * (_axisz * (1 - _t0)) + _t0)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisz * _t14 + _t8)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _axisz * _t15 - _t10)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateQuat(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        if (SimdSupport.USE_FMA) return rotateQuat_fma(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        return rotateQuat_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
    }

    public static double[] rotateQuat_fma(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        rotateQuat_fma_sff33a8b2_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, java.lang.Math.fma(-qZ, _t5, 1.0));
        return dest;
    }

    private static void rotateQuat_fma_sff33a8b2_v(double[] dest, int destOffset, double[] src, int srcOffset, double qY, double qZ, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qZ, _t3, -_t6)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t0, _t4, _t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qY, _t3, _t7))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qZ, _t4, _t8)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qY, _t3, -_t7)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, _t9))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0))), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qZ, _t3, _t6)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(qZ, _t4, -_t8))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateQuat_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double qX, double qY, double qZ, double qW) {
        double _t3 = qX + qX;
        double _t4 = qY + qY;
        double _t5 = qZ + qZ;
        rotateQuat_mulAdd_sa23574f1_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, 1.0 - qZ * _t5);
        return dest;
    }

    private static void rotateQuat_mulAdd_sa23574f1_v(double[] dest, int destOffset, double[] src, int srcOffset, double qY, double qZ, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, qZ * _t3 - _t6)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t4 + _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, qY * _t3 + _t7)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, qZ * _t4 + _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, qY * _t3 - _t7)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + _t9)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + (_t0 * _t4 + 1.0))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, qZ * _t3 + _t6)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, qZ * _t4 - _t8)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateQuat(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        if (SimdSupport.USE_FMA) return rotateQuat_fma(dest, destOffset, src, srcOffset, q, qOffset);
        return rotateQuat_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
    }

    public static double[] rotateQuat_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qz = q[qOffset + 2];
        double _qy = q[qOffset + 1];
        double _qx = q[qOffset];
        double _qw = q[qOffset + 3];
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        rotateQuat_fma_s768c7609_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, java.lang.Math.fma(-_qz, _t5, 1.0));
        return dest;
    }

    private static void rotateQuat_fma_s768c7609_v(double[] dest, int destOffset, double[] src, int srcOffset, double _qz, double _qy, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t3, -_t6)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t0, _t4, _t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qy, _t3, _t7))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t4, _t8)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qy, _t3, -_t7)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, _t9))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0))), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t3, _t6)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t4, -_t8))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateQuat_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] q, int qOffset) {
        double _qz = q[qOffset + 2];
        double _qy = q[qOffset + 1];
        double _qx = q[qOffset];
        double _qw = q[qOffset + 3];
        double _t3 = _qx + _qx;
        double _t4 = _qy + _qy;
        double _t5 = _qz + _qz;
        rotateQuat_mulAdd_s9e0cc6e0_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, 1.0 - _qz * _t5);
        return dest;
    }

    private static void rotateQuat_mulAdd_s9e0cc6e0_v(double[] dest, int destOffset, double[] src, int srcOffset, double _qz, double _qy, double _t0, double _t2, double _t3, double _t4, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qz * _t3 - _t6)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t4 + _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qy * _t3 + _t7)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qz * _t4 + _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qy * _t3 - _t7)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + _t9)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + (_t0 * _t4 + 1.0))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qz * _t3 + _t6)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _qz * _t4 - _t8)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateTowards(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static double[] rotateTowards_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 5.048709793414476E-29, 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        rotateTowards_fma_scb757c8f_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void rotateTowards_fma_scb757c8f_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t26), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t27), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t28)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27))), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28))), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26)))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t14), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t12), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t13)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateTowards_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 5.048709793414476E-29 + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        rotateTowards_mulAdd_s24e3c210_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void rotateTowards_mulAdd_s24e3c210_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t12, double _t13, double _t14, double _t26, double _t27, double _t28) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t26)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t27)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t28)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12 * _t28 - _t13 * _t27)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t13 * _t26 - _t14 * _t28)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14 * _t27 - _t12 * _t26)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t13)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateTowards(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static double[] rotateTowards_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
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
        rotateTowards_fma_scb757c8f_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateTowards_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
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
        rotateTowards_mulAdd_s24e3c210_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateTowards(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static double[] rotateTowards_fma(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 2.2250738585072014E-308) ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        rotateTowards_fma_scb757c8f_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateTowards_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t11 = _t7 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t7) : 0.0;
        double _t18 = detCold(upX, upY, dirX, dirY) * _t11;
        double _t19 = detCold(upY, upZ, dirY, dirZ) * _t11;
        double _t20 = detCold(upZ, upX, dirZ, dirX) * _t11;
        double _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 2.2250738585072014E-308 ? 1.0 / java.lang.Math.sqrt(_t23) : 0.0;
        rotateTowards_mulAdd_s24e3c210_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateTowards(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static double[] rotateTowards_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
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
        rotateTowards_fma_scb757c8f_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateTowards_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] dir, int dirOffset, double[] up, int upOffset, double epsilon) {
        double _dirz = dir[dirOffset + 2];
        double _dirx = dir[dirOffset];
        double _diry = dir[dirOffset + 1];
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
        rotateTowards_mulAdd_s24e3c210_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static double[] rotateX(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return rotateX_fma(dest, destOffset, src, srcOffset, angle);
        return rotateX_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] rotateX_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _sv0.fma(_sv1, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset + 4);
        _sv2.fma(_sv1, _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateX_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset + 4);
        _sv2.mul(_sv1).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateXYZ(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleY, double angleZ) {
        if (SimdSupport.USE_FMA) return rotateXYZ_fma(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return rotateXYZ_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    public static double[] rotateXYZ_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        rotateXYZ_fma_sa4cfd303_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleY), _t3, _t4, Math.cosWithSin(angleY), _t0 * _t1, _t3 * _t4, _t3 * _t1, _t4 * _t0);
        return dest;
    }

    private static void rotateXYZ_fma_sa4cfd303_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t6, _t2, _t7)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t2, _t10))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t10, _t2, _t9)), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t7, _t2, _t6)), _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t4 * _t5))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t2), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t3 * _t5))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateXYZ_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleY, double angleZ) {
        double _t0 = Math.cosWithSin(angleX);
        double _t1 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleX);
        double _t4 = Math.sinWithCos(angleZ);
        rotateXYZ_mulAdd_s46fc8de6_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleY), _t3, _t4, Math.cosWithSin(angleY), _t0 * _t1, _t3 * _t4, _t3 * _t1, _t4 * _t0);
        return dest;
    }

    private static void rotateXYZ_mulAdd_s46fc8de6_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 - _t6 * _t2)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t2 + _t10)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10 * _t2 + _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6 - _t7 * _t2)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t4 * _t5))))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t3 * _t5))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateXZY(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleZ, double angleY) {
        if (SimdSupport.USE_FMA) return rotateXZY_fma(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return rotateXZY_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    public static double[] rotateXZY_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        rotateXZY_fma_se755b3f7_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleZ), _t3, _t4, Math.cosWithSin(angleZ), _t0 * _t1, _t3 * _t4, _t4 * _t1, _t0 * _t3);
        return dest;
    }

    private static void rotateXZY_fma_se755b3f7_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t6, _t2, -_t7)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t5), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t2, _t10))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t5), _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t10, _t2, _t9)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t5), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t7, _t2, -_t6))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateXZY_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleX, double angleZ, double angleY) {
        double _t0 = Math.sinWithCos(angleX);
        double _t1 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleX);
        rotateXZY_mulAdd_s155e0d8a_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleZ), _t3, _t4, Math.cosWithSin(angleZ), _t0 * _t1, _t3 * _t4, _t4 * _t1, _t0 * _t3);
        return dest;
    }

    private static void rotateXZY_mulAdd_s155e0d8a_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6 * _t2 - _t7)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t5)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t2 + _t10)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t5)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10 * _t2 + _t9)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t5)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t2 - _t6)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateY(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return rotateY_fma(dest, destOffset, src, srcOffset, angle);
        return rotateY_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] rotateY_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1), _sv2.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateY_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateYXZ(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleX, double angleZ) {
        if (SimdSupport.USE_FMA) return rotateYXZ_fma(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return rotateYXZ_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    public static double[] rotateYXZ_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        rotateYXZ_fma_s75ba388b_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleX), _t3, _t4, Math.cosWithSin(angleX), _t0 * _t1, _t3 * _t4, _t3 * _t0, _t1 * _t4);
        return dest;
    }

    private static void rotateYXZ_fma_s75ba388b_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t6, _t2, -_t7)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t8, _t2, _t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t2, _t8)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t7, _t2, -_t6)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t4)))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t5), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateYXZ_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleX, double angleZ) {
        double _t0 = Math.sinWithCos(angleZ);
        double _t1 = Math.cosWithSin(angleY);
        double _t3 = Math.sinWithCos(angleY);
        double _t4 = Math.cosWithSin(angleZ);
        rotateYXZ_mulAdd_sc6df9532_v(dest, destOffset, src, srcOffset, _t0, _t1, Math.sinWithCos(angleX), _t3, _t4, Math.cosWithSin(angleX), _t0 * _t1, _t3 * _t4, _t3 * _t0, _t1 * _t4);
        return dest;
    }

    private static void rotateYXZ_mulAdd_sc6df9532_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t6 * _t2 - _t7)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8 * _t2 + _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t5)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t2 + _t8)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 * _t2 - _t6)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t4)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t5)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t2)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateYZX(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleZ, double angleX) {
        if (SimdSupport.USE_FMA) return rotateYZX_fma(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return rotateYZX_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    public static double[] rotateYZX_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t2 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        rotateYZX_fma_sab9536f_v(dest, destOffset, src, srcOffset, _t0, Math.cosWithSin(angleZ), _t2, Math.sinWithCos(angleZ), _t4, _t5, _t0 * _t4, _t5 * _t2, _t4 * _t2, _t5 * _t0);
        return dest;
    }

    private static void rotateYZX_fma_sab9536f_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t8, double _t9, double _t10, double _t11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0 * _t1)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t1), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t8, _t3, _t9)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t10, _t3, _t11)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t1)))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t11, _t3, _t10)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t3, _t8)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t5 * _t1))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateYZX_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleY, double angleZ, double angleX) {
        double _t0 = Math.sinWithCos(angleY);
        double _t2 = Math.cosWithSin(angleY);
        double _t4 = Math.cosWithSin(angleX);
        double _t5 = Math.sinWithCos(angleX);
        rotateYZX_mulAdd_sc72113f2_v(dest, destOffset, src, srcOffset, _t0, Math.cosWithSin(angleZ), _t2, Math.sinWithCos(angleZ), _t4, _t5, _t0 * _t4, _t5 * _t2, _t4 * _t2, _t5 * _t0);
        return dest;
    }

    private static void rotateYZX_mulAdd_sc72113f2_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t8, double _t9, double _t10, double _t11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0 * _t1))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t2 * _t1)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8 * _t3 + _t9)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t11 - _t10 * _t3)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t1)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10 - _t11 * _t3)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t3 + _t8)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t5 * _t1))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateZ(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        if (SimdSupport.USE_FMA) return rotateZ_fma(dest, destOffset, src, srcOffset, angle);
        return rotateZ_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static double[] rotateZ_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(_sv1, _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset);
        _sv2.fma(_sv1, _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateZ_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angle) {
        double _t1 = Math.sinWithCos(angle);
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(_sv1).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset);
        _sv2.mul(_sv1).add(_sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] rotateZXY(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleX, double angleY) {
        if (SimdSupport.USE_FMA) return rotateZXY_fma(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return rotateZXY_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    public static double[] rotateZXY_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        rotateZXY_fma_sdc57f80b_v(dest, destOffset, src, srcOffset, _t0, Math.cosWithSin(angleX), _t2, Math.sinWithCos(angleX), _t4, _t5, _t0 * _t2, _t4 * _t5, _t0 * _t5, _t2 * _t4);
        return dest;
    }

    private static void rotateZXY_fma_sdc57f80b_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t7, double _t8, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0 * _t1)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t7, _t3, _t8)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t3, _t10))))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t3), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t5), _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2 * _t1))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t4), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t10, _t3, _t9)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-_t8, _t3, _t7))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateZXY_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleX, double angleY) {
        double _t0 = Math.sinWithCos(angleY);
        double _t2 = Math.sinWithCos(angleZ);
        double _t4 = Math.cosWithSin(angleY);
        double _t5 = Math.cosWithSin(angleZ);
        rotateZXY_mulAdd_sce414c02_v(dest, destOffset, src, srcOffset, _t0, Math.cosWithSin(angleX), _t2, Math.sinWithCos(angleX), _t4, _t5, _t0 * _t2, _t4 * _t5, _t0 * _t5, _t2 * _t4);
        return dest;
    }

    private static void rotateZXY_mulAdd_sce414c02_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t7, double _t8, double _t9, double _t10) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t0 * _t1))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t8 - _t7 * _t3)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t3 + _t10)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t5)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, -(_t2 * _t1))))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t4)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10 * _t3 + _t9)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t7 - _t8 * _t3)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateZYX(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleY, double angleX) {
        if (SimdSupport.USE_FMA) return rotateZYX_fma(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return rotateZYX_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    public static double[] rotateZYX_fma(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        rotateZYX_fma_s770ed58b_v(dest, destOffset, src, srcOffset, Math.sinWithCos(angleY), Math.cosWithSin(angleY), _t2, _t3, _t4, _t5, _t4 * _t2, _t3 * _t5, _t4 * _t3, _t5 * _t2);
        return dest;
    }

    private static void rotateZYX_fma_s770ed58b_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t9, double _t10, double _t11, double _t12) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t0), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t2), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t1)))).intoArray(dest, destOffset);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t1), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t9, _t0, -_t10)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t11, _t0, _t12))))).intoArray(dest, destOffset + 4);
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t12, _t0, _t11)), _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t10, _t0, -_t9))))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] rotateZYX_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double angleZ, double angleY, double angleX) {
        double _t2 = Math.cosWithSin(angleZ);
        double _t3 = Math.sinWithCos(angleZ);
        double _t4 = Math.sinWithCos(angleX);
        double _t5 = Math.cosWithSin(angleX);
        rotateZYX_mulAdd_se9739456_v(dest, destOffset, src, srcOffset, Math.sinWithCos(angleY), Math.cosWithSin(angleY), _t2, _t3, _t4, _t5, _t4 * _t2, _t3 * _t5, _t4 * _t3, _t5 * _t2);
        return dest;
    }

    private static void rotateZYX_mulAdd_se9739456_v(double[] dest, int destOffset, double[] src, int srcOffset, double _t0, double _t1, double _t2, double _t3, double _t4, double _t5, double _t9, double _t10, double _t11, double _t12) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t0)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t2)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t3 * _t1)))).intoArray(dest, destOffset);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t4 * _t1)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t9 * _t0 - _t10)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t11 * _t0 + _t12)))).intoArray(dest, destOffset + 4);
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t5 * _t1)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t12 * _t0 + _t11)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _t10 * _t0 - _t9)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static double[] scale(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, vY));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(DoubleVector.broadcast(_SIMD_SPECIES, vZ));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, vX)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scale(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _c1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 1]));
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 2]));
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scale(double[] dest, int destOffset, double[] src, int srcOffset, double s) {
        var _sv0 = DoubleVector.broadcast(SIMD_SPECIES, s);
        var _c1 = _sv0.mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 4));
        var _c2 = _sv0.mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 8));
        var _c3 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset + 12);
        _sv0.mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
    }

    public static double[] scaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _t0 = 1.0 - s;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, s);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotX * _t0), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotY * _t0), _sv3.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotZ * _t0), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).intoArray(dest, destOffset);
        _sv0.mul(_sv2).intoArray(dest, destOffset + 4);
        _sv0.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double s, double pivotX, double pivotY, double pivotZ) {
        double _t0 = 1.0 - s;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, s);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotX * _t0)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotY * _t0)).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotZ * _t0)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).intoArray(dest, destOffset);
        _sv0.mul(_sv2).intoArray(dest, destOffset + 4);
        _sv0.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    public static double[] scaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _t0 = 1.0 - s;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, s);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset] * _t0), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 1] * _t0), _sv3.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 2] * _t0), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).intoArray(dest, destOffset);
        _sv0.mul(_sv2).intoArray(dest, destOffset + 4);
        _sv0.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] pivot, int pivotOffset, double s) {
        double _t0 = 1.0 - s;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, s);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset] * _t0)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 1] * _t0)).add(_sv3.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 2] * _t0)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.mul(_sv1).intoArray(dest, destOffset);
        _sv0.mul(_sv2).intoArray(dest, destOffset + 4);
        _sv0.mul(_sv3).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
    }

    public static double[] scaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotX * (1.0 - sX)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotY * (1.0 - sY)), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivotZ * (1.0 - sZ)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, sX).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, sY).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, sZ).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double sX, double sY, double sZ, double pivotX, double pivotY, double pivotZ) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotX * (1.0 - sX))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotY * (1.0 - sY))).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivotZ * (1.0 - sZ))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, sX).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, sY).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, sZ).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    public static double[] scaleAround_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset] * (1.0 - _sx)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 1] * (1.0 - _sy)), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 2] * (1.0 - _sz)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _sx).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _sy).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _sz).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] scaleAround_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] s, int sOffset, double[] pivot, int pivotOffset) {
        double _sx = s[sOffset];
        double _sy = s[sOffset + 1];
        double _sz = s[sOffset + 2];
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset] * (1.0 - _sx))).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 1] * (1.0 - _sy))).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, pivot[pivotOffset + 2] * (1.0 - _sz))).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        DoubleVector.broadcast(_SIMD_SPECIES, _sx).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, _sy).mul(_sv1).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, _sz).mul(_sv2).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] shadowVec4(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double planeX, double planeY, double planeZ, double planeW) {
        if (SimdSupport.USE_FMA) return shadowVec4_fma(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, planeX, planeY, planeZ, planeW);
        return shadowVec4_mulAdd(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, planeX, planeY, planeZ, planeW);
    }

    public static double[] shadowVec4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double planeX, double planeY, double planeZ, double planeW) {
        double _t30 = java.lang.Math.fma(lightW, planeW, lightY * planeY);
        double _t32 = java.lang.Math.fma(lightX, planeX, lightZ * planeZ);
        shadowVec4_fma_s912eff98_v(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, java.lang.Math.fma(lightZ, planeZ, _t30), -planeX, java.lang.Math.fma(lightW, planeW, _t32), -planeY, java.lang.Math.fma(lightX, planeX, _t30), -planeZ, java.lang.Math.fma(lightY, planeY, _t32), -planeW);
        return dest;
    }

    private static void shadowVec4_fma_s912eff98_v(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, lightZ);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, lightW);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, lightY);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.fma(_sv4, _sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, lightX);
        var _sv9 = _sv8.fma(_sv0, _sv1.mul(_sv2));
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h0), DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.fma(_sv2, _sv7))).intoArray(dest, destOffset);
        _sv6.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv3.fma(_sv4, _sv9))).intoArray(dest, destOffset + 4);
        _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h4), DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv8.fma(_sv0, _sv7))).intoArray(dest, destOffset + 8);
        _sv4.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h6), DoubleVector.broadcast(_SIMD_SPECIES, _h7).mul(_sv5.fma(_sv6, _sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shadowVec4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double planeX, double planeY, double planeZ, double planeW) {
        double _t30 = lightW * planeW + lightY * planeY;
        double _t32 = lightX * planeX + lightZ * planeZ;
        shadowVec4_mulAdd_s8ebc7bdb_v(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, lightZ * planeZ + _t30, -planeX, lightW * planeW + _t32, -planeY, lightX * planeX + _t30, -planeZ, lightY * planeY + _t32, -planeW);
        return dest;
    }

    private static void shadowVec4_mulAdd_s8ebc7bdb_v(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, lightZ);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, lightW);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, lightY);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.mul(_sv4).add(_sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, lightX);
        var _sv9 = _sv8.mul(_sv0).add(_sv1.mul(_sv2));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.mul(_sv2).add(_sv7))).intoArray(dest, destOffset);
        _sv6.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv3.mul(_sv4).add(_sv9))).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv8.mul(_sv0).add(_sv7))).intoArray(dest, destOffset + 8);
        _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h6)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h7).mul(_sv5.mul(_sv6).add(_sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shadowVec4(double[] dest, int destOffset, double[] src, int srcOffset, double[] light, int lightOffset, double[] plane, int planeOffset) {
        if (SimdSupport.USE_FMA) return shadowVec4_fma(dest, destOffset, src, srcOffset, light, lightOffset, plane, planeOffset);
        return shadowVec4_mulAdd(dest, destOffset, src, srcOffset, light, lightOffset, plane, planeOffset);
    }

    public static double[] shadowVec4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] light, int lightOffset, double[] plane, int planeOffset) {
        double _lightw = light[lightOffset + 3];
        double _planew = plane[planeOffset + 3];
        double _lighty = light[lightOffset + 1];
        double _planey = plane[planeOffset + 1];
        double _lightx = light[lightOffset];
        double _planex = plane[planeOffset];
        double _lightz = light[lightOffset + 2];
        double _planez = plane[planeOffset + 2];
        double _t30 = java.lang.Math.fma(_lightw, _planew, _lighty * _planey);
        double _t32 = java.lang.Math.fma(_lightx, _planex, _lightz * _planez);
        shadowVec4_fma_se86fab26_v(dest, destOffset, src, srcOffset, java.lang.Math.fma(_lightz, _planez, _t30), -_planex, _lightz, _lightw, _lighty, java.lang.Math.fma(_lightw, _planew, _t32), -_planey, _lightx, java.lang.Math.fma(_lightx, _planex, _t30), -_planez, java.lang.Math.fma(_lighty, _planey, _t32), -_planew);
        return dest;
    }

    private static void shadowVec4_fma_se86fab26_v(double[] dest, int destOffset, double[] src, int srcOffset, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8, double _h9, double _h10, double _h11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _h2);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _h3);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, _h4);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.fma(_sv4, _sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, _h7);
        var _sv9 = _sv8.fma(_sv0, _sv1.mul(_sv2));
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h0), DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.fma(_sv2, _sv7))).intoArray(dest, destOffset);
        _sv6.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h5), DoubleVector.broadcast(_SIMD_SPECIES, _h6).mul(_sv3.fma(_sv4, _sv9))).intoArray(dest, destOffset + 4);
        _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h8), DoubleVector.broadcast(_SIMD_SPECIES, _h9).mul(_sv8.fma(_sv0, _sv7))).intoArray(dest, destOffset + 8);
        _sv4.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h10), DoubleVector.broadcast(_SIMD_SPECIES, _h11).mul(_sv5.fma(_sv6, _sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shadowVec4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] light, int lightOffset, double[] plane, int planeOffset) {
        double _lightw = light[lightOffset + 3];
        double _planew = plane[planeOffset + 3];
        double _lighty = light[lightOffset + 1];
        double _planey = plane[planeOffset + 1];
        double _lightx = light[lightOffset];
        double _planex = plane[planeOffset];
        double _lightz = light[lightOffset + 2];
        double _planez = plane[planeOffset + 2];
        double _t30 = _lightw * _planew + _lighty * _planey;
        double _t32 = _lightx * _planex + _lightz * _planez;
        shadowVec4_mulAdd_s2007874d_v(dest, destOffset, src, srcOffset, _lightz * _planez + _t30, -_planex, _lightz, _lightw, _lighty, _lightw * _planew + _t32, -_planey, _lightx, _lightx * _planex + _t30, -_planez, _lighty * _planey + _t32, -_planew);
        return dest;
    }

    private static void shadowVec4_mulAdd_s2007874d_v(double[] dest, int destOffset, double[] src, int srcOffset, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6, double _h7, double _h8, double _h9, double _h10, double _h11) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, _h2);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, _h3);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, _h4);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.mul(_sv4).add(_sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, _h7);
        var _sv9 = _sv8.mul(_sv0).add(_sv1.mul(_sv2));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.mul(_sv2).add(_sv7))).intoArray(dest, destOffset);
        _sv6.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h5)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h6).mul(_sv3.mul(_sv4).add(_sv9))).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h8)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h9).mul(_sv8.mul(_sv0).add(_sv7))).intoArray(dest, destOffset + 8);
        _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h10)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h11).mul(_sv5.mul(_sv6).add(_sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shadowVec4(double[] dest, int destOffset, double[] src, int srcOffset, double[] planeTransform, int planeTransformOffset, double lightX, double lightY, double lightZ, double lightW) {
        if (SimdSupport.USE_FMA) return shadowVec4_fma(dest, destOffset, src, srcOffset, planeTransform, planeTransformOffset, lightX, lightY, lightZ, lightW);
        return shadowVec4_mulAdd(dest, destOffset, src, srcOffset, planeTransform, planeTransformOffset, lightX, lightY, lightZ, lightW);
    }

    public static double[] shadowVec4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] planeTransform, int planeTransformOffset, double lightX, double lightY, double lightZ, double lightW) {
        double _planeTransform01 = planeTransform[planeTransformOffset + 1];
        double _planeTransform21 = planeTransform[planeTransformOffset + 9];
        double _planeTransform11 = planeTransform[planeTransformOffset + 5];
        double _t0 = -lightW;
        double _t33 = java.lang.Math.fma(lightX, _planeTransform01, lightZ * _planeTransform21);
        double _t41 = java.lang.Math.fma(_planeTransform21, planeTransform[planeTransformOffset + 11], java.lang.Math.fma(_planeTransform01, planeTransform[planeTransformOffset + 3], _planeTransform11 * planeTransform[planeTransformOffset + 7]));
        double _t44 = java.lang.Math.fma(_t0, _t41, lightY * _planeTransform11);
        shadowVec4_fma_sb6d96bdf_v(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, _t41, java.lang.Math.fma(lightZ, _planeTransform21, _t44), -_planeTransform01, java.lang.Math.fma(_t0, _t41, _t33), -_planeTransform11, java.lang.Math.fma(lightX, _planeTransform01, _t44), -_planeTransform21, java.lang.Math.fma(lightY, _planeTransform11, _t33));
        return dest;
    }

    private static void shadowVec4_fma_sb6d96bdf_v(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double _t41, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, lightZ);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, lightW);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, lightY);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.fma(_sv4, _sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, lightX);
        var _sv9 = _sv8.fma(_sv0, _sv1.mul(_sv2));
        _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h0), DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.fma(_sv2, _sv7))).intoArray(dest, destOffset);
        _sv6.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h2), DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv3.fma(_sv4, _sv9))).intoArray(dest, destOffset + 4);
        _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h4), DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv8.fma(_sv0, _sv7))).intoArray(dest, destOffset + 8);
        _sv4.fma(DoubleVector.broadcast(_SIMD_SPECIES, _h6), DoubleVector.broadcast(_SIMD_SPECIES, _t41).mul(_sv5.fma(_sv6, _sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shadowVec4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] planeTransform, int planeTransformOffset, double lightX, double lightY, double lightZ, double lightW) {
        double _planeTransform01 = planeTransform[planeTransformOffset + 1];
        double _planeTransform21 = planeTransform[planeTransformOffset + 9];
        double _planeTransform11 = planeTransform[planeTransformOffset + 5];
        double _t0 = -lightW;
        double _t33 = lightX * _planeTransform01 + lightZ * _planeTransform21;
        double _t41 = _planeTransform21 * planeTransform[planeTransformOffset + 11] + (_planeTransform01 * planeTransform[planeTransformOffset + 3] + _planeTransform11 * planeTransform[planeTransformOffset + 7]);
        double _t44 = _t0 * _t41 + lightY * _planeTransform11;
        shadowVec4_mulAdd_s4df1f196_v(dest, destOffset, src, srcOffset, lightX, lightY, lightZ, lightW, _t41, lightZ * _planeTransform21 + _t44, -_planeTransform01, _t0 * _t41 + _t33, -_planeTransform11, lightX * _planeTransform01 + _t44, -_planeTransform21, lightY * _planeTransform11 + _t33);
        return dest;
    }

    private static void shadowVec4_mulAdd_s4df1f196_v(double[] dest, int destOffset, double[] src, int srcOffset, double lightX, double lightY, double lightZ, double lightW, double _t41, double _h0, double _h1, double _h2, double _h3, double _h4, double _h5, double _h6) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, lightZ);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv3 = DoubleVector.broadcast(_SIMD_SPECIES, lightW);
        var _sv4 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        var _sv5 = DoubleVector.broadcast(_SIMD_SPECIES, lightY);
        var _sv6 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv7 = _sv3.mul(_sv4).add(_sv5.mul(_sv6));
        var _sv8 = DoubleVector.broadcast(_SIMD_SPECIES, lightX);
        var _sv9 = _sv8.mul(_sv0).add(_sv1.mul(_sv2));
        _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h0)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h1).mul(_sv1.mul(_sv2).add(_sv7))).intoArray(dest, destOffset);
        _sv6.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h2)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h3).mul(_sv3.mul(_sv4).add(_sv9))).intoArray(dest, destOffset + 4);
        _sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h4)).add(DoubleVector.broadcast(_SIMD_SPECIES, _h5).mul(_sv8.mul(_sv0).add(_sv7))).intoArray(dest, destOffset + 8);
        _sv4.mul(DoubleVector.broadcast(_SIMD_SPECIES, _h6)).add(DoubleVector.broadcast(_SIMD_SPECIES, _t41).mul(_sv5.mul(_sv6).add(_sv9))).intoArray(dest, destOffset + 12);
    }

    public static double[] shear(double[] dest, int destOffset, double[] src, int srcOffset, double xy, double xz, double yx, double yz, double zx, double zy) {
        if (SimdSupport.USE_FMA) return shear_fma(dest, destOffset, src, srcOffset, xy, xz, yx, yz, zx, zy);
        return shear_mulAdd(dest, destOffset, src, srcOffset, xy, xz, yx, yz, zx, zy);
    }

    public static double[] shear_fma(double[] dest, int destOffset, double[] src, int srcOffset, double xy, double xz, double yx, double yz, double zx, double zy) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, yx).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, zx).fma(_sv1, _sv2)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, xy).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, zy).fma(_sv1, _sv0)).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, xz).fma(_sv2, DoubleVector.broadcast(_SIMD_SPECIES, yz).fma(_sv0, _sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] shear_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double xy, double xz, double yx, double yz, double zx, double zy) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _c3 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12);
        DoubleVector.broadcast(_SIMD_SPECIES, yx).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, zx).mul(_sv1).add(_sv2)).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, xy).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, zy).mul(_sv1).add(_sv0)).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(_SIMD_SPECIES, xz).mul(_sv2).add(DoubleVector.broadcast(_SIMD_SPECIES, yz).mul(_sv0).add(_sv1)).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] tile(double[] dest, int destOffset, double[] src, int srcOffset, double x, double y, double w, double h) {
        if (SimdSupport.USE_FMA) return tile_fma(dest, destOffset, src, srcOffset, x, y, w, h);
        return tile_mulAdd(dest, destOffset, src, srcOffset, x, y, w, h);
    }

    public static double[] tile_fma(double[] dest, int destOffset, double[] src, int srcOffset, double x, double y, double w, double h) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-2.0, x, w - 1.0)), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-2.0, y, h - 1.0)), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, w).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, h).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] tile_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double x, double y, double w, double h) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, w - 1.0 - 2.0 * x)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, h - 1.0 - 2.0 * y)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12)));
        DoubleVector.broadcast(_SIMD_SPECIES, w).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(_SIMD_SPECIES, h).mul(_sv1).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] translate(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        if (SimdSupport.USE_FMA) return translate_fma(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return translate_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ);
    }

    public static double[] translate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, vX), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, vY), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, vZ), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _sv2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] translate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, vX)).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, vY)).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, vZ)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _sv2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] translate(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        if (SimdSupport.USE_FMA) return translate_fma(dest, destOffset, src, srcOffset, v, vOffset);
        return translate_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
    }

    public static double[] translate_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset]), _sv1.fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 1]), _sv2.fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 2]), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _sv2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] translate_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c3 = _sv0.mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset])).add(_sv1.mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 1])).add(_sv2.mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 2])).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12))));
        _sv0.intoArray(dest, destOffset);
        _sv1.intoArray(dest, destOffset + 4);
        _sv2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static double[] mulVec4(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ, double vW) {
        if (SimdSupport.USE_FMA) return mulVec4_fma(dest, destOffset, src, srcOffset, vX, vY, vZ, vW);
        return mulVec4_mulAdd(dest, destOffset, src, srcOffset, vX, vY, vZ, vW);
    }

    public static double[] mulVec4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ, double vW) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).fma(DoubleVector.broadcast(_SIMD_SPECIES, vW), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).fma(DoubleVector.broadcast(_SIMD_SPECIES, vZ), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).fma(DoubleVector.broadcast(_SIMD_SPECIES, vX), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, vY))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] mulVec4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double vX, double vY, double vZ, double vW) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).mul(DoubleVector.broadcast(_SIMD_SPECIES, vW)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(DoubleVector.broadcast(_SIMD_SPECIES, vZ)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, vX)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, vY))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] mulVec4(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        if (SimdSupport.USE_FMA) return mulVec4_fma(dest, destOffset, src, srcOffset, v, vOffset);
        return mulVec4_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
    }

    public static double[] mulVec4_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 3]), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 2]), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).fma(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset]), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 1]))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] mulVec4_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] v, int vOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 12).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 3])).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 2])).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset])).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, v[vOffset + 1]))))).intoArray(dest, destOffset);
        return dest;
    }

    private static void copyArrArr(double[] dest, int destOffset, double[] src, int srcOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length())
            DoubleVector.fromArray(_sp, src, srcOffset + _i).intoArray(dest, destOffset + _i);
        for (; _i <= n - 4; _i += 4)
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + _i).intoArray(dest, destOffset + _i);
        for (; _i < n; _i++)
            dest[destOffset + _i] = src[srcOffset + _i];
    }

    private static void copyArrArr_one(double[] dest, int destOffset, double[] src, int srcOffset) {
        jdk.incubator.vector.VectorSpecies<Double> _SPECIES_128 = DoubleVector.SPECIES_128;
        if (PREFERRED_LANES >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, src, srcOffset).intoArray(dest, destOffset);
            DoubleVector.fromArray(DoubleVector.SPECIES_512, src, srcOffset + 8).intoArray(dest, destOffset + 8);
        } else if (PREFERRED_LANES >= 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset).intoArray(dest, destOffset);
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + 4).intoArray(dest, destOffset + 4);
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + 8).intoArray(dest, destOffset + 8);
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + 12).intoArray(dest, destOffset + 12);
        } else {
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset).intoArray(dest, destOffset);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 2).intoArray(dest, destOffset + 2);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 4).intoArray(dest, destOffset + 4);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 6).intoArray(dest, destOffset + 6);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 8).intoArray(dest, destOffset + 8);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 10).intoArray(dest, destOffset + 10);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 12).intoArray(dest, destOffset + 12);
            DoubleVector.fromArray(_SPECIES_128, src, srcOffset + 14).intoArray(dest, destOffset + 14);
        }
    }

    public static double[] copy(double[] dest, int destOffset, double[] src, int srcOffset) {
        copyArrArr_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        copyArrArr(dest, destOffset, src, srcOffset, count * 16);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 16) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr_one(dest, destOffset, _srcArr, _srcOff);
        } else {
            for (int _i = 0; _i < 16; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (src.hasArray() && srcOffset >= 0 && (count > 134217727 ? -1 : count * 16) >= 0 && srcOffset <= src.limit() - (count > 134217727 ? -1 : count * 16)) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr(dest, destOffset, _srcArr, _srcOff, count * 16);
        } else {
            for (int _i = 0; _i < count * 16; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, double[] src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 16) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr_one(_destArr, _destOff, src, srcOffset);
        } else {
            for (int _i = 0; _i < 16; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 134217727 ? -1 : count * 16) >= 0 && destOffset <= dest.limit() - (count > 134217727 ? -1 : count * 16)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr(_destArr, _destOff, src, srcOffset, count * 16);
        } else {
            for (int _i = 0; _i < count * 16; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 16) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 16) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr_one(_destArr, _destOff, _srcArr, _srcOff);
            } else {
                for (int _i = 0; _i < 16; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 16) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < 16; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < 16; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 134217727 ? -1 : count * 16) >= 0 && destOffset <= dest.limit() - (count > 134217727 ? -1 : count * 16)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && (count > 134217727 ? -1 : count * 16) >= 0 && srcOffset <= src.limit() - (count > 134217727 ? -1 : count * 16)) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr(_destArr, _destOff, _srcArr, _srcOff, count * 16);
            } else {
                for (int _i = 0; _i < count * 16; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && (count > 134217727 ? -1 : count * 16) >= 0 && srcOffset <= src.limit() - (count > 134217727 ? -1 : count * 16)) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < count * 16; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < count * 16; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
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

    /** The tangent difference for double angles, with the double cutoff. */
    private static double tanSpan_fma(double d, double lo, double hi) {
        return d < 0x1p-26 ? d * java.lang.Math.fma(lo, hi, 1.0) : hi - lo;
    }

    /** The tangent difference for double angles, with the double cutoff. */
    private static double tanSpan_mulAdd(double d, double lo, double hi) {
        return d < 0x1p-26 ? d * (lo * hi + 1.0) : hi - lo;
    }
}
