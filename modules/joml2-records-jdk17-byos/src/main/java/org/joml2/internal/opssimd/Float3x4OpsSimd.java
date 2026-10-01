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
 * Vector-API isolation cell for {@link Float3x4Ops}: every
 * {@code jdk.incubator.vector} reference of the Ops family lives in this class,
 * which is loaded and initialized only behind {@code SimdSupport.VECTOR_API}
 * guards - {@code Float3x4Ops} and its kernel siblings link
 * and run without the incubator module. Not public API.
 */
public final class Float3x4OpsSimd {
    private Float3x4OpsSimd() {}
    private static final VectorSpecies<Float> SIMD_SPECIES = FloatVector.SPECIES_128;
    private static final int PREFERRED_LANES = FloatVector.SPECIES_PREFERRED.length();
    private static final float[] DATA_0 = new float[] {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    public static float[] transpose(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] add(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mul(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.broadcast(SIMD_SPECIES, scalar).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] negate(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).neg().intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] sub(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).sub(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] set(float[] dest, int destOffset, float[] v, int vOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, v, vOffset + _li * 4).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] withTranslation(float[] dest, int destOffset, float[] src, int srcOffset, float tX, float tY, float tZ) {
        var _c1 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(3, tY);
        var _c2 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(3, tZ);
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, tX).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withTranslation(float[] dest, int destOffset, float[] src, int srcOffset, float[] t, int tOffset) {
        var _c1 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).withLane(3, t[tOffset + 1]);
        var _c2 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).withLane(3, t[tOffset + 2]);
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, t[tOffset]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] makeIdentity(float[] dest, int destOffset) {
        jdk.incubator.vector.VectorSpecies<Float> _SPECIES_128 = FloatVector.SPECIES_128;
        float[] _DATA_0 = DATA_0;
        FloatVector.fromArray(_SPECIES_128, _DATA_0, 0).intoArray(dest, destOffset);
        FloatVector.fromArray(_SPECIES_128, _DATA_0, 4).intoArray(dest, destOffset + 4);
        FloatVector.fromArray(_SPECIES_128, _DATA_0, 8).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] lerp(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static float[] lerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        for (int _li = 0; _li < 3; _li++) {
            int _lo1 = srcOffset + _li * 4;
            FloatVector.broadcast(SIMD_SPECIES, t).fma(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).sub(FloatVector.fromArray(SIMD_SPECIES, src, _lo1)), FloatVector.fromArray(SIMD_SPECIES, src, _lo1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] lerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        for (int _li = 0; _li < 3; _li++) {
            int _lo1 = srcOffset + _li * 4;
            FloatVector.broadcast(SIMD_SPECIES, t).mul(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4).sub(FloatVector.fromArray(SIMD_SPECIES, src, _lo1))).add(FloatVector.fromArray(SIMD_SPECIES, src, _lo1)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mul(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mul_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mul_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static float[] mul_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset + 8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]), FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mul_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, right, rightOffset + 8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0])).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1])).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2])).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mulMat2x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat2x3_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat2x3_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static float[] mulMat2x3_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self01 = src[srcOffset + 1];
        float _right12 = right[rightOffset + 5];
        float _self11 = src[srcOffset + 5];
        float _self21 = src[srcOffset + 9];
        mulMat2x3_fma_s2d2ab93_v(dest, destOffset, right[rightOffset], right[rightOffset + 2], right[rightOffset + 4], src[srcOffset], right[rightOffset + 1], right[rightOffset + 3], _self01, java.lang.Math.fma(_right12, _self01, src[srcOffset + 3]), src[srcOffset + 2], src[srcOffset + 4], _self11, java.lang.Math.fma(_right12, _self11, src[srcOffset + 7]), src[srcOffset + 6], src[srcOffset + 8], _self21, java.lang.Math.fma(_right12, _self21, src[srcOffset + 11]), src[srcOffset + 10]);
        return dest;
    }

    private static void mulMat2x3_fma_s2d2ab93_v(float[] dest, int destOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11, float _h12, float _h13, float _h14, float _h15, float _h16) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(3, _h2);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _h4).withLane(1, _h5);
        var _sv2 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h3), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h6), _sv2.withLane(3, _h7))).withLane(2, _h8).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h9), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h10), _sv2.withLane(3, _h11))).withLane(2, _h12).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h13), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h14), _sv2.withLane(3, _h15))).withLane(2, _h16).intoArray(dest, destOffset + 8);
    }

    public static float[] mulMat2x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self01 = src[srcOffset + 1];
        float _right12 = right[rightOffset + 5];
        float _self11 = src[srcOffset + 5];
        float _self21 = src[srcOffset + 9];
        mulMat2x3_mulAdd_sf3d289ee_v(dest, destOffset, right[rightOffset], right[rightOffset + 2], right[rightOffset + 4], src[srcOffset], right[rightOffset + 1], right[rightOffset + 3], _self01, _right12 * _self01 + src[srcOffset + 3], src[srcOffset + 2], src[srcOffset + 4], _self11, _right12 * _self11 + src[srcOffset + 7], src[srcOffset + 6], src[srcOffset + 8], _self21, _right12 * _self21 + src[srcOffset + 11], src[srcOffset + 10]);
        return dest;
    }

    private static void mulMat2x3_mulAdd_sf3d289ee_v(float[] dest, int destOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11, float _h12, float _h13, float _h14, float _h15, float _h16) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(3, _h2);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _h4).withLane(1, _h5);
        var _sv2 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h3)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h6)).add(_sv2.withLane(3, _h7))).withLane(2, _h8).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h9)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h10)).add(_sv2.withLane(3, _h11))).withLane(2, _h12).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h13)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h14)).add(_sv2.withLane(3, _h15))).withLane(2, _h16).intoArray(dest, destOffset + 8);
    }

    public static float[] mulMat3x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat3x3_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat3x3_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static float[] mulMat3x3_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _right20 = right[rightOffset + 2];
        float _right21 = right[rightOffset + 5];
        float _right22 = right[rightOffset + 8];
        float _right00 = right[rightOffset];
        float _right01 = right[rightOffset + 3];
        float _right02 = right[rightOffset + 6];
        float _right10 = right[rightOffset + 1];
        float _right11 = right[rightOffset + 4];
        float _right12 = right[rightOffset + 7];
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right20).withLane(1, _right21).withLane(2, _right22);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right00).withLane(1, _right01).withLane(2, _right02);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right10).withLane(1, _right11).withLane(2, _right12);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]), FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mulMat3x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _right20 = right[rightOffset + 2];
        float _right21 = right[rightOffset + 5];
        float _right22 = right[rightOffset + 8];
        float _right00 = right[rightOffset];
        float _right01 = right[rightOffset + 3];
        float _right02 = right[rightOffset + 6];
        float _right10 = right[rightOffset + 1];
        float _right11 = right[rightOffset + 4];
        float _right12 = right[rightOffset + 7];
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right20).withLane(1, _right21).withLane(2, _right22);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right00).withLane(1, _right01).withLane(2, _right02);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _right10).withLane(1, _right11).withLane(2, _right12);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2])).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0])).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1])).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mulMat4x4(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (SimdSupport.USE_FMA) return mulMat4x4_fma(dest, destOffset, src, srcOffset, right, rightOffset);
        return mulMat4x4_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    public static float[] mulMat4x4_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self03 = src[srcOffset + 3];
        float _self13 = src[srcOffset + 7];
        float _self23 = src[srcOffset + 11];
        float _self02 = src[srcOffset + 2];
        float _self12 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 10];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 4];
        float _self20 = src[srcOffset + 8];
        float _self01 = src[srcOffset + 1];
        float _self11 = src[srcOffset + 5];
        float _self21 = src[srcOffset + 9];
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self03).withLane(1, _self13).withLane(2, _self23).withLane(3, 1.0f);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self02).withLane(1, _self12).withLane(2, _self22);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self00).withLane(1, _self10).withLane(2, _self20);
        var _sv3 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self01).withLane(1, _self11).withLane(2, _self21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = rightOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 3]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 2]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, right[_lo0]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mulMat4x4_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        mulMat4x4_mulAdd_se276a1_v(dest, destOffset, right, rightOffset, src[srcOffset + 3], src[srcOffset + 7], src[srcOffset + 11], src[srcOffset + 2], src[srcOffset + 6], src[srcOffset + 10], src[srcOffset], src[srcOffset + 4], src[srcOffset + 8], src[srcOffset + 1], src[srcOffset + 5], src[srcOffset + 9]);
        return dest;
    }

    private static void mulMat4x4_mulAdd_se276a1_v(float[] dest, int destOffset, float[] right, int rightOffset, float _self03, float _self13, float _self23, float _self02, float _self12, float _self22, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self03).withLane(1, _self13).withLane(2, _self23).withLane(3, 1.0f);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self02).withLane(1, _self12).withLane(2, _self22);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self00).withLane(1, _self10).withLane(2, _self20);
        var _sv3 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _self01).withLane(1, _self11).withLane(2, _self21);
        for (int _li = 0; _li < 4; _li++) {
            int _lo0 = rightOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 3]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 2]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, right[_lo0]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, right[_lo0 + 1]).mul(_sv3)))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] preMul(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMul_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMul_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static float[] preMul_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = otherOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, other[_lo0]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[_lo0 + 1]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, other[_lo0 + 2]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, other[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] preMul_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = otherOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, other[_lo0]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[_lo0 + 1]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, other[_lo0 + 2]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, other[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] preMulMat2x2(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat2x2_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat2x2_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static float[] preMulMat2x2_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).mul(_sv1));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat2x2_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).mul(_sv1));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).mul(_sv1)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat2x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat2x3_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat2x3_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static float[] preMulMat2x3_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).fma(_sv1, _sv2.withLane(3, other[otherOffset + 5])));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).fma(_sv1, _sv2.withLane(3, other[otherOffset + 4]))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat2x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv2 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).mul(_sv1).add(_sv2.withLane(3, other[otherOffset + 5])));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).mul(_sv1).add(_sv2.withLane(3, other[otherOffset + 4]))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat3x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat3x3_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat3x3_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static float[] preMulMat3x3_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 7]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 4]).mul(_sv2)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 8]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 5]).mul(_sv2)));
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 6]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).mul(_sv2))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat3x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 7]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 1]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 4]).mul(_sv2)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 8]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 2]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 5]).mul(_sv2)));
        FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 6]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, other[otherOffset + 3]).mul(_sv2))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preMulMat4x4(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (SimdSupport.USE_FMA) return preMulMat4x4_fma(dest, destOffset, src, srcOffset, other, otherOffset);
        return preMulMat4x4_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    public static float[] preMulMat4x4_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        preMulMat4x4_fma_sb916082d_v(dest, destOffset, other, otherOffset, src[srcOffset + 8], src[srcOffset], src[srcOffset + 4], src[srcOffset + 9], src[srcOffset + 1], src[srcOffset + 5], src[srcOffset + 10], src[srcOffset + 2], src[srcOffset + 6], src[srcOffset + 3], src[srcOffset + 7], src[srcOffset + 11]);
        return dest;
    }

    private static void preMulMat4x4_fma_sb916082d_v(float[] dest, int destOffset, float[] other, int otherOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 4);
        var _c3 = _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h9), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h10), _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h11), FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 12))));
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h1), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h3), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h4), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h5)))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h6), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h7), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h8)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static float[] preMulMat4x4_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        preMulMat4x4_mulAdd_s81140ba0_v(dest, destOffset, other, otherOffset, src[srcOffset + 8], src[srcOffset], src[srcOffset + 4], src[srcOffset + 9], src[srcOffset + 1], src[srcOffset + 5], src[srcOffset + 10], src[srcOffset + 2], src[srcOffset + 6], src[srcOffset + 3], src[srcOffset + 7], src[srcOffset + 11]);
        return dest;
    }

    private static void preMulMat4x4_mulAdd_s81140ba0_v(float[] dest, int destOffset, float[] other, int otherOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 4);
        var _c3 = _sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h9)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h10)).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h11)).add(FloatVector.fromArray(_SIMD_SPECIES, other, otherOffset + 12))));
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h1)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h3)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h5)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h6)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h7)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h8)))).intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
    }

    public static float[] addScaled(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, weight);
    }

    public static float[] addScaled_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.broadcast(SIMD_SPECIES, weight).fma(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4), FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] addScaled_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.broadcast(SIMD_SPECIES, weight).mul(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset + _li * 4)).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] composeTRSMul(float[] dest, int destOffset, float[] m, int mOffset, float translationX, float translationY, float translationZ, float rotationX, float rotationY, float rotationZ, float rotationW, float scaleX, float scaleY, float scaleZ) {
        if (SimdSupport.USE_FMA) return composeTRSMul_fma(dest, destOffset, m, mOffset, translationX, translationY, translationZ, rotationX, rotationY, rotationZ, rotationW, scaleX, scaleY, scaleZ);
        return composeTRSMul_mulAdd(dest, destOffset, m, mOffset, translationX, translationY, translationZ, rotationX, rotationY, rotationZ, rotationW, scaleX, scaleY, scaleZ);
    }

    public static float[] composeTRSMul_fma(float[] dest, int destOffset, float[] m, int mOffset, float translationX, float translationY, float translationZ, float rotationX, float rotationY, float rotationZ, float rotationW, float scaleX, float scaleY, float scaleZ) {
        float _t0 = scaleZ + scaleZ;
        float _t1 = scaleX + scaleX;
        float _t2 = scaleY + scaleY;
        float _t3 = rotationY * rotationW;
        float _t4 = rotationZ * rotationZ;
        float _t5 = rotationZ * rotationW;
        float _t6 = rotationX * rotationW;
        composeTRSMul_fma_sde574f0a_v(dest, destOffset, m, mOffset, translationX, translationY, translationZ, java.lang.Math.fma(rotationX, rotationZ, _t3) * _t0, java.lang.Math.fma(rotationX, rotationY, -_t5) * _t2, java.lang.Math.fma(-java.lang.Math.fma(rotationY, rotationY, _t4), _t1, scaleX), java.lang.Math.fma(rotationX, rotationY, _t5) * _t1, java.lang.Math.fma(rotationY, rotationZ, -_t6) * _t0, java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, _t4), _t2, scaleY), java.lang.Math.fma(rotationY, rotationZ, _t6) * _t2, java.lang.Math.fma(rotationX, rotationZ, -_t3) * _t1, java.lang.Math.fma(-java.lang.Math.fma(rotationX, rotationX, rotationY * rotationY), _t0, scaleZ));
        return dest;
    }

    private static void composeTRSMul_fma_sde574f0a_v(float[] dest, int destOffset, float[] m, int mOffset, float translationX, float translationY, float translationZ, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h1), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h2), _sv3.withLane(3, translationX)))).intoArray(dest, destOffset);
        _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h3), _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h4), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h5), _sv3.withLane(3, translationY)))).intoArray(dest, destOffset + 4);
        _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h6), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h7), _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h8), _sv3.withLane(3, translationZ)))).intoArray(dest, destOffset + 8);
    }

    public static float[] composeTRSMul_mulAdd(float[] dest, int destOffset, float[] m, int mOffset, float translationX, float translationY, float translationZ, float rotationX, float rotationY, float rotationZ, float rotationW, float scaleX, float scaleY, float scaleZ) {
        float _t0 = scaleZ + scaleZ;
        float _t1 = scaleX + scaleX;
        float _t2 = scaleY + scaleY;
        float _t3 = rotationY * rotationW;
        float _t4 = rotationZ * rotationZ;
        float _t5 = rotationZ * rotationW;
        float _t6 = rotationX * rotationW;
        composeTRSMul_mulAdd_sd5c5c337_v(dest, destOffset, m, mOffset, translationX, translationY, translationZ, (rotationX * rotationZ + _t3) * _t0, (rotationX * rotationY - _t5) * _t2, scaleX - (rotationY * rotationY + _t4) * _t1, (rotationX * rotationY + _t5) * _t1, (rotationY * rotationZ - _t6) * _t0, scaleY - (rotationX * rotationX + _t4) * _t2, (rotationY * rotationZ + _t6) * _t2, (rotationX * rotationZ - _t3) * _t1, scaleZ - (rotationX * rotationX + rotationY * rotationY) * _t0);
        return dest;
    }

    private static void composeTRSMul_mulAdd_sd5c5c337_v(float[] dest, int destOffset, float[] m, int mOffset, float translationX, float translationY, float translationZ, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h1)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv3.withLane(3, translationX)))).intoArray(dest, destOffset);
        _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h3)).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h5)).add(_sv3.withLane(3, translationY)))).intoArray(dest, destOffset + 4);
        _sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h6)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h7)).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h8)).add(_sv3.withLane(3, translationZ)))).intoArray(dest, destOffset + 8);
    }

    public static float[] composeTRSMul(float[] dest, int destOffset, float[] translation, int translationOffset, float[] rotation, int rotationOffset, float[] scale, int scaleOffset, float[] m, int mOffset) {
        if (SimdSupport.USE_FMA) return composeTRSMul_fma(dest, destOffset, translation, translationOffset, rotation, rotationOffset, scale, scaleOffset, m, mOffset);
        return composeTRSMul_mulAdd(dest, destOffset, translation, translationOffset, rotation, rotationOffset, scale, scaleOffset, m, mOffset);
    }

    public static float[] composeTRSMul_fma(float[] dest, int destOffset, float[] translation, int translationOffset, float[] rotation, int rotationOffset, float[] scale, int scaleOffset, float[] m, int mOffset) {
        float _scalez = scale[scaleOffset + 2];
        float _scalex = scale[scaleOffset];
        float _scaley = scale[scaleOffset + 1];
        float _rotationy = rotation[rotationOffset + 1];
        float _rotationw = rotation[rotationOffset + 3];
        float _rotationz = rotation[rotationOffset + 2];
        float _rotationx = rotation[rotationOffset];
        float _t0 = _scalez + _scalez;
        float _t1 = _scalex + _scalex;
        float _t2 = _scaley + _scaley;
        float _t3 = _rotationy * _rotationw;
        float _t4 = _rotationz * _rotationz;
        float _t5 = _rotationz * _rotationw;
        float _t6 = _rotationx * _rotationw;
        composeTRSMul_fma_s9c518a4d_v(dest, destOffset, m, mOffset, java.lang.Math.fma(_rotationx, _rotationz, _t3) * _t0, java.lang.Math.fma(_rotationx, _rotationy, -_t5) * _t2, java.lang.Math.fma(-java.lang.Math.fma(_rotationy, _rotationy, _t4), _t1, _scalex), translation[translationOffset], java.lang.Math.fma(_rotationx, _rotationy, _t5) * _t1, java.lang.Math.fma(_rotationy, _rotationz, -_t6) * _t0, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _t4), _t2, _scaley), translation[translationOffset + 1], java.lang.Math.fma(_rotationy, _rotationz, _t6) * _t2, java.lang.Math.fma(_rotationx, _rotationz, -_t3) * _t1, java.lang.Math.fma(-java.lang.Math.fma(_rotationx, _rotationx, _rotationy * _rotationy), _t0, _scalez), translation[translationOffset + 2]);
        return dest;
    }

    private static void composeTRSMul_fma_s9c518a4d_v(float[] dest, int destOffset, float[] m, int mOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h1), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h2), _sv3.withLane(3, _h3)))).intoArray(dest, destOffset);
        _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h4), _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h5), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h6), _sv3.withLane(3, _h7)))).intoArray(dest, destOffset + 4);
        _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h8), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h9), _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h10), _sv3.withLane(3, _h11)))).intoArray(dest, destOffset + 8);
    }

    public static float[] composeTRSMul_mulAdd(float[] dest, int destOffset, float[] translation, int translationOffset, float[] rotation, int rotationOffset, float[] scale, int scaleOffset, float[] m, int mOffset) {
        float _scalez = scale[scaleOffset + 2];
        float _scalex = scale[scaleOffset];
        float _scaley = scale[scaleOffset + 1];
        float _rotationy = rotation[rotationOffset + 1];
        float _rotationw = rotation[rotationOffset + 3];
        float _rotationz = rotation[rotationOffset + 2];
        float _rotationx = rotation[rotationOffset];
        float _t0 = _scalez + _scalez;
        float _t1 = _scalex + _scalex;
        float _t2 = _scaley + _scaley;
        float _t3 = _rotationy * _rotationw;
        float _t4 = _rotationz * _rotationz;
        float _t5 = _rotationz * _rotationw;
        float _t6 = _rotationx * _rotationw;
        composeTRSMul_mulAdd_sc1e6fe58_v(dest, destOffset, m, mOffset, (_rotationx * _rotationz + _t3) * _t0, (_rotationx * _rotationy - _t5) * _t2, _scalex - (_rotationy * _rotationy + _t4) * _t1, translation[translationOffset], (_rotationx * _rotationy + _t5) * _t1, (_rotationy * _rotationz - _t6) * _t0, _scaley - (_rotationx * _rotationx + _t4) * _t2, translation[translationOffset + 1], (_rotationy * _rotationz + _t6) * _t2, (_rotationx * _rotationz - _t3) * _t1, _scalez - (_rotationx * _rotationx + _rotationy * _rotationy) * _t0, translation[translationOffset + 2]);
        return dest;
    }

    private static void composeTRSMul_mulAdd_sc1e6fe58_v(float[] dest, int destOffset, float[] m, int mOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8, float _h9, float _h10, float _h11) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 4);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h1)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv3.withLane(3, _h3)))).intoArray(dest, destOffset);
        _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h5)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h6)).add(_sv3.withLane(3, _h7)))).intoArray(dest, destOffset + 4);
        _sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h8)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h9)).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h10)).add(_sv3.withLane(3, _h11)))).intoArray(dest, destOffset + 8);
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_fma_sd05d2e07_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void lookAlong_lh_fma_sd05d2e07_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t12).withLane(1, _t13).withLane(2, _t14);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t26).withLane(1, _t28).withLane(2, _t27);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t13, _t27, -(_t14 * _t28))).withLane(1, java.lang.Math.fma(_t14, _t26, -(_t12 * _t27))).withLane(2, java.lang.Math.fma(_t12, _t28, -(_t13 * _t26)));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_mulAdd_sbd1d8738_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void lookAlong_lh_mulAdd_sbd1d8738_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t12).withLane(1, _t13).withLane(2, _t14);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t26).withLane(1, _t28).withLane(2, _t27);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t13 * _t27 - _t14 * _t28).withLane(1, _t14 * _t26 - _t12 * _t27).withLane(2, _t12 * _t28 - _t13 * _t26);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static float[] lookAlong_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_fma_s666918b9_v(dest, destOffset, src, srcOffset, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    private static void lookAlong_rh_fma_s666918b9_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t17).withLane(2, _t16);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t29).withLane(1, _t30).withLane(2, _t31);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t16, _t30, -(_t17 * _t31))).withLane(1, java.lang.Math.fma(_t15, _t31, -(_t16 * _t29))).withLane(2, java.lang.Math.fma(_t17, _t29, -(_t15 * _t30)));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, -src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_mulAdd_s2def7b0a_v(dest, destOffset, src, srcOffset, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    private static void lookAlong_rh_mulAdd_s2def7b0a_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t15, float _t16, float _t17, float _t29, float _t30, float _t31) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t15).withLane(1, _t17).withLane(2, _t16);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t29).withLane(1, _t30).withLane(2, _t31);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t16 * _t30 - _t17 * _t31).withLane(1, _t15 * _t31 - _t16 * _t29).withLane(2, _t17 * _t29 - _t15 * _t30);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, -src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_fma_sd05d2e07_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_mulAdd_sbd1d8738_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static float[] lookAlong_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_fma_s666918b9_v(dest, destOffset, src, srcOffset, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_mulAdd_s2def7b0a_v(dest, destOffset, src, srcOffset, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_fma_sd05d2e07_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_mulAdd_sbd1d8738_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static float[] lookAlong_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t10 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_fma_s666918b9_v(dest, destOffset, src, srcOffset, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t10 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) dirY * upZ - (double) dirZ * upY + 0.0) * _t14;
        float _t22 = (float) ((double) dirX * upY - (double) dirY * upX + 0.0) * _t14;
        float _t23 = (float) ((double) dirZ * upX - (double) dirX * upZ + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_mulAdd_s2def7b0a_v(dest, destOffset, src, srcOffset, dirX * _t14, dirZ * _t14, dirY * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] lookAlong_lh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_lh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_lh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static float[] lookAlong_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_fma_sd05d2e07_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t19 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        lookAlong_lh_mulAdd_sbd1d8738_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] lookAlong_rh(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (SimdSupport.USE_FMA) return lookAlong_rh_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return lookAlong_rh_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static float[] lookAlong_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t10 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14;
        float _t26 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t21, _t21, _t23 * _t23));
        float _t28 = _t26 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_fma_s666918b9_v(dest, destOffset, src, srcOffset, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] lookAlong_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _t10 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t14 = _t10 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t10) : 0.0f;
        float _t21 = (float) ((double) _diry * _upz - (double) _dirz * _upy + 0.0) * _t14;
        float _t22 = (float) ((double) _dirx * _upy - (double) _diry * _upx + 0.0) * _t14;
        float _t23 = (float) ((double) _dirz * _upx - (double) _dirx * _upz + 0.0) * _t14;
        float _t26 = _t22 * _t22 + (_t21 * _t21 + _t23 * _t23);
        float _t28 = _t26 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t26) : 0.0f;
        lookAlong_rh_mulAdd_s2def7b0a_v(dest, destOffset, src, srcOffset, _dirx * _t14, _dirz * _t14, _diry * _t14, _t21 * _t28, _t23 * _t28, _t22 * _t28);
        return dest;
    }

    public static float[] makeScaling(float[] dest, int destOffset, float vX, float vY, float vZ) {
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        _sv0.withLane(0, vX).intoArray(dest, destOffset);
        _sv0.withLane(1, vY).intoArray(dest, destOffset + 4);
        _sv0.withLane(2, vZ).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] makeScaling(float[] dest, int destOffset, float[] v, int vOffset) {
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.withLane(1, v[vOffset + 1]);
        var _c2 = _sv0.withLane(2, v[vOffset + 2]);
        _sv0.withLane(0, v[vOffset]).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] makeScaling(float[] dest, int destOffset, float s) {
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        _sv0.withLane(0, s).intoArray(dest, destOffset);
        _sv0.withLane(1, s).intoArray(dest, destOffset + 4);
        _sv0.withLane(2, s).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] mapXYZ(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mapXYnZ(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.fromArray(SIMD_SPECIES, src, _lo0).withLane(2, -src[_lo0 + 2]).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] mapXnYZ(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.fromArray(SIMD_SPECIES, src, _lo0).withLane(1, -src[_lo0 + 1]).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] ortho_no_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (SimdSupport.USE_FMA) return ortho_no_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_no_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static float[] ortho_no_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        ortho_no_lh_fma_sd5bb77af_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, _t2_inv + _t2_inv, java.lang.Math.fma(-src[srcOffset + 2], _sp5, java.lang.Math.fma(-src[srcOffset + 1], _sp4, java.lang.Math.fma(-src[srcOffset], _sp3, src[srcOffset + 3]))), java.lang.Math.fma(-src[srcOffset + 6], _sp5, java.lang.Math.fma(-src[srcOffset + 5], _sp4, java.lang.Math.fma(-src[srcOffset + 4], _sp3, src[srcOffset + 7]))), java.lang.Math.fma(-src[srcOffset + 10], _sp5, java.lang.Math.fma(-src[srcOffset + 9], _sp4, java.lang.Math.fma(-src[srcOffset + 8], _sp3, src[srcOffset + 11]))));
        return dest;
    }

    private static void ortho_no_lh_fma_sd5bb77af_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, _h4));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, _h5));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, _h3)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho_no_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        ortho_no_lh_mulAdd_s8087d450_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, _t2_inv + _t2_inv, src[srcOffset + 3] - src[srcOffset] * _sp3 - src[srcOffset + 1] * _sp4 - src[srcOffset + 2] * _sp5, src[srcOffset + 7] - src[srcOffset + 4] * _sp3 - src[srcOffset + 5] * _sp4 - src[srcOffset + 6] * _sp5, src[srcOffset + 11] - src[srcOffset + 8] * _sp3 - src[srcOffset + 9] * _sp4 - src[srcOffset + 10] * _sp5);
        return dest;
    }

    private static void ortho_no_lh_mulAdd_s8087d450_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _h2);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, _h4));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, _h5));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, _h3)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho_no_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (SimdSupport.USE_FMA) return ortho_no_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_no_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static float[] ortho_no_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        ortho_no_lh_fma_sd5bb77af_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, -2.0f * _t2_inv, java.lang.Math.fma(-src[srcOffset + 2], _sp5, java.lang.Math.fma(-src[srcOffset + 1], _sp4, java.lang.Math.fma(-src[srcOffset], _sp3, src[srcOffset + 3]))), java.lang.Math.fma(-src[srcOffset + 6], _sp5, java.lang.Math.fma(-src[srcOffset + 5], _sp4, java.lang.Math.fma(-src[srcOffset + 4], _sp3, src[srcOffset + 7]))), java.lang.Math.fma(-src[srcOffset + 10], _sp5, java.lang.Math.fma(-src[srcOffset + 9], _sp4, java.lang.Math.fma(-src[srcOffset + 8], _sp3, src[srcOffset + 11]))));
        return dest;
    }

    public static float[] ortho_no_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp3 = _t0_inv * (left + right);
        float _sp4 = _t1_inv * (bottom + top);
        float _sp5 = _t2_inv * (zFar + zNear);
        ortho_no_lh_mulAdd_s8087d450_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, -2.0f * _t2_inv, src[srcOffset + 3] - src[srcOffset] * _sp3 - src[srcOffset + 1] * _sp4 - src[srcOffset + 2] * _sp5, src[srcOffset + 7] - src[srcOffset + 4] * _sp3 - src[srcOffset + 5] * _sp4 - src[srcOffset + 6] * _sp5, src[srcOffset + 11] - src[srcOffset + 8] * _sp3 - src[srcOffset + 9] * _sp4 - src[srcOffset + 10] * _sp5);
        return dest;
    }

    public static float[] ortho_zo_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (SimdSupport.USE_FMA) return ortho_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static float[] ortho_zo_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho_zo_lh_fma_sd261de23_v(dest, destOffset, src, srcOffset, _t2_inv, _t0_inv + _t0_inv, _t1_inv + _t1_inv, java.lang.Math.fma(-_sp4, src[srcOffset + 2], java.lang.Math.fma(-src[srcOffset + 1], _sp3, java.lang.Math.fma(-src[srcOffset], _sp2, src[srcOffset + 3]))), java.lang.Math.fma(-_sp4, src[srcOffset + 6], java.lang.Math.fma(-src[srcOffset + 5], _sp3, java.lang.Math.fma(-src[srcOffset + 4], _sp2, src[srcOffset + 7]))), java.lang.Math.fma(-_sp4, src[srcOffset + 10], java.lang.Math.fma(-src[srcOffset + 9], _sp3, java.lang.Math.fma(-src[srcOffset + 8], _sp2, src[srcOffset + 11]))));
        return dest;
    }

    private static void ortho_zo_lh_fma_sd261de23_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t2_inv, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _t2_inv);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, _h3));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, _h4));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho_zo_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho_zo_lh_mulAdd_s52d13c44_v(dest, destOffset, src, srcOffset, _t2_inv, _t0_inv + _t0_inv, _t1_inv + _t1_inv, src[srcOffset + 3] - src[srcOffset] * _sp2 - src[srcOffset + 1] * _sp3 - _sp4 * src[srcOffset + 2], src[srcOffset + 7] - src[srcOffset + 4] * _sp2 - src[srcOffset + 5] * _sp3 - _sp4 * src[srcOffset + 6], src[srcOffset + 11] - src[srcOffset + 8] * _sp2 - src[srcOffset + 9] * _sp3 - _sp4 * src[srcOffset + 10]);
        return dest;
    }

    private static void ortho_zo_lh_mulAdd_s52d13c44_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t2_inv, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, _t2_inv);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, _h3));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, _h4));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho_zo_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        if (SimdSupport.USE_FMA) return ortho_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
        return ortho_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top, zNear, zFar);
    }

    public static float[] ortho_zo_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho_no_lh_fma_sd5bb77af_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, -_t2_inv, java.lang.Math.fma(-_sp4, src[srcOffset + 2], java.lang.Math.fma(-src[srcOffset + 1], _sp3, java.lang.Math.fma(-src[srcOffset], _sp2, src[srcOffset + 3]))), java.lang.Math.fma(-_sp4, src[srcOffset + 6], java.lang.Math.fma(-src[srcOffset + 5], _sp3, java.lang.Math.fma(-src[srcOffset + 4], _sp2, src[srcOffset + 7]))), java.lang.Math.fma(-_sp4, src[srcOffset + 10], java.lang.Math.fma(-src[srcOffset + 9], _sp3, java.lang.Math.fma(-src[srcOffset + 8], _sp2, src[srcOffset + 11]))));
        return dest;
    }

    public static float[] ortho_zo_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top, float zNear, float zFar) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _t2_inv = 1.0f / (zFar - zNear);
        float _sp4 = _t2_inv * zNear;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho_no_lh_mulAdd_s8087d450_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, -_t2_inv, src[srcOffset + 3] - src[srcOffset] * _sp2 - src[srcOffset + 1] * _sp3 - _sp4 * src[srcOffset + 2], src[srcOffset + 7] - src[srcOffset + 4] * _sp2 - src[srcOffset + 5] * _sp3 - _sp4 * src[srcOffset + 6], src[srcOffset + 11] - src[srcOffset + 8] * _sp2 - src[srcOffset + 9] * _sp3 - _sp4 * src[srcOffset + 10]);
        return dest;
    }

    public static float[] ortho2D_zo_lh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (SimdSupport.USE_FMA) return ortho2D_zo_lh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_lh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static float[] ortho2D_zo_lh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho2D_zo_lh_fma_sb275a162_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, java.lang.Math.fma(0.5f, src[srcOffset + 2], java.lang.Math.fma(-src[srcOffset + 1], _sp3, java.lang.Math.fma(-src[srcOffset], _sp2, src[srcOffset + 3]))), java.lang.Math.fma(0.5f, src[srcOffset + 6], java.lang.Math.fma(-src[srcOffset + 5], _sp3, java.lang.Math.fma(-src[srcOffset + 4], _sp2, src[srcOffset + 7]))), java.lang.Math.fma(0.5f, src[srcOffset + 10], java.lang.Math.fma(-src[srcOffset + 9], _sp3, java.lang.Math.fma(-src[srcOffset + 8], _sp2, src[srcOffset + 11]))));
        return dest;
    }

    private static void ortho2D_zo_lh_fma_sb275a162_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, 0.5f);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, _h3));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, _h4));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho2D_zo_lh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho2D_zo_lh_mulAdd_s88a34a0f_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, 0.5f * src[srcOffset + 2] + (src[srcOffset + 3] - src[srcOffset] * _sp2 - src[srcOffset + 1] * _sp3), 0.5f * src[srcOffset + 6] + (src[srcOffset + 7] - src[srcOffset + 4] * _sp2 - src[srcOffset + 5] * _sp3), 0.5f * src[srcOffset + 10] + (src[srcOffset + 11] - src[srcOffset + 8] * _sp2 - src[srcOffset + 9] * _sp3));
        return dest;
    }

    private static void ortho2D_zo_lh_mulAdd_s88a34a0f_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, 0.5f);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, _h3));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, _h4));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho2D_zo_rh(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (SimdSupport.USE_FMA) return ortho2D_zo_rh_fma(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return ortho2D_zo_rh_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    public static float[] ortho2D_zo_rh_fma(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho2D_zo_rh_fma_s1cc611f8_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, java.lang.Math.fma(0.5f, src[srcOffset + 2], java.lang.Math.fma(-src[srcOffset + 1], _sp3, java.lang.Math.fma(-src[srcOffset], _sp2, src[srcOffset + 3]))), java.lang.Math.fma(0.5f, src[srcOffset + 6], java.lang.Math.fma(-src[srcOffset + 5], _sp3, java.lang.Math.fma(-src[srcOffset + 4], _sp2, src[srcOffset + 7]))), java.lang.Math.fma(0.5f, src[srcOffset + 10], java.lang.Math.fma(-src[srcOffset + 9], _sp3, java.lang.Math.fma(-src[srcOffset + 8], _sp2, src[srcOffset + 11]))));
        return dest;
    }

    private static void ortho2D_zo_rh_fma_s1cc611f8_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, -0.5f);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, _h3));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, _h4));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] ortho2D_zo_rh_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        ortho2D_zo_rh_mulAdd_s159232f5_v(dest, destOffset, src, srcOffset, _t0_inv + _t0_inv, _t1_inv + _t1_inv, 0.5f * src[srcOffset + 2] + (src[srcOffset + 3] - src[srcOffset] * _sp2 - src[srcOffset + 1] * _sp3), 0.5f * src[srcOffset + 6] + (src[srcOffset + 7] - src[srcOffset + 4] * _sp2 - src[srcOffset + 5] * _sp3), 0.5f * src[srcOffset + 10] + (src[srcOffset + 11] - src[srcOffset + 8] * _sp2 - src[srcOffset + 9] * _sp3));
        return dest;
    }

    private static void ortho2D_zo_rh_mulAdd_s159232f5_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _h0).withLane(1, _h1).withLane(2, -0.5f);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, _h3));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, _h4));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, _h2)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float rotX, float rotY, float rotZ, float rotW, float pivotX, float pivotY, float pivotZ) {
        if (SimdSupport.USE_FMA) return preRotateAround_fma(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
        return preRotateAround_mulAdd(dest, destOffset, src, srcOffset, rotX, rotY, rotZ, rotW, pivotX, pivotY, pivotZ);
    }

    public static float[] preRotateAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float rotX, float rotY, float rotZ, float rotW, float pivotX, float pivotY, float pivotZ) {
        float _t0 = -rotY;
        float _t2 = -pivotZ;
        float _t3 = -rotX;
        float _t4 = rotX + rotX;
        float _t5 = rotY + rotY;
        float _t6 = rotZ + rotZ;
        float _t7 = rotW * _t5;
        float _t8 = rotW * _t6;
        float _t9 = rotZ * _t6;
        float _t10 = rotW * _t4;
        float _t11 = java.lang.Math.fma(-rotZ, _t6, 1.0f);
        float _t13 = java.lang.Math.fma(rotZ, _t4, _t7);
        float _t14 = java.lang.Math.fma(rotY, _t4, _t8);
        float _t15 = java.lang.Math.fma(rotZ, _t5, _t10);
        float _t16 = java.lang.Math.fma(rotY, _t4, -_t8);
        float _t17 = java.lang.Math.fma(rotZ, _t5, -_t10);
        float _t18 = java.lang.Math.fma(rotZ, _t4, -_t7);
        preRotateAround_fma_s9e20ed84_v(dest, destOffset, src, srcOffset, _t13, _t14, _t15, _t16, _t17, _t18, java.lang.Math.fma(_t0, _t5, _t11), java.lang.Math.fma(_t2, _t13, java.lang.Math.fma(pivotX, java.lang.Math.fma(rotY, _t5, _t9), -(pivotY * _t16))), java.lang.Math.fma(_t3, _t4, _t11), java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(pivotY, java.lang.Math.fma(rotX, _t4, _t9), -(pivotX * _t14))), java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0f)), java.lang.Math.fma(-pivotY, _t15, java.lang.Math.fma(pivotZ, java.lang.Math.fma(rotX, _t4, rotY * _t5), -(pivotX * _t18))));
        return dest;
    }

    private static void preRotateAround_fma_s9e20ed84_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t13), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _t16), _sv3.withLane(3, _h1)))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t17), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _t14), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h2), _sv3.withLane(3, _h3)))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h4), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _t18), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _t15), _sv3.withLane(3, _h5)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float rotX, float rotY, float rotZ, float rotW, float pivotX, float pivotY, float pivotZ) {
        float _t0 = -rotY;
        float _t2 = -pivotZ;
        float _t3 = -rotX;
        float _t4 = rotX + rotX;
        float _t5 = rotY + rotY;
        float _t6 = rotZ + rotZ;
        float _t7 = rotW * _t5;
        float _t8 = rotW * _t6;
        float _t9 = rotZ * _t6;
        float _t10 = rotW * _t4;
        float _t11 = 1.0f - rotZ * _t6;
        float _t13 = rotZ * _t4 + _t7;
        float _t14 = rotY * _t4 + _t8;
        float _t15 = rotZ * _t5 + _t10;
        float _t16 = rotY * _t4 - _t8;
        float _t17 = rotZ * _t5 - _t10;
        float _t18 = rotZ * _t4 - _t7;
        preRotateAround_mulAdd_s842595dd_v(dest, destOffset, src, srcOffset, _t13, _t14, _t15, _t16, _t17, _t18, _t0 * _t5 + _t11, _t2 * _t13 + (pivotX * (rotY * _t5 + _t9) - pivotY * _t16), _t3 * _t4 + _t11, _t2 * _t17 + (pivotY * (rotX * _t4 + _t9) - pivotX * _t14), _t3 * _t4 + (_t0 * _t5 + 1.0f), pivotZ * (rotX * _t4 + rotY * _t5) - pivotX * _t18 - pivotY * _t15);
        return dest;
    }

    private static void preRotateAround_mulAdd_s842595dd_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t13)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t16)).add(_sv3.withLane(3, _h1)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t17)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv3.withLane(3, _h3)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h4)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t15)).add(_sv3.withLane(3, _h5)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] rot, int rotOffset, float[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return preRotateAround_fma(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
        return preRotateAround_mulAdd(dest, destOffset, src, srcOffset, rot, rotOffset, pivot, pivotOffset);
    }

    public static float[] preRotateAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] rot, int rotOffset, float[] pivot, int pivotOffset) {
        float _pivotx = pivot[pivotOffset];
        float _roty = rot[rotOffset + 1];
        float _pivoty = pivot[pivotOffset + 1];
        float _rotx = rot[rotOffset];
        float _pivotz = pivot[pivotOffset + 2];
        float _rotz = rot[rotOffset + 2];
        float _rotw = rot[rotOffset + 3];
        float _t0 = -_roty;
        float _t3 = -_rotx;
        float _t4 = _rotx + _rotx;
        float _t5 = _roty + _roty;
        float _t6 = _rotz + _rotz;
        float _t7 = _rotw * _t5;
        float _t8 = _rotw * _t6;
        float _t10 = _rotw * _t4;
        float _t11 = java.lang.Math.fma(-_rotz, _t6, 1.0f);
        float _t15 = java.lang.Math.fma(_rotz, _t5, _t10);
        float _t18 = java.lang.Math.fma(_rotz, _t4, -_t7);
        preRotateAround_fma_s707d7a3d_v(dest, destOffset, src, srcOffset, _pivotx, _roty, _pivoty, _rotx, -_pivotz, _t4, _t5, _rotz * _t6, java.lang.Math.fma(_rotz, _t4, _t7), java.lang.Math.fma(_roty, _t4, _t8), _t15, java.lang.Math.fma(_roty, _t4, -_t8), java.lang.Math.fma(_rotz, _t5, -_t10), _t18, java.lang.Math.fma(_t0, _t5, _t11), java.lang.Math.fma(_t3, _t4, _t11), java.lang.Math.fma(_t3, _t4, java.lang.Math.fma(_t0, _t5, 1.0f)), java.lang.Math.fma(-_pivoty, _t15, java.lang.Math.fma(_pivotz, java.lang.Math.fma(_rotx, _t4, _roty * _t5), -(_pivotx * _t18))));
        return dest;
    }

    private static void preRotateAround_fma_s707d7a3d_v(float[] dest, int destOffset, float[] src, int srcOffset, float _pivotx, float _roty, float _pivoty, float _rotx, float _t2, float _t4, float _t5, float _t9, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _h0, float _h1, float _h2, float _h3) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t13), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _t16), _sv3.withLane(3, java.lang.Math.fma(_t2, _t13, java.lang.Math.fma(_pivotx, java.lang.Math.fma(_roty, _t5, _t9), -(_pivoty * _t16))))))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t17), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _t14), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _h1), _sv3.withLane(3, java.lang.Math.fma(_t2, _t17, java.lang.Math.fma(_pivoty, java.lang.Math.fma(_rotx, _t4, _t9), -(_pivotx * _t14))))))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h2), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _t18), _sv2.fma(FloatVector.broadcast(_SIMD_SPECIES, _t15), _sv3.withLane(3, _h3)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] rot, int rotOffset, float[] pivot, int pivotOffset) {
        float _pivotx = pivot[pivotOffset];
        float _roty = rot[rotOffset + 1];
        float _pivoty = pivot[pivotOffset + 1];
        float _rotx = rot[rotOffset];
        float _pivotz = pivot[pivotOffset + 2];
        float _rotz = rot[rotOffset + 2];
        float _rotw = rot[rotOffset + 3];
        float _t0 = -_roty;
        float _t3 = -_rotx;
        float _t4 = _rotx + _rotx;
        float _t5 = _roty + _roty;
        float _t6 = _rotz + _rotz;
        float _t7 = _rotw * _t5;
        float _t8 = _rotw * _t6;
        float _t10 = _rotw * _t4;
        float _t11 = 1.0f - _rotz * _t6;
        float _t15 = _rotz * _t5 + _t10;
        float _t18 = _rotz * _t4 - _t7;
        preRotateAround_mulAdd_s62626b90_v(dest, destOffset, src, srcOffset, _pivotx, _roty, _pivoty, _rotx, -_pivotz, _t4, _t5, _rotz * _t6, _rotz * _t4 + _t7, _roty * _t4 + _t8, _t15, _roty * _t4 - _t8, _rotz * _t5 - _t10, _t18, _t0 * _t5 + _t11, _t3 * _t4 + _t11, _t3 * _t4 + (_t0 * _t5 + 1.0f), _pivotz * (_rotx * _t4 + _roty * _t5) - _pivotx * _t18 - _pivoty * _t15);
        return dest;
    }

    private static void preRotateAround_mulAdd_s62626b90_v(float[] dest, int destOffset, float[] src, int srcOffset, float _pivotx, float _roty, float _pivoty, float _rotx, float _t2, float _t4, float _t5, float _t9, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _h0, float _h1, float _h2, float _h3) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv3 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t13)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _h0)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t16)).add(_sv3.withLane(3, _t2 * _t13 + (_pivotx * (_roty * _t5 + _t9) - _pivoty * _t16))))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t17)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t14)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h1)).add(_sv3.withLane(3, _t2 * _t17 + (_pivoty * (_rotx * _t4 + _t9) - _pivotx * _t14))))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t15)).add(_sv3.withLane(3, _h3)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (SimdSupport.USE_FMA) return preRotateAxis_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    public static float[] preRotateAxis_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t8 = axisY * _t1;
        float _t9 = axisZ * _t1;
        float _t10 = axisX * _t1;
        float _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        float _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        preRotateAxis_fma_s507f1790_v(dest, destOffset, src, srcOffset, java.lang.Math.fma(axisZ, _t14, _t8), java.lang.Math.fma(axisX, _t14, _t0), java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), java.lang.Math.fma(axisZ, _t14, -_t8), java.lang.Math.fma(axisZ, _t15, _t10));
        return dest;
    }

    private static void preRotateAxis_fma_s507f1790_v(float[] dest, int destOffset, float[] src, int srcOffset, float _h0, float _h1, float _h2, float _h3, float _h4, float _h5, float _h6, float _h7, float _h8) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h0), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h1), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h2)))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h3), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h4), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h5)))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _h6), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, _h7), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _h8)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        preRotateAxis_mulAdd_s4c8392a1_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, axisX * (1 - _t0), axisY * (1 - _t0));
        return dest;
    }

    private static void preRotateAxis_mulAdd_s4c8392a1_v(float[] dest, int destOffset, float[] src, int srcOffset, float axisX, float axisY, float axisZ, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, axisZ * _t14 + _t8)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, axisX * _t14 + _t0)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, axisY * _t14 - _t9)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, axisZ * _t15 - _t10)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, axisY * _t14 + _t9)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, axisY * _t15 + _t0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, axisZ * (axisZ * (1 - _t0)) + _t0)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, axisZ * _t14 - _t8)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, axisZ * _t15 + _t10)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        if (SimdSupport.USE_FMA) return preRotateAxis_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    public static float[] preRotateAxis_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _axisz = axis[axisOffset + 2];
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        preRotateAxis_fma_sb08dc62e_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, java.lang.Math.fma(-_axisx, _t0, _axisx), java.lang.Math.fma(-_axisy, _t0, _axisy));
        return dest;
    }

    private static void preRotateAxis_fma_sb08dc62e_v(float[] dest, int destOffset, float[] src, int srcOffset, float _axisz, float _axisx, float _axisy, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t14, _t8)), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisx, _t14, _t0)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t14, -_t9))))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t15, -_t10)), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t14, _t9)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisy, _t15, _t0))))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0)), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t14, -_t8)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_axisz, _t15, _t10))))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _axisz = axis[axisOffset + 2];
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        preRotateAxis_mulAdd_s7a4f62b5_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, _axisx * (1 - _t0), _axisy * (1 - _t0));
        return dest;
    }

    private static void preRotateAxis_mulAdd_s7a4f62b5_v(float[] dest, int destOffset, float[] src, int srcOffset, float _axisz, float _axisx, float _axisy, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisz * _t14 + _t8)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisx * _t14 + _t0)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisy * _t14 - _t9)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisz * _t15 - _t10)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisy * _t14 + _t9)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisy * _t15 + _t0)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisz * (_axisz * (1 - _t0)) + _t0)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisz * _t14 - _t8)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _axisz * _t15 + _t10)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateQuat(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        if (SimdSupport.USE_FMA) return preRotateQuat_fma(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        return preRotateQuat_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
    }

    public static float[] preRotateQuat_fma(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        float _t0 = -qY;
        float _t2 = -qX;
        float _t3 = qX + qX;
        float _t4 = qY + qY;
        float _t5 = qZ + qZ;
        float _t6 = qW * _t4;
        float _t7 = qW * _t5;
        float _t8 = qW * _t3;
        float _t9 = java.lang.Math.fma(-qZ, _t5, 1.0f);
        preRotateAxis_fma_s507f1790_v(dest, destOffset, src, srcOffset, java.lang.Math.fma(qZ, _t3, _t6), java.lang.Math.fma(_t0, _t4, _t9), java.lang.Math.fma(qY, _t3, -_t7), java.lang.Math.fma(qZ, _t4, -_t8), java.lang.Math.fma(qY, _t3, _t7), java.lang.Math.fma(_t2, _t3, _t9), java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0f)), java.lang.Math.fma(qZ, _t3, -_t6), java.lang.Math.fma(qZ, _t4, _t8));
        return dest;
    }

    public static float[] preRotateQuat_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        float _t3 = qX + qX;
        float _t4 = qY + qY;
        float _t5 = qZ + qZ;
        preRotateQuat_mulAdd_s4441ade4_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, 1.0f - qZ * _t5);
        return dest;
    }

    private static void preRotateQuat_mulAdd_s4441ade4_v(float[] dest, int destOffset, float[] src, int srcOffset, float qY, float qZ, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, qZ * _t3 + _t6)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t0 * _t4 + _t9)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, qY * _t3 - _t7)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, qZ * _t4 - _t8)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, qY * _t3 + _t7)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + _t9)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + (_t0 * _t4 + 1.0f))).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, qZ * _t3 - _t6)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, qZ * _t4 + _t8)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateQuat(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        if (SimdSupport.USE_FMA) return preRotateQuat_fma(dest, destOffset, src, srcOffset, q, qOffset);
        return preRotateQuat_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
    }

    public static float[] preRotateQuat_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        float _qz = q[qOffset + 2];
        float _qy = q[qOffset + 1];
        float _qx = q[qOffset];
        float _qw = q[qOffset + 3];
        float _t3 = _qx + _qx;
        float _t4 = _qy + _qy;
        float _t5 = _qz + _qz;
        preRotateQuat_fma_s59e36b6f_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, java.lang.Math.fma(-_qz, _t5, 1.0f));
        return dest;
    }

    private static void preRotateQuat_fma_s59e36b6f_v(float[] dest, int destOffset, float[] src, int srcOffset, float _qz, float _qy, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t3, _t6)), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t0, _t4, _t9)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qy, _t3, -_t7))))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t4, -_t8)), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qy, _t3, _t7)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, _t9))))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0f))), _sv1.fma(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t3, -_t6)), _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(_qz, _t4, _t8))))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateQuat_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        float _qz = q[qOffset + 2];
        float _qy = q[qOffset + 1];
        float _qx = q[qOffset];
        float _qw = q[qOffset + 3];
        float _t3 = _qx + _qx;
        float _t4 = _qy + _qy;
        float _t5 = _qz + _qz;
        preRotateQuat_mulAdd_s4be95bce_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, 1.0f - _qz * _t5);
        return dest;
    }

    private static void preRotateQuat_mulAdd_s4be95bce_v(float[] dest, int destOffset, float[] src, int srcOffset, float _qz, float _qy, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _sv1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _qz * _t3 + _t6)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _t0 * _t4 + _t9)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _qy * _t3 - _t7)))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _qz * _t4 - _t8)).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _qy * _t3 + _t7)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + _t9)))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t2 * _t3 + (_t0 * _t4 + 1.0f))).add(_sv1.mul(FloatVector.broadcast(_SIMD_SPECIES, _qz * _t3 - _t6)).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _qz * _t4 + _t8)))).intoArray(dest, destOffset + 8);
    }

    public static float[] preRotateX(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (SimdSupport.USE_FMA) return preRotateX_fma(dest, destOffset, src, srcOffset, angle);
        return preRotateX_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static float[] preRotateX_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 4);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t1), _sv2.mul(_sv1)).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preRotateX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).intoArray(dest, destOffset);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 4);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t1)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preRotateY(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (SimdSupport.USE_FMA) return preRotateY_fma(dest, destOffset, src, srcOffset, angle);
        return preRotateY_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static float[] preRotateY_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv2.fma(_sv1, _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preRotateY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        var _c1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, _t1))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _sv2.mul(_sv1).add(_sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preRotateZ(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (SimdSupport.USE_FMA) return preRotateZ_fma(dest, destOffset, src, srcOffset, angle);
        return preRotateZ_mulAdd(dest, destOffset, src, srcOffset, angle);
    }

    public static float[] preRotateZ_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t1), _sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preRotateZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _t1 = Math.sinWithCos(angle);
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, Math.cosWithSin(angle));
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t1))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t1)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY, float vZ) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _c1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(FloatVector.broadcast(_SIMD_SPECIES, vY));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(FloatVector.broadcast(_SIMD_SPECIES, vZ));
        FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, vX)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _c1 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4).mul(FloatVector.broadcast(_SIMD_SPECIES, v[vOffset + 1]));
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8).mul(FloatVector.broadcast(_SIMD_SPECIES, v[vOffset + 2]));
        FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, v[vOffset])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float s) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.broadcast(SIMD_SPECIES, s).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY, float pivotZ) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY, pivotZ);
    }

    public static float[] preScaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY, float pivotZ) {
        float _t0 = 1.0f - s;
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, s);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, pivotY * _t0));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, pivotZ * _t0));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, pivotX * _t0)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY, float pivotZ) {
        float _t0 = 1.0f - s;
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, s);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, pivotY * _t0));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, pivotZ * _t0));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, pivotX * _t0)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    public static float[] preScaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        float _t0 = 1.0f - s;
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, s);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4), _sv1.withLane(3, pivot[pivotOffset + 1] * _t0));
        var _c2 = _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8), _sv1.withLane(3, pivot[pivotOffset + 2] * _t0));
        _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset), _sv1.withLane(3, pivot[pivotOffset] * _t0)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        float _t0 = 1.0f - s;
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, s);
        var _sv1 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4)).add(_sv1.withLane(3, pivot[pivotOffset + 1] * _t0));
        var _c2 = _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8)).add(_sv1.withLane(3, pivot[pivotOffset + 2] * _t0));
        _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(_sv1.withLane(3, pivot[pivotOffset] * _t0)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
    }

    public static float[] preScaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, sY).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4), _sv0.withLane(3, pivotY * (1.0f - sY)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, sZ).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8), _sv0.withLane(3, pivotZ * (1.0f - sZ)));
        FloatVector.broadcast(_SIMD_SPECIES, sX).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset), _sv0.withLane(3, pivotX * (1.0f - sX))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, sY).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4)).add(_sv0.withLane(3, pivotY * (1.0f - sY)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, sZ).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)).add(_sv0.withLane(3, pivotZ * (1.0f - sZ)));
        FloatVector.broadcast(_SIMD_SPECIES, sX).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset)).add(_sv0.withLane(3, pivotX * (1.0f - sX))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return preScaleAround_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    public static float[] preScaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _sz = s[sOffset + 2];
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, _sy).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4), _sv0.withLane(3, pivot[pivotOffset + 1] * (1.0f - _sy)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, _sz).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8), _sv0.withLane(3, pivot[pivotOffset + 2] * (1.0f - _sz)));
        FloatVector.broadcast(_SIMD_SPECIES, _sx).fma(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset), _sv0.withLane(3, pivot[pivotOffset] * (1.0f - _sx))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _sz = s[sOffset + 2];
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.broadcast(_SIMD_SPECIES, _sy).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4)).add(_sv0.withLane(3, pivot[pivotOffset + 1] * (1.0f - _sy)));
        var _c2 = FloatVector.broadcast(_SIMD_SPECIES, _sz).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8)).add(_sv0.withLane(3, pivot[pivotOffset + 2] * (1.0f - _sz)));
        FloatVector.broadcast(_SIMD_SPECIES, _sx).mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset)).add(_sv0.withLane(3, pivot[pivotOffset] * (1.0f - _sx))).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preTranslate(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY, float vZ) {
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).add(_sv0.withLane(3, vY));
        var _c2 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).add(_sv0.withLane(3, vZ));
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).add(_sv0.withLane(3, vX)).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] preTranslate(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, 0.0f);
        var _c1 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 4).add(_sv0.withLane(3, v[vOffset + 1]));
        var _c2 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + 8).add(_sv0.withLane(3, v[vOffset + 2]));
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).add(_sv0.withLane(3, v[vOffset])).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] reflect(float[] dest, int destOffset, float[] src, int srcOffset, float normalX, float normalY, float normalZ) {
        if (SimdSupport.USE_FMA) return reflect_fma(dest, destOffset, src, srcOffset, normalX, normalY, normalZ);
        return reflect_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ);
    }

    public static float[] reflect_fma(float[] dest, int destOffset, float[] src, int srcOffset, float normalX, float normalY, float normalZ) {
        float _t0 = -2.0f * normalX;
        float _t1 = -2.0f * normalY;
        float _t3 = normalZ * _t0;
        float _t4 = normalY * _t0;
        float _t5 = normalZ * _t1;
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t3).withLane(1, _t5).withLane(2, java.lang.Math.fma(normalZ, -2.0f * normalZ, 1.0f));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(normalX, _t0, 1.0f)).withLane(1, _t4).withLane(2, _t3);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t4).withLane(1, java.lang.Math.fma(normalY, _t1, 1.0f)).withLane(2, _t5);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] reflect_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float normalX, float normalY, float normalZ) {
        float _t0 = -2.0f * normalX;
        float _t1 = -2.0f * normalY;
        float _t3 = normalZ * _t0;
        float _t4 = normalY * _t0;
        float _t5 = normalZ * _t1;
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t3).withLane(1, _t5).withLane(2, normalZ * (-2.0f * normalZ) + 1.0f);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, normalX * _t0 + 1.0f).withLane(1, _t4).withLane(2, _t3);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t4).withLane(1, normalY * _t1 + 1.0f).withLane(2, _t5);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] reflect(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset) {
        if (SimdSupport.USE_FMA) return reflect_fma(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static float[] reflect_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset) {
        float _normalz = normal[normalOffset + 2];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _t0 = -2.0f * _normalx;
        float _t1 = -2.0f * _normaly;
        float _t3 = _normalz * _t0;
        float _t4 = _normaly * _t0;
        float _t5 = _normalz * _t1;
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t3).withLane(1, _t5).withLane(2, java.lang.Math.fma(_normalz, -2.0f * _normalz, 1.0f));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_normalx, _t0, 1.0f)).withLane(1, _t4).withLane(2, _t3);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t4).withLane(1, java.lang.Math.fma(_normaly, _t1, 1.0f)).withLane(2, _t5);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] reflect_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset) {
        float _normalz = normal[normalOffset + 2];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _t0 = -2.0f * _normalx;
        float _t1 = -2.0f * _normaly;
        float _t3 = _normalz * _t0;
        float _t4 = _normaly * _t0;
        float _t5 = _normalz * _t1;
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t3).withLane(1, _t5).withLane(2, _normalz * (-2.0f * _normalz) + 1.0f);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _normalx * _t0 + 1.0f).withLane(1, _t4).withLane(2, _t3);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t4).withLane(1, _normaly * _t1 + 1.0f).withLane(2, _t5);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] rotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (SimdSupport.USE_FMA) return rotateAxis_fma(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    public static float[] rotateAxis_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        rotateAxis_fma_s1712e579_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, java.lang.Math.fma(-axisX, _t0, axisX), java.lang.Math.fma(-axisY, _t0, axisY));
        return dest;
    }

    private static void rotateAxis_fma_s1712e579_v(float[] dest, int destOffset, float[] src, int srcOffset, float axisX, float axisY, float axisZ, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisZ, _t14, -_t8)).withLane(1, java.lang.Math.fma(axisZ, _t15, _t10)).withLane(2, java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisX, _t14, _t0)).withLane(1, java.lang.Math.fma(axisY, _t14, -_t9)).withLane(2, java.lang.Math.fma(axisZ, _t14, _t8));
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(axisY, _t14, _t9)).withLane(1, java.lang.Math.fma(axisY, _t15, _t0)).withLane(2, java.lang.Math.fma(axisZ, _t15, -_t10));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        rotateAxis_mulAdd_s2eafaf86_v(dest, destOffset, src, srcOffset, axisX, axisY, axisZ, _t0, axisY * _t1, axisZ * _t1, axisX * _t1, axisX * (1 - _t0), axisY * (1 - _t0));
        return dest;
    }

    private static void rotateAxis_mulAdd_s2eafaf86_v(float[] dest, int destOffset, float[] src, int srcOffset, float axisX, float axisY, float axisZ, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, axisZ * _t14 - _t8).withLane(1, axisZ * _t15 + _t10).withLane(2, axisZ * (axisZ * (1 - _t0)) + _t0);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, axisX * _t14 + _t0).withLane(1, axisY * _t14 - _t9).withLane(2, axisZ * _t14 + _t8);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, axisY * _t14 + _t9).withLane(1, axisY * _t15 + _t0).withLane(2, axisZ * _t15 - _t10);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        if (SimdSupport.USE_FMA) return rotateAxis_fma(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    public static float[] rotateAxis_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _axisz = axis[axisOffset + 2];
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        rotateAxis_fma_s470c9c0d_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, java.lang.Math.fma(-_axisx, _t0, _axisx), java.lang.Math.fma(-_axisy, _t0, _axisy));
        return dest;
    }

    private static void rotateAxis_fma_s470c9c0d_v(float[] dest, int destOffset, float[] src, int srcOffset, float _axisz, float _axisx, float _axisy, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisz, _t14, -_t8)).withLane(1, java.lang.Math.fma(_axisz, _t15, _t10)).withLane(2, java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisx, _t14, _t0)).withLane(1, java.lang.Math.fma(_axisy, _t14, -_t9)).withLane(2, java.lang.Math.fma(_axisz, _t14, _t8));
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_axisy, _t14, _t9)).withLane(1, java.lang.Math.fma(_axisy, _t15, _t0)).withLane(2, java.lang.Math.fma(_axisz, _t15, -_t10));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _axisz = axis[axisOffset + 2];
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        rotateAxis_mulAdd_sed598ce0_v(dest, destOffset, src, srcOffset, _axisz, _axisx, _axisy, _t0, _axisy * _t1, _axisz * _t1, _axisx * _t1, _axisx * (1 - _t0), _axisy * (1 - _t0));
        return dest;
    }

    private static void rotateAxis_mulAdd_sed598ce0_v(float[] dest, int destOffset, float[] src, int srcOffset, float _axisz, float _axisx, float _axisy, float _t0, float _t8, float _t9, float _t10, float _t14, float _t15) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _axisz * _t14 - _t8).withLane(1, _axisz * _t15 + _t10).withLane(2, _axisz * (_axisz * (1 - _t0)) + _t0);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _axisx * _t14 + _t0).withLane(1, _axisy * _t14 - _t9).withLane(2, _axisz * _t14 + _t8);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _axisy * _t14 + _t9).withLane(1, _axisy * _t15 + _t0).withLane(2, _axisz * _t15 - _t10);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateQuat(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        if (SimdSupport.USE_FMA) return rotateQuat_fma(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
        return rotateQuat_mulAdd(dest, destOffset, src, srcOffset, qX, qY, qZ, qW);
    }

    public static float[] rotateQuat_fma(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        float _t3 = qX + qX;
        float _t4 = qY + qY;
        float _t5 = qZ + qZ;
        rotateQuat_fma_sf0d530e4_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, java.lang.Math.fma(-qZ, _t5, 1.0f));
        return dest;
    }

    private static void rotateQuat_fma_sf0d530e4_v(float[] dest, int destOffset, float[] src, int srcOffset, float qY, float qZ, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(qZ, _t3, -_t6)).withLane(1, java.lang.Math.fma(qZ, _t4, _t8)).withLane(2, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0f)));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t0, _t4, _t9)).withLane(1, java.lang.Math.fma(qY, _t3, -_t7)).withLane(2, java.lang.Math.fma(qZ, _t3, _t6));
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(qY, _t3, _t7)).withLane(1, java.lang.Math.fma(_t2, _t3, _t9)).withLane(2, java.lang.Math.fma(qZ, _t4, -_t8));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateQuat_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float qX, float qY, float qZ, float qW) {
        float _t3 = qX + qX;
        float _t4 = qY + qY;
        float _t5 = qZ + qZ;
        rotateQuat_mulAdd_sb4742b03_v(dest, destOffset, src, srcOffset, qY, qZ, -qY, -qX, _t3, _t4, qW * _t4, qW * _t5, qW * _t3, 1.0f - qZ * _t5);
        return dest;
    }

    private static void rotateQuat_mulAdd_sb4742b03_v(float[] dest, int destOffset, float[] src, int srcOffset, float qY, float qZ, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, qZ * _t3 - _t6).withLane(1, qZ * _t4 + _t8).withLane(2, _t2 * _t3 + (_t0 * _t4 + 1.0f));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t0 * _t4 + _t9).withLane(1, qY * _t3 - _t7).withLane(2, qZ * _t3 + _t6);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, qY * _t3 + _t7).withLane(1, _t2 * _t3 + _t9).withLane(2, qZ * _t4 - _t8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateQuat(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        if (SimdSupport.USE_FMA) return rotateQuat_fma(dest, destOffset, src, srcOffset, q, qOffset);
        return rotateQuat_mulAdd(dest, destOffset, src, srcOffset, q, qOffset);
    }

    public static float[] rotateQuat_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        float _qz = q[qOffset + 2];
        float _qy = q[qOffset + 1];
        float _qx = q[qOffset];
        float _qw = q[qOffset + 3];
        float _t3 = _qx + _qx;
        float _t4 = _qy + _qy;
        float _t5 = _qz + _qz;
        rotateQuat_fma_s35461ece_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, java.lang.Math.fma(-_qz, _t5, 1.0f));
        return dest;
    }

    private static void rotateQuat_fma_s35461ece_v(float[] dest, int destOffset, float[] src, int srcOffset, float _qz, float _qy, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_qz, _t3, -_t6)).withLane(1, java.lang.Math.fma(_qz, _t4, _t8)).withLane(2, java.lang.Math.fma(_t2, _t3, java.lang.Math.fma(_t0, _t4, 1.0f)));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_t0, _t4, _t9)).withLane(1, java.lang.Math.fma(_qy, _t3, -_t7)).withLane(2, java.lang.Math.fma(_qz, _t3, _t6));
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, java.lang.Math.fma(_qy, _t3, _t7)).withLane(1, java.lang.Math.fma(_t2, _t3, _t9)).withLane(2, java.lang.Math.fma(_qz, _t4, -_t8));
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateQuat_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] q, int qOffset) {
        float _qz = q[qOffset + 2];
        float _qy = q[qOffset + 1];
        float _qx = q[qOffset];
        float _qw = q[qOffset + 3];
        float _t3 = _qx + _qx;
        float _t4 = _qy + _qy;
        float _t5 = _qz + _qz;
        rotateQuat_mulAdd_s809f1e35_v(dest, destOffset, src, srcOffset, _qz, _qy, -_qy, -_qx, _t3, _t4, _qw * _t4, _qw * _t5, _qw * _t3, 1.0f - _qz * _t5);
        return dest;
    }

    private static void rotateQuat_mulAdd_s809f1e35_v(float[] dest, int destOffset, float[] src, int srcOffset, float _qz, float _qy, float _t0, float _t2, float _t3, float _t4, float _t6, float _t7, float _t8, float _t9) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _qz * _t3 - _t6).withLane(1, _qz * _t4 + _t8).withLane(2, _t2 * _t3 + (_t0 * _t4 + 1.0f));
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t0 * _t4 + _t9).withLane(1, _qy * _t3 - _t7).withLane(2, _qz * _t3 + _t6);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _qy * _t3 + _t7).withLane(1, _t2 * _t3 + _t9).withLane(2, _qz * _t4 - _t8);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    public static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_fma_sc3357c25_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void rotateTowards_fma_sc3357c25_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t26).withLane(1, java.lang.Math.fma(_t12, _t28, -(_t13 * _t27))).withLane(2, _t14);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t27).withLane(1, java.lang.Math.fma(_t13, _t26, -(_t14 * _t28))).withLane(2, _t12);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t28).withLane(1, java.lang.Math.fma(_t14, _t27, -(_t12 * _t26))).withLane(2, _t13);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).fma(_sv0, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).fma(_sv1, FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).fma(_sv2, FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_mulAdd_s8ff1f4e6_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    private static void rotateTowards_mulAdd_s8ff1f4e6_v(float[] dest, int destOffset, float[] src, int srcOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t26).withLane(1, _t12 * _t28 - _t13 * _t27).withLane(2, _t14);
        var _sv1 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t27).withLane(1, _t13 * _t26 - _t14 * _t28).withLane(2, _t12);
        var _sv2 = FloatVector.zero(_SIMD_SPECIES).withLane(0, _t28).withLane(1, _t14 * _t27 - _t12 * _t26).withLane(2, _t13);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 2]).mul(_sv0).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0]).mul(_sv1).add(FloatVector.broadcast(_SIMD_SPECIES, src[_lo0 + 1]).mul(_sv2).add(FloatVector.broadcast(_SIMD_SPECIES, 0.0f).withLane(3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
    }

    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    public static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_fma_sc3357c25_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_mulAdd_s8ff1f4e6_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    public static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_fma_sc3357c25_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_mulAdd_s8ff1f4e6_v(dest, destOffset, src, srcOffset, dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (SimdSupport.USE_FMA) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    public static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_fma_sc3357c25_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirz = dir[dirOffset + 2];
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        rotateTowards_mulAdd_s8ff1f4e6_v(dest, destOffset, src, srcOffset, _dirx * _t11, _diry * _t11, _dirz * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
        return dest;
    }

    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY, float vZ) {
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, vX).withLane(1, vY).withLane(2, vZ).withLane(3, 1.0f);
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).mul(_sv0).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _vz = v[vOffset + 2];
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, _vx).withLane(1, _vy).withLane(2, _vz).withLane(3, 1.0f);
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4).mul(_sv0).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float s) {
        for (int _li = 0; _li < 3; _li++) {
            FloatVector.broadcast(SIMD_SPECIES, s).withLane(3, 1.0f).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset + _li * 4)).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY, float pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _t0 = 1.0f - s;
            float _t1 = pivotX * _t0;
            float _t2 = pivotY * _t0;
            float _t3 = pivotZ * _t0;
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.broadcast(SIMD_SPECIES, s).mul(FloatVector.fromArray(SIMD_SPECIES, src, _lo0)).withLane(3, java.lang.Math.fma(src[_lo0], _t1, java.lang.Math.fma(src[_lo0 + 1], _t2, java.lang.Math.fma(src[_lo0 + 2], _t3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        } else {
            float _t0 = 1.0f - s;
            float _t1 = pivotX * _t0;
            float _t2 = pivotY * _t0;
            float _t3 = pivotZ * _t0;
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.broadcast(SIMD_SPECIES, s).mul(FloatVector.fromArray(SIMD_SPECIES, src, _lo0)).withLane(3, src[_lo0] * _t1 + (src[_lo0 + 1] * _t2 + (src[_lo0 + 2] * _t3 + src[_lo0 + 3]))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        }
    }

    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _t0 = 1.0f - s;
            float _t1 = pivot[pivotOffset] * _t0;
            float _t2 = pivot[pivotOffset + 1] * _t0;
            float _t3 = pivot[pivotOffset + 2] * _t0;
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.broadcast(SIMD_SPECIES, s).mul(FloatVector.fromArray(SIMD_SPECIES, src, _lo0)).withLane(3, java.lang.Math.fma(src[_lo0], _t1, java.lang.Math.fma(src[_lo0 + 1], _t2, java.lang.Math.fma(src[_lo0 + 2], _t3, src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        } else {
            float _t0 = 1.0f - s;
            float _t1 = pivot[pivotOffset] * _t0;
            float _t2 = pivot[pivotOffset + 1] * _t0;
            float _t3 = pivot[pivotOffset + 2] * _t0;
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.broadcast(SIMD_SPECIES, s).mul(FloatVector.fromArray(SIMD_SPECIES, src, _lo0)).withLane(3, src[_lo0] * _t1 + (src[_lo0 + 1] * _t2 + (src[_lo0 + 2] * _t3 + src[_lo0 + 3]))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        }
    }

    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, sZ, pivotX, pivotY, pivotZ);
    }

    public static float[] scaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        float _t3 = pivotX * (1.0f - sX);
        float _t4 = pivotY * (1.0f - sY);
        float _t5 = pivotZ * (1.0f - sZ);
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, sX).withLane(1, sY).withLane(2, sZ);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.fma(FloatVector.fromArray(SIMD_SPECIES, src, _lo0), FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, java.lang.Math.fma(src[_lo0], _t3, java.lang.Math.fma(src[_lo0 + 1], _t4, java.lang.Math.fma(src[_lo0 + 2], _t5, src[_lo0 + 3]))))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float sZ, float pivotX, float pivotY, float pivotZ) {
        float _t3 = pivotX * (1.0f - sX);
        float _t4 = pivotY * (1.0f - sY);
        float _t5 = pivotZ * (1.0f - sZ);
        var _sv0 = FloatVector.zero(SIMD_SPECIES).withLane(0, sX).withLane(1, sY).withLane(2, sZ);
        for (int _li = 0; _li < 3; _li++) {
            int _lo0 = srcOffset + _li * 4;
            _sv0.mul(FloatVector.fromArray(SIMD_SPECIES, src, _lo0)).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, src[_lo0] * _t3 + (src[_lo0 + 1] * _t4 + (src[_lo0 + 2] * _t5 + src[_lo0 + 3])))).intoArray(dest, destOffset + _li * 4);
        }
        return dest;
    }

    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        if (SimdSupport.USE_FMA) return scaleAround_fma(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return scaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    public static float[] scaleAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _sz = s[sOffset + 2];
        float _t3 = pivot[pivotOffset] * (1.0f - _sx);
        float _t4 = pivot[pivotOffset + 1] * (1.0f - _sy);
        float _t5 = pivot[pivotOffset + 2] * (1.0f - _sz);
        ortho_no_lh_fma_sd5bb77af_v(dest, destOffset, src, srcOffset, _sx, _sy, _sz, java.lang.Math.fma(src[srcOffset], _t3, java.lang.Math.fma(src[srcOffset + 1], _t4, java.lang.Math.fma(src[srcOffset + 2], _t5, src[srcOffset + 3]))), java.lang.Math.fma(src[srcOffset + 4], _t3, java.lang.Math.fma(src[srcOffset + 5], _t4, java.lang.Math.fma(src[srcOffset + 6], _t5, src[srcOffset + 7]))), java.lang.Math.fma(src[srcOffset + 8], _t3, java.lang.Math.fma(src[srcOffset + 9], _t4, java.lang.Math.fma(src[srcOffset + 10], _t5, src[srcOffset + 11]))));
        return dest;
    }

    public static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _sz = s[sOffset + 2];
        float _t3 = pivot[pivotOffset] * (1.0f - _sx);
        float _t4 = pivot[pivotOffset + 1] * (1.0f - _sy);
        float _t5 = pivot[pivotOffset + 2] * (1.0f - _sz);
        ortho_no_lh_mulAdd_s8087d450_v(dest, destOffset, src, srcOffset, _sx, _sy, _sz, src[srcOffset] * _t3 + (src[srcOffset + 1] * _t4 + (src[srcOffset + 2] * _t5 + src[srcOffset + 3])), src[srcOffset + 4] * _t3 + (src[srcOffset + 5] * _t4 + (src[srcOffset + 6] * _t5 + src[srcOffset + 7])), src[srcOffset + 8] * _t3 + (src[srcOffset + 9] * _t4 + (src[srcOffset + 10] * _t5 + src[srcOffset + 11])));
        return dest;
    }

    public static float[] translate(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY, float vZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.fromArray(SIMD_SPECIES, src, _lo0).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, java.lang.Math.fma(src[_lo0], vX, java.lang.Math.fma(src[_lo0 + 1], vY, src[_lo0 + 2] * vZ)))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        } else {
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.fromArray(SIMD_SPECIES, src, _lo0).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, src[_lo0] * vX + (src[_lo0 + 1] * vY + src[_lo0 + 2] * vZ))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        }
    }

    public static float[] translate(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _vz = v[vOffset + 2];
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.fromArray(SIMD_SPECIES, src, _lo0).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, java.lang.Math.fma(src[_lo0], _vx, java.lang.Math.fma(src[_lo0 + 1], _vy, src[_lo0 + 2] * _vz)))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        } else {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _vz = v[vOffset + 2];
            for (int _li = 0; _li < 3; _li++) {
                int _lo0 = srcOffset + _li * 4;
                FloatVector.fromArray(SIMD_SPECIES, src, _lo0).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, src[_lo0] * _vx + (src[_lo0 + 1] * _vy + src[_lo0 + 2] * _vz))).intoArray(dest, destOffset + _li * 4);
            }
            return dest;
        }
    }

    public static float[] withLookAtUp(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ) {
        if (SimdSupport.USE_FMA) return withLookAtUp_fma(dest, destOffset, src, srcOffset, upX, upY, upZ);
        return withLookAtUp_mulAdd(dest, destOffset, src, srcOffset, upX, upY, upZ);
    }

    public static float[] withLookAtUp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ) {
        float _t6 = java.lang.Math.fma(src[srcOffset + 2], upZ, java.lang.Math.fma(src[srcOffset], upX, src[srcOffset + 1] * upY));
        float _t7 = java.lang.Math.fma(src[srcOffset + 6], upZ, java.lang.Math.fma(src[srcOffset + 4], upX, src[srcOffset + 5] * upY));
        float _t8 = java.lang.Math.fma(src[srcOffset + 10], upZ, java.lang.Math.fma(src[srcOffset + 8], upX, src[srcOffset + 9] * upY));
        float _t10 = java.lang.Math.fma(_t6, _t6, _t7 * _t7);
        float _t11 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t16, _t17;
        if (_t10 > java.lang.Math.fma(_t8, _t8, _t10) * 1.4551915E-11f) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0f;
            _t17 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t16);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t17))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t17), _sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ) {
        float _t6 = src[srcOffset + 2] * upZ + (src[srcOffset] * upX + src[srcOffset + 1] * upY);
        float _t7 = src[srcOffset + 6] * upZ + (src[srcOffset + 4] * upX + src[srcOffset + 5] * upY);
        float _t8 = src[srcOffset + 10] * upZ + (src[srcOffset + 8] * upX + src[srcOffset + 9] * upY);
        float _t10 = _t6 * _t6 + _t7 * _t7;
        float _t11 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t16, _t17;
        if (_t10 > (_t8 * _t8 + _t10) * 1.4551915E-11f) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0f;
            _t17 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t16);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t17))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t17)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset) {
        if (SimdSupport.USE_FMA) return withLookAtUp_fma(dest, destOffset, src, srcOffset, up, upOffset);
        return withLookAtUp_mulAdd(dest, destOffset, src, srcOffset, up, upOffset);
    }

    public static float[] withLookAtUp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset) {
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _t6 = java.lang.Math.fma(src[srcOffset + 2], _upz, java.lang.Math.fma(src[srcOffset], _upx, src[srcOffset + 1] * _upy));
        float _t7 = java.lang.Math.fma(src[srcOffset + 6], _upz, java.lang.Math.fma(src[srcOffset + 4], _upx, src[srcOffset + 5] * _upy));
        float _t8 = java.lang.Math.fma(src[srcOffset + 10], _upz, java.lang.Math.fma(src[srcOffset + 8], _upx, src[srcOffset + 9] * _upy));
        float _t10 = java.lang.Math.fma(_t6, _t6, _t7 * _t7);
        float _t11 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t16, _t17;
        if (_t10 > java.lang.Math.fma(_t8, _t8, _t10) * 1.4551915E-11f) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0f;
            _t17 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t16);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t17))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t17), _sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset) {
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _t6 = src[srcOffset + 2] * _upz + (src[srcOffset] * _upx + src[srcOffset + 1] * _upy);
        float _t7 = src[srcOffset + 6] * _upz + (src[srcOffset + 4] * _upx + src[srcOffset + 5] * _upy);
        float _t8 = src[srcOffset + 10] * _upz + (src[srcOffset + 8] * _upx + src[srcOffset + 9] * _upy);
        float _t10 = _t6 * _t6 + _t7 * _t7;
        float _t11 = 1.0f / (float) java.lang.Math.sqrt(_t10);
        float _t16, _t17;
        if (_t10 > (_t8 * _t8 + _t10) * 1.4551915E-11f) {
            _t16 = _t7 * _t11;
            _t17 = _t6 * _t11;
        } else {
            _t16 = 1.0f;
            _t17 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t16);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t17))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t17)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ, float epsilon) {
        if (SimdSupport.USE_FMA) return withLookAtUp_fma(dest, destOffset, src, srcOffset, upX, upY, upZ, epsilon);
        return withLookAtUp_mulAdd(dest, destOffset, src, srcOffset, upX, upY, upZ, epsilon);
    }

    public static float[] withLookAtUp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(src[srcOffset + 2], upZ, java.lang.Math.fma(src[srcOffset], upX, src[srcOffset + 1] * upY));
        float _t8 = java.lang.Math.fma(src[srcOffset + 6], upZ, java.lang.Math.fma(src[srcOffset + 4], upX, src[srcOffset + 5] * upY));
        float _t9 = java.lang.Math.fma(src[srcOffset + 10], upZ, java.lang.Math.fma(src[srcOffset + 8], upX, src[srcOffset + 9] * upY));
        float _t11 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t11);
        float _t17, _t18;
        if (_t11 > java.lang.Math.fma(_t9, _t9, _t11) * Math.max(epsilon, 2.2737368E-13f)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0f;
            _t18 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t17);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t18))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t18), _sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float upX, float upY, float upZ, float epsilon) {
        float _t7 = src[srcOffset + 2] * upZ + (src[srcOffset] * upX + src[srcOffset + 1] * upY);
        float _t8 = src[srcOffset + 6] * upZ + (src[srcOffset + 4] * upX + src[srcOffset + 5] * upY);
        float _t9 = src[srcOffset + 10] * upZ + (src[srcOffset + 8] * upX + src[srcOffset + 9] * upY);
        float _t11 = _t7 * _t7 + _t8 * _t8;
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t11);
        float _t17, _t18;
        if (_t11 > (_t9 * _t9 + _t11) * Math.max(epsilon, 2.2737368E-13f)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0f;
            _t18 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t17);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t18))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset, float epsilon) {
        if (SimdSupport.USE_FMA) return withLookAtUp_fma(dest, destOffset, src, srcOffset, up, upOffset, epsilon);
        return withLookAtUp_mulAdd(dest, destOffset, src, srcOffset, up, upOffset, epsilon);
    }

    public static float[] withLookAtUp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset, float epsilon) {
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _t7 = java.lang.Math.fma(src[srcOffset + 2], _upz, java.lang.Math.fma(src[srcOffset], _upx, src[srcOffset + 1] * _upy));
        float _t8 = java.lang.Math.fma(src[srcOffset + 6], _upz, java.lang.Math.fma(src[srcOffset + 4], _upx, src[srcOffset + 5] * _upy));
        float _t9 = java.lang.Math.fma(src[srcOffset + 10], _upz, java.lang.Math.fma(src[srcOffset + 8], _upx, src[srcOffset + 9] * _upy));
        float _t11 = java.lang.Math.fma(_t7, _t7, _t8 * _t8);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t11);
        float _t17, _t18;
        if (_t11 > java.lang.Math.fma(_t9, _t9, _t11) * Math.max(epsilon, 2.2737368E-13f)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0f;
            _t18 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t17);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.fma(_sv1, _sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t18))).intoArray(dest, destOffset);
        _sv0.fma(FloatVector.broadcast(_SIMD_SPECIES, _t18), _sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] withLookAtUp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] up, int upOffset, float epsilon) {
        float _upz = up[upOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _t7 = src[srcOffset + 2] * _upz + (src[srcOffset] * _upx + src[srcOffset + 1] * _upy);
        float _t8 = src[srcOffset + 6] * _upz + (src[srcOffset + 4] * _upx + src[srcOffset + 5] * _upy);
        float _t9 = src[srcOffset + 10] * _upz + (src[srcOffset + 8] * _upx + src[srcOffset + 9] * _upy);
        float _t11 = _t7 * _t7 + _t8 * _t8;
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t11);
        float _t17, _t18;
        if (_t11 > (_t9 * _t9 + _t11) * Math.max(epsilon, 2.2737368E-13f)) {
            _t17 = _t8 * _t12;
            _t18 = _t7 * _t12;
        } else {
            _t17 = 1.0f;
            _t18 = 0.0f;
        }
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset);
        var _sv1 = FloatVector.broadcast(_SIMD_SPECIES, _t17);
        var _sv2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 4);
        var _c2 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset + 8);
        _sv0.mul(_sv1).add(_sv2.mul(FloatVector.broadcast(_SIMD_SPECIES, -_t18))).intoArray(dest, destOffset);
        _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, _t18)).add(_sv2.mul(_sv1)).intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        return dest;
    }

    public static float[] transformPosition_vecArr(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return transformPosition_vecArr_fma(dest, destOffset, matrix, matrixOffset, points, pointsOffset, count);
        return transformPosition_vecArr_mulAdd(dest, destOffset, matrix, matrixOffset, points, pointsOffset, count);
    }

    /** {@code transformPosition_vecArr} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] transformPosition_vecArr_fma(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        float _m00 = matrix[matrixOffset];
        float _m01 = matrix[matrixOffset + 1];
        float _m02 = matrix[matrixOffset + 2];
        float _m03 = matrix[matrixOffset + 3];
        float _m10 = matrix[matrixOffset + 4];
        float _m11 = matrix[matrixOffset + 5];
        float _m12 = matrix[matrixOffset + 6];
        float _m13 = matrix[matrixOffset + 7];
        float _m20 = matrix[matrixOffset + 8];
        float _m21 = matrix[matrixOffset + 9];
        float _m22 = matrix[matrixOffset + 10];
        float _m23 = matrix[matrixOffset + 11];
        var _sp = FloatVector.SPECIES_128;
        var _c0 = FloatVector.zero(_sp).withLane(0, _m00).withLane(1, _m10).withLane(2, _m20);
        var _c1 = FloatVector.zero(_sp).withLane(0, _m01).withLane(1, _m11).withLane(2, _m21);
        var _c2 = FloatVector.zero(_sp).withLane(0, _m02).withLane(1, _m12).withLane(2, _m22);
        var _c3 = FloatVector.zero(_sp).withLane(0, _m03).withLane(1, _m13).withLane(2, _m23);
        float px = points[pointsOffset], py = points[pointsOffset + 1], pz = points[pointsOffset + 2];
        int _i = 0;
        for (; _i < count - 1; _i++) {
            var _v = FloatVector.broadcast(_sp, px).fma(_c0, FloatVector.broadcast(_sp, py).fma(_c1, FloatVector.broadcast(_sp, pz).fma(_c2, _c3)));
            int _pn = pointsOffset + (_i + 1) * 3;
            px = points[_pn];
            py = points[_pn + 1];
            pz = points[_pn + 2];
            _v.intoArray(dest, destOffset + _i * 3);
        }
        int _do = destOffset + _i * 3;
        dest[_do] = java.lang.Math.fma(_m00, px, java.lang.Math.fma(_m01, py, java.lang.Math.fma(_m02, pz, _m03)));
        dest[_do + 1] = java.lang.Math.fma(_m10, px, java.lang.Math.fma(_m11, py, java.lang.Math.fma(_m12, pz, _m13)));
        dest[_do + 2] = java.lang.Math.fma(_m20, px, java.lang.Math.fma(_m21, py, java.lang.Math.fma(_m22, pz, _m23)));
        return dest;
    }

    /** {@code transformPosition_vecArr} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] transformPosition_vecArr_mulAdd(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        float _m00 = matrix[matrixOffset];
        float _m01 = matrix[matrixOffset + 1];
        float _m02 = matrix[matrixOffset + 2];
        float _m03 = matrix[matrixOffset + 3];
        float _m10 = matrix[matrixOffset + 4];
        float _m11 = matrix[matrixOffset + 5];
        float _m12 = matrix[matrixOffset + 6];
        float _m13 = matrix[matrixOffset + 7];
        float _m20 = matrix[matrixOffset + 8];
        float _m21 = matrix[matrixOffset + 9];
        float _m22 = matrix[matrixOffset + 10];
        float _m23 = matrix[matrixOffset + 11];
        var _sp = FloatVector.SPECIES_128;
        var _c0 = FloatVector.zero(_sp).withLane(0, _m00).withLane(1, _m10).withLane(2, _m20);
        var _c1 = FloatVector.zero(_sp).withLane(0, _m01).withLane(1, _m11).withLane(2, _m21);
        var _c2 = FloatVector.zero(_sp).withLane(0, _m02).withLane(1, _m12).withLane(2, _m22);
        var _c3 = FloatVector.zero(_sp).withLane(0, _m03).withLane(1, _m13).withLane(2, _m23);
        float px = points[pointsOffset], py = points[pointsOffset + 1], pz = points[pointsOffset + 2];
        int _i = 0;
        for (; _i < count - 1; _i++) {
            var _v = FloatVector.broadcast(_sp, px).fma(_c0, FloatVector.broadcast(_sp, py).fma(_c1, FloatVector.broadcast(_sp, pz).fma(_c2, _c3)));
            int _pn = pointsOffset + (_i + 1) * 3;
            px = points[_pn];
            py = points[_pn + 1];
            pz = points[_pn + 2];
            _v.intoArray(dest, destOffset + _i * 3);
        }
        int _do = destOffset + _i * 3;
        dest[_do] = _m00 * px + (_m01 * py + (_m02 * pz + _m03));
        dest[_do + 1] = _m10 * px + (_m11 * py + (_m12 * pz + _m13));
        dest[_do + 2] = _m20 * px + (_m21 * py + (_m22 * pz + _m23));
        return dest;
    }

    public static float[] transformDirection_vecArr(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return transformDirection_vecArr_fma(dest, destOffset, matrix, matrixOffset, points, pointsOffset, count);
        return transformDirection_vecArr_mulAdd(dest, destOffset, matrix, matrixOffset, points, pointsOffset, count);
    }

    /** {@code transformDirection_vecArr} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] transformDirection_vecArr_fma(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        transformDirection_vecArr_fma_vba915529(dest, destOffset, points, pointsOffset, count, matrix[matrixOffset], matrix[matrixOffset + 1], matrix[matrixOffset + 2], matrix[matrixOffset + 4], matrix[matrixOffset + 5], matrix[matrixOffset + 6], matrix[matrixOffset + 8], matrix[matrixOffset + 9], matrix[matrixOffset + 10]);
        return dest;
    }

    private static void transformDirection_vecArr_fma_vba915529(float[] dest, int destOffset, float[] points, int pointsOffset, int count, float _m00, float _m01, float _m02, float _m10, float _m11, float _m12, float _m20, float _m21, float _m22) {
        var _sp = FloatVector.SPECIES_128;
        var _c0 = FloatVector.zero(_sp).withLane(0, _m00).withLane(1, _m10).withLane(2, _m20);
        var _c1 = FloatVector.zero(_sp).withLane(0, _m01).withLane(1, _m11).withLane(2, _m21);
        var _c2 = FloatVector.zero(_sp).withLane(0, _m02).withLane(1, _m12).withLane(2, _m22);
        float px = points[pointsOffset], py = points[pointsOffset + 1], pz = points[pointsOffset + 2];
        int _i = 0;
        for (; _i < count - 1; _i++) {
            var _v = FloatVector.broadcast(_sp, pz).fma(_c2, FloatVector.broadcast(_sp, px).fma(_c0, FloatVector.broadcast(_sp, py).mul(_c1)));
            int _pn = pointsOffset + (_i + 1) * 3;
            px = points[_pn];
            py = points[_pn + 1];
            pz = points[_pn + 2];
            _v.intoArray(dest, destOffset + _i * 3);
        }
        int _do = destOffset + _i * 3;
        dest[_do] = java.lang.Math.fma(_m02, pz, java.lang.Math.fma(_m00, px, _m01 * py));
        dest[_do + 1] = java.lang.Math.fma(_m12, pz, java.lang.Math.fma(_m10, px, _m11 * py));
        dest[_do + 2] = java.lang.Math.fma(_m22, pz, java.lang.Math.fma(_m20, px, _m21 * py));
    }

    /** {@code transformDirection_vecArr} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] transformDirection_vecArr_mulAdd(float[] dest, int destOffset, float[] matrix, int matrixOffset, float[] points, int pointsOffset, int count) {
        transformDirection_vecArr_mulAdd_v2929cb7c(dest, destOffset, points, pointsOffset, count, matrix[matrixOffset], matrix[matrixOffset + 1], matrix[matrixOffset + 2], matrix[matrixOffset + 4], matrix[matrixOffset + 5], matrix[matrixOffset + 6], matrix[matrixOffset + 8], matrix[matrixOffset + 9], matrix[matrixOffset + 10]);
        return dest;
    }

    private static void transformDirection_vecArr_mulAdd_v2929cb7c(float[] dest, int destOffset, float[] points, int pointsOffset, int count, float _m00, float _m01, float _m02, float _m10, float _m11, float _m12, float _m20, float _m21, float _m22) {
        var _sp = FloatVector.SPECIES_128;
        var _c0 = FloatVector.zero(_sp).withLane(0, _m00).withLane(1, _m10).withLane(2, _m20);
        var _c1 = FloatVector.zero(_sp).withLane(0, _m01).withLane(1, _m11).withLane(2, _m21);
        var _c2 = FloatVector.zero(_sp).withLane(0, _m02).withLane(1, _m12).withLane(2, _m22);
        float px = points[pointsOffset], py = points[pointsOffset + 1], pz = points[pointsOffset + 2];
        int _i = 0;
        for (; _i < count - 1; _i++) {
            var _v = FloatVector.broadcast(_sp, pz).fma(_c2, FloatVector.broadcast(_sp, px).fma(_c0, FloatVector.broadcast(_sp, py).mul(_c1)));
            int _pn = pointsOffset + (_i + 1) * 3;
            px = points[_pn];
            py = points[_pn + 1];
            pz = points[_pn + 2];
            _v.intoArray(dest, destOffset + _i * 3);
        }
        int _do = destOffset + _i * 3;
        dest[_do] = _m02 * pz + (_m00 * px + _m01 * py);
        dest[_do + 1] = _m12 * pz + (_m10 * px + _m11 * py);
        dest[_do + 2] = _m22 * pz + (_m20 * px + _m21 * py);
    }

    public static float[] lerpComposeTRSMul_fma(float[] dest, int destOffset, float[] t1, int t1Offset, float[] t2, int t2Offset, float[] q1, int q1Offset, float[] q2, int q2Offset, float[] s1, int s1Offset, float[] s2, int s2Offset, float[] m, int mOffset, float alpha, int count) {
        var _sp = FloatVector.SPECIES_128;
        float _wa = 1.0f - alpha;
        for (int _i = 0; _i < count; _i++) {
            int _t1o = t1Offset + _i * 3;
            int _t2o = t2Offset + _i * 3;
            int _q1o = q1Offset + _i * 4;
            int _q2o = q2Offset + _i * 4;
            int _s1o = s1Offset + _i * 3;
            int _s2o = s2Offset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            float _ax = t1[_t1o], _ay = t1[_t1o + 1], _az = t1[_t1o + 2];
            float _tx = java.lang.Math.fma(alpha, t2[_t2o] - _ax, _ax);
            float _ty = java.lang.Math.fma(alpha, t2[_t2o + 1] - _ay, _ay);
            float _tz = java.lang.Math.fma(alpha, t2[_t2o + 2] - _az, _az);
            float _bx = s1[_s1o], _by = s1[_s1o + 1], _bz = s1[_s1o + 2];
            float _sx = java.lang.Math.fma(alpha, s2[_s2o] - _bx, _bx);
            float _sy = java.lang.Math.fma(alpha, s2[_s2o + 1] - _by, _by);
            float _sz = java.lang.Math.fma(alpha, s2[_s2o + 2] - _bz, _bz);
            float _ux = q1[_q1o], _uy = q1[_q1o + 1], _uz = q1[_q1o + 2], _uw = q1[_q1o + 3];
            float _vx = q2[_q2o], _vy = q2[_q2o + 1], _vz = q2[_q2o + 2], _vw = q2[_q2o + 3];
            float _dot = java.lang.Math.fma(_uw, _vw, java.lang.Math.fma(_uz, _vz, java.lang.Math.fma(_ux, _vx, _uy * _vy)));
            float _wb = _dot < 0.0f ? -alpha : alpha;
            float _qx = java.lang.Math.fma(_vx, _wb, _ux * _wa);
            float _qy = java.lang.Math.fma(_vy, _wb, _uy * _wa);
            float _qz = java.lang.Math.fma(_vz, _wb, _uz * _wa);
            float _qw = java.lang.Math.fma(_vw, _wb, _uw * _wa);
            float _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            float _xxyy = java.lang.Math.fma(_qx, _qx, _yy);
            float _len2 = _xxyy + java.lang.Math.fma(_qw, _qw, _zz) + 1.0E-30f;
            float _k = 2.0f / _len2;
            float _sx2 = _sx * _k, _sy2 = _sy * _k, _sz2 = _sz * _k;
            float _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
            float _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
            float _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-_xxyy, _sz2, _sz);
            var _r0 = FloatVector.fromArray(_sp, m, _mo);
            var _r1 = FloatVector.fromArray(_sp, m, _mo + 4);
            var _r2 = FloatVector.fromArray(_sp, m, _mo + 8);
            _r2.fma(FloatVector.broadcast(_sp, _t02), _r1.fma(FloatVector.broadcast(_sp, _t01), _r0.fma(FloatVector.broadcast(_sp, _t00), FloatVector.zero(_sp).withLane(3, _tx)))).intoArray(dest, _do);
            _r2.fma(FloatVector.broadcast(_sp, _t12), _r1.fma(FloatVector.broadcast(_sp, _t11), _r0.fma(FloatVector.broadcast(_sp, _t10), FloatVector.zero(_sp).withLane(3, _ty)))).intoArray(dest, _do + 4);
            _r2.fma(FloatVector.broadcast(_sp, _t22), _r1.fma(FloatVector.broadcast(_sp, _t21), _r0.fma(FloatVector.broadcast(_sp, _t20), FloatVector.zero(_sp).withLane(3, _tz)))).intoArray(dest, _do + 8);
        }
        return dest;
    }

    public static float[] composeTRSMul_fma(float[] dest, int destOffset, float[] translation, int translationOffset, float[] rotation, int rotationOffset, float[] scale, int scaleOffset, float[] m, int mOffset, int count) {
        var _sp = FloatVector.SPECIES_128;
        for (int _i = 0; _i < count; _i++) {
            int _translationo = translationOffset + _i * 3;
            int _rotationo = rotationOffset + _i * 4;
            int _scaleo = scaleOffset + _i * 3;
            int _mo = mOffset + _i * 12;
            int _do = destOffset + _i * 12;
            float _tx = translation[_translationo], _ty = translation[_translationo + 1], _tz = translation[_translationo + 2];
            float _sx = scale[_scaleo], _sy = scale[_scaleo + 1], _sz = scale[_scaleo + 2];
            float _qx = rotation[_rotationo], _qy = rotation[_rotationo + 1], _qz = rotation[_rotationo + 2], _qw = rotation[_rotationo + 3];
            float _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
            float _sx2 = _sx + _sx, _sy2 = _sy + _sy, _sz2 = _sz + _sz;
            float _t00 = java.lang.Math.fma(-java.lang.Math.fma(_qy, _qy, _zz), _sx2, _sx), _t01 = java.lang.Math.fma(_qx, _qy, -_zw) * _sy2, _t02 = java.lang.Math.fma(_qx, _qz, _yw) * _sz2;
            float _t10 = java.lang.Math.fma(_qx, _qy, _zw) * _sx2, _t11 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _zz), _sy2, _sy), _t12 = java.lang.Math.fma(_qy, _qz, -_xw) * _sz2;
            float _t20 = java.lang.Math.fma(_qx, _qz, -_yw) * _sx2, _t21 = java.lang.Math.fma(_qy, _qz, _xw) * _sy2, _t22 = java.lang.Math.fma(-java.lang.Math.fma(_qx, _qx, _yy), _sz2, _sz);
            var _r0 = FloatVector.fromArray(_sp, m, _mo);
            var _r1 = FloatVector.fromArray(_sp, m, _mo + 4);
            var _r2 = FloatVector.fromArray(_sp, m, _mo + 8);
            _r2.fma(FloatVector.broadcast(_sp, _t02), _r1.fma(FloatVector.broadcast(_sp, _t01), _r0.fma(FloatVector.broadcast(_sp, _t00), FloatVector.zero(_sp).withLane(3, _tx)))).intoArray(dest, _do);
            _r2.fma(FloatVector.broadcast(_sp, _t12), _r1.fma(FloatVector.broadcast(_sp, _t11), _r0.fma(FloatVector.broadcast(_sp, _t10), FloatVector.zero(_sp).withLane(3, _ty)))).intoArray(dest, _do + 4);
            _r2.fma(FloatVector.broadcast(_sp, _t22), _r1.fma(FloatVector.broadcast(_sp, _t21), _r0.fma(FloatVector.broadcast(_sp, _t20), FloatVector.zero(_sp).withLane(3, _tz)))).intoArray(dest, _do + 8);
        }
        return dest;
    }

    private static final VectorShuffle<Float> CTRSP_S0 = VectorShuffle.fromValues(SIMD_SPECIES, 0, 0, 0, 0);
    private static final VectorShuffle<Float> CTRSP_S1 = VectorShuffle.fromValues(SIMD_SPECIES, 1, 1, 1, 1);
    private static final VectorShuffle<Float> CTRSP_S2 = VectorShuffle.fromValues(SIMD_SPECIES, 2, 2, 2, 2);
    private static final VectorShuffle<Float> CTRSP_W0 = VectorShuffle.fromValues(SIMD_SPECIES, 3, 3, 3, 0);
    private static final VectorShuffle<Float> CTRSP_W1 = VectorShuffle.fromValues(SIMD_SPECIES, 3, 3, 3, 1);
    private static final VectorShuffle<Float> CTRSP_W2 = VectorShuffle.fromValues(SIMD_SPECIES, 3, 3, 3, 2);

    public static float[] composeTRSMulPadded_fma(float[] dest, int destOffset, float[] translation, int translationOffset, float[] rotation, int rotationOffset, float[] scale, int scaleOffset, float[] m, int mOffset) {
        float _qx = rotation[rotationOffset], _qy = rotation[rotationOffset + 1], _qz = rotation[rotationOffset + 2], _qw = rotation[rotationOffset + 3];
        float _yy = _qy * _qy, _zz = _qz * _qz, _xw = _qx * _qw, _yw = _qy * _qw, _zw = _qz * _qw;
        float _r00 = java.lang.Math.fma(-2.0f, java.lang.Math.fma(_qy, _qy, _zz), 1.0f), _r01 = 2.0f * java.lang.Math.fma(_qx, _qy, -_zw), _r02 = 2.0f * java.lang.Math.fma(_qx, _qz, _yw);
        float _r10 = 2.0f * java.lang.Math.fma(_qx, _qy, _zw), _r11 = java.lang.Math.fma(-2.0f, java.lang.Math.fma(_qx, _qx, _zz), 1.0f), _r12 = 2.0f * java.lang.Math.fma(_qy, _qz, -_xw);
        float _r20 = 2.0f * java.lang.Math.fma(_qx, _qz, -_yw), _r21 = 2.0f * java.lang.Math.fma(_qy, _qz, _xw), _r22 = java.lang.Math.fma(-2.0f, java.lang.Math.fma(_qx, _qx, _yy), 1.0f);
        composeTRSMulPadded_fma_v672c81d5(dest, destOffset, translation, translationOffset, scale, scaleOffset, m, mOffset, _r00, _r01, _r02, _r10, _r11, _r12, _r20, _r21, _r22);
        return dest;
    }

    private static void composeTRSMulPadded_fma_v672c81d5(float[] dest, int destOffset, float[] translation, int translationOffset, float[] scale, int scaleOffset, float[] m, int mOffset, float _r00, float _r01, float _r02, float _r10, float _r11, float _r12, float _r20, float _r21, float _r22) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv = FloatVector.fromArray(_SIMD_SPECIES, scale, scaleOffset);
        var _tv = FloatVector.fromArray(_SIMD_SPECIES, translation, translationOffset);
        var _m0 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset).mul(_sv.rearrange(CTRSP_S0));
        var _m1 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 4).mul(_sv.rearrange(CTRSP_S1));
        var _m2 = FloatVector.fromArray(_SIMD_SPECIES, m, mOffset + 8).mul(_sv.rearrange(CTRSP_S2));
        _m2.fma(FloatVector.broadcast(_SIMD_SPECIES, _r02), _m1.fma(FloatVector.broadcast(_SIMD_SPECIES, _r01), _m0.fma(FloatVector.broadcast(_SIMD_SPECIES, _r00), _tv.rearrange(CTRSP_W0)))).intoArray(dest, destOffset);
        _m2.fma(FloatVector.broadcast(_SIMD_SPECIES, _r12), _m1.fma(FloatVector.broadcast(_SIMD_SPECIES, _r11), _m0.fma(FloatVector.broadcast(_SIMD_SPECIES, _r10), _tv.rearrange(CTRSP_W1)))).intoArray(dest, destOffset + 4);
        _m2.fma(FloatVector.broadcast(_SIMD_SPECIES, _r22), _m1.fma(FloatVector.broadcast(_SIMD_SPECIES, _r21), _m0.fma(FloatVector.broadcast(_SIMD_SPECIES, _r20), _tv.rearrange(CTRSP_W2)))).intoArray(dest, destOffset + 8);
    }

    private static void copyArrArr(float[] dest, int destOffset, float[] src, int srcOffset, int n) {
        var _sp = FloatVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length())
            FloatVector.fromArray(_sp, src, srcOffset + _i).intoArray(dest, destOffset + _i);
        for (; _i <= n - 8; _i += 8)
            FloatVector.fromArray(FloatVector.SPECIES_256, src, srcOffset + _i).intoArray(dest, destOffset + _i);
        for (; _i <= n - 4; _i += 4)
            FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset + _i).intoArray(dest, destOffset + _i);
        for (; _i < n; _i++)
            dest[destOffset + _i] = src[srcOffset + _i];
    }

    private static void copyArrArr_one(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (PREFERRED_LANES >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, src, srcOffset).intoArray(dest, destOffset);
            FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset + 8).intoArray(dest, destOffset + 8);
        } else {
            FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset).intoArray(dest, destOffset);
            FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset + 4).intoArray(dest, destOffset + 4);
            FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset + 8).intoArray(dest, destOffset + 8);
        }
    }

    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset) {
        copyArrArr_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        copyArrArr(dest, destOffset, src, srcOffset, count * 12);
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 12) {
            float[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr_one(dest, destOffset, _srcArr, _srcOff);
        } else {
            for (int _i = 0; _i < 12; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (src.hasArray() && srcOffset >= 0 && (count > 178956970 ? -1 : count * 12) >= 0 && srcOffset <= src.limit() - (count > 178956970 ? -1 : count * 12)) {
            float[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr(dest, destOffset, _srcArr, _srcOff, count * 12);
        } else {
            for (int _i = 0; _i < count * 12; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 12) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr_one(_destArr, _destOff, src, srcOffset);
        } else {
            for (int _i = 0; _i < 12; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 178956970 ? -1 : count * 12) >= 0 && destOffset <= dest.limit() - (count > 178956970 ? -1 : count * 12)) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr(_destArr, _destOff, src, srcOffset, count * 12);
        } else {
            for (int _i = 0; _i < count * 12; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 12) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 12) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr_one(_destArr, _destOff, _srcArr, _srcOff);
            } else {
                for (int _i = 0; _i < 12; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 12) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < 12; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < 12; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 178956970 ? -1 : count * 12) >= 0 && destOffset <= dest.limit() - (count > 178956970 ? -1 : count * 12)) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && (count > 178956970 ? -1 : count * 12) >= 0 && srcOffset <= src.limit() - (count > 178956970 ? -1 : count * 12)) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr(_destArr, _destOff, _srcArr, _srcOff, count * 12);
            } else {
                for (int _i = 0; _i < count * 12; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && (count > 178956970 ? -1 : count * 12) >= 0 && srcOffset <= src.limit() - (count > 178956970 ? -1 : count * 12)) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < count * 12; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < count * 12; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
        return dest;
    }
}
