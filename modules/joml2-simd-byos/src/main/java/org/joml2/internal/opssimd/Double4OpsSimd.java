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
 * Vector-API isolation cell for {@link Double4Ops}: every
 * {@code jdk.incubator.vector} reference of the Ops family lives in this class,
 * which is loaded and initialized only behind {@code SimdSupport.VECTOR_API}
 * guards - {@code Double4Ops} and its kernel siblings link
 * and run without the incubator module. Not public API.
 */
public final class Double4OpsSimd {
    private Double4OpsSimd() {}
    private static final VectorSpecies<Double> SIMD_SPECIES = DoubleVector.SPECIES_256;
    private static final int PREFERRED_LANES = DoubleVector.SPECIES_PREFERRED.length();

    public static double[] add(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] add(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] div(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).div(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).div(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] div(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).div(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).div(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] div(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).div(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).div(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] fma(double[] dest, int destOffset, double[] src, int srcOffset, double b, double cX, double cY, double cZ, double cW) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, b, cX, cY, cZ, cW);
        return fma_mulAdd(dest, destOffset, src, srcOffset, b, cX, cY, cZ, cW);
    }

    public static double[] fma_fma(double[] dest, int destOffset, double[] src, int srcOffset, double b, double cX, double cY, double cZ, double cW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(DoubleVector.broadcast(SIMD_SPECIES, b), DoubleVector.zero(SIMD_SPECIES).withLane(0, cX).withLane(1, cY).withLane(2, cZ).withLane(3, cW)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] fma_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double b, double cX, double cY, double cZ, double cW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, b)).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, cX).withLane(1, cY).withLane(2, cZ).withLane(3, cW)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double b, double cX, double cY, double cZ, double cW) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, b, cX, cY, cZ, cW);
        return fma_mulAdd(dest, destOffset, src, srcOffset, b, cX, cY, cZ, cW);
    }

    public static java.lang.foreign.MemorySegment fma_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double b, double cX, double cY, double cZ, double cW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, b), DoubleVector.zero(SIMD_SPECIES).withLane(0, cX).withLane(1, cY).withLane(2, cZ).withLane(3, cW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double b, double cX, double cY, double cZ, double cW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, b)).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, cX).withLane(1, cY).withLane(2, cZ).withLane(3, cW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] c, int cOffset, double b) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, c, cOffset, b);
        return fma_mulAdd(dest, destOffset, src, srcOffset, c, cOffset, b);
    }

    public static double[] fma_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] c, int cOffset, double b) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(DoubleVector.broadcast(SIMD_SPECIES, b), DoubleVector.fromArray(SIMD_SPECIES, c, cOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] fma_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] c, int cOffset, double b) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, b)).add(DoubleVector.fromArray(SIMD_SPECIES, c, cOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment c, long cOffset, double b) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, c, cOffset, b);
        return fma_mulAdd(dest, destOffset, src, srcOffset, c, cOffset, b);
    }

    public static java.lang.foreign.MemorySegment fma_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment c, long cOffset, double b) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, b), DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment c, long cOffset, double b) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, b)).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
        return fma_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
    }

    public static double[] fma_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).fma(DoubleVector.fromArray(SIMD_SPECIES, b, bOffset), DoubleVector.fromArray(SIMD_SPECIES, c, cOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] fma_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.fromArray(SIMD_SPECIES, b, bOffset)).add(DoubleVector.fromArray(SIMD_SPECIES, c, cOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        if (SimdSupport.USE_FMA) return fma_fma(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
        return fma_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
    }

    public static java.lang.foreign.MemorySegment fma_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] negate(double[] dest, int destOffset, double[] src, int srcOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).neg().intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).neg().intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] sub(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).sub(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] sub(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).sub(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] set(double[] dest, int destOffset, double[] v, int vOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, v, vOffset).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, v, vOffset, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] set(double[] dest, int destOffset, double s) {
        DoubleVector.broadcast(SIMD_SPECIES, s).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set(java.lang.foreign.MemorySegment dest, long destOffset, double s) {
        DoubleVector.broadcast(SIMD_SPECIES, s).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] makeZero(double[] dest, int destOffset) {
        DoubleVector.broadcast(SIMD_SPECIES, 0.0).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeZero(java.lang.foreign.MemorySegment dest, long destOffset) {
        DoubleVector.broadcast(SIMD_SPECIES, 0.0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezier(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezier_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static double[] bezier_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t0 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).fma(DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset), DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * 3.0 * t), DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, t * t * t), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t0 * _t0)))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezier_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t0 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).mul(DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset)).add(DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * 3.0 * t)).add(DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * t * t)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t0 * _t0)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezier_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static java.lang.foreign.MemorySegment bezier_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t0 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).fma(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * 3.0 * t), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, t * t * t), DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t0 * _t0)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t0 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).mul(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * 3.0 * t)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * t * t)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 * _t0 * _t0)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezier2(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier2_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        return bezier2_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
    }

    public static double[] bezier2_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, t * t), DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, (t + t) * _t1), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezier2_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * t)).add(DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, (t + t) * _t1)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier2_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        return bezier2_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
    }

    public static java.lang.foreign.MemorySegment bezier2_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, t * t), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, (t + t) * _t1), DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * t)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, (t + t) * _t1)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezier2Tangent(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        if (SimdSupport.USE_FMA) return bezier2Tangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, t);
        return bezier2Tangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, t);
    }

    public static double[] bezier2Tangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(-2.0, t, 2.0)).fma(_sv0.sub(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)), DoubleVector.zero(SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezier2Tangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.broadcast(SIMD_SPECIES, 2.0 * (1 - t)).mul(_sv0.sub(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset))).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        if (SimdSupport.USE_FMA) return bezier2Tangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, t);
        return bezier2Tangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, t);
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(-2.0, t, 2.0)).fma(_sv0.sub(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())), DoubleVector.zero(SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double t) {
        var _sv0 = DoubleVector.zero(SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.broadcast(SIMD_SPECIES, 2.0 * (1 - t)).mul(_sv0.sub(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()))).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezier2Tangent(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier2Tangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        return bezier2Tangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
    }

    public static double[] bezier2Tangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, p1, p1Offset);
        DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(-2.0, t, 2.0)).fma(_sv0.sub(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)), DoubleVector.fromArray(SIMD_SPECIES, p2, p2Offset).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezier2Tangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, p1, p1Offset);
        DoubleVector.broadcast(SIMD_SPECIES, 2.0 * (1 - t)).mul(_sv0.sub(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset))).add(DoubleVector.fromArray(SIMD_SPECIES, p2, p2Offset).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        if (SimdSupport.USE_FMA) return bezier2Tangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        return bezier2Tangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(-2.0, t, 2.0)).fma(_sv0.sub(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())), DoubleVector.fromMemorySegment(SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, 2.0 * (1 - t)).mul(_sv0.sub(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()))).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).mul(DoubleVector.broadcast(SIMD_SPECIES, t + t))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezierTangent(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        if (SimdSupport.USE_FMA) return bezierTangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        return bezierTangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
    }

    public static double[] bezierTangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv0).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t), _sv1.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1), _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezierTangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv0).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t)).add(_sv1.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1)).add(_sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        if (SimdSupport.USE_FMA) return bezierTangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        return bezierTangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
    }

    public static java.lang.foreign.MemorySegment bezierTangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv0).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t), _sv1.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1), _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv0).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t)).add(_sv1.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1)).add(_sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] bezierTangent(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        if (SimdSupport.USE_FMA) return bezierTangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezierTangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static double[] bezierTangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset);
        DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).sub(_sv0).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t), _sv1.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1), _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] bezierTangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset);
        DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).sub(_sv0).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t)).add(_sv1.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1)).add(_sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (SimdSupport.USE_FMA) return bezierTangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezierTangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static java.lang.foreign.MemorySegment bezierTangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t), _sv1.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).fma(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1), _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t1 = 1.0 - t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * t * t)).add(_sv1.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).mul(DoubleVector.broadcast(_SIMD_SPECIES, 3.0 * _t1 * _t1)).add(_sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * t * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] catmullRom(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        if (SimdSupport.USE_FMA) return catmullRom_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRom_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static double[] catmullRom_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).fma(DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t4), DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0)), DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] catmullRom_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).mul(DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t4)).add(DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, (2.0 - 3.0 * t) * _t4 + _t0)).add(DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, (3.0 * t - 1.0) * _t4 + t)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (SimdSupport.USE_FMA) return catmullRom_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRom_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static java.lang.foreign.MemorySegment catmullRom_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).fma(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).fma(DoubleVector.broadcast(_SIMD_SPECIES, -_t4), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.broadcast(_SIMD_SPECIES, t).mul(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0))).mul(DoubleVector.broadcast(_SIMD_SPECIES, -_t4)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, (2.0 - 3.0 * t) * _t4 + _t0)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, (3.0 * t - 1.0) * _t4 + t)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] catmullRomTangent(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        if (SimdSupport.USE_FMA) return catmullRomTangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        return catmullRomTangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
    }

    public static double[] catmullRomTangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        _sv0.sub(_sv1).fma(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2), _sv0.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t2, _t1)), DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(0.5, t, -3.0 * _t2))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] catmullRomTangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2)).add(_sv0.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 - 3.0 * _t2)).add(DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5 * t - 3.0 * _t2)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        if (SimdSupport.USE_FMA) return catmullRomTangent_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        return catmullRomTangent_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        _sv0.sub(_sv1).fma(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2), _sv0.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t2, _t1)), DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(0.5, t, -3.0 * _t2))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p1Z, double p1W, double p2X, double p2Y, double p2Z, double p2W, double p3X, double p3Y, double p3Z, double p3W, double t) {
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p2X).withLane(1, p2Y).withLane(2, p2Z).withLane(3, p2W);
        var _sv1 = DoubleVector.zero(_SIMD_SPECIES).withLane(0, p1X).withLane(1, p1Y).withLane(2, p1Z).withLane(3, p1W);
        _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2)).add(_sv0.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 - 3.0 * _t2)).add(DoubleVector.zero(_SIMD_SPECIES).withLane(0, p3X).withLane(1, p3Y).withLane(2, p3Z).withLane(3, p3W).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5 * t - 3.0 * _t2)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] catmullRomTangent(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        if (SimdSupport.USE_FMA) return catmullRomTangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRomTangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static double[] catmullRomTangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset);
        _sv0.sub(_sv1).fma(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2), _sv0.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t2, _t1)), DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(0.5, t, -3.0 * _t2))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] catmullRomTangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] p1, int p1Offset, double[] p2, int p2Offset, double[] p3, int p3Offset, double t) {
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, p2, p2Offset);
        var _sv1 = DoubleVector.fromArray(_SIMD_SPECIES, p1, p1Offset);
        _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2)).add(_sv0.sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 - 3.0 * _t2)).add(DoubleVector.fromArray(_SIMD_SPECIES, p3, p3Offset).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5 * t - 3.0 * _t2)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (SimdSupport.USE_FMA) return catmullRomTangent_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRomTangent_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        _sv0.sub(_sv1).fma(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2), _sv0.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t2, _t1)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(0.5, t, -3.0 * _t2))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p2, p2Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, p1, p1Offset, java.nio.ByteOrder.nativeOrder());
        _sv0.sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 12.0 * _t2)).add(_sv0.sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1 - 3.0 * _t2)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, p3, p3Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv1).mul(DoubleVector.broadcast(_SIMD_SPECIES, 0.5 * t - 3.0 * _t2)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] hermite(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        if (SimdSupport.USE_FMA) return hermite_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermite_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    public static double[] hermite_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, t0, t0Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0), DoubleVector.broadcast(_SIMD_SPECIES, -t).mul(DoubleVector.fromArray(_SIMD_SPECIES, t1, t1Offset))).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1), DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(2.0, _t1, _t0) * _t0), DoubleVector.fromArray(_SIMD_SPECIES, v1, v1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * java.lang.Math.fma(2.0, _t1, t))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] hermite_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, t0, t0Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0)).add(DoubleVector.broadcast(_SIMD_SPECIES, -t).mul(DoubleVector.fromArray(_SIMD_SPECIES, t1, t1Offset))).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1)).add(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, (2.0 * _t1 + _t0) * _t0)).add(DoubleVector.fromArray(_SIMD_SPECIES, v1, v1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * (2.0 * _t1 + t))))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        if (SimdSupport.USE_FMA) return hermite_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermite_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    public static java.lang.foreign.MemorySegment hermite_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, t0, t0Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t0), DoubleVector.broadcast(_SIMD_SPECIES, -t).mul(DoubleVector.fromMemorySegment(_SIMD_SPECIES, t1, t1Offset, java.nio.ByteOrder.nativeOrder()))).fma(DoubleVector.broadcast(_SIMD_SPECIES, _t1), DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(2.0, _t1, _t0) * _t0), DoubleVector.fromMemorySegment(_SIMD_SPECIES, v1, v1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * java.lang.Math.fma(2.0, _t1, t))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, t0, t0Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0)).add(DoubleVector.broadcast(_SIMD_SPECIES, -t).mul(DoubleVector.fromMemorySegment(_SIMD_SPECIES, t1, t1Offset, java.nio.ByteOrder.nativeOrder()))).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t1)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, (2.0 * _t1 + _t0) * _t0)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, v1, v1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, t * (2.0 * _t1 + t))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] hermiteTangent(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        if (SimdSupport.USE_FMA) return hermiteTangent_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermiteTangent_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    public static double[] hermiteTangent_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, v1, v1Offset).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).fma(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * _t1), DoubleVector.fromArray(_SIMD_SPECIES, t0, t0Offset).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t1, _t0)), DoubleVector.fromArray(_SIMD_SPECIES, t1, t1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t1, t))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] hermiteTangent_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] t0, int t0Offset, double[] v1, int v1Offset, double[] t1, int t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, v1, v1Offset).sub(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * _t1)).add(DoubleVector.fromArray(_SIMD_SPECIES, t0, t0Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 - 3.0 * _t1)).add(DoubleVector.fromArray(_SIMD_SPECIES, t1, t1Offset).mul(DoubleVector.broadcast(_SIMD_SPECIES, t - 3.0 * _t1)))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermiteTangent(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        if (SimdSupport.USE_FMA) return hermiteTangent_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermiteTangent_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, v1, v1Offset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).fma(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * _t1), DoubleVector.fromMemorySegment(_SIMD_SPECIES, t0, t0Offset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t1, _t0)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, t1, t1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, java.lang.Math.fma(-3.0, _t1, t))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, v1, v1Offset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).mul(DoubleVector.broadcast(_SIMD_SPECIES, 6.0 * _t1)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, t0, t0Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, _t0 - 3.0 * _t1)).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, t1, t1Offset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, t - 3.0 * _t1)))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] lerp(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
    }

    public static double[] lerp_fma(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.broadcast(SIMD_SPECIES, t).fma(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0), _sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] lerp_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.broadcast(SIMD_SPECIES, t).mul(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0)).add(_sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
    }

    public static java.lang.foreign.MemorySegment lerp_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, t).fma(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0), _sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, t).mul(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW).sub(_sv0)).add(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] lerp(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static double[] lerp_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.broadcast(SIMD_SPECIES, t).fma(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0), _sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] lerp_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double t) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.broadcast(SIMD_SPECIES, t).mul(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0)).add(_sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static java.lang.foreign.MemorySegment lerp_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, t).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0), _sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, t).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0)).add(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] lerp(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double[] t, int tOffset) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
    }

    public static double[] lerp_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double[] t, int tOffset) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.fromArray(SIMD_SPECIES, t, tOffset).fma(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0), _sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] lerp_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset, double[] t, int tOffset) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.fromArray(SIMD_SPECIES, t, tOffset).mul(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset).sub(_sv0)).add(_sv0).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        if (SimdSupport.USE_FMA) return lerp_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
        return lerp_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
    }

    public static java.lang.foreign.MemorySegment lerp_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.fromMemorySegment(SIMD_SPECIES, t, tOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0), _sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.fromMemorySegment(SIMD_SPECIES, t, tOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0)).add(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] absolute(double[] dest, int destOffset, double[] src, int srcOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).abs().intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment absolute(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).abs().intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] addScaled(double[] dest, int destOffset, double[] src, int srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, bX, bY, bZ, bW, scalar);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, bX, bY, bZ, bW, scalar);
    }

    public static double[] addScaled_fma(double[] dest, int destOffset, double[] src, int srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).fma(DoubleVector.zero(SIMD_SPECIES).withLane(0, bX).withLane(1, bY).withLane(2, bZ).withLane(3, bW), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] addScaled_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.zero(SIMD_SPECIES).withLane(0, bX).withLane(1, bY).withLane(2, bZ).withLane(3, bW)).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, bX, bY, bZ, bW, scalar);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, bX, bY, bZ, bW, scalar);
    }

    public static java.lang.foreign.MemorySegment addScaled_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).fma(DoubleVector.zero(SIMD_SPECIES).withLane(0, bX).withLane(1, bY).withLane(2, bZ).withLane(3, bW), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double bZ, double bW, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.zero(SIMD_SPECIES).withLane(0, bX).withLane(1, bY).withLane(2, bZ).withLane(3, bW)).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] addScaled(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double scalar) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, b, bOffset, scalar);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, scalar);
    }

    public static double[] addScaled_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).fma(DoubleVector.fromArray(SIMD_SPECIES, b, bOffset), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] addScaled_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.fromArray(SIMD_SPECIES, b, bOffset)).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, double scalar) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, b, bOffset, scalar);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, scalar);
    }

    public static java.lang.foreign.MemorySegment addScaled_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, double scalar) {
        DoubleVector.broadcast(SIMD_SPECIES, scalar).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] addScaled(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
    }

    public static double[] addScaled_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, b, bOffset).fma(DoubleVector.fromArray(SIMD_SPECIES, c, cOffset), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] addScaled_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] b, int bOffset, double[] c, int cOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, b, bOffset).mul(DoubleVector.fromArray(SIMD_SPECIES, c, cOffset)).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        if (SimdSupport.USE_FMA) return addScaled_fma(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
        return addScaled_mulAdd(dest, destOffset, src, srcOffset, b, bOffset, c, cOffset);
    }

    public static java.lang.foreign.MemorySegment addScaled_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, b, bOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, c, cOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] clamp(double[] dest, int destOffset, double[] src, int srcOffset, double min, double max) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).max(DoubleVector.broadcast(SIMD_SPECIES, min)).min(DoubleVector.broadcast(SIMD_SPECIES, max)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double min, double max) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.broadcast(SIMD_SPECIES, min)).min(DoubleVector.broadcast(SIMD_SPECIES, max)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] clamp(double[] dest, int destOffset, double[] src, int srcOffset, double[] min, int minOffset, double[] max, int maxOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).max(DoubleVector.fromArray(SIMD_SPECIES, min, minOffset)).min(DoubleVector.fromArray(SIMD_SPECIES, max, maxOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment min, long minOffset, java.lang.foreign.MemorySegment max, long maxOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.fromMemorySegment(SIMD_SPECIES, min, minOffset, java.nio.ByteOrder.nativeOrder())).min(DoubleVector.fromMemorySegment(SIMD_SPECIES, max, maxOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] faceforward(double[] dest, int destOffset, double[] src, int srcOffset, double IX, double IY, double IZ, double IW, double NrefX, double NrefY, double NrefZ, double NrefW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(IW, NrefW, java.lang.Math.fma(IZ, NrefZ, java.lang.Math.fma(IX, NrefX, IY * NrefY))) < 0.0 ? 1.0 : -1.0)).intoArray(dest, destOffset);
            return dest;
        } else {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, IW * NrefW + (IZ * NrefZ + (IX * NrefX + IY * NrefY)) < 0.0 ? 1.0 : -1.0)).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment faceforward(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double IX, double IY, double IZ, double IW, double NrefX, double NrefY, double NrefZ, double NrefW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(IW, NrefW, java.lang.Math.fma(IZ, NrefZ, java.lang.Math.fma(IX, NrefX, IY * NrefY))) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        } else {
            DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, IW * NrefW + (IZ * NrefZ + (IX * NrefX + IY * NrefY)) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        }
    }

    public static double[] faceforward(double[] dest, int destOffset, double[] src, int srcOffset, double[] I, int IOffset, double[] Nref, int NrefOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(I[IOffset + 3], Nref[NrefOffset + 3], java.lang.Math.fma(I[IOffset + 2], Nref[NrefOffset + 2], java.lang.Math.fma(I[IOffset], Nref[NrefOffset], I[IOffset + 1] * Nref[NrefOffset + 1]))) < 0.0 ? 1.0 : -1.0)).intoArray(dest, destOffset);
            return dest;
        } else {
            DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, I[IOffset + 3] * Nref[NrefOffset + 3] + (I[IOffset + 2] * Nref[NrefOffset + 2] + (I[IOffset] * Nref[NrefOffset] + I[IOffset + 1] * Nref[NrefOffset + 1])) < 0.0 ? 1.0 : -1.0)).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment faceforward(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && I.isNative() && Nref.isNative()) return faceforward_unsafe(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        return faceforward_api(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
    }

    public static java.lang.foreign.MemorySegment faceforward_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return faceforward_unsafe_mulAdd(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        long _IBase = I.address() + IOffset;
        long _NrefBase = Nref.address() + NrefOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_IBase + 24L), UnsafeOpsHolder.U.getDouble(_NrefBase + 24L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_IBase + 16L), UnsafeOpsHolder.U.getDouble(_NrefBase + 16L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_IBase), UnsafeOpsHolder.U.getDouble(_NrefBase), UnsafeOpsHolder.U.getDouble(_IBase + 8L) * UnsafeOpsHolder.U.getDouble(_NrefBase + 8L)))) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    /** {@code faceforward_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment faceforward_unsafe_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        long _IBase = I.address() + IOffset;
        long _NrefBase = Nref.address() + NrefOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_IBase + 24L) * UnsafeOpsHolder.U.getDouble(_NrefBase + 24L) + (UnsafeOpsHolder.U.getDouble(_IBase + 16L) * UnsafeOpsHolder.U.getDouble(_NrefBase + 16L) + (UnsafeOpsHolder.U.getDouble(_IBase) * UnsafeOpsHolder.U.getDouble(_NrefBase) + UnsafeOpsHolder.U.getDouble(_IBase + 8L) * UnsafeOpsHolder.U.getDouble(_NrefBase + 8L))) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment faceforward_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return faceforward_api_mulAdd(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 24L), Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 24L), java.lang.Math.fma(I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 16L), Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 16L), java.lang.Math.fma(I.get(_JAVA_DOUBLE_UNALIGNED, IOffset), Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset), I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 8L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 8L)))) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    /** {@code faceforward_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment faceforward_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 24L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 24L) + (I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 16L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 16L) + (I.get(_JAVA_DOUBLE_UNALIGNED, IOffset) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset) + I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 8L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 8L))) < 0.0 ? 1.0 : -1.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] inverse(double[] dest, int destOffset, double[] src, int srcOffset) {
        DoubleVector.broadcast(SIMD_SPECIES, 1.0).div(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment inverse(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        DoubleVector.broadcast(SIMD_SPECIES, 1.0).div(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] max(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).max(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] max(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).max(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] max(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).max(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] min(double[] dest, int destOffset, double[] src, int srcOffset, double scalar) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).min(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).min(DoubleVector.broadcast(SIMD_SPECIES, scalar)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] min(double[] dest, int destOffset, double[] src, int srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).min(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double otherZ, double otherW) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).min(DoubleVector.zero(SIMD_SPECIES).withLane(0, otherX).withLane(1, otherY).withLane(2, otherZ).withLane(3, otherW)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] min(double[] dest, int destOffset, double[] src, int srcOffset, double[] other, int otherOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).min(DoubleVector.fromArray(SIMD_SPECIES, other, otherOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).min(DoubleVector.fromMemorySegment(SIMD_SPECIES, other, otherOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] normalize(double[] dest, int destOffset, double[] src, int srcOffset) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector _t3_v = _sv0.mul(_sv0);
        double _t3 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t3_v)
            : _t3_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t3 != 0.0 ? _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, 1.0 / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normalize(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector _t3_v = _sv0.mul(_sv0);
        double _t3 = SimdMath.STRICT
            ? SimdMath.sumInOrder(_t3_v)
            : _t3_v.reduceLanes(jdk.incubator.vector.VectorOperators.ADD);
        (_t3 != 0.0 ? _sv0.mul(DoubleVector.broadcast(SIMD_SPECIES, 1.0 / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] normalizeMul(double[] dest, int destOffset, double[] src, int srcOffset, double length) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfw = src[srcOffset + 3];
            double _selfz = src[srcOffset + 2];
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            (_t3 != 0.0 ? DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
            return dest;
        } else {
            double _selfw = src[srcOffset + 3];
            double _selfz = src[srcOffset + 2];
            double _selfx = src[srcOffset];
            double _selfy = src[srcOffset + 1];
            double _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            (_t3 != 0.0 ? DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment normalizeMul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double length) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return normalizeMul_unsafe(dest, destOffset, src, srcOffset, length);
        return normalizeMul_api(dest, destOffset, src, srcOffset, length);
    }

    public static java.lang.foreign.MemorySegment normalizeMul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double length) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            long _srcBase = src.address() + srcOffset;
            double _selfw = UnsafeOpsHolder.U.getDouble(_srcBase + 24L);
            double _selfz = UnsafeOpsHolder.U.getDouble(_srcBase + 16L);
            double _selfx = UnsafeOpsHolder.U.getDouble(_srcBase);
            double _selfy = UnsafeOpsHolder.U.getDouble(_srcBase + 8L);
            double _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            (_t3 != 0.0 ? DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        } else {
            long _srcBase = src.address() + srcOffset;
            double _selfw = UnsafeOpsHolder.U.getDouble(_srcBase + 24L);
            double _selfz = UnsafeOpsHolder.U.getDouble(_srcBase + 16L);
            double _selfx = UnsafeOpsHolder.U.getDouble(_srcBase);
            double _selfy = UnsafeOpsHolder.U.getDouble(_srcBase + 8L);
            double _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            (_t3 != 0.0 ? DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment normalizeMul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double length) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfw = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
            double _selfz = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            (_t3 != 0.0 ? DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        } else {
            double _selfw = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L);
            double _selfz = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L);
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            (_t3 != 0.0 ? DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, length / java.lang.Math.sqrt(_t3))) : DoubleVector.broadcast(_SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            return dest;
        }
    }

    public static double[] outerProduct(double[] dest, int destOffset, double[] src, int srcOffset, double rowX, double rowY, double rowZ, double rowW) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        DoubleVector.broadcast(SIMD_SPECIES, rowX).mul(_sv0).intoArray(dest, destOffset);
        DoubleVector.broadcast(SIMD_SPECIES, rowY).mul(_sv0).intoArray(dest, destOffset + 4);
        DoubleVector.broadcast(SIMD_SPECIES, rowZ).mul(_sv0).intoArray(dest, destOffset + 8);
        DoubleVector.broadcast(SIMD_SPECIES, rowW).mul(_sv0).intoArray(dest, destOffset + 12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double rowX, double rowY, double rowZ, double rowW) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, rowX).mul(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, rowY).mul(_sv0).intoMemorySegment(dest, destOffset + 32L, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, rowZ).mul(_sv0).intoMemorySegment(dest, destOffset + 64L, java.nio.ByteOrder.nativeOrder());
        DoubleVector.broadcast(SIMD_SPECIES, rowW).mul(_sv0).intoMemorySegment(dest, destOffset + 96L, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] outerProduct(double[] dest, int destOffset, double[] src, int srcOffset, double[] row, int rowOffset) {
        var _sv0 = DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset);
        var _c1 = DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 1]).mul(_sv0);
        var _c2 = DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 2]).mul(_sv0);
        var _c3 = DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset + 3]).mul(_sv0);
        DoubleVector.broadcast(SIMD_SPECIES, row[rowOffset]).mul(_sv0).intoArray(dest, destOffset);
        _c1.intoArray(dest, destOffset + 4);
        _c2.intoArray(dest, destOffset + 8);
        _c3.intoArray(dest, destOffset + 12);
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && row.isNative()) return outerProduct_unsafe(dest, destOffset, src, srcOffset, row, rowOffset);
        return outerProduct_api(dest, destOffset, src, srcOffset, row, rowOffset);
    }

    public static java.lang.foreign.MemorySegment outerProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        long _rowBase = row.address() + rowOffset;
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        var _c1 = DoubleVector.broadcast(SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_rowBase + 8L)).mul(_sv0);
        var _c2 = DoubleVector.broadcast(SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_rowBase + 16L)).mul(_sv0);
        var _c3 = DoubleVector.broadcast(SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_rowBase + 24L)).mul(_sv0);
        DoubleVector.broadcast(SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_rowBase)).mul(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        _c1.intoMemorySegment(dest, destOffset + 32L, java.nio.ByteOrder.nativeOrder());
        _c2.intoMemorySegment(dest, destOffset + 64L, java.nio.ByteOrder.nativeOrder());
        _c3.intoMemorySegment(dest, destOffset + 96L, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        var _sv0 = DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder());
        var _c1 = DoubleVector.broadcast(SIMD_SPECIES, row.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, rowOffset + 8L)).mul(_sv0);
        var _c2 = DoubleVector.broadcast(SIMD_SPECIES, row.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, rowOffset + 16L)).mul(_sv0);
        var _c3 = DoubleVector.broadcast(SIMD_SPECIES, row.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, rowOffset + 24L)).mul(_sv0);
        DoubleVector.broadcast(SIMD_SPECIES, row.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, rowOffset)).mul(_sv0).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        _c1.intoMemorySegment(dest, destOffset + 32L, java.nio.ByteOrder.nativeOrder());
        _c2.intoMemorySegment(dest, destOffset + 64L, java.nio.ByteOrder.nativeOrder());
        _c3.intoMemorySegment(dest, destOffset + 96L, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] project(double[] dest, int destOffset, double[] src, int srcOffset, double[] onto, int ontoOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _ontow = onto[ontoOffset + 3];
            double _ontoz = onto[ontoOffset + 2];
            double _ontox = onto[ontoOffset];
            double _ontoy = onto[ontoOffset + 1];
            DoubleVector.fromArray(SIMD_SPECIES, onto, ontoOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(_ontow, src[srcOffset + 3], java.lang.Math.fma(_ontoz, src[srcOffset + 2], java.lang.Math.fma(_ontox, src[srcOffset], _ontoy * src[srcOffset + 1]))) / java.lang.Math.fma(_ontow, _ontow, java.lang.Math.fma(_ontoz, _ontoz, java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy))))).intoArray(dest, destOffset);
            return dest;
        } else {
            double _ontow = onto[ontoOffset + 3];
            double _ontoz = onto[ontoOffset + 2];
            double _ontox = onto[ontoOffset];
            double _ontoy = onto[ontoOffset + 1];
            DoubleVector.fromArray(SIMD_SPECIES, onto, ontoOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, (_ontow * src[srcOffset + 3] + (_ontoz * src[srcOffset + 2] + (_ontox * src[srcOffset] + _ontoy * src[srcOffset + 1]))) / (_ontow * _ontow + (_ontoz * _ontoz + (_ontox * _ontox + _ontoy * _ontoy))))).intoArray(dest, destOffset);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment project(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && onto.isNative()) return project_unsafe(dest, destOffset, src, srcOffset, onto, ontoOffset);
        return project_api(dest, destOffset, src, srcOffset, onto, ontoOffset);
    }

    public static java.lang.foreign.MemorySegment project_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return project_unsafe_mulAdd(dest, destOffset, src, srcOffset, onto, ontoOffset);
        long _srcBase = src.address() + srcOffset;
        long _ontoBase = onto.address() + ontoOffset;
        double _ontow = UnsafeOpsHolder.U.getDouble(_ontoBase + 24L);
        double _ontoz = UnsafeOpsHolder.U.getDouble(_ontoBase + 16L);
        double _ontox = UnsafeOpsHolder.U.getDouble(_ontoBase);
        double _ontoy = UnsafeOpsHolder.U.getDouble(_ontoBase + 8L);
        DoubleVector.fromMemorySegment(SIMD_SPECIES, onto, ontoOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(_ontow, UnsafeOpsHolder.U.getDouble(_srcBase + 24L), java.lang.Math.fma(_ontoz, UnsafeOpsHolder.U.getDouble(_srcBase + 16L), java.lang.Math.fma(_ontox, UnsafeOpsHolder.U.getDouble(_srcBase), _ontoy * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))) / java.lang.Math.fma(_ontow, _ontow, java.lang.Math.fma(_ontoz, _ontoz, java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    /** {@code project_unsafe} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment project_unsafe_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        long _srcBase = src.address() + srcOffset;
        long _ontoBase = onto.address() + ontoOffset;
        double _ontow = UnsafeOpsHolder.U.getDouble(_ontoBase + 24L);
        double _ontoz = UnsafeOpsHolder.U.getDouble(_ontoBase + 16L);
        double _ontox = UnsafeOpsHolder.U.getDouble(_ontoBase);
        double _ontoy = UnsafeOpsHolder.U.getDouble(_ontoBase + 8L);
        DoubleVector.fromMemorySegment(SIMD_SPECIES, onto, ontoOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, (_ontow * UnsafeOpsHolder.U.getDouble(_srcBase + 24L) + (_ontoz * UnsafeOpsHolder.U.getDouble(_srcBase + 16L) + (_ontox * UnsafeOpsHolder.U.getDouble(_srcBase) + _ontoy * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))) / (_ontow * _ontow + (_ontoz * _ontoz + (_ontox * _ontox + _ontoy * _ontoy))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment project_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return project_api_mulAdd(dest, destOffset, src, srcOffset, onto, ontoOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _ontow = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 24L);
        double _ontoz = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 16L);
        double _ontox = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset);
        double _ontoy = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 8L);
        DoubleVector.fromMemorySegment(SIMD_SPECIES, onto, ontoOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, java.lang.Math.fma(_ontow, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), java.lang.Math.fma(_ontoz, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L), java.lang.Math.fma(_ontox, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _ontoy * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))) / java.lang.Math.fma(_ontow, _ontow, java.lang.Math.fma(_ontoz, _ontoz, java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    /** {@code project_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment project_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _ontow = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 24L);
        double _ontoz = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 16L);
        double _ontox = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset);
        double _ontoy = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 8L);
        DoubleVector.fromMemorySegment(SIMD_SPECIES, onto, ontoOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, (_ontow * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) + (_ontoz * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L) + (_ontox * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _ontoy * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))) / (_ontow * _ontow + (_ontoz * _ontoz + (_ontox * _ontox + _ontoy * _ontoy))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] projectOnPlane(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        if (SimdSupport.USE_FMA) return projectOnPlane_fma(dest, destOffset, src, srcOffset, normal, normalOffset);
        return projectOnPlane_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static double[] projectOnPlane_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).fma(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(normal[normalOffset + 3], src[srcOffset + 3], java.lang.Math.fma(normal[normalOffset + 2], src[srcOffset + 2], java.lang.Math.fma(normal[normalOffset], src[srcOffset], normal[normalOffset + 1] * src[srcOffset + 1])))), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] projectOnPlane_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, -(normal[normalOffset + 3] * src[srcOffset + 3] + (normal[normalOffset + 2] * src[srcOffset + 2] + (normal[normalOffset] * src[srcOffset] + normal[normalOffset + 1] * src[srcOffset + 1]))))).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (SimdSupport.USE_FMA) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return projectOnPlane_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
            return projectOnPlane_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset);
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return projectOnPlane_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return projectOnPlane_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return projectOnPlane_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return projectOnPlane_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 24L), UnsafeOpsHolder.U.getDouble(_srcBase + 24L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 16L), UnsafeOpsHolder.U.getDouble(_srcBase + 16L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase), UnsafeOpsHolder.U.getDouble(_srcBase), UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L))))), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L))))), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return projectOnPlane_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return projectOnPlane_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_mulAdd_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -(UnsafeOpsHolder.U.getDouble(_normalBase + 24L) * UnsafeOpsHolder.U.getDouble(_srcBase + 24L) + (UnsafeOpsHolder.U.getDouble(_normalBase + 16L) * UnsafeOpsHolder.U.getDouble(_srcBase + 16L) + (UnsafeOpsHolder.U.getDouble(_normalBase) * UnsafeOpsHolder.U.getDouble(_srcBase) + UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))))).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_mulAdd_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))))).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] reflect(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        if (SimdSupport.USE_FMA) return reflect_fma(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static double[] reflect_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).fma(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * java.lang.Math.fma(normal[normalOffset + 3], src[srcOffset + 3], java.lang.Math.fma(normal[normalOffset + 2], src[srcOffset + 2], java.lang.Math.fma(normal[normalOffset], src[srcOffset], normal[normalOffset + 1] * src[srcOffset + 1])))), DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] reflect_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * (normal[normalOffset + 3] * src[srcOffset + 3] + (normal[normalOffset + 2] * src[srcOffset + 2] + (normal[normalOffset] * src[srcOffset] + normal[normalOffset + 1] * src[srcOffset + 1]))))).add(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (SimdSupport.USE_FMA) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return reflect_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
            return reflect_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset);
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return reflect_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment reflect_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return reflect_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment reflect_fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 24L), UnsafeOpsHolder.U.getDouble(_srcBase + 24L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 16L), UnsafeOpsHolder.U.getDouble(_srcBase + 16L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase), UnsafeOpsHolder.U.getDouble(_srcBase), UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L))))), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L))))), DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return reflect_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset);
        return reflect_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset);
    }

    public static java.lang.foreign.MemorySegment reflect_mulAdd_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * (UnsafeOpsHolder.U.getDouble(_normalBase + 24L) * UnsafeOpsHolder.U.getDouble(_srcBase + 24L) + (UnsafeOpsHolder.U.getDouble(_normalBase + 16L) * UnsafeOpsHolder.U.getDouble(_srcBase + 16L) + (UnsafeOpsHolder.U.getDouble(_normalBase) * UnsafeOpsHolder.U.getDouble(_srcBase) + UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))))).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_mulAdd_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -2.0 * (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))))).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] refract(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        if (SimdSupport.USE_FMA) return refract_fma(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        return refract_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
    }

    public static double[] refract_fma(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        double _t4 = java.lang.Math.fma(normalW, src[srcOffset + 3], java.lang.Math.fma(normalZ, src[srcOffset + 2], java.lang.Math.fma(normalX, src[srcOffset], normalY * src[srcOffset + 1])));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset), DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] refract_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        double _t4 = normalW * src[srcOffset + 3] + (normalZ * src[srcOffset + 2] + (normalX * src[srcOffset] + normalY * src[srcOffset + 1]));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        if (SimdSupport.USE_FMA) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return refract_fma_unsafe(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
            return refract_fma_api(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return refract_mulAdd_unsafe(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        return refract_mulAdd_api(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
    }

    public static java.lang.foreign.MemorySegment refract_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return refract_fma_unsafe(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        return refract_fma_api(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
    }

    public static java.lang.foreign.MemorySegment refract_fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        long _srcBase = src.address() + srcOffset;
        double _t4 = java.lang.Math.fma(normalW, UnsafeOpsHolder.U.getDouble(_srcBase + 24L), java.lang.Math.fma(normalZ, UnsafeOpsHolder.U.getDouble(_srcBase + 16L), java.lang.Math.fma(normalX, UnsafeOpsHolder.U.getDouble(_srcBase), normalY * UnsafeOpsHolder.U.getDouble(_srcBase + 8L))));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        double _t4 = java.lang.Math.fma(normalW, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), java.lang.Math.fma(normalZ, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 16L), java.lang.Math.fma(normalX, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), normalY * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L))));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return refract_mulAdd_unsafe(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        return refract_mulAdd_api(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        long _srcBase = src.address() + srcOffset;
        double _t4 = normalW * UnsafeOpsHolder.U.getDouble(_srcBase + 24L) + (normalZ * UnsafeOpsHolder.U.getDouble(_srcBase + 16L) + (normalX * UnsafeOpsHolder.U.getDouble(_srcBase) + normalY * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double normalZ, double normalW, double eta) {
        double _t4 = normalW * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) + (normalZ * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 16L) + (normalX * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) + normalY * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.zero(SIMD_SPECIES).withLane(0, normalX).withLane(1, normalY).withLane(2, normalZ).withLane(3, normalW).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] refract(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset, double eta) {
        if (SimdSupport.USE_FMA) return refract_fma(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        return refract_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
    }

    public static double[] refract_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset, double eta) {
        double _t4 = java.lang.Math.fma(normal[normalOffset + 3], src[srcOffset + 3], java.lang.Math.fma(normal[normalOffset + 2], src[srcOffset + 2], java.lang.Math.fma(normal[normalOffset], src[srcOffset], normal[normalOffset + 1] * src[srcOffset + 1])));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset), DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] refract_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] normal, int normalOffset, double eta) {
        double _t4 = normal[normalOffset + 3] * src[srcOffset + 3] + (normal[normalOffset + 2] * src[srcOffset + 2] + (normal[normalOffset] * src[srcOffset] + normal[normalOffset + 1] * src[srcOffset + 1]));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset)).add(DoubleVector.fromArray(SIMD_SPECIES, normal, normalOffset).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        if (SimdSupport.USE_FMA) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return refract_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
            return refract_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return refract_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        return refract_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
    }

    public static java.lang.foreign.MemorySegment refract_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return refract_fma_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        return refract_fma_api(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
    }

    public static java.lang.foreign.MemorySegment refract_fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        double _t4 = java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 24L), UnsafeOpsHolder.U.getDouble(_srcBase + 24L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase + 16L), UnsafeOpsHolder.U.getDouble(_srcBase + 16L), java.lang.Math.fma(UnsafeOpsHolder.U.getDouble(_normalBase), UnsafeOpsHolder.U.getDouble(_srcBase), UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L))));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _t4 = java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L), java.lang.Math.fma(normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L))));
        double _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0), eta * eta, 1.0);
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).fma(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -java.lang.Math.fma(eta, _t4, java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && normal.isNative()) return refract_mulAdd_unsafe(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        return refract_mulAdd_api(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        double _t4 = UnsafeOpsHolder.U.getDouble(_normalBase + 24L) * UnsafeOpsHolder.U.getDouble(_srcBase + 24L) + (UnsafeOpsHolder.U.getDouble(_normalBase + 16L) * UnsafeOpsHolder.U.getDouble(_srcBase + 16L) + (UnsafeOpsHolder.U.getDouble(_normalBase) * UnsafeOpsHolder.U.getDouble(_srcBase) + UnsafeOpsHolder.U.getDouble(_normalBase + 8L) * UnsafeOpsHolder.U.getDouble(_srcBase + 8L)));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_mulAdd_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _t4 = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 24L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 24L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 16L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 16L) + (normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)));
        double _t7 = (_t4 * _t4 - 1.0) * (eta * eta) + 1.0;
        (_t7 >= 0.0 ? DoubleVector.broadcast(SIMD_SPECIES, eta).mul(DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder())).add(DoubleVector.fromMemorySegment(SIMD_SPECIES, normal, normalOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(SIMD_SPECIES, -(eta * _t4 + java.lang.Math.sqrt(_t7))))) : DoubleVector.broadcast(SIMD_SPECIES, 0.0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] smoothstep(double[] dest, int destOffset, double[] src, int srcOffset, double edge0, double edge1) {
        if (SimdSupport.USE_FMA) return smoothstep_fma(dest, destOffset, src, srcOffset, edge0, edge1);
        return smoothstep_mulAdd(dest, destOffset, src, srcOffset, edge0, edge1);
    }

    public static double[] smoothstep_fma(double[] dest, int destOffset, double[] src, int srcOffset, double edge0, double edge1) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).sub(DoubleVector.broadcast(_SIMD_SPECIES, edge0)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / (edge1 - edge0)))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv0.mul(_sv0)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] smoothstep_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double edge0, double edge1) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).sub(DoubleVector.broadcast(_SIMD_SPECIES, edge0)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / (edge1 - edge0)))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv0.mul(_sv0)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0, double edge1) {
        if (SimdSupport.USE_FMA) return smoothstep_fma(dest, destOffset, src, srcOffset, edge0, edge1);
        return smoothstep_mulAdd(dest, destOffset, src, srcOffset, edge0, edge1);
    }

    public static java.lang.foreign.MemorySegment smoothstep_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0, double edge1) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.broadcast(_SIMD_SPECIES, edge0)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / (edge1 - edge0)))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).fma(_sv0, DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv0.mul(_sv0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0, double edge1) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.broadcast(_SIMD_SPECIES, edge0)).mul(DoubleVector.broadcast(_SIMD_SPECIES, 1.0 / (edge1 - edge0)))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).mul(_sv0).add(DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv0.mul(_sv0)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] smoothstep(double[] dest, int destOffset, double[] src, int srcOffset, double[] edge0, int edge0Offset, double[] edge1, int edge1Offset) {
        if (SimdSupport.USE_FMA) return smoothstep_fma(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
        return smoothstep_mulAdd(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
    }

    public static double[] smoothstep_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] edge0, int edge0Offset, double[] edge1, int edge1Offset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, edge0, edge0Offset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).sub(_sv0).div(DoubleVector.fromArray(_SIMD_SPECIES, edge1, edge1Offset).sub(_sv0))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv1.mul(_sv1)).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] smoothstep_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] edge0, int edge0Offset, double[] edge1, int edge1Offset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromArray(_SIMD_SPECIES, edge0, edge0Offset);
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromArray(_SIMD_SPECIES, src, srcOffset).sub(_sv0).div(DoubleVector.fromArray(_SIMD_SPECIES, edge1, edge1Offset).sub(_sv0))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv1.mul(_sv1)).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        if (SimdSupport.USE_FMA) return smoothstep_fma(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
        return smoothstep_mulAdd(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
    }

    public static java.lang.foreign.MemorySegment smoothstep_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, edge0, edge0Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).div(DoubleVector.fromMemorySegment(_SIMD_SPECIES, edge1, edge1Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).fma(_sv1, DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv1.mul(_sv1)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        var _sv0 = DoubleVector.fromMemorySegment(_SIMD_SPECIES, edge0, edge0Offset, java.nio.ByteOrder.nativeOrder());
        var _sv1 = DoubleVector.broadcast(_SIMD_SPECIES, 0.0).max(DoubleVector.broadcast(_SIMD_SPECIES, 1.0).min(DoubleVector.fromMemorySegment(_SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sub(_sv0).div(DoubleVector.fromMemorySegment(_SIMD_SPECIES, edge1, edge1Offset, java.nio.ByteOrder.nativeOrder()).sub(_sv0))));
        DoubleVector.broadcast(_SIMD_SPECIES, -2.0).mul(_sv1).add(DoubleVector.broadcast(_SIMD_SPECIES, 3.0)).mul(_sv1.mul(_sv1)).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] sqrt(double[] dest, int destOffset, double[] src, int srcOffset) {
        DoubleVector.fromArray(SIMD_SPECIES, src, srcOffset).sqrt().intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sqrt(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        DoubleVector.fromMemorySegment(SIMD_SPECIES, src, srcOffset, java.nio.ByteOrder.nativeOrder()).sqrt().intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] preMul(double[] dest, int destOffset, double[] src, int srcOffset, double[] mat, int matOffset) {
        if (SimdSupport.USE_FMA) return preMul_fma(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMul_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    public static double[] preMul_fma(double[] dest, int destOffset, double[] src, int srcOffset, double[] mat, int matOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 12).fma(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 3]), DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 8).fma(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 2]), DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset).fma(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset]), DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 1]))))).intoArray(dest, destOffset);
        return dest;
    }

    public static double[] preMul_mulAdd(double[] dest, int destOffset, double[] src, int srcOffset, double[] mat, int matOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 12).mul(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 3])).add(DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 8).mul(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 2])).add(DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset).mul(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset])).add(DoubleVector.fromArray(_SIMD_SPECIES, mat, matOffset + 4).mul(DoubleVector.broadcast(_SIMD_SPECIES, src[srcOffset + 1]))))).intoArray(dest, destOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (SimdSupport.USE_FMA) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return preMul_fma_unsafe(dest, destOffset, src, srcOffset, mat, matOffset);
            return preMul_fma_api(dest, destOffset, src, srcOffset, mat, matOffset);
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return preMul_mulAdd_unsafe(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMul_mulAdd_api(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    public static java.lang.foreign.MemorySegment preMul_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return preMul_fma_unsafe(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMul_fma_api(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    public static java.lang.foreign.MemorySegment preMul_fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _srcBase = src.address() + srcOffset;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 96L, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 24L)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 64L, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 16L)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 32L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 96L, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 24L)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 64L, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 16L)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset, java.nio.ByteOrder.nativeOrder()).fma(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)), DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 32L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return preMul_mulAdd_unsafe(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMul_mulAdd_api(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    public static java.lang.foreign.MemorySegment preMul_mulAdd_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _srcBase = src.address() + srcOffset;
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 96L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 24L))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 64L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 16L))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 32L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, UnsafeOpsHolder.U.getDouble(_srcBase + 8L)))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_mulAdd_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        VectorSpecies<Double> _SIMD_SPECIES = SIMD_SPECIES;
        DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 96L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 24L))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 64L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 16L))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset))).add(DoubleVector.fromMemorySegment(_SIMD_SPECIES, mat, matOffset + 32L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.broadcast(_SIMD_SPECIES, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)))))).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        return dest;
    }

    public static double[] add(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).add(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).add(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = a[aOffset + _i] + b[bOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment add(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).add(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).add(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) + b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L));
        }
        return dest;
    }

    public static double[] sub(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).sub(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).sub(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = a[aOffset + _i] - b[bOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).sub(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) - b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L));
        }
        return dest;
    }

    public static double[] mul(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).mul(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).mul(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = a[aOffset + _i] * b[bOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).mul(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) * b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L));
        }
        return dest;
    }

    public static double[] div(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).div(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).div(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = a[aOffset + _i] / b[bOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment div(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).div(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).div(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) / b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L));
        }
        return dest;
    }

    public static double[] min(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).min(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).min(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = Math.min(a[aOffset + _i], b[bOffset + _i]);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment min(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).min(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).min(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, Math.min(a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L), b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L)));
        }
        return dest;
    }

    public static double[] max(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, a, aOffset + _i).max(DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i).max(DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = Math.max(a[aOffset + _i], b[bOffset + _i]);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment max(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).max(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, Math.max(a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L), b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L)));
        }
        return dest;
    }

    public static double[] negate(double[] dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, src, srcOffset + _i).neg().intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + _i).neg().intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = -src[srcOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).neg().intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).neg().intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
        }
        return dest;
    }

    public static double[] abs(double[] dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, src, srcOffset + _i).abs().intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + _i).abs().intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = java.lang.Math.abs(src[srcOffset + _i]);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment abs(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).abs().intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).abs().intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L)));
        }
        return dest;
    }

    public static double[] lerp(double[] dest, int destOffset, double[] a, int aOffset, double[] b, int bOffset, double t, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            var _v0 = DoubleVector.fromArray(_sp, a, aOffset + _i);
            SimdMath.fma(DoubleVector.broadcast(_sp, t), DoubleVector.fromArray(_sp, b, bOffset + _i).sub(_v0), _v0).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            var _v0 = DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i);
            SimdMath.fma(DoubleVector.broadcast(DoubleVector.SPECIES_256, t), DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i).sub(_v0), _v0).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = a[aOffset + _i] + t * (b[bOffset + _i] - a[aOffset + _i]);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, double t, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        lerp_vbc2e5dc2(dest, destOffset, a, aOffset, b, bOffset, t, count * 4);
        return dest;
    }

    private static void lerp_vbc2e5dc2(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, double t, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            var _v0 = DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
            SimdMath.fma(DoubleVector.broadcast(_sp, t), DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).sub(_v0), _v0).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            var _v0 = DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
            SimdMath.fma(DoubleVector.broadcast(DoubleVector.SPECIES_256, t), DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).sub(_v0), _v0).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) + t * (b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L) - a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L)));
        }
    }

    public static double[] scale(double[] dest, int destOffset, double[] src, int srcOffset, double s, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromArray(_sp, src, srcOffset + _i).mul(s).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + _i).mul(s).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = src[srcOffset + _i] * s;
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment scale(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double s, int count) {
        if (count < 0) return dest;
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            DoubleVector.fromMemorySegment(_sp, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).mul(s).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).mul(s).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L) * s);
        }
        return dest;
    }

    public static double[] fma(double[] dest, int destOffset, double[] self, int selfOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count < 0) return dest;
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return fma_mulAdd(dest, destOffset, self, selfOffset, a, aOffset, b, bOffset, count);
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            SimdMath.fma(DoubleVector.fromArray(_sp, self, selfOffset + _i), DoubleVector.fromArray(_sp, a, aOffset + _i), DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            SimdMath.fma(DoubleVector.fromArray(DoubleVector.SPECIES_256, self, selfOffset + _i), DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i), DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = java.lang.Math.fma(self[selfOffset + _i], a[aOffset + _i], b[bOffset + _i]);
        }
        return dest;
    }

    /** {@code fma} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double[] fma_mulAdd(double[] dest, int destOffset, double[] self, int selfOffset, double[] a, int aOffset, double[] b, int bOffset, int count) {
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 4;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            SimdMath.fma(DoubleVector.fromArray(_sp, self, selfOffset + _i), DoubleVector.fromArray(_sp, a, aOffset + _i), DoubleVector.fromArray(_sp, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i <= n - 4; _i += 4) {
            SimdMath.fma(DoubleVector.fromArray(DoubleVector.SPECIES_256, self, selfOffset + _i), DoubleVector.fromArray(DoubleVector.SPECIES_256, a, aOffset + _i), DoubleVector.fromArray(DoubleVector.SPECIES_256, b, bOffset + _i)).intoArray(dest, destOffset + _i);
        }
        for (; _i < n; _i++) {
            dest[destOffset + _i] = self[selfOffset + _i] * a[aOffset + _i] + b[bOffset + _i];
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment self, long selfOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count < 0) return dest;
        if (org.joml2.internal.kernels.FmaSwitch.ON) return fma_fma(dest, destOffset, self, selfOffset, a, aOffset, b, bOffset, count);
        return fma_mulAdd(dest, destOffset, self, selfOffset, a, aOffset, b, bOffset, count);
    }

    /** {@code fma} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment fma_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment self, long selfOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        fma_fma_v8937477e(dest, destOffset, self, selfOffset, a, aOffset, b, bOffset, count * 4);
        return dest;
    }

    private static void fma_fma_v8937477e(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment self, long selfOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            SimdMath.fma(DoubleVector.fromMemorySegment(_sp, self, selfOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            SimdMath.fma(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, self, selfOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, java.lang.Math.fma(self.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, selfOffset + _i * 8L), a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L), b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L)));
        }
    }

    /** {@code fma} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment fma_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment self, long selfOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int count) {
        if (count > 536870911) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        fma_mulAdd_v2730fc79(dest, destOffset, self, selfOffset, a, aOffset, b, bOffset, count * 4);
        return dest;
    }

    private static void fma_mulAdd_v2730fc79(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment self, long selfOffset, java.lang.foreign.MemorySegment a, long aOffset, java.lang.foreign.MemorySegment b, long bOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length()) {
            SimdMath.fma(DoubleVector.fromMemorySegment(_sp, self, selfOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_sp, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(_sp, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i <= n - 4; _i += 4) {
            SimdMath.fma(DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, self, selfOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, a, aOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()), DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, b, bOffset + _i * 8L, java.nio.ByteOrder.nativeOrder())).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        }
        for (; _i < n; _i++) {
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, self.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, selfOffset + _i * 8L) * a.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, aOffset + _i * 8L) + b.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, bOffset + _i * 8L));
        }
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

    private static void copyArrSeg(double[] dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length())
            DoubleVector.fromMemorySegment(_sp, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).intoArray(dest, destOffset + _i);
        for (; _i <= n - 4; _i += 4)
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).intoArray(dest, destOffset + _i);
        for (; _i < n; _i++)
            dest[destOffset + _i] = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L);
    }

    private static void copySegArr(java.lang.foreign.MemorySegment dest, long destOffset, double[] src, int srcOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length())
            DoubleVector.fromArray(_sp, src, srcOffset + _i).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        for (; _i <= n - 4; _i += 4)
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset + _i).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        for (; _i < n; _i++)
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, src[srcOffset + _i]);
    }

    private static void copySegSeg(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int n) {
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _bound = _sp.loopBound(n);
        int _i = 0;
        for (; _i < _bound; _i += _sp.length())
            DoubleVector.fromMemorySegment(_sp, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        for (; _i <= n - 4; _i += 4)
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset + _i * 8L, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset + _i * 8L, java.nio.ByteOrder.nativeOrder());
        for (; _i < n; _i++)
            dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + _i * 8L, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + _i * 8L));
    }

    private static void copyArrArr_one(double[] dest, int destOffset, double[] src, int srcOffset) {
        if (PREFERRED_LANES >= 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset).intoArray(dest, destOffset);
        } else {
            DoubleVector.fromArray(DoubleVector.SPECIES_128, src, srcOffset).intoArray(dest, destOffset);
            DoubleVector.fromArray(DoubleVector.SPECIES_128, src, srcOffset + 2).intoArray(dest, destOffset + 2);
        }
    }

    private static void copyArrSeg_one(double[] dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (PREFERRED_LANES >= 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset, java.nio.ByteOrder.nativeOrder()).intoArray(dest, destOffset);
        } else {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_128, src, srcOffset, java.nio.ByteOrder.nativeOrder()).intoArray(dest, destOffset);
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_128, src, srcOffset + 16L, java.nio.ByteOrder.nativeOrder()).intoArray(dest, destOffset + 2);
        }
    }

    private static void copySegArr_one(java.lang.foreign.MemorySegment dest, long destOffset, double[] src, int srcOffset) {
        if (PREFERRED_LANES >= 4) {
            DoubleVector.fromArray(DoubleVector.SPECIES_256, src, srcOffset).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        } else {
            DoubleVector.fromArray(DoubleVector.SPECIES_128, src, srcOffset).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            DoubleVector.fromArray(DoubleVector.SPECIES_128, src, srcOffset + 2).intoMemorySegment(dest, destOffset + 16L, java.nio.ByteOrder.nativeOrder());
        }
    }

    private static void copySegSeg_one(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (PREFERRED_LANES >= 4) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_256, src, srcOffset, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
        } else {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_128, src, srcOffset, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset, java.nio.ByteOrder.nativeOrder());
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_128, src, srcOffset + 16L, java.nio.ByteOrder.nativeOrder()).intoMemorySegment(dest, destOffset + 16L, java.nio.ByteOrder.nativeOrder());
        }
    }

    public static double[] copy(double[] dest, int destOffset, double[] src, int srcOffset) {
        copyArrArr_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        copyArrArr(dest, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr_one(dest, destOffset, _srcArr, _srcOff);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copyArrSeg_one(dest, destOffset, _srcSeg, srcOffset * 8L);
        }
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copyArrArr(dest, destOffset, _srcArr, _srcOff, count * 4);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copyArrSeg(dest, destOffset, _srcSeg, srcOffset * 8L, count * 4);
        }
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copyArrSeg_one(dest, destOffset, _srcSeg, srcOffset);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copyArrSeg(dest, destOffset, _srcSeg, srcOffset, count * 4);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        copyArrSeg_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static double[] copy(double[] dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        copyArrSeg(dest, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, double[] src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr_one(_destArr, _destOff, src, srcOffset);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            copySegArr_one(_destSeg, destOffset * 8L, src, srcOffset);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrArr(_destArr, _destOff, src, srcOffset, count * 4);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            copySegArr(_destSeg, destOffset * 8L, src, srcOffset, count * 4);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr_one(_destArr, _destOff, _srcArr, _srcOff);
            } else {
                java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
                copyArrSeg_one(_destArr, _destOff, _srcSeg, srcOffset * 8L);
            }
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copySegArr_one(_destSeg, destOffset * 8L, _srcArr, _srcOff);
            } else {
                java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
                copySegSeg_one(_destSeg, destOffset * 8L, _srcSeg, srcOffset * 8L);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copyArrArr(_destArr, _destOff, _srcArr, _srcOff, count * 4);
            } else {
                java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
                copyArrSeg(_destArr, _destOff, _srcSeg, srcOffset * 8L, count * 4);
            }
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
                double[] _srcArr = src.array();
                int _srcOff = src.arrayOffset() + srcOffset;
                copySegArr(_destSeg, destOffset * 8L, _srcArr, _srcOff, count * 4);
            } else {
                java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
                copySegSeg(_destSeg, destOffset * 8L, _srcSeg, srcOffset * 8L, count * 4);
            }
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copyArrSeg_one(_destArr, _destOff, _srcSeg, srcOffset);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg_one(_destSeg, destOffset * 8L, _srcSeg, srcOffset);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copyArrSeg(_destArr, _destOff, _srcSeg, srcOffset, count * 4);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg(_destSeg, destOffset * 8L, _srcSeg, srcOffset, count * 4);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        if (dest.hasArray() && destOffset >= 0 && destOffset <= dest.limit() - 4) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrSeg_one(_destArr, _destOff, src, srcOffset);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            copySegSeg_one(_destSeg, destOffset * 8L, src, srcOffset);
        }
        return dest;
    }

    public static java.nio.DoubleBuffer copy(java.nio.DoubleBuffer dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        if (dest.hasArray() && destOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && destOffset <= dest.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _destArr = dest.array();
            int _destOff = dest.arrayOffset() + destOffset;
            copyArrSeg(_destArr, _destOff, src, srcOffset, count * 4);
        } else {
            java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
            copySegSeg(_destSeg, destOffset * 8L, src, srcOffset, count * 4);
        }
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, double[] src, int srcOffset) {
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        copySegArr_one(_destSeg, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        copySegArr(_destSeg, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copySegArr_one(_destSeg, destOffset, _srcArr, _srcOff);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg_one(_destSeg, destOffset, _srcSeg, srcOffset * 8L);
        }
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copySegArr(_destSeg, destOffset, _srcArr, _srcOff, count * 4);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg(_destSeg, destOffset, _srcSeg, srcOffset * 8L, count * 4);
        }
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copySegSeg_one(_destSeg, destOffset, _srcSeg, srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copySegSeg(_destSeg, destOffset, _srcSeg, srcOffset, count * 4);
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        copySegSeg_one(_destSeg, destOffset, src, srcOffset);
        return dest;
    }

    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _destSeg = java.lang.foreign.MemorySegment.ofBuffer(dest.duplicate().position(0));
        copySegSeg(_destSeg, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, double[] src, int srcOffset) {
        copySegArr_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, double[] src, int srcOffset, int count) {
        if (count < 0) return dest;
        copySegArr(dest, destOffset, src, srcOffset, count * 4);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.nio.DoubleBuffer src, int srcOffset) {
        if (src.hasArray() && srcOffset >= 0 && srcOffset <= src.limit() - 4) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copySegArr_one(dest, destOffset, _srcArr, _srcOff);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg_one(dest, destOffset, _srcSeg, srcOffset * 8L);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.nio.DoubleBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        if (src.hasArray() && srcOffset >= 0 && (count > 536870911 ? -1 : count * 4) >= 0 && srcOffset <= src.limit() - (count > 536870911 ? -1 : count * 4)) {
            double[] _srcArr = src.array();
            int _srcOff = src.arrayOffset() + srcOffset;
            copySegArr(dest, destOffset, _srcArr, _srcOff, count * 4);
        } else {
            java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
            copySegSeg(dest, destOffset, _srcSeg, srcOffset * 8L, count * 4);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.nio.ByteBuffer src, int srcOffset) {
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copySegSeg_one(dest, destOffset, _srcSeg, srcOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (count < 0) return dest;
        java.lang.foreign.MemorySegment _srcSeg = java.lang.foreign.MemorySegment.ofBuffer(src.duplicate().position(0));
        copySegSeg(dest, destOffset, _srcSeg, srcOffset, count * 4);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        copySegSeg_one(dest, destOffset, src, srcOffset);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copy(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, int count) {
        if (count < 0) return dest;
        copySegSeg(dest, destOffset, src, srcOffset, count * 4);
        return dest;
    }
}
