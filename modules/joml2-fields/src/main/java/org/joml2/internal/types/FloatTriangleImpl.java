// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.types;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.storeload.*;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;

/**
 * Generated implementation of {@link FloatTriangle} backed by individual scalar fields.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class FloatTriangleImpl implements FloatTriangle {
    public float v0X;
    public float v0Y;
    public float v0Z;
    public float v1X;
    public float v1Y;
    public float v1Z;
    public float v2X;
    public float v2Y;
    public float v2Z;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final FloatTriangleSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTriangleSegOpsUnsafe()
            : new FloatTriangleSegOpsMS();
        static final FloatTriangleBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTriangleBbOpsUnsafe()
            : new FloatTriangleBbOpsApi();
        static final FloatTriangleRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTriangleRawOpsUnsafe()
            : new FloatTriangleRawOpsApi();
    }

    public FloatTriangleImpl() {}

    public FloatTriangleImpl(float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z) {
        this.v0X = v0X;
        this.v0Y = v0Y;
        this.v0Z = v0Z;
        this.v1X = v1X;
        this.v1Y = v1Y;
        this.v1Z = v1Z;
        this.v2X = v2X;
        this.v2Y = v2Y;
        this.v2Z = v2Z;
    }

    public FloatTriangleImpl(FloatTriangleR src) {
        FloatTriangleImpl srcImpl = (FloatTriangleImpl) src;
        this.v0X = srcImpl.v0X;
        this.v0Y = srcImpl.v0Y;
        this.v0Z = srcImpl.v0Z;
        this.v1X = srcImpl.v1X;
        this.v1Y = srcImpl.v1Y;
        this.v1Z = srcImpl.v1Z;
        this.v2X = srcImpl.v2X;
        this.v2Y = srcImpl.v2Y;
        this.v2Z = srcImpl.v2Z;
    }

    /**
     * Set this triangle to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the triangle to copy
     * @return this
     */
    @Mutated public FloatTriangle set(FloatTriangleR v) {
        FloatTriangleImpl vImpl = (FloatTriangleImpl) v;
        float vV0X = vImpl.v0X;
        float vV0Y = vImpl.v0Y;
        float vV0Z = vImpl.v0Z;
        float vV1X = vImpl.v1X;
        float vV1Y = vImpl.v1Y;
        float vV1Z = vImpl.v1Z;
        float vV2X = vImpl.v2X;
        float vV2Y = vImpl.v2Y;
        float vV2Z = vImpl.v2Z;
        this.v0X = vV0X;
        this.v0Y = vV0Y;
        this.v0Z = vV0Z;
        this.v1X = vV1X;
        this.v1Y = vV1Y;
        this.v1Z = vV1Z;
        this.v2X = vV2X;
        this.v2Y = vV2Y;
        this.v2Z = vV2Z;
        return this;
    }

    /**
     * Set this triangle to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vV0X the {@code v0X} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV0Y the {@code v0Y} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV0Z the {@code v0Z} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV1X the {@code v1X} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV1Y the {@code v1Y} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV1Z the {@code v1Z} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV2X the {@code v2X} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV2Y the {@code v2Y} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @param vV2Z the {@code v2Z} component of the triangle
     *        {@code (vV0X, vV0Y, vV0Z, vV1X, vV1Y, vV1Z, vV2X, vV2Y, vV2Z)}
     * @return this
     */
    @Mutated public FloatTriangle set(float vV0X, float vV0Y, float vV0Z, float vV1X, float vV1Y, float vV1Z, float vV2X, float vV2Y, float vV2Z) {
        this.v0X = vV0X;
        this.v0Y = vV0Y;
        this.v0Z = vV0Z;
        this.v1X = vV1X;
        this.v1Y = vV1Y;
        this.v1Z = vV1Z;
        this.v2X = vV2X;
        this.v2Y = vV2Y;
        this.v2Z = vV2Z;
        return this;
    }

    /**
     * Convert this triangle to {@code double} precision and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public DoubleTriangle toDouble(@Mutated DoubleTriangle dest) {
        DoubleTriangleImpl d = (DoubleTriangleImpl) dest;
        d.v0X = this.v0X;
        d.v0Y = this.v0Y;
        d.v0Z = this.v0Z;
        d.v1X = this.v1X;
        d.v1Y = this.v1Y;
        d.v1Z = this.v1Z;
        d.v2X = this.v2X;
        d.v2Y = this.v2Y;
        d.v2Z = this.v2Z;
        return d;
    }

    /**
     * Transform this triangle by {@code m} and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m the transformation matrix to apply
     * @param dest will hold the result
     * @return dest
     */
    public FloatTriangle transform(Float3x4R m, @Mutated FloatTriangle dest) {
        Float3x4Impl mImpl = (Float3x4Impl) m;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(m, dest);
        FloatTriangleImpl d = (FloatTriangleImpl) dest;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6)));
        d.v0Y = java.lang.Math.fma(_r7, _r1, java.lang.Math.fma(_r8, _r3, java.lang.Math.fma(_r9, _r5, _r10)));
        d.v0Z = java.lang.Math.fma(_r11, _r1, java.lang.Math.fma(_r12, _r3, java.lang.Math.fma(_r13, _r5, _r14)));
        return transform_s7e00c5d1_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTriangle transform_mulAdd(Float3x4R m, @Mutated FloatTriangle dest) {
        FloatTriangleImpl d = (FloatTriangleImpl) dest;
        Float3x4Impl mImpl = (Float3x4Impl) m;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = _r0 * _r1 + (_r2 * _r3 + (_r4 * _r5 + _r6));
        d.v0Y = _r7 * _r1 + (_r8 * _r3 + (_r9 * _r5 + _r10));
        d.v0Z = _r11 * _r1 + (_r12 * _r3 + (_r13 * _r5 + _r14));
        return transform_s7e00c5d1_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /**
     * Piece 2 of {@code transform}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code transform}; reached only through it.
     */
    private FloatTriangle transform_s7e00c5d1_1_fma(FloatTriangleImpl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.v1X = java.lang.Math.fma(_r0, _r15, java.lang.Math.fma(_r2, _r16, java.lang.Math.fma(_r4, _r17, _r6)));
        d.v1Y = java.lang.Math.fma(_r7, _r15, java.lang.Math.fma(_r8, _r16, java.lang.Math.fma(_r9, _r17, _r10)));
        d.v1Z = java.lang.Math.fma(_r11, _r15, java.lang.Math.fma(_r12, _r16, java.lang.Math.fma(_r13, _r17, _r14)));
        d.v2X = java.lang.Math.fma(_r0, _r18, java.lang.Math.fma(_r2, _r19, java.lang.Math.fma(_r4, _r20, _r6)));
        d.v2Y = java.lang.Math.fma(_r7, _r18, java.lang.Math.fma(_r8, _r19, java.lang.Math.fma(_r9, _r20, _r10)));
        d.v2Z = java.lang.Math.fma(_r11, _r18, java.lang.Math.fma(_r12, _r19, java.lang.Math.fma(_r13, _r20, _r14)));
        return d;
    }

    /**
     * Piece 2 of {@code transform}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code transform}; reached only through it.
     */
    private FloatTriangle transform_s7e00c5d1_1_mulAdd(FloatTriangleImpl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.v1X = _r0 * _r15 + (_r2 * _r16 + (_r4 * _r17 + _r6));
        d.v1Y = _r7 * _r15 + (_r8 * _r16 + (_r9 * _r17 + _r10));
        d.v1Z = _r11 * _r15 + (_r12 * _r16 + (_r13 * _r17 + _r14));
        d.v2X = _r0 * _r18 + (_r2 * _r19 + (_r4 * _r20 + _r6));
        d.v2Y = _r7 * _r18 + (_r8 * _r19 + (_r9 * _r20 + _r10));
        d.v2Z = _r11 * _r18 + (_r12 * _r19 + (_r13 * _r20 + _r14));
        return d;
    }

    /**
     * Transform this triangle by {@code m} and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m the transformation matrix to apply
     * @param dest will hold the result
     * @return dest
     */
    public DoubleTriangle transform(Float3x4R m, @Mutated DoubleTriangle dest) {
        Float3x4Impl mImpl = (Float3x4Impl) m;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(m, dest);
        DoubleTriangleImpl d = (DoubleTriangleImpl) dest;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6)));
        d.v0Y = java.lang.Math.fma(_r7, _r1, java.lang.Math.fma(_r8, _r3, java.lang.Math.fma(_r9, _r5, _r10)));
        d.v0Z = java.lang.Math.fma(_r11, _r1, java.lang.Math.fma(_r12, _r3, java.lang.Math.fma(_r13, _r5, _r14)));
        return transform_sa2751ad2_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTriangle transform_mulAdd(Float3x4R m, @Mutated DoubleTriangle dest) {
        DoubleTriangleImpl d = (DoubleTriangleImpl) dest;
        Float3x4Impl mImpl = (Float3x4Impl) m;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = _r0 * _r1 + (_r2 * _r3 + (_r4 * _r5 + _r6));
        d.v0Y = _r7 * _r1 + (_r8 * _r3 + (_r9 * _r5 + _r10));
        d.v0Z = _r11 * _r1 + (_r12 * _r3 + (_r13 * _r5 + _r14));
        return transform_sa2751ad2_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /**
     * Piece 2 of {@code transform}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code transform}; reached only through it.
     */
    private DoubleTriangle transform_sa2751ad2_1_fma(DoubleTriangleImpl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.v1X = java.lang.Math.fma(_r0, _r15, java.lang.Math.fma(_r2, _r16, java.lang.Math.fma(_r4, _r17, _r6)));
        d.v1Y = java.lang.Math.fma(_r7, _r15, java.lang.Math.fma(_r8, _r16, java.lang.Math.fma(_r9, _r17, _r10)));
        d.v1Z = java.lang.Math.fma(_r11, _r15, java.lang.Math.fma(_r12, _r16, java.lang.Math.fma(_r13, _r17, _r14)));
        d.v2X = java.lang.Math.fma(_r0, _r18, java.lang.Math.fma(_r2, _r19, java.lang.Math.fma(_r4, _r20, _r6)));
        d.v2Y = java.lang.Math.fma(_r7, _r18, java.lang.Math.fma(_r8, _r19, java.lang.Math.fma(_r9, _r20, _r10)));
        d.v2Z = java.lang.Math.fma(_r11, _r18, java.lang.Math.fma(_r12, _r19, java.lang.Math.fma(_r13, _r20, _r14)));
        return d;
    }

    /**
     * Piece 2 of {@code transform}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code transform}; reached only through it.
     */
    private DoubleTriangle transform_sa2751ad2_1_mulAdd(DoubleTriangleImpl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.v1X = _r0 * _r15 + (_r2 * _r16 + (_r4 * _r17 + _r6));
        d.v1Y = _r7 * _r15 + (_r8 * _r16 + (_r9 * _r17 + _r10));
        d.v1Z = _r11 * _r15 + (_r12 * _r16 + (_r13 * _r17 + _r14));
        d.v2X = _r0 * _r18 + (_r2 * _r19 + (_r4 * _r20 + _r6));
        d.v2Y = _r7 * _r18 + (_r8 * _r19 + (_r9 * _r20 + _r10));
        d.v2Z = _r11 * _r18 + (_r12 * _r19 + (_r13 * _r20 + _r14));
        return d;
    }

    /**
     * Transform this triangle by {@code m} and store the result in {@code dest}.
     * <p>
     * Only the affine part of {@code m} is used: the last row is assumed to be
     * {@code (0, 0, 0, 1)}, so any projective component is ignored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m the transformation matrix to apply
     * @param dest will hold the result
     * @return dest
     */
    public FloatTriangle transform(Float4x4R m, @Mutated FloatTriangle dest) {
        Float4x4Impl mImpl = (Float4x4Impl) m;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(m, dest);
        FloatTriangleImpl d = (FloatTriangleImpl) dest;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6)));
        d.v0Y = java.lang.Math.fma(_r7, _r1, java.lang.Math.fma(_r8, _r3, java.lang.Math.fma(_r9, _r5, _r10)));
        d.v0Z = java.lang.Math.fma(_r11, _r1, java.lang.Math.fma(_r12, _r3, java.lang.Math.fma(_r13, _r5, _r14)));
        return transform_s7e00c5d1_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTriangle transform_mulAdd(Float4x4R m, @Mutated FloatTriangle dest) {
        FloatTriangleImpl d = (FloatTriangleImpl) dest;
        Float4x4Impl mImpl = (Float4x4Impl) m;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = _r0 * _r1 + (_r2 * _r3 + (_r4 * _r5 + _r6));
        d.v0Y = _r7 * _r1 + (_r8 * _r3 + (_r9 * _r5 + _r10));
        d.v0Z = _r11 * _r1 + (_r12 * _r3 + (_r13 * _r5 + _r14));
        return transform_s7e00c5d1_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /**
     * Transform this triangle by {@code m} and store the result in {@code dest}.
     * <p>
     * Only the affine part of {@code m} is used: the last row is assumed to be
     * {@code (0, 0, 0, 1)}, so any projective component is ignored.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m the transformation matrix to apply
     * @param dest will hold the result
     * @return dest
     */
    public DoubleTriangle transform(Float4x4R m, @Mutated DoubleTriangle dest) {
        Float4x4Impl mImpl = (Float4x4Impl) m;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(m, dest);
        DoubleTriangleImpl d = (DoubleTriangleImpl) dest;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6)));
        d.v0Y = java.lang.Math.fma(_r7, _r1, java.lang.Math.fma(_r8, _r3, java.lang.Math.fma(_r9, _r5, _r10)));
        d.v0Z = java.lang.Math.fma(_r11, _r1, java.lang.Math.fma(_r12, _r3, java.lang.Math.fma(_r13, _r5, _r14)));
        return transform_sa2751ad2_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTriangle transform_mulAdd(Float4x4R m, @Mutated DoubleTriangle dest) {
        DoubleTriangleImpl d = (DoubleTriangleImpl) dest;
        Float4x4Impl mImpl = (Float4x4Impl) m;
        float _r0 = mImpl.m02;
        float _r1 = this.v0Z;
        float _r2 = mImpl.m00;
        float _r3 = this.v0X;
        float _r4 = mImpl.m01;
        float _r5 = this.v0Y;
        float _r6 = mImpl.m03;
        float _r7 = mImpl.m12;
        float _r8 = mImpl.m10;
        float _r9 = mImpl.m11;
        float _r10 = mImpl.m13;
        float _r11 = mImpl.m22;
        float _r12 = mImpl.m20;
        float _r13 = mImpl.m21;
        float _r14 = mImpl.m23;
        float _r15 = this.v1Z;
        float _r16 = this.v1X;
        float _r17 = this.v1Y;
        float _r18 = this.v2Z;
        float _r19 = this.v2X;
        float _r20 = this.v2Y;
        d.v0X = _r0 * _r1 + (_r2 * _r3 + (_r4 * _r5 + _r6));
        d.v0Y = _r7 * _r1 + (_r8 * _r3 + (_r9 * _r5 + _r10));
        d.v0Z = _r11 * _r1 + (_r12 * _r3 + (_r13 * _r5 + _r14));
        return transform_sa2751ad2_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /**
     * Compute the area of this triangle.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the area of this triangle
     */
    public float area() {
        if (!org.joml2.internal.FmaSwitch.ON) return area_mulAdd();
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        float _t15 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        float _t16 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        float _t18 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16));
        if (!(_ct0 > java.lang.Math.fma(_t18, _t18, 1.1754944E-38f) && _ct0 < Float.POSITIVE_INFINITY)) return area_degenerate_fma();
        return 0.5f * (float) java.lang.Math.sqrt(_ct0);
    }

    /** {@code area} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private float area_mulAdd() {
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = _t0 * _t1 - _t2 * _t3;
        float _t15 = _t2 * _t4 - _t5 * _t1;
        float _t16 = _t5 * _t3 - _t0 * _t4;
        float _t18 = (_t5 * _t4 + (_t0 * _t3 + _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = _t14 * _t14 + (_t15 * _t15 + _t16 * _t16);
        if (!(_ct0 > _t18 * _t18 + 1.1754944E-38f && _ct0 < Float.POSITIVE_INFINITY)) return area_degenerate_mulAdd();
        return 0.5f * (float) java.lang.Math.sqrt(_ct0);
    }

    /**
     * Out-of-range path of {@code area}: its methods leave here when the edges are nearly parallel
     * or the squared normal length is zero, NaN or outside the normal floating-point range; reached
     * only through them.
     */
    private float area_degenerate_fma() {
        float _t0 = (float) detCold(this.v0Y, this.v1Y, this.v2Y, this.v0Z, this.v1Z, this.v2Z, 1.0f, 1.0f, 1.0f);
        float _t1 = (float) detCold(this.v0Z, this.v1Z, this.v2Z, this.v0X, this.v1X, this.v2X, 1.0f, 1.0f, 1.0f);
        float _t2 = (float) detCold(this.v0X, this.v1X, this.v2X, this.v0Y, this.v1Y, this.v2Y, 1.0f, 1.0f, 1.0f);
        float _t3 = unitScale(_t0, _t1, _t2);
        float _t7 = _t3 * _t2;
        float _t8 = _t3 * _t0;
        float _t9 = _t3 * _t1;
        return (float) java.lang.Math.sqrt(java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, _t9 * _t9))) / (_t3 + _t3);
    }

    /**
     * Out-of-range path of {@code area}: its methods leave here when the edges are nearly parallel
     * or the squared normal length is zero, NaN or outside the normal floating-point range; reached
     * only through them.
     */
    private float area_degenerate_mulAdd() {
        float _t0 = (float) detCold(this.v0Y, this.v1Y, this.v2Y, this.v0Z, this.v1Z, this.v2Z, 1.0f, 1.0f, 1.0f);
        float _t1 = (float) detCold(this.v0Z, this.v1Z, this.v2Z, this.v0X, this.v1X, this.v2X, 1.0f, 1.0f, 1.0f);
        float _t2 = (float) detCold(this.v0X, this.v1X, this.v2X, this.v0Y, this.v1Y, this.v2Y, 1.0f, 1.0f, 1.0f);
        float _t3 = unitScale(_t0, _t1, _t2);
        float _t7 = _t3 * _t2;
        float _t8 = _t3 * _t0;
        float _t9 = _t3 * _t1;
        return (float) java.lang.Math.sqrt(_t7 * _t7 + (_t8 * _t8 + _t9 * _t9)) / (_t3 + _t3);
    }

    /**
     * Compute the barycentric coordinates of the given point with respect to this triangle and
     * store the result in {@code dest}.
     * <p>
     * The three components weight the triangle's first, second and third vertex respectively and
     * sum to 1. A point that is not coplanar with the triangle yields the coordinates of its
     * orthogonal projection onto the triangle's plane. The weights are formed with the
     * cross-product form (areas of the sub-triangles against the triangle's normal), which stays
     * accurate for thin triangles.
     * <p>
     * Valid input: this triangle must be non-degenerate.
     *
     * @param p the point whose barycentric coordinates to compute
     * @param dest will hold the result
     * @return dest
     */
    public Float3 barycentric(Float3R p, @Mutated Float3 dest) {
        Float3Impl pImpl = (Float3Impl) p;
        float pX = pImpl.x;
        float pY = pImpl.y;
        float pZ = pImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return barycentric_mulAdd(pX, pY, pZ, dest);
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = java.lang.Math.fma(_t4, _t1, -(_t5 * _t3));
        float _t32 = java.lang.Math.fma(_t5, _t6, -(_t8 * _t1));
        float _t34 = java.lang.Math.fma(_t8, _t3, -(_t4 * _t6));
        return barycentric_s2df94b79_1_fma(pX, pY, pZ, dest, (Float3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, java.lang.Math.fma(_t8, _t6, java.lang.Math.fma(_t4, _t3, _t5 * _t1)) * 2.3841858E-7f, java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t32, _t32, _t34 * _t34)));
    }

    /**
     * Compute the barycentric coordinates of the given point with respect to this triangle and
     * store the result in {@code dest}.
     * <p>
     * The three components weight the triangle's first, second and third vertex respectively and
     * sum to 1. A point that is not coplanar with the triangle yields the coordinates of its
     * orthogonal projection onto the triangle's plane. The weights are formed with the
     * cross-product form (areas of the sub-triangles against the triangle's normal), which stays
     * accurate for thin triangles.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: this triangle must be non-degenerate.
     *
     * @param p the point whose barycentric coordinates to compute
     * @param dest will hold the result
     * @return dest
     */
    public Double3 barycentric(Float3R p, @Mutated Double3 dest) {
        Float3Impl pImpl = (Float3Impl) p;
        float pX = pImpl.x;
        float pY = pImpl.y;
        float pZ = pImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return barycentric_mulAdd(pX, pY, pZ, dest);
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = java.lang.Math.fma(_t4, _t1, -(_t5 * _t3));
        float _t32 = java.lang.Math.fma(_t5, _t6, -(_t8 * _t1));
        float _t34 = java.lang.Math.fma(_t8, _t3, -(_t4 * _t6));
        return barycentric_s65efdde6_1_fma(pX, pY, pZ, dest, (Double3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, java.lang.Math.fma(_t8, _t6, java.lang.Math.fma(_t4, _t3, _t5 * _t1)) * 2.3841858E-7f, java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t32, _t32, _t34 * _t34)));
    }

    /**
     * Compute the barycentric coordinates of the given point with respect to this triangle and
     * store the result in {@code dest}.
     * <p>
     * The three components weight the triangle's first, second and third vertex respectively and
     * sum to 1. A point that is not coplanar with the triangle yields the coordinates of its
     * orthogonal projection onto the triangle's plane. The weights are formed with the
     * cross-product form (areas of the sub-triangles against the triangle's normal), which stays
     * accurate for thin triangles.
     * <p>
     * Valid input: this triangle must be non-degenerate.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest will hold the result
     * @return dest
     */
    public Float3 barycentric(float pX, float pY, float pZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return barycentric_mulAdd(pX, pY, pZ, dest);
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = java.lang.Math.fma(_t4, _t1, -(_t5 * _t3));
        float _t32 = java.lang.Math.fma(_t5, _t6, -(_t8 * _t1));
        float _t34 = java.lang.Math.fma(_t8, _t3, -(_t4 * _t6));
        return barycentric_s2df94b79_1_fma(pX, pY, pZ, dest, (Float3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, java.lang.Math.fma(_t8, _t6, java.lang.Math.fma(_t4, _t3, _t5 * _t1)) * 2.3841858E-7f, java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t32, _t32, _t34 * _t34)));
    }

    /** {@code barycentric} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 barycentric_mulAdd(float pX, float pY, float pZ, @Mutated Float3 dest) {
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = _t4 * _t1 - _t5 * _t3;
        float _t32 = _t5 * _t6 - _t8 * _t1;
        float _t34 = _t8 * _t3 - _t4 * _t6;
        return barycentric_s2df94b79_1_mulAdd(pX, pY, pZ, dest, (Float3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, (_t8 * _t6 + (_t4 * _t3 + _t5 * _t1)) * 2.3841858E-7f, _t30 * _t30 + (_t32 * _t32 + _t34 * _t34));
    }

    /** Piece 2 of {@code barycentric}, split to fit the inline budget; reached only through it. */
    private Float3 barycentric_s2df94b79_1_fma(float pX, float pY, float pZ, Float3 dest, Float3Impl d, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t30, float _t32, float _t34, float _t39, float _t52) {
        if (!(_t52 > java.lang.Math.fma(_t39, _t39, 1.1754944E-38f) && _t52 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t52_inv = 1.0f / _t52;
        float _ct0 = java.lang.Math.fma(java.lang.Math.fma(_t0, _t1, -_t2 * _t3), _t30, java.lang.Math.fma(java.lang.Math.fma(_t2, _t6, -_t7 * _t1), _t32, java.lang.Math.fma(_t7, _t3, -(_t0 * _t6)) * _t34));
        if (!(_ct0 > Float.NEGATIVE_INFINITY && _ct0 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t53 = _ct0 * _t52_inv;
        float _ct1 = java.lang.Math.fma(java.lang.Math.fma(_t2, _t4, -(_t0 * _t5)), _t30, java.lang.Math.fma(java.lang.Math.fma(_t0, _t8, -_t7 * _t4), _t34, java.lang.Math.fma(_t7, _t5, -_t2 * _t8) * _t32));
        if (!(_ct1 > Float.NEGATIVE_INFINITY && _ct1 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t54 = _ct1 * _t52_inv;
        d.x = 1.0f - _t53 - _t54;
        d.y = _t53;
        d.z = _t54;
        return d;
    }

    /** Piece 2 of {@code barycentric}, split to fit the inline budget; reached only through it. */
    private Float3 barycentric_s2df94b79_1_mulAdd(float pX, float pY, float pZ, Float3 dest, Float3Impl d, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t30, float _t32, float _t34, float _t39, float _t52) {
        if (!(_t52 > _t39 * _t39 + 1.1754944E-38f && _t52 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t52_inv = 1.0f / _t52;
        float _ct0 = (_t0 * _t1 - _t2 * _t3) * _t30 + ((_t2 * _t6 - _t7 * _t1) * _t32 + (_t7 * _t3 - _t0 * _t6) * _t34);
        if (!(_ct0 > Float.NEGATIVE_INFINITY && _ct0 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t53 = _ct0 * _t52_inv;
        float _ct1 = (_t2 * _t4 - _t0 * _t5) * _t30 + ((_t0 * _t8 - _t7 * _t4) * _t34 + (_t7 * _t5 - _t2 * _t8) * _t32);
        if (!(_ct1 > Float.NEGATIVE_INFINITY && _ct1 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t54 = _ct1 * _t52_inv;
        d.x = 1.0f - _t53 - _t54;
        d.y = _t53;
        d.z = _t54;
        return d;
    }

    /**
     * Compute the barycentric coordinates of the given point with respect to this triangle and
     * store the result in {@code dest}.
     * <p>
     * The three components weight the triangle's first, second and third vertex respectively and
     * sum to 1. A point that is not coplanar with the triangle yields the coordinates of its
     * orthogonal projection onto the triangle's plane. The weights are formed with the
     * cross-product form (areas of the sub-triangles against the triangle's normal), which stays
     * accurate for thin triangles.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: this triangle must be non-degenerate.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest will hold the result
     * @return dest
     */
    public Double3 barycentric(float pX, float pY, float pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return barycentric_mulAdd(pX, pY, pZ, dest);
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = java.lang.Math.fma(_t4, _t1, -(_t5 * _t3));
        float _t32 = java.lang.Math.fma(_t5, _t6, -(_t8 * _t1));
        float _t34 = java.lang.Math.fma(_t8, _t3, -(_t4 * _t6));
        return barycentric_s65efdde6_1_fma(pX, pY, pZ, dest, (Double3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, java.lang.Math.fma(_t8, _t6, java.lang.Math.fma(_t4, _t3, _t5 * _t1)) * 2.3841858E-7f, java.lang.Math.fma(_t30, _t30, java.lang.Math.fma(_t32, _t32, _t34 * _t34)));
    }

    /** {@code barycentric} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 barycentric_mulAdd(float pX, float pY, float pZ, @Mutated Double3 dest) {
        float _t1 = this.v2Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v1X - this.v0X;
        float _t5 = this.v1Y - this.v0Y;
        float _t6 = this.v2Z - this.v0Z;
        float _t8 = this.v1Z - this.v0Z;
        float _t30 = _t4 * _t1 - _t5 * _t3;
        float _t32 = _t5 * _t6 - _t8 * _t1;
        float _t34 = _t8 * _t3 - _t4 * _t6;
        return barycentric_s65efdde6_1_mulAdd(pX, pY, pZ, dest, (Double3Impl) dest, pX - this.v0X, _t1, pY - this.v0Y, _t3, _t4, _t5, _t6, pZ - this.v0Z, _t8, _t30, _t32, _t34, (_t8 * _t6 + (_t4 * _t3 + _t5 * _t1)) * 2.3841858E-7f, _t30 * _t30 + (_t32 * _t32 + _t34 * _t34));
    }

    /** Piece 2 of {@code barycentric}, split to fit the inline budget; reached only through it. */
    private Double3 barycentric_s65efdde6_1_fma(float pX, float pY, float pZ, Double3 dest, Double3Impl d, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t30, float _t32, float _t34, float _t39, float _t52) {
        if (!(_t52 > java.lang.Math.fma(_t39, _t39, 1.1754944E-38f) && _t52 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t52_inv = 1.0f / _t52;
        float _ct0 = java.lang.Math.fma(java.lang.Math.fma(_t0, _t1, -_t2 * _t3), _t30, java.lang.Math.fma(java.lang.Math.fma(_t2, _t6, -_t7 * _t1), _t32, java.lang.Math.fma(_t7, _t3, -(_t0 * _t6)) * _t34));
        if (!(_ct0 > Float.NEGATIVE_INFINITY && _ct0 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t53 = _ct0 * _t52_inv;
        float _ct1 = java.lang.Math.fma(java.lang.Math.fma(_t2, _t4, -(_t0 * _t5)), _t30, java.lang.Math.fma(java.lang.Math.fma(_t0, _t8, -_t7 * _t4), _t34, java.lang.Math.fma(_t7, _t5, -_t2 * _t8) * _t32));
        if (!(_ct1 > Float.NEGATIVE_INFINITY && _ct1 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_fma(pX, pY, pZ, dest);
        float _t54 = _ct1 * _t52_inv;
        d.x = 1.0f - _t53 - _t54;
        d.y = _t53;
        d.z = _t54;
        return d;
    }

    /** Piece 2 of {@code barycentric}, split to fit the inline budget; reached only through it. */
    private Double3 barycentric_s65efdde6_1_mulAdd(float pX, float pY, float pZ, Double3 dest, Double3Impl d, float _t0, float _t1, float _t2, float _t3, float _t4, float _t5, float _t6, float _t7, float _t8, float _t30, float _t32, float _t34, float _t39, float _t52) {
        if (!(_t52 > _t39 * _t39 + 1.1754944E-38f && _t52 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t52_inv = 1.0f / _t52;
        float _ct0 = (_t0 * _t1 - _t2 * _t3) * _t30 + ((_t2 * _t6 - _t7 * _t1) * _t32 + (_t7 * _t3 - _t0 * _t6) * _t34);
        if (!(_ct0 > Float.NEGATIVE_INFINITY && _ct0 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t53 = _ct0 * _t52_inv;
        float _ct1 = (_t2 * _t4 - _t0 * _t5) * _t30 + ((_t0 * _t8 - _t7 * _t4) * _t34 + (_t7 * _t5 - _t2 * _t8) * _t32);
        if (!(_ct1 > Float.NEGATIVE_INFINITY && _ct1 < Float.POSITIVE_INFINITY)) return barycentric_degenerate_mulAdd(pX, pY, pZ, dest);
        float _t54 = _ct1 * _t52_inv;
        d.x = 1.0f - _t53 - _t54;
        d.y = _t53;
        d.z = _t54;
        return d;
    }

    /**
     * Out-of-range path of {@code barycentric}: its methods leave here when the edges are nearly
     * parallel or the squared normal length is zero, NaN or outside the normal floating-point
     * range; reached only through them.
     */
    private Float3 barycentric_degenerate_fma(float pX, float pY, float pZ, @Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        float _r0 = this.v0X;
        float _r1 = this.v0Y;
        float _r2 = this.v0Z;
        float _r3 = this.v1X;
        float _r4 = this.v1Y;
        float _r5 = this.v1Z;
        float _r6 = this.v2X;
        float _r7 = this.v2Y;
        float _r8 = this.v2Z;
        float _t29 = barycentric_degenerate_s7fdf5c50_1(pX, pY, pZ, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8);
        float _t42 = _r1 * _t29;
        float _t43 = _r4 * _t29;
        float _t44 = _r7 * _t29;
        float _t45 = _r2 * _t29;
        float _t46 = _r5 * _t29;
        float _t47 = _r8 * _t29;
        d.z = barycentric_degenerate_s7fdf5c50_2_fma(d, _t42, _t43, _t44, _t45, _t46, _t47, (_r0 * _t29), (_r3 * _t29), (_r6 * _t29), (pX * _t29), (pY * _t29), (pZ * _t29), ((float) detCold(_t42, _t43, _t44, _t45, _t46, _t47, 1.0f, 1.0f, 1.0f)));
        return d;
    }

    /**
     * Out-of-range path of {@code barycentric}: its methods leave here when the edges are nearly
     * parallel or the squared normal length is zero, NaN or outside the normal floating-point
     * range; reached only through them.
     */
    private Float3 barycentric_degenerate_mulAdd(float pX, float pY, float pZ, @Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        float _r0 = this.v0X;
        float _r1 = this.v0Y;
        float _r2 = this.v0Z;
        float _r3 = this.v1X;
        float _r4 = this.v1Y;
        float _r5 = this.v1Z;
        float _r6 = this.v2X;
        float _r7 = this.v2Y;
        float _r8 = this.v2Z;
        float _t29 = barycentric_degenerate_s7fdf5c50_1(pX, pY, pZ, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8);
        float _t42 = _r1 * _t29;
        float _t43 = _r4 * _t29;
        float _t44 = _r7 * _t29;
        float _t45 = _r2 * _t29;
        float _t46 = _r5 * _t29;
        float _t47 = _r8 * _t29;
        d.z = barycentric_degenerate_s7fdf5c50_2_mulAdd(d, _t42, _t43, _t44, _t45, _t46, _t47, (_r0 * _t29), (_r3 * _t29), (_r6 * _t29), (pX * _t29), (pY * _t29), (pZ * _t29), ((float) detCold(_t42, _t43, _t44, _t45, _t46, _t47, 1.0f, 1.0f, 1.0f)));
        return d;
    }

    /**
     * Part 1 of {@code barycentric_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code barycentric}; reached only through it.
     */
    private float barycentric_degenerate_s7fdf5c50_1(float pX, float pY, float pZ, float _r0, float _r1, float _r2, float _r3, float _r4, float _r5, float _r6, float _r7, float _r8) {
        return Math.min(8.507059E37f, unitScale(Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_r0), java.lang.Math.abs(_r1))), java.lang.Math.abs(Math.max(java.lang.Math.abs(_r2), java.lang.Math.abs(_r3)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_r4), java.lang.Math.abs(_r5))), java.lang.Math.abs(Math.max(java.lang.Math.abs(_r6), java.lang.Math.abs(_r7)))), Math.max(java.lang.Math.abs(Math.max(java.lang.Math.abs(_r8), java.lang.Math.abs(pX))), java.lang.Math.abs(Math.max(java.lang.Math.abs(pY), java.lang.Math.abs(pZ))))) * 1.1529215E18f);
    }

    /** Part 2 of {@code barycentric_degenerate}, split to fit the inline budget; reached only through it. */
    private float barycentric_degenerate_s7fdf5c50_2_fma(Float3Impl d, float _t42, float _t43, float _t44, float _t45, float _t46, float _t47, float _t48, float _t49, float _t50, float _t51, float _t52, float _t53, float _t54) {
        float _t55 = (float) detCold(_t45, _t46, _t47, _t48, _t49, _t50, 1.0f, 1.0f, 1.0f);
        float _t56 = (float) detCold(_t48, _t49, _t50, _t42, _t43, _t44, 1.0f, 1.0f, 1.0f);
        float _t63 = unitScale(_t54, _t55, _t56);
        float _t67 = _t63 * _t56;
        float _t68 = _t63 * _t54;
        float _t69 = _t63 * _t55;
        float _t77_inv = 1.0f / java.lang.Math.fma(_t67, _t56, java.lang.Math.fma(_t68, _t54, _t69 * _t55));
        float _t79 = java.lang.Math.fma(_t67, (float) detCold(_t48, _t51, _t50, _t42, _t52, _t44, 1.0f, 1.0f, 1.0f), java.lang.Math.fma(_t68, (float) detCold(_t42, _t52, _t44, _t45, _t53, _t47, 1.0f, 1.0f, 1.0f), _t69 * (float) detCold(_t45, _t53, _t47, _t48, _t51, _t50, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        float _t80 = java.lang.Math.fma(_t67, (float) detCold(_t48, _t49, _t51, _t42, _t43, _t52, 1.0f, 1.0f, 1.0f), java.lang.Math.fma(_t68, (float) detCold(_t42, _t43, _t52, _t45, _t46, _t53, 1.0f, 1.0f, 1.0f), _t69 * (float) detCold(_t45, _t46, _t53, _t48, _t49, _t51, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        d.x = 1.0f - _t79 - _t80;
        d.y = _t79;
        return _t80;
    }

    /** Part 2 of {@code barycentric_degenerate}, split to fit the inline budget; reached only through it. */
    private float barycentric_degenerate_s7fdf5c50_2_mulAdd(Float3Impl d, float _t42, float _t43, float _t44, float _t45, float _t46, float _t47, float _t48, float _t49, float _t50, float _t51, float _t52, float _t53, float _t54) {
        float _t55 = (float) detCold(_t45, _t46, _t47, _t48, _t49, _t50, 1.0f, 1.0f, 1.0f);
        float _t56 = (float) detCold(_t48, _t49, _t50, _t42, _t43, _t44, 1.0f, 1.0f, 1.0f);
        float _t63 = unitScale(_t54, _t55, _t56);
        float _t67 = _t63 * _t56;
        float _t68 = _t63 * _t54;
        float _t69 = _t63 * _t55;
        float _t77_inv = 1.0f / (_t67 * _t56 + (_t68 * _t54 + _t69 * _t55));
        float _t79 = (_t67 * (float) detCold(_t48, _t51, _t50, _t42, _t52, _t44, 1.0f, 1.0f, 1.0f) + (_t68 * (float) detCold(_t42, _t52, _t44, _t45, _t53, _t47, 1.0f, 1.0f, 1.0f) + _t69 * (float) detCold(_t45, _t53, _t47, _t48, _t51, _t50, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        float _t80 = (_t67 * (float) detCold(_t48, _t49, _t51, _t42, _t43, _t52, 1.0f, 1.0f, 1.0f) + (_t68 * (float) detCold(_t42, _t43, _t52, _t45, _t46, _t53, 1.0f, 1.0f, 1.0f) + _t69 * (float) detCold(_t45, _t46, _t53, _t48, _t49, _t51, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        d.x = 1.0f - _t79 - _t80;
        d.y = _t79;
        return _t80;
    }

    /**
     * Out-of-range path of {@code barycentric}: its methods leave here when the edges are nearly
     * parallel or the squared normal length is zero, NaN or outside the normal floating-point
     * range; reached only through them.
     */
    private Double3 barycentric_degenerate_fma(float pX, float pY, float pZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        float _r0 = this.v0X;
        float _r1 = this.v0Y;
        float _r2 = this.v0Z;
        float _r3 = this.v1X;
        float _r4 = this.v1Y;
        float _r5 = this.v1Z;
        float _r6 = this.v2X;
        float _r7 = this.v2Y;
        float _r8 = this.v2Z;
        float _t29 = barycentric_degenerate_s7fdf5c50_1(pX, pY, pZ, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8);
        float _t42 = _r1 * _t29;
        float _t43 = _r4 * _t29;
        float _t44 = _r7 * _t29;
        float _t45 = _r2 * _t29;
        float _t46 = _r5 * _t29;
        float _t47 = _r8 * _t29;
        d.z = barycentric_degenerate_sf3374b25_2_fma(d, _t42, _t43, _t44, _t45, _t46, _t47, (_r0 * _t29), (_r3 * _t29), (_r6 * _t29), (pX * _t29), (pY * _t29), (pZ * _t29), ((float) detCold(_t42, _t43, _t44, _t45, _t46, _t47, 1.0f, 1.0f, 1.0f)));
        return d;
    }

    /**
     * Out-of-range path of {@code barycentric}: its methods leave here when the edges are nearly
     * parallel or the squared normal length is zero, NaN or outside the normal floating-point
     * range; reached only through them.
     */
    private Double3 barycentric_degenerate_mulAdd(float pX, float pY, float pZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        float _r0 = this.v0X;
        float _r1 = this.v0Y;
        float _r2 = this.v0Z;
        float _r3 = this.v1X;
        float _r4 = this.v1Y;
        float _r5 = this.v1Z;
        float _r6 = this.v2X;
        float _r7 = this.v2Y;
        float _r8 = this.v2Z;
        float _t29 = barycentric_degenerate_s7fdf5c50_1(pX, pY, pZ, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8);
        float _t42 = _r1 * _t29;
        float _t43 = _r4 * _t29;
        float _t44 = _r7 * _t29;
        float _t45 = _r2 * _t29;
        float _t46 = _r5 * _t29;
        float _t47 = _r8 * _t29;
        d.z = barycentric_degenerate_sf3374b25_2_mulAdd(d, _t42, _t43, _t44, _t45, _t46, _t47, (_r0 * _t29), (_r3 * _t29), (_r6 * _t29), (pX * _t29), (pY * _t29), (pZ * _t29), ((float) detCold(_t42, _t43, _t44, _t45, _t46, _t47, 1.0f, 1.0f, 1.0f)));
        return d;
    }

    /** Part 2 of {@code barycentric_degenerate}, split to fit the inline budget; reached only through it. */
    private float barycentric_degenerate_sf3374b25_2_fma(Double3Impl d, float _t42, float _t43, float _t44, float _t45, float _t46, float _t47, float _t48, float _t49, float _t50, float _t51, float _t52, float _t53, float _t54) {
        float _t55 = (float) detCold(_t45, _t46, _t47, _t48, _t49, _t50, 1.0f, 1.0f, 1.0f);
        float _t56 = (float) detCold(_t48, _t49, _t50, _t42, _t43, _t44, 1.0f, 1.0f, 1.0f);
        float _t63 = unitScale(_t54, _t55, _t56);
        float _t67 = _t63 * _t56;
        float _t68 = _t63 * _t54;
        float _t69 = _t63 * _t55;
        float _t77_inv = 1.0f / java.lang.Math.fma(_t67, _t56, java.lang.Math.fma(_t68, _t54, _t69 * _t55));
        float _t79 = java.lang.Math.fma(_t67, (float) detCold(_t48, _t51, _t50, _t42, _t52, _t44, 1.0f, 1.0f, 1.0f), java.lang.Math.fma(_t68, (float) detCold(_t42, _t52, _t44, _t45, _t53, _t47, 1.0f, 1.0f, 1.0f), _t69 * (float) detCold(_t45, _t53, _t47, _t48, _t51, _t50, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        float _t80 = java.lang.Math.fma(_t67, (float) detCold(_t48, _t49, _t51, _t42, _t43, _t52, 1.0f, 1.0f, 1.0f), java.lang.Math.fma(_t68, (float) detCold(_t42, _t43, _t52, _t45, _t46, _t53, 1.0f, 1.0f, 1.0f), _t69 * (float) detCold(_t45, _t46, _t53, _t48, _t49, _t51, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        d.x = 1.0f - _t79 - _t80;
        d.y = _t79;
        return _t80;
    }

    /** Part 2 of {@code barycentric_degenerate}, split to fit the inline budget; reached only through it. */
    private float barycentric_degenerate_sf3374b25_2_mulAdd(Double3Impl d, float _t42, float _t43, float _t44, float _t45, float _t46, float _t47, float _t48, float _t49, float _t50, float _t51, float _t52, float _t53, float _t54) {
        float _t55 = (float) detCold(_t45, _t46, _t47, _t48, _t49, _t50, 1.0f, 1.0f, 1.0f);
        float _t56 = (float) detCold(_t48, _t49, _t50, _t42, _t43, _t44, 1.0f, 1.0f, 1.0f);
        float _t63 = unitScale(_t54, _t55, _t56);
        float _t67 = _t63 * _t56;
        float _t68 = _t63 * _t54;
        float _t69 = _t63 * _t55;
        float _t77_inv = 1.0f / (_t67 * _t56 + (_t68 * _t54 + _t69 * _t55));
        float _t79 = (_t67 * (float) detCold(_t48, _t51, _t50, _t42, _t52, _t44, 1.0f, 1.0f, 1.0f) + (_t68 * (float) detCold(_t42, _t52, _t44, _t45, _t53, _t47, 1.0f, 1.0f, 1.0f) + _t69 * (float) detCold(_t45, _t53, _t47, _t48, _t51, _t50, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        float _t80 = (_t67 * (float) detCold(_t48, _t49, _t51, _t42, _t43, _t52, 1.0f, 1.0f, 1.0f) + (_t68 * (float) detCold(_t42, _t43, _t52, _t45, _t46, _t53, 1.0f, 1.0f, 1.0f) + _t69 * (float) detCold(_t45, _t46, _t53, _t48, _t49, _t51, 1.0f, 1.0f, 1.0f))) * _t77_inv;
        d.x = 1.0f - _t79 - _t80;
        d.y = _t79;
        return _t80;
    }

    /**
     * Get the centroid (the average of the vertices) of this triangle and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float3 getCentroid(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        d.x = 0.33333334f * this.v0X + 0.33333334f * this.v1X + 0.33333334f * this.v2X;
        d.y = 0.33333334f * this.v0Y + 0.33333334f * this.v1Y + 0.33333334f * this.v2Y;
        d.z = 0.33333334f * this.v0Z + 0.33333334f * this.v1Z + 0.33333334f * this.v2Z;
        return d;
    }

    /**
     * Get the centroid (the average of the vertices) of this triangle and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double3 getCentroid(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = 0.33333334f * this.v0X + 0.33333334f * this.v1X + 0.33333334f * this.v2X;
        d.y = 0.33333334f * this.v0Y + 0.33333334f * this.v1Y + 0.33333334f * this.v2Y;
        d.z = 0.33333334f * this.v0Z + 0.33333334f * this.v1Z + 0.33333334f * this.v2Z;
        return d;
    }

    /**
     * Get the normal of this triangle, i.e. the cross product {@code (v1 - v0) x (v2 - v0)} (not
     * unit length: its length is twice the triangle's area) and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float3 getNormal(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getNormal_mulAdd(dest);
        Float3Impl d = (Float3Impl) dest;
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        float _t15 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        float _t16 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        float _t18 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16));
        if (!(_ct0 > java.lang.Math.fma(_t18, _t18, 1.1754944E-38f) && _ct0 < Float.POSITIVE_INFINITY)) return getNormal_degenerate(dest);
        d.x = _ct0 != 0.0f ? _t15 : 0.0f;
        d.y = _t16;
        d.z = _t14;
        return d;
    }

    /** {@code getNormal} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getNormal_mulAdd(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = _t0 * _t1 - _t2 * _t3;
        float _t15 = _t2 * _t4 - _t5 * _t1;
        float _t16 = _t5 * _t3 - _t0 * _t4;
        float _t18 = (_t5 * _t4 + (_t0 * _t3 + _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = _t14 * _t14 + (_t15 * _t15 + _t16 * _t16);
        if (!(_ct0 > _t18 * _t18 + 1.1754944E-38f && _ct0 < Float.POSITIVE_INFINITY)) return getNormal_degenerate(dest);
        d.x = _ct0 != 0.0f ? _t15 : 0.0f;
        d.y = _t16;
        d.z = _t14;
        return d;
    }

    /**
     * Get the normal of this triangle, i.e. the cross product {@code (v1 - v0) x (v2 - v0)} (not
     * unit length: its length is twice the triangle's area) and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double3 getNormal(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getNormal_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = java.lang.Math.fma(_t0, _t1, -(_t2 * _t3));
        float _t15 = java.lang.Math.fma(_t2, _t4, -(_t5 * _t1));
        float _t16 = java.lang.Math.fma(_t5, _t3, -(_t0 * _t4));
        float _t18 = java.lang.Math.fma(_t5, _t4, java.lang.Math.fma(_t0, _t3, _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16));
        if (!(_ct0 > java.lang.Math.fma(_t18, _t18, 1.1754944E-38f) && _ct0 < Float.POSITIVE_INFINITY)) return getNormal_degenerate(dest);
        d.x = _ct0 != 0.0f ? _t15 : 0.0f;
        d.y = _t16;
        d.z = _t14;
        return d;
    }

    /** {@code getNormal} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getNormal_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        float _t0 = this.v1X - this.v0X;
        float _t1 = this.v2Y - this.v0Y;
        float _t2 = this.v1Y - this.v0Y;
        float _t3 = this.v2X - this.v0X;
        float _t4 = this.v2Z - this.v0Z;
        float _t5 = this.v1Z - this.v0Z;
        float _t14 = _t0 * _t1 - _t2 * _t3;
        float _t15 = _t2 * _t4 - _t5 * _t1;
        float _t16 = _t5 * _t3 - _t0 * _t4;
        float _t18 = (_t5 * _t4 + (_t0 * _t3 + _t2 * _t1)) * 2.3841858E-7f;
        float _ct0 = _t14 * _t14 + (_t15 * _t15 + _t16 * _t16);
        if (!(_ct0 > _t18 * _t18 + 1.1754944E-38f && _ct0 < Float.POSITIVE_INFINITY)) return getNormal_degenerate(dest);
        d.x = _ct0 != 0.0f ? _t15 : 0.0f;
        d.y = _t16;
        d.z = _t14;
        return d;
    }

    /**
     * Recompute the normal from the original vertices when the edges are nearly parallel or the
     * squared normal length is out of range.
     */
    private Float3 getNormal_degenerate(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        d.x = (float) detCold(this.v0Y, this.v1Y, this.v2Y, this.v0Z, this.v1Z, this.v2Z, 1.0f, 1.0f, 1.0f);
        d.y = (float) detCold(this.v0Z, this.v1Z, this.v2Z, this.v0X, this.v1X, this.v2X, 1.0f, 1.0f, 1.0f);
        d.z = (float) detCold(this.v0X, this.v1X, this.v2X, this.v0Y, this.v1Y, this.v2Y, 1.0f, 1.0f, 1.0f);
        return d;
    }

    /**
     * Recompute the normal from the original vertices when the edges are nearly parallel or the
     * squared normal length is out of range.
     */
    private Double3 getNormal_degenerate(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = (float) detCold(this.v0Y, this.v1Y, this.v2Y, this.v0Z, this.v1Z, this.v2Z, 1.0f, 1.0f, 1.0f);
        d.y = (float) detCold(this.v0Z, this.v1Z, this.v2Z, this.v0X, this.v1X, this.v2X, 1.0f, 1.0f, 1.0f);
        d.z = (float) detCold(this.v0X, this.v1X, this.v2X, this.v0Y, this.v1Y, this.v2Y, 1.0f, 1.0f, 1.0f);
        return d;
    }

    /**
     * Get the first vertex of this triangle and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float3 getV0(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        d.x = this.v0X;
        d.y = this.v0Y;
        d.z = this.v0Z;
        return d;
    }

    /**
     * Get the first vertex of this triangle and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double3 getV0(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = this.v0X;
        d.y = this.v0Y;
        d.z = this.v0Z;
        return d;
    }

    /**
     * Get the second vertex of this triangle and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float3 getV1(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        d.x = this.v1X;
        d.y = this.v1Y;
        d.z = this.v1Z;
        return d;
    }

    /**
     * Get the second vertex of this triangle and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double3 getV1(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = this.v1X;
        d.y = this.v1Y;
        d.z = this.v1Z;
        return d;
    }

    /**
     * Get the third vertex of this triangle and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float3 getV2(@Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        d.x = this.v2X;
        d.y = this.v2Y;
        d.z = this.v2Z;
        return d;
    }

    /**
     * Get the third vertex of this triangle and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double3 getV2(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = this.v2X;
        d.y = this.v2Y;
        d.z = this.v2Z;
        return d;
    }

    public float v0X() { return this.v0X; }
    public float v0Y() { return this.v0Y; }
    public float v0Z() { return this.v0Z; }
    public float v1X() { return this.v1X; }
    public float v1Y() { return this.v1Y; }
    public float v1Z() { return this.v1Z; }
    public float v2X() { return this.v2X; }
    public float v2Y() { return this.v2Y; }
    public float v2Z() { return this.v2Z; }

    @Override public String toString() {
        return "FloatTriangle(" + this.v0X + ", " + this.v0Y + ", " + this.v0Z + ", " + this.v1X + ", " + this.v1Y + ", " + this.v1Z + ", " + this.v2X + ", " + this.v2Y + ", " + this.v2Z + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FloatTriangleImpl)) return false;
        FloatTriangleImpl o = (FloatTriangleImpl) obj;
        return Float.floatToIntBits(v0X) == Float.floatToIntBits(o.v0X)
            && Float.floatToIntBits(v0Y) == Float.floatToIntBits(o.v0Y)
            && Float.floatToIntBits(v0Z) == Float.floatToIntBits(o.v0Z)
            && Float.floatToIntBits(v1X) == Float.floatToIntBits(o.v1X)
            && Float.floatToIntBits(v1Y) == Float.floatToIntBits(o.v1Y)
            && Float.floatToIntBits(v1Z) == Float.floatToIntBits(o.v1Z)
            && Float.floatToIntBits(v2X) == Float.floatToIntBits(o.v2X)
            && Float.floatToIntBits(v2Y) == Float.floatToIntBits(o.v2Y)
            && Float.floatToIntBits(v2Z) == Float.floatToIntBits(o.v2Z);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + Float.floatToIntBits(v0X);
        h = 31 * h + Float.floatToIntBits(v0Y);
        h = 31 * h + Float.floatToIntBits(v0Z);
        h = 31 * h + Float.floatToIntBits(v1X);
        h = 31 * h + Float.floatToIntBits(v1Y);
        h = 31 * h + Float.floatToIntBits(v1Z);
        h = 31 * h + Float.floatToIntBits(v2X);
        h = 31 * h + Float.floatToIntBits(v2Y);
        h = 31 * h + Float.floatToIntBits(v2Z);
        return h;
    }

    @Override public boolean isFinite() {
        return Float.isFinite(v0X)
            && Float.isFinite(v0Y)
            && Float.isFinite(v0Z)
            && Float.isFinite(v1X)
            && Float.isFinite(v1Y)
            && Float.isFinite(v1Z)
            && Float.isFinite(v2X)
            && Float.isFinite(v2Y)
            && Float.isFinite(v2Z);
    }

    @Override public boolean isNaN() {
        return Float.isNaN(v0X)
            || Float.isNaN(v0Y)
            || Float.isNaN(v0Z)
            || Float.isNaN(v1X)
            || Float.isNaN(v1Y)
            || Float.isNaN(v1Z)
            || Float.isNaN(v2X)
            || Float.isNaN(v2Y)
            || Float.isNaN(v2Z);
    }

    @Override public boolean equalsEpsilon(FloatTriangleR other, float epsilon) {
        FloatTriangleImpl otherImpl = (FloatTriangleImpl) other;
        return java.lang.Math.abs(v0X - otherImpl.v0X) <= epsilon
            && java.lang.Math.abs(v0Y - otherImpl.v0Y) <= epsilon
            && java.lang.Math.abs(v0Z - otherImpl.v0Z) <= epsilon
            && java.lang.Math.abs(v1X - otherImpl.v1X) <= epsilon
            && java.lang.Math.abs(v1Y - otherImpl.v1Y) <= epsilon
            && java.lang.Math.abs(v1Z - otherImpl.v1Z) <= epsilon
            && java.lang.Math.abs(v2X - otherImpl.v2X) <= epsilon
            && java.lang.Math.abs(v2Y - otherImpl.v2Y) <= epsilon
            && java.lang.Math.abs(v2Z - otherImpl.v2Z) <= epsilon;
    }

    public boolean containsPoint(float pX, float pY, float pZ) {
        return Intersectionf.testPointInTriangle(pX, pY, pZ, this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z);
    }

    public boolean containsPoint(Float3R p) {
        Float3Impl pImpl = (Float3Impl) p;
        return containsPoint(pImpl.x, pImpl.y, pImpl.z);
    }

    public boolean containsPoint(float pX, float pY, float pZ, float epsilon) {
        return Intersectionf.testPointInTriangle(pX, pY, pZ, this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z, epsilon);
    }

    public boolean containsPoint(Float3R p, float epsilon) {
        Float3Impl pImpl = (Float3Impl) p;
        return containsPoint(pImpl.x, pImpl.y, pImpl.z, epsilon);
    }

    public boolean intersectsRay(FloatRayR ray, float epsilon) {
        FloatRayImpl rayImpl = (FloatRayImpl) ray;
        return Intersectionf.testRayTriangle(rayImpl.oX, rayImpl.oY, rayImpl.oZ, rayImpl.dX, rayImpl.dY, rayImpl.dZ, this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z, epsilon);
    }

    public boolean intersectsRayFront(FloatRayR ray, float epsilon) {
        FloatRayImpl rayImpl = (FloatRayImpl) ray;
        return Intersectionf.testRayTriangleFront(rayImpl.oX, rayImpl.oY, rayImpl.oZ, rayImpl.dX, rayImpl.dY, rayImpl.dZ, this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z, epsilon);
    }

    public Float3 closestPointToPoint(float pX, float pY, float pZ, @Mutated Float3 dest) {
        Intersectionf.findClosestPointOnTriangle(this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z, pX, pY, pZ, dest);
        return dest;
    }

    public Float3 closestPointToPoint(Float3R p, @Mutated Float3 dest) {
        Float3Impl pImpl = (Float3Impl) p;
        float pX = pImpl.x;
        float pY = pImpl.y;
        float pZ = pImpl.z;
        Intersectionf.findClosestPointOnTriangle(this.v0X, this.v0Y, this.v0Z, this.v1X, this.v1Y, this.v1Z, this.v2X, this.v2Y, this.v2Z, pX, pY, pZ, dest);
        return dest;
    }

    public float[] store(@Mutated float[] dest, int offset) {
        dest[offset] = this.v0X;
        dest[offset + 1] = this.v0Y;
        dest[offset + 2] = this.v0Z;
        dest[offset + 3] = this.v1X;
        dest[offset + 4] = this.v1Y;
        dest[offset + 5] = this.v1Z;
        dest[offset + 6] = this.v2X;
        dest[offset + 7] = this.v2Y;
        dest[offset + 8] = this.v2Z;
        return dest;
    }

    @Mutated public FloatTriangle load(float[] src, int offset) {
        this.v0X = src[offset];
        this.v0Y = src[offset + 1];
        this.v0Z = src[offset + 2];
        this.v1X = src[offset + 3];
        this.v1Y = src[offset + 4];
        this.v1Z = src[offset + 5];
        this.v2X = src[offset + 6];
        this.v2Y = src[offset + 7];
        this.v2Z = src[offset + 8];
        return this;
    }

    public FloatBuffer store(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public FloatBuffer storeRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    @Mutated public FloatTriangle load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTriangle loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTriangle loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 9);
        return this;
    }

    public ByteBuffer store(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public ByteBuffer storeRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 36) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 36);
        return buf;
    }

    @Mutated public FloatTriangle load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTriangle loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTriangle loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 36) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 36);
        return this;
    }

    public FloatTriangle storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    @Mutated public FloatTriangle loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(this, address);
    }

    public MemorySegment store(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    public MemorySegment store(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    @Mutated public FloatTriangle load(MemorySegment src) { return StoreLoad.SEG_OPS.load(this, 0L, src); }

    @Mutated public FloatTriangle load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(this, offset, src);
    }

    public double[] store(@Mutated double[] dest, int offset) {
        dest[offset] = this.v0X;
        dest[offset + 1] = this.v0Y;
        dest[offset + 2] = this.v0Z;
        dest[offset + 3] = this.v1X;
        dest[offset + 4] = this.v1Y;
        dest[offset + 5] = this.v1Z;
        dest[offset + 6] = this.v2X;
        dest[offset + 7] = this.v2Y;
        dest[offset + 8] = this.v2Z;
        return dest;
    }

    @Mutated public FloatTriangle load(double[] src, int offset) {
        this.v0X = (float) src[offset];
        this.v0Y = (float) src[offset + 1];
        this.v0Z = (float) src[offset + 2];
        this.v1X = (float) src[offset + 3];
        this.v1Y = (float) src[offset + 4];
        this.v1Z = (float) src[offset + 5];
        this.v2X = (float) src[offset + 6];
        this.v2Y = (float) src[offset + 7];
        this.v2Z = (float) src[offset + 8];
        return this;
    }

    public DoubleBuffer store(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    @Mutated public FloatTriangle load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTriangle loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTriangle loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 9);
        return this;
    }

    public ByteBuffer storeDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 72) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeDoubleAbsolute(this, pos, buf);
        buf.position(pos + 72);
        return buf;
    }

    @Mutated public FloatTriangle loadDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTriangle loadDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(this, index, buf);
    }

    @Mutated public FloatTriangle loadDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 72) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadDoubleAbsolute(this, pos, buf);
        buf.position(pos + 72);
        return this;
    }

    public FloatTriangle storeDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeDoubleUnsafe(this, address);
    }

    @Mutated public FloatTriangle loadDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadDoubleUnsafe(this, address);
    }

    public MemorySegment storeDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeDouble(this, 0L, dest); }

    public MemorySegment storeDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeDouble(this, offset, dest);
    }

    @Mutated public FloatTriangle loadDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadDouble(this, 0L, src); }

    @Mutated public FloatTriangle loadDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadDouble(this, offset, src);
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
     * field: multiplying by it is exact. Clamped to [2^-126, 2^126], so zero and subnormal
     * values scale up without overflow and the largest floats land in [2, 4).
     */
    private static float unitScale(float a, float b, float c) {
        int e = java.lang.Math.max(java.lang.Math.max(Float.floatToRawIntBits(a) & 0x7F800000,
                Float.floatToRawIntBits(b) & 0x7F800000), Float.floatToRawIntBits(c) & 0x7F800000);
        return Float.intBitsToFloat(0x7F000000 - java.lang.Math.min(java.lang.Math.max(e, 0x00800000), 0x7E800000));
    }
}
