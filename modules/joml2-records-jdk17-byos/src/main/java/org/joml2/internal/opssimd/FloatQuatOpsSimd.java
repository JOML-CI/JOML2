// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.opssimd;

import jdk.incubator.vector.*;
import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;
import org.joml2.internal.kernels.*;
import org.joml2.internal.simd.*;

/**
 * Vector-API isolation cell for {@link FloatQuatOps}: every
 * {@code jdk.incubator.vector} reference of the Ops family lives in this class,
 * which is loaded and initialized only behind {@code SimdSupport.VECTOR_API}
 * guards - {@code FloatQuatOps} and its kernel siblings link
 * and run without the incubator module. Not public API.
 */
public final class FloatQuatOpsSimd {
    private FloatQuatOpsSimd() {}
    private static final VectorSpecies<Float> SIMD_SPECIES = FloatVector.SPECIES_128;
    private static final float[] DATA_0 = new float[] {0.0f, 0.0f, 0.0f, 1.0f};

    public static float[] invert(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t3_inv = 1.0f / java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, -_t3_inv).withLane(3, _t3_inv)).intoArray(dest, destOffset);
            return dest;
        } else {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t3_inv = 1.0f / (_selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy)));
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, -_t3_inv).withLane(3, _t3_inv)).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] add(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] add(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        FloatVector.fromArray(SIMD_SPECIES, other, otherOffset).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] mul(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        FloatVector.broadcast(SIMD_SPECIES, scalar).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] negate(float[] dest, int destOffset, float[] src, int srcOffset) {
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        return dest;
    }

    public static float[] sub(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).sub(FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] sub(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).sub(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] set(float[] dest, int destOffset, float[] v, int vOffset) {
        FloatVector.fromArray(SIMD_SPECIES, v, vOffset).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] toDualQuat(float[] dest, int destOffset, float[] src, int srcOffset) {
        var _vcp0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        _vcp0.intoArray(dest, destOffset);
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        return dest;
    }

    public static float[] getTwist(float[] dest, int destOffset, float[] src, int srcOffset, float axisX, float axisY, float axisZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfw = src[srcOffset + 3];
            float _t2 = java.lang.Math.fma(axisZ, src[srcOffset + 2], java.lang.Math.fma(axisX, src[srcOffset], axisY * src[srcOffset + 1]));
            float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _w0, _w1;
            if (_t4 > 1.0E-14f) {
                _w0 = _t2 * _t5;
                _w1 = _selfw * _t5;
            } else {
                _w0 = 0.0f;
                _w1 = 1.0f;
            }
            FloatVector.zero(SIMD_SPECIES).withLane(0, axisX).withLane(1, axisY).withLane(2, axisZ).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).withLane(3, _w1).intoArray(dest, destOffset);
            return dest;
        } else {
            float _selfw = src[srcOffset + 3];
            float _t2 = axisZ * src[srcOffset + 2] + (axisX * src[srcOffset] + axisY * src[srcOffset + 1]);
            float _t4 = _selfw * _selfw + _t2 * _t2;
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _w0, _w1;
            if (_t4 > 1.0E-14f) {
                _w0 = _t2 * _t5;
                _w1 = _selfw * _t5;
            } else {
                _w0 = 0.0f;
                _w1 = 1.0f;
            }
            FloatVector.zero(SIMD_SPECIES).withLane(0, axisX).withLane(1, axisY).withLane(2, axisZ).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).withLane(3, _w1).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] getTwist(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getTwist_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = java.lang.Math.fma(_axisz, src[srcOffset + 2], java.lang.Math.fma(_axisx, src[srcOffset], _axisy * src[srcOffset + 1]));
        float _t4 = java.lang.Math.fma(_selfw, _selfw, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _w0, _w1;
        if (_t4 > 1.0E-14f) {
            _w0 = _t2 * _t5;
            _w1 = _selfw * _t5;
        } else {
            _w0 = 0.0f;
            _w1 = 1.0f;
        }
        FloatVector.zero(SIMD_SPECIES).withLane(0, _axisx).withLane(1, _axisy).withLane(2, _axisz).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).withLane(3, _w1).intoArray(dest, destOffset);
        return dest;
    }

    /** {@code getTwist} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getTwist_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset) {
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t2 = _axisz * src[srcOffset + 2] + (_axisx * src[srcOffset] + _axisy * src[srcOffset + 1]);
        float _t4 = _selfw * _selfw + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _w0, _w1;
        if (_t4 > 1.0E-14f) {
            _w0 = _t2 * _t5;
            _w1 = _selfw * _t5;
        } else {
            _w0 = 0.0f;
            _w1 = 1.0f;
        }
        FloatVector.zero(SIMD_SPECIES).withLane(0, _axisx).withLane(1, _axisy).withLane(2, _axisz).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).withLane(3, _w1).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeIdentity(float[] dest, int destOffset) {
        FloatVector.fromArray(FloatVector.SPECIES_128, DATA_0, 0).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeZero(float[] dest, int destOffset) {
        FloatVector.broadcast(SIMD_SPECIES, 0.0f).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] lerp(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
    }

    public static float[] lerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        var _sv0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        FloatVector.broadcast(SIMD_SPECIES, t).fma(FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0), _sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] lerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        var _sv0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        FloatVector.broadcast(SIMD_SPECIES, t).mul(FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0)).add(_sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] lerp(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static float[] lerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        var _sv0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        FloatVector.broadcast(SIMD_SPECIES, t).fma(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0), _sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] lerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        var _sv0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        FloatVector.broadcast(SIMD_SPECIES, t).mul(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0)).add(_sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] nlerp(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (SimdSupport.USE_FMA) return nlerp_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return nlerp_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static float[] nlerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, alpha).fma(FloatVector.fromArray(_SIMD_SPECIES, target, targetOffset), FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f - alpha)));
        FloatVector _t12_v = _sv0.mul(_sv0);
        float _t12 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t12_v)
            : _t12_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t12 != 0.0f ? _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f / (float) java.lang.Math.sqrt(_t12))) : FloatVector.broadcast(_SIMD_SPECIES, 0.0f)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] nlerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, alpha).mul(FloatVector.fromArray(_SIMD_SPECIES, target, targetOffset)).add(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f - alpha)));
        FloatVector _t12_v = _sv0.mul(_sv0);
        float _t12 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t12_v)
            : _t12_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t12 != 0.0f ? _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f / (float) java.lang.Math.sqrt(_t12))) : FloatVector.broadcast(_SIMD_SPECIES, 0.0f)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] nlerpShortest(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (SimdSupport.USE_FMA) return nlerpShortest_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return nlerpShortest_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static float[] nlerpShortest_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).fma(FloatVector.broadcast(_SIMD_SPECIES, 1.0f - alpha), FloatVector.fromArray(_SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(src[srcOffset + 3], target[targetOffset + 3], java.lang.Math.fma(src[srcOffset + 2], target[targetOffset + 2], java.lang.Math.fma(src[srcOffset], target[targetOffset], src[srcOffset + 1] * target[targetOffset + 1]))) < 0.0f ? -alpha : alpha)));
        FloatVector _t17_v = _sv0.mul(_sv0);
        float _t17 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t17_v)
            : _t17_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t17 != 0.0f ? _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f / (float) java.lang.Math.sqrt(_t17))) : FloatVector.broadcast(_SIMD_SPECIES, 0.0f)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] nlerpShortest_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f - alpha)).add(FloatVector.fromArray(_SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, src[srcOffset + 3] * target[targetOffset + 3] + (src[srcOffset + 2] * target[targetOffset + 2] + (src[srcOffset] * target[targetOffset] + src[srcOffset + 1] * target[targetOffset + 1])) < 0.0f ? -alpha : alpha)));
        FloatVector _t17_v = _sv0.mul(_sv0);
        float _t17 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t17_v)
            : _t17_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t17 != 0.0f ? _sv0.mul(FloatVector.broadcast(_SIMD_SPECIES, 1.0f / (float) java.lang.Math.sqrt(_t17))) : FloatVector.broadcast(_SIMD_SPECIES, 0.0f)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (SimdSupport.USE_FMA) return slerp_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return slerp_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    public static float[] slerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t2 = src[srcOffset + 3] + targetW;
        float _t3 = src[srcOffset + 2] + targetZ;
        float _t4 = src[srcOffset] + targetX;
        float _t5 = src[srcOffset + 1] + targetY;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct1 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct1 > 2.0E-6f && _ct1 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct1;
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
        float _w0, _w1;
        if (alpha < 0.5f) {
            _w0 = _t24;
            _w1 = _t22;
        } else {
            _w0 = _t22;
            _w1 = _t24;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(FloatVector.broadcast(SIMD_SPECIES, _w0), FloatVector.zero(SIMD_SPECIES).withLane(0, targetX).withLane(1, targetY).withLane(2, targetZ).withLane(3, targetW).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t2 = src[srcOffset + 3] + targetW;
        float _t3 = src[srcOffset + 2] + targetZ;
        float _t4 = src[srcOffset] + targetX;
        float _t5 = src[srcOffset + 1] + targetY;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct3 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct3 > 2.0E-6f && _ct3 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct3;
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
        float _w0, _w1;
        if (alpha < 0.5f) {
            _w0 = _t24;
            _w1 = _t22;
        } else {
            _w0 = _t22;
            _w1 = _t24;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).add(FloatVector.zero(SIMD_SPECIES).withLane(0, targetX).withLane(1, targetY).withLane(2, targetZ).withLane(3, targetW).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (SimdSupport.USE_FMA) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, targetX, targetY, targetZ, targetW, alpha);
    }

    public static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t1 = src[srcOffset + 3] + targetW;
        float _t2 = src[srcOffset + 2] + targetZ;
        float _t3 = src[srcOffset] + targetX;
        float _t4 = src[srcOffset + 1] + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        float _w0, _w1;
        if (_t11 > 4.0f - _t11) {
            _w0 = 1.0f - alpha;
            _w1 = alpha;
        } else {
            _w0 = _t5;
            _w1 = 1.0f - _t5;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(FloatVector.broadcast(SIMD_SPECIES, _w0), FloatVector.zero(SIMD_SPECIES).withLane(0, targetX).withLane(1, targetY).withLane(2, targetZ).withLane(3, targetW).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t1 = src[srcOffset + 3] + targetW;
        float _t2 = src[srcOffset + 2] + targetZ;
        float _t3 = src[srcOffset] + targetX;
        float _t4 = src[srcOffset + 1] + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        float _w0, _w1;
        if (_t11 > 4.0f - _t11) {
            _w0 = 1.0f - alpha;
            _w1 = alpha;
        } else {
            _w0 = _t5;
            _w1 = 1.0f - _t5;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).add(FloatVector.zero(SIMD_SPECIES).withLane(0, targetX).withLane(1, targetY).withLane(2, targetZ).withLane(3, targetW).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (SimdSupport.USE_FMA) return slerp_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerp_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static float[] slerp_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _t2 = src[srcOffset + 3] + target[targetOffset + 3];
        float _t3 = src[srcOffset + 2] + target[targetOffset + 2];
        float _t4 = src[srcOffset] + target[targetOffset];
        float _t5 = src[srcOffset + 1] + target[targetOffset + 1];
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct1 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct1 > 2.0E-6f && _ct1 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct1;
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
        float _w0, _w1;
        if (alpha < 0.5f) {
            _w0 = _t24;
            _w1 = _t22;
        } else {
            _w0 = _t22;
            _w1 = _t24;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(FloatVector.broadcast(SIMD_SPECIES, _w0), FloatVector.fromArray(SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _t2 = src[srcOffset + 3] + target[targetOffset + 3];
        float _t3 = src[srcOffset + 2] + target[targetOffset + 2];
        float _t4 = src[srcOffset] + target[targetOffset];
        float _t5 = src[srcOffset + 1] + target[targetOffset + 1];
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct3 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct3 > 2.0E-6f && _ct3 < Float.POSITIVE_INFINITY)) return FloatQuatOpsKernelsArray.slerp_degenerate(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct3;
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
        float _w0, _w1;
        if (alpha < 0.5f) {
            _w0 = _t24;
            _w1 = _t22;
        } else {
            _w0 = _t22;
            _w1 = _t24;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).add(FloatVector.fromArray(SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        if (SimdSupport.USE_FMA) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, target, targetOffset, alpha);
    }

    public static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _t1 = src[srcOffset + 3] + target[targetOffset + 3];
        float _t2 = src[srcOffset + 2] + target[targetOffset + 2];
        float _t3 = src[srcOffset] + target[targetOffset];
        float _t4 = src[srcOffset + 1] + target[targetOffset + 1];
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        float _w0, _w1;
        if (_t11 > 4.0f - _t11) {
            _w0 = 1.0f - alpha;
            _w1 = alpha;
        } else {
            _w0 = _t5;
            _w1 = 1.0f - _t5;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(FloatVector.broadcast(SIMD_SPECIES, _w0), FloatVector.fromArray(SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] target, int targetOffset, float alpha) {
        float _t1 = src[srcOffset + 3] + target[targetOffset + 3];
        float _t2 = src[srcOffset + 2] + target[targetOffset + 2];
        float _t3 = src[srcOffset] + target[targetOffset];
        float _t4 = src[srcOffset + 1] + target[targetOffset + 1];
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        float _w0, _w1;
        if (_t11 > 4.0f - _t11) {
            _w0 = 1.0f - alpha;
            _w1 = alpha;
        } else {
            _w0 = _t5;
            _w1 = 1.0f - _t5;
        }
        FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0)).add(FloatVector.fromArray(SIMD_SPECIES, target, targetOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] addScaled(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float weight) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, weight);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, weight);
    }

    public static float[] addScaled_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float weight) {
        FloatVector.broadcast(SIMD_SPECIES, weight).fma(FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW), FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] addScaled_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float weight) {
        FloatVector.broadcast(SIMD_SPECIES, weight).mul(FloatVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] addScaled(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, weight);
    }

    public static float[] addScaled_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        FloatVector.broadcast(SIMD_SPECIES, weight).fma(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset), FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] addScaled_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        FloatVector.broadcast(SIMD_SPECIES, weight).mul(FloatVector.fromArray(SIMD_SPECIES, other, otherOffset)).add(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] calculateW(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _t0 = java.lang.Math.abs(src[srcOffset]);
            float _t1 = java.lang.Math.abs(src[srcOffset + 1]);
            float _t2 = java.lang.Math.abs(src[srcOffset + 2]);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, (float) java.lang.Math.sqrt(Math.max(0.0f, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f)))))).intoArray(dest, destOffset);
            return dest;
        } else {
            float _t0 = java.lang.Math.abs(src[srcOffset]);
            float _t1 = java.lang.Math.abs(src[srcOffset + 1]);
            float _t2 = java.lang.Math.abs(src[srcOffset + 2]);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, (float) java.lang.Math.sqrt(Math.max(0.0f, 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5))).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] exp(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t2 = Math.exp(src[srcOffset + 3]);
            if (!(_t2 < Float.POSITIVE_INFINITY)) {
                if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
                return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
            }
            float _t4 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            float _t5 = (float) java.lang.Math.sqrt(_t4);
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, Math.cosWithSin(_t5)).mul(FloatVector.broadcast(SIMD_SPECIES, _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t4) : 1.0f)).withLane(3, _t2)).intoArray(dest, destOffset);
            return dest;
        } else {
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t2 = Math.exp(src[srcOffset + 3]);
            if (!(_t2 < Float.POSITIVE_INFINITY)) {
                if (SimdSupport.VECTOR_API) return FloatQuatOpsSimd.exp_degenerate(dest, destOffset, src, srcOffset);
                return FloatQuatOpsKernelsArray.exp_degenerate_scalar(dest, destOffset, src, srcOffset);
            }
            float _t4 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            float _t5 = (float) java.lang.Math.sqrt(_t4);
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, Math.cosWithSin(_t5)).mul(FloatVector.broadcast(SIMD_SPECIES, _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t4) : 1.0f)).withLane(3, _t2)).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] exp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset) {
        VectorSpecies<Float> _SIMD_SPECIES = SIMD_SPECIES;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t5 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            float _t6 = (float) java.lang.Math.sqrt(_t5);
            var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, Math.min(Math.exp(0.5f * _selfw), 3.4028235E38f));
            _sv0.mul(_sv0.mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, _t5 > 0.0f ? Math.sinWithCos(_t6) / (float) java.lang.Math.sqrt(_t5) : 1.0f)).withLane(3, Math.cosWithSin(_t6)))).intoArray(dest, destOffset);
            return dest;
        } else {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t5 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            float _t6 = (float) java.lang.Math.sqrt(_t5);
            var _sv0 = FloatVector.broadcast(_SIMD_SPECIES, Math.min(Math.exp(0.5f * _selfw), 3.4028235E38f));
            _sv0.mul(_sv0.mul(FloatVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(_SIMD_SPECIES, _t5 > 0.0f ? Math.sinWithCos(_t6) / (float) java.lang.Math.sqrt(_t5) : 1.0f)).withLane(3, Math.cosWithSin(_t6)))).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] log(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, 0.5f).mul(FloatVector.broadcast(SIMD_SPECIES, _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f).withLane(3, Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))).intoArray(dest, destOffset);
            return dest;
        } else {
            float _selfw = src[srcOffset + 3];
            float _selfz = src[srcOffset + 2];
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).withLane(3, 0.5f).mul(FloatVector.broadcast(SIMD_SPECIES, _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw) / (float) java.lang.Math.sqrt(_t2) : 0.0f).withLane(3, Math.log(_selfw * _selfw + _t2))).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static float[] normalize(float[] dest, int destOffset, float[] src, int srcOffset) {
        var _sv0 = FloatVector.fromArray(SIMD_SPECIES, src, srcOffset);
        FloatVector _t3_v = _sv0.mul(_sv0);
        float _t3 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t3_v)
            : _t3_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t3 != 0.0f ? _sv0.mul(FloatVector.broadcast(SIMD_SPECIES, 1.0f / (float) java.lang.Math.sqrt(_t3))) : FloatVector.broadcast(SIMD_SPECIES, 0.0f)).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] pow_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return pow_degenerate_mulAdd(dest, destOffset, src, srcOffset, t);
        float _selfw = src[srcOffset + 3];
        float _selfz = src[srcOffset + 2];
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _w0, _w1;
        if (_t2 > 0.0f) {
            _w0 = 1.0f / (float) java.lang.Math.sqrt(_t2);
            _w1 = Math.cosWithSin(_t8);
        } else {
            _w0 = 0.0f;
            _w1 = 1.0f;
        }
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(_selfw, _selfw, _t2)))), 3.4028235E38f));
        _sv0.mul(_sv0.mul(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t8)).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0))).withLane(3, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    /** {@code pow_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] pow_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float t) {
        float _selfw = src[srcOffset + 3];
        float _selfz = src[srcOffset + 2];
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), _selfw);
        float _w0, _w1;
        if (_t2 > 0.0f) {
            _w0 = 1.0f / (float) java.lang.Math.sqrt(_t2);
            _w1 = Math.cosWithSin(_t8);
        } else {
            _w0 = 0.0f;
            _w1 = 1.0f;
        }
        var _sv0 = FloatVector.broadcast(SIMD_SPECIES, Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(_selfw * _selfw + _t2))), 3.4028235E38f));
        _sv0.mul(_sv0.mul(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t8)).mul(FloatVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(FloatVector.broadcast(SIMD_SPECIES, _w0))).withLane(3, _w1))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeRotationAxis(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        if (SimdSupport.USE_FMA) return makeRotationAxis_fma(dest, destOffset, angle, axisX, axisY, axisZ);
        return makeRotationAxis_mulAdd(dest, destOffset, angle, axisX, axisY, axisZ);
    }

    public static float[] makeRotationAxis_fma(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = 0.5f * angle;
        FloatVector.zero(SIMD_SPECIES).withLane(0, axisX).withLane(1, axisY).withLane(2, axisZ).fma(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t0)), FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, Math.cosWithSin(_t0))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeRotationAxis_mulAdd(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = 0.5f * angle;
        FloatVector.zero(SIMD_SPECIES).withLane(0, axisX).withLane(1, axisY).withLane(2, axisZ).mul(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t0))).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, Math.cosWithSin(_t0))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeRotationAxis(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        if (SimdSupport.USE_FMA) return makeRotationAxis_fma(dest, destOffset, axis, axisOffset, angle);
        return makeRotationAxis_mulAdd(dest, destOffset, axis, axisOffset, angle);
    }

    public static float[] makeRotationAxis_fma(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        float _t0 = 0.5f * angle;
        FloatVector.zero(SIMD_SPECIES).withLane(0, axis[axisOffset]).withLane(1, axis[axisOffset + 1]).withLane(2, axis[axisOffset + 2]).fma(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t0)), FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, Math.cosWithSin(_t0))).intoArray(dest, destOffset);
        return dest;
    }

    public static float[] makeRotationAxis_mulAdd(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        float _t0 = 0.5f * angle;
        FloatVector.zero(SIMD_SPECIES).withLane(0, axis[axisOffset]).withLane(1, axis[axisOffset + 1]).withLane(2, axis[axisOffset + 2]).mul(FloatVector.broadcast(SIMD_SPECIES, Math.sinWithCos(_t0))).add(FloatVector.broadcast(SIMD_SPECIES, 0.0f).withLane(3, Math.cosWithSin(_t0))).intoArray(dest, destOffset);
        return dest;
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
        FloatVector.fromArray(FloatVector.SPECIES_128, src, srcOffset).intoArray(dest, destOffset);
    }

    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset) {
        copyArrArr_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        copyArrArr(dest, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            float[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr_one(dest, destOffset, _srcArr, _srcOff);
        } else {
            for (int _i = 0; _i < 4; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
            float[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr(dest, destOffset, _srcArr, _srcOff, count * 4);
        } else {
            for (int _i = 0; _i < count * 4; _i++)
                dest[destOffset + _i] = src.get(srcOffset + _i);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr_one(_destArr, _destOff, src, srcOffset);
        } else {
            for (int _i = 0; _i < 4; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr(_destArr, _destOff, src, srcOffset, count * 4);
        } else {
            for (int _i = 0; _i < count * 4; _i++)
                dest.put(destOffset + _i, src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr_one(_destArr, _destOff, _srcArr, _srcOff);
            } else {
                for (int _i = 0; _i < 4; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < 4; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < 4; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
        return dest;
    }

    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            float[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr(_destArr, _destOff, _srcArr, _srcOff, count * 4);
            } else {
                for (int _i = 0; _i < count * 4; _i++)
                    _destArr[_destOff + _i] = src.get(srcOffset + _i);
            }
        } else {
            if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
                float[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                for (int _i = 0; _i < count * 4; _i++)
                    dest.put(destOffset + _i, _srcArr[_srcOff + _i]);
            } else {
                for (int _i = 0; _i < count * 4; _i++)
                    dest.put(destOffset + _i, src.get(srcOffset + _i));
            }
        }
        return dest;
    }

    /** cos(k pi/8) and sin(k pi/8), k = 0..4: the float quatArcAngle's rotations. */
    private static final double[] QUAT_ARC_ANGLE_COS = new double[] {1.0, 0x1.d906bcf328d46p-1, 0x1.6a09e667f3bcdp-1, 0x1.87de2a6aea963p-2, 0.0};
    private static final double[] QUAT_ARC_ANGLE_SIN = new double[] {0.0, 0x1.87de2a6aea963p-2, 0x1.6a09e667f3bcdp-1, 0x1.d906bcf328d46p-1, 1.0};

    /**
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]. With
     * |a-b|^2 = 4 - s and half the angle in [0, pi/2], that half is k pi/8 + asin(|a-b|/2
     * cos(k pi/8) - |a+b|/2 sin(k pi/8)) for the k (four comparisons of 4 - s) that keeps the
     * argument within sin(pi/16): there the arcsine's odd Taylor polynomial to x^11 (3e-10 of it
     * left out), in double, is exact to well below a float ulp. Within 0.5005 ulp of the angle,
     * and no call, where java.lang.Math.asin is one: slerp is 15-24% faster.
     */
    private static float quatArcAngle_fma(float s) {
        double d = 4.0 - s, sd = java.lang.Math.sqrt(d), ss = java.lang.Math.sqrt(s);
        int k = (d > 0x1.37ca1866b95cfp-3 ? 1 : 0) + (d > 0x1.3c10eaca8ab4fp+0 ? 1 : 0)
                + (d > 0x1.61f78a9abaa59p+1 ? 1 : 0) + (d > 0x1.ec835e79946a3p+1 ? 1 : 0);
        double x = 0.5 * java.lang.Math.fma(sd, QUAT_ARC_ANGLE_COS[k], -ss * QUAT_ARC_ANGLE_SIN[k]), t = x * x;
        double p = java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, java.lang.Math.fma(t, 0x1.6e8ba2e8ba2e9p-6, 0x1.f1c71c71c71c7p-6),
                0x1.6db6db6db6db7p-5), 0x1.3333333333333p-4), 0x1.5555555555555p-3);
        return (float) (k * (Math.PI / 4) + 2 * java.lang.Math.fma(x * t, p, x));
    }

    /**
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]. With
     * |a-b|^2 = 4 - s and half the angle in [0, pi/2], that half is k pi/8 + asin(|a-b|/2
     * cos(k pi/8) - |a+b|/2 sin(k pi/8)) for the k (four comparisons of 4 - s) that keeps the
     * argument within sin(pi/16): there the arcsine's odd Taylor polynomial to x^11 (3e-10 of it
     * left out), in double, is exact to well below a float ulp. Within 0.5005 ulp of the angle,
     * and no call, where java.lang.Math.asin is one: slerp is 15-24% faster.
     */
    private static float quatArcAngle_mulAdd(float s) {
        double d = 4.0 - s, sd = java.lang.Math.sqrt(d), ss = java.lang.Math.sqrt(s);
        int k = (d > 0x1.37ca1866b95cfp-3 ? 1 : 0) + (d > 0x1.3c10eaca8ab4fp+0 ? 1 : 0)
                + (d > 0x1.61f78a9abaa59p+1 ? 1 : 0) + (d > 0x1.ec835e79946a3p+1 ? 1 : 0);
        double x = 0.5 * (sd * QUAT_ARC_ANGLE_COS[k] - ss * QUAT_ARC_ANGLE_SIN[k]), t = x * x;
        double p = t * (t * (t * (t * 0x1.6e8ba2e8ba2e9p-6 + 0x1.f1c71c71c71c7p-6) + 0x1.6db6db6db6db7p-5) + 0x1.3333333333333p-4) + 0x1.5555555555555p-3;
        return (float) (k * (Math.PI / 4) + 2 * (x * t * p + x));
    }
}
